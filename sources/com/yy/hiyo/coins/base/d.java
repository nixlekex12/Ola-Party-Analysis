package com.yy.hiyo.coins.base;

import com.yy.base.logger.m;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class d {
    public boolean a;
    public Map<Integer, Integer> b;
    public Map<Integer, Integer> c;
    public h d;
    public int e;
    public int f;
    public String g;
    public boolean h;
    public boolean i;
    public int j;
    public boolean k;

    public d() {
        this.a = true;
    }

    public Map<Integer, Integer> a() {
        return this.b;
    }

    public int b() {
        return this.j;
    }

    public int c() {
        return this.e;
    }

    public boolean d() {
        return this.a;
    }

    public boolean e() {
        return this.k;
    }

    public void f() {
        this.b = null;
        this.c = null;
        this.a = true;
        this.d = null;
        this.h = false;
        this.k = false;
        this.j = 0;
    }

    public void g(boolean r4) {
        m.l("GameCoinsInfo", "GameCoinsDataModel setGoHomeHasPlayGoldGame: %s", new Object[]{Boolean.valueOf(r4)});
        this.i = r4;
    }

    public void h(String r4) {
        m.l("GameCoinsInfo", "roomId:%s", new Object[]{r4});
        this.g = r4;
    }

    public void i(boolean r4) {
        m.l("GameCoinsInfo", "GameCoinsDataModel setRuntimeHasPlayGoldGame: %s", new Object[]{Boolean.valueOf(r4)});
        this.h = r4;
    }
}
