package com.metabolt.lipsync;

import com.metabolt.log.MetaBoltLog;
import com.metabolt.utils.FileUtil;
import com.venus.Venus;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class LipSyncWrapper {
    private static String mBsModelAbsPath;
    private static String mHeadModelAbsPath;
    private int mHandle;

    static {
    }

    public LipSyncWrapper() {
        this.mHandle = -1;
    }

    public static int checkModelFilePath(String r8) {
        if (FileUtil.isFileExist(r8) == true) goto L8;
        StringBuilder r0 = new StringBuilder();
        String r3 = "open ai model path failed, path: ";
    L5:
        r0.append(r3);
        r0.append(r8);
        String r9 = r0.toString();
    L6:
        MetaBoltLog.error("LipSyncWrapper", r9);
        return -20;
    L8:
        String r1 = FileUtil.getContentFromFile(r8);
        if (r1.length() != 0) goto L11;
        r0 = new StringBuilder();
        r3 = "open ai model path file is empty, path: ";
        goto L5
    L11:
        MetaBoltLog.info("LipSyncWrapper", "ai model file content: " + r1);
        JSONObject r2 = new JSONObject(r1).getJSONObject("models");     // Catch: Exception -> L28
        String r4 = r2.getString("lipsync_bs");     // Catch: Exception -> L28
        String r5 = r2.getString("lipsync_head");     // Catch: Exception -> L28
        if (r4.length() != 0) goto L16;
    L27:
        StringBuilder r10 = new StringBuilder();
        r10.append("get model path failed, blend shape model path: ");
        r10.append(r4);
        r10.append(", head model path: ");
        r10.append(r5);
    L21:
        r9 = r10.toString();
        goto L6
    L16:
        if (r5.length() == 0) goto L27;
        String r6 = r8.substring(0, r8.lastIndexOf("/") + 1) + r4;
        if (FileUtil.isFileExist(r6) == true) goto L22;
        r10 = new StringBuilder();
        r10.append("blend shape path isn't exist, path: ");
        r10.append(r6);
        goto L21
    L22:
        r8 = r8.substring(0, r8.lastIndexOf("/") + 1) + r5;
        if (FileUtil.isFileExist(r8) == true) goto L25;
        r0 = new StringBuilder();
        r3 = "head model path isn't exist, path: ";
        goto L5
    L25:
        mBsModelAbsPath = r6;
        mHeadModelAbsPath = r8;
        return 0;
    L28:
        e = move-exception;
        MetaBoltLog.error("LipSyncWrapper", "ai model content format json failed: " + e.toString());
        return -24;
    }

    public Venus.VN_LipSyncData applyAudioData(byte[] r9, int r10, int r11, int r12, boolean r13) {
        if (isInit() == true) goto L6;
        return null;
    L6:
        Venus.VN_LipSyncData r7 = new Venus.VN_LipSyncData();
        Venus.applyLipSync(this.mHandle, r9, r10, r12, r11, r13, r7);
        return r7;
    }

    public int init() {
        if (isInit() == false) goto L5;
        return 0;
    L5:
        int r0 = Venus.initLipSync(new String[]{mBsModelAbsPath, mHeadModelAbsPath});
        this.mHandle = r0;
        if (r0 > 0) goto L13;
        boolean r1 = Venus.isVenusWork();
        MetaBoltLog.error("LipSyncWrapper", "init lipsync failed: " + this.mHandle + ",isVenusWork=" + r1);
        if (r1 == true) goto L11;
        return -3;
    L11:
        return -2;
    L13:
        Venus.setLipSyncConfig(r0, "use_random_pose", "1.0");
        Venus.setLipSyncConfig(this.mHandle, "jawDrop", "1.5");
        Venus.setLipSyncConfig(this.mHandle, "jawThrust", "1.5");
        Venus.setLipSyncConfig(this.mHandle, "pucker", "1.5");
        Venus.setLipSyncConfig(this.mHandle, "jawDropLipTowards", "0.6");
        Venus.setLipSyncConfig(this.mHandle, "funneler", "1.5");
        MetaBoltLog.info("LipSyncWrapper", "init venus version: " + Venus.getVersion());
        return 0;
    }

    public boolean isInit() {
        if (this.mHandle <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    public void unInit() {
        if (isInit() == true) goto L6;
        return;
    L6:
        if (Venus.destoryLipSync(this.mHandle) == 0) goto L8;
        MetaBoltLog.error("LipSyncWrapper", "destroy LipSync failed, handle: " + this.mHandle);
    L8:
        this.mHandle = -1;
    }
}
