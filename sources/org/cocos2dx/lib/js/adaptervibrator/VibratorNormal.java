package org.cocos2dx.lib.js.adaptervibrator;

import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import com.yy.appbase.util.a0;
import com.yy.appbase.util.b0;

/* JADX INFO: loaded from: classes12.dex */
public class VibratorNormal implements VibratorInterface {
    private Vibrator mVibrator;

    public VibratorNormal(Vibrator r1) {
        this.mVibrator = r1;
    }

    private void androidPattern(long[] r6, int r7) {
        if (Build.VERSION.SDK_INT < 26) goto L16;
        int[] r0 = new int[r6.length];
        int r2 = 0;
    L5:
        int r4 = -1;
        if (r2 >= r6.length) goto L12;
        if ((r2 % 2) != 0) goto L10;
        r4 = 0;
    L10:
        r0[r2] = r4;
        r2 = r2 + 1;
        goto L5
    L12:
        if (r6.length != 2) goto L14;
        VibrationEffect r8 = a0.a(r6[1], -1);
    L15:
        b0.a(this.mVibrator, r8);
        return;
    L14:
        r8 = a.a(r6, r0, r7);
        goto L15
    L16:
        this.mVibrator.vibrate(r6, r7);
    }

    @Override // org.cocos2dx.lib.js.adaptervibrator.VibratorInterface
    public void end() {
        Vibrator r0 = this.mVibrator;
        if (r0 != null) goto L5;
    L7:
        this.mVibrator = null;
        return;
    L5:
        if (r0.hasVibrator() == false) goto L7;
        this.mVibrator.cancel();
        goto L7
    }

    @Override // org.cocos2dx.lib.js.adaptervibrator.VibratorInterface
    public void vibrate(int r4) {
        Vibrator r0 = this.mVibrator;     // Catch: Exception -> L11
        if (r0 != null) goto L5;
    L14:
        return;
    L5:
        if (r0.hasVibrator() == false) goto L14;
        if (Build.VERSION.SDK_INT < 26) goto L9;
        b0.a(this.mVibrator, a0.a(r4, -1));     // Catch: Exception -> L11
        goto L14
    L9:
        this.mVibrator.vibrate(r4);     // Catch: Exception -> L11
    L11:
        e = move-exception;
        e.printStackTrace();
    }

    @Override // org.cocos2dx.lib.js.adaptervibrator.VibratorInterface
    public void vibrateWithPattern(int[] r6, int r7) {
        Vibrator r0 = this.mVibrator;     // Catch: Exception -> L26
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.hasVibrator() == true) goto L7;
        return;
    L7:
        if (r6.length >= 1) goto L10;
        this.mVibrator.cancel();     // Catch: Exception -> L26
        return;
    L10:
        int r1 = r6.length;     // Catch: Exception -> L26
        int r2 = 0;
        int r3 = 0;
    L11:
        if (r3 >= r1) goto L16;
        if (r6[r3] != 0) goto L14;
        r3 = r3 + 1;     // Catch: Exception -> L26
        goto L11
    L14:
        boolean r4 = false;
    L17:
        if (r4 == false) goto L20;
        this.mVibrator.cancel();     // Catch: Exception -> L26
        return;
    L20:
        long[] r5 = new long[r6.length + 1];     // Catch: Exception -> L26
        r5[0] = 0;     // Catch: Exception -> L26
    L22:
        if (r2 >= r6.length) goto L24;
        int r8 = r2 + 1;     // Catch: Exception -> L26
        r5[r8] = r6[r2];     // Catch: Exception -> L26
        r2 = r8;
        goto L22
    L24:
        androidPattern(r5, r7);     // Catch: Exception -> L26
        return;
    L16:
        r4 = true;
    L26:
        e = move-exception;
        e.printStackTrace();
    }
}
