package org.cocos2dx.lib.common.sep;

/* JADX INFO: loaded from: classes12.dex */
public class ServiceWaitingTask {
    public boolean replaceable;
    public Runnable runnable;
    public final String tag;

    public ServiceWaitingTask(String r2, Runnable r3) {
        this.replaceable = true;
        this.tag = r2;
        this.runnable = r3;
    }

    public ServiceWaitingTask(String r1, Runnable r2, boolean r3) {
        this.tag = r1;
        this.runnable = r2;
        this.replaceable = r3;
    }
}
