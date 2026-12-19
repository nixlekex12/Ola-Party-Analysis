package com.metabolt.utils;

import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Base64;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.metabolt.MTBFaceEmotion;
import com.metabolt.MTBMsgDelegate;
import com.metabolt.MTBMusicBeatInfo;
import com.metabolt.MTBMusicDanceInfo;
import com.metabolt.MTBTrackEngine;
import com.metabolt.bean.MTBResponse;
import com.metabolt.impl.MetaBoltServiceImpl;
import com.metabolt.log.MetaBoltLog;
import com.metabolt.unity.IDataDelivery;
import com.metabolt.unity.ITrackEngineDelegate;
import com.unity3d.player.UnityPlayer;
import com.yy.base.taskexecutor.hook.b;
import com.yy.base.taskexecutor.hook.f;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class UnityMessageUtil implements Handler.Callback {
    private static MTBTrackEngine.TrackMusicBeatHandler mBeatConsumerHandler;
    private static final AtomicBoolean mBeatHandlerActive = null;
    private static final Object mConsumerLock = null;
    private static MTBTrackEngine.TrackMusicDanceHandler mDanceConsumerHandler;
    private static final AtomicBoolean mDanceHandlerActive = null;
    private static UnityMessageUtil mInstance;
    private static MTBMsgDelegate.MTBReceiver mIpcReceiver;
    private static MTBMsgDelegate.MTBSender mIpcSender;
    private static WeakReference<MetaBoltServiceImpl> mMetaBoltServiceRef;
    private static boolean mUnityReady;
    private Handler mHandler;
    private HandlerThread mHandlerThread;
    private final ConcurrentHashMap<String, WeakReference<IDataDelivery>> mRoleDeliveryMap;
    private final AtomicBoolean mThreadActive;
    private volatile long mTimerDelayMs;
    private WeakReference<ITrackEngineDelegate> mTrackMsgCallback;

    private static final class UnityHandlerEvent {
        private UnityHandlerEvent() {
        }
    }

    static {
        mConsumerLock = new Object();
        mBeatHandlerActive = new AtomicBoolean(false);
        mDanceHandlerActive = new AtomicBoolean(false);
        mBeatConsumerHandler = null;
        mDanceConsumerHandler = null;
        mIpcReceiver = null;
        mIpcSender = null;
    }

    private UnityMessageUtil() {
        this.mThreadActive = new AtomicBoolean(false);
        this.mTimerDelayMs = 40;
        this.mRoleDeliveryMap = new ConcurrentHashMap();
        this.mTrackMsgCallback = null;
    }

    static /* synthetic */ void access$000() {
        initUnityReady();
    }

    static /* synthetic */ void access$100(int r0, String r1) {
        onCallbackUnityMsg(r0, r1);
    }

    static /* synthetic */ String access$200(int r0, String r1) {
        return formatEventStr(r0, r1);
    }

    static /* synthetic */ String access$300(String r0) {
        return nativeSyncCallUnityJsonWrapper(r0);
    }

    static /* synthetic */ int access$400(String r0) {
        return nativeCallUnitySyncWrapper(r0);
    }

    private void checkTimer() {
        if (this.mRoleDeliveryMap.isEmpty() == true) goto L5;
    L10:
        Message r0 = Message.obtain();
        r0.what = 1000;
        Handler r2 = this.mHandler;
        if (r2 == null) goto L13;
        r2.sendMessageDelayed(r0, this.mTimerDelayMs);
        return;
    L13:
        MetaBoltLog.warn("UnityMessageUtil", "timer works failed, the handler is null");
        return;
    L5:
        if (mBeatHandlerActive.get() == true) goto L10;
        if (mDanceHandlerActive.get() == true) goto L10;
        MetaBoltLog.info("UnityMessageUtil", "timer does not need to work");
        this.mThreadActive.set(false);
    }

    private void enableTimer() {
        if (this.mThreadActive.getAndSet(true) == false) goto L5;
        return;
    L5:
        if (this.mHandlerThread != null) goto L8;
        MetaBoltLog.error("UnityMessageUtil", "enableTimer, handler thread is null, restart thread");
        startThread();
    L8:
        if (this.mHandler != null) goto L10;
        MetaBoltLog.info("UnityMessageUtil", "create timer handler");
        this.mHandler = new Handler(this.mHandlerThread.getLooper(), this);
    L10:
        Message r0 = Message.obtain();
        r0.what = 1000;
        this.mHandler.sendMessageDelayed(r0, this.mTimerDelayMs);
    }

    private static String formatEventStr(int r1, String r2) {
        return r1 + "#" + r2;
    }

    private static void initUnityReady() {
        WeakReference<MetaBoltServiceImpl> r0 = mMetaBoltServiceRef;
        if (r0 != null) goto L5;
    L7:
        mUnityReady = true;
        return;
    L5:
        if (r0.get() == null) goto L7;
        mMetaBoltServiceRef.get().onUnityInitService();
        goto L7
    }

    public static UnityMessageUtil instance() {
        if (mInstance != null) goto L6;
        mInstance = new UnityMessageUtil();
    L6:
        return mInstance;
    }

    private static native int nativeCallUnitySync(String r0);

    private static int nativeCallUnitySyncWrapper(String r2) {
        return nativeCallUnitySync(r2);
    L4:
        e = move-exception;
        MetaBoltLog.error("UnityMessageUtil", "nativeCallUnitySyncWrapper error: %s", new Object[]{e});
        return -5;
    }

    private static native String nativeSyncCallUnityJson(String r0);

    private static String nativeSyncCallUnityJsonWrapper(String r2) {
        return nativeSyncCallUnityJson(r2);
    L4:
        e = move-exception;
        MetaBoltLog.error("UnityMessageUtil", "nativeSyncCallUnityJsonWrapper error: %s", new Object[]{e});
        return "";
    }

    private static void onCallbackUnityMsg(int r11, String r12) {
        JSONObject r4 = new JSONObject(r12);     // Catch: Exception -> L59
        if (r11 == 1) goto L45;
        if (r11 == 2) goto L31;
        if (r11 != 3) goto L8;
        int r5 = r4.getInt("code");     // Catch: Exception -> L59
        String r6 = r4.getString(CrashHianalyticsData.MESSAGE);     // Catch: Exception -> L59
        String r7 = r4.optString("info");     // Catch: Exception -> L59
        HashMap r8 = new HashMap();     // Catch: Exception -> L59
        if (r7 != null) goto L62;
    L26:
        WeakReference<MetaBoltServiceImpl> r9 = mMetaBoltServiceRef;     // Catch: Exception -> L59
        if (r9 != null) goto L29;
        return;
    L29:
        if (r9.get() == null) goto L76;
        mMetaBoltServiceRef.get().onUnityCallError(r5, r6, r8);     // Catch: Exception -> L59
        return;
    L76:
        return;
    L62:
    L24:
        e = move-exception;
        MetaBoltLog.error("UnityMessageUtil", "onCallbackUnityMsg new json object failed, e: %s", new Object[]{e});     // Catch: Exception -> L59
        goto L26
    L18:
        if (r7.length() == 0) goto L26;
        JSONObject r10 = new JSONObject(r7);     // Catch: Exception -> L24
        Iterator<String> r13 = r10.keys();     // Catch: Exception -> L24
    L21:
        if (r13.hasNext() == false) goto L26;
        String r14 = r13.next();     // Catch: Exception -> L24
        r8.put(r14, r10.getString(r14));     // Catch: Exception -> L24
    L8:
        if (r11 == 4) goto L10;
        MetaBoltLog.error("UnityMessageUtil", "onUnityCallback don't finish event, id: %d, param: %s", new Object[]{Integer.valueOf(r11), r12});     // Catch: Exception -> L59
        return;
    L10:
        int r15 = r4.getInt("code");     // Catch: Exception -> L59
        WeakReference<MetaBoltServiceImpl> r16 = mMetaBoltServiceRef;     // Catch: Exception -> L59
        if (r16 != null) goto L13;
        return;
    L13:
        if (r16.get() == null) goto L73;
        mMetaBoltServiceRef.get().onUnityCallServiceStateChanged(r15);     // Catch: Exception -> L59
        return;
    L73:
        return;
    L31:
        String r17 = r4.getString("bin");     // Catch: Exception -> L59
        if (r17 != null) goto L34;
        return;
    L34:
        if (r17.length() == 0) goto L79;
        Object r18 = mConsumerLock;     // Catch: Exception -> L59
        monitor-enter(r18);     // Catch: Exception -> L59
    L42:
        th = move-exception;
        throw th;     // Catch: Exception -> L59
    L38:
        if (mBeatConsumerHandler == null) goto L40;
        MTBMusicBeatInfo r19 = new MTBMusicBeatInfo();     // Catch: Throwable -> L42
        r19.mBeatInfoBase64Str = r17;     // Catch: Throwable -> L42
        mBeatConsumerHandler.onRecvTrackBetaInfo(r19);     // Catch: Throwable -> L42
    L40:
        monitor-exit(r18);     // Catch: Throwable -> L42
    L80:
        return;
    L79:
        return;
    L45:
        String r20 = r4.getString("bin");     // Catch: Exception -> L59
        if (r20 != null) goto L48;
        return;
    L48:
        if (r20.length() == 0) goto L82;
        Object r21 = mConsumerLock;     // Catch: Exception -> L59
        monitor-enter(r21);     // Catch: Exception -> L59
    L56:
        th = move-exception;
        throw th;     // Catch: Exception -> L59
    L52:
        if (mDanceConsumerHandler == null) goto L54;
        MTBMusicDanceInfo r22 = new MTBMusicDanceInfo();     // Catch: Throwable -> L56
        r22.mMusicInfoBase64Str = r20;     // Catch: Throwable -> L56
        mDanceConsumerHandler.onRecvTrackDanceInfo(r22);     // Catch: Throwable -> L56
    L54:
        monitor-exit(r21);     // Catch: Throwable -> L56
    L83:
        return;
    L82:
        return;
    L59:
        e = move-exception;
        MetaBoltLog.error("UnityMessageUtil", "unity error info put json failed, event id: %d, json: %s, e: %s", new Object[]{Integer.valueOf(r11), r12, e});
    }

    public static int onUnityCallNative(int r2, String r3) {
        MTBMsgDelegate.MTBSender r0 = mIpcSender;
        if (r0 == null) goto L5;
        r0.sendMsgSync(0, r2, r3);
    L6:
        return 0;
    L5:
        onCallbackUnityMsg(r2, r3);
        goto L6
    }

    public static void onUnityLog(int r2, String r3) {
        if (r2 != 0) goto L5;
        MetaBoltLog.trace("", r3);
        return;
    L5:
        if (r2 != 1) goto L7;
        MetaBoltLog.debug("", r3);
        return;
    L7:
        if (r2 != 2) goto L9;
    L15:
        MetaBoltLog.info("", r3);
        return;
    L9:
        if (r2 != 3) goto L11;
        MetaBoltLog.warn("", r3);
        return;
    L11:
        if (r2 != 4) goto L15;
        MetaBoltLog.error("", r3);
    }

    public static void onUnityReady() {
        MetaBoltLog.info("UnityMessageUtil", "onUnityReady");
        MTBMsgDelegate.MTBSender r0 = mIpcSender;
        if (r0 == null) goto L5;
        r0.sendMsgSync(0, 5, "");
    L5:
        initUnityReady();
    }

    private void pollAllRoleData() {
        if (this.mRoleDeliveryMap.isEmpty() == true) goto L61;
        Iterator<Map.Entry<String, WeakReference<IDataDelivery>>> r0 = this.mRoleDeliveryMap.entrySet().iterator();
        JSONArray r1 = null;
        JSONArray r2 = null;
        JSONArray r3 = null;
    L6:
        if (r0.hasNext() == false) goto L31;
        Map.Entry<String, WeakReference<IDataDelivery>> r4 = r0.next();
        IDataDelivery r6 = r4.getValue().get();
        if (r6 == null) goto L6;
        Map<String, Object> r7 = new HashMap();
        MTBFaceEmotion r8 = r6.pullEmotionData();
        if (r8 == null) goto L15;
        r7.put("bin", Base64.encodeToString(r8.serializeToBin(), 2));
        r7.put("uid", r4.getKey());
        r7.put("frameTs", Long.valueOf(r8.mFrameTs));
        r7.put("venusTs", Long.valueOf(r8.mVenusTs));
        if (r1 != null) goto L14;
        r1 = new JSONArray();
    L14:
        r1.put(transMapToJSON(r7));
    L15:
        Map<String, Object> r5 = new HashMap();
        String r9 = r6.pullMusicBeatData();
        if (r9 != null) goto L18;
    L23:
        Map<String, Object> r10 = new HashMap();
        String r11 = r6.pullMusicDanceData();
        if (r11 == null) goto L6;
        if (r11.length() == 0) goto L6;
        r10.put("uid", r4.getKey());
        r10.put("bin", r11);
        if (r3 != null) goto L30;
        r3 = new JSONArray();
    L30:
        r3.put(transMapToJSON(r10));
        goto L6
    L18:
        if (r9.length() == 0) goto L23;
        r5.put("bin", r9);
        r5.put("uid", r4.getKey());
        if (r2 != null) goto L22;
        r2 = new JSONArray();
    L22:
        r2.put(transMapToJSON(r5));
        goto L23
    L31:
        if (r1 == null) goto L39;
    L36:
        e = move-exception;
        MetaBoltLog.error("UnityMessageUtil", "put json msg failed: " + e.toString());
        return;
    L33:
        if (r1.length() == 0) goto L39;
        JSONObject r12 = new JSONObject();     // Catch: Exception -> L36
        r12.put("emotions", r1);     // Catch: Exception -> L36
        asyncCallUnity(1, r12);     // Catch: Exception -> L36
    L39:
        if (r2 != null) goto L41;
    L43:
        if (r3 != null) goto L45;
        return;
    L45:
        if (r3.length() == 0) goto L63;
        JSONObject r13 = new JSONObject();     // Catch: Exception -> L36
        r13.put("infos", r3);     // Catch: Exception -> L36
        asyncCallUnity(2, r13);     // Catch: Exception -> L36
        return;
    L63:
        return;
    L41:
        if (r2.length() == 0) goto L43;
        JSONObject r14 = new JSONObject();     // Catch: Exception -> L36
        r14.put("infos", r2);     // Catch: Exception -> L36
        asyncCallUnity(3, r14);     // Catch: Exception -> L36
        goto L43
    }

    private void pollMusicPlayProgress() {
        WeakReference<ITrackEngineDelegate> r0 = this.mTrackMsgCallback;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.get() == null) goto L17;
        int r1 = this.mTrackMsgCallback.get().getMusicCurrentPlayProgress(this.mTimerDelayMs);
        int r2 = this.mTrackMsgCallback.get().getMusicTotalPlayProgress();
        if (r1 <= 0) goto L18;
        if (r2 < r1) goto L19;
        JSONObject r3 = new JSONObject();     // Catch: Exception -> L11
        r3.put("current", r1);     // Catch: Exception -> L11
        r3.put("total", r2);     // Catch: Exception -> L11
        asyncCallUnity(14, r3);     // Catch: Exception -> L11
        return;
    L11:
        e = move-exception;
        MetaBoltLog.error("UnityMessageUtil", "updateMusicPlayProgress put json failed: " + e);
        return;
    L19:
        return;
    L18:
        return;
    }

    public static MTBMsgDelegate.MTBReceiver registerIPCMsgDelegate(MTBMsgDelegate.MTBSender r2) {
        MetaBoltLog.info("UnityMessageUtil", "registerIPCMsgDelegate sender: " + r2);
        mIpcSender = r2;
        if (mIpcReceiver != null) goto L6;
        mIpcReceiver = new AnonymousClass1();
    L6:
        return mIpcReceiver;
    }

    public static void setMetaBoltServiceReference(MetaBoltServiceImpl r2) {
        MetaBoltLog.info("UnityMessageUtil", "setMetaBoltServiceReference: impl: " + r2);
        mMetaBoltServiceRef = new WeakReference(r2);
    }

    private void startThread() {
        MetaBoltLog.info("UnityMessageUtil", "start metabolt-unity thread");
        if (this.mHandlerThread != null) goto L8;
        b r1 = new b("metabolt-unity", "\u200bcom.metabolt.utils.UnityMessageUtil", "com.metabolt.utils.UnityMessageUtil#startThread");
        this.mHandlerThread = r1;
        if (Build.VERSION.SDK_INT < 28) goto L7;
        r1.setPriority(5);
    L7:
        f.h(this.mHandlerThread, "\u200bcom.metabolt.utils.UnityMessageUtil").start();
    L8:
        MetaBoltLog.info("UnityMessageUtil", "start thread end");
    }

    private void stopThread() {
        MetaBoltLog.info("UnityMessageUtil", "stop metabolt-unity thread");
        this.mThreadActive.set(false);
        HandlerThread r1 = this.mHandlerThread;
        if (r1 == null) goto L12;
        r1.quitSafely();     // Catch: Exception -> L6
    L8:
        this.mHandlerThread = null;
        this.mHandler = null;
        MetaBoltLog.info("UnityMessageUtil", "stop metabolt-unity thread end");
        return;
    L6:
        e = move-exception;
        MetaBoltLog.error("UnityMessageUtil", "stopThread error, e: " + e);
        Thread.currentThread().interrupt();
        goto L8
    }

    private JSONObject transMapToJSON(Map<String, Object> r6) {
        JSONObject r0 = new JSONObject();
        Iterator<Map.Entry<String, Object>> r7 = r6.entrySet().iterator();
    L4:
        if (r7.hasNext() == false) goto L10;
        Map.Entry<String, Object> r1 = r7.next();
        r0.put(r1.getKey(), r1.getValue());     // Catch: Exception -> L8
    L8:
        e = move-exception;
        MetaBoltLog.error("UnityMessageUtil", "syncCallUnity put failed, key: " + r1.getKey() + ", value: " + r1.getValue() + ", exception: " + e.toString());
        goto L4
    L10:
        return r0;
    }

    public static int unRegisterIPCMsgDelegate() {
        MetaBoltLog.info("UnityMessageUtil", "unRegisterIPCMsgDelegate");
        mIpcSender = null;
        mIpcReceiver = null;
        return 0;
    }

    public void asyncCallUnity(int r3, JSONObject r4) {
        MTBMsgDelegate.MTBSender r0 = mIpcSender;
        if (r0 == null) goto L6;
        r0.sendMsgAsync(1, r3, r4.toString());
        return;
    L6:
        if (r4.toString().length() != 0) goto L8;
        return;
    L8:
        UnityPlayer.UnitySendMessage("MetaBolt", "NativeCallUnity", formatEventStr(r3, r4.toString()));
    }

    public void connectDataDelivery(String r3, IDataDelivery r4) {
        this.mRoleDeliveryMap.put(r3, new WeakReference(r4));
        enableTimer();
    }

    public void disconnectDataDelivery(String r2) {
        this.mRoleDeliveryMap.remove(r2);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message r3) {
        if (r3.what == 1000) goto L5;
        MetaBoltLog.error("UnityMessageUtil", "invalid msg what: " + r3.what);
        return false;
    L5:
        pollAllRoleData();
        pollMusicPlayProgress();
        checkTimer();
        return false;
    }

    public boolean isUnityReady() {
        return mUnityReady;
    }

    public void registerBeatHandler(MTBTrackEngine.TrackMusicBeatHandler r3) {
        mBeatHandlerActive.set(true);
        Object r0 = mConsumerLock;
        monitor-enter(r0);
        mBeatConsumerHandler = r3;     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        enableTimer();
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public void registerDanceHandler(MTBTrackEngine.TrackMusicDanceHandler r3) {
        mDanceHandlerActive.set(true);
        Object r0 = mConsumerLock;
        monitor-enter(r0);
        mDanceConsumerHandler = r3;     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        enableTimer();
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public void setTimerInterval(long r1) {
        this.mTimerDelayMs = r1;
    }

    public void setTrackCallback(ITrackEngineDelegate r2) {
        this.mTrackMsgCallback = new WeakReference(r2);
    }

    public void start() {
        startThread();
    }

    public void stop() {
        this.mRoleDeliveryMap.clear();
        stopThread();
    }

    public int syncCallUnity(int r5, Map<String, Object> r6) {
        MTBMsgDelegate.MTBSender r0 = mIpcSender;
        String r7 = transMapToJSON(r6).toString();
        if (r0 == null) goto L10;
        String r8 = r0.sendMsgSync(1, r5, r7);
        return new JSONObject(r8).getInt("ret");
    L7:
        e = move-exception;
        MetaBoltLog.error("UnityMessageUtil", "syncCallUnity new json failed evtId: %d, e: %s, msg: %s", new Object[]{Integer.valueOf(r5), e, r8});
        return -5;
    L10:
        return nativeCallUnitySyncWrapper(formatEventStr(r5, r7));
    }

    public MTBResponse syncCallUnityMTBResponse(int r4, Map<String, Object> r5) {
        MTBMsgDelegate.MTBSender r0 = mIpcSender;
        if (r0 == null) goto L7;
        return new MTBResponse(r0.sendMsgSync(1, r4, transMapToJSON(r5).toString()));
    L7:
        return new MTBResponse(nativeSyncCallUnityJsonWrapper(formatEventStr(r4, transMapToJSON(r5).toString())));
    }

    public void unRegisterBeatHandler() {
        Object r0 = mConsumerLock;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (mBeatConsumerHandler == null) goto L7;
        MTBMusicBeatInfo r1 = new MTBMusicBeatInfo();     // Catch: Throwable -> L11
        r1.resetMusicBeatInfo();     // Catch: Throwable -> L11
        mBeatConsumerHandler.onRecvTrackBetaInfo(r1);     // Catch: Throwable -> L11
    L7:
        mBeatConsumerHandler = null;     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        mBeatHandlerActive.set(false);
    }

    public void unRegisterDanceHandler() {
        Object r0 = mConsumerLock;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (mDanceConsumerHandler == null) goto L7;
        MTBMusicDanceInfo r1 = new MTBMusicDanceInfo();     // Catch: Throwable -> L11
        r1.resetMusicDanceInfo();     // Catch: Throwable -> L11
        mDanceConsumerHandler.onRecvTrackDanceInfo(r1);     // Catch: Throwable -> L11
    L7:
        mDanceConsumerHandler = null;     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        mDanceHandlerActive.set(false);
    }
}
