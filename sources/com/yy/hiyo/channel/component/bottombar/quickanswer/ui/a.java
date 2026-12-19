package com.yy.hiyo.channel.component.bottombar.quickanswer.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a<T> {
    private List<T> a;
    private InterfaceC1266a b;
    private List<T> c;
    private int d;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.bottombar.quickanswer.ui.a$a, reason: collision with other inner class name */
    interface InterfaceC1266a {
    }

    public a(List<T> r2) {
        this.c = new ArrayList();
        this.a = r2;
    }

    public int a() {
        List<T> r0 = this.a;
        if (r0 != null) goto L6;
        return 0;
    L6:
        return r0.size();
    }

    public T b(int r2) {
        return this.a.get(r2);
    }

    public int c() {
        return this.d;
    }

    public List<T> d() {
        return this.c;
    }

    public abstract View e(FlowLayout r1, int r2, T r3);

    public void f(int r1, View r2) {
        T r3 = this.a.get(r1);
        if (this.c.contains(r3) == true) goto L6;
        this.c.add(r3);
        return;
    }

    void g(InterfaceC1266a r1) {
        this.b = r1;
    }

    public void h(int r1, View r2) {
        T r3 = this.a.get(r1);
        this.c.remove(r3);
    }
}
