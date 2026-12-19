package com.ycloud.player;

import android.annotation.TargetApi;
import android.media.MediaCodecInfo;
import android.text.TextUtils;
import android.util.Log;
import com.yy.appbase.unifyconfig.config.ChangedBindAccount;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes4.dex */
public class IjkMediaCodecInfo {
    public static int RANK_ACCEPTABLE = 700;
    public static int RANK_LAST_CHANCE = 600;
    public static int RANK_MAX = 1000;
    public static int RANK_NON_STANDARD = 100;
    public static int RANK_NO_SENSE = 0;
    public static int RANK_SECURE = 300;
    public static int RANK_SOFTWARE = 200;
    public static int RANK_TESTED = 800;
    private static Map<String, Integer> sKnownCodecList;
    public MediaCodecInfo mCodecInfo;
    public String mMimeType;
    public int mRank;

    static {
    }

    public IjkMediaCodecInfo() {
    }

    private static synchronized Map<String, Integer> getKnownCodecList() {
        monitor-enter(IjkMediaCodecInfo.class);
        Map<String, Integer> r1 = sKnownCodecList;     // Catch: Throwable -> L11
        if (r1 == null) goto L8;
        monitor-exit(IjkMediaCodecInfo.class);
        return r1;
    L8:
        TreeMap r2 = new TreeMap(String.CASE_INSENSITIVE_ORDER);     // Catch: Throwable -> L11
        sKnownCodecList = r2;     // Catch: Throwable -> L11
        r2.put("OMX.Nvidia.h264.decode", Integer.valueOf(RANK_TESTED));     // Catch: Throwable -> L11
        sKnownCodecList.put("OMX.Nvidia.h264.decode.secure", Integer.valueOf(RANK_SECURE));     // Catch: Throwable -> L11
        sKnownCodecList.put("OMX.Intel.hw_vd.h264", Integer.valueOf(RANK_TESTED + 1));     // Catch: Throwable -> L11
        sKnownCodecList.put("OMX.Intel.VideoDecoder.AVC", Integer.valueOf(RANK_TESTED));     // Catch: Throwable -> L11
        sKnownCodecList.put("OMX.qcom.video.decoder.avc", Integer.valueOf(RANK_TESTED));     // Catch: Throwable -> L11
        sKnownCodecList.put("OMX.ittiam.video.decoder.avc", Integer.valueOf(RANK_NO_SENSE));     // Catch: Throwable -> L11
        sKnownCodecList.put("OMX.SEC.avc.dec", Integer.valueOf(RANK_TESTED));     // Catch: Throwable -> L11
        sKnownCodecList.put("OMX.SEC.AVC.Decoder", Integer.valueOf(RANK_TESTED - 1));     // Catch: Throwable -> L11
        sKnownCodecList.put("OMX.SEC.avcdec", Integer.valueOf(RANK_TESTED - 2));     // Catch: Throwable -> L11
        sKnownCodecList.put("OMX.SEC.avc.sw.dec", Integer.valueOf(RANK_SOFTWARE));     // Catch: Throwable -> L11
        sKnownCodecList.put("OMX.Exynos.avc.dec", Integer.valueOf(RANK_TESTED));     // Catch: Throwable -> L11
        sKnownCodecList.put("OMX.Exynos.AVC.Decoder", Integer.valueOf(RANK_TESTED - 1));     // Catch: Throwable -> L11
        sKnownCodecList.put("OMX.k3.video.decoder.avc", Integer.valueOf(RANK_TESTED));     // Catch: Throwable -> L11
        sKnownCodecList.put("OMX.IMG.MSVDX.Decoder.AVC", Integer.valueOf(RANK_TESTED));     // Catch: Throwable -> L11
        sKnownCodecList.put("OMX.TI.DUCATI1.VIDEO.DECODER", Integer.valueOf(RANK_TESTED));     // Catch: Throwable -> L11
        sKnownCodecList.put("OMX.rk.video_decoder.avc", Integer.valueOf(RANK_TESTED));     // Catch: Throwable -> L11
        sKnownCodecList.put("OMX.amlogic.avc.decoder.awesome", Integer.valueOf(RANK_TESTED));     // Catch: Throwable -> L11
        sKnownCodecList.put("OMX.MARVELL.VIDEO.HW.CODA7542DECODER", Integer.valueOf(RANK_TESTED));     // Catch: Throwable -> L11
        sKnownCodecList.put("OMX.MARVELL.VIDEO.H264DECODER", Integer.valueOf(RANK_SOFTWARE));     // Catch: Throwable -> L11
        sKnownCodecList.remove("OMX.BRCM.vc4.decoder.avc");     // Catch: Throwable -> L11
        sKnownCodecList.remove("OMX.brcm.video.h264.hw.decoder");     // Catch: Throwable -> L11
        sKnownCodecList.remove("OMX.brcm.video.h264.decoder");     // Catch: Throwable -> L11
        sKnownCodecList.remove("OMX.ST.VFM.H264Dec");     // Catch: Throwable -> L11
        sKnownCodecList.remove("OMX.allwinner.video.decoder.avc");     // Catch: Throwable -> L11
        sKnownCodecList.remove("OMX.MS.AVC.Decoder");     // Catch: Throwable -> L11
        sKnownCodecList.remove("OMX.hantro.81x0.video.decoder");     // Catch: Throwable -> L11
        sKnownCodecList.remove("OMX.hisi.video.decoder");     // Catch: Throwable -> L11
        sKnownCodecList.remove("OMX.cosmo.video.decoder.avc");     // Catch: Throwable -> L11
        sKnownCodecList.remove("OMX.duos.h264.decoder");     // Catch: Throwable -> L11
        sKnownCodecList.remove("OMX.bluestacks.hw.decoder");     // Catch: Throwable -> L11
        sKnownCodecList.put("OMX.google.h264.decoder", Integer.valueOf(RANK_SOFTWARE));     // Catch: Throwable -> L11
        sKnownCodecList.put("OMX.google.h264.lc.decoder", Integer.valueOf(RANK_SOFTWARE));     // Catch: Throwable -> L11
        sKnownCodecList.put("OMX.k3.ffmpeg.decoder", Integer.valueOf(RANK_SOFTWARE));     // Catch: Throwable -> L11
        sKnownCodecList.put("OMX.ffmpeg.video.decoder", Integer.valueOf(RANK_SOFTWARE));     // Catch: Throwable -> L11
        Map<String, Integer> r3 = sKnownCodecList;     // Catch: Throwable -> L11
        monitor-exit(IjkMediaCodecInfo.class);
        return r3;
    L11:
        th = move-exception;
        throw th;
    }

    public static String getLevelName(int r1) {
        if (r1 != 1) goto L5;
        return "1";
    L5:
        if (r1 == 2) goto L39;
        switch(r1) {
            case 4: goto L37;
            case 8: goto L35;
            case 16: goto L33;
            case 32: goto L31;
            case 64: goto L29;
            case 128: goto L27;
            case 256: goto L25;
            case 512: goto L23;
            case 1024: goto L21;
            case 2048: goto L19;
            case 4096: goto L17;
            case 8192: goto L15;
            case 16384: goto L13;
            case 32768: goto L11;
            case 65536: goto L9;
            default: goto L7;
        };
    L7:
        return "0";
    L9:
        return "52";
    L11:
        return "51";
    L13:
        return "5";
    L15:
        return "42";
    L17:
        return "41";
    L19:
        return "4";
    L21:
        return "32";
    L23:
        return "31";
    L25:
        return "3";
    L27:
        return "22";
    L29:
        return "21";
    L31:
        return "2";
    L33:
        return "13";
    L35:
        return "12";
    L37:
        return "11";
    L39:
        return "1b";
    }

    public static String getProfileLevelName(int r4, int r5) {
        return String.format(Locale.US, " %s Profile Level %s (%d,%d)", new Object[]{getProfileName(r4), getLevelName(r5), Integer.valueOf(r4), Integer.valueOf(r5)});
    }

    public static String getProfileName(int r1) {
        if (r1 != 1) goto L5;
        return "Baseline";
    L5:
        if (r1 != 2) goto L7;
        return "Main";
    L7:
        if (r1 != 4) goto L9;
        return "Extends";
    L9:
        if (r1 != 8) goto L11;
        return "High";
    L11:
        if (r1 != 16) goto L13;
        return "High10";
    L13:
        if (r1 != 32) goto L15;
        return "High422";
    L15:
        if (r1 == 64) goto L18;
        return ChangedBindAccount.PayPlatform.UNKNOWN;
    L18:
        return "High444";
    }

    @TargetApi(16)
    public static IjkMediaCodecInfo setupCandidate(MediaCodecInfo r3, String r4) {
        if (r3 == null) goto L42;
        String r1 = r3.getName();
        if (TextUtils.isEmpty(r1) == false) goto L7;
        return null;
    L7:
        String r0 = r1.toLowerCase(Locale.US);
        if (r0.startsWith("omx.") == true) goto L11;
        int r2 = RANK_NON_STANDARD;
    L40:
        IjkMediaCodecInfo r5 = new IjkMediaCodecInfo();
        r5.mCodecInfo = r3;
        r5.mRank = r2;
        r5.mMimeType = r4;
        return r5;
    L11:
        if (r0.startsWith("omx.pv") == false) goto L14;
    L12:
        r2 = RANK_SOFTWARE;
        goto L40
    L14:
        if (r0.startsWith("omx.google.") == true) goto L12;
        if (r0.startsWith("omx.ffmpeg.") == true) goto L12;
        if (r0.startsWith("omx.k3.ffmpeg.") == true) goto L12;
        if (r0.startsWith("omx.avcodec.") == true) goto L12;
        if (r0.startsWith("omx.ittiam.") == false) goto L29;
        r2 = RANK_NO_SENSE;
        goto L40
    L29:
        if (r0.startsWith("omx.mtk.") == false) goto L31;
        r2 = RANK_TESTED;
        goto L40
    L31:
        Integer r6 = getKnownCodecList().get(r0);
        if (r6 == null) goto L44;
        r2 = r6.intValue();
        goto L40
    L44:
    L39:
        r2 = RANK_LAST_CHANCE;
        goto L40
    L35:
        if (r3.getCapabilitiesForType(r4) == null) goto L37;
        r2 = RANK_ACCEPTABLE;     // Catch: Throwable -> L39
    L43:
        goto L40
    L37:
        r2 = RANK_LAST_CHANCE;     // Catch: Throwable -> L39
        goto L43
    L42:
        return null;
    }

    @TargetApi(16)
    public void dumpProfileLevels(String r9) {
        MediaCodecInfo.CodecCapabilities r10 = this.mCodecInfo.getCapabilitiesForType(r9);     // Catch: Throwable -> L17
        if (r10 == null) goto L14;
        MediaCodecInfo.CodecProfileLevel[] r11 = r10.profileLevels;     // Catch: Throwable -> L17
        if (r11 == null) goto L14;
        int r2 = r11.length;     // Catch: Throwable -> L17
        int r3 = 0;
        int r4 = 0;
        int r5 = 0;
    L8:
        if (r3 >= r2) goto L15;
        MediaCodecInfo.CodecProfileLevel r6 = r11[r3];     // Catch: Throwable -> L17
        if (r6 == null) goto L13;
        r4 = Math.max(r4, r6.profile);     // Catch: Throwable -> L17
        r5 = Math.max(r5, r6.level);     // Catch: Throwable -> L17
    L13:
        r3 = r3 + 1;     // Catch: Throwable -> L17
    L15:
        Log.i("IjkMediaCodecInfo", String.format(Locale.US, "%s", new Object[]{getProfileLevelName(r4, r5)}));     // Catch: Throwable -> L17
        return;
    L14:
        r4 = 0;
        r5 = 0;
    L17:
        Log.i("IjkMediaCodecInfo", "profile-level: exception");
    }
}
