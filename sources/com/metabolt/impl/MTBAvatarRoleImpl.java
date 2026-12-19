package com.metabolt.impl;

import android.util.Base64;
import com.metabolt.MTBAvatarRole;
import com.metabolt.MTBAvatarView;
import com.metabolt.MTBFaceEmotion;
import com.metabolt.MTBFaceShapeInfo;
import com.metabolt.MTBMusicBeatInfo;
import com.metabolt.MTBMusicDanceInfo;
import com.metabolt.bean.MTBGetFaceShapeRespose;
import com.metabolt.log.MetaBoltLog;
import com.metabolt.unity.IDataDelivery;
import com.metabolt.utils.FileUtil;
import com.metabolt.utils.UnityMessageUtil;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class MTBAvatarRoleImpl implements MTBAvatarRole, IDataDelivery {
    private WeakReference<MTBAvatarView> mAvatarViewRef;
    private String mBeatAnimPath;
    private MTBMusicBeatInfo mBeatData;
    private final Object mBeatLock;
    private MTBMusicDanceInfo mDanceData;
    private String mDanceFilePath;
    private final Object mDanceLock;
    private MTBFaceEmotion mEmotionData;
    private final Object mEmotionLock;
    private String mUid;

    public MTBAvatarRoleImpl(String r3) {
        this.mEmotionLock = new Object();
        this.mEmotionData = null;
        this.mDanceLock = new Object();
        this.mDanceData = null;
        this.mBeatLock = new Object();
        this.mBeatData = null;
        this.mDanceFilePath = null;
        this.mBeatAnimPath = null;
        this.mUid = r3;
    }

    private boolean isInvalid() {
        if (this.mUid.length() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.metabolt.MTBAvatarRole
    public Map<MTBAvatarRole.FaceShape, Float> getAllFaceShape() {
        HashMap r0 = new HashMap();
        r0.put("uid", this.mUid);
        return new MTBGetFaceShapeRespose(UnityMessageUtil.instance().syncCallUnityMTBResponse(23, r0).data).faceShapeFloatMap;
    }

    public MTBAvatarView getAvatarViewRef() {
        WeakReference<MTBAvatarView> r0 = this.mAvatarViewRef;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.get();
    }

    @Override // com.metabolt.MTBAvatarRole
    public String getUid() {
        return this.mUid;
    }

    @Override // com.metabolt.unity.IDataDelivery
    public MTBFaceEmotion pullEmotionData() {
        Object r0 = this.mEmotionLock;
        monitor-enter(r0);
        MTBFaceEmotion r1 = this.mEmotionData;     // Catch: Throwable -> L10
        if (r1 == null) goto L7;
        this.mEmotionData = null;     // Catch: Throwable -> L10
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r1;
    L7:
        r1 = null;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.metabolt.unity.IDataDelivery
    public String pullMusicBeatData() {
        Object r0 = this.mBeatLock;
        monitor-enter(r0);
        MTBMusicBeatInfo r1 = this.mBeatData;     // Catch: Throwable -> L16
        String r2 = null;
        if (r1 == null) goto L14;
        String r3 = r1.mBeatInfoBase64Str;     // Catch: Throwable -> L16
        if (r3 != null) goto L13;
        byte[] r4 = r1.mSerializeBin;     // Catch: Throwable -> L16
        if (r4 == null) goto L12;
        r3 = Base64.encodeToString(r4, 2);     // Catch: Throwable -> L16
        goto L13
    L12:
        r3 = null;
    L13:
        this.mBeatData = null;     // Catch: Throwable -> L16
        r2 = r3;
    L14:
        monitor-exit(r0);     // Catch: Throwable -> L16
        return r2;
    L16:
        th = move-exception;
        throw th;
    }

    @Override // com.metabolt.unity.IDataDelivery
    public String pullMusicDanceData() {
        Object r0 = this.mDanceLock;
        monitor-enter(r0);
        MTBMusicDanceInfo r1 = this.mDanceData;     // Catch: Throwable -> L16
        String r2 = null;
        if (r1 == null) goto L14;
        String r3 = r1.mMusicInfoBase64Str;     // Catch: Throwable -> L16
        if (r3 != null) goto L13;
        byte[] r4 = r1.mSerializeBin;     // Catch: Throwable -> L16
        if (r4 == null) goto L12;
        r3 = Base64.encodeToString(r4, 2);     // Catch: Throwable -> L16
        goto L13
    L12:
        r3 = null;
    L13:
        this.mDanceData = null;     // Catch: Throwable -> L16
        r2 = r3;
    L14:
        monitor-exit(r0);     // Catch: Throwable -> L16
        return r2;
    L16:
        th = move-exception;
        throw th;
    }

    public int release() {
        MetaBoltLog.info("MTBAvatarRoleImpl", "release avatar role, uid: " + this.mUid);
        if (isInvalid() == false) goto L6;
        return 0;
    L6:
        this.mDanceFilePath = null;
        this.mBeatAnimPath = null;
        UnityMessageUtil.instance().disconnectDataDelivery(this.mUid);
        HashMap r0 = new HashMap();
        r0.put("uid", this.mUid);
        int r1 = UnityMessageUtil.instance().syncCallUnity(6, r0);
        this.mUid = "";
        return r1;
    }

    @Override // com.metabolt.MTBAvatarRole
    public int resetFaceEmotion() {
        MTBFaceEmotion r0 = new MTBFaceEmotion();
        r0.resetFaceEmotion();
        Object r1 = this.mEmotionLock;
        monitor-enter(r1);
        this.mEmotionData = r0;     // Catch: Throwable -> L8
        monitor-exit(r1);     // Catch: Throwable -> L8
        return 0;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.metabolt.MTBAvatarRole
    public int resetMusicBeat() {
        MTBMusicBeatInfo r0 = new MTBMusicBeatInfo();
        r0.resetMusicBeatInfo();
        Object r1 = this.mBeatLock;
        monitor-enter(r1);
        this.mBeatData = r0;     // Catch: Throwable -> L8
        monitor-exit(r1);     // Catch: Throwable -> L8
        this.mBeatAnimPath = null;
        return 0;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.metabolt.MTBAvatarRole
    public int resetMusicDance() {
        MTBMusicDanceInfo r0 = new MTBMusicDanceInfo();
        r0.resetMusicDanceInfo();
        Object r1 = this.mDanceLock;
        monitor-enter(r1);
        this.mDanceData = r0;     // Catch: Throwable -> L8
        monitor-exit(r1);     // Catch: Throwable -> L8
        this.mDanceFilePath = null;
        return 0;
    L8:
        th = move-exception;
        throw th;
    }

    public void setAvatarViewRef(MTBAvatarView r2) {
        this.mAvatarViewRef = new WeakReference(r2);
    }

    @Override // com.metabolt.MTBAvatarRole
    public int setAvatarViewType(int r4) {
        MetaBoltLog.info("MTBAvatarRoleImpl", "setAvatarViewType, type: " + r4);
        if (r4 != 0) goto L5;
    L16:
        HashMap r0 = new HashMap();
        r0.put("uid", this.mUid);
        r0.put("viewType", Integer.valueOf(r4));
        return UnityMessageUtil.instance().syncCallUnity(18, r0);
    L5:
        if (r4 == 1) goto L16;
        if (r4 == 2) goto L16;
        if (r4 == 3) goto L16;
        if (r4 == 4) goto L16;
        if (r4 == 5) goto L16;
        return -2;
    }

    @Override // com.metabolt.MTBAvatarRole
    public int setDanceRange(float r4) {
        HashMap r0 = new HashMap();
        r0.put("uid", this.mUid);
        r0.put("radius", Float.valueOf(r4));
        return UnityMessageUtil.instance().syncCallUnity(20, r0);
    }

    @Override // com.metabolt.MTBAvatarRole
    public int setFaceEmotion(MTBFaceEmotion r2) {
        Object r0 = this.mEmotionLock;
        monitor-enter(r0);
        this.mEmotionData = r2;     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return 0;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.metabolt.MTBAvatarRole
    public int setFaceShape(MTBAvatarRole.FaceShape r5, float r6) {
        JSONObject r1 = new JSONObject();     // Catch: Exception -> L5
        r1.put("faceShapeType", r5.ordinal());     // Catch: Exception -> L5
        r1.put("value", r6);     // Catch: Exception -> L5
        r1.put("uid", this.mUid);     // Catch: Exception -> L5
        UnityMessageUtil.instance().asyncCallUnity(22, r1);     // Catch: Exception -> L5
    L7:
        return 0;
    L5:
        e = move-exception;
        MetaBoltLog.error("MTBAvatarRoleImpl", "setFaceShape", new Object[]{e});
        goto L7
    }

    @Override // com.metabolt.MTBAvatarRole
    public int setFaceShapeInfo(MTBFaceShapeInfo r6) {
        if (r6 != null) goto L5;
    L12:
        return 0;
    L5:
        if (r6.getFaceShapes() == null) goto L12;
        if (r6.getFaceShapes().length <= 0) goto L12;
        HashMap r1 = new HashMap();     // Catch: Exception -> L10
        JSONObject r2 = new JSONObject();     // Catch: Exception -> L10
        r2.put("gender", r6.getGender());     // Catch: Exception -> L10
        r2.put("faceShape", new JSONArray(r6.getFaceShapes()));     // Catch: Exception -> L10
        r1.put("faceShapeBin", r2);     // Catch: Exception -> L10
        r1.put("uid", this.mUid);     // Catch: Exception -> L10
        return UnityMessageUtil.instance().syncCallUnity(21, r1);
    L10:
        e = move-exception;
        MetaBoltLog.error("MTBAvatarRoleImpl", "setFaceShapeInfo", new Object[]{e});
        goto L12
    }

    @Override // com.metabolt.MTBAvatarRole
    public int setMusicBeat(MTBMusicBeatInfo r2) {
        Object r0 = this.mBeatLock;
        monitor-enter(r0);
        this.mBeatData = r2;     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return 0;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.metabolt.MTBAvatarRole
    public int setMusicBeatAnimation(String r5) {
        String r0 = this.mBeatAnimPath;
        if (r0 != null) goto L5;
    L8:
        if (r5 != null) goto L10;
        return -2;
    L10:
        if (r5.length() != 0) goto L13;
        return -2;
    L13:
        if (FileUtil.isFileExist(r5) == true) goto L16;
        MetaBoltLog.error("MTBAvatarRoleImpl", "setMusicBeatAnimation failed, path is not exist: " + r5);
        return -20;
    L16:
        HashMap r1 = new HashMap();
        r1.put("uid", this.mUid);
        r1.put("animPath", r5);
        int r2 = UnityMessageUtil.instance().syncCallUnity(9, r1);
        if (r2 != 0) goto L19;
        MetaBoltLog.info("MTBAvatarRoleImpl", "setMusicBeatAnimation, path: " + r5);
        this.mBeatAnimPath = r5;
    L19:
        return r2;
    L5:
        if (r0.equals(r5) == false) goto L8;
        return -7;
    }

    @Override // com.metabolt.MTBAvatarRole
    public int setMusicDance(MTBMusicDanceInfo r2) {
        Object r0 = this.mDanceLock;
        monitor-enter(r0);
        this.mDanceData = r2;     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return 0;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.metabolt.MTBAvatarRole
    public int setMusicDanceFile(String r4) {
        String r0 = this.mDanceFilePath;
        if (r0 != null) goto L5;
    L8:
        HashMap r1 = new HashMap();
        r1.put("uid", this.mUid);
        r1.put("filePath", r4);
        int r2 = UnityMessageUtil.instance().syncCallUnity(26, r1);
        if (r2 != 0) goto L11;
        MetaBoltLog.info("MTBAvatarRoleImpl", "setMusicDanceFile, path: " + r4);
        this.mDanceFilePath = r4;
    L11:
        return r2;
    L5:
        if (r0.equals(r4) == false) goto L8;
        return -7;
    }

    @Override // com.metabolt.MTBAvatarRole
    public int updateModel(String r4) {
        HashMap r0 = new HashMap();
        r0.put("uid", this.mUid);
        r0.put("modelPath", r4);
        return UnityMessageUtil.instance().syncCallUnity(24, r0);
    }
}
