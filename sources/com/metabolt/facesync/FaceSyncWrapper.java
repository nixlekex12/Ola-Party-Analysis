package com.metabolt.facesync;

import android.os.Build;
import com.metabolt.MetaBoltTypes;
import com.metabolt.log.MetaBoltLog;
import com.metabolt.utils.FileUtil;
import com.venus.Venus;
import com.yy.base.taskexecutor.hook.f;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class FaceSyncWrapper implements Runnable {
    private static String[] mFaceSyncModeAbsPaths;
    private WeakReference<IMTBAvatarDataCallback> mAvatarDataCb;
    private final List<FaceSyncDataInfo> mFaceSyncDataInfoList;
    private final Object mFaceSyncDataLock;
    private Thread mFaceSyncHandleThread;
    private volatile boolean mFaceSyncThreadFlag;
    FreqHelper mFreqHelper;
    protected int mHandle;
    private long mLastAvatarDataProcessTime;

    /* JADX INFO: renamed from: com.metabolt.facesync.FaceSyncWrapper$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static class FaceSyncDataInfo {
        boolean isHorizontalFlip;
        int rotation;
        long ts;
        MetaBoltTypes.MTBVideoFrame videoFrame;

        private FaceSyncDataInfo() {
        }

        /* synthetic */ FaceSyncDataInfo(AnonymousClass1 r1) {
            this();
        }
    }

    private static class FreqHelper {
        long freqCount;
        long freqCountStartTime;

        FreqHelper() {
            this.freqCountStartTime = System.currentTimeMillis();
            this.freqCount = 0;
        }

        void logFreq(String r8) {
            this.freqCount++;
            long r0 = System.currentTimeMillis();
            if ((r0 - this.freqCountStartTime) <= 1000) goto L6;
            MetaBoltLog.debug("FaceSyncWrapper", "%s freq = %d", new Object[]{r8, Long.valueOf(this.freqCount)});
            this.freqCount = 0;
            this.freqCountStartTime = r0;
            return;
        }
    }

    public interface IMTBAvatarDataCallback {
        void onMTBAvatarData(long r1, long r3, Venus.VN_AvatarData r5);
    }

    public FaceSyncWrapper() {
        this.mAvatarDataCb = new WeakReference(null);
        this.mFaceSyncDataLock = new Object();
        this.mFaceSyncDataInfoList = new LinkedList();
        this.mHandle = -1;
    }

    public static void initModelFilePath(String r7) {
        if (FileUtil.isFileExist(r7) == true) goto L7;
        StringBuilder r0 = new StringBuilder();
        String r2 = "open ai model path failed, path: ";
    L5:
        r0.append(r2);
        r0.append(r7);
        MetaBoltLog.error("FaceSyncWrapper", r0.toString());
        return;
    L7:
        String r1 = FileUtil.getContentFromFile(r7);
        if (r1.length() != 0) goto L10;
        r0 = new StringBuilder();
        r2 = "open ai model path file is empty, path: ";
        goto L5
    L10:
        MetaBoltLog.info("FaceSyncWrapper", "ai model file content: " + r1);
        JSONObject r3 = new JSONObject(r1).getJSONObject("models");     // Catch: Exception -> L19
        JSONArray r4 = r3.getJSONArray("avatar_face");     // Catch: Exception -> L19
        JSONArray r5 = r3.getJSONArray("avatar_expression");     // Catch: Exception -> L19
        mFaceSyncModeAbsPaths = new String[r4.length() + r5.length()];     // Catch: Exception -> L19
        int r6 = 0;
        String r8 = r7.substring(0, r7.lastIndexOf("/") + 1);     // Catch: Exception -> L19
    L12:
        if (r6 >= mFaceSyncModeAbsPaths.length) goto L27;
        if (r6 >= r4.length()) goto L17;
        mFaceSyncModeAbsPaths[r6] = r8 + r4.getString(r6);     // Catch: Exception -> L19
    L18:
        r6 = r6 + 1;
        goto L12
    L17:
        int r9 = r6 - r4.length();     // Catch: Exception -> L19
        mFaceSyncModeAbsPaths[r6] = r8 + r5.getString(r9);     // Catch: Exception -> L19
        goto L18
    L27:
        return;
    L19:
        e = move-exception;
        MetaBoltLog.error("FaceSyncWrapper", "ai model content format json failed: " + e.toString());
    }

    private static int matchPriority(int r2) {
        if (r2 <= 19) goto L5;
        r2 = 19;
    L8:
        return ((r2 - 19) * 9) / (-27);
    L5:
        if (r2 >= (-8)) goto L8;
        r2 = -8;
        goto L8
    }

    private void startAvatarDataProcessThread() {
        if (this.mFaceSyncHandleThread == null) goto L5;
        return;
    L5:
        this.mFaceSyncDataInfoList.clear();
        MetaBoltLog.info("FaceSyncWrapper", "faceSync startAvatarDataProcessThread");
        this.mFaceSyncThreadFlag = true;
        f r0 = new f(this, "\u200bcom.metabolt.facesync.FaceSyncWrapper", "com.metabolt.facesync.FaceSyncWrapper#startAvatarDataProcessThread");
        this.mFaceSyncHandleThread = r0;
        r0.setName(f.f("FaceSyncThread", "\u200bcom.metabolt.facesync.FaceSyncWrapper"));
        if (Build.VERSION.SDK_INT < 28) goto L8;
        this.mFaceSyncHandleThread.setPriority(matchPriority(-10));
    L8:
        f.h(this.mFaceSyncHandleThread, "\u200bcom.metabolt.facesync.FaceSyncWrapper").start();
    }

    private void stopAvatarDataProcessThread() {
        if (this.mFaceSyncHandleThread != null) goto L5;
        return;
    L5:
        this.mFaceSyncThreadFlag = false;
        this.mFaceSyncHandleThread.join();     // Catch: InterruptedException -> L8
        MetaBoltLog.info("FaceSyncWrapper", "faceSync stopAvatarDataProcessThread");     // Catch: InterruptedException -> L8
    L10:
        this.mFaceSyncHandleThread = null;
        return;
    L8:
        e = move-exception;
        e.printStackTrace();
        Thread.currentThread().interrupt();
        goto L10
    }

    private MetaBoltTypes.MTBVideoFrame videoFrameCopyToSinglePlane(MetaBoltTypes.MTBVideoFrame r15) {
        int r2 = r15.pixelFormat;     // Catch: Exception -> L32
        if (r2 == 7) goto L6;
        if (r2 == 6) goto L6;
        return null;
    L6:
        int r3 = r15.width;     // Catch: Exception -> L32
        int r4 = r15.height;     // Catch: Exception -> L32
        int r5 = r15.getVideoDataStrideList().get(0).intValue();     // Catch: Exception -> L32
        int r6 = r15.getVideoDataStrideList().get(1).intValue();     // Catch: Exception -> L32
        if (r15.getVideoDataList().size() <= 1) goto L9;
        boolean r7 = true;
    L10:
        byte[] r8 = r15.getVideoDataList().get(0);     // Catch: Exception -> L32
        if (r7 == true) goto L13;
        byte[] r9 = r15.getVideoDataList().get(0);     // Catch: Exception -> L32
        int r10 = r5 * r4;     // Catch: Exception -> L32
    L14:
        int r11 = r3 * r4;     // Catch: Exception -> L32
        int r12 = (r11 * 3) / 2;     // Catch: Exception -> L32
        byte[] r13 = new byte[r12];     // Catch: Exception -> L32
        if (r3 != r5) goto L20;
        if (r3 != r6) goto L20;
        if (r7 == true) goto L19;
        System.arraycopy(r8, 0, r13, 0, r12);     // Catch: Exception -> L32
    L27:
        MetaBoltTypes.MTBVideoFrame r14 = new MetaBoltTypes.MTBVideoFrame();     // Catch: Exception -> L32
        if (r15.pixelFormat != 6) goto L30;
        r14.initFromNV12Data(r13, r3, r4);     // Catch: Exception -> L32
    L31:
        return r14;
    L30:
        r14.initFromNV21Data(r13, r3, r4);     // Catch: Exception -> L32
        goto L31
    L19:
        System.arraycopy(r8, 0, r13, 0, r11);     // Catch: Exception -> L32
        System.arraycopy(r9, r10, r13, r11, r11 / 2);     // Catch: Exception -> L32
    L20:
        int r16 = 0;
    L22:
        if (r16 >= (r4 / 2)) goto L24;
        System.arraycopy(r8, (r16 * r5) + 0, r13, r16 * r3, r3);     // Catch: Exception -> L32
        System.arraycopy(r9, (r16 * r6) + r10, r13, (r4 + r16) * r3, r3);     // Catch: Exception -> L32
        r16 = r16 + 1;     // Catch: Exception -> L32
        goto L22
    L24:
        int r17 = r4 / 2;     // Catch: Exception -> L32
    L25:
        if (r17 >= r4) goto L27;
        System.arraycopy(r8, (r17 * r5) + 0, r13, r17 * r3, r3);     // Catch: Exception -> L32
        r17 = r17 + 1;     // Catch: Exception -> L32
        goto L25
    L13:
        r9 = r15.getVideoDataList().get(1);     // Catch: Exception -> L32
        r10 = 0;
        goto L14
    L9:
        r7 = false;
    L32:
        e = move-exception;
        MetaBoltLog.error("FaceSyncWrapper", "videoFrameCopyToSinglePlane: %s", new Object[]{e.getMessage()});
        return null;
    }

    public Venus.VN_AvatarData applyVideoData(byte[] r8, int r9, int r10, int r11, boolean r12, int r13) {
        if (isInit() == true) goto L6;
        return null;
    L6:
        int r2 = getOrientationFormat(r12, r13);
        Venus.VN_AvatarData r14 = new Venus.VN_AvatarData();
        Venus.applyAvatar(this.mHandle, r11, r2, r9, r10, r8, r14);
        return r14;
    }

    public int asyncApplyVideoData(MetaBoltTypes.MTBVideoFrame r5, boolean r6, int r7) {
        if (isInit() == true) goto L7;
        return -5;
    L7:
        if (this.mAvatarDataCb.get() != null) goto L9;
        return -7;
    L9:
        MetaBoltTypes.MTBVideoFrame r8 = videoFrameCopyToSinglePlane(r5);
        if (r8 != null) goto L13;
        return -2;
    L13:
        Object r0 = this.mFaceSyncDataLock;
        monitor-enter(r0);
    L23:
        th = move-exception;
        throw th;
    L16:
        if (this.mFaceSyncDataInfoList.size() < 1) goto L19;
        monitor-exit(r0);     // Catch: Throwable -> L23
        return -7;
    L19:
        FaceSyncDataInfo r1 = new FaceSyncDataInfo(null);     // Catch: Throwable -> L23
        r1.videoFrame = r8;     // Catch: Throwable -> L23
        r1.isHorizontalFlip = r6;     // Catch: Throwable -> L23
        r1.rotation = r7;     // Catch: Throwable -> L23
        r1.ts = System.currentTimeMillis();     // Catch: Throwable -> L23
        this.mFaceSyncDataInfoList.add(r1);     // Catch: Throwable -> L23
        this.mFaceSyncDataLock.notifyAll();     // Catch: Throwable -> L23
        monitor-exit(r0);     // Catch: Throwable -> L23
        return 0;
    }

    public int checkModelFilePath() {
        String[] r0 = mFaceSyncModeAbsPaths;
        if (r0 != null) goto L5;
    L16:
        String r1 = "mFaceSyncModeAbsPaths == null || mFaceSyncModeAbsPaths.length <= 0";
    L12:
        MetaBoltLog.error("FaceSyncWrapper", r1);
        return -20;
    L5:
        if (r0.length <= 0) goto L16;
        int r3 = r0.length;
        int r5 = 0;
    L8:
        if (r5 >= r3) goto L15;
        String r6 = r0[r5];
        if (FileUtil.isFileExist(r6) == false) goto L11;
        r5 = r5 + 1;
        goto L8
    L11:
        r1 = "open ai model path failed, path: " + r6;
        goto L12
    L15:
        return 0;
    }

    protected int getOrientationFormat(boolean r5, int r6) {
        if (r5 == false) goto L12;
        if (r6 != 0) goto L6;
        return 12;
    L6:
        if (r6 != 90) goto L8;
        return 10;
    L8:
        if (r6 != 180) goto L10;
        return 8;
    L10:
        if (r6 != 270) goto L24;
        return 9;
    L24:
        return 0;
    L12:
        if (r6 == 0) goto L29;
        if (r6 != 90) goto L16;
        return 1;
    L16:
        if (r6 != 180) goto L18;
        return 4;
    L18:
        if (r6 != 270) goto L28;
        return 2;
    L28:
        return 0;
    L29:
        return 0;
    }

    public int init() {
        if (isInit() == false) goto L5;
        return 0;
    L5:
        int r0 = Venus.initAvatar(mFaceSyncModeAbsPaths, 2);
        this.mHandle = r0;
        if (r0 > 0) goto L13;
        boolean r1 = Venus.isVenusWork();
        MetaBoltLog.error("FaceSyncWrapper", "init faceSync failed: " + this.mHandle + ",isVenusWork=" + r1);
        if (r1 == true) goto L11;
        return -3;
    L11:
        return -2;
    L13:
        MetaBoltLog.info("FaceSyncWrapper", "init faceSync done: " + this.mHandle + ", venus version: " + Venus.getVersion());
        Venus.setAvatarConfig(this.mHandle, "smile_max", 0.6f);
        return 0;
    }

    public boolean isInit() {
        if (this.mHandle <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.lang.Runnable
    public void run() {
        FreqHelper r9 = new FreqHelper();
    L4:
        if (this.mFaceSyncThreadFlag == false) goto L29;
        long r1 = System.currentTimeMillis();
        long r3 = r1 - this.mLastAvatarDataProcessTime;
        Object r5 = this.mFaceSyncDataLock;
        monitor-enter(r5);
        if (this.mFaceSyncDataInfoList.isEmpty() == false) goto L15;
        this.mFaceSyncDataLock.wait(16);     // Catch: InterruptedException -> L12 Throwable -> L26
    L12:
        e = move-exception;
        MetaBoltLog.error("FaceSyncWrapper", "wait facesync data failed e: %s", new Object[]{e});     // Catch: Throwable -> L26
        Thread.currentThread().interrupt();     // Catch: Throwable -> L26
    L15:
        if (this.mFaceSyncDataInfoList.isEmpty() == true) goto L24;
        if (r3 < 40) goto L24;
        FaceSyncDataInfo r0 = this.mFaceSyncDataInfoList.get(0);     // Catch: Throwable -> L26
        this.mFaceSyncDataInfoList.remove(r0);     // Catch: Throwable -> L26
        monitor-exit(r5);     // Catch: Throwable -> L26
        r9.logFreq("applyVideoData");
        this.mLastAvatarDataProcessTime = r1;
        byte[] r2 = r0.videoFrame.getVideoDataList().get(0);
        MetaBoltTypes.MTBVideoFrame r4 = r0.videoFrame;
        Venus.VN_AvatarData r15 = applyVideoData(r2, r4.width, r4.height, r4.pixelFormat, r0.isHorizontalFlip, r0.rotation);
        long r13 = System.currentTimeMillis();
        if (this.mAvatarDataCb.get() == null) goto L4;
        this.mAvatarDataCb.get().onMTBAvatarData(r0.ts, r13, r15);
    L24:
        monitor-exit(r5);     // Catch: Throwable -> L26
    L26:
        th = move-exception;
        throw th;
    }

    public void setAvatarDataCallback(IMTBAvatarDataCallback r3) {
        MetaBoltLog.info("FaceSyncWrapper", "setAvatarDataCallback : " + r3);
        this.mAvatarDataCb = new WeakReference(r3);
        if (r3 == null) goto L5;
        startAvatarDataProcessThread();
        return;
    L5:
        stopAvatarDataProcessThread();
    }

    public void unInit() {
        if (isInit() == true) goto L6;
        return;
    L6:
        if (Venus.destoryAvatar(this.mHandle) == 0) goto L8;
        MetaBoltLog.error("FaceSyncWrapper", "unInit facesync failed, handle: " + this.mHandle);
    L9:
        this.mHandle = -1;
        return;
    L8:
        MetaBoltLog.info("FaceSyncWrapper", "unInit facesync done: ");
        goto L9
    }
}
