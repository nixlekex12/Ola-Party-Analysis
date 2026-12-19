package org.cocos2dx.lib.js.ar;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes12.dex */
public class QueueEventHandler {
    private ArrayList<Runnable> mEventQueue;

    public QueueEventHandler() {
        this.mEventQueue = new ArrayList();
    }

    public void add(Runnable r2) {
        if (r2 == null) goto L11;
        monitor-enter(this);
        this.mEventQueue.add(r2);     // Catch: Throwable -> L7
        monitor-exit(this);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    L11:
        throw new IllegalArgumentException("QueueEventHandler, runnable is null");
    }

    public void clear() {
        monitor-enter(this);
        this.mEventQueue.clear();     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public void update() {
        if (this.mEventQueue.isEmpty() == false) goto L5;
        return;
    L5:
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L7:
        if (this.mEventQueue.isEmpty() == true) goto L8;
        Runnable r0 = this.mEventQueue.remove(0);     // Catch: Throwable -> L15
        if (r0 == null) goto L13;
        r0.run();     // Catch: Throwable -> L15
    L13:
        monitor-exit(this);     // Catch: Throwable -> L15
        goto L5
    L8:
        monitor-exit(this);     // Catch: Throwable -> L15
    }
}
