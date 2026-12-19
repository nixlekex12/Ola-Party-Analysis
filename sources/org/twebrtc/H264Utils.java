package org.twebrtc;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
public class H264Utils {
    public static boolean BFRAME_ENABLED;
    public static VideoCodecInfo DEFAULT_H264_BASELINE_PROFILE_CODEC;
    public static VideoCodecInfo DEFAULT_H264_HIGH_PROFILE_CODEC;

    static {
        DEFAULT_H264_BASELINE_PROFILE_CODEC = new VideoCodecInfo("H264", getDefaultH264Params(false));
        DEFAULT_H264_HIGH_PROFILE_CODEC = new VideoCodecInfo("H264", getDefaultH264Params(true));
    }

    public H264Utils() {
    }

    public static void enableBFrame(boolean r0) {
        BFRAME_ENABLED = r0;
    }

    public static Map<String, String> getDefaultH264Params(boolean r3) {
        HashMap r0 = new HashMap();
        r0.put("level-asymmetry-allowed", "1");
        r0.put("packetization-mode", "1");
        if (r3 == false) goto L5;
        String r4 = "640c1f";
    L6:
        r0.put("profile-level-id", r4);
        if (isBFrameEnabled() == false) goto L9;
        r0.put("bframe-enabled", "1");
    L9:
        return r0;
    L5:
        r4 = "42e01f";
        goto L6
    }

    public static boolean isBFrameEnabled() {
        return BFRAME_ENABLED;
    }

    public static boolean isSameH264Profile(Map<String, String> r0, Map<String, String> r1) {
        return nativeIsSameH264Profile(r0, r1);
    }

    public static native boolean nativeIsSameH264Profile(Map<String, String> r0, Map<String, String> r1);
}
