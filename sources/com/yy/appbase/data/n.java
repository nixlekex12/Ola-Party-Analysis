package com.yy.appbase.data;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class n<T> {
    private int a;
    private List<T> b;
    private boolean c;
    private int d;

    public n() {
    }

    public List<T> a() {
        return this.b;
    }

    public int b() {
        return this.a;
    }

    public int c() {
        return this.d;
    }

    public boolean d() {
        if (this.a != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean e() {
        return this.c;
    }

    public void f(List<T> r1) {
        this.b = r1;
    }

    public void g(boolean r1) {
        this.c = r1;
    }

    public void h(int r1) {
        this.a = r1;
    }

    public void i(int r1) {
        this.d = r1;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("PageData {pageIndex=");
        r0.append(this.a);
        r0.append(",hasNextPage=");
        r0.append(this.c);
        r0.append(",total=");
        r0.append(this.d);
        r0.append(",data ");
        List<T> r1 = this.b;
        if (r1 != null) goto L5;
        String r2 = "null";
    L6:
        r0.append(r2);
        r0.append("}");
        return r0.toString();
    L5:
        r2 = String.format("size=%d", new Object[]{Integer.valueOf(r1.size())});
        goto L6
    }
}
