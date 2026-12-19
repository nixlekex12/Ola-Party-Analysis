package org.cocos2dx.lib.js.common;

import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLDisplay;
import org.cocos2dx.lib.Log;
import org.cocos2dx.lib.common.gl.IEglConfigChooser;

/* JADX INFO: loaded from: classes12.dex */
public class Cocos2dxJsEGLConfigChooser implements IEglConfigChooser {
    private int[] mEGLConfigAttribs;

    public static class ConfigValue implements Comparable<ConfigValue> {
        private EGLConfig mConfig;
        private int[] mConfigAttribs;
        private int mValue;

        public ConfigValue(EGL10 r9, EGLDisplay r10, EGLConfig r11) {
            this.mValue = 0;
            this.mConfig = r11;
            int[] r1 = new int[6];
            this.mConfigAttribs = r1;
            r1[0] = findConfigAttrib(r9, r10, r11, 12324, 0);
            this.mConfigAttribs[1] = findConfigAttrib(r9, r10, r11, 12323, 0);
            this.mConfigAttribs[2] = findConfigAttrib(r9, r10, r11, 12322, 0);
            this.mConfigAttribs[3] = findConfigAttrib(r9, r10, r11, 12321, 0);
            this.mConfigAttribs[4] = findConfigAttrib(r9, r10, r11, 12325, 0);
            this.mConfigAttribs[5] = findConfigAttrib(r9, r10, r11, 12326, 0);
            calcValue();
        }

        public ConfigValue(int[] r2) {
            this.mConfig = null;
            this.mValue = 0;
            this.mConfigAttribs = r2;
            calcValue();
        }

        public static /* synthetic */ EGLConfig access$000(ConfigValue r0) {
            return r0.mConfig;
        }

        private void calcValue() {
            int[] r0 = this.mConfigAttribs;
            int r1 = r0[4];
            if (r1 <= 0) goto L5;
            this.mValue = (this.mValue + 536870912) + ((r1 % 64) << 6);
        L5:
            int r2 = r0[5];
            if (r2 <= 0) goto L8;
            this.mValue = (this.mValue + 268435456) + (r2 % 64);
        L8:
            int r3 = r0[3];
            if (r3 <= 0) goto L11;
            this.mValue = (this.mValue + 1073741824) + ((r3 % 16) << 24);
        L11:
            int r4 = r0[1];
            if (r4 <= 0) goto L14;
            this.mValue += (r4 % 16) << 20;
        L14:
            int r5 = r0[2];
            if (r5 <= 0) goto L17;
            this.mValue += (r5 % 16) << 16;
        L17:
            int r6 = r0[0];
            if (r6 <= 0) goto L21;
            this.mValue += (r6 % 16) << 12;
            return;
        }

        private int findConfigAttrib(EGL10 r2, EGLDisplay r3, EGLConfig r4, int r5, int r6) {
            int[] r0 = new int[1];
            if (r2.eglGetConfigAttrib(r3, r4, r5, r0) == true) goto L5;
            return r6;
        L5:
            return r0[0];
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(ConfigValue r1) {
            return compareTo2(r1);
        }

        /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
        public int compareTo2(ConfigValue r2) {
            int r0 = this.mValue;
            int r3 = r2.mValue;
            if (r0 >= r3) goto L6;
            return -1;
        L6:
            if (r0 <= r3) goto L9;
            return 1;
        L9:
            return 0;
        }

        public String toString() {
            return "{ color: " + this.mConfigAttribs[0] + this.mConfigAttribs[1] + this.mConfigAttribs[2] + this.mConfigAttribs[3] + "; depth: " + this.mConfigAttribs[4] + "; stencil: " + this.mConfigAttribs[5] + ";}";
        }
    }

    public Cocos2dxJsEGLConfigChooser(int[] r1) {
        this.mEGLConfigAttribs = r1;
    }

    @Override // org.cocos2dx.lib.common.gl.IEglConfigChooser
    public EGLConfig chooseConfig(EGL10 r24, EGLDisplay r25, int r26) {
        Log.w("Cocos2dxEGLConfigChooser", "chooseConfig, eglContextClientVersion: " + r26);
        if (r26 != 3) goto L5;
        int r1 = 64;
    L6:
        int r12 = 0;
        int[] r5 = this.mEGLConfigAttribs;
        EGLConfig[] r2 = new EGLConfig[1];
        int[] r11 = new int[1];
        if (r24.eglChooseConfig(r25, new int[]{12324, r5[0], 12323, r5[1], 12322, r5[2], 12321, r5[3], 12325, r5[4], 12326, r5[5], 12352, r1, 12344}, r2, 1, r11) == true) goto L9;
    L12:
        int[] r3 = {12352, r1, 12344};
        if (r24.eglChooseConfig(r25, r3, null, 0, r11) == false) goto L31;
        int r4 = r11[0];
        if (r4 <= 0) goto L31;
        ConfigValue[] r6 = new ConfigValue[r4];
        EGLConfig[] r7 = new EGLConfig[r4];
        r24.eglChooseConfig(r25, r3, r7, r4, r11);
        int r8 = 0;
    L17:
        if (r8 >= r4) goto L19;
        r6[r8] = new ConfigValue(r24, r25, r7[r8]);
        r8 = r8 + 1;
        goto L17
    L19:
        ConfigValue r9 = new ConfigValue(this.mEGLConfigAttribs);
        int r10 = r4;
    L21:
        if (r12 >= (r10 - 1)) goto L27;
        int r13 = (r12 + r10) / 2;
        if (r9.compareTo2(r6[r13]) < 0) goto L24;
        r12 = r13;
        goto L21
    L24:
        r10 = r13;
        goto L21
    L27:
        if (r12 == (r4 - 1)) goto L29;
        r12 = r12 + 1;
    L29:
        Log.w("Cocos2dxEGLConfigChooser", "Can't find EGLConfig match: " + r9 + ", instead of closest one:" + r6[r12]);
        return ConfigValue.access$000(r6[r12]);
    L31:
        Log.e("Cocos2dxEGLConfigChooser", "Can not select an EGLConfig for rendering.");
        return null;
    L9:
        if (r11[0] <= 0) goto L12;
        return r2[0];
    L5:
        r1 = 4;
        goto L6
    }
}
