package com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean;

import com.inmobi.commons.core.configs.CrashConfig;

/* JADX INFO: loaded from: classes5.dex */
public class d {
    private int a;
    private long b;

    public d() {
        this.a = 1;
    }

    public long a() {
        return this.b;
    }

    public boolean b() {
        if (this.a != 3) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean c() {
        if (this.a != 2) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean d(long r4) {
        if ((r4 - this.b) < CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) goto L6;
        this.a = 1;
        this.b = 0;
        return true;
    L6:
        return false;
    }

    public void e() {
        this.a = 1;
        this.b = 0;
    }

    public void f() {
        this.a = 3;
        this.b = System.currentTimeMillis();
    }

    public void g() {
        this.a = 2;
    }
}
