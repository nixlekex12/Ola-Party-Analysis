package com.xiaomi.push;

import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class an {
    private int a;

    public an(int r1) {
        this.a = r1;
    }

    public int a() {
        return this.a;
    }

    public abstract String a(Context r1, String r2, List<x> r3);

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m273a(Context r1, String r2, List<x> r3) {
        return true;
    }
}
