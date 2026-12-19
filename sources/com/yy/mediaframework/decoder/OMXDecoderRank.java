package com.yy.mediaframework.decoder;

import android.annotation.TargetApi;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.mediaframework.utils.YMFLog;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes8.dex */
public class OMXDecoderRank {
    private static OMXDecoderRank mInstance;
    private DecoderInfo mBestDecoder;
    private boolean mBestDecoderInitialized;
    private Map<String, Integer> mKnownCodecList;

    public static class DecoderInfo {
        private String mName;
        private int mRank;

        public DecoderInfo(String r1, int r2) {
            this.mName = r1;
            this.mRank = r2;
        }

        public String name() {
            return this.mName;
        }

        public int rank() {
            return this.mRank;
        }
    }

    private OMXDecoderRank() {
        init();
    }

    private void init() {
        TreeMap r0 = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        this.mKnownCodecList = r0;
        r0.put("OMX.qcom.video.decoder.avc", 500);
        this.mKnownCodecList.put("OMX.ittiam.video.decoder.avc", 0);
        this.mKnownCodecList.put("OMX.MTK.VIDEO.DECODER.AVC", 500);
        this.mKnownCodecList.put("OMX.IMG.MSVDX.Decoder.AVC", 500);
        this.mKnownCodecList.put("OMX.k3.video.decoder.avc", 500);
        this.mKnownCodecList.put("OMX.Nvidia.h264.decode", 500);
        this.mKnownCodecList.put("OMX.Nvidia.h264.decode.secure", 300);
        this.mKnownCodecList.put("OMX.Exynos.avc.dec", 500);
        this.mKnownCodecList.put("OMX.Exynos.AVC.Decoder", 499);
        this.mKnownCodecList.put("OMX.MARVELL.VIDEO.HW.CODA7542DECODER", 500);
        this.mKnownCodecList.put("OMX.MARVELL.VIDEO.HW.HANTRODECODER", 500);
        this.mKnownCodecList.put("OMX.SEC.avc.dec", 500);
        this.mKnownCodecList.put("OMX.SEC.AVC.Decoder", 499);
        this.mKnownCodecList.put("OMX.SEC.avcdec", 498);
        Map<String, Integer> r1 = this.mKnownCodecList;
        Integer r3 = Integer.valueOf(CrashConfig.DEFAULT_MAX_NO_OF_LINES);
        r1.put("OMX.SEC.avc.sw.dec", r3);
        this.mKnownCodecList.put("OMX.Intel.VideoDecoder.AVC", 500);
        this.mKnownCodecList.put("OMX.Intel.hw_vd.h264", 501);
        this.mKnownCodecList.put("OMX.rk.video_decoder.avc", 500);
        this.mKnownCodecList.put("OMX.TI.DUCATI1.VIDEO.DECODER", 500);
        this.mKnownCodecList.put("OMX.amlogic.avc.decoder.awesome", 500);
        this.mKnownCodecList.put("OMX.ffmpeg.h264.decoder", r3);
        this.mKnownCodecList.put("OMX.bluestacks.hw.decoder", 0);
        this.mKnownCodecList.remove("OMX.hantro.81x0.video.decoder");
        this.mKnownCodecList.remove("OMX.sprd.h264.decoder");
        this.mKnownCodecList.remove("OMX.BRCM.vc4.decoder.avc");
        this.mKnownCodecList.remove("OMX.allwinner.video.decoder.avc");
        this.mKnownCodecList.remove("OMX.brcm.video.h264.hw.decoder");
        this.mKnownCodecList.remove("OMX.ST.VFM.H264Dec");
        this.mKnownCodecList.remove("OMX.Action.Video.Decoder");
        this.mKnownCodecList.remove("OMX.MS.AVC.Decoder");
        this.mKnownCodecList.remove("OMX.hisi.video.decoder");
        this.mKnownCodecList.remove("OMX.Infotm.Video.Decoder");
        this.mKnownCodecList.remove("OMX.NU.Video.Decoder");
        this.mKnownCodecList.remove("OMX.brcm.video.h264.decoder");
        this.mKnownCodecList.remove("OMX.hisi.video.decoder.avc");
        this.mKnownCodecList.put("OMX.google.h264.decoder", r3);
        this.mKnownCodecList.put("OMX.google.h264.lc.decoder", r3);
        this.mKnownCodecList.put("OMX.k3.ffmpeg.decoder", r3);
        this.mKnownCodecList.put("OMX.ffmpeg.video.decoder", r3);
        this.mKnownCodecList.put("OMX.sprd.soft.h264.decoder", r3);
        YMFLog.info(this, "[Decoder ]", "OMXDecoderRank knownCodecList:" + Arrays.toString(this.mKnownCodecList.keySet().toArray()));
    }

    public static synchronized OMXDecoderRank instance() {
        monitor-enter(OMXDecoderRank.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (mInstance != null) goto L7;
        mInstance = new OMXDecoderRank();     // Catch: Throwable -> L10
    L7:
        OMXDecoderRank r1 = mInstance;     // Catch: Throwable -> L10
        monitor-exit(OMXDecoderRank.class);
        return r1;
    }

    @TargetApi(16)
    private boolean isSupportMime(MediaCodecInfo r4, String r5) {
        String[] r6 = r4.getSupportedTypes();
        int r1 = 0;
    L4:
        if (r1 >= r6.length) goto L10;
        if (r5.equalsIgnoreCase(r6[r1]) == true) goto L7;
        r1 = r1 + 1;
        goto L4
    L7:
        return true;
    L10:
        return false;
    }

    @TargetApi(16)
    public DecoderInfo getBestDecoder() {
        if (this.mBestDecoderInitialized == false) goto L26;
        return this.mBestDecoder;
    L26:
        YMFLog.debug(this, "[Decoder ]", "OMXDecoderRank Codec supported count:" + MediaCodecList.getCodecCount());     // Catch: Throwable -> L23
        int r2 = MediaCodecList.getCodecCount() - 1;     // Catch: Throwable -> L23
        DecoderInfo r5 = null;
        int r6 = 400;
    L8:
        if (r2 < 0) goto L21;
        MediaCodecInfo r7 = MediaCodecList.getCodecInfoAt(r2);     // Catch: Throwable -> L23
        if (r7.isEncoder() == false) goto L13;
    L20:
        r2 = r2 - 1;     // Catch: Throwable -> L23
        goto L8
    L13:
        if (isSupportMime(r7, "video/avc") == false) goto L20;
        DecoderInfo r8 = instance().getRank(r7.getName());     // Catch: Throwable -> L23
        int r9 = r8.rank();     // Catch: Throwable -> L23
        YMFLog.debug(this, "[Decoder ]", "OMXDecoderRank codec:%s, rank:%d", new Object[]{r7.getName(), Integer.valueOf(r9)});     // Catch: Throwable -> L23
        if (r9 < 400) goto L20;
        if (r9 < r6) goto L20;
        YMFLog.info(this, "[Decoder ]", "OMXDecoderRank codec match:%s, rank:%d", new Object[]{r7.getName(), Integer.valueOf(r9)});     // Catch: Throwable -> L23
        r5 = r8;
        r6 = r9;
        goto L20
    L21:
        this.mBestDecoder = r5;     // Catch: Throwable -> L23
        this.mBestDecoderInitialized = true;     // Catch: Throwable -> L23
        return r5;
    L23:
        th = move-exception;
        YMFLog.error(this, "[Decoder ]", "OMXDecoderRank getBestDecoder exception:" + th.getMessage());
        return null;
    }

    @TargetApi(16)
    public DecoderInfo getBestH265Decoder() {
        if (this.mBestDecoderInitialized == false) goto L22;
        return this.mBestDecoder;
    L22:
        YMFLog.debug(this, "[Decoder ]", "OMXDecoderRank Codec supported count:" + MediaCodecList.getCodecCount());     // Catch: Throwable -> L19
        int r2 = MediaCodecList.getCodecCount() - 1;     // Catch: Throwable -> L19
        DecoderInfo r4 = null;
    L8:
        if (r2 < 0) goto L17;
        MediaCodecInfo r5 = MediaCodecList.getCodecInfoAt(r2);     // Catch: Throwable -> L19
        if (r5.isEncoder() == false) goto L13;
    L16:
        r2 = r2 - 1;     // Catch: Throwable -> L19
        goto L8
    L13:
        if (isSupportMime(r5, "video/hevc") == false) goto L16;
        r4 = instance().getRank(r5.getName());     // Catch: Throwable -> L19
        YMFLog.info(this, "[Decoder ]", "OMXDecoderRank codec match:%s", new Object[]{r5.getName()});     // Catch: Throwable -> L19
        goto L16
    L17:
        this.mBestDecoder = r4;     // Catch: Throwable -> L19
        this.mBestDecoderInitialized = true;     // Catch: Throwable -> L19
        return r4;
    L19:
        th = move-exception;
        YMFLog.error(this, "[Decoder ]", "OMXDecoderRank getBestDecoder exception:" + th.getMessage());
        return null;
    }

    public DecoderInfo getRank(String r5) {
        int r0 = 0;
        if (r5 == null) goto L35;
        if ("".equals(r5) == true) goto L35;
        String r1 = r5.toLowerCase(Locale.US);
        if (r1.startsWith("omx.") == true) goto L11;
        r0 = 100;
    L33:
        return new DecoderInfo(r5, r0);
    L11:
        if (r1.startsWith("omx.pv") == false) goto L14;
    L12:
        r0 = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
        goto L33
    L14:
        if (r1.startsWith("omx.google.") == true) goto L12;
        if (r1.startsWith("omx.ffmpeg.") == true) goto L12;
        if (r1.startsWith("omx.k3.ffmpeg.") == true) goto L12;
        if (r1.startsWith("omx.avcodec.") == true) goto L12;
        if (r1.startsWith("omx.ittiam.") == true) goto L33;
        Integer r2 = this.mKnownCodecList.get(r1);
        if (r2 == null) goto L31;
        r0 = r2.intValue();
        goto L33
    L31:
        r0 = 400;
    L35:
        return new DecoderInfo(r5, 0);
    }
}
