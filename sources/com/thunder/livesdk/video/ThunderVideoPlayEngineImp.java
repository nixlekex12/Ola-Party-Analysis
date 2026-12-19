package com.thunder.livesdk.video;

import android.os.Handler;
import android.os.HandlerThread;
import com.thunder.livesdk.ThunderMultiVideoViewParam;
import com.thunder.livesdk.helper.ThunderNative;
import com.thunder.livesdk.log.ThunderLog;
import com.yy.videoplayer.VideoDecodeEventNotify;
import com.yy.videoplayer.VideoPlayer;
import com.yy.videoplayer.VideoRenderNotify;
import com.yy.videoplayer.codecrank.YYCodecRank;
import com.yy.videoplayer.decoder.YYVideoLibMgr;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes4.dex */
public class ThunderVideoPlayEngineImp implements b, com.yy.videoplayer.stat.b {
    private static long mCallBackPtr;
    private static ReentrantReadWriteLock s_observerLock;
    public final int INVALID_VALUE;
    private Map<Long, Long> mC2JavaUidMap;
    private ConcurrentHashMap<String, Long> mMultiStreamKeyIdMap;
    private ConcurrentHashMap<String, Integer> mMultiVideoMirrorModeMap;
    private ConcurrentHashMap<String, Integer> mMultiVideoScaleModeMap;
    private ConcurrentHashMap<String, String> mStreamKeyStrUidMap;
    private AtomicBoolean mThunderPlayerMultiViewMode;
    private HashMap<Integer, c> mThunderPlayerMultiViewProxyMap;
    private Handler mThunderVideoHandler;
    private HandlerThread mThunderVideoHandlerThread;
    private f mThunderVideoPlayListener;
    private ConcurrentHashMap<Long, Long> mUidToVideoIdCallBackInDualStreamMap;
    private ConcurrentHashMap<Long, StrUidVideoDecodeObserver> mVideoDecodeObserverMap;
    private HashMap<String, c> mVideoMultiViewMap;
    private HashMap<String, c> mVideoMultiViewRecoverMap;
    private d mVideoPlayHiidoUtil;
    private ConcurrentHashMap<String, VideoStreamInfo> mVideoStreamInfoMap;

    public class StrUidVideoDecodeObserver {
        private boolean bObserverEnable;
        private IVideoDecodeObserver observer;
        private String strUid;
        final /* synthetic */ ThunderVideoPlayEngineImp this$0;

        public StrUidVideoDecodeObserver(ThunderVideoPlayEngineImp r1) {
            this.this$0 = r1;
        }

        public IVideoDecodeObserver getObserver() {
            return this.observer;
        }

        public String getStrUid() {
            return this.strUid;
        }

        public boolean isbObserverEnable() {
            return this.bObserverEnable;
        }

        public void removeObserver() {
            this.observer = null;
        }

        public void setObserver(IVideoDecodeObserver r1) {
            this.observer = r1;
        }

        public void setStrUid(String r1) {
            this.strUid = r1;
        }

        public void setbObserverEnable(boolean r1) {
            this.bObserverEnable = r1;
        }
    }

    public class VideoAutoPresetParams {
        public String errCodecStr;
        public int lianmaiMinFreq;
        public int lianmaiThreshold;
        public int singleMinFreq;
        public int singleThreshold;
        public String softPrefixesStr;
        final /* synthetic */ ThunderVideoPlayEngineImp this$0;

        public VideoAutoPresetParams(ThunderVideoPlayEngineImp r1) {
            this.this$0 = r1;
        }

        public String toString() {
            return "VideoAutoPresetParams{, lianmaiMinFreq=" + this.lianmaiMinFreq + ", lianmaiThreshold=" + this.lianmaiThreshold + ", singleMinFreq=" + this.singleMinFreq + ", singleThreshold=" + this.singleThreshold + ", errCodecStr='" + this.errCodecStr + "', softPrefixesStr='" + this.softPrefixesStr + "'}";
        }
    }

    private class VideoStreamInfo {
        private int mEncodeType;
        private int mIsSoftDecodeFlag;
        private int mMirrorMode;
        private int mScaleMode;
        private long mStreamId;
        private ThunderPlayerView mThunderPlayerView;
        final /* synthetic */ ThunderVideoPlayEngineImp this$0;

        public VideoStreamInfo(ThunderVideoPlayEngineImp r4) {
            this.this$0 = r4;
            this.mStreamId = -1;
            this.mIsSoftDecodeFlag = -1;
            this.mEncodeType = 1;
            this.mScaleMode = -1;
            ThunderLog.release("ThunderVideoPlayEngineImp", "VideoStreamInfo:" + this + ", construct streamId:%d", new Object[]{Long.valueOf(this.mStreamId)});
        }

        public int getEncodeType() {
            return this.mEncodeType;
        }

        public int getIsSoftDecodeFlag() {
            return this.mIsSoftDecodeFlag;
        }

        public int getMirrorMode() {
            return this.mMirrorMode;
        }

        public int getScaleMode() {
            return this.mScaleMode;
        }

        public long getStreamId() {
            return this.mStreamId;
        }

        public ThunderPlayerView getThunderPlayerView() {
            return this.mThunderPlayerView;
        }

        public boolean isLinkedToStream() {
            ThunderPlayerView r0 = this.mThunderPlayerView;
            if (r0 == null) goto L5;
            boolean r1 = r0.isViewLinkedToStream();
        L6:
            ThunderLog.release("ThunderVideoPlayEngineImp", "VideoStreamInfo streamId:" + this.mStreamId + ", isLinkedToStream:" + r1);
            return r1;
        L5:
            r1 = false;
            goto L6
        }

        public boolean isViewPrepared() {
            ThunderPlayerView r0 = this.mThunderPlayerView;
            if (r0 == null) goto L5;
            boolean r1 = r0.isViewPrepared();
        L6:
            ThunderLog.release("ThunderVideoPlayEngineImp", "VideoStreamInfo:" + this + ", streamId:" + this.mStreamId + ", isViewPrepared:" + r1);
            return r1;
        L5:
            r1 = false;
            goto L6
        }

        public void setEncodeType(int r3) {
            this.mEncodeType = r3;
            ThunderLog.release("ThunderVideoPlayEngineImp", "VideoStreamInfo streamId:" + this.mStreamId + ", setEncodeType:" + this.mEncodeType);
        }

        public void setIsSoftDecodeFlag(int r4) {
            this.mIsSoftDecodeFlag = r4;
            ThunderLog.release("ThunderVideoPlayEngineImp", "VideoStreamInfo streamId:" + this.mStreamId + ", setIsSoftDecodeFlag:" + r4);
        }

        public void setMirrorMode(int r4) {
            this.mMirrorMode = r4;
            ThunderLog.release("ThunderVideoPlayEngineImp", "VideoStreamInfo streamId:" + this.mStreamId + ", setMirrorMode:" + r4);
        }

        public void setScaleMode(int r4) {
            this.mScaleMode = r4;
            ThunderLog.release("ThunderVideoPlayEngineImp", "VideoStreamInfo streamId:" + this.mStreamId + ", setScaleMode:" + r4);
        }

        public void setStreamId(long r3) {
            this.mStreamId = r3;
            ThunderLog.release("ThunderVideoPlayEngineImp", "VideoStreamInfo setStreamId:" + r3);
        }

        public void setThunderPlayerView(ThunderPlayerView r5) {
            this.mThunderPlayerView = r5;
            if (r5 == null) goto L5;
            ThunderLog.release("ThunderVideoPlayEngineImp", "VideoStreamInfo setThunderPlayerView streamId:" + this.mStreamId + ", view:" + r5);
            return;
        L5:
            ThunderLog.error("ThunderVideoPlayEngineImp", "VideoStreamInfo setThunderPlayerView null");
        }
    }

    static {
    }

    public ThunderVideoPlayEngineImp() {
        this.INVALID_VALUE = -1;
        this.mStreamKeyStrUidMap = new ConcurrentHashMap();
        this.mC2JavaUidMap = new HashMap();
        this.mThunderPlayerMultiViewMode = new AtomicBoolean(false);
        this.mThunderVideoPlayListener = null;
        this.mThunderPlayerMultiViewProxyMap = new HashMap(10);
        this.mVideoMultiViewMap = new HashMap();
        this.mVideoMultiViewRecoverMap = new HashMap();
    }

    static /* synthetic */ AtomicBoolean access$000(ThunderVideoPlayEngineImp r0) {
        return r0.mThunderPlayerMultiViewMode;
    }

    static /* synthetic */ int access$100(ThunderVideoPlayEngineImp r0, long r1) {
        return r0.relinkStreamId(r1);
    }

    static /* synthetic */ ConcurrentHashMap access$1000(ThunderVideoPlayEngineImp r0) {
        return r0.mMultiVideoScaleModeMap;
    }

    static /* synthetic */ ConcurrentHashMap access$1100(ThunderVideoPlayEngineImp r0) {
        return r0.mStreamKeyStrUidMap;
    }

    static /* synthetic */ int access$1200(ThunderVideoPlayEngineImp r0, String r1, long r2) {
        return r0.updatePlayNormalVideoStream(r1, r2);
    }

    static /* synthetic */ ConcurrentHashMap access$1300(ThunderVideoPlayEngineImp r0) {
        return r0.mMultiStreamKeyIdMap;
    }

    static /* synthetic */ int access$1400(ThunderVideoPlayEngineImp r0, String r1, long r2) {
        return r0.startPlayVideoStreamArrive(r1, r2);
    }

    static /* synthetic */ void access$1500(ThunderVideoPlayEngineImp r0, ThunderMultiVideoViewParam r1, ThunderVideoPlayEngineImp r2) {
        r0.initMultiLayout(r1, r2);
    }

    static /* synthetic */ HashMap access$1600(ThunderVideoPlayEngineImp r0) {
        return r0.mThunderPlayerMultiViewProxyMap;
    }

    static /* synthetic */ HashMap access$1700(ThunderVideoPlayEngineImp r0) {
        return r0.mVideoMultiViewRecoverMap;
    }

    static /* synthetic */ void access$1800(ThunderVideoPlayEngineImp r0, int r1) {
        r0.setRemotePlayType(r1);
    }

    static /* synthetic */ boolean access$1900(ThunderVideoPlayEngineImp r0, String r1, Object r2, int r3, boolean r4) {
        return r0.updateSeat(r1, r2, r3, r4);
    }

    static /* synthetic */ int access$200(ThunderVideoPlayEngineImp r0, String r1, Object r2, int r3, int r4, int r5, boolean r6) {
        return r0.startPlayNormalVideoStream(r1, r2, r3, r4, r5, r6);
    }

    static /* synthetic */ int access$300(ThunderVideoPlayEngineImp r0, String r1, Object r2, int r3, int r4, int r5, boolean r6, int r7, boolean r8) {
        return r0.startPlayMultiVideoStream(r1, r2, r3, r4, r5, r6, r7, r8);
    }

    static /* synthetic */ boolean access$400(ThunderVideoPlayEngineImp r0, String r1, String r2, int r3) {
        return r0.switchDualVideoViewUI(r1, r2, r3);
    }

    static /* synthetic */ int access$500(ThunderVideoPlayEngineImp r0, String r1, boolean r2) {
        return r0.stopPlayNormalVideoStream(r1, r2);
    }

    static /* synthetic */ void access$600(ThunderVideoPlayEngineImp r0, String r1, boolean r2) {
        r0.stopPlayMultiVideoStream(r1, r2);
    }

    static /* synthetic */ boolean access$700(ThunderVideoPlayEngineImp r0, String r1, Object r2, int r3, int r4) {
        return r0.updateNormalPlayVideoView(r1, r2, r3, r4);
    }

    static /* synthetic */ HashMap access$800(ThunderVideoPlayEngineImp r0) {
        return r0.mVideoMultiViewMap;
    }

    static /* synthetic */ ConcurrentHashMap access$900(ThunderVideoPlayEngineImp r0) {
        return r0.mMultiVideoMirrorModeMap;
    }

    private void checkStartPlayDualStream(String r8) {
        if (r8 != null) goto L5;
        return;
    L5:
        if (this.mStreamKeyStrUidMap.containsKey(r8) == true) goto L7;
        return;
    L7:
        String r0 = null;
        String r1 = this.mStreamKeyStrUidMap.get(r8);
        if (r1 == null) goto L21;
        ConcurrentHashMap<String, String> r3 = this.mStreamKeyStrUidMap;
        if (r3 == null) goto L21;
        if (r3.size() <= 0) goto L21;
        Iterator<Map.Entry<String, String>> r4 = this.mStreamKeyStrUidMap.entrySet().iterator();
    L15:
        if (r4.hasNext() == false) goto L21;
        Map.Entry<String, String> r5 = r4.next();
        String r6 = r5.getValue();
        if (r1.equals(r6) == false) goto L15;
        if (r8.equals(r5.getKey()) == true) goto L15;
        r0 = r5.getKey();
        ThunderLog.warn("ThunderVideoPlayEngineImp", "find dualStream duplicate streamKey:" + r0 + " cur:" + r8 + " uid:" + r6);
    L21:
        if (r0 != null) goto L23;
        return;
    L23:
        if (r0.isEmpty() == false) goto L25;
        return;
    L25:
        if (this.mThunderPlayerMultiViewMode.get() == false) goto L30;
        if (this.mVideoMultiViewMap.containsKey(r0) == false) goto L30;
        this.mVideoMultiViewMap.get(r0).w(r0, true);
        this.mVideoMultiViewMap.remove(r0);
        ThunderLog.warn("ThunderVideoPlayEngineImp", "remove dup streamKey:" + r0);
    L30:
        if (this.mThunderPlayerMultiViewMode.get() == false) goto L32;
        return;
    L32:
        if (this.mVideoStreamInfoMap.containsKey(r0) == true) goto L34;
        return;
    L34:
        if (this.mVideoStreamInfoMap.get(r0).getThunderPlayerView() != null) goto L36;
    L38:
        this.mVideoStreamInfoMap.remove(r0);
        ThunderLog.warn("ThunderVideoPlayEngineImp", "remove dup streamKey:" + r0);
        return;
    L36:
        if (this.mVideoStreamInfoMap.get(r0).isLinkedToStream() == false) goto L38;
        this.mVideoStreamInfoMap.get(r0).getThunderPlayerView().unLinkFromStream(true);
        goto L38
    }

    private int getDefaultViewId() {
        int r0 = -1;
    L4:
        if (r0 <= Integer.MIN_VALUE) goto L8;
        if (this.mThunderPlayerMultiViewProxyMap.containsKey(Integer.valueOf(r0)) == false) goto L8;
        r0 = r0 - 1;
    L8:
        return r0;
    }

    private int getMultiViewId(Object r5) {
        if (r5 != null) goto L5;
        return -4001;
    L5:
        Iterator<Map.Entry<Integer, c>> r1 = this.mThunderPlayerMultiViewProxyMap.entrySet().iterator();
    L7:
        if (r1.hasNext() == false) goto L12;
        Map.Entry<Integer, c> r2 = r1.next();
        if (r2.getValue().i() != r5) goto L7;
        return r2.getKey().intValue();
    L12:
        return -4001;
    }

    private VideoStreamInfo getStreamInfo(String r3) {
        if (this.mVideoStreamInfoMap.containsKey(r3) == true) goto L6;
        VideoStreamInfo r0 = new VideoStreamInfo(this);
        this.mVideoStreamInfoMap.put(r3, r0);
        return r0;
    L6:
        return this.mVideoStreamInfoMap.get(r3);
    }

    public static String getVideoPlayLibVersion() {
        return "200.3.8.0.8";
    }

    private void initDefaultMultiViewParam(int r5) {
        ThunderMultiVideoViewParam r0 = new ThunderMultiVideoViewParam();
        ThunderMultiVideoViewCoordinate r1 = new ThunderMultiVideoViewCoordinate();
        r1.mIndex = 0;
        r1.mHeight = -2;
        r1.mWidth = -2;
        r1.mX = 0;
        r1.mY = 0;
        ArrayList<ThunderMultiVideoViewCoordinate> r2 = new ArrayList(1);
        r0.mVideoViewPositions = r2;
        r2.add(r1);
        r0.mViewId = r5;
        initMultiPlayerViewLayout(r0);
    }

    private void initMultiLayout(ThunderMultiVideoViewParam r6, ThunderVideoPlayEngineImp r7) {
        if (r6 != null) goto L7;
        ThunderLog.error("ThunderVideoPlayEngineImp", "initMultiPlayerViewLayout params null");
        return;
    L7:
        if (this.mThunderPlayerMultiViewMode.get() == false) goto L40;
        int r1 = r6.mViewId;
        Object r2 = r6.mView;
        if (ThunderLog.isInfoValid() == false) goto L11;
        ThunderLog.info("ThunderVideoPlayEngineImp", "initMultiPlayerViewLayout params:" + r6 + ", mView:" + r2 + ", viewId:" + r1);
    L11:
        if (r1 < 0) goto L28;
        if (r2 == null) goto L25;
        if (checkMultiViewExist(r2, r1) == false) goto L25;
        ThunderLog.error("ThunderVideoPlayEngineImp", "repeated view, already exist，" + r2);
        int r8 = getMultiViewId(r2);
        if (r8 >= 0) goto L21;
        if (r8 == (-4001)) goto L21;
        this.mThunderPlayerMultiViewProxyMap.put(Integer.valueOf(r1), this.mThunderPlayerMultiViewProxyMap.remove(Integer.valueOf(r8)));
    L21:
        if (this.mThunderPlayerMultiViewProxyMap.containsKey(Integer.valueOf(r1)) == false) goto L39;
        this.mThunderPlayerMultiViewProxyMap.get(Integer.valueOf(r1)).k(r6);
        return;
    L39:
        return;
    L25:
        if (this.mThunderPlayerMultiViewProxyMap.get(Integer.valueOf(r1)) != null) goto L27;
        this.mThunderPlayerMultiViewProxyMap.put(Integer.valueOf(r1), new c(YYVideoLibMgr.instance().getAppContext(), r7));
    L27:
        this.mThunderPlayerMultiViewProxyMap.get(Integer.valueOf(r1)).k(r6);
        this.mThunderPlayerMultiViewProxyMap.get(Integer.valueOf(r1)).z(r2);
    L28:
        if (r1 < 0) goto L30;
    L33:
        if (r2 != null) goto L41;
        if (r1 >= 0) goto L36;
        return;
    L36:
        if (this.mThunderPlayerMultiViewProxyMap.containsKey(Integer.valueOf(r1)) == false) goto L43;
        this.mThunderPlayerMultiViewProxyMap.remove(Integer.valueOf(r1));
        return;
    L43:
        return;
    L41:
        return;
    L30:
        if (this.mThunderPlayerMultiViewProxyMap.get(Integer.valueOf(r1)) != null) goto L32;
        this.mThunderPlayerMultiViewProxyMap.put(Integer.valueOf(r1), new c(YYVideoLibMgr.instance().getAppContext(), r7));
    L32:
        this.mThunderPlayerMultiViewProxyMap.get(Integer.valueOf(r1)).k(r6);
        goto L33
    }

    private native void onFirstFrameDecodeNotify(long r1, long r3, long r5, long r7);

    private native void onFirstFrameRender(long r1, long r3, int r5, int r6, long r7);

    private native void onHardwareDecodeError(long r1, long r3, long r5, int r7);

    private native void onMultiViewSeatInfoNotify(long r1, long r3, int r5);

    private int onNormalVideoStreamStop(String r6, long r7) {
        VideoStreamInfo r0 = this.mVideoStreamInfoMap.get(r6);
        if (r0 != null) goto L6;
        ThunderLog.release("ThunderVideoPlayEngineImp", "onVideoStreamStop key:%s unexisted", new Object[]{r6});
        return -1;
    L6:
        ThunderPlayerView r1 = r0.getThunderPlayerView();
        if (r1 != null) goto L11;
        ThunderLog.warn("ThunderVideoPlayEngineImp", "onVideoStreamStop: cann't find video view for stream:%s", new Object[]{r6});
        return -1;
    L11:
        if (ThunderLog.isInfoValid() == false) goto L13;
        ThunderLog.info("ThunderVideoPlayEngineImp", "unlink streamKey:%s, streamId:%d", new Object[]{r6, Long.valueOf(r7)});
    L13:
        r1.unLinkFromStream(r7, false);
        return 0;
    }

    private native void onVideoDecodedFrames(long r1, VideoDecodeEventNotify r3);

    private native void onVideoRenderedFrames(long r1, ArrayList<VideoRenderNotify> r3);

    private native void onViewStateNotify(long r1, long r3, int r5);

    private int relinkStreamId(long r6) {
        ThunderLog.release("ThunderVideoPlayEngineImp", "relinkStreamId streamId:" + r6);
        Iterator<Map.Entry<String, Long>> r0 = this.mMultiStreamKeyIdMap.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L16;
        Map.Entry<String, Long> r2 = r0.next();
        if (r2.getValue().compareTo(Long.valueOf(r6)) != 0) goto L4;
        String r1 = r2.getKey();
        ThunderLog.release("ThunderVideoPlayEngineImp", "relinkStreamId found streamKey:" + r1 + ", streamId:" + r6);
        if (this.mVideoMultiViewMap.get(r1) == null) goto L15;
        ThunderLog.release("ThunderVideoPlayEngineImp", "relinkStreamId, bindStreamToSeat streamKey:" + r1 + ", streamId:" + r6);
        this.mVideoMultiViewMap.get(r1).c(r1, r6, true);
        return 0;
    L15:
        return 0;
    L16:
        return 0;
    }

    private void setRemotePlayType(int r5) {
        if (r5 != 1) goto L9;
        if (ThunderLog.isInfoValid() == false) goto L7;
        ThunderLog.info("ThunderVideoPlayEngineImp", "multiLianMai playType:" + r5);
    L7:
        this.mThunderPlayerMultiViewMode.set(true);
        return;
    L9:
        if (ThunderLog.isInfoValid() == false) goto L11;
        ThunderLog.info("ThunderVideoPlayEngineImp", "non-multiLianMai playType:" + r5);
    L11:
        clearMultiView();
        this.mThunderPlayerMultiViewProxyMap.clear();
        this.mVideoMultiViewMap.clear();
        this.mVideoMultiViewRecoverMap.clear();
        this.mStreamKeyStrUidMap.clear();
        this.mThunderPlayerMultiViewMode.set(false);
    }

    private int startPlayMultiVideoStream(String r12, Object r13, int r14, int r15, int r16, boolean r17, int r18, boolean r19) {
        if (r13 == null) goto L21;
        c r1 = findMultiViewProxy(r13);
        if (r1 != null) goto L7;
        ThunderLog.warn("ThunderVideoPlayEngineImp", "initMultiPlayerViewLayout not called " + r13);
        c r2 = this.mVideoMultiViewMap.get(r12);
        if (r2 == null) goto L17;
        r2.w(r12, false);
    L17:
        int r3 = getDefaultViewId();
        initDefaultMultiViewParam(r3);
        r1 = this.mThunderPlayerMultiViewProxyMap.get(Integer.valueOf(r3));
        if (r1 != null) goto L19;
    L13:
        this.mVideoMultiViewMap.put(r12, r1);
        checkStartPlayDualStream(r12);
        goto L21
    L19:
        r1.z(r13);
        goto L13
    L7:
        if (this.mVideoMultiViewMap.get(r12) == null) goto L13;
        c r4 = this.mVideoMultiViewMap.get(r12);
        if (r4 == null) goto L12;
        if (r4 == r1) goto L12;
        r4.w(r12, false);
    L12:
        this.mVideoMultiViewRecoverMap.put(r12, r4);
    L21:
        if (this.mVideoMultiViewMap.get(r12) != null) goto L23;
    L27:
        this.mMultiVideoScaleModeMap.put(r12, Integer.valueOf(r14));
        this.mMultiVideoMirrorModeMap.put(r12, Integer.valueOf(r15));
        if (this.mMultiStreamKeyIdMap.get(r12) != null) goto L30;
        long r0 = -1;
    L31:
        updatePlayMultiVideoStream(r12, r0, r18, r19);
        ThunderLog.release("ThunderVideoPlayEngineImp", "startPlayMultiVideoStream streamKey:%s, streamType:%d, scaleMode:%d, mirrorMode:%d, bSupportHdwDecode:%b, dynamicRangeType:%d, isKeepImage:%b", new Object[]{r12, Integer.valueOf(r16), Integer.valueOf(r14), Integer.valueOf(r15), Boolean.valueOf(r17), Integer.valueOf(r18), Boolean.valueOf(r19)});
        return 0;
    L30:
        r0 = this.mMultiStreamKeyIdMap.get(r12).longValue();
        goto L31
    L23:
        if (this.mVideoMultiViewMap.get(r12).i() == null) goto L27;
        if (r13 != null) goto L27;
        this.mVideoMultiViewMap.get(r12).w(r12, r19);
        ThunderLog.release("ThunderVideoPlayEngineImp", "startPlayMultiVideoStream unlink streamKey:" + r12 + ", view:" + r13 + ", isKeepImage:" + r19);
        return 0;
    }

    private int startPlayNormalVideoStream(String r9, Object r10, int r11, int r12, int r13, boolean r14) {
        ThunderLog.release("ThunderVideoPlayEngineImp", "startPlayNormalVideoStream key:%s, scaleMode:%d, mirrorMode:%d, dynamicRangeType:%d, isKeepImage:%b", new Object[]{r9, Integer.valueOf(r11), Integer.valueOf(r12), Integer.valueOf(r13), Boolean.valueOf(r14)});
        checkStartPlayDualStream(r9);
        VideoStreamInfo r15 = getStreamInfo(r9);
        ThunderPlayerView r0 = r15.getThunderPlayerView();
        if (r10 != null) goto L5;
    L15:
        ThunderPlayerView r16 = r15.getThunderPlayerView();
        if (r16 != null) goto L18;
        ThunderLog.warn("ThunderVideoPlayEngineImp", "ERROR startPlayNormalVideoStream view is null");
    L29:
        r15.setScaleMode(r11);
        r15.setMirrorMode(r12);
        return 0;
    L18:
        if (r15.isViewPrepared() == true) goto L23;
        r16.unLinkFromStream(r14);
        if (r15.getStreamId() == (-1)) goto L23;
        r16.linkToStream(r15.getStreamId(), r13);
    L23:
        if (r15.isLinkedToStream() == false) goto L25;
        ThunderLog.warn("ThunderVideoPlayEngineImp", "startPlayNormalVideoStream has linkedToStream %d", new Object[]{Long.valueOf(r15.getStreamId())});
        goto L29
    L25:
        if (r15.getStreamId() == (-1)) goto L29;
        r16.linkToStream(r15.getStreamId(), r13);
        ThunderLog.release("ThunderVideoPlayEngineImp", "startPlayNormalVideoStream linkToStream %d", new Object[]{Long.valueOf(r15.getStreamId())});
        goto L29
    L5:
        if ((r10 instanceof ThunderPlayerView) == false) goto L15;
        ThunderPlayerView r17 = (ThunderPlayerView) r10;
        if (r0 != null) goto L9;
    L14:
        r17.setScaleMode(r11);
        r17.setMirrorMode(-1, r12);
        r15.setThunderPlayerView(r17);
        goto L15
    L9:
        if (r17.equals(r0) == true) goto L12;
        r0.getDynamicRangeType();
        r0.unLinkFromStream(r14);
        ThunderLog.release("ThunderVideoPlayEngineImp", "startPlayNormalVideoStream changed view old:" + r0 + " new:" + r17 + " isKeepImage:" + r14);
        goto L14
    L12:
        if (ThunderLog.isInfoValid() == false) goto L14;
        ThunderLog.info("ThunderVideoPlayEngineImp", "startPlayNormalVideoStream the same view old:" + r0 + " new:" + r17);
        goto L14
    }

    private int startPlayVideoStreamArrive(String r5, long r6) {
        ThunderLog.release("ThunderVideoPlayEngineImp", "startPlayVideoStreamArrive streamKey:" + r5 + ", streamId:" + r6);
        if (r5 != null) goto L7;
        ThunderLog.error("ThunderVideoPlayEngineImp", "updatePlayMultiVideoStream, streamKey null");
        return -4001;
    L7:
        if (this.mVideoMultiViewMap.get(r5) == null) goto L11;
        ThunderLog.release("ThunderVideoPlayEngineImp", "startPlayVideoStreamArrive, bindStreamToSeat streamKey:" + r5 + ", streamId:" + r6);
        this.mVideoMultiViewMap.get(r5).c(r5, r6, true);
        return 0;
    L11:
        return 0;
    }

    private void stopPlayMultiVideoStream(String r2, boolean r3) {
        c r0 = this.mVideoMultiViewMap.get(r2);
        if (r0 == null) goto L6;
        r0.w(r2, r3);
        this.mVideoMultiViewMap.remove(r2);
        this.mMultiStreamKeyIdMap.remove(r2);
        return;
    }

    private int stopPlayNormalVideoStream(String r6, boolean r7) {
        VideoStreamInfo r0 = this.mVideoStreamInfoMap.get(r6);
        if (r0 != null) goto L6;
        ThunderLog.release("ThunderVideoPlayEngineImp", "ERROR stopPlayNormalVideoStream unexsited key:%s", new Object[]{r6});
        return -1;
    L6:
        ThunderLog.release("ThunderVideoPlayEngineImp", "stopPlayNormalVideoStream streamKey:%s", new Object[]{r6});
        ThunderPlayerView r1 = r0.getThunderPlayerView();
        if (r1 == null) goto L9;
        r1.unLinkFromStream(r7);
    L10:
        this.mVideoStreamInfoMap.remove(r6);
        return 0;
    L9:
        ThunderLog.release("ThunderVideoPlayEngineImp", "ERROR stopPlayNormalVideoStream unexsited view");
        goto L10
    }

    private boolean switchDualVideoViewUI(String r11, String r12, int r13) {
        long r1 = -1;
        if (this.mThunderPlayerMultiViewMode.get() == true) goto L23;
        VideoStreamInfo r0 = getStreamInfo(r12);
        VideoStreamInfo r7 = getStreamInfo(r11);
        r7.setEncodeType(r13);
        r7.setScaleMode(r0.getScaleMode());
        r7.setMirrorMode(r0.getMirrorMode());
        ThunderPlayerView r14 = r0.getThunderPlayerView();
        if (r14 == null) goto L7;
        r14.unLinkFromStream(true);
        r7.setThunderPlayerView(r14);
    L7:
        ThunderPlayerView r15 = r7.getThunderPlayerView();
        if (r15 != null) goto L10;
        ThunderLog.release("ThunderVideoPlayEngineImp", "switchDualVideoViewUI normal view is null dstStreamKey:%s, srcStreamKey:%s", new Object[]{r11, r12});
    L32:
        return true;
    L10:
        if (r15.isViewPrepared() == true) goto L16;
        r15.unLinkFromStream(true);
        if (r7.getStreamId() == (-1)) goto L14;
        r15.linkToStream(r7.getStreamId(), r15.getDynamicRangeType());
    L14:
        ThunderLog.release("ThunderVideoPlayEngineImp", "switchDualVideoViewUI dstStreamView unPrepared, dstStreamKey:%s, streamId:%d", new Object[]{r11, Long.valueOf(r7.getStreamId())});
    L16:
        if (r7.isLinkedToStream() == false) goto L18;
        ThunderLog.release("ThunderVideoPlayEngineImp", "switchDualVideoViewUI has linkToStream dstStreamKey:%s, streamId:%d", new Object[]{r11, Long.valueOf(r7.getStreamId())});
    L21:
        this.mVideoStreamInfoMap.remove(r12);
        goto L32
    L18:
        if (r7.getStreamId() == (-1)) goto L21;
        r15.linkToStream(r7.getStreamId(), r15.getDynamicRangeType());
        ThunderLog.release("ThunderVideoPlayEngineImp", "switchDualVideoViewUI linkToStream dstStreamKey:%s, streamId:%d", new Object[]{r11, Long.valueOf(r7.getStreamId())});
        goto L21
    L23:
        c r16 = this.mVideoMultiViewMap.get(r12);
        if (this.mMultiStreamKeyIdMap.get(r11) == null) goto L27;
        r1 = this.mMultiStreamKeyIdMap.get(r11).longValue();
    L27:
        if (r16 != null) goto L29;
    L31:
        ThunderLog.release("ThunderVideoPlayEngineImp", "switchDualVideoViewUI multiView linkToStream dstStreamKey:%s, srcStreamKey:%s dstStreamId:%d", new Object[]{r11, r12, Long.valueOf(r1)});
        goto L32
    L29:
        if (r16.t(r12, r11, r1) < 0) goto L31;
        this.mVideoMultiViewMap.remove(r12);
        this.mVideoMultiViewMap.put(r11, r16);
        goto L31
    }

    private boolean updateNormalPlayVideoView(String r11, Object r12, int r13, int r14) {
        VideoStreamInfo r0 = this.mVideoStreamInfoMap.get(r11);
        if (r0 != null) goto L6;
        ThunderLog.error("ThunderVideoPlayEngineImp", "updateNormalPlayVideoView unexist info key:" + r11);
        return false;
    L6:
        if (r12 != null) goto L8;
    L11:
        long r3 = r0.getStreamId();
        ThunderPlayerView r5 = (ThunderPlayerView) r12;
        ThunderPlayerView r6 = r0.getThunderPlayerView();
        ThunderLog.release("ThunderVideoPlayEngineImp", "updateNormalPlayVideoView streamKey:" + r11 + ", toView " + r12 + ", oldView " + r6 + ", scaleMode " + r13 + ", mirrorMode " + r14);
        if (r6 != null) goto L16;
        if (r5 != null) goto L16;
        return false;
    L16:
        if (r6 != null) goto L22;
        if (r5 == null) goto L22;
        r0.setThunderPlayerView(r5);
        r5.unLinkFromStream(false);
        if ((-1) == r3) goto L21;
        r5.linkToStream(r3, r6.getDynamicRangeType());
        r5.setScaleMode(r13);
        r5.setMirrorMode(-1, r14);
        r0.setScaleMode(r13);
        r0.setMirrorMode(r14);
    L21:
        return true;
    L22:
        if (r6 == null) goto L30;
        if (r5 != null) goto L30;
        if ((-1) == r3) goto L27;
        r6.unLinkFromStream(false);
    L27:
        r0.setThunderPlayerView(null);
        return true;
    L30:
        if ((r12 instanceof ThunderPlayerView) == true) goto L32;
    L35:
        r0.setScaleMode(r13);
        r0.setMirrorMode(r14);
        r6.setScaleMode(r13);
        r6.setMirrorMode(-1, r14);
        return true;
    L32:
        if (r6.equals(r12) == true) goto L35;
        ThunderLog.warn("ThunderVideoPlayEngineImp", "may toView is change!");
        return false;
    L8:
        if ((r12 instanceof ThunderPlayerView) == true) goto L11;
        ThunderLog.error("ThunderVideoPlayEngineImp", "updateNormalPlayVideoView toView error:" + r12);
        return false;
    }

    private int updatePlayMultiVideoStream(String r8, long r9, int r11, boolean r12) {
        ThunderLog.release("ThunderVideoPlayEngineImp", "updatePlayMultiVideoStream streamKey:" + r8 + ", streamId:" + r9 + ", dynamicRangeType:" + r11 + ", isKeepImage:" + r12);
        if (r8 != null) goto L7;
        ThunderLog.error("ThunderVideoPlayEngineImp", "updatePlayMultiVideoStream, streamKey null");
        return -4001;
    L7:
        if (this.mVideoMultiViewMap.get(r8) == null) goto L11;
        ThunderLog.release("ThunderVideoPlayEngineImp", "updatePlayMultiVideoStream prepareStreamSeat streamKey:" + r8 + ", streamId:" + r9 + ", isKeepImage:" + r12);
        this.mVideoMultiViewMap.get(r8).m(r8, r9, r11, r12);
        return 0;
    L11:
        return 0;
    }

    private int updatePlayNormalVideoStream(String r11, long r12) {
        VideoStreamInfo r0 = getStreamInfo(r11);
        ThunderPlayerView r1 = r0.getThunderPlayerView();
        if (r1 == null) goto L18;
        long r5 = r0.getStreamId();
        if (r5 == (-1)) goto L12;
        if (r5 == r12) goto L12;
        if (r0.isLinkedToStream() == false) goto L12;
        r1.unLinkFromStream(r5, false);
    L12:
        if (r0.isViewPrepared() == true) goto L15;
        r1.unLinkFromStream(false);
    L15:
        if (r0.isLinkedToStream() == true) goto L17;
        r1.linkToStream(r12, r1.getDynamicRangeType());
    L17:
        r1.setScaleMode(r0.getScaleMode());
        r1.setMirrorMode(-1, r0.getMirrorMode());
    L19:
        r0.setStreamId(r12);
        if (ThunderLog.isInfoValid() == false) goto L22;
        ThunderLog.info("ThunderVideoPlayEngineImp", "updatePlayNormalVideoStream streamKey:%s, streamId:%d, isViewPrepared:%b, isLinkedToStream:%b", new Object[]{r11, Long.valueOf(r12), Boolean.valueOf(r0.isViewPrepared()), Boolean.valueOf(r0.isLinkedToStream())});
    L22:
        return 0;
    L18:
        ThunderLog.warn("ThunderVideoPlayEngineImp", "updatePlayNormalVideoStream: cannot find video view for stream:%s", new Object[]{r11});
        goto L19
    }

    private boolean updateSeat(String r4, Object r5, int r6, boolean r7) {
        if (r5 != null) goto L7;
        ThunderLog.error("ThunderVideoPlayEngineImp", "updateUserSeat toView null");
        return false;
    L7:
        if (this.mVideoMultiViewMap.get(r4) != null) goto L9;
    L28:
        return true;
    L9:
        if (findMultiViewProxy(r5) == null) goto L28;
        if (this.mVideoMultiViewMap.get(r4).A(r4, r6, r7) < 0) goto L13;
        boolean r8 = true;
    L14:
        if (r8 == true) goto L17;
        return false;
    L17:
        if (this.mMultiVideoScaleModeMap.get(r4) != null) goto L19;
        int r9 = -1;
    L20:
        if (r9 == (-1)) goto L23;
        this.mVideoMultiViewMap.get(r4).s(r4, r9);
    L23:
        if (this.mMultiVideoMirrorModeMap.get(r4) != null) goto L25;
        int r10 = -1;
    L26:
        if (r10 == (-1)) goto L28;
        this.mVideoMultiViewMap.get(r4).r(r4, r10);
        goto L28
    L25:
        r10 = this.mMultiVideoMirrorModeMap.get(r4).intValue();
        goto L26
    L19:
        r9 = this.mMultiVideoScaleModeMap.get(r4).intValue();
        goto L20
    L13:
        r8 = false;
        goto L14
    }

    public void addVideoFrameObserver(long r7, String r9, Object r10) {
        if (ThunderLog.isInfoValid() == false) goto L18;
        ThunderLog.info("ThunderVideoPlayEngineImp", "addVideoFrameObserver uid: %d, strUid: %s, observer %s", new Object[]{Long.valueOf(r7), r9, r10.toString()});
    L18:
        s_observerLock.writeLock().lock();     // Catch: Throwable -> L10 Exception -> L12
        if (this.mVideoDecodeObserverMap.get(Long.valueOf(r7)) != null) goto L8;
        this.mVideoDecodeObserverMap.put(Long.valueOf(r7), new StrUidVideoDecodeObserver(this));     // Catch: Throwable -> L10 Exception -> L12
    L8:
        this.mVideoDecodeObserverMap.get(Long.valueOf(r7)).setStrUid(r9);     // Catch: Throwable -> L10 Exception -> L12
        this.mVideoDecodeObserverMap.get(Long.valueOf(r7)).setObserver((IVideoDecodeObserver) r10);     // Catch: Throwable -> L10 Exception -> L12
    L14:
        s_observerLock.writeLock().unlock();
        return;
    L10:
        th = move-exception;
        s_observerLock.writeLock().unlock();
        throw th;
    L12:
        e = move-exception;
        ThunderLog.error("ThunderVideoPlayEngineImp", "addVideoFrameObserver err=%s", new Object[]{e.toString()});     // Catch: Throwable -> L10
        goto L14
    }

    public void addVideoFrameObserverInDualStream(long r5, long r7, Object r9) {
        if (ThunderLog.isInfoValid() == false) goto L15;
        ThunderLog.info("ThunderVideoPlayEngineImp", "addVideoFrameObserverInDualStream uid:%d, streamId:%d", new Object[]{Long.valueOf(r5), Long.valueOf(r7)});
    L15:
        s_observerLock.writeLock().lock();     // Catch: Throwable -> L7 Exception -> L9
        this.mUidToVideoIdCallBackInDualStreamMap.put(Long.valueOf(r5), Long.valueOf(r7));     // Catch: Throwable -> L7 Exception -> L9
    L6:
        s_observerLock.writeLock().unlock();
        return;
    L9:
        e = move-exception;
        ThunderLog.error("ThunderVideoPlayEngineImp", "addVideoFrameObserverInDualStream err=%s", new Object[]{e.toString()});     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        s_observerLock.writeLock().unlock();
        throw th;
    }

    public boolean checkMultiViewExist(Object r5, int r6) {
        if (r5 == null) goto L15;
        if (r6 < 0) goto L15;
        Iterator<Map.Entry<Integer, c>> r1 = this.mThunderPlayerMultiViewProxyMap.entrySet().iterator();
    L8:
        if (r1.hasNext() == false) goto L15;
        Map.Entry<Integer, c> r2 = r1.next();
        if (r2.getValue().i() != r5) goto L8;
        if (r2.getKey().intValue() == r6) goto L8;
        ThunderLog.error("ThunderVideoPlayEngineImp", "view " + r5 + "already locate in viewId:" + r2.getKey());
        return true;
    L15:
        return false;
    }

    public void clearMultiView() {
        Iterator<Map.Entry<Integer, c>> r0 = this.mThunderPlayerMultiViewProxyMap.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        c r1 = r0.next().getValue();
        if (r1 == null) goto L4;
        r1.f();
        goto L4
    }

    public void destroyPlayEngine() {
        /*  JADX ERROR: Simple mode code generation failed
            java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
            	at java.base/jdk.internal.util.Preconditions.outOfBounds(Unknown Source)
            	at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Unknown Source)
            	at java.base/jdk.internal.util.Preconditions.checkIndex(Unknown Source)
            	at java.base/java.util.Objects.checkIndex(Unknown Source)
            	at java.base/java.util.ArrayList.get(Unknown Source)
            	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:354)
            	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:316)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:279)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
            	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
            	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
            	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
            	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
            	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
            	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
            	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
            	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
            	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
            	at jadx.core.ProcessClass.process(ProcessClass.java:89)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
            */
        /*
            this = this;
            com.yy.videoplayer.stat.f r0 = com.yy.videoplayer.stat.f.a()
            r1 = 0
            r0.j(r1)
            com.thunder.livesdk.video.d r0 = r5.mVideoPlayHiidoUtil
            if (r0 == 0) goto Lf
            r0.f()
        Lf:
            android.os.Handler r0 = r5.mThunderVideoHandler     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            if (r0 == 0) goto L1c
            android.os.HandlerThread r0 = r5.mThunderVideoHandlerThread     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            r0.quitSafely()     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            r5.mThunderVideoHandler = r1     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            r5.mThunderVideoHandlerThread = r1     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
        L1c:
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = com.thunder.livesdk.video.ThunderVideoPlayEngineImp.s_observerLock     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock r0 = r0.writeLock()     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            r0.lock()     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            java.util.concurrent.ConcurrentHashMap<java.lang.Long, com.thunder.livesdk.video.ThunderVideoPlayEngineImp$StrUidVideoDecodeObserver> r0 = r5.mVideoDecodeObserverMap     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            r0.clear()     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            java.util.concurrent.ConcurrentHashMap<java.lang.Long, java.lang.Long> r0 = r5.mUidToVideoIdCallBackInDualStreamMap     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            r0.clear()     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            r5.clearMultiView()     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            java.util.HashMap<java.lang.Integer, com.thunder.livesdk.video.c> r0 = r5.mThunderPlayerMultiViewProxyMap     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            r0.clear()     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            goto L4c
        L38:
            r0 = move-exception
            goto L56
        L3a:
            r0 = move-exception
            java.lang.String r1 = "ThunderVideoPlayEngineImp"
            java.lang.String r2 = "destroyPlayEngine err=%s"
            r3 = 1
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L38
            r4 = 0
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L38
            r3[r4] = r0     // Catch: java.lang.Throwable -> L38
            com.thunder.livesdk.log.ThunderLog.error(r1, r2, r3)     // Catch: java.lang.Throwable -> L38
        L4c:
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = com.thunder.livesdk.video.ThunderVideoPlayEngineImp.s_observerLock
            java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock r0 = r0.writeLock()
            r0.unlock()
            return
        L56:
            java.util.concurrent.locks.ReentrantReadWriteLock r1 = com.thunder.livesdk.video.ThunderVideoPlayEngineImp.s_observerLock
            java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock r1 = r1.writeLock()
            r1.unlock()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thunder.livesdk.video.ThunderVideoPlayEngineImp.destroyPlayEngine():void");
    }

    public c findMultiViewProxy(Object r4) {
        Iterator<Map.Entry<Integer, c>> r0 = this.mThunderPlayerMultiViewProxyMap.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        c r1 = r0.next().getValue();
        if (r1.i() != r4) goto L4;
        return r1;
    L8:
        return null;
    }

    public String getAudienceHiidoStatInfo(long r1) {
        if (this.mVideoPlayHiidoUtil != null) goto L7;
        return "";
    L7:
        return d.c();
    }

    public long getPlayRuntimeInfo(long r2, int r4) {
        if (r4 != 0) goto L4;
        VideoPlayer r5 = VideoPlayer.c();
        VideoPlayer.VideoPlayerInfoEnum r0 = VideoPlayer.VideoPlayerInfoEnum.FRAME;
    L13:
        return r5.d(r2, r0);
    L4:
        if (r4 != 1) goto L6;
        r5 = VideoPlayer.c();
        r0 = VideoPlayer.VideoPlayerInfoEnum.BITRATE;
        goto L13
    L6:
        if (r4 != 2) goto L8;
        r5 = VideoPlayer.c();
        r0 = VideoPlayer.VideoPlayerInfoEnum.RESOLUTION;
        goto L13
    L8:
        if (r4 == 3) goto L11;
        return 0;
    L11:
        r5 = VideoPlayer.c();
        r0 = VideoPlayer.VideoPlayerInfoEnum.DECODERTYPE;
        goto L13
    }

    public Object getPlayVideoScreenshot(String r3) {
        if (this.mThunderVideoHandler != null) goto L5;
        return null;
    L5:
        if (this.mThunderPlayerMultiViewMode.get() == true) goto L11;
        if (this.mVideoStreamInfoMap.get(r3) != null) goto L9;
    L14:
        ThunderLog.error("ThunderVideoPlayEngineImp", "stream %s not exist, cannot get video screenshot", new Object[]{r3});
        return null;
    L9:
        return this.mVideoStreamInfoMap.get(r3).getThunderPlayerView().getVideoScreenshot(-1);
    L11:
        if (this.mVideoMultiViewMap.get(r3) == null) goto L14;
        return this.mVideoMultiViewMap.get(r3).j(r3);
    }

    public String getVideoDecodeBaseStatics(int r2) {
        return com.yy.videoplayer.stat.e.c().d(r2);
    }

    public String getVideoDecodeStatics(boolean r4, long r5) {
        if (this.mVideoPlayHiidoUtil == null) goto L5;
        String r0 = d.c();
    L7:
        return com.yy.videoplayer.stat.e.c().e(r4, r5) + r0;
    L5:
        r0 = "";
        goto L7
    }

    public void initMultiPlayerViewLayout(Object r6) {
        if (ThunderLog.isInfoValid() == false) goto L6;
        ThunderLog.info("ThunderVideoPlayEngineImp", "initMultiPlayerViewLayout params:" + r6);
    L6:
        if (this.mThunderVideoHandler == null) goto L13;
        if (r6 == null) goto L14;
        final ThunderMultiVideoViewParam r7 = (ThunderMultiVideoViewParam) r6;
        if (Thread.currentThread().getId() != this.mThunderVideoHandler.getLooper().getThread().getId()) goto L11;
        initMultiLayout(r7, this);
        return;
    L11:
        this.mThunderVideoHandler.post(new AnonymousClass7(this, r7, this));
        return;
    L14:
        return;
    }

    public boolean isSupportedHDRPlayback() {
        boolean r0 = YYVideoLibMgr.instance().isSupportHEVCMainHDR10();
        if (YYVideoLibMgr.instance().isSupportSurfaceTextureHDR() == true) goto L7;
        if (r0 == true) goto L7;
        return false;
    L7:
        return true;
    }

    public int notifyAutoPresetConfig(VideoAutoPresetParams r3) {
        if (r3 != null) goto L4;
        return 0;
    L4:
        if (ThunderLog.isInfoValid() == false) goto L6;
        ThunderLog.info("ThunderVideoPlayEngineImp", "VideoAutoPresetParams:" + r3.toString());
    L6:
        com.yy.videoplayer.codecrank.c r0 = new com.yy.videoplayer.codecrank.c();
        r0.a = r3.errCodecStr;
        r0.b = r3.softPrefixesStr;
        r0.d = r3.lianmaiMinFreq;
        r0.e = r3.lianmaiThreshold;
        r0.f = r3.singleMinFreq;
        r0.g = r3.singleThreshold;
        YYCodecRank.Instance().setAutoPresetParam(r0);
        return YYCodecRank.Instance().executeAutoPreset();
    }

    @Override // com.yy.videoplayer.stat.b
    public void onBehaviorEvent(String r1, String r2, String r3, int r4) {
        ThunderNative.makeBehaviorEvent(r1, r2, r3, r4);
    }

    @Override // com.thunder.livesdk.video.b
    public void onDecodedFrameData(long r17, int r19, int r20, byte[] r21, int r22, long r23) {
        s_observerLock.readLock().lock();     // Catch: Throwable -> L34 Exception -> L36
        long r5 = r17 >> 32;     // Catch: Throwable -> L34 Exception -> L36
        if (this.mC2JavaUidMap.get(Long.valueOf(r5)) != null) goto L6;
        long r6 = (int) r5;     // Catch: Throwable -> L34 Exception -> L36
    L7:
        ConcurrentHashMap<Long, StrUidVideoDecodeObserver> r0 = this.mVideoDecodeObserverMap;     // Catch: Throwable -> L34 Exception -> L36
        if (r0 == null) goto L31;
        if (r0.isEmpty() == true) goto L31;
        StrUidVideoDecodeObserver r1 = this.mVideoDecodeObserverMap.get(Long.valueOf(r6));     // Catch: Throwable -> L34 Exception -> L36
        if (r1 == null) goto L15;
        IVideoDecodeObserver r8 = r1.getObserver();     // Catch: Throwable -> L34 Exception -> L36
        if (r8 != null) goto L23;
        if (ThunderLog.isInfoValid() == false) goto L38;
        ThunderLog.info("ThunderVideoPlayEngineImp", "onVideoDecodedFrame not found observer uid %d:", new Object[]{Long.valueOf(r6)});     // Catch: Throwable -> L34 Exception -> L36
    L38:
        s_observerLock.readLock().unlock();
        return;
    L23:
        if (this.mUidToVideoIdCallBackInDualStreamMap.get(Long.valueOf(r6)) != null) goto L25;
    L27:
        boolean r7 = true;
    L28:
        if (r7 == false) goto L38;
        r8.onVideoDecodeFrame(r1.getStrUid(), r19, r20, r21, r22, r23);     // Catch: Throwable -> L34 Exception -> L36
        goto L38
    L25:
        if (this.mUidToVideoIdCallBackInDualStreamMap.get(Long.valueOf(r6)).longValue() == r17) goto L27;
        r7 = false;
        goto L28
    L15:
        if (ThunderLog.isInfoValid() == false) goto L38;
        ThunderLog.info("ThunderVideoPlayEngineImp", "onVideoDecodedFrame not found decoder uid %d", new Object[]{Long.valueOf(r6)});     // Catch: Throwable -> L34 Exception -> L36
    L31:
        if (ThunderLog.isInfoValid() == false) goto L38;
        ThunderLog.info("ThunderVideoPlayEngineImp", "onDecodedFrameData empty observer map");     // Catch: Throwable -> L34 Exception -> L36
        goto L38
    L6:
        r6 = this.mC2JavaUidMap.get(Long.valueOf(r5)).longValue();     // Catch: Throwable -> L34 Exception -> L36
    L36:
        e = move-exception;
        ThunderLog.error("ThunderVideoPlayEngineImp", "onDecodedFrameData err=%s", new Object[]{e.toString()});     // Catch: Throwable -> L34
    L34:
        th = move-exception;
        s_observerLock.readLock().unlock();
        throw th;
    }

    @Override // com.thunder.livesdk.video.b
    public void onFirstFrameDecodeNotify(final long r10, long r12, long r14) {
        long r1 = mCallBackPtr;
        if (r1 == 0) goto L13;
        onFirstFrameDecodeNotify(r1, r10, r12, r14);
        if (this.mThunderVideoHandler != null) goto L7;
        return;
    L7:
        if (Thread.currentThread().getId() == this.mThunderVideoHandler.getLooper().getThread().getId()) goto L9;
        this.mThunderVideoHandler.post(new AnonymousClass1(this, r10));
        return;
    L9:
        if (this.mThunderPlayerMultiViewMode.get() == false) goto L15;
        relinkStreamId(r10);
        return;
    L15:
        return;
    }

    @Override // com.thunder.livesdk.video.b
    public void onFirstFrameRenderNotify(long r10, int r12, int r13, long r14) {
        long r1 = mCallBackPtr;
        if (r1 == 0) goto L6;
        onFirstFrameRender(r1, r10, r12, r13, r14);
        return;
    }

    @Override // com.thunder.livesdk.video.b
    public void onHardwareDecodeErrorNotify(long r9, long r11, int r13) {
        long r1 = mCallBackPtr;
        if (r1 == 0) goto L6;
        onHardwareDecodeError(r1, r9, r11, r13);
        return;
    }

    public void onMultiViewSeatInfoChangedNotify(long r1, int r3) {
    }

    public void onPlayEngineLeaveRoom() {
        if (Thread.currentThread().getId() != this.mThunderVideoHandler.getLooper().getThread().getId()) goto L11;
        Iterator<Map.Entry<Integer, c>> r0 = this.mThunderPlayerMultiViewProxyMap.entrySet().iterator();
    L6:
        if (r0.hasNext() == false) goto L10;
        c r1 = r0.next().getValue();
        if (r1 == null) goto L6;
        r1.o();
        r1.f();
        goto L6
    L10:
        this.mVideoMultiViewMap.clear();
        this.mVideoMultiViewRecoverMap.clear();
        this.mStreamKeyStrUidMap.clear();
        return;
    L11:
        this.mThunderVideoHandler.post(new AnonymousClass8(this));
    }

    @Override // com.thunder.livesdk.video.b
    public void onVideoDecodeNotify(VideoDecodeEventNotify r6) {
        long r0 = mCallBackPtr;
        if (r0 == 0) goto L6;
        onVideoDecodedFrames(r0, r6);
        return;
    }

    @Override // com.thunder.livesdk.video.b
    public void onVideoRenderNotify(ArrayList<VideoRenderNotify> r6) {
        long r0 = mCallBackPtr;
        if (r0 == 0) goto L6;
        onVideoRenderedFrames(r0, r6);
        return;
    }

    public int onVideoStreamArrive(final String r12, final long r13, final String r15) {
        VideoDecodeRuntimeInfo.instance().addVideoStream(r13, r15);
        ThunderLog.release("ThunderVideoPlayEngineImp", "onVideoStreamArrive streamKey:%s, streamId:%d, strUid:%s", new Object[]{r12, Long.valueOf(r13), r15});
        if (this.mThunderVideoHandler != null) goto L5;
    L26:
        s_observerLock.writeLock().lock();     // Catch: Throwable -> L18 Exception -> L20
        long r14 = r13 >> 32;     // Catch: Throwable -> L18 Exception -> L20
        if (this.mC2JavaUidMap.get(Long.valueOf(r14)) == null) goto L17;
        long r16 = this.mC2JavaUidMap.get(Long.valueOf(r14)).longValue();     // Catch: Throwable -> L18 Exception -> L20
        if (this.mVideoDecodeObserverMap.get(Long.valueOf(r16)) != null) goto L16;
        this.mVideoDecodeObserverMap.put(Long.valueOf(r16), new StrUidVideoDecodeObserver(this));     // Catch: Throwable -> L18 Exception -> L20
    L16:
        this.mVideoDecodeObserverMap.get(Long.valueOf(r16)).setbObserverEnable(true);     // Catch: Throwable -> L18 Exception -> L20
    L17:
        s_observerLock.writeLock().unlock();
        return 0;
    L20:
        e = move-exception;
        ThunderLog.error("ThunderVideoPlayEngineImp", "onVideoStreamArrive err=%s", new Object[]{e.toString()});     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        s_observerLock.writeLock().unlock();
        throw th;
    L5:
        if (Thread.currentThread().getId() == this.mThunderVideoHandler.getLooper().getThread().getId()) goto L7;
        this.mThunderVideoHandler.post(new AnonymousClass6(this, r12, r15, r13));
        goto L26
    L7:
        if (this.mThunderPlayerMultiViewMode.get() == true) goto L9;
        this.mStreamKeyStrUidMap.put(r12, r15);
        updatePlayNormalVideoStream(r12, r13);
        goto L26
    L9:
        this.mMultiStreamKeyIdMap.put(r12, Long.valueOf(r13));
        this.mStreamKeyStrUidMap.put(r12, r15);
        startPlayVideoStreamArrive(r12, r13);
        goto L26
    }

    public int onVideoStreamStop(String r6, long r7) {
        ThunderLog.release("ThunderVideoPlayEngineImp", "onVideoStreamStop streamKey:" + r6 + ", streamId:" + r7);
        s_observerLock.readLock().lock();     // Catch: Throwable -> L12 Exception -> L14
        long r2 = r7 >> 32;     // Catch: Throwable -> L12 Exception -> L14
        if (this.mC2JavaUidMap.get(Long.valueOf(r2)) == null) goto L11;
        long r1 = this.mC2JavaUidMap.get(Long.valueOf(r2)).longValue();     // Catch: Throwable -> L12 Exception -> L14
        StrUidVideoDecodeObserver r3 = this.mVideoDecodeObserverMap.get(Long.valueOf(r1));     // Catch: Throwable -> L12 Exception -> L14
        if (r3 == null) goto L9;
        r3.setbObserverEnable(false);     // Catch: Throwable -> L12 Exception -> L14
    L9:
        if (this.mUidToVideoIdCallBackInDualStreamMap.get(Long.valueOf(r1)) == null) goto L11;
        this.mUidToVideoIdCallBackInDualStreamMap.remove(Long.valueOf(r1));     // Catch: Throwable -> L12 Exception -> L14
    L11:
        s_observerLock.readLock().unlock();
        VideoDecodeRuntimeInfo.instance().removeVideoStream(r7);
        return 0;
    L14:
        e = move-exception;
        ThunderLog.error("ThunderVideoPlayEngineImp", "onVideoStreamStop err=%s", new Object[]{e.toString()});     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        s_observerLock.readLock().unlock();
        throw th;
    }

    @Override // com.thunder.livesdk.video.b
    public void onViewStateNotify(long r7, int r9) {
        long r1 = mCallBackPtr;
        if (r1 == 0) goto L6;
        onViewStateNotify(r1, r7, r9);
        return;
    }

    public void playInit() {
        this.mThunderVideoPlayListener = new f(YYVideoLibMgr.instance().getAppContext(), this);
        YYVideoLibMgr.instance().setVideoInfoListener("Thunder", this.mThunderVideoPlayListener);
        d r0 = new d(YYVideoLibMgr.instance().getAppContext());
        this.mVideoPlayHiidoUtil = r0;
        r0.e();
        if (s_observerLock != null) goto L5;
        s_observerLock = new ReentrantReadWriteLock();
    L5:
        this.mVideoDecodeObserverMap = new ConcurrentHashMap();
        com.yy.base.taskexecutor.hook.b r1 = new com.yy.base.taskexecutor.hook.b("ThunderPlayEngine", "\u200bcom.thunder.livesdk.video.ThunderVideoPlayEngineImp", "com.thunder.livesdk.video.ThunderVideoPlayEngineImp#playInit");
        this.mThunderVideoHandlerThread = r1;
        r1.setPriority(10);
        com.yy.base.taskexecutor.hook.f.h(this.mThunderVideoHandlerThread, "\u200bcom.thunder.livesdk.video.ThunderVideoPlayEngineImp").start();
        this.mThunderVideoHandler = new Handler(this.mThunderVideoHandlerThread.getLooper());
        this.mVideoStreamInfoMap = new ConcurrentHashMap();
        this.mMultiVideoScaleModeMap = new ConcurrentHashMap();
        this.mMultiVideoMirrorModeMap = new ConcurrentHashMap();
        this.mMultiStreamKeyIdMap = new ConcurrentHashMap();
        this.mUidToVideoIdCallBackInDualStreamMap = new ConcurrentHashMap();
        com.yy.videoplayer.stat.f.a().j(this);
        setRemotePlayType(1);
        new ThunderVideoConfig().a();
    }

    public boolean queryOnlyDecoded(long r6, long r8) {
        boolean r0 = true;
        s_observerLock.readLock().lock();     // Catch: Throwable -> L16 Exception -> L18
        this.mC2JavaUidMap.put(Long.valueOf(r6 >> 32), Long.valueOf(r8));     // Catch: Throwable -> L16 Exception -> L18
        ConcurrentHashMap<Long, StrUidVideoDecodeObserver> r7 = this.mVideoDecodeObserverMap;     // Catch: Throwable -> L16 Exception -> L18
        IVideoDecodeObserver r9 = null;
        if (r7 != null) goto L6;
    L11:
        IVideoDecodeObserver r10 = null;
    L12:
        if (r9 == null) goto L14;
        if (r10 == null) goto L14;
    L15:
        s_observerLock.readLock().unlock();
        return r0;
    L14:
        r0 = false;
        goto L15
    L6:
        if (r7.isEmpty() == true) goto L11;
        StrUidVideoDecodeObserver r11 = this.mVideoDecodeObserverMap.get(Long.valueOf(r8));     // Catch: Throwable -> L16 Exception -> L18
        if (r11 == null) goto L10;
        r9 = r11.getObserver();     // Catch: Throwable -> L16 Exception -> L18
    L10:
        IVideoDecodeObserver r4 = r9;
        r9 = r11;
        r10 = r4;
    L18:
        e = move-exception;
        ThunderLog.error("ThunderVideoPlayEngineImp", "queryOnlyDecoded err=%s", new Object[]{e.toString()});     // Catch: Throwable -> L16
        s_observerLock.readLock().unlock();
        return false;
    L16:
        th = move-exception;
        s_observerLock.readLock().unlock();
        throw th;
    }

    public void removeVideoFrameObserver(long r8, String r10) {
        if (ThunderLog.isInfoValid() == false) goto L28;
        ThunderLog.info("ThunderVideoPlayEngineImp", "removeVideoFrameObserver uid:%d, strUid:%s", new Object[]{Long.valueOf(r8), r10});
    L28:
        s_observerLock.writeLock().lock();     // Catch: Throwable -> L20 Exception -> L22
        if (this.mVideoDecodeObserverMap.get(Long.valueOf(r8)) == null) goto L9;
        this.mVideoDecodeObserverMap.get(Long.valueOf(r8)).removeObserver();     // Catch: Throwable -> L20 Exception -> L22
    L9:
        if (this.mC2JavaUidMap.containsValue(Long.valueOf(r8)) == false) goto L17;
        Iterator<Long> r11 = this.mC2JavaUidMap.keySet().iterator();     // Catch: Throwable -> L20 Exception -> L22
    L12:
        if (r11.hasNext() == false) goto L17;
        Long r0 = r11.next();     // Catch: Throwable -> L20 Exception -> L22
        if (this.mC2JavaUidMap.get(r0).longValue() != r8) goto L12;
        this.mC2JavaUidMap.remove(r0);     // Catch: Throwable -> L20 Exception -> L22
    L17:
        if (this.mUidToVideoIdCallBackInDualStreamMap.get(Long.valueOf(r8)) == null) goto L24;
        this.mUidToVideoIdCallBackInDualStreamMap.remove(Long.valueOf(r8));     // Catch: Throwable -> L20 Exception -> L22
    L24:
        s_observerLock.writeLock().unlock();
        return;
    L22:
        e = move-exception;
        ThunderLog.error("ThunderVideoPlayEngineImp", "removeVideoFrameObserver err=%s", new Object[]{e.toString()});     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        s_observerLock.writeLock().unlock();
        throw th;
    }

    public int setAIParameter(HashMap<String, HashMap<String, String>> r3) {
        ThunderLog.release("ThunderVideoPlayEngineImp", "setAIParameter:" + r3.toString());
        return YYVideoLibMgr.instance().setAIParameter(r3);
    }

    public void setVideoPlayEngineCallBack(long r1) {
        mCallBackPtr = r1;
    }

    public void setVideoPlayType(final int r6) {
        if (ThunderLog.isInfoValid() == false) goto L6;
        ThunderLog.info("ThunderVideoPlayEngineImp", "setVideoPlayType playType:" + r6);
    L6:
        if (this.mThunderVideoHandler != null) goto L8;
        return;
    L8:
        if (Thread.currentThread().getId() != this.mThunderVideoHandler.getLooper().getThread().getId()) goto L10;
        setRemotePlayType(r6);
        return;
    L10:
        this.mThunderVideoHandler.post(new AnonymousClass9(this, r6));
    }

    public int startPlayVideoStream(final String r16, final Object r17, final int r18, final int r19, final int r20, final boolean r21, final int r22, final boolean r23) {
        if (r16 != null) goto L5;
    L17:
        ThunderLog.error("ThunderVideoPlayEngineImp", "ERROR startPlayVideoStream without right key:%s, scaleMode:%d, mirrorMode:%d, bSupportHdwDecode:%b, dynamicRangeType:%d, isKeepImage:%b", new Object[]{r16, Integer.valueOf(r18), Integer.valueOf(r19), Boolean.valueOf(r21), Integer.valueOf(r22), Boolean.valueOf(r23)});
        return -1;
    L5:
        if (r16.isEmpty() == true) goto L17;
        ThunderLog.release("ThunderVideoPlayEngineImp", "startPlayVideoStream streamKey:" + r16 + " toView:" + r17 + " scaleMode:" + r18 + " mirrorMode:" + r19 + " encodeType:" + r20 + " bSupportHdwDecode:" + r21 + " dynamicRangeType:" + r22 + " isKeepImage:" + r23);
        if (this.mThunderVideoHandler != null) goto L10;
    L16:
        return 0;
    L10:
        if (Thread.currentThread().getId() == this.mThunderVideoHandler.getLooper().getThread().getId()) goto L12;
        this.mThunderVideoHandler.post(new AnonymousClass2(this, r16, r17, r18, r19, r22, r23, r20, r21));
        goto L16
    L12:
        if (this.mThunderPlayerMultiViewMode.get() == true) goto L14;
        startPlayNormalVideoStream(r16, r17, r18, r19, r22, r23);
        goto L16
    L14:
        startPlayMultiVideoStream(r16, r17, r18, r19, r20, r21, r22, r23);
        goto L16
    }

    public int stopPlayVideoStream(final String r6, final boolean r7) {
        ThunderLog.release("ThunderVideoPlayEngineImp", "stopPlayVideoStream streamKey:" + r6 + ", isKeepImage:" + r7);
        if (this.mThunderVideoHandler != null) goto L5;
        return 0;
    L5:
        if (Thread.currentThread().getId() == this.mThunderVideoHandler.getLooper().getThread().getId()) goto L7;
        this.mThunderVideoHandler.post(new AnonymousClass4(this, r6, r7));
        return 0;
    L7:
        if (this.mThunderPlayerMultiViewMode.get() == true) goto L9;
        stopPlayNormalVideoStream(r6, r7);
        return 0;
    L9:
        stopPlayMultiVideoStream(r6, r7);
        return 0;
    }

    public boolean switchDualVideoView(final String r7, final String r8, final int r9) {
        if (r7 != null) goto L5;
    L20:
        ThunderLog.error("ThunderVideoPlayEngineImp", "ERROR switchDualVideoView without right dstkey:%s, srcKey:%s", new Object[]{r7, r8});
        return false;
    L5:
        if (r7.isEmpty() == true) goto L20;
        if (r8 == null) goto L20;
        if (r8.isEmpty() == true) goto L20;
        if (ThunderLog.isInfoValid() == false) goto L14;
        ThunderLog.info("ThunderVideoPlayEngineImp", "switchDualVideoView dstStreamKey:%s srcStreamKey:%s dstEncodeType:%d", new Object[]{r7, r8, Integer.valueOf(r9)});
    L14:
        if (this.mThunderVideoHandler != null) goto L16;
    L19:
        return true;
    L16:
        if (Thread.currentThread().getId() != this.mThunderVideoHandler.getLooper().getThread().getId()) goto L18;
        switchDualVideoViewUI(r7, r8, r9);
        goto L19
    L18:
        this.mThunderVideoHandler.post(new AnonymousClass3(this, r7, r8, r9));
        goto L19
    }

    public boolean updatePlayVideoView(final String r9, final Object r10, final int r11, final int r12) {
        if (r9 != null) goto L5;
    L32:
        return false;
    L5:
        if (r9.isEmpty() == true) goto L32;
        if (ThunderLog.isInfoValid() == false) goto L11;
        ThunderLog.info("ThunderVideoPlayEngineImp", "updatePlayVideoView streamKey:" + r9 + ", toView:" + r10 + ", scaleMode:" + r11 + ", mirrorMode:" + r12);
    L11:
        if (this.mThunderVideoHandler != null) goto L13;
        return true;
    L13:
        if (Thread.currentThread().getId() == this.mThunderVideoHandler.getLooper().getThread().getId()) goto L15;
        this.mThunderVideoHandler.post(new AnonymousClass5(this, r9, r10, r11, r12));
        return true;
    L15:
        if (this.mThunderPlayerMultiViewMode.get() == true) goto L17;
        updateNormalPlayVideoView(r9, r10, r11, r12);
        return true;
    L17:
        if (r10 != null) goto L20;
        return false;
    L20:
        if (this.mVideoMultiViewMap.get(r9) != null) goto L23;
        return false;
    L23:
        if (this.mVideoMultiViewMap.get(r9).i() != null) goto L25;
    L28:
        this.mMultiVideoMirrorModeMap.put(r9, Integer.valueOf(r12));
        this.mMultiVideoScaleModeMap.put(r9, Integer.valueOf(r11));
        this.mVideoMultiViewMap.get(r9).r(r9, r12);
        this.mVideoMultiViewMap.get(r9).s(r9, r11);
        return true;
    L25:
        if (this.mVideoMultiViewMap.get(r9).i().equals(r10) == true) goto L28;
        ThunderLog.warn("ThunderVideoPlayEngineImp", "may toView is change!");
        return false;
    }

    public boolean updateUserSeat(final String r9, final Object r10, final int r11, final boolean r12) {
        ThunderLog.release("ThunderVideoPlayEngineImp", "updateUserSeat streamKey:" + r9 + ", toView:" + r10 + ", seat:" + r11 + ", isKeepImage:" + r12);
        if (this.mThunderVideoHandler != null) goto L5;
        return true;
    L5:
        if (Thread.currentThread().getId() == this.mThunderVideoHandler.getLooper().getThread().getId()) goto L7;
        this.mThunderVideoHandler.post(new AnonymousClass10(this, r9, r10, r11, r12));
        return true;
    L7:
        if (this.mThunderPlayerMultiViewMode.get() == false) goto L13;
        updateSeat(r9, r10, r11, r12);
        return true;
    L13:
        return true;
    }
}
