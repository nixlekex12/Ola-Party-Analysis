package com.android.volley;

/* JADX INFO: loaded from: classes.dex */
public class c implements k {
    private int a;
    private int b;
    private final int c;
    private final float d;

    public c() {
        this(2500, 1, 1.0f);
    }

    public c(int r1, int r2, float r3) {
        this.a = r1;
        this.c = r2;
        this.d = r3;
    }

    @Override // com.android.volley.k
    public int a() {
        return this.b;
    }

    @Override // com.android.volley.k
    public int b() {
        return this.a;
    }

    @Override // com.android.volley.k
    public void c(VolleyError r4) throws VolleyError {
        this.b++;
        int r0 = this.a;
        this.a = r0 + ((int) (r0 * this.d));
        if (d() == false) goto L5;
        return;
    L5:
        throw r4;
    }

    protected boolean d() {
        if (this.b > this.c) goto L5;
        return true;
    L5:
        return false;
    }
}
