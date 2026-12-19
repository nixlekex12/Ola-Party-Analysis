package org.twebrtc.voiceengine;

import android.media.audiofx.AcousticEchoCanceler;
import android.media.audiofx.AudioEffect;
import android.media.audiofx.NoiseSuppressor;
import android.os.Build;
import androidx.annotation.Nullable;
import com.android.tools.r8.a;
import java.util.List;
import java.util.UUID;
import org.twebrtc.Logging;

/* JADX INFO: loaded from: classes12.dex */
public class WebRtcAudioEffects {
    public static final UUID AOSP_ACOUSTIC_ECHO_CANCELER = null;
    public static final UUID AOSP_NOISE_SUPPRESSOR = null;

    @Nullable
    public static AudioEffect.Descriptor[] cachedEffects;

    @Nullable
    public AcousticEchoCanceler aec;

    @Nullable
    public NoiseSuppressor ns;
    public boolean shouldEnableAec;
    public boolean shouldEnableNs;

    static {
        AOSP_ACOUSTIC_ECHO_CANCELER = UUID.fromString("bb392ec0-8d4d-11e0-a896-0002a5d5c51b");
        AOSP_NOISE_SUPPRESSOR = UUID.fromString("c06c8400-8e06-11e0-9cb6-0002a5d5c51b");
    }

    public WebRtcAudioEffects() {
        StringBuilder r0 = a.a("ctor");
        r0.append(WebRtcAudioUtils.getThreadInfo());
        Logging.d("WebRtcAudioEffects", r0.toString());
    }

    public static void assertTrue(boolean r1) {
        if (r1 == false) goto L5;
        return;
    L5:
        throw new AssertionError("Expected condition to be true");
    }

    public static boolean canUseAcousticEchoCanceler() {
        if (isAcousticEchoCancelerSupported() == true) goto L5;
    L11:
        boolean r0 = false;
    L12:
        Logging.d("WebRtcAudioEffects", "canUseAcousticEchoCanceler: " + r0);
        return r0;
    L5:
        if (WebRtcAudioUtils.useWebRtcBasedAcousticEchoCanceler() == true) goto L11;
        if (isAcousticEchoCancelerBlacklisted() == true) goto L11;
        if (isAcousticEchoCancelerExcludedByUUID() == true) goto L11;
        r0 = true;
        goto L12
    }

    public static boolean canUseNoiseSuppressor() {
        if (isNoiseSuppressorSupported() == true) goto L5;
    L11:
        boolean r0 = false;
    L12:
        Logging.d("WebRtcAudioEffects", "canUseNoiseSuppressor: " + r0);
        return r0;
    L5:
        if (WebRtcAudioUtils.useWebRtcBasedNoiseSuppressor() == true) goto L11;
        if (isNoiseSuppressorBlacklisted() == true) goto L11;
        if (isNoiseSuppressorExcludedByUUID() == true) goto L11;
        r0 = true;
        goto L12
    }

    public static WebRtcAudioEffects create() {
        return new WebRtcAudioEffects();
    }

    private boolean effectTypeIsVoIP(UUID r2) {
        if (AudioEffect.EFFECT_TYPE_AEC.equals(r2) == false) goto L7;
        if (isAcousticEchoCancelerSupported() == false) goto L7;
    L10:
        return true;
    L7:
        if (AudioEffect.EFFECT_TYPE_NS.equals(r2) == true) goto L9;
    L11:
        return false;
    L9:
        if (isNoiseSuppressorSupported() == false) goto L11;
        goto L10
    }

    @Nullable
    public static AudioEffect.Descriptor[] getAvailableEffects() {
        AudioEffect.Descriptor[] r0 = cachedEffects;
        if (r0 == null) goto L5;
        return r0;
    L5:
        AudioEffect.Descriptor[] r1 = AudioEffect.queryEffects();
        cachedEffects = r1;
        return r1;
    }

    public static boolean isAcousticEchoCancelerBlacklisted() {
        List<String> r0 = WebRtcAudioUtils.getBlackListedModelsForAecUsage();
        String r1 = Build.MODEL;
        boolean r2 = r0.contains(r1);
        if (r2 == false) goto L5;
        Logging.w("WebRtcAudioEffects", r1 + " is blacklisted for HW AEC usage!");
    L5:
        return r2;
    }

    public static boolean isAcousticEchoCancelerEffectAvailable() {
        return isEffectTypeAvailable(AudioEffect.EFFECT_TYPE_AEC);
    }

    public static boolean isAcousticEchoCancelerExcludedByUUID() {
        AudioEffect.Descriptor[] r0 = getAvailableEffects();
        int r1 = r0.length;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L11;
        AudioEffect.Descriptor r4 = r0[r3];
        if (r4.type.equals(AudioEffect.EFFECT_TYPE_AEC) == false) goto L10;
        if (r4.uuid.equals(AOSP_ACOUSTIC_ECHO_CANCELER) == false) goto L10;
        return true;
    L10:
        r3 = r3 + 1;
        goto L3
    L11:
        return false;
    }

    public static boolean isAcousticEchoCancelerSupported() {
        return isAcousticEchoCancelerEffectAvailable();
    }

    public static boolean isEffectTypeAvailable(UUID r5) {
        AudioEffect.Descriptor[] r0 = getAvailableEffects();
        if (r0 != null) goto L5;
        return false;
    L5:
        int r2 = r0.length;
        int r3 = 0;
    L6:
        if (r3 >= r2) goto L12;
        if (r0[r3].type.equals(r5) == true) goto L9;
        r3 = r3 + 1;
        goto L6
    L9:
        return true;
    L12:
        return false;
    }

    public static boolean isNoiseSuppressorBlacklisted() {
        List<String> r0 = WebRtcAudioUtils.getBlackListedModelsForNsUsage();
        String r1 = Build.MODEL;
        boolean r2 = r0.contains(r1);
        if (r2 == false) goto L5;
        Logging.w("WebRtcAudioEffects", r1 + " is blacklisted for HW NS usage!");
    L5:
        return r2;
    }

    public static boolean isNoiseSuppressorEffectAvailable() {
        return isEffectTypeAvailable(AudioEffect.EFFECT_TYPE_NS);
    }

    public static boolean isNoiseSuppressorExcludedByUUID() {
        AudioEffect.Descriptor[] r0 = getAvailableEffects();
        int r1 = r0.length;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L11;
        AudioEffect.Descriptor r4 = r0[r3];
        if (r4.type.equals(AudioEffect.EFFECT_TYPE_NS) == false) goto L10;
        if (r4.uuid.equals(AOSP_NOISE_SUPPRESSOR) == false) goto L10;
        return true;
    L10:
        r3 = r3 + 1;
        goto L3
    L11:
        return false;
    }

    public static boolean isNoiseSuppressorSupported() {
        return isNoiseSuppressorEffectAvailable();
    }

    public void enable(int r11) {
        Logging.d("WebRtcAudioEffects", "enable(audioSession=" + r11 + ")");
        boolean r2 = true;
        if (this.aec != null) goto L5;
        boolean r0 = true;
    L6:
        assertTrue(r0);
        if (this.ns != null) goto L9;
        boolean r1 = true;
    L10:
        assertTrue(r1);
        String r6 = "enabled";
        if (isAcousticEchoCancelerSupported() == false) goto L34;
        AcousticEchoCanceler r3 = AcousticEchoCanceler.create(r11);
        this.aec = r3;
        if (r3 == null) goto L32;
        boolean r4 = r3.getEnabled();
        if (this.shouldEnableAec == true) goto L17;
    L19:
        boolean r8 = false;
    L21:
        if (this.aec.setEnabled(r8) == 0) goto L23;
        Logging.e("WebRtcAudioEffects", "Failed to set the AcousticEchoCanceler state");
    L23:
        StringBuilder r9 = a.a("AcousticEchoCanceler: was ");
        if (r4 == false) goto L26;
        String r5 = "enabled";
    L27:
        r9.append(r5);
        r9.append(", enable: ");
        r9.append(r8);
        r9.append(", is now: ");
        if (this.aec.getEnabled() == false) goto L30;
        String r7 = "enabled";
    L31:
        r9.append(r7);
        Logging.d("WebRtcAudioEffects", r9.toString());
        goto L34
    L30:
        r7 = "disabled";
        goto L31
    L26:
        r5 = "disabled";
        goto L27
    L17:
        if (canUseAcousticEchoCanceler() == false) goto L19;
        r8 = true;
        goto L21
    L32:
        Logging.e("WebRtcAudioEffects", "Failed to create the AcousticEchoCanceler instance");
    L34:
        if (isNoiseSuppressorSupported() == false) goto L57;
        NoiseSuppressor r12 = NoiseSuppressor.create(r11);
        this.ns = r12;
        if (r12 == null) goto L55;
        boolean r13 = r12.getEnabled();
        if (this.shouldEnableNs == true) goto L40;
    L42:
        r2 = false;
    L44:
        if (this.ns.setEnabled(r2) == 0) goto L46;
        Logging.e("WebRtcAudioEffects", "Failed to set the NoiseSuppressor state");
    L46:
        StringBuilder r10 = a.a("NoiseSuppressor: was ");
        if (r13 == false) goto L49;
        String r14 = "enabled";
    L50:
        r10.append(r14);
        r10.append(", enable: ");
        r10.append(r2);
        r10.append(", is now: ");
        if (this.ns.getEnabled() == true) goto L54;
        r6 = "disabled";
    L54:
        r10.append(r6);
        Logging.d("WebRtcAudioEffects", r10.toString());
        return;
    L49:
        r14 = "disabled";
        goto L50
    L40:
        if (canUseNoiseSuppressor() == false) goto L42;
    L55:
        Logging.e("WebRtcAudioEffects", "Failed to create the NoiseSuppressor instance");
        return;
    L57:
        return;
    L9:
        r1 = false;
        goto L10
    L5:
        r0 = false;
        goto L6
    }

    public void release() {
        Logging.d("WebRtcAudioEffects", "release");
        AcousticEchoCanceler r0 = this.aec;
        if (r0 == null) goto L5;
        r0.release();
        this.aec = null;
    L5:
        NoiseSuppressor r1 = this.ns;
        if (r1 == null) goto L9;
        r1.release();
        this.ns = null;
        return;
    }

    public boolean setAEC(boolean r4) {
        Logging.d("WebRtcAudioEffects", "setAEC(" + r4 + ")");
        if (canUseAcousticEchoCanceler() == true) goto L7;
        Logging.w("WebRtcAudioEffects", "Platform AEC is not supported");
        this.shouldEnableAec = false;
        return false;
    L7:
        if (this.aec != null) goto L9;
    L12:
        this.shouldEnableAec = r4;
        return true;
    L9:
        if (r4 == this.shouldEnableAec) goto L12;
        Logging.e("WebRtcAudioEffects", "Platform AEC state can't be modified while recording");
        return false;
    }

    public boolean setNS(boolean r4) {
        Logging.d("WebRtcAudioEffects", "setNS(" + r4 + ")");
        if (canUseNoiseSuppressor() == true) goto L7;
        Logging.w("WebRtcAudioEffects", "Platform NS is not supported");
        this.shouldEnableNs = false;
        return false;
    L7:
        if (this.ns != null) goto L9;
    L12:
        this.shouldEnableNs = r4;
        return true;
    L9:
        if (r4 == this.shouldEnableNs) goto L12;
        Logging.e("WebRtcAudioEffects", "Platform NS state can't be modified while recording");
        return false;
    }
}
