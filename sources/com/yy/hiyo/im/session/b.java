package com.yy.hiyo.im.session;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b implements com.yy.appbase.kvomodule.module.a {
    Map<Integer, Integer> a;
    private int b;

    public b(int r2) {
        this.a = new HashMap();
        this.b = r2;
        b();
    }

    @Override // com.yy.appbase.kvomodule.module.a
    public Map<Integer, Integer> a() {
        return this.a;
    }

    abstract void b();

    public void c(int r2, int r3) {
        this.a.put(Integer.valueOf(r2), Integer.valueOf(r3));
    }

    @Override // com.yy.appbase.kvomodule.module.a
    public int getType() {
        return this.b;
    }
}
