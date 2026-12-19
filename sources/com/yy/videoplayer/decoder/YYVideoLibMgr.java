package com.yy.videoplayer.decoder;

import android.content.Context;
import com.yy.videoplayer.VideoDecodeEventNotify;
import com.yy.videoplayer.VideoRenderNotify;
import com.yy.videoplayer.a;
import com.yy.videoplayer.b;
import com.yy.videoplayer.utils.g;
import com.yy.videoplayer.utils.k;
import com.yy.videoplayer.utils.n;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes10.dex */
public class YYVideoLibMgr {
    private static byte[] SYNC_FLAG;
    private static final AtomicBoolean mForceCloseHDRDecode = null;
    private static final Object mHEVCMainHDR10CheckLock = null;
    private static YYVideoLibMgr mInstance;
    private static boolean mOnlyDeconded;
    private static final AtomicBoolean mSupportHEVCMainHDR10 = null;
    private boolean mApiEnableVFICfg;
    private String mAppName;
    private String mAppVersion;
    private Context mApplicationContext;
    private boolean mArgoEnableVFICfg;
    private String mDeviceModel;
    private String mDeviceOsVersion;
    private int mHardDirectRenderConfig;
    private String mLogPath;
    private HashMap<String, String> mVFIAIModelPath;
    private ConcurrentLinkedQueue<a> mVideoInfoCBList;
    private ConcurrentHashMap<String, a> mVideoInfoCBMap;
    private ConcurrentLinkedQueue<b> mYYVideoLibInfoList;
    private ConcurrentHashMap<String, b> mYYVideoLibInfoMap;
    private ReentrantReadWriteLock syncLock;

    public static class MediaDecodeConfigKey {
        public MediaDecodeConfigKey() {
        }
    }

    static {
        SYNC_FLAG = new byte[1];
        mHEVCMainHDR10CheckLock = new Object();
        mSupportHEVCMainHDR10 = new AtomicBoolean(false);
        mForceCloseHDRDecode = new AtomicBoolean(false);
        mOnlyDeconded = false;
        com.yy.hiyo.aab.aop.a.d("yydec265");     // Catch: UnsatisfiedLinkError -> L5
        n.e(null, "[Decoder ]", "loadLibrary yydec265...");     // Catch: UnsatisfiedLinkError -> L5
        return;
    L5:
        e = move-exception;
        n.c(null, "[Decoder ]", "loadLibrary yydec265 Exception:" + e.toString());
    }

    public YYVideoLibMgr() {
        this.mAppVersion = "";
        this.mAppName = "";
        this.mDeviceOsVersion = "";
        this.mDeviceModel = "";
        this.mYYVideoLibInfoList = new ConcurrentLinkedQueue();
        this.mVideoInfoCBList = new ConcurrentLinkedQueue();
        this.mYYVideoLibInfoMap = new ConcurrentHashMap();
        this.mVideoInfoCBMap = new ConcurrentHashMap();
        this.mHardDirectRenderConfig = 0;
        this.syncLock = new ReentrantReadWriteLock();
        this.mArgoEnableVFICfg = false;
        this.mApiEnableVFICfg = false;
        this.mVFIAIModelPath = new HashMap();
    }

    public static void OnFirstFrameDecodeNotify(long r7, long r9, long r11) {
        instance().onFirstFrameDecodeNotify(r7, r9, r11);
    }

    public static boolean getOnlyDecoded() {
        return mOnlyDeconded;
    }

    public static YYVideoLibMgr instance() {
        if (mInstance != null) goto L15;
        byte[] r0 = SYNC_FLAG;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (mInstance != null) goto L9;
        mInstance = new YYVideoLibMgr();     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return mInstance;
    }

    public static void notifySetOnlyDecoded(boolean r3) {
        n.e("YYVideoLibMgr", "[Decoder ]", "notifySetOnlyDecoded:" + r3);
        mOnlyDeconded = r3;
    }

    private static void testMediaCodecHDR10() {
    }

    public void deInit(String r4) {
        this.mAppVersion = "";
        this.mAppName = "";
        this.mDeviceOsVersion = "";
        this.mDeviceModel = "";
        this.mLogPath = null;
        n.m(null);
        this.syncLock.writeLock().lock();
        b r1 = this.mYYVideoLibInfoMap.remove(r4);
        if (r1 == null) goto L5;
        this.mYYVideoLibInfoList.remove(r1);
    L5:
        a r5 = this.mVideoInfoCBMap.remove(r4);
        if (r5 == null) goto L8;
        this.mVideoInfoCBList.remove(r5);
    L8:
        this.syncLock.writeLock().unlock();
        VideoDecoderCenterExt.deInit();
        mInstance = null;
        mForceCloseHDRDecode.set(false);
        n.e(this, "[Api     ]", "deInit " + this.mYYVideoLibInfoMap.size() + ":" + this.mVideoInfoCBMap.size());
    }

    public boolean getApiEnableVFICfg() {
        return this.mApiEnableVFICfg;
    }

    public Context getAppContext() {
        return this.mApplicationContext;
    }

    public String getAppName() {
        return this.mAppName;
    }

    public String getAppVersion() {
        return this.mAppVersion;
    }

    public boolean getArgoEnableVFICfg() {
        return this.mArgoEnableVFICfg;
    }

    public int getConfig(int r1) {
        return 0;
    }

    public String getDeviceModel() {
        return this.mDeviceModel;
    }

    public String getDeviceOsVersion() {
        return this.mDeviceOsVersion;
    }

    public int getHardDirectRender() {
        return this.mHardDirectRenderConfig;
    }

    public boolean getIsRooted() {
        this.syncLock.readLock().lock();
        if (this.mYYVideoLibInfoList.size() != 0) goto L6;
        this.syncLock.readLock().unlock();
        return false;
    L6:
        b r0 = this.mYYVideoLibInfoList.peek();
        this.syncLock.readLock().unlock();
        return r0.b();
    }

    public String getLogFilePath() {
        return this.mLogPath;
    }

    public long getSubSid() {
        return 0;
    }

    public long getTopSid() {
        return 0;
    }

    public long getUserId() {
        return 0;
    }

    public HashMap<String, String> getVFIAIModelPath() {
        return this.mVFIAIModelPath;
    }

    public Context getmCtx() {
        return null;
    }

    public void init(Context r1, String r2, String r3, String r4, String r5, String r6) {
        this.mApplicationContext = r1.getApplicationContext();
        this.mAppVersion = r2;
        this.mAppName = r3;
        this.mDeviceOsVersion = r4;
        this.mDeviceModel = r5;
        this.mLogPath = r6;
        if (r6 == null) goto L5;
        n.m(r6);
    L5:
        GLVersionUtils.holdGLVersion(this.mApplicationContext);
        StateMonitor.instance().init();
        com.yy.videoplayer.codecrank.a.e();
        g.c(this.mApplicationContext);
        testMediaCodecHDR10();
        n.e(this, "[Api     ]", " ********************************************************************\n * YYVideoPlayer Version  : 200.3.8.0.8\n * Application Name    : " + this.mAppName + "\n * Application Version : " + this.mAppVersion + "\n * Device Model        : " + this.mDeviceModel + "\n * Android Version     : " + this.mDeviceOsVersion + "\n * OpenGL ES Version   : " + Integer.toHexString(GLVersionUtils.getGlVersion()) + "\n * Flavor              : fullvideo\n * sw265               : true\n ********************************************************************");
    }

    public boolean isLibraryLoaded() {
        this.syncLock.readLock().lock();
        if (this.mYYVideoLibInfoList.size() != 0) goto L6;
        this.syncLock.readLock().unlock();
        return false;
    L6:
        b r0 = this.mYYVideoLibInfoList.peek();
        this.syncLock.readLock().unlock();
        return r0.d();
    }

    public boolean isSupportHEVCMainHDR10() {
        Object r0 = mHEVCMainHDR10CheckLock;
        monitor-enter(r0);
        boolean r1 = mSupportHEVCMainHDR10.get();     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        if (r1 == true) goto L8;
    L10:
        return false;
    L8:
        if (mForceCloseHDRDecode.get() == true) goto L10;
        return true;
    L12:
        th = move-exception;
        throw th;
    }

    public boolean isSupportSurfaceTextureHDR() {
        return false;
    }

    public void notifyHardwareCodecConfigured(boolean r3, boolean r4, boolean r5, boolean r6) {
        this.syncLock.readLock().lock();
        ConcurrentLinkedQueue<b> r0 = this.mYYVideoLibInfoList;
        if (r0 != null) goto L6;
    L4:
        this.syncLock.readLock().unlock();
        return;
    L6:
        Iterator<b> r1 = r0.iterator();
    L8:
        if (r1.hasNext() == false) goto L4;
        r1.next().k(r3, r4, r5, r6);
        goto L8
    }

    public void onCoefficientOfVariationOfRenderInterval(long r13, long r15, long r17, double r19) {
        this.syncLock.readLock().lock();
        if (this.mYYVideoLibInfoList.size() != 0) goto L6;
    L4:
        this.syncLock.readLock().unlock();
        return;
    L6:
        Iterator<b> r1 = this.mYYVideoLibInfoList.iterator();
    L8:
        if (r1.hasNext() == false) goto L4;
        r1.next().j(r13, r15, r17, r19);
        goto L8
    }

    public void onDecodeEventNotify(VideoDecodeEventNotify r3) {
        this.syncLock.readLock().lock();
        if (this.mYYVideoLibInfoList.size() != 0) goto L6;
    L4:
        this.syncLock.readLock().unlock();
        return;
    L6:
        Iterator<b> r0 = this.mYYVideoLibInfoList.iterator();
    L8:
        if (r0.hasNext() == false) goto L4;
        r0.next().h(r3);
        goto L8
    }

    public void onDecodedFrameData(long r13, int r15, int r16, byte[] r17, int r18, long r19) {
        this.syncLock.readLock().lock();
        if (this.mYYVideoLibInfoList.size() != 0) goto L6;
    L4:
        this.syncLock.readLock().unlock();
        return;
    L6:
        Iterator<b> r2 = this.mYYVideoLibInfoList.iterator();
    L8:
        if (r2.hasNext() == false) goto L4;
        r2.next().onDecodedFrameData(r13, r15, r16, r17, r18, r19);     // Catch: Exception -> L12
    L12:
        e = move-exception;
        n.c(this, "[Decoder ]", "onDecodedFrameData exception:" + e.toString());
        goto L8
    }

    public void onFirstFrameDecodeNotify(long r10, long r12, long r14) {
        n.e(this, "[Decoder ]", "onFirstFrameDecodeNotify " + r10 + ", pts:" + r12 + ", happenTime:" + r14);
        this.syncLock.readLock().lock();
        if (this.mYYVideoLibInfoList.size() != 0) goto L6;
    L4:
        this.syncLock.readLock().unlock();
        return;
    L6:
        Iterator<b> r0 = this.mYYVideoLibInfoList.iterator();
    L8:
        if (r0.hasNext() == false) goto L4;
        r0.next().onFirstFrameDecodeNotify(r10, r12, r14);
        goto L8
    }

    public void onFirstFrameRenderNotify(long r16, long r18, long r20, long r22, int r24) {
        n.e(this, "[Render  ]", "onFirstFrameRenderNotify userGroupId:" + r16 + " streamId:" + r18 + ",now " + k.b());
        this.syncLock.readLock().lock();
        if (this.mYYVideoLibInfoList.size() == 0) goto L8;
        Iterator<b> r1 = this.mYYVideoLibInfoList.iterator();
    L6:
        if (r1.hasNext() == false) goto L8;
        r1.next().g(r16, r18, r20, r22, r24);
    L8:
        this.syncLock.readLock().unlock();
    }

    public void onFirstFrameSeeNotify(long r10, long r12, int r14, int r15) {
        n.e(this, "[Render  ]", "onFirstFrameSeeNotify  streamId:" + r10 + ":" + r14 + "*" + r15 + ":" + r12 + ",now " + k.b());
        this.syncLock.readLock().lock();
        if (this.mYYVideoLibInfoList.size() != 0) goto L6;
    L4:
        this.syncLock.readLock().unlock();
        return;
    L6:
        Iterator<b> r0 = this.mYYVideoLibInfoList.iterator();
    L8:
        if (r0.hasNext() == false) goto L4;
        r0.next().c(r10, r12, r14, r15);
        goto L8
    }

    public void onHardwareDecodeErrorNotify(long r9, long r11, int r13) {
        n.c(this, "[Decoder ]", "onHardwareDecodeErrorNotify userGroupId:" + r9 + " streamId:" + r11 + " errorType:" + r13);
        if (r13 != 0) goto L5;
        mForceCloseHDRDecode.set(true);
    L5:
        this.syncLock.readLock().lock();
        if (this.mYYVideoLibInfoList.size() != 0) goto L9;
    L7:
        this.syncLock.readLock().unlock();
        return;
    L9:
        Iterator<b> r0 = this.mYYVideoLibInfoList.iterator();
    L11:
        if (r0.hasNext() == false) goto L7;
        r0.next().onHardwareDecodeErrorNotify(r9, r11, r13);
        goto L11
    }

    public void onHardwareDecodeWrongFrameNotify(long r9, String r11, byte[] r12, byte[] r13) {
        n.c(this, "[Decoder ]", "onHardwareDecodeWrongFrameNotify streamID:" + r9 + " name:" + r11);
        this.syncLock.readLock().lock();
        if (this.mYYVideoLibInfoList.size() != 0) goto L6;
    L4:
        this.syncLock.readLock().unlock();
        return;
    L6:
        Iterator<b> r0 = this.mYYVideoLibInfoList.iterator();
    L8:
        if (r0.hasNext() == false) goto L4;
        r0.next().a(r9, r11, r12, r13);
        goto L8
    }

    public void onUpdatePts(long r3, long r5) {
        this.syncLock.readLock().lock();
        if (this.mVideoInfoCBList.size() != 0) goto L6;
    L4:
        this.syncLock.readLock().unlock();
        return;
    L6:
        Iterator<a> r0 = this.mVideoInfoCBList.iterator();
    L8:
        if (r0.hasNext() == false) goto L4;
        r0.next().f(r3, r5);
        goto L8
    }

    public void onUpdateVideoSizeChanged(long r3, int r5, int r6) {
        this.syncLock.readLock().lock();
        if (this.mVideoInfoCBList.size() != 0) goto L6;
    L4:
        this.syncLock.readLock().unlock();
        return;
    L6:
        Iterator<a> r0 = this.mVideoInfoCBList.iterator();
    L8:
        if (r0.hasNext() == false) goto L4;
        r0.next().onUpdateVideoSizeChanged(r3, r5, r6);
        goto L8
    }

    public void onVideoRenderNotify(ArrayList<VideoRenderNotify> r3) {
        this.syncLock.readLock().lock();
        if (this.mYYVideoLibInfoList.size() != 0) goto L6;
    L4:
        this.syncLock.readLock().unlock();
        return;
    L6:
        Iterator<b> r0 = this.mYYVideoLibInfoList.iterator();
    L8:
        if (r0.hasNext() == false) goto L4;
        r0.next().onVideoRenderNotify(r3);
        goto L8
    }

    public void onViewPlayEventNotify(long r12, long r14, int r16, long r17) {
        this.syncLock.readLock().lock();
        if (this.mYYVideoLibInfoList.size() != 0) goto L6;
    L4:
        this.syncLock.readLock().unlock();
        return;
    L6:
        Iterator<b> r1 = this.mYYVideoLibInfoList.iterator();
    L8:
        if (r1.hasNext() == false) goto L4;
        r1.next().i(r12, r14, r16, r17);
        goto L8
    }

    public void onViewStateNotify(long r3, int r5) {
        n.e(this, "[Render  ]", "onViewStateNotify streamId:" + r3 + " viewState" + r5);
        this.syncLock.readLock().lock();
        if (this.mYYVideoLibInfoList.size() != 0) goto L6;
    L4:
        this.syncLock.readLock().unlock();
        return;
    L6:
        Iterator<b> r0 = this.mYYVideoLibInfoList.iterator();
    L8:
        if (r0.hasNext() == false) goto L4;
        r0.next().onViewStateNotify(r3, r5);
        goto L8
    }

    public int setAIParameter(HashMap<String, HashMap<String, String>> r3) {
        if (r3.isEmpty() == false) goto L6;
        return -1;
    L6:
        n.e(this, "[VFI     ]", "setAIParameter:" + r3.toString());
        return 0;
    }

    public void setConfig(int r1, Object r2) {
        if (r1 != 0) goto L11;
        if (r2 != null) goto L6;
        return;
    L6:
        if ((r2 instanceof Integer) == false) goto L10;
        this.mHardDirectRenderConfig = ((Integer) r2).intValue();
        return;
    L10:
        return;
    }

    public void setConfigs(int r3, Map<Integer, Integer> r4) {
        this.syncLock.readLock().lock();
        if (this.mYYVideoLibInfoList.size() != 0) goto L6;
    L4:
        this.syncLock.readLock().unlock();
        return;
    L6:
        Iterator<b> r0 = this.mYYVideoLibInfoList.iterator();
    L8:
        if (r0.hasNext() == false) goto L4;
        r0.next().e(r3, r4);
        goto L8
    }

    public void setRunTimeStamp(String r1, long r2) {
    }

    public void setVideoInfoCallback(String r3, a r4) {
        this.syncLock.readLock().lock();
        if (this.mVideoInfoCBList.size() == 0) goto L11;
        Iterator<a> r0 = this.mVideoInfoCBList.iterator();
    L6:
        if (r0.hasNext() == false) goto L11;
        if (r0.next().equals(r4) == false) goto L6;
        this.syncLock.readLock().unlock();
        return;
    L11:
        this.syncLock.readLock().unlock();
        this.syncLock.writeLock().lock();
        this.mVideoInfoCBList.add(r4);
        this.mVideoInfoCBMap.put(r3, r4);
        this.syncLock.writeLock().unlock();
    }

    public void setVideoInfoListener(String r3, b r4) {
        this.syncLock.readLock().lock();
        if (this.mYYVideoLibInfoList.size() == 0) goto L11;
        Iterator<b> r0 = this.mYYVideoLibInfoList.iterator();
    L6:
        if (r0.hasNext() == false) goto L11;
        if (r0.next().equals(r4) == false) goto L6;
        this.syncLock.readLock().unlock();
        return;
    L11:
        this.syncLock.readLock().unlock();
        this.syncLock.writeLock().lock();
        this.mYYVideoLibInfoList.add(r4);
        this.mYYVideoLibInfoMap.put(r3, r4);
        this.syncLock.writeLock().unlock();
    }

    public void updateArgoConfig(HashMap<String, String> r1) {
        r1.isEmpty();
    }
}
