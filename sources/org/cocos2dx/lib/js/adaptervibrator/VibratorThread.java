package org.cocos2dx.lib.js.adaptervibrator;

import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import com.yy.appbase.util.a0;
import com.yy.appbase.util.b0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public class VibratorThread extends Thread implements VibratorInterface {
    private volatile boolean mIsRunning;
    private volatile Vibrator mVibrator;
    private List<VibratorData> mVibratorDataArrayList;

    public class VibratorData {
        public long duration;
        public int repeat;
        public final /* synthetic */ VibratorThread this$0;
        public long triggerTime;
        public int[] webPattern;

        public VibratorData(VibratorThread r3) {
            this.this$0 = r3;
            this.triggerTime = 0;
            this.duration = 0;
            this.webPattern = null;
            this.repeat = -1;
        }
    }

    public VibratorThread(Vibrator r2) {
        super("\u200borg.cocos2dx.lib.js.adaptervibrator.VibratorThread");
        this.mIsRunning = true;
        this.mVibratorDataArrayList = new ArrayList();
        this.mVibrator = r2;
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

    private void vibrateInThread(VibratorData r7) {
        if (this.mVibrator == null) goto L11;
        long r0 = System.currentTimeMillis();
        long r2 = (r7.triggerTime + r7.duration) - r0;
        if (r2 > 0) goto L7;
        return;
    L7:
        if (Build.VERSION.SDK_INT < 26) goto L9;
        VibrationEffect r8 = a0.a(r2, -1);
        b0.a(this.mVibrator, r8);
        return;
    L9:
        this.mVibrator.vibrate(r2);
        return;
    }

    private void vibrateWithPatternInThread(VibratorData r11) {
    L48:
        e = move-exception;
        e.printStackTrace();
        return;
    L3:
        if (this.mVibrator != null) goto L5;
        return;
    L5:
        if (this.mVibrator.hasVibrator() == false) goto L59;
        long r0 = System.currentTimeMillis() - r11.triggerTime;     // Catch: Exception -> L48
        int r2 = 0;
        int r3 = 0;
        int r4 = 0;
    L7:
        int[] r5 = r11.webPattern;     // Catch: Exception -> L48
        if (r3 >= r5.length) goto L13;
        int r6 = r5[r3];     // Catch: Exception -> L48
        long r7 = r6;
        long r8 = r6;
        if (r7 > r0) goto L11;
        r0 = r0 - r8;     // Catch: Exception -> L48
        r5[r3] = 0;     // Catch: Exception -> L48
        r4 = r4 + 1;     // Catch: Exception -> L48
        r3 = r3 + 1;     // Catch: Exception -> L48
        goto L7
    L11:
        r5[r3] = (int) (r8 - r0);     // Catch: Exception -> L48
    L13:
        int r1 = r5.length - r4;     // Catch: Exception -> L48
        if ((r4 % 2) != 0) goto L16;
        boolean r9 = true;
    L17:
        if (r1 <= 0) goto L46;
        if (r1 != 1) goto L22;
        if (r9 == true) goto L22;
        this.mVibrator.cancel();     // Catch: Exception -> L48
        return;
    L22:
        int[] r10 = Arrays.copyOfRange(r5, r4, r1);     // Catch: Exception -> L48
        r11.webPattern = r10;     // Catch: Exception -> L48
        if (r10.length >= 1) goto L26;
        this.mVibrator.cancel();     // Catch: Exception -> L48
        return;
    L26:
        int r12 = r10.length;     // Catch: Exception -> L48
        int r13 = 0;
    L27:
        if (r13 >= r12) goto L32;
        if (r10[r13] != 0) goto L30;
        r13 = r13 + 1;     // Catch: Exception -> L48
        goto L27
    L30:
        boolean r14 = false;
    L33:
        if (r14 == false) goto L36;
        this.mVibrator.cancel();     // Catch: Exception -> L48
        return;
    L36:
        if (r9 == false) goto L41;
        long[] r15 = new long[r11.webPattern.length + 1];     // Catch: Exception -> L48
        r15[0] = 0;     // Catch: Exception -> L48
    L38:
        int[] r16 = r11.webPattern;     // Catch: Exception -> L48
        if (r2 >= r16.length) goto L45;
        int r17 = r2 + 1;     // Catch: Exception -> L48
        r15[r17] = r16[r2];     // Catch: Exception -> L48
        r2 = r17;
    L45:
        androidPattern(r15, r11.repeat);     // Catch: Exception -> L48
        return;
    L41:
        r15 = new long[r11.webPattern.length];     // Catch: Exception -> L48
    L42:
        int[] r18 = r11.webPattern;     // Catch: Exception -> L48
        if (r2 >= r18.length) goto L45;
        r15[r2] = r18[r2];     // Catch: Exception -> L48
        r2 = r2 + 1;     // Catch: Exception -> L48
        goto L42
    L32:
        r14 = true;
        goto L33
    L46:
        this.mVibrator.cancel();     // Catch: Exception -> L48
        return;
    L16:
        r9 = false;
        goto L17
    }

    @Override // org.cocos2dx.lib.js.adaptervibrator.VibratorInterface
    public void end() {
        this.mIsRunning = false;
        if (this.mVibrator != null) goto L5;
    L7:
        this.mVibrator = null;
        List<VibratorData> r0 = this.mVibratorDataArrayList;
        monitor-enter(r0);
        this.mVibratorDataArrayList.notifyAll();     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    L5:
        if (this.mVibrator.hasVibrator() == false) goto L7;
        this.mVibrator.cancel();
        goto L7
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
    L3:
        if (this.mIsRunning == false) goto L10;
        VibratorData r0 = waitVibratorData();
        if (r0 == null) goto L3;
        if (r0.duration > 0) goto L8;
        vibrateWithPatternInThread(r0);
        goto L3
    L8:
        vibrateInThread(r0);
        goto L3
    }

    @Override // org.cocos2dx.lib.js.adaptervibrator.VibratorInterface
    public void vibrate(int r4) {
        if (r4 <= 0) goto L11;
        VibratorData r0 = new VibratorData(this);
        r0.triggerTime = System.currentTimeMillis();
        r0.duration = r4;
        List<VibratorData> r5 = this.mVibratorDataArrayList;
        monitor-enter(r5);
        this.mVibratorDataArrayList.add(r0);     // Catch: Throwable -> L8
        this.mVibratorDataArrayList.notify();     // Catch: Throwable -> L8
        monitor-exit(r5);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // org.cocos2dx.lib.js.adaptervibrator.VibratorInterface
    public void vibrateWithPattern(int[] r4, int r5) {
        VibratorData r0 = new VibratorData(this);
        r0.triggerTime = System.currentTimeMillis();
        r0.webPattern = r4;
        r0.repeat = r5;
        List<VibratorData> r6 = this.mVibratorDataArrayList;
        monitor-enter(r6);
        this.mVibratorDataArrayList.add(r0);     // Catch: Throwable -> L7
        this.mVibratorDataArrayList.notify();     // Catch: Throwable -> L7
        monitor-exit(r6);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public VibratorData waitVibratorData() {
        List<VibratorData> r0 = this.mVibratorDataArrayList;
        monitor-enter(r0);
    L18:
        th = move-exception;
        throw th;
    L5:
        if (this.mVibratorDataArrayList.size() != 0) goto L11;
        this.mVibratorDataArrayList.wait();     // Catch: InterruptedException -> L8 Throwable -> L18
    L8:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L18
    L11:
        if (this.mVibratorDataArrayList.size() <= 0) goto L16;
        VibratorData r1 = this.mVibratorDataArrayList.remove(0);     // Catch: Throwable -> L18
        monitor-exit(r0);     // Catch: Throwable -> L18
        return r1;
    L16:
        monitor-exit(r0);     // Catch: Throwable -> L18
        return null;
    }
}
