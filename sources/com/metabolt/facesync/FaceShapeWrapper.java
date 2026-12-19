package com.metabolt.facesync;

import com.metabolt.log.MetaBoltLog;
import com.metabolt.utils.FileUtil;
import com.venus.Venus;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class FaceShapeWrapper extends FaceSyncWrapper {
    private static String[] mFaceShapeModeAbsPaths;
    private boolean mHasDoInit;

    public FaceShapeWrapper() {
    }

    public static void initModelFilePath(String r7) {
        if (FileUtil.isFileExist(r7) == true) goto L7;
        StringBuilder r0 = new StringBuilder();
        String r2 = "open ai model path failed, path: ";
    L5:
        r0.append(r2);
        r0.append(r7);
        MetaBoltLog.error("FaceShapeWrapper", r0.toString());
        return;
    L7:
        String r1 = FileUtil.getContentFromFile(r7);
        if (r1.length() != 0) goto L10;
        r0 = new StringBuilder();
        r2 = "open ai model path file is empty, path: ";
        goto L5
    L10:
        MetaBoltLog.info("FaceShapeWrapper", "ai model file content: " + r1);
        JSONObject r3 = new JSONObject(r1).getJSONObject("models");     // Catch: Exception -> L19
        JSONArray r4 = r3.getJSONArray("avatar_face");     // Catch: Exception -> L19
        JSONArray r5 = r3.getJSONArray("avatar_attribute");     // Catch: Exception -> L19
        mFaceShapeModeAbsPaths = new String[r4.length() + r5.length()];     // Catch: Exception -> L19
        int r6 = 0;
        String r8 = r7.substring(0, r7.lastIndexOf("/") + 1);     // Catch: Exception -> L19
    L12:
        if (r6 >= mFaceShapeModeAbsPaths.length) goto L27;
        if (r6 >= r4.length()) goto L17;
        mFaceShapeModeAbsPaths[r6] = r8 + r4.getString(r6);     // Catch: Exception -> L19
    L18:
        r6 = r6 + 1;
        goto L12
    L17:
        int r9 = r6 - r4.length();     // Catch: Exception -> L19
        mFaceShapeModeAbsPaths[r6] = r8 + r5.getString(r9);     // Catch: Exception -> L19
        goto L18
    L27:
        return;
    L19:
        e = move-exception;
        MetaBoltLog.error("FaceShapeWrapper", "ai model content format json failed: " + e);
    }

    @Override // com.metabolt.facesync.FaceSyncWrapper
    public Venus.VN_AvatarData applyVideoData(byte[] r8, int r9, int r10, int r11, boolean r12, int r13) {
        if (isInit() == true) goto L6;
        return null;
    L6:
        int r2 = getOrientationFormat(r12, r13);
        Venus.VN_AvatarData r14 = new Venus.VN_AvatarData();
        Venus.applyAvatarFaceDetection(this.mHandle, r11, r2, r9, r10, r8, r14);
        return r14;
    }

    @Override // com.metabolt.facesync.FaceSyncWrapper
    public int checkModelFilePath() {
        String[] r0 = mFaceShapeModeAbsPaths;
        if (r0 != null) goto L5;
    L16:
        String r1 = "mFaceShapeModeAbsPaths == null || mFaceShapeModeAbsPaths.length <= 0";
    L12:
        MetaBoltLog.error("FaceShapeWrapper", r1);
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

    public Venus.VN_AvatarData detectFaceShapeFeature(byte[] r10, int r11, int r12, int r13, boolean r14, int r15) {
        if (this.mHasDoInit == true) goto L9;
        if (checkModelFilePath() == 0) goto L7;
        return null;
    L7:
        init();
    L9:
        if (isInit() == true) goto L11;
        return null;
    L11:
        int r4 = getOrientationFormat(r14, r15);
        Venus.VN_AvatarData r16 = new Venus.VN_AvatarData();
        Venus.applyAvatar(this.mHandle, r13, r4, r11, r12, r10, r16);
        return r16;
    }

    @Override // com.metabolt.facesync.FaceSyncWrapper
    public int init() {
        this.mHasDoInit = true;
        if (isInit() == false) goto L5;
        return 0;
    L5:
        int r0 = Venus.initAvatar(mFaceShapeModeAbsPaths, 1);
        this.mHandle = r0;
        if (r0 > 0) goto L13;
        boolean r1 = Venus.isVenusWork();
        MetaBoltLog.error("FaceShapeWrapper", "init faceSync failed: " + this.mHandle + ",isVenusWork=" + r1);
        if (r1 == true) goto L11;
        return -3;
    L11:
        return -2;
    L13:
        MetaBoltLog.info("FaceShapeWrapper", "init faceSync done: " + this.mHandle);
        return 0;
    }

    @Override // com.metabolt.facesync.FaceSyncWrapper
    public void unInit() {
        super.unInit();
        this.mHasDoInit = false;
    }
}
