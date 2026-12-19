package com.yy.weight.reddot;

/* JADX INFO: loaded from: classes10.dex */
public class d implements a {
    private boolean a;
    private b b;

    public d() {
    }

    public static d b(boolean r1) {
        d r0 = new d();
        r0.setVisible(r1);
        return r0;
    }

    @Override // com.yy.weight.reddot.a
    public void a(b r2) {
        this.b = r2;
        if (r2 == null) goto L6;
        r2.c(isVisible());
        return;
    }

    @Override // com.yy.weight.reddot.a
    public boolean isVisible() {
        return this.a;
    }

    @Override // com.yy.weight.reddot.a
    public void setVisible(boolean r2) {
        this.a = r2;
        b r0 = this.b;
        if (r0 == null) goto L6;
        r0.c(r2);
        return;
    }

    public String toString() {
        return "RedDot{isVisible=" + this.a + ", mListener=" + this.b + '}';
    }
}
