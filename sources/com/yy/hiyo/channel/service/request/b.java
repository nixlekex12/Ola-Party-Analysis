package com.yy.hiyo.channel.service.request;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class b<T> {
    private final ArrayList<T> a;

    public b() {
        this.a = new ArrayList();
    }

    public void a(T r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        this.a.add(r2);
    }

    public List<T> b() {
        return new ArrayList(this.a);
    }

    public boolean c() {
        if (this.a.size() <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    public void d() {
        this.a.clear();
    }

    public void e(T r2) {
        this.a.add(r2);
    }
}
