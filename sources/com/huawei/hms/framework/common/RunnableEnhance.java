package com.huawei.hms.framework.common;

/* JADX INFO: loaded from: classes4.dex */
public class RunnableEnhance implements Runnable {
    static final String TRANCELOGO = " -->";
    private String parentName;
    private Runnable proxy;

    RunnableEnhance(Runnable r2) {
        this.parentName = Thread.currentThread().getName();
        this.proxy = r2;
    }

    public String getParentName() {
        return this.parentName;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.proxy.run();
    }
}
