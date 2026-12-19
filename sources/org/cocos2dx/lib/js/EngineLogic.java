package org.cocos2dx.lib.js;

import com.yy.base.taskexecutor.hook.f;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes12.dex */
public class EngineLogic {
    private ArrayList<Runnable> mEventQueue;
    private long mLogicMainThreadID;

    public EngineLogic() {
        this.mEventQueue = new ArrayList();
        this.mLogicMainThreadID = 0;
    }

    public boolean isInLogicMainThread() {
        if (this.mLogicMainThreadID != Thread.currentThread().getId()) goto L5;
        return true;
    L5:
        return false;
    }

    public void onStart() {
        this.mLogicMainThreadID = Thread.currentThread().getId();
        Thread.currentThread().setName(f.f("yyrt-js-logic", "\u200borg.cocos2dx.lib.js.EngineLogic"));
    }

    public void queueEvent(Runnable r2) {
        if (r2 == null) goto L11;
        monitor-enter(this);
        this.mEventQueue.add(r2);     // Catch: Throwable -> L7
        monitor-exit(this);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    L11:
        throw new IllegalArgumentException("r must not be null");
    }

    public void run(float r4) {
        boolean r5 = !this.mEventQueue.isEmpty();
    L3:
        Runnable r1 = null;
    L4:
        if (r5 == false) goto L15;
        monitor-enter(this);
        r5 = !this.mEventQueue.isEmpty();     // Catch: Throwable -> L12
        if (r5 == false) goto L9;
        r1 = this.mEventQueue.remove(0);     // Catch: Throwable -> L12
    L9:
        monitor-exit(this);     // Catch: Throwable -> L12
        if (r1 == null) goto L4;
        r1.run();
    L12:
        th = move-exception;
        throw th;
    }
}
