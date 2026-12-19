package com.metabolt.impl;

import android.content.Context;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.metabolt.IMTBLogCallback;
import com.metabolt.MTBAvatarRole;
import com.metabolt.MTBAvatarView;
import com.metabolt.MTBServiceConfig;
import com.metabolt.MTBServiceEventHandler;
import com.metabolt.MTBTrackEngine;
import com.metabolt.MetaBoltService;
import com.metabolt.facesync.FaceShapeWrapper;
import com.metabolt.facesync.FaceSyncWrapper;
import com.metabolt.lipsync.LipSyncWrapper;
import com.metabolt.log.MetaBoltLog;
import com.metabolt.utils.FileUtil;
import com.metabolt.utils.UnityMessageUtil;
import com.metabolt.view.DisplayIndexAllocator;
import com.metabolt.view.UnityPlayerMgr;
import com.venus.Venus;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes4.dex */
public class MetaBoltServiceImpl implements MetaBoltService {
    private MTBServiceConfig mConfig;
    private int mServiceState;
    private final ConcurrentLinkedQueue<MTBServiceEventHandler> mSrvEventHandlerList;
    private MTBTrackEngineImpl mTrackEngineImpl;

    public MetaBoltServiceImpl() {
        this.mSrvEventHandlerList = new ConcurrentLinkedQueue();
        this.mServiceState = 0;
        this.mConfig = null;
        MetaBoltLog.instance();
        UnityMessageUtil.instance();
        DisplayIndexAllocator.instance();
        UnityPlayerMgr.instance();
        UnityMessageUtil.setMetaBoltServiceReference(this);
        Venus.setLogCallback(new a());
    }

    public static /* synthetic */ void a(String r0) {
        lambda$new$0(r0);
    }

    private static /* synthetic */ void lambda$new$0(String r1) {
        MetaBoltLog.info("VenusLog", r1);
    }

    @Override // com.metabolt.MetaBoltService
    public int addMetaBoltObserver(MTBServiceEventHandler r3) {
        MetaBoltLog.info("MetaBoltServiceImpl", "addMetaBoltObserver, handler: " + r3);
        this.mSrvEventHandlerList.add(r3);
        return 0;
    }

    @Override // com.metabolt.MetaBoltService
    public MTBAvatarRole createAvatarRole(String r4, String r5) {
        MetaBoltLog.info("MetaBoltServiceImpl", "createAvatarRole, uid: " + r5 + ", path: " + r4);
        if (this.mServiceState == 3) goto L7;
        int r6 = -1;
        String r7 = "create avatar role failed，sdk is not initialized";
    L5:
        onUnityCallError(r6, r7, null);
        return null;
    L7:
        if (r4 != null) goto L12;
        MTBAvatarRoleImpl r8 = new MTBAvatarRoleImpl(r5);
    L9:
        UnityMessageUtil.instance().connectDataDelivery(r5, r8);
        return r8;
    L12:
        if (FileUtil.isFileExist(r4) == true) goto L14;
        r6 = -20;
        r7 = "create avatar role failed，file doesn't exist";
        goto L5
    L14:
        if (r5 != null) goto L16;
    L22:
        r6 = -2;
        r7 = "create avatar role failed，uid is invalid";
        goto L5
    L16:
        if (r5.isEmpty() == true) goto L22;
        HashMap r0 = new HashMap();
        r0.put("modelPath", r4);
        r0.put("uid", r5);
        r6 = UnityMessageUtil.instance().syncCallUnity(5, r0);
        if (r6 == 0) goto L21;
        r7 = "create avatar role failed";
        goto L5
    L21:
        r8 = new MTBAvatarRoleImpl(r5);
        goto L9
    }

    @Override // com.metabolt.MetaBoltService
    public MTBAvatarView createAvatarView(Context r5) {
        MetaBoltLog.info("MetaBoltServiceImpl", "createAvatarView, context: " + r5);
        if (this.mServiceState == 3) goto L7;
        int r6 = -1;
        String r0 = "createAvatarView failed, sdk is not initialized";
    L5:
        onUnityCallError(r6, r0, null);
        return null;
    L7:
        MTBAvatarView r1 = new MTBAvatarView(r5);
        if (r1.isInvalid() == false) goto L10;
        r6 = -2;
        r0 = "createAvatarView failed, display num overflow max num";
        goto L5
    L10:
        HashMap r7 = new HashMap();
        r7.put("displayIndex", Integer.valueOf(r1.mDisplayIndex));
        r6 = UnityMessageUtil.instance().syncCallUnity(7, r7);
        if (r6 == 0) goto L13;
        r0 = "create avatar view failed";
        goto L5
    L13:
        return r1;
    }

    @Override // com.metabolt.MetaBoltService
    public int destroyAvatarRole(MTBAvatarRole r4) {
        MetaBoltLog.info("MetaBoltServiceImpl", "destroyAvatarRole, role uid: " + r4.getUid());
        if (this.mServiceState == 3) goto L6;
        MetaBoltLog.error("MetaBoltServiceImpl", "destroyAvatarRole failed，sdk is not initialized");
        return -1;
    L6:
        UnityMessageUtil.instance().disconnectDataDelivery(r4.getUid());
        return 0;
    }

    @Override // com.metabolt.MetaBoltService
    public int destroyAvatarView(MTBAvatarView r4) {
        MetaBoltLog.info("MetaBoltServiceImpl", "destroyAvatarView, view: " + r4);
        if (this.mServiceState == 3) goto L7;
        MetaBoltLog.error("MetaBoltServiceImpl", "destroyAvatarView failed, sdk is not initialized");
        return -1;
    L7:
        return r4.release();
    }

    @Override // com.metabolt.MetaBoltService
    public int getMetaBoltServiceState() {
        return this.mServiceState;
    }

    @Override // com.metabolt.MetaBoltService
    public String getMetaBoltVersion() {
        return "1.4.8, venus1 version: " + Venus.getVersion();
    }

    @Override // com.metabolt.MetaBoltService
    public MTBTrackEngine getTrackEngine() {
        if (this.mServiceState == 3) goto L7;
        return null;
    L7:
        return this.mTrackEngineImpl;
    }

    @Override // com.metabolt.MetaBoltService
    public int initWithConfig(MTBServiceConfig r7) {
        MetaBoltLog.info("MetaBoltServiceImpl", "initWithConfig, config: %s, version: %s, thread name: %s", new Object[]{r7.toString(), getMetaBoltVersion(), Thread.currentThread().getName()});
        String r1 = r7.appId;
        if (r1 != null) goto L5;
    L35:
        return -2;
    L5:
        if (r1.length() == 0) goto L35;
        String r2 = r7.accessToken;
        if (r2 != null) goto L10;
        return -40;
    L10:
        if (r2.length() == 0) goto L36;
        String r3 = r7.AIModelPath;
        if (r3 != null) goto L15;
    L32:
        return -2;
    L15:
        if (r3.length() == 0) goto L32;
        if (FileUtil.isFileExist(r7.AIModelPath) == true) goto L21;
        return -20;
    L21:
        int r4 = this.mServiceState;
        if (r4 == 3) goto L31;
        if (r4 == 1) goto L31;
        int r0 = LipSyncWrapper.checkModelFilePath(r7.AIModelPath);
        if (r0 == 0) goto L28;
        return r0;
    L28:
        FaceSyncWrapper.initModelFilePath(r7.AIModelPath);
        FaceShapeWrapper.initModelFilePath(r7.AIModelPath);
        this.mConfig = r7;
        onUnityCallServiceStateChanged(1);
        if (UnityMessageUtil.instance().isUnityReady() == false) goto L31;
        onUnityInitService();
    L31:
        return 0;
    L36:
        return -40;
    }

    public void onUnityCallError(int r3, String r4, Map<String, String> r5) {
        MetaBoltLog.error("MetaBoltServiceImpl", "onError code: " + r3 + ", description: " + r4);
        Iterator<MTBServiceEventHandler> r0 = this.mSrvEventHandlerList.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().onError(r3, r4, r5);
        goto L4
    }

    public void onUnityCallServiceStateChanged(int r3) {
        MetaBoltLog.info("MetaBoltServiceImpl", "onMetaBoltServiceStateChanged, state: " + r3);
        if (this.mServiceState == r3) goto L8;
        this.mServiceState = r3;
        Iterator<MTBServiceEventHandler> r0 = this.mSrvEventHandlerList.iterator();
    L6:
        if (r0.hasNext() == false) goto L10;
        r0.next().onMetaBoltServiceStateChanged(r3);
        goto L6
    L10:
        return;
    }

    public void onUnityInitService() {
        MetaBoltLog.info("MetaBoltServiceImpl", "onUnityInitService");
        HashMap r0 = new HashMap();
        r0.put(HiAnalyticsConstant.HaKey.BI_KEY_APPID, this.mConfig.appId);
        r0.put("accessToken", this.mConfig.accessToken);
        r0.put("AIModelPath", this.mConfig.AIModelPath);
        r0.put("flavorType", 1);
        UnityMessageUtil.instance().start();
        UnityMessageUtil.instance().syncCallUnity(4, r0);
        MTBTrackEngineImpl r1 = new MTBTrackEngineImpl();
        this.mTrackEngineImpl = r1;
        r1.initVenusWrapper();
    }

    @Override // com.metabolt.MetaBoltService
    public int removeMetaBoltObserver(MTBServiceEventHandler r3) {
        MetaBoltLog.info("MetaBoltServiceImpl", "removeMetaBoltObserver, handler: " + r3);
        this.mSrvEventHandlerList.remove(r3);
        return 0;
    }

    public void setLogCallback(IMTBLogCallback r2) {
        MetaBoltLog.instance().setLogCallback(r2);
    }

    @Override // com.metabolt.MetaBoltService
    public int setQualityLevel(int r4) {
        MetaBoltLog.info("MetaBoltServiceImpl", "setQualityLevel level: " + r4);
        if (this.mServiceState == 3) goto L6;
        return -1;
    L6:
        if (r4 != 0) goto L8;
    L13:
        MTBTrackEngineImpl r0 = this.mTrackEngineImpl;
        if (r0 == null) goto L16;
        r0.setQualityLevel(r4);
    L16:
        HashMap r1 = new HashMap();
        r1.put("level", Integer.valueOf(r4));
        return UnityMessageUtil.instance().syncCallUnity(25, r1);
    L8:
        if (r4 == 1) goto L13;
        if (r4 == 2) goto L13;
        MetaBoltLog.error("MetaBoltServiceImpl", "setQualityLevel invalid param: %d", new Object[]{Integer.valueOf(r4)});
        return -2;
    }

    @Override // com.metabolt.MetaBoltService
    public int unInit() {
        MetaBoltLog.info("MetaBoltServiceImpl", "unInit MetaBolt service");
        if (this.mServiceState == 3) goto L6;
        MetaBoltLog.error("MetaBoltServiceImpl", "unInit failed, MetaBolt service is not initialized");
        return -1;
    L6:
        UnityMessageUtil.instance().stop();
        MTBTrackEngineImpl r0 = this.mTrackEngineImpl;
        if (r0 == null) goto L9;
        r0.stopTrackFaceEmotion();
        this.mTrackEngineImpl.stopTrackMusicDance();
        this.mTrackEngineImpl.stopTrackMusicBeat();
        this.mTrackEngineImpl.unInitVenusWrapper();
    L9:
        this.mTrackEngineImpl = null;
        return UnityMessageUtil.instance().syncCallUnity(17, new HashMap());
    }
}
