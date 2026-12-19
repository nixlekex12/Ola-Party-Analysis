package com.yy.videoplayer.decoder;

import android.view.Surface;
import com.yy.videoplayer.e;
import com.yy.videoplayer.utils.n;
import java.text.SimpleDateFormat;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes10.dex */
public class VideoDecoderCenterExt {
    private static HardDecoderStaffVersion currentHardDecoderStaffVersion;
    private static SimpleDateFormat dateFormat;
    private static int mHardDecDirectRenderConfig;
    private static long mLength;
    private static long mTime;
    private static boolean mYUVDecodeMode;
    private static ConcurrentMap<Long, HardDecodeWay> streamIdDecoderMap;
    private static ConcurrentMap<Long, YLightweightVideoViewExt> streamIdViewMap;
    private static String videoStreamFile;

    public static final enum HardDecoderStaffVersion extends Enum<HardDecoderStaffVersion> {
        private static final /* synthetic */ HardDecoderStaffVersion[] $VALUES = null;
        public static final HardDecoderStaffVersion GPURENDER = null;
        public static final HardDecoderStaffVersion SIMPLIFIED = null;
        public static final HardDecoderStaffVersion YUVBUFFER = null;

        static {
            HardDecoderStaffVersion r0 = new HardDecoderStaffVersion("SIMPLIFIED", 0);
            SIMPLIFIED = r0;
            HardDecoderStaffVersion r1 = new HardDecoderStaffVersion("GPURENDER", 1);
            GPURENDER = r1;
            HardDecoderStaffVersion r3 = new HardDecoderStaffVersion("YUVBUFFER", 2);
            YUVBUFFER = r3;
            $VALUES = new HardDecoderStaffVersion[]{r0, r1, r3};
        }

        private HardDecoderStaffVersion(String r1, int r2) {
            super(r1, r2);
        }

        public static HardDecoderStaffVersion valueOf(String r1) {
            return (HardDecoderStaffVersion) Enum.valueOf(HardDecoderStaffVersion.class, r1);
        }

        public static HardDecoderStaffVersion[] values() {
            return (HardDecoderStaffVersion[]) $VALUES.clone();
        }
    }

    public static class VideoStreamType {
        public VideoStreamType() {
        }
    }

    static {
        streamIdDecoderMap = new ConcurrentHashMap();
        streamIdViewMap = new ConcurrentHashMap();
        videoStreamFile = null;
        dateFormat = null;
        mYUVDecodeMode = true;
        mHardDecDirectRenderConfig = 0;
        currentHardDecoderStaffVersion = HardDecoderStaffVersion.GPURENDER;
    }

    public VideoDecoderCenterExt() {
    }

    public static void ChooseHardDecoderStaff(HardDecoderStaffVersion r3) {
        n.e(null, "[Decoder ]", "ChooseHardDecoderStaff hardDecoderStaffVersion:" + r3);
        currentHardDecoderStaffVersion = r3;
    }

    public static void DeliverVideoConfig(long r7, int r9, byte[] r10, int r11, int r12, int r13) {
        n.e("VideoDecoderCenterExt", "[Decoder ]", "DeliverVideoConfig streamId:" + r7 + " streamType:" + r9 + " width:" + r11 + " height:" + r12 + " framerate:" + r13);
        updateHardDecodeWay(r7, r11, r12, r13);
        HardDecodeWay r14 = streamIdDecoderMap.get(Long.valueOf(r7));
        if (r10 == null) goto L5;
        mLength += (long) r10.length;
    L5:
        if (r14 != null) goto L7;
        n.c("VideoDecoderCenterExt", "[Decoder ]", "DeliverVideoConfig HardDecodeWay with streamId:" + r7 + " not found");
        return;
    L7:
        if (1 != r9) goto L10;
        String r8 = "video/hevc";
    L13:
        r14.onVideoConfig(r10, r11, r12, r8);
        return;
    L10:
        if (2 != r9) goto L12;
        r8 = "video/x-vnd.on2.vp8";
        goto L13
    L12:
        r8 = "video/avc";
        goto L13
    }

    public static long DeliverVideoData(long r0, long r2, byte[] r4, long r5, int r7, int[] r8, int r9) {
        notifyBiteRateInfo(r2, r4);
        HardDecodeWay r1 = streamIdDecoderMap.get(Long.valueOf(r2));
        if (r1 != null) goto L7;
        n.c("VideoDecoderCenterExt", "[Decoder ]", "HardDecodeWay with streamId:" + r2 + " not found");
        return 0;
    L7:
        return r1.onVideoDataArrived(r4, r5, new VideoConstant.ExtraData(r8, r9));
    }

    public static HardDecoderStaffVersion GetCurrentHardDecoderStaffVersion() {
        return currentHardDecoderStaffVersion;
    }

    public static HardDecodeWay GetNewHardDecodeWay() {
        n.e("VideoDecoderCenterExt", "[Decoder ]", "GetNewHardDecodeWay version:" + currentHardDecoderStaffVersion);
        if (currentHardDecoderStaffVersion != HardDecoderStaffVersion.SIMPLIFIED) goto L6;
        return new HardDecodeWaySimplified();
    L6:
        if (currentHardDecoderStaffVersion != HardDecoderStaffVersion.YUVBUFFER) goto L9;
        return new HardDecodeWayBuffer();
    L9:
        return new HardDecodeWayGpu();
    }

    public static boolean IsDecoderNeedReconfig(long r1) {
        HardDecodeWay r2 = streamIdDecoderMap.get(Long.valueOf(r1));
        if (r2 != null) goto L5;
        return false;
    L5:
        return r2.isDecoderNeedReconfig();
    }

    public static boolean IsHardDecoderAvailable(int r1) {
        if (1 == r1) goto L5;
        if (r1 != 0) goto L10;
        return H264DecRender.IsAvailable();
    L10:
        if (2 == r1) goto L12;
        return false;
    L12:
        return VP8DecRender.IsAvailable();
    L5:
        return H265DecRender.IsAvailable();
    }

    public static void Link(long r2, YLightweightVideoViewExt r4) {
        ConcurrentMap<Long, YLightweightVideoViewExt> r0 = streamIdViewMap;
        monitor-enter(r0);
        streamIdViewMap.put(Long.valueOf(r2), r4);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static void Unlink(long r2) {
        ConcurrentMap<Long, YLightweightVideoViewExt> r0 = streamIdViewMap;
        monitor-enter(r0);
        streamIdViewMap.remove(Long.valueOf(r2));     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static void VideoStreamEnd(long r4) {
        n.e("VideoDecoderCenterExt", "[Decoder ]", "VideoStreamEnd HardDecodeWay count:" + streamIdDecoderMap.size() + ", remove streamId:" + r4);
        HardDecodeWay r0 = streamIdDecoderMap.get(Long.valueOf(r4));
        if (r0 == null) goto L5;
        r0.onStreamEnd();
        r0.quit();
        streamIdDecoderMap.remove(Long.valueOf(r4));
        HardDecoderPool.ReturnDecoder(r0);
    L7:
        if (mYUVDecodeMode == false) goto L10;
        e.d().h(r4);
        return;
    L10:
        return;
    L5:
        n.c(null, "[Decoder ]", "VideoStreamEnd fatal error! HardDecodeWay not found, streamId:" + r4);
        goto L7
    }

    public static void VideoStreamStart(long r13, long r15, int r17, int r18, int r19, boolean r20, boolean r21, int r22, int r23) {
        HardDecodeWay r0 = createHardDecodeWayBy(r13, r15, r19, r20, r21);
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.getHardDecodeType() != HardDecoderStaffVersion.YUVBUFFER) goto L8;
        HardDecodeWayBuffer r1 = (HardDecodeWayBuffer) r0;
        r1.setYUVDecodeMode(mYUVDecodeMode);
        r1.setOnlyDecoded(r20);
        e.d().i(r15);
    L8:
        r0.setVideoIds(r13, r15);
        streamIdDecoderMap.put(Long.valueOf(r15), r0);
        if (1 != r17) goto L12;
        String r2 = "video/hevc";
    L15:
        r0.onCreateRenderAhead(r22, r23, r2);
        r0.start();
        n.e("VideoDecoderCenterExt", "[Decoder ]", "VideoStreamStart HardDecodeWay count:" + streamIdDecoderMap.size() + ", userGroupId:" + r13 + ", streamId:" + r15 + ", fps:" + r19 + ", onlyDecoded:" + r20 + ", isHDRStream:" + r21 + " used:" + r0);
        YLightweightVideoViewExt r3 = streamIdViewMap.get(Long.valueOf(r15));
        if (r3 == null) goto L19;
        r3.HoldDecoderStaff(r0);
        return;
    L19:
        return;
    L12:
        if (2 != r17) goto L14;
        r2 = "video/x-vnd.on2.vp8";
        goto L15
    L14:
        r2 = "video/avc";
        goto L15
    }

    private static HardDecodeWay createHardDecodeWayBy(long r6, long r8, int r10, boolean r11, boolean r12) {
        if (r12 == false) goto L14;
        boolean r13 = YYVideoLibMgr.instance().isSupportHEVCMainHDR10();
        boolean r14 = YYVideoLibMgr.instance().isSupportSurfaceTextureHDR();
        if (r13 == true) goto L8;
        if (r14 == true) goto L8;
        YYVideoLibMgr.instance().onHardwareDecodeErrorNotify(r6, r8, 1);
        n.d("VideoDecoderCenterExt", "VideoDecoderCenterExt", "createHardDecodeWayBy HDRStream support error. userGroupId = %d, streamId = %d", new Object[]{Long.valueOf(r6), Long.valueOf(r8)});
        return null;
    L8:
        if (r13 == false) goto L12;
        return HardDecoderPool.BorrowOrCreateDecoderByType(HardDecoderStaffVersion.SIMPLIFIED);
    L12:
        return HardDecoderPool.BorrowOrCreateDecoderByType(HardDecoderStaffVersion.GPURENDER);
    L14:
        if (r10 < 40) goto L18;
        return HardDecoderPool.BorrowOrCreateDecoderByType(HardDecoderStaffVersion.SIMPLIFIED);
    L18:
        return HardDecoderPool.BorrowOrCreateDecoderByType(HardDecoderStaffVersion.YUVBUFFER);
    }

    public static void deInit() {
        if (streamIdDecoderMap.size() == 0) goto L10;
        Iterator<Map.Entry<Long, HardDecodeWay>> r0 = streamIdDecoderMap.entrySet().iterator();
    L6:
        if (r0.hasNext() == false) goto L8;
        HardDecodeWay r1 = r0.next().getValue();
        r1.onStreamEnd();
        r1.quit();
        goto L6
    L8:
        streamIdDecoderMap.clear();
    L10:
        if (streamIdViewMap.size() == 0) goto L19;
        Iterator<Map.Entry<Long, YLightweightVideoViewExt>> r2 = streamIdViewMap.entrySet().iterator();
    L13:
        if (r2.hasNext() == false) goto L15;
        YLightweightVideoViewExt r3 = r2.next().getValue();
        goto L13
    L15:
        streamIdViewMap.clear();
        return;
    }

    public static HardDecodeWay getDecoderStaff(long r1) {
        return streamIdDecoderMap.get(Long.valueOf(r1));
    }

    public static HardDecodeWay getHardDecodeWay(long r1) {
        return streamIdDecoderMap.get(Long.valueOf(r1));
    }

    public static int getRenderRendType(long r1) {
        HardDecodeWay r2 = streamIdDecoderMap.get(Long.valueOf(r1));
        if ((r2 instanceof HardDecodeWaySimplified) == false) goto L7;
        return 2;
    L7:
        if ((r2 instanceof HardDecodeWayGpu) == false) goto L11;
        return 1;
    L11:
        if ((r2 instanceof HardDecodeWayBuffer) == false) goto L14;
        return 0;
    L14:
        return -1;
    }

    public static Surface getRenderSurface(long r2) {
        ConcurrentMap<Long, YLightweightVideoViewExt> r0 = streamIdViewMap;
        monitor-enter(r0);
        YLightweightVideoViewExt r3 = streamIdViewMap.get(Long.valueOf(r2));     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        if (r3 != null) goto L10;
        return null;
    L10:
        return r3.getRenderSurface();
    L11:
        th = move-exception;
        throw th;
    }

    public static boolean isRenderRendTypeCorrectOnHDRMethod(long r3) {
        HardDecodeWay r4 = streamIdDecoderMap.get(Long.valueOf(r3));
        boolean r5 = YYVideoLibMgr.instance().isSupportHEVCMainHDR10();
        boolean r0 = YYVideoLibMgr.instance().isSupportSurfaceTextureHDR();
        if (r5 == true) goto L5;
    L7:
        if (r5 == true) goto L12;
        if (r0 == false) goto L12;
        if ((r4 instanceof HardDecodeWayGpu) == false) goto L12;
        return true;
    L12:
        return false;
    L5:
        if ((r4 instanceof HardDecodeWaySimplified) == false) goto L7;
        return true;
    }

    private static HardDecodeWay newHardDecoderWaySimple() {
        n.e(null, "[Decoder ]", "resetHardDecoderWay to Simplify");
        HardDecodeWaySimplified r0 = new HardDecodeWaySimplified();
        r0.start();
        return r0;
    }

    private static void notifyBiteRateInfo(long r6, byte[] r8) {
        if (r8 == null) goto L5;
        mLength += (long) r8.length;
    L5:
        if (mTime != 0) goto L7;
        mTime = System.currentTimeMillis();
    L7:
        long r0 = System.currentTimeMillis() - mTime;
        if (r0 <= 10000) goto L11;
        float r9 = ((mLength / r0) * 1000) * 8;
        StateMonitor.instance();
        StateMonitor.NotifyBiteRateInfo(r6, (int) r9);
        mLength = 0;
        mTime = System.currentTimeMillis();
        return;
    }

    public static boolean setOnlyDecoded(long r1, boolean r3) {
        HardDecodeWay r2 = streamIdDecoderMap.get(Long.valueOf(r1));
        if (r2 != null) goto L5;
        return false;
    L5:
        if ((r2 instanceof HardDecodeWayBuffer) == false) goto L10;
        ((HardDecodeWayBuffer) r2).setOnlyDecoded(r3);
        return true;
    L10:
        return false;
    }

    private static void updateHardDecodeWay(long r5, int r7, int r8, int r9) {
        int r10 = YYVideoLibMgr.instance().getHardDirectRender();
        mHardDecDirectRenderConfig = r10;
        if (r10 <= 0) goto L22;
        HardDecodeWay r11 = streamIdDecoderMap.get(Long.valueOf(r5));
        if (r7 < 720) goto L7;
        if (r8 < 1280) goto L7;
    L10:
        if ((r11 instanceof HardDecodeWaySimplified) == true) goto L18;
        HardDecoderStaffVersion r12 = HardDecoderStaffVersion.SIMPLIFIED;
    L12:
        r11 = HardDecoderPool.BorrowOrCreateDecoderByType(r12);
        n.e("VideoDecoderCenterExt", "[Decoder ]", "reset HardDecoderWay to Simplify");
    L18:
        streamIdDecoderMap.put(Long.valueOf(r5), r11);
        r11.setVideoIds(0, r5);
        YLightweightVideoViewExt r6 = streamIdViewMap.get(Long.valueOf(r5));
        if (r6 == null) goto L23;
        r6.HoldDecoderStaff(r11);
        return;
    L23:
        return;
    L7:
        if (r7 < 1280) goto L14;
        if (r8 >= 720) goto L10;
    L14:
        if (mYUVDecodeMode == false) goto L18;
        if ((r11 instanceof HardDecodeWayBuffer) == true) goto L18;
        r12 = HardDecoderStaffVersion.YUVBUFFER;
        goto L12
    }
}
