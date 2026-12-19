package com.yy.hiyo.home.base.startup;

import android.os.Bundle;

/* JADX INFO: loaded from: classes8.dex */
public class n {
    private String a;
    private int b;
    private int c;
    private Bundle d;

    public n() {
        this.a = "dafault";
        this.b = 1;
        this.c = 1;
        this.d = new Bundle();
    }

    public int a() {
        return this.b;
    }

    public void b(Bundle r1) {
        this.d = r1;
    }

    public void c(int r1) {
        this.b = r1;
    }

    public void d(int r1) {
        this.c = r1;
    }
}
