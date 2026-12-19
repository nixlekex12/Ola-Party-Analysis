package com.yy.mediaframework;

import android.os.SystemClock;
import com.yy.base.taskexecutor.hook.f;
import com.yy.mediaframework.stat.YMFLiveUsrBehaviorStat;
import com.yy.mediaframework.utils.YMFLog;
import java.text.MessageFormat;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes8.dex */
public class YMFGlManagerTest implements Runnable {
    boolean mContinueTest;
    GlManager mGlManager;
    public Thread mLooperThread;

    public YMFGlManagerTest(GlManager r4) {
        this.mContinueTest = true;
        this.mGlManager = r4;
        f r5 = new f(this, "YY_yyvideolib_GlManagerTest_Thread", "\u200bcom.yy.mediaframework.YMFGlManagerTest", "com.yy.mediaframework.YMFGlManagerTest#<init>");
        this.mLooperThread = r5;
        f.h(r5, "\u200bcom.yy.mediaframework.YMFGlManagerTest").start();
    }

    public static boolean awaitUninterruptibly(CountDownLatch r9, long r10) {
        long r0 = SystemClock.elapsedRealtime();
        boolean r2 = false;
        long r3 = r10;
        boolean r5 = false;
    L10:
        r2 = r9.await(r3, TimeUnit.MILLISECONDS);     // Catch: InterruptedException -> L5
    L7:
        if (r5 == false) goto L9;
        Thread.currentThread().interrupt();
    L9:
        return r2;
    L5:
        r5 = true;
        r3 = r10 - (SystemClock.elapsedRealtime() - r0);
        if (r3 > 0) goto L10;
        goto L7
    }

    public void quit() {
        this.mContinueTest = false;
    }

    @Override // java.lang.Runnable
    public void run() {
    L3:
        if (this.mContinueTest == false) goto L21;
        final CountDownLatch r0 = new CountDownLatch(1);
        this.mGlManager.post(new AnonymousClass1(this, r0));
        if (awaitUninterruptibly(r0, 3000) == true) goto L22;
        StackTraceElement[] r1 = this.mGlManager.getHandler().getLooper().getThread().getStackTrace();
        if (r1 == null) goto L8;
        StringBuffer r5 = new StringBuffer();
        int r6 = r1.length;
        int r8 = 0;
    L11:
        if (r8 >= r6) goto L16;
        StackTraceElement r9 = r1[r8];
        if (r5.length() <= 0) goto L15;
        r5.append(" <- ");
        r5.append(System.getProperty("line.separator"));
    L15:
        r5.append(MessageFormat.format("{0}.{1}() {2}", new Object[]{r9.getClassName(), r9.getMethodName(), Integer.valueOf(r9.getLineNumber())}));
        r8 = r8 + 1;
        goto L11
    L16:
        YMFLog.error(this, "[Procedur]", "GlManager PostRunnable " + r5.toString());
        YMFLiveUsrBehaviorStat.getInstance().notifyGlManagerCheck(r5 + "");
        goto L22
    L8:
        YMFLog.error(this, "[Procedur]", "GlManager PostRunnable exeception:null");
        return;
    L22:
        Thread.sleep(3000);     // Catch: InterruptedException -> L19
    L19:
        e = move-exception;
        e.printStackTrace();
        goto L3
    }
}
