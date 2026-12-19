package com.yy.transvod.player.common;

import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.Process;
import com.yy.base.taskexecutor.hook.b;
import com.yy.base.taskexecutor.hook.f;
import com.yy.transvod.player.log.TLog;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes10.dex */
public final class YYThread implements IYYThread {
    private static final String[] YY_THREAD_STATUS_TXT = null;
    private IYYThread.Callback mCallback;
    private Handler mHandler;
    private final Handler.Callback mHandlerCallback;
    private HandlerThread mThread;
    private String mThreadName;
    private int mThreadPriority;
    private AtomicInteger mThreadStatus;
    private final String tag;

    static {
        YY_THREAD_STATUS_TXT = new String[]{"None", "Ready", "Running", "Paused", "Stopped"};
    }

    public YYThread(String r3) {
        this.tag = YYThread.class.getSimpleName();
        this.mHandler = null;
        this.mThread = null;
        this.mThreadName = "yythread";
        this.mThreadPriority = -2;
        this.mCallback = null;
        this.mHandlerCallback = new AnonymousClass1(this);
        this.mThreadStatus = new AtomicInteger(1);
        if (r3 == null) goto L6;
        this.mThreadName = r3;
        return;
    }

    public YYThread(String r3, int r4) {
        this.tag = YYThread.class.getSimpleName();
        this.mHandler = null;
        this.mThread = null;
        this.mThreadName = "yythread";
        this.mThreadPriority = -2;
        this.mCallback = null;
        this.mHandlerCallback = new AnonymousClass1(this);
        this.mThreadStatus = new AtomicInteger(1);
        if (r3 == null) goto L5;
        this.mThreadName = r3;
    L5:
        this.mThreadPriority = r4;
    }

    static /* synthetic */ void access$000(YYThread r0) {
        r0.internalStart();
    }

    static /* synthetic */ void access$100(YYThread r0) {
        r0.internalStop();
    }

    static /* synthetic */ IYYThread.Callback access$200(YYThread r0) {
        return r0.mCallback;
    }

    private void internalStart() {
        int r0 = Process.myTid();
        Thread r1 = Thread.currentThread();
        TLog.info(this, String.format("[%s] sdk_ver:%d, tid:%d, %d, priority:%d, %d", new Object[]{r1.getName(), Integer.valueOf(Build.VERSION.SDK_INT), Integer.valueOf(r0), Long.valueOf(r1.getId()), Integer.valueOf(Process.getThreadPriority(r0)), Integer.valueOf(r1.getPriority())}));
        this.mCallback.onStart();
    }

    private void internalStop() {
        this.mCallback.onStop();
        int r0 = Build.VERSION.SDK_INT;
        int r1 = Process.myTid();
        Thread r2 = Thread.currentThread();
        TLog.info(this, String.format("[%s] sdk_ver:%d, tid:%d, %d, priority:%d, %d", new Object[]{r2.getName(), Integer.valueOf(r0), Integer.valueOf(r1), Long.valueOf(r2.getId()), Integer.valueOf(Process.getThreadPriority(r1)), Integer.valueOf(r2.getPriority())}));
    }

    public static int matchPriority(int r2) {
        if (r2 <= 19) goto L5;
        r2 = 19;
    L8:
        return ((r2 - 19) * 9) / (-27);
    L5:
        if (r2 >= (-8)) goto L8;
        r2 = -8;
        goto L8
    }

    @Override // com.yy.transvod.player.common.IYYThread
    public boolean checkOnCurrentThread() {
        HandlerThread r0 = this.mThread;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.getId() != Thread.currentThread().getId()) goto L7;
        return true;
    }

    @Override // com.yy.transvod.player.common.IYYThread
    public void clearMessageQueue() {
        monitor-enter(this);
        Handler r0 = this.mHandler;     // Catch: Throwable -> L8
        if (r0 == null) goto L6;
        r0.removeCallbacksAndMessages(null);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.transvod.player.common.IYYThread
    public Handler getHandle() {
        return this.mHandler;
    }

    public Handler getHandler() {
        return this.mHandler;
    }

    @Override // com.yy.transvod.player.common.IYYThread
    public int getStatus() {
        return this.mThreadStatus.get();
    }

    public AtomicInteger getThreadStatus() {
        return this.mThreadStatus;
    }

    @Override // com.yy.transvod.player.common.IYYThread
    public void pause() {
        monitor-enter(this);
        int r0 = this.mThreadStatus.get();     // Catch: Throwable -> L14
        if (this.mHandler == null) goto L7;
        if (r0 != 2) goto L7;
        this.mThreadStatus.set(3);     // Catch: Throwable -> L14
        this.mHandler.removeMessages(-10003);     // Catch: Throwable -> L14
        this.mHandler.sendEmptyMessage(-10003);     // Catch: Throwable -> L14
    L12:
        monitor-exit(this);     // Catch: Throwable -> L14
        return;
    L7:
        Object[] r2 = new Object[2];     // Catch: Throwable -> L14
        HandlerThread r4 = this.mThread;     // Catch: Throwable -> L14
        if (r4 == null) goto L10;
        String r5 = r4.getName();     // Catch: Throwable -> L14
    L11:
        r2[0] = r5;     // Catch: Throwable -> L14
        r2[1] = YY_THREAD_STATUS_TXT[r0];     // Catch: Throwable -> L14
        TLog.warn(this, String.format("[%s] already paused? mThreadStatus = %s", r2));     // Catch: Throwable -> L14
        goto L12
    L10:
        r5 = this.mThreadName;     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.transvod.player.common.IYYThread
    public void removeMessages(int r2) {
        monitor-enter(this);
        Handler r0 = this.mHandler;     // Catch: Throwable -> L8
        if (r0 == null) goto L6;
        r0.removeMessages(r2);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.transvod.player.common.IYYThread
    public void resume() {
        monitor-enter(this);
        int r0 = this.mThreadStatus.get();     // Catch: Throwable -> L15
        if (this.mHandler != null) goto L6;
    L8:
        Object[] r2 = new Object[2];     // Catch: Throwable -> L15
        HandlerThread r4 = this.mThread;     // Catch: Throwable -> L15
        if (r4 == null) goto L11;
        String r5 = r4.getName();     // Catch: Throwable -> L15
    L12:
        r2[0] = r5;     // Catch: Throwable -> L15
        r2[1] = YY_THREAD_STATUS_TXT[r0];     // Catch: Throwable -> L15
        TLog.warn(this, String.format("[%s] already resumed? mThreadStatus = %s", r2));     // Catch: Throwable -> L15
    L13:
        monitor-exit(this);     // Catch: Throwable -> L15
        return;
    L11:
        r5 = this.mThreadName;     // Catch: Throwable -> L15
        goto L12
    L6:
        if (r0 != 3) goto L8;
        this.mThreadStatus.set(2);     // Catch: Throwable -> L15
        this.mHandler.removeMessages(-10004);     // Catch: Throwable -> L15
        this.mHandler.sendEmptyMessage(-10004);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.transvod.player.common.IYYThread
    public boolean sendEmptyMessage(int r3) {
        return sendEmptyMessageDelayed(r3, 0);
    }

    @Override // com.yy.transvod.player.common.IYYThread
    public boolean sendEmptyMessageDelayed(int r5, long r6) {
        monitor-enter(this);
        int r0 = this.mThreadStatus.get();     // Catch: Throwable -> L17
        Handler r1 = this.mHandler;     // Catch: Throwable -> L17
        if (r1 == null) goto L10;
        if (r0 == 2) goto L7;
        if (r0 != 3) goto L10;
    L7:
        boolean r7 = r1.sendEmptyMessageDelayed(r5, r6);     // Catch: Throwable -> L17
        monitor-exit(this);     // Catch: Throwable -> L17
        return r7;
    L10:
        Object[] r8 = new Object[3];     // Catch: Throwable -> L17
        HandlerThread r2 = this.mThread;     // Catch: Throwable -> L17
        if (r2 == null) goto L13;
        String r3 = r2.getName();     // Catch: Throwable -> L17
    L14:
        r8[0] = r3;     // Catch: Throwable -> L17
        r8[1] = Integer.valueOf(r5);     // Catch: Throwable -> L17
        r8[2] = YY_THREAD_STATUS_TXT[r0];     // Catch: Throwable -> L17
        TLog.error(this, String.format("[%s] sendEmptyMessageDelayed(%d) failed. mThreadStatus = %s", r8));     // Catch: Throwable -> L17
        monitor-exit(this);     // Catch: Throwable -> L17
        return false;
    L13:
        r3 = this.mThreadName;     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.transvod.player.common.IYYThread
    public boolean sendMessage(Message r3) {
        return sendMessageDelayed(r3, 0);
    }

    @Override // com.yy.transvod.player.common.IYYThread
    public boolean sendMessage(Runnable r2) {
        return sendMessage(Message.obtain(null, r2));
    }

    @Override // com.yy.transvod.player.common.IYYThread
    public boolean sendMessageDelayed(Message r5, long r6) {
        monitor-enter(this);
        int r0 = this.mThreadStatus.get();     // Catch: Throwable -> L18
        Handler r1 = this.mHandler;     // Catch: Throwable -> L18
        if (r1 == null) goto L11;
        if (r0 != 2) goto L7;
    L8:
        boolean r7 = r1.sendMessageDelayed(r5, r6);     // Catch: Throwable -> L18
        monitor-exit(this);     // Catch: Throwable -> L18
        return r7;
    L7:
        if (r0 == 3) goto L8;
    L11:
        Object[] r8 = new Object[2];     // Catch: Throwable -> L18
        HandlerThread r9 = this.mThread;     // Catch: Throwable -> L18
        if (r9 == null) goto L14;
        String r10 = r9.getName();     // Catch: Throwable -> L18
    L15:
        r8[0] = r10;     // Catch: Throwable -> L18
        r8[1] = YY_THREAD_STATUS_TXT[r0];     // Catch: Throwable -> L18
        TLog.error(this, String.format("[%s] sendMessageDelayed() failed. mThreadStatus = %s", r8));     // Catch: Throwable -> L18
        monitor-exit(this);     // Catch: Throwable -> L18
        return false;
    L14:
        r10 = this.mThreadName;     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.transvod.player.common.IYYThread
    public void setCallback(IYYThread.Callback r2) {
        this.mCallback = r2;
        if (r2 == null) goto L6;
        return;
    L6:
        throw new RuntimeException("mCallback is not set!");
    }

    @Override // com.yy.transvod.player.common.IYYThread
    public void setName(String r3) {
        if (r3 == null) goto L4;
        this.mThreadName = r3;
    L4:
        monitor-enter(this);
        HandlerThread r4 = this.mThread;     // Catch: Throwable -> L10
        if (r4 == null) goto L8;
        r4.setName(f.f(this.mThreadName, "\u200bcom.yy.transvod.player.common.YYThread"));     // Catch: Throwable -> L10
    L8:
        monitor-exit(this);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.transvod.player.common.IYYThread
    public void setPriority(int r2) {
        this.mThreadPriority = r2;
        monitor-enter(this);
        HandlerThread r3 = this.mThread;     // Catch: Throwable -> L9
        if (r3 == null) goto L7;
        r3.setPriority(this.mThreadPriority);     // Catch: Throwable -> L9
    L7:
        monitor-exit(this);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public void setStatus(int r2) {
        monitor-enter(this);
        this.mThreadStatus.set(r2);     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.transvod.player.common.IYYThread
    public void start() {
        if (this.mCallback == null) goto L15;
        monitor-enter(this);
        this.mThreadStatus.set(2);     // Catch: Throwable -> L11
        b r0 = new b(this.mThreadName, this.mThreadPriority, "\u200bcom.yy.transvod.player.common.YYThread", "com.yy.transvod.player.common.YYThread#start");     // Catch: Throwable -> L11
        this.mThread = r0;     // Catch: Throwable -> L11
        r0.setPriority(matchPriority(this.mThreadPriority));     // Catch: Throwable -> L11
        f.h(this.mThread, "\u200bcom.yy.transvod.player.common.YYThread").start();     // Catch: Throwable -> L11
        this.mHandler = new Handler(this.mThread.getLooper(), this.mHandlerCallback);     // Catch: Throwable -> L11
        Object[] r2 = new Object[3];     // Catch: Throwable -> L11
        int r4 = 0;
        r2[0] = this.mThreadName;     // Catch: Throwable -> L11
        HandlerThread r5 = this.mThread;     // Catch: Throwable -> L11
        if (r5 == null) goto L8;
        r4 = r5.getThreadId();     // Catch: Throwable -> L11
    L8:
        r2[1] = Integer.valueOf(r4);     // Catch: Throwable -> L11
        r2[2] = this.mHandler.toString();     // Catch: Throwable -> L11
        TLog.info(this, String.format("[%s] tid %d, %s", r2));     // Catch: Throwable -> L11
        this.mHandler.sendEmptyMessage(-10001);     // Catch: Throwable -> L11
        monitor-exit(this);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    L15:
        throw new RuntimeException("mCallback is null");
    }

    @Override // com.yy.transvod.player.common.IYYThread
    public void stopAndrelease() {
        int r0 = this.mThreadStatus.get();
        if (r0 != 4) goto L10;
        Object[] r3 = new Object[2];
        HandlerThread r5 = this.mThread;
        if (r5 == null) goto L7;
        String r6 = r5.getName();
    L8:
        r3[0] = r6;
        r3[1] = YY_THREAD_STATUS_TXT[r0];
        TLog.warn(this, String.format("[%s] already stopped? mThreadStatus = %s", r3));
        return;
    L7:
        r6 = this.mThreadName;
        goto L8
    L10:
        this.mThreadStatus.set(4);
        monitor-enter(this);
        Handler r1 = this.mHandler;     // Catch: Throwable -> L30
        if (r1 == null) goto L15;
        r1.removeMessages(-10002);     // Catch: Throwable -> L30
        this.mHandler.sendEmptyMessage(-10002);     // Catch: Throwable -> L30
        this.mThread.quitSafely();     // Catch: Throwable -> L30
    L15:
        monitor-exit(this);     // Catch: Throwable -> L30
        HandlerThread r2 = this.mThread;     // Catch: InterruptedException -> L20
        if (r2 == null) goto L22;
        int r4 = r2.getThreadId();     // Catch: InterruptedException -> L20
        this.mThread.join();     // Catch: InterruptedException -> L20
        TLog.info(this, String.format("[%s] tid %d, stop HandlerThread().", new Object[]{this.mThread.getName(), Integer.valueOf(r4)}));     // Catch: InterruptedException -> L20
    L22:
        monitor-enter(this);
        this.mThread = null;     // Catch: Throwable -> L27
        this.mHandler = null;     // Catch: Throwable -> L27
        monitor-exit(this);     // Catch: Throwable -> L27
        return;
    L27:
        th = move-exception;
        throw th;
    L20:
        e = move-exception;
        e.printStackTrace();
    L30:
        th = move-exception;
        throw th;
    }
}
