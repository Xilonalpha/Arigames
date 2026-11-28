package com.example.audio

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import com.example.model.SoundCue
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.sin
import kotlin.random.Random

class SoundEffectsEngine {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val sampleRate = 22050
    @Volatile
    var enabled: Boolean = true
    @Volatile
    var musicEnabled: Boolean = true
        private set
    @Volatile
    private var appInForeground: Boolean = true
    private var musicJob: Job? = null

    fun setMusicPreferences(enabled: Boolean, inForeground: Boolean = appInForeground) {
        musicEnabled = enabled
        appInForeground = inForeground
        if (enabled && inForeground) {
            startMusicBoxIfNeeded()
        } else {
            stopMusicBox()
        }
    }

    fun setForeground(inForeground: Boolean) {
        appInForeground = inForeground
        if (musicEnabled && inForeground) {
            startMusicBoxIfNeeded()
        } else {
            stopMusicBox()
        }
    }

    private fun startMusicBoxIfNeeded() {
        if (musicJob?.isActive == true) return
        val melody = listOf(
            523.25, 659.25, 783.99, 659.25,
            587.33, 698.46, 880.00, 698.46,
            523.25, 659.25, 1046.50, 783.99,
            659.25, 587.33, 523.25, 0.0
        )
        musicJob = scope.launch {
            var idx = 0
            while (isActive && musicEnabled && appInForeground) {
                val freq = melody[idx % melody.size]
                idx++
                if (freq > 0.0) {
                    val pcm = synthesizeMusicBoxNote(freq, 460)
                    playPcm(pcm)
                }
                delay(520)
            }
        }
    }

    fun stopMusicBox() {
        musicJob?.cancel()
        musicJob = null
    }

    private fun synthesizeMusicBoxNote(freq: Double, durationMs: Int): ShortArray {
        val count = (sampleRate * durationMs) / 1000
        val pcm = ShortArray(count)
        var phase = 0.0
        for (i in 0 until count) {
            val t = i.toDouble() / count
            phase += 2.0 * PI * freq / sampleRate
            val env = sin(PI * (t * 0.25).coerceAtMost(0.5)) * exp(-4.8 * t)
            val tone = sin(phase) * 0.85 + sin(phase * 2.0) * 0.15
            pcm[i] = (tone * env * 2600.0).toInt().toShort()
        }
        return pcm
    }

    fun playMusicalNote(noteIndex: Int) {
        if (!enabled) return
        val scale = listOf(523.25, 587.33, 659.25, 698.46, 783.99, 880.00, 987.77, 1046.50)
        val freq = scale[noteIndex.coerceIn(0, scale.lastIndex)]
        scope.launch {
            val durationMs = 340
            val count = (sampleRate * durationMs) / 1000
            val pcm = ShortArray(count)
            var phase = 0.0
            for (i in 0 until count) {
                val t = i.toDouble() / count
                phase += 2.0 * PI * freq / sampleRate
                val env = (1.0 - exp(-28.0 * t)) * exp(-4.2 * t)
                val tone = sin(phase) * 0.72 + sin(phase * 2.0) * 0.20 + sin(phase * 3.0) * 0.08
                pcm[i] = (tone * env * 13500.0).toInt().toShort()
            }
            playPcm(pcm)
        }
    }

    fun playGiftOpen() {
        if (!enabled) return
        playArpeggio(listOf(523.25, 659.25, 783.99, 1046.5, 1318.5, 1567.98), noteMs = 85)
    }

    fun playCue(cue: SoundCue) {
        if (!enabled) return
        when (cue) {
            SoundCue.BOING -> playBoing()
            SoundCue.POP -> playPop()
            SoundCue.CHIME -> playSparkleChime()
            SoundCue.ANIMAL_CAT -> playGlideTone(620.0, 920.0, 480.0, 340)
            SoundCue.ANIMAL_DOG -> playDoubleBark()
            SoundCue.ANIMAL_FROG -> playFrogRibbit()
            SoundCue.ANIMAL_DUCK -> playDuckQuack()
            SoundCue.ANIMAL_OWL -> playOwlHoot()
            SoundCue.ANIMAL_BEE -> playBeeBuzz()
            SoundCue.ANIMAL_BEAR -> playBearGrowl()
            SoundCue.ANIMAL_COW -> playCowMoo()
            SoundCue.ANIMAL_SHEEP -> playSheepBaa()
            SoundCue.ANIMAL_LION -> playLionRoar()
            SoundCue.ANIMAL_ELEPHANT -> playElephantTrumpet()
            SoundCue.ROCKET_WHOOSH -> playRocketWhoosh()
            SoundCue.UFO_ZAP -> playUfoZap()
            SoundCue.DINO_ROAR -> playDinoRoar()
            SoundCue.TRAIN_CHOO -> playTrainChoo()
            SoundCue.CAR_HORN -> playCarHorn()
            SoundCue.DRUM_BOOM -> playDrumBoom()
            SoundCue.XYLOPHONE_SCALE -> playXylophoneScale()
            SoundCue.GUITAR_TWANG -> playGuitarTwang()
            SoundCue.CRUNCH_BITE -> playCrunchBite()
            SoundCue.ANIMAL_ROOSTER -> playRoosterCrow()
            SoundCue.ANIMAL_PIG -> playPigOink()
            SoundCue.TRACTOR_CHUG -> playTractorChug()
            SoundCue.WATER_SPLASH -> playWaterSplash()
            SoundCue.ICE_TINKLE -> playIceTinkle()
            SoundCue.WIND_WHOOSH -> playWindWhoosh()
            SoundCue.WHALE_SONG -> playWhaleSong()
            SoundCue.PENGUIN_CHIRP -> playPenguinChirp()
            SoundCue.WOLF_HOWL -> playWolfHowl()
            SoundCue.BIRD_CHIRP -> playBirdChirp()
        }
    }

    fun playBoing() {
        if (!enabled) return
        scope.launch {
            val durationMs = 280
            val count = (sampleRate * durationMs) / 1000
            val pcm = ShortArray(count)
            var phase = 0.0
            for (i in 0 until count) {
                val t = i.toDouble() / count
                val freq = 230.0 + 360.0 * t + 75.0 * sin(2.0 * PI * 9.0 * t)
                phase += 2.0 * PI * freq / sampleRate
                val env = sin(PI * t) * exp(-1.5 * t)
                pcm[i] = (sin(phase) * env * 14000.0).toInt().toShort()
            }
            playPcm(pcm)
        }
    }

    fun playPop() {
        if (!enabled) return
        scope.launch {
            val durationMs = 130
            val count = (sampleRate * durationMs) / 1000
            val pcm = ShortArray(count)
            var phase = 0.0
            for (i in 0 until count) {
                val t = i.toDouble() / count
                val freq = 340.0 + 780.0 * (t * t)
                phase += 2.0 * PI * freq / sampleRate
                val env = exp(-5.0 * t)
                pcm[i] = (sin(phase) * env * 16000.0).toInt().toShort()
            }
            playPcm(pcm)
        }
    }

    fun playSparkleChime() {
        if (!enabled) return
        playArpeggio(listOf(523.25, 659.25, 783.99, 1046.5), noteMs = 95)
    }

    fun playSuccessFanfare() {
        if (!enabled) return
        playArpeggio(listOf(523.25, 659.25, 783.99, 1046.5, 1318.5), noteMs = 115)
    }

    fun playEvolutionMagic() {
        if (!enabled) return
        playArpeggio(listOf(440.0, 554.37, 659.25, 880.0, 1108.73, 1318.5, 1760.0), noteMs = 105)
    }

    fun playGentleBoop() {
        if (!enabled) return
        scope.launch {
            val durationMs = 190
            val count = (sampleRate * durationMs) / 1000
            val pcm = ShortArray(count)
            var phase = 0.0
            for (i in 0 until count) {
                val t = i.toDouble() / count
                val freq = 310.0 - 95.0 * t
                phase += 2.0 * PI * freq / sampleRate
                val env = sin(PI * t)
                pcm[i] = (sin(phase) * env * 11000.0).toInt().toShort()
            }
            playPcm(pcm)
        }
    }

    private fun playGlideTone(startHz: Double, midHz: Double, endHz: Double, durationMs: Int) {
        scope.launch {
            val count = (sampleRate * durationMs) / 1000
            val pcm = ShortArray(count)
            var phase = 0.0
            for (i in 0 until count) {
                val t = i.toDouble() / count
                val freq = if (t < 0.45) {
                    startHz + (midHz - startHz) * (t / 0.45)
                } else {
                    midHz + (endHz - midHz) * ((t - 0.45) / 0.55)
                }
                phase += 2.0 * PI * freq / sampleRate
                val env = sin(PI * t)
                pcm[i] = ((sin(phase) * 0.75 + sin(phase * 2.0) * 0.25) * env * 13000.0).toInt().toShort()
            }
            playPcm(pcm)
        }
    }

    private fun playDoubleBark() {
        scope.launch {
            val count = (sampleRate * 320) / 1000
            val pcm = ShortArray(count)
            var phase = 0.0
            for (i in 0 until count) {
                val t = i.toDouble() / count
                val pulse = if (t < 0.38) t / 0.38 else if (t > 0.52) (t - 0.52) / 0.48 else -1.0
                if (pulse >= 0.0) {
                    val freq = 290.0 - 110.0 * pulse
                    phase += 2.0 * PI * freq / sampleRate
                    val env = sin(PI * pulse)
                    pcm[i] = ((sin(phase) + 0.4 * sin(phase * 2.5)) * env * 11000.0).toInt().toShort()
                }
            }
            playPcm(pcm)
        }
    }

    private fun playFrogRibbit() {
        scope.launch {
            val count = (sampleRate * 280) / 1000
            val pcm = ShortArray(count)
            var phase = 0.0
            for (i in 0 until count) {
                val t = i.toDouble() / count
                val freq = 170.0 + 340.0 * t
                phase += 2.0 * PI * freq / sampleRate
                val flutter = 0.5 + 0.5 * sin(2.0 * PI * 28.0 * t)
                val env = sin(PI * t) * flutter
                pcm[i] = (sin(phase) * env * 14500.0).toInt().toShort()
            }
            playPcm(pcm)
        }
    }

    private fun playDuckQuack() {
        scope.launch {
            val count = (sampleRate * 260) / 1000
            val pcm = ShortArray(count)
            var phase = 0.0
            for (i in 0 until count) {
                val t = i.toDouble() / count
                val freq = 420.0 - 110.0 * t
                phase += 2.0 * PI * freq / sampleRate
                val env = sin(PI * t)
                val nasal = sin(phase) * 0.5 + sin(phase * 3.0) * 0.35 + sin(phase * 5.0) * 0.15
                pcm[i] = (nasal * env * 13000.0).toInt().toShort()
            }
            playPcm(pcm)
        }
    }

    private fun playOwlHoot() {
        playArpeggio(listOf(440.0, 392.0, 330.0), noteMs = 150)
    }

    private fun playBeeBuzz() {
        scope.launch {
            val count = (sampleRate * 320) / 1000
            val pcm = ShortArray(count)
            var phase = 0.0
            for (i in 0 until count) {
                val t = i.toDouble() / count
                val freq = 220.0 + 35.0 * sin(2.0 * PI * 7.0 * t)
                phase += 2.0 * PI * freq / sampleRate
                val env = sin(PI * t)
                val buzz = sin(phase) * 0.5 + sin(phase * 2.0) * 0.3 + sin(phase * 4.0) * 0.2
                pcm[i] = (buzz * env * 11500.0).toInt().toShort()
            }
            playPcm(pcm)
        }
    }

    private fun playBearGrowl() {
        scope.launch {
            val count = (sampleRate * 340) / 1000
            val pcm = ShortArray(count)
            var phase = 0.0
            for (i in 0 until count) {
                val t = i.toDouble() / count
                val freq = 145.0 - 30.0 * t + 12.0 * sin(2.0 * PI * 14.0 * t)
                phase += 2.0 * PI * freq / sampleRate
                val env = sin(PI * t)
                pcm[i] = ((sin(phase) * 0.7 + sin(phase * 1.5) * 0.3) * env * 13500.0).toInt().toShort()
            }
            playPcm(pcm)
        }
    }

    private fun playCowMoo() {
        scope.launch {
            val count = (sampleRate * 480) / 1000
            val pcm = ShortArray(count)
            var phase = 0.0
            for (i in 0 until count) {
                val t = i.toDouble() / count
                val freq = 145.0 + 25.0 * sin(PI * t)
                phase += 2.0 * PI * freq / sampleRate
                val env = sin(PI * t)
                val rich = sin(phase) * 0.6 + sin(phase * 2.0) * 0.25 + sin(phase * 3.0) * 0.15
                pcm[i] = (rich * env * 13000.0).toInt().toShort()
            }
            playPcm(pcm)
        }
    }

    private fun playSheepBaa() {
        scope.launch {
            val count = (sampleRate * 380) / 1000
            val pcm = ShortArray(count)
            var phase = 0.0
            for (i in 0 until count) {
                val t = i.toDouble() / count
                val freq = 320.0 + 30.0 * sin(2.0 * PI * 16.0 * t)
                phase += 2.0 * PI * freq / sampleRate
                val tremolo = 0.6 + 0.4 * sin(2.0 * PI * 16.0 * t)
                val env = sin(PI * t) * tremolo
                pcm[i] = ((sin(phase) * 0.65 + sin(phase * 2.0) * 0.35) * env * 12500.0).toInt().toShort()
            }
            playPcm(pcm)
        }
    }

    private fun playLionRoar() {
        scope.launch {
            val count = (sampleRate * 420) / 1000
            val pcm = ShortArray(count)
            var phase = 0.0
            for (i in 0 until count) {
                val t = i.toDouble() / count
                val freq = 190.0 - 80.0 * t
                phase += 2.0 * PI * freq / sampleRate
                val env = sin(PI * t)
                val noise = (Random.nextDouble() * 2.0 - 1.0) * 0.28
                val wave = sin(phase) * 0.5 + sin(phase * 1.5) * 0.22 + noise
                pcm[i] = (wave * env * 13000.0).toInt().toShort()
            }
            playPcm(pcm)
        }
    }

    private fun playElephantTrumpet() {
        playGlideTone(340.0, 680.0, 520.0, 420)
    }

    private fun playRocketWhoosh() {
        scope.launch {
            val count = (sampleRate * 420) / 1000
            val pcm = ShortArray(count)
            var phase = 0.0
            for (i in 0 until count) {
                val t = i.toDouble() / count
                val freq = 160.0 + 720.0 * t * t
                phase += 2.0 * PI * freq / sampleRate
                val env = sin(PI * t)
                val noise = (Random.nextDouble() * 2.0 - 1.0) * 0.35
                pcm[i] = ((sin(phase) * 0.65 + noise) * env * 13500.0).toInt().toShort()
            }
            playPcm(pcm)
        }
    }

    private fun playUfoZap() {
        scope.launch {
            val count = (sampleRate * 360) / 1000
            val pcm = ShortArray(count)
            var phase = 0.0
            for (i in 0 until count) {
                val t = i.toDouble() / count
                val freq = 750.0 + 350.0 * sin(2.0 * PI * 12.0 * t)
                phase += 2.0 * PI * freq / sampleRate
                val env = sin(PI * t)
                pcm[i] = (sin(phase) * env * 12500.0).toInt().toShort()
            }
            playPcm(pcm)
        }
    }

    private fun playDinoRoar() {
        scope.launch {
            val count = (sampleRate * 400) / 1000
            val pcm = ShortArray(count)
            var phase = 0.0
            for (i in 0 until count) {
                val t = i.toDouble() / count
                val freq = 120.0 + 90.0 * sin(PI * t) - 45.0 * t
                phase += 2.0 * PI * freq / sampleRate
                val env = sin(PI * t)
                val rumble = sin(phase) * 0.65 + sin(phase * 2.0) * 0.25 + (Random.nextDouble() * 2.0 - 1.0) * 0.15
                pcm[i] = (rumble * env * 14500.0).toInt().toShort()
            }
            playPcm(pcm)
        }
    }

    private fun playTrainChoo() {
        playArpeggio(listOf(523.25, 659.25, 523.25, 659.25), noteMs = 110)
    }

    private fun playCarHorn() {
        playArpeggio(listOf(440.0, 440.0), noteMs = 130)
    }

    private fun playDrumBoom() {
        scope.launch {
            val count = (sampleRate * 240) / 1000
            val pcm = ShortArray(count)
            var phase = 0.0
            for (i in 0 until count) {
                val t = i.toDouble() / count
                val freq = 160.0 * exp(-4.0 * t) + 55.0
                phase += 2.0 * PI * freq / sampleRate
                val env = exp(-4.5 * t)
                pcm[i] = (sin(phase) * env * 17000.0).toInt().toShort()
            }
            playPcm(pcm)
        }
    }

    private fun playXylophoneScale() {
        playArpeggio(listOf(523.25, 587.33, 659.25, 698.46, 783.99, 880.0), noteMs = 75)
    }

    private fun playGuitarTwang() {
        scope.launch {
            val count = (sampleRate * 360) / 1000
            val pcm = ShortArray(count)
            var phase = 0.0
            for (i in 0 until count) {
                val t = i.toDouble() / count
                val freq = 330.0
                phase += 2.0 * PI * freq / sampleRate
                val env = exp(-3.5 * t)
                val stringWave = sin(phase) * 0.55 + sin(phase * 2.0) * 0.30 + sin(phase * 3.0) * 0.15
                pcm[i] = (stringWave * env * 14500.0).toInt().toShort()
            }
            playPcm(pcm)
        }
    }

    private fun playCrunchBite() {
        scope.launch {
            val count = (sampleRate * 160) / 1000
            val pcm = ShortArray(count)
            for (i in 0 until count) {
                val t = i.toDouble() / count
                val env = sin(PI * t) * exp(-2.5 * t)
                val noise = (Random.nextDouble() * 2.0 - 1.0)
                pcm[i] = (noise * env * 13000.0).toInt().toShort()
            }
            playPcm(pcm)
        }
    }

    private fun playRoosterCrow() {
        playArpeggio(listOf(659.25, 783.99, 880.0, 987.77), noteMs = 110)
    }

    private fun playPigOink() {
        scope.launch {
            val count = (sampleRate * 320) / 1000
            val pcm = ShortArray(count)
            var phase = 0.0
            for (i in 0 until count) {
                val t = i.toDouble() / count
                val half = if (t < 0.45) t / 0.45 else if (t > 0.55) (t - 0.55) / 0.45 else -1.0
                if (half >= 0.0) {
                    val freq = 180.0 + 75.0 * sin(PI * half)
                    phase += 2.0 * PI * freq / sampleRate
                    val env = sin(PI * half)
                    pcm[i] = ((sin(phase) * 0.65 + sin(phase * 2.5) * 0.35) * env * 12500.0).toInt().toShort()
                }
            }
            playPcm(pcm)
        }
    }

    private fun playTractorChug() {
        scope.launch {
            val count = (sampleRate * 420) / 1000
            val pcm = ShortArray(count)
            var phase = 0.0
            for (i in 0 until count) {
                val t = i.toDouble() / count
                val pulse = 0.55 + 0.45 * sin(2.0 * PI * 9.0 * t)
                val freq = 85.0 + 20.0 * sin(2.0 * PI * 9.0 * t)
                phase += 2.0 * PI * freq / sampleRate
                val env = sin(PI * t) * pulse
                pcm[i] = ((sin(phase) * 0.7 + sin(phase * 2.0) * 0.3) * env * 14500.0).toInt().toShort()
            }
            playPcm(pcm)
        }
    }

    private fun playWaterSplash() {
        scope.launch {
            val count = (sampleRate * 340) / 1000
            val pcm = ShortArray(count)
            var phase = 0.0
            for (i in 0 until count) {
                val t = i.toDouble() / count
                val freq = 380.0 + 520.0 * t
                phase += 2.0 * PI * freq / sampleRate
                val env = sin(PI * t) * exp(-2.0 * t)
                val noise = (Random.nextDouble() * 2.0 - 1.0) * 0.45
                pcm[i] = ((sin(phase) * 0.45 + noise) * env * 13500.0).toInt().toShort()
            }
            playPcm(pcm)
        }
    }

    private fun playIceTinkle() {
        playArpeggio(listOf(1046.50, 1318.51, 1567.98, 1760.0), noteMs = 80)
    }

    private fun playWindWhoosh() {
        scope.launch {
            val count = (sampleRate * 420) / 1000
            val pcm = ShortArray(count)
            var phase = 0.0
            for (i in 0 until count) {
                val t = i.toDouble() / count
                val freq = 260.0 + 180.0 * sin(PI * t)
                phase += 2.0 * PI * freq / sampleRate
                val env = sin(PI * t)
                val air = (Random.nextDouble() * 2.0 - 1.0) * 0.40
                pcm[i] = ((sin(phase) * 0.45 + air) * env * 12000.0).toInt().toShort()
            }
            playPcm(pcm)
        }
    }

    private fun playWhaleSong() {
        playGlideTone(220.0, 390.0, 260.0, 520)
    }

    private fun playPenguinChirp() {
        playArpeggio(listOf(740.0, 880.0, 740.0), noteMs = 90)
    }

    private fun playWolfHowl() {
        playGlideTone(300.0, 540.0, 360.0, 480)
    }

    private fun playBirdChirp() {
        playArpeggio(listOf(1174.66, 1396.91, 1174.66), noteMs = 75)
    }

    private fun playArpeggio(freqs: List<Double>, noteMs: Int) {
        scope.launch {
            val samplesPerNote = (sampleRate * noteMs) / 1000
            val pcm = ShortArray(samplesPerNote * freqs.size)
            freqs.forEachIndexed { idx, freq ->
                var phase = 0.0
                val offset = idx * samplesPerNote
                for (i in 0 until samplesPerNote) {
                    val t = i.toDouble() / samplesPerNote
                    phase += 2.0 * PI * freq / sampleRate
                    val env = sin(PI * t) * exp(-1.8 * t)
                    val tone = sin(phase) * 0.8 + sin(phase * 2.0) * 0.2
                    pcm[offset + i] = (tone * env * 13000.0).toInt().toShort()
                }
            }
            playPcm(pcm)
        }
    }

    private fun playPcm(pcm: ShortArray) {
        runCatching {
            val minBuf = AudioTrack.getMinBufferSize(
                sampleRate,
                AudioFormat.CHANNEL_OUT_MONO,
                AudioFormat.ENCODING_PCM_16BIT
            )
            val byteSize = maxOf(minBuf, pcm.size * 2)
            val track = AudioTrack.Builder()
                .setAudioAttributes(
                    AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_GAME)
                        .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                        .build()
                )
                .setAudioFormat(
                    AudioFormat.Builder()
                        .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                        .setSampleRate(sampleRate)
                        .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                        .build()
                )
                .setBufferSizeInBytes(byteSize)
                .setTransferMode(AudioTrack.MODE_STATIC)
                .build()
            track.write(pcm, 0, pcm.size)
            track.play()
            val sleepMs = ((pcm.size * 1000L) / sampleRate) + 40L
            Thread.sleep(sleepMs)
            track.stop()
            track.release()
        }
    }
}
