package org.twebrtc;

import android.annotation.TargetApi;
import android.media.MediaCodecInfo;
import android.os.Build;
import androidx.annotation.Nullable;
import com.applovin.impl.hy;
import com.applovin.impl.jy;
import com.huawei.hms.adapter.internal.AvailableCode;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
public class MediaCodecUtils {
    public static final int[] DECODER_COLOR_FORMATS = null;
    public static final int[] ENCODER_COLOR_FORMATS = null;
    public static final String[] SOFTWARE_IMPLEMENTATION_PREFIXES = null;
    public static final int[] TEXTURE_COLOR_FORMATS = null;

    /* JADX INFO: renamed from: org.twebrtc.MediaCodecUtils$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$org$twebrtc$VideoCodecMimeType = null;

        static {
            int[] r0 = new int[VideoCodecMimeType.values().length];
            $SwitchMap$org$twebrtc$VideoCodecMimeType = r0;
            r0[VideoCodecMimeType.VP8.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            $SwitchMap$org$twebrtc$VideoCodecMimeType[VideoCodecMimeType.VP9.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            $SwitchMap$org$twebrtc$VideoCodecMimeType[VideoCodecMimeType.H265.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            $SwitchMap$org$twebrtc$VideoCodecMimeType[VideoCodecMimeType.H264.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    static {
        SOFTWARE_IMPLEMENTATION_PREFIXES = new String[]{"OMX.google.", "OMX.SEC.", "c2.android."};
        DECODER_COLOR_FORMATS = new int[]{19, 21, 2141391872, 2141391873, 2141391874, 2141391875, 2141391876};
        ENCODER_COLOR_FORMATS = new int[]{19, 21, 2141391872, 2141391876};
        TEXTURE_COLOR_FORMATS = new int[]{2130708361};
    }

    public MediaCodecUtils() {
    }

    public static boolean codecSupportsType(MediaCodecInfo r5, VideoCodecMimeType r6) {
        String[] r7 = r5.getSupportedTypes();
        int r0 = r7.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L9;
        String r3 = r7[r2];
        if (r6.mimeType().equals(r3) == true) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    public static Map<String, String> getCodecProperties(VideoCodecMimeType r2, boolean r3) {
        int r0 = r2.ordinal();
        if (r0 == 0) goto L20;
        if (r0 == 1) goto L20;
        if (r0 == 3) goto L18;
        if (r0 != 4) goto L16;
        HashMap r4 = new HashMap();
        if (H264Utils.isBFrameEnabled() == false) goto L13;
        r4.put("bframe-enabled", "1");
    L13:
        r4.put("packetization-mode", "1");
        return r4;
    L16:
        throw new IllegalArgumentException("Unsupported codec: " + r2);
    L18:
        return H264Utils.getDefaultH264Params(r3);
    L20:
        return new HashMap();
    }

    public static boolean isHardwareAccelerated(MediaCodecInfo r2) {
        if (Build.VERSION.SDK_INT < 29) goto L7;
        return isHardwareAcceleratedQOrHigher(r2);
    L7:
        return !isSoftwareOnly(r2);
    }

    @TargetApi(AvailableCode.HMS_IS_SPOOF)
    public static boolean isHardwareAcceleratedQOrHigher(MediaCodecInfo r0) {
        return hy.a(r0);
    }

    public static boolean isSoftwareOnly(MediaCodecInfo r5) {
        if (Build.VERSION.SDK_INT >= 29) goto L5;
        String r6 = r5.getName();
        String[] r0 = SOFTWARE_IMPLEMENTATION_PREFIXES;
        int r1 = r0.length;
        int r3 = 0;
    L7:
        if (r3 >= r1) goto L13;
        if (r6.startsWith(r0[r3]) == true) goto L10;
        r3 = r3 + 1;
        goto L7
    L10:
        return true;
    L13:
        return false;
    L5:
        return isSoftwareOnlyQOrHigher(r5);
    }

    @TargetApi(AvailableCode.HMS_IS_SPOOF)
    public static boolean isSoftwareOnlyQOrHigher(MediaCodecInfo r0) {
        return jy.a(r0);
    }

    @Nullable
    public static Integer selectColorFormat(int[] r8, MediaCodecInfo.CodecCapabilities r9) {
        int r0 = r8.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L12;
        int r3 = r8[r2];
        int[] r4 = r9.colorFormats;
        int r5 = r4.length;
        int r6 = 0;
    L5:
        if (r6 >= r5) goto L11;
        int r7 = r4[r6];
        if (r7 == r3) goto L9;
        r6 = r6 + 1;
        goto L5
    L9:
        return Integer.valueOf(r7);
    L11:
        r2 = r2 + 1;
        goto L3
    L12:
        return null;
    }
}
