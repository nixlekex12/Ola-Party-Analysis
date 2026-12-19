package com.xiaomi.push;

/* JADX INFO: loaded from: classes4.dex */
public final class ex extends ey {
    private int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private byte[] f600a;
    private int b;

    public ex() {
    }

    @Override // com.xiaomi.push.ey
    public int a() {
        return this.a;
    }

    @Override // com.xiaomi.push.ey
    public int a(byte[] r3, int r4, int r5) {
        int r0 = b();
        if (r5 <= r0) goto L5;
        r5 = r0;
    L5:
        if (r5 <= 0) goto L7;
        System.arraycopy(this.f600a, this.a, r3, r4, r5);
        a(r5);
    L7:
        return r5;
    }

    @Override // com.xiaomi.push.ey
    public void a(int r2) {
        this.a += r2;
    }

    public void a(byte[] r3) {
        b(r3, 0, r3.length);
    }

    @Override // com.xiaomi.push.ey
    /* JADX INFO: renamed from: a */
    public void mo578a(byte[] r1, int r2, int r3) {
        throw new UnsupportedOperationException("No writing allowed!");
    }

    @Override // com.xiaomi.push.ey
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public byte[] mo579a() {
        return this.f600a;
    }

    @Override // com.xiaomi.push.ey
    public int b() {
        return this.b - this.a;
    }

    public void b(byte[] r1, int r2, int r3) {
        this.f600a = r1;
        this.a = r2;
        this.b = r2 + r3;
    }
}
