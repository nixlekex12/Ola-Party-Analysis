package com.metabolt.impl;

import android.util.Base64;
import com.metabolt.MTBFaceEmotion;
import com.metabolt.MTBFaceShapeInfo;
import com.metabolt.MTBTrackEngine;
import com.metabolt.MetaBoltTypes;
import com.metabolt.facesync.FaceShapeWrapper;
import com.metabolt.facesync.FaceSyncWrapper;
import com.metabolt.lipsync.LipSyncWrapper;
import com.metabolt.log.MetaBoltLog;
import com.metabolt.unity.ITrackEngineDelegate;
import com.metabolt.utils.FileUtil;
import com.metabolt.utils.UnityMessageUtil;
import com.venus.Venus;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class MTBTrackEngineImpl implements MTBTrackEngine, ITrackEngineDelegate {
    private static final String mResetBase64String = null;
    private static final byte[] mResetBuffer = null;
    private final String TAG;
    private final long kPrintTime;
    private final FaceSyncWrapper.IMTBAvatarDataCallback mAvatarDataCallback;
    private MTBTrackEngine.TrackFaceEmotionHandler mEmotionHandler;
    private final Object mEmotionLock;
    private final FaceSyncWrapper.IMTBAvatarDataCallback mFaceShapeAvatarDataCallback;
    private MTBTrackEngine.FaceShapePreviewDetectionHandler mFaceShapePreviewDetectionHandler;
    private FaceShapeWrapper mFaceShapeWrapper;
    private FaceSyncWrapper mFaceSyncWrapper;
    private volatile long mLastDriveUpdateTime;
    private long mLastProgressTime;
    private LipSyncWrapper mLipSyncWrapper;
    private final AtomicBoolean mPauseActive;
    private volatile int mPlayCurrentTimestamp;
    private volatile int mPlayTotalTimestamp;
    private int mTrackMode;
    private int mUnityPlayTimestamp;
    private int mUpdateProgressNum;

    static {
        byte[] r0 = new byte[1];
        mResetBuffer = r0;
        mResetBase64String = Base64.encodeToString(r0, 2);
    }

    MTBTrackEngineImpl() {
        this.TAG = "MTBTrackEngineImpl";
        this.mEmotionLock = new Object();
        this.mEmotionHandler = null;
        this.mFaceShapePreviewDetectionHandler = null;
        this.mTrackMode = 1;
        this.mAvatarDataCallback = new AnonymousClass1(this);
        this.mFaceShapeAvatarDataCallback = new AnonymousClass2(this);
        this.mLipSyncWrapper = null;
        this.mFaceSyncWrapper = null;
        this.mFaceShapeWrapper = null;
        this.kPrintTime = 20000;
        this.mUpdateProgressNum = 0;
        this.mLastProgressTime = 0;
        this.mLastDriveUpdateTime = 0;
        this.mPauseActive = new AtomicBoolean(true);
        this.mPlayCurrentTimestamp = 0;
        this.mPlayTotalTimestamp = 0;
        this.mUnityPlayTimestamp = 0;
        UnityMessageUtil.instance().setTrackCallback(this);
    }

    static /* synthetic */ Object access$000(MTBTrackEngineImpl r0) {
        return r0.mEmotionLock;
    }

    static /* synthetic */ MTBTrackEngine.TrackFaceEmotionHandler access$100(MTBTrackEngineImpl r0) {
        return r0.mEmotionHandler;
    }

    static /* synthetic */ MTBTrackEngine.FaceShapePreviewDetectionHandler access$200(MTBTrackEngineImpl r0) {
        return r0.mFaceShapePreviewDetectionHandler;
    }

    public static byte[] getResetBuffer() {
        return mResetBuffer;
    }

    public static String getResetString() {
        return mResetBase64String;
    }

    public static boolean isValidEmotion(MTBFaceEmotion r5) {
        if (r5 != null) goto L5;
        return false;
    L5:
        if (r5.isReset() == false) goto L8;
        return true;
    L8:
        if (r5.mBs53Data == null) goto L19;
        int r2 = 0;
    L10:
        byte[] r3 = r5.mBs53Data;
        if (r2 >= r3.length) goto L21;
        if (r3[r2] >= 3) goto L14;
        r2 = r2 + 1;
        goto L10
    L14:
        return true;
    L21:
        return false;
    L19:
        return false;
    }

    @Override // com.metabolt.MTBTrackEngine
    public int applyAudioPCMData(byte[] r7, int r8, int r9, int r10, boolean r11) {
        if (this.mTrackMode != 0) goto L27;
        LipSyncWrapper r0 = this.mLipSyncWrapper;
        if (r0 == null) goto L32;
        Venus.VN_LipSyncData r12 = r0.applyAudioData(r7, r7.length, r9, r8, r11);
        if (r12 != null) goto L10;
        return -30;
    L10:
        if (r12.blendshapes53() == null) goto L31;
        Object r13 = this.mEmotionLock;
        monitor-enter(r13);
    L22:
        th = move-exception;
        throw th;
    L15:
        if (this.mEmotionHandler == null) goto L19;
        MTBFaceEmotion r14 = new MTBFaceEmotion();     // Catch: Throwable -> L22
        r14.mBs53Data = r12.blendshapes53();     // Catch: Throwable -> L22
        r14.mHeadPose = r12.head_pose;     // Catch: Throwable -> L22
        if (isValidEmotion(r14) == false) goto L19;
        this.mEmotionHandler.onRecvTrackEmotionInfo(r14);     // Catch: Throwable -> L22
    L19:
        monitor-exit(r13);     // Catch: Throwable -> L22
        return 0;
    L31:
        return -30;
    L32:
        return -6;
    L27:
        return -6;
    }

    @Override // com.metabolt.MTBTrackEngine
    public int applyFaceShapePreviewDetection(MetaBoltTypes.MTBFaceShapeData r4) {
        if (r4 != null) goto L6;
        return -2;
    L6:
        if ((r4 instanceof MTBFaceShapeVideoData) == false) goto L9;
        MTBFaceShapeVideoData r5 = (MTBFaceShapeVideoData) r4;
        return this.mFaceShapeWrapper.asyncApplyVideoData(r5.videoFrame, r5.isHorizontalFlip, r5.rotation);
    L9:
        MetaBoltLog.error("MTBTrackEngineImpl", "applyFaceShapeData not support type");
        return -2;
    }

    @Override // com.metabolt.MTBTrackEngine
    public int applyVideoData(MetaBoltTypes.MTBVideoFrame r3, boolean r4, int r5) {
        if (this.mTrackMode != 1) goto L9;
        FaceSyncWrapper r0 = this.mFaceSyncWrapper;
        if (r0 != null) goto L8;
        return -6;
    L8:
        return r0.asyncApplyVideoData(r3, r4, r5);
    L9:
        return -6;
    }

    @Override // com.metabolt.MTBTrackEngine
    public MTBFaceShapeInfo detectFaceShapeFeature(MetaBoltTypes.MTBFaceShapeData r9) {
        if (r9 != null) goto L7;
        MetaBoltLog.error("MTBTrackEngineImpl", "detectFaceShapeFeature faceShapeData == null");
        return null;
    L7:
        if ((r9 instanceof MTBFaceShapeVideoData) == false) goto L13;
        MTBFaceShapeVideoData r10 = (MTBFaceShapeVideoData) r9;
        FaceShapeWrapper r1 = this.mFaceShapeWrapper;
        byte[] r2 = r10.videoFrame.getVideoDataList().get(0);
        MetaBoltTypes.MTBVideoFrame r3 = r10.videoFrame;
        Venus.VN_AvatarData r11 = r1.detectFaceShapeFeature(r2, r3.width, r3.height, r3.pixelFormat, r10.isHorizontalFlip, r10.rotation);
        if (r11 != null) goto L12;
        return null;
    L12:
        return new MTBFaceShapeInfo(r11.faceShapes, r11.gender);
    L13:
        return null;
    }

    @Override // com.metabolt.unity.ITrackEngineDelegate
    public int getMusicCurrentPlayProgress(long r8) {
        if (this.mPauseActive.get() == false) goto L6;
        return 0;
    L6:
        long r0 = System.currentTimeMillis();
        if ((r0 - this.mLastDriveUpdateTime) <= 400) goto L9;
        MetaBoltLog.info("MTBTrackEngineImpl", "getMusicCurrentPlayProgress pause, now: " + r0 + ", last: " + this.mLastDriveUpdateTime);
        this.mPauseActive.set(true);
    L9:
        int r9 = (int) (((long) this.mUnityPlayTimestamp) + r8);
        this.mUnityPlayTimestamp = r9;
        if (r9 >= this.mPlayCurrentTimestamp) goto L13;
        this.mUnityPlayTimestamp = this.mPlayCurrentTimestamp;
    L13:
        return this.mUnityPlayTimestamp;
    }

    @Override // com.metabolt.unity.ITrackEngineDelegate
    public int getMusicTotalPlayProgress() {
        return this.mPlayTotalTimestamp;
    }

    public void initVenusWrapper() {
        this.mLipSyncWrapper = new LipSyncWrapper();
        this.mFaceSyncWrapper = new FaceSyncWrapper();
        this.mFaceShapeWrapper = new FaceShapeWrapper();
    }

    public void setQualityLevel(int r3) {
        if (r3 != 0) goto L4;
        int r4 = 25;
    L11:
        UnityMessageUtil.instance().setTimerInterval(1000 / r4);
        return;
    L4:
        if (r3 != 1) goto L6;
        r4 = 20;
        goto L11
    L6:
        if (r3 == 2) goto L8;
        return;
    L8:
        r4 = 15;
        goto L11
    }

    @Override // com.metabolt.MTBTrackEngine
    public int startFaceShapePreviewDetection(MTBTrackEngine.FaceShapePreviewDetectionHandler r3) {
        FaceShapeWrapper r0 = this.mFaceShapeWrapper;
        if (r0 == null) goto L11;
        int r1 = r0.checkModelFilePath();
        if (r1 == 0) goto L7;
        return r1;
    L7:
        int r2 = this.mFaceShapeWrapper.init();
        if (r2 == 0) goto L10;
        return r2;
    L10:
        this.mFaceShapeWrapper.setAvatarDataCallback(this.mFaceShapeAvatarDataCallback);
    L11:
        monitor-enter(this);
        this.mFaceShapePreviewDetectionHandler = r3;     // Catch: Throwable -> L16
        monitor-exit(this);     // Catch: Throwable -> L16
        return 0;
    L16:
        th = move-exception;
        throw th;
    }

    @Override // com.metabolt.MTBTrackEngine
    public int startTrackFaceEmotion(int r4, MTBTrackEngine.TrackFaceEmotionHandler r5) {
        MetaBoltLog.info("MTBTrackEngineImpl", "startTrackFaceEmotion, mode: " + r4 + ", handler: " + r5);
        if (r4 != 0) goto L5;
    L6:
        if (r5 == null) goto L31;
        if (r4 != 0) goto L13;
        int r0 = this.mLipSyncWrapper.init();
        if (r0 == 0) goto L20;
        return r0;
    L20:
        this.mTrackMode = r4;
        Object r6 = this.mEmotionLock;
        monitor-enter(r6);
        this.mEmotionHandler = r5;     // Catch: Throwable -> L26
        monitor-exit(r6);     // Catch: Throwable -> L26
        return 0;
    L26:
        th = move-exception;
        throw th;
    L13:
        int r1 = this.mFaceSyncWrapper.checkModelFilePath();
        if (r1 == 0) goto L16;
        return r1;
    L16:
        int r2 = this.mFaceSyncWrapper.init();
        if (r2 == 0) goto L19;
        return r2;
    L19:
        this.mFaceSyncWrapper.setAvatarDataCallback(this.mAvatarDataCallback);
        goto L20
    L31:
        return -2;
    L5:
        if (r4 == 1) goto L6;
        return -2;
    }

    @Override // com.metabolt.MTBTrackEngine
    public int startTrackMusicBeat(String r3, MTBTrackEngine.TrackMusicBeatHandler r4) {
        MetaBoltLog.info("MTBTrackEngineImpl", "startTrackMusicBeat, file path: " + r3 + ", handler: " + r4);
        if (r3 != null) goto L5;
        return -2;
    L5:
        if (r3.length() == 0) goto L19;
        if (r4 != null) goto L9;
        return -2;
    L9:
        if (FileUtil.isFileExist(r3) == true) goto L12;
        MetaBoltLog.error("MTBTrackEngineImpl", "beat file is not exist");
        return -20;
    L12:
        HashMap r0 = new HashMap();
        r0.put("filePath", r3);
        int r5 = UnityMessageUtil.instance().syncCallUnity(10, r0);
        if (r5 == 0) goto L15;
        return r5;
    L15:
        UnityMessageUtil.instance().registerBeatHandler(r4);
        return 0;
    L19:
        return -2;
    }

    @Override // com.metabolt.MTBTrackEngine
    public int startTrackMusicDance(String r3, MTBTrackEngine.TrackMusicDanceHandler r4) {
        MetaBoltLog.info("MTBTrackEngineImpl", "startTrackMusicDance, file path: " + r3 + ", handler: " + r4);
        if (r3 != null) goto L5;
    L8:
        HashMap r0 = new HashMap();
        r0.put("filePath", r3);
        int r5 = UnityMessageUtil.instance().syncCallUnity(12, r0);
        if (r5 == 0) goto L11;
        return r5;
    L11:
        UnityMessageUtil.instance().registerDanceHandler(r4);
        return 0;
    L5:
        if (FileUtil.isFileExist(r3) == true) goto L8;
        MetaBoltLog.error("MTBTrackEngineImpl", "startTrackMusicDance failed, beat file is not exist");
        return -20;
    }

    @Override // com.metabolt.MTBTrackEngine
    public int stopFaceShapePreviewDetection() {
        monitor-enter(this);
        this.mFaceShapePreviewDetectionHandler = null;     // Catch: Throwable -> L11
        monitor-exit(this);     // Catch: Throwable -> L11
        FaceShapeWrapper r1 = this.mFaceShapeWrapper;
        if (r1 == null) goto L16;
        r1.setAvatarDataCallback(null);
        this.mFaceShapeWrapper.unInit();
        return 0;
    L16:
        return 0;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.metabolt.MTBTrackEngine
    public int stopTrackFaceEmotion() {
        MetaBoltLog.info("MTBTrackEngineImpl", "stopTrackFaceEmotion");
        Object r0 = this.mEmotionLock;
        monitor-enter(r0);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (this.mEmotionHandler == null) goto L7;
        MTBFaceEmotion r1 = new MTBFaceEmotion();     // Catch: Throwable -> L13
        r1.resetFaceEmotion();     // Catch: Throwable -> L13
        this.mEmotionHandler.onRecvTrackEmotionInfo(r1);     // Catch: Throwable -> L13
        this.mEmotionHandler = null;     // Catch: Throwable -> L13
    L7:
        this.mFaceSyncWrapper.setAvatarDataCallback(null);     // Catch: Throwable -> L13
        this.mFaceSyncWrapper.unInit();     // Catch: Throwable -> L13
        LipSyncWrapper r2 = this.mLipSyncWrapper;     // Catch: Throwable -> L13
        if (r2 == null) goto L10;
        r2.unInit();     // Catch: Throwable -> L13
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L13
        return 0;
    }

    @Override // com.metabolt.MTBTrackEngine
    public int stopTrackMusicBeat() {
        MetaBoltLog.info("MTBTrackEngineImpl", "stopTrackMusicBeat");
        UnityMessageUtil.instance().unRegisterBeatHandler();
        return UnityMessageUtil.instance().syncCallUnity(11, new HashMap());
    }

    @Override // com.metabolt.MTBTrackEngine
    public int stopTrackMusicDance() {
        MetaBoltLog.info("MTBTrackEngineImpl", "stopTrackMusicDance");
        UnityMessageUtil.instance().unRegisterDanceHandler();
        return UnityMessageUtil.instance().syncCallUnity(13, new HashMap());
    }

    public void unInitVenusWrapper() {
        this.mLipSyncWrapper = null;
        this.mFaceSyncWrapper = null;
        this.mFaceShapeWrapper = null;
    }

    @Override // com.metabolt.MTBTrackEngine
    public int updateMusicPlayProgress(int r12, int r13) {
        this.mUpdateProgressNum++;
        long r2 = System.currentTimeMillis();
        if ((r2 - this.mLastProgressTime) <= 20000) goto L6;
        MetaBoltLog.info("MTBTrackEngineImpl", "updateMusicPlayProgress fps: " + (this.mUpdateProgressNum / 20.0f) + ", current: " + r12 + ", total: " + r13);
        this.mLastProgressTime = r2;
        this.mUpdateProgressNum = 0;
    L6:
        if (this.mPlayCurrentTimestamp <= r12) goto L8;
        MetaBoltLog.info("MTBTrackEngineImpl", " updateMusicPlayProgress reset, last: " + this.mPlayCurrentTimestamp + ", current: " + r12);
        this.mPauseActive.set(true);
        this.mUnityPlayTimestamp = 0;
    L8:
        this.mPlayCurrentTimestamp = r12;
        this.mPlayTotalTimestamp = r13;
        this.mLastDriveUpdateTime = r2;
        this.mPauseActive.set(false);
        return 0;
    }
}
