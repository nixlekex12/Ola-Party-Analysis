package com.yy.transvod.player.common;

import android.os.Handler;
import android.os.Message;
import android.os.Process;
import android.util.Log;
import com.yy.base.taskexecutor.hook.f;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes10.dex */
public final class YYThread2 implements IYYThread, Runnable {
    private static final String[] YY_THREAD_STATUS_TXT = null;
    private IYYThread.Callback mCallback;
    private TreeMap<Long, Message> mDelayMsg;
    private TreeMap<Long, Message> mDelayMsg2;
    private LinkedList<Message> mMsgQueue;
    private LinkedList<Message> mMsgQueue2;
    private Object mQueueLock;
    private Thread mThread;
    private String mThreadName;
    private int mThreadPriority;
    private AtomicInteger mThreadStatus;
    private final String tag;

    static {
        YY_THREAD_STATUS_TXT = new String[]{"None", "Ready", "Running", "Paused", "Stopped"};
    }

    public YYThread2(String r4) {
        this.tag = YYThread2.class.getSimpleName();
        this.mThreadName = "yythread2";
        this.mThreadPriority = -2;
        this.mCallback = null;
        this.mQueueLock = new Object();
        this.mMsgQueue = new LinkedList();
        this.mDelayMsg = new TreeMap();
        this.mMsgQueue2 = new LinkedList();
        this.mDelayMsg2 = new TreeMap();
        this.mThreadStatus = new AtomicInteger(1);
        this.mThread = null;
        if (r4 == null) goto L5;
        this.mThreadName = r4;
    L5:
        this.mThreadPriority = 0;
    }

    public YYThread2(String r4, int r5) {
        this.tag = YYThread2.class.getSimpleName();
        this.mThreadName = "yythread2";
        this.mThreadPriority = -2;
        this.mCallback = null;
        this.mQueueLock = new Object();
        this.mMsgQueue = new LinkedList();
        this.mDelayMsg = new TreeMap();
        this.mMsgQueue2 = new LinkedList();
        this.mDelayMsg2 = new TreeMap();
        this.mThreadStatus = new AtomicInteger(1);
        this.mThread = null;
        if (r4 == null) goto L5;
        this.mThreadName = r4;
    L5:
        this.mThreadPriority = r5;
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
        Thread r0 = this.mThread;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.getId() != Thread.currentThread().getId()) goto L7;
        return true;
    }

    @Override // com.yy.transvod.player.common.IYYThread
    public void clearMessageQueue() {
        Object r0 = this.mQueueLock;
        monitor-enter(r0);
        this.mMsgQueue.clear();     // Catch: Throwable -> L7
        this.mDelayMsg.clear();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.transvod.player.common.IYYThread
    public Handler getHandle() {
        return null;
    }

    @Override // com.yy.transvod.player.common.IYYThread
    public int getStatus() {
        return this.mThreadStatus.get();
    }

    @Override // com.yy.transvod.player.common.IYYThread
    public void pause() {
        if (getStatus() != 2) goto L6;
        sendEmptyMessage(-10003);
        return;
    }

    @Override // com.yy.transvod.player.common.IYYThread
    public void removeMessages(int r6) {
        if (this.mThreadStatus.get() != 2) goto L29;
        Object r0 = this.mQueueLock;
        monitor-enter(r0);
        Iterator<Message> r1 = this.mMsgQueue.iterator();     // Catch: Throwable -> L26
    L8:
        if (r1.hasNext() == false) goto L12;
        Message r2 = r1.next();     // Catch: Throwable -> L26
        if (r2.what != r6) goto L8;
        r2.recycle();     // Catch: Throwable -> L26
        r1.remove();     // Catch: Throwable -> L26
        goto L8
    L12:
        Iterator<Map.Entry<Long, Message>> r3 = this.mDelayMsg.entrySet().iterator();     // Catch: Throwable -> L26
    L14:
        if (r3.hasNext() == false) goto L18;
        Map.Entry<Long, Message> r4 = r3.next();     // Catch: Throwable -> L26
        if (r4.getValue().what != r6) goto L14;
        this.mDelayMsg.remove(r4.getKey());     // Catch: Throwable -> L26
        r4.getValue().recycle();     // Catch: Throwable -> L26
        goto L14
    L18:
        Iterator<Map.Entry<Long, Message>> r5 = this.mDelayMsg2.entrySet().iterator();     // Catch: Throwable -> L26
    L20:
        if (r5.hasNext() == false) goto L24;
        Map.Entry<Long, Message> r7 = r5.next();     // Catch: Throwable -> L26
        if (r7.getValue().what != r6) goto L20;
        this.mDelayMsg2.remove(r7.getKey());     // Catch: Throwable -> L26
        r7.getValue().recycle();     // Catch: Throwable -> L26
        goto L20
    L24:
        monitor-exit(r0);     // Catch: Throwable -> L26
        return;
    L26:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.transvod.player.common.IYYThread
    public void resume() {
        if (getStatus() != 3) goto L5;
        this.mThreadStatus.set(2);
        sendEmptyMessage(-10004);
        return;
    L5:
        removeMessages(-10003);
    }

    @Override // java.lang.Runnable
    public void run() {
        Log.i(this.mThreadName, "yythread2 onstart, priority=" + this.mThreadPriority);
        this.mCallback.onStart();
        long r2 = 0;
    L3:
        Object r4 = this.mQueueLock;
        monitor-enter(r4);
        if (this.mMsgQueue.isEmpty() == true) goto L8;
    L10:
        LinkedList<Message> r3 = this.mMsgQueue;     // Catch: Throwable -> L12 InterruptedException -> L14
        this.mMsgQueue = this.mMsgQueue2;     // Catch: Throwable -> L12 InterruptedException -> L14
        this.mMsgQueue2 = r3;     // Catch: Throwable -> L12 InterruptedException -> L14
        this.mDelayMsg2.putAll(this.mDelayMsg);     // Catch: Throwable -> L12 InterruptedException -> L14
        this.mDelayMsg.clear();     // Catch: Throwable -> L12 InterruptedException -> L14
    L16:
        monitor-exit(r4);     // Catch: Throwable -> L12
        long r5 = System.currentTimeMillis();
        Iterator<Map.Entry<Long, Message>> r6 = this.mDelayMsg2.entrySet().iterator();
    L19:
        if (r6.hasNext() == false) goto L24;
        Map.Entry<Long, Message> r7 = r6.next();
        if (r7.getKey().longValue() > r5) goto L23;
        this.mCallback.handleMessage(r7.getValue());
        r6.remove();
        r7.getValue().recycle();
        goto L19
    L23:
        r2 = r7.getKey().longValue() - r5;
    L25:
        Message r8 = this.mMsgQueue2.poll();
        if (r8 == null) goto L28;
        int r9 = r8.what;
        if (r9 != (-10003)) goto L48;
        this.mThreadStatus.set(3);
        this.mCallback.onPause();
    L51:
        r8.recycle();
        goto L25
    L48:
        if (r9 != (-10004)) goto L50;
        this.mCallback.onResume();
        goto L51
    L50:
        this.mCallback.handleMessage(r8);
        goto L51
    L28:
        if (this.mThreadStatus.get() != 4) goto L3;
        Log.w(this.mThreadName, "yythread2 " + this.mThreadName + " stopped");
        Object r10 = this.mQueueLock;
        monitor-enter(r10);
    L58:
        Message r0 = this.mMsgQueue.poll();     // Catch: Throwable -> L41
        if (r0 == null) goto L33;
        this.mCallback.handleMessage(r0);     // Catch: Exception -> L38 Throwable -> L41
    L40:
        r0.recycle();     // Catch: Throwable -> L41
    L38:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L41
        goto L40
    L33:
        monitor-exit(r10);     // Catch: Throwable -> L41
        Log.i(this.mThreadName, "yythread2 onstop");
        this.mCallback.onStop();
        return;
    L41:
        th = move-exception;
        throw th;
    L24:
        r2 = 0;
        goto L25
    L8:
        if (this.mDelayMsg.isEmpty() == false) goto L10;
        this.mQueueLock.wait(r2);     // Catch: Throwable -> L12 InterruptedException -> L14
        goto L10
    L14:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.transvod.player.common.IYYThread
    public boolean sendEmptyMessage(int r3) {
        return sendEmptyMessageDelayed(r3, 0);
    }

    @Override // com.yy.transvod.player.common.IYYThread
    public boolean sendEmptyMessageDelayed(int r2, long r3) {
        Message r0 = Message.obtain();
        r0.what = r2;
        return sendMessageDelayed(r0, r3);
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
    public boolean sendMessageDelayed(Message r6, long r7) {
        Object r0 = this.mQueueLock;
        monitor-enter(r0);
        int r1 = this.mThreadStatus.get();     // Catch: Throwable -> L16
        if (r1 == 2) goto L7;
        String r8 = this.mThreadName;     // Catch: Throwable -> L16
        Log.e(r8, String.format("[%s] yythread2 sendMessageDelayed() failed. mThreadStatus = %s", new Object[]{r8, YY_THREAD_STATUS_TXT[r1]}));     // Catch: Throwable -> L16
        monitor-exit(r0);     // Catch: Throwable -> L16
        return false;
    L7:
        if (r7 != 0) goto L9;
        this.mMsgQueue.add(r6);     // Catch: Throwable -> L16
    L10:
        this.mQueueLock.notify();     // Catch: Throwable -> L16
        monitor-exit(r0);     // Catch: Throwable -> L16
        return true;
    L9:
        this.mDelayMsg.put(Long.valueOf(System.currentTimeMillis() + r7), r6);     // Catch: Throwable -> L16
    L16:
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
    public void setName(String r1) {
        this.mThreadName = r1;
    }

    @Override // com.yy.transvod.player.common.IYYThread
    public void setPriority(int r3) {
        if (getStatus() != 1) goto L7;
        this.mThreadPriority = r3;
        return;
    L7:
        throw new IllegalStateException("invalid state");
    }

    @Override // com.yy.transvod.player.common.IYYThread
    public void start() {
        if (this.mThread == null) goto L7;
        Log.w("main", "is alive already");
        return;
    L7:
        if (this.mCallback == null) goto L16;
        monitor-enter(this);
        this.mThreadStatus.set(2);     // Catch: Throwable -> L12
        f r0 = new f(this, this.mThreadName, "\u200bcom.yy.transvod.player.common.YYThread2", "com.yy.transvod.player.common.YYThread2#start");     // Catch: Throwable -> L12
        this.mThread = r0;     // Catch: Throwable -> L12
        r0.setPriority(matchPriority(this.mThreadPriority));     // Catch: Throwable -> L12
        f.h(this.mThread, "\u200bcom.yy.transvod.player.common.YYThread2").start();     // Catch: Throwable -> L12
        monitor-exit(this);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    L16:
        throw new RuntimeException("mCallback is null");
    }

    @Override // com.yy.transvod.player.common.IYYThread
    public void stopAndrelease() {
        monitor-enter(this);
        int r0 = this.mThreadStatus.get();     // Catch: Throwable -> L24
        if (r0 != 2) goto L6;
    L9:
        Log.w("main", "stop thread, status to 4");     // Catch: Throwable -> L24
        this.mThreadStatus.set(4);     // Catch: Throwable -> L24
        Object r1 = this.mQueueLock;     // Catch: Throwable -> L24
        monitor-enter(r1);     // Catch: Throwable -> L24
        this.mQueueLock.notify();     // Catch: Throwable -> L21
        monitor-exit(r1);     // Catch: Throwable -> L21
        int r2 = Process.myTid();     // Catch: Throwable -> L24
        this.mThread.join();     // Catch: InterruptedException -> L16 Throwable -> L24
        this.mThread = null;     // Catch: InterruptedException -> L16 Throwable -> L24
        this.mThreadStatus.set(1);     // Catch: InterruptedException -> L16 Throwable -> L24
    L18:
        String r4 = this.mThreadName;     // Catch: Throwable -> L24
        Log.i(r4, String.format("[%s] tid %d", new Object[]{r4, Integer.valueOf(r2)}));     // Catch: Throwable -> L24
    L19:
        monitor-exit(this);     // Catch: Throwable -> L24
        return;
    L16:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L24
        goto L18
    L21:
        th = move-exception;
        throw th;     // Catch: Throwable -> L24
    L6:
        if (r0 == 3) goto L9;
        String r5 = this.mThreadName;     // Catch: Throwable -> L24
        Log.w(r5, String.format("[%s] already stopped? mThreadStatus = %s", new Object[]{r5, YY_THREAD_STATUS_TXT[r0]}));     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        throw th;
    }
}
