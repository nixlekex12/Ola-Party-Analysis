package org.cocos2dx.lib.lua.gl;

import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLDisplay;
import org.cocos2dx.lib.Log;
import org.cocos2dx.lib.common.gl.IEglConfigChooser;

/* JADX INFO: loaded from: classes12.dex */
public class Cocos2dxLuaEGLConfigChooser implements IEglConfigChooser {
    private int[] mConfigAttributes;

    public Cocos2dxLuaEGLConfigChooser(int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
        this.mConfigAttributes = new int[]{r3, r4, r5, r6, r7, r8, r9};
    }

    public Cocos2dxLuaEGLConfigChooser(int[] r1) {
        this.mConfigAttributes = r1;
    }

    private EGLConfig doChooseConfig(EGL10 r9, EGLDisplay r10, int[] r11) {
        EGLConfig[] r7 = new EGLConfig[1];
        int[] r0 = new int[1];
        if (r9.eglChooseConfig(r10, r11, r7, 1, r0) == true) goto L5;
        return null;
    L5:
        if (r0[0] > 0) goto L7;
        return null;
    L7:
        return r7[0];
    }

    @Override // org.cocos2dx.lib.common.gl.IEglConfigChooser
    public EGLConfig chooseConfig(EGL10 r29, EGLDisplay r30, int r31) {
        int[][] r2 = new int[4][];
        int[] r4 = new int[19];
        int r5 = 0;
        r4[0] = 12324;
        int[] r7 = this.mConfigAttributes;
        r4[1] = r7[0];
        r4[2] = 12323;
        r4[3] = r7[1];
        r4[4] = 12322;
        r4[5] = r7[2];
        r4[6] = 12321;
        r4[7] = r7[3];
        r4[8] = 12325;
        r4[9] = r7[4];
        r4[10] = 12326;
        r4[11] = r7[5];
        r4[12] = 12338;
        int r25 = r7[6];
        if (r25 <= 0) goto L5;
        int r26 = 1;
    L6:
        r4[13] = r26;
        r4[14] = 12337;
        r4[15] = r25;
        r4[16] = 12352;
        r4[17] = 4;
        r4[18] = 12344;
        r2[0] = r4;
        int[] r6 = new int[19];
        r6[0] = 12324;
        r6[1] = r7[0];
        r6[2] = 12323;
        r6[3] = r7[1];
        r6[4] = 12322;
        r6[5] = r7[2];
        r6[6] = 12321;
        r6[7] = r7[3];
        r6[8] = 12325;
        int r15 = r7[4];
        if (r15 < 24) goto L9;
        r15 = 16;
    L9:
        r6[9] = r15;
        r6[10] = 12326;
        r6[11] = r7[5];
        r6[12] = 12338;
        int r16 = r7[6];
        if (r16 <= 0) goto L12;
        int r27 = 1;
    L13:
        r6[13] = r27;
        r6[14] = 12337;
        r6[15] = r16;
        r6[16] = 12352;
        r6[17] = 4;
        r6[18] = 12344;
        r2[1] = r6;
        int[] r3 = new int[19];
        r3[0] = 12324;
        r3[1] = r7[0];
        r3[2] = 12323;
        r3[3] = r7[1];
        r3[4] = 12322;
        r3[5] = r7[2];
        r3[6] = 12321;
        r3[7] = r7[3];
        r3[8] = 12325;
        int r8 = r7[4];
        if (r8 < 24) goto L16;
        r8 = 16;
    L16:
        r3[9] = r8;
        r3[10] = 12326;
        r3[11] = r7[5];
        r3[12] = 12338;
        r3[13] = 0;
        r3[14] = 12337;
        r3[15] = 0;
        r3[16] = 12352;
        r3[17] = 4;
        r3[18] = 12344;
        r2[2] = r3;
        r2[3] = new int[]{12352, 4, 12344};
    L17:
        if (r5 >= 4) goto L22;
        EGLConfig r9 = doChooseConfig(r29, r30, r2[r5]);
        if (r9 != null) goto L20;
        r5 = r5 + 1;
        goto L17
    L20:
        return r9;
    L22:
        Log.e("Cocos2dxEGLConfigChooser", "Can not select an EGLConfig for rendering.");
        return null;
    L12:
        r27 = 0;
        goto L13
    L5:
        r26 = 0;
        goto L6
    }
}
