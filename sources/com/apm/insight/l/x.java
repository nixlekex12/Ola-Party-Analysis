package com.apm.insight.l;

/* JADX INFO: loaded from: classes.dex */
public final class x {
    public static Thread a(Runnable r3, String r4) {
        if (r3 != null) goto L4;
        return null;
    L4:
        if (r4 != null) goto L6;
        com.yy.base.taskexecutor.hook.f r5 = new com.yy.base.taskexecutor.hook.f(r3, "\u200bcom.apm.insight.l.x", "com.apm.insight.l.x#a");
    L7:
        com.yy.base.taskexecutor.hook.f.h(r5, "\u200bcom.apm.insight.l.x").start();
        return r5;
    L6:
        r5 = new com.yy.base.taskexecutor.hook.f(r3, r4, "\u200bcom.apm.insight.l.x", "com.apm.insight.l.x#a");
        goto L7
    }
}
