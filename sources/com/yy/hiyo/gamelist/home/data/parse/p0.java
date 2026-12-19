package com.yy.hiyo.gamelist.home.data.parse;

import java.util.Collection;

/* JADX INFO: loaded from: classes8.dex */
public class p0<T> {
    private boolean a;
    T b;

    public p0(boolean r1, T r2) {
        this.a = r1;
        this.b = r2;
    }

    public T a() {
        return this.b;
    }

    public boolean b() {
        return this.a;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("ParseData{isChanged=");
        r0.append(this.a);
        r0.append(", data.size=");
        Object r1 = this.b;
        if ((r1 instanceof Collection) == false) goto L5;
        r1 = Integer.valueOf(com.yy.base.utils.r.t((Collection) r1));
    L5:
        r0.append(r1);
        r0.append('}');
        return r0.toString();
    }
}
