package com.yy.base.taskexecutor.hook;

import java.util.Timer;

/* JADX INFO: loaded from: classes5.dex */
public class h extends Timer {
    public h(String r3, String r4) {
        super(r3);
        com.yy.base.a.b("HookTimer", String.format("new Timer: prefix: %s, tag: %s", new Object[]{r3, r4}), new Object[0]);
    }

    public h(String r2, String r3, String r4) {
        super(f.f(r2, r3));
        com.yy.base.a.b("HookTimer", String.format("new Timer: prefix: %s, tag: %s", new Object[]{r3, r4}), new Object[0]);
    }

    public h(boolean r2, String r3, String r4) {
        super(r3, r2);
        com.yy.base.a.b("HookTimer", String.format("new Timer: prefix: %s, tag: %s", new Object[]{r3, r4}), new Object[0]);
    }
}
