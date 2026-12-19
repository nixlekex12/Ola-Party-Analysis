package com.ycloud.audio;

/* JADX INFO: loaded from: classes4.dex */
public class k extends f {
    private long c;
    private long d;
    private boolean e;

    public k(int r3) {
        super(r3);
        this.d = 60000;
    }

    @Override // com.ycloud.audio.f
    public boolean d(long r4) {
        if (Float.compare(this.a, 0.0f) != 0) goto L5;
        return false;
    L5:
        if (r4 >= this.c) goto L7;
        return false;
    L7:
        if (r4 >= this.d) goto L13;
        return true;
    L13:
        return false;
    }

    @Override // com.ycloud.audio.f
    public boolean e(long r1) {
        return true;
    }

    @Override // com.ycloud.audio.f
    public int f(byte[] r1, int r2, long r3) {
        return 0;
    }

    @Override // com.ycloud.audio.f
    public void g() {
    }

    @Override // com.ycloud.audio.f
    public void h(long r1) {
    }

    @Override // com.ycloud.audio.f
    public void k(long r2) {
        if (this.e == true) goto L6;
        this.d = r2;
        this.e = true;
        return;
    }

    public void l(long r1) {
        this.c = r1;
        this.e = false;
    }
}
