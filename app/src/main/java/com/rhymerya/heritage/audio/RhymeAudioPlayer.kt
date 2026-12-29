package com.rhymerya.heritage.audio

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.sin

class RhymeAudioPlayer {
    private val scope = CoroutineScope(Dispatchers.Default)
    private var playJob: Job? = null
    private var audioTrack: AudioTrack? = null

    private val _isPlaying = MutableStateFlow(false)
    val isPlaying: StateFlow<Boolean> = _isPlaying.asStateFlow()

    private val _progress = MutableStateFlow(0f)
    val progress: StateFlow<Float> = _progress.asStateFlow()

    private val _volume = MutableStateFlow(0.8f)
    val volume: StateFlow<Float> = _volume.asStateFlow()

    private var currentBaseFreq = 440.0

    fun play(baseFreqHz: Double = currentBaseFreq) {
        currentBaseFreq = baseFreqHz
        if (_isPlaying.value) return
        _isPlaying.value = true

        playJob = scope.launch {
            val sampleRate = 22050
            val totalDurationSec = 8
            val totalSamples = sampleRate * totalDurationSec
            val startSample = (_progress.value * totalSamples).toInt().coerceIn(0, totalSamples - 1)
            val bufferSize = AudioTrack.getMinBufferSize(
                sampleRate,
                AudioFormat.CHANNEL_OUT_MONO,
                AudioFormat.ENCODING_PCM_16BIT
            ).coerceAtLeast(2048)

            val track = AudioTrack.Builder()
                .setAudioAttributes(
                    AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_MEDIA)
                        .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                        .build()
                )
                .setAudioFormat(
                    AudioFormat.Builder()
                        .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                        .setSampleRate(sampleRate)
                        .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                        .build()
                )
                .setBufferSizeInBytes(bufferSize)
                .setTransferMode(AudioTrack.MODE_STREAM)
                .build()

            audioTrack = track
            track.setVolume(_volume.value)
            track.play()

            val pentatonicRatios = doubleArrayOf(1.0, 1.125, 1.25, 1.5, 1.667, 1.5, 1.25, 1.0)
            val chunk = ShortArray(1024)
            var idx = startSample

            while (isActive && _isPlaying.value && idx < totalSamples) {
                for (i in chunk.indices) {
                    val sampleIdx = idx + i
                    if (sampleIdx >= totalSamples) {
                        chunk[i] = 0
                    } else {
                        val noteIndex = (sampleIdx / sampleRate).coerceIn(0, pentatonicRatios.lastIndex)
                        val freq = baseFreqHz * pentatonicRatios[noteIndex]
                        val env = 0.25 * (1.0 - ((sampleIdx % sampleRate).toDouble() / sampleRate) * 0.4)
                        val sample = sin(2.0 * PI * freq * sampleIdx / sampleRate) * env
                        chunk[i] = (sample * Short.MAX_VALUE).toInt().toShort()
                    }
                }
                track.write(chunk, 0, chunk.size)
                idx += chunk.size
                _progress.value = (idx.toFloat() / totalSamples).coerceIn(0f, 1f)
                delay(10)
            }

            if (idx >= totalSamples) {
                _progress.value = 0f
            }
            _isPlaying.value = false
            runCatching {
                track.stop()
                track.release()
            }
            audioTrack = null
        }
    }

    fun pause() {
        _isPlaying.value = false
        playJob?.cancel()
    }

    fun stop() {
        _isPlaying.value = false
        playJob?.cancel()
        _progress.value = 0f
    }

    fun replay(baseFreqHz: Double = currentBaseFreq) {
        stop()
        play(baseFreqHz)
    }

    fun seekTo(fraction: Float) {
        _progress.value = fraction.coerceIn(0f, 1f)
    }

    fun setVolume(vol: Float) {
        val clamped = vol.coerceIn(0f, 1f)
        _volume.value = clamped
        audioTrack?.setVolume(clamped)
    }

    fun release() {
        stop()
    }
}
