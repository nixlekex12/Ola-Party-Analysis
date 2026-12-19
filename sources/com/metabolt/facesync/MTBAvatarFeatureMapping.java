package com.metabolt.facesync;

import com.venus.Venus;

/* JADX INFO: loaded from: classes4.dex */
public class MTBAvatarFeatureMapping {
    public MTBAvatarFeatureMapping() {
    }

    public static boolean checkFaceShapeAvatarEnable(Venus.VN_AvatarData r9) {
        if (r9 != null) goto L6;
        return false;
    L6:
        if (r9.has == false) goto L37;
        float[] r1 = r9.headPose;
        if (r1.length < 3) goto L22;
        float r2 = r1[0];
        float r6 = r1[1];
        float r3 = r1[2];
        if (r2 < (-15.0f)) goto L22;
        if (r2 > 15.0f) goto L22;
        if (r6 < (-15.0f)) goto L22;
        if (r6 > 15.0f) goto L22;
        if (r3 < (-15.0f)) goto L22;
        if (r3 > 15.0f) goto L22;
        boolean r4 = true;
    L23:
        if (r4 == false) goto L36;
        float[] r10 = r9.faceRect;
        if (r10.length < 4) goto L36;
        float r5 = r10[0];
        float r7 = r10[1];
        float r8 = r10[2];
        float r11 = r10[3];
        if (r5 >= 0.1f) goto L29;
        return false;
    L29:
        if (r8 <= 0.9f) goto L31;
        return false;
    L31:
        if (r7 >= 0.15f) goto L33;
        return false;
    L33:
        if (r11 > 0.85f) goto L41;
        return true;
    L41:
        return false;
    L36:
        return r4;
    L22:
        r4 = false;
        goto L23
    L37:
        return false;
    }
}
