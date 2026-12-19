package com.ycloud.audio;

import android.text.TextUtils;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public class l extends e {
    e h;
    n i;
    boolean j;
    boolean k;
    String l;
    String m;
    long n;
    private boolean o;

    public l(boolean r1) {
        this.o = r1;
    }

    private boolean n(String r7) {
        if (TextUtils.isEmpty(r7) == false) goto L5;
    L18:
        return false;
    L5:
        if (new File(r7).exists() == false) goto L18;
        m r0 = new m();
        long r4 = r0.g(r7);     // Catch: Exception -> L9
    L12:
        if (r4 != 0) goto L14;
        r0.b();
        goto L18
    L14:
        e r8 = this.h;
        if (r8 == null) goto L18;
        r8.b();
        this.k = true;
        this.j = false;
        this.h = r0;
        return true;
    L9:
        e = move-exception;
        e.printStackTrace();
        r4 = 0;
        goto L12
    }

    private void o(byte[] r5, int r6) {
        if (r6 <= 0) goto L10;
        if (this.j == false) goto L18;
        n r1 = this.i;
        if (r1 == null) goto L19;
        r1.f(r5, 0, r6);
        return;
    L19:
        return;
    L18:
        return;
    L10:
        if (this.j == false) goto L21;
        n r7 = this.i;
        if (r7 == null) goto L22;
        long r8 = r7.e();
        long r9 = Math.abs(this.n - r8);
        this.j = false;
        n r10 = this.i;
        if (r9 >= 500) goto L16;
        r10.a();
        this.i = null;
        c.d().a(this.m);
        n(this.l);
        return;
    L16:
        r10.d();
        return;
    L22:
        return;
    }

    @Override // com.ycloud.audio.e
    public void b() {
        super.b();
        e r0 = this.h;
        if (r0 == null) goto L5;
        r0.b();
        this.h = null;
    L5:
        n r1 = this.i;
        if (r1 == null) goto L9;
        r1.a();
        this.i = null;
    L9:
        if (this.m == null) goto L12;
        new File(this.m).delete();
        return;
    }

    @Override // com.ycloud.audio.e
    public int c() {
        e r0 = this.h;
        if (r0 == null) goto L12;
        return r0.c();
    L6:
        e = move-exception;
        e.printStackTrace();
        return 0;
    L12:
        return 0;
    }

    @Override // com.ycloud.audio.e
    public int d() {
        e r0 = this.h;
        if (r0 == null) goto L12;
        r0.d();     // Catch: Exception -> L6
        return 0;
    L6:
        e = move-exception;
        e.printStackTrace();
        return 0;
    L12:
        return 0;
    }

    @Override // com.ycloud.audio.e
    public long g(String r10) {
        String r0 = c.d().b(r10, f(), e());
        this.l = r0;
        if (r0 != null) goto L6;
        return 0;
    L6:
        if (this.o == true) goto L25;
        m();
    L25:
    L21:
        e = move-exception;
        e.printStackTrace();
    L24:
        return this.n;
    L10:
        if (new File(this.l).exists() == true) goto L13;
        j r1 = new j();     // Catch: Exception -> L21
        this.h = r1;     // Catch: Exception -> L21
        r1.l(f(), e());     // Catch: Exception -> L21
        this.n = this.h.g(r10);     // Catch: Exception -> L21
        this.m = c.d().c(r10, f(), e());     // Catch: Exception -> L21
        n r2 = new n();     // Catch: Exception -> L21
        this.i = r2;     // Catch: Exception -> L21
        r2.c(this.m, this.h.f(), this.h.e());     // Catch: Exception -> L21
        this.j = true;     // Catch: Exception -> L21
        this.k = false;     // Catch: Exception -> L21
        String r11 = " use orig file " + r10;     // Catch: Exception -> L21
    L12:
        com.ycloud.toolbox.log.c.l("FingerMagicAudioFileReader", r11);     // Catch: Exception -> L21
        if (this.n > 0) goto L24;
        b();     // Catch: Exception -> L21
        goto L24
    L13:
        m r3 = new m();     // Catch: Exception -> L21
        this.h = r3;     // Catch: Exception -> L21
        r3.l(f(), e());     // Catch: Exception -> L21
        long r6 = this.h.g(this.l);     // Catch: Exception -> L21
        this.n = r6;     // Catch: Exception -> L21
        if (r6 != 0) goto L16;
        this.h.b();     // Catch: Exception -> L21
        this.h = null;     // Catch: Exception -> L21
        j r4 = new j();     // Catch: Exception -> L21
        this.h = r4;     // Catch: Exception -> L21
        r4.l(f(), e());     // Catch: Exception -> L21
        this.n = this.h.g(r10);     // Catch: Exception -> L21
    L16:
        this.j = false;     // Catch: Exception -> L21
        this.k = true;     // Catch: Exception -> L21
        r11 = " use cache file " + this.l;     // Catch: Exception -> L21
        goto L12
    }

    @Override // com.ycloud.audio.e
    protected int i(byte[] r3, int r4) {
        e r0 = this.h;
        int r1 = -1;
        if (r0 != null) goto L12;
    L11:
        return r1;
    L12:
        r1 = r0.h(r3, r4);     // Catch: Exception -> L6
    L9:
        if (this.j == false) goto L11;
        o(r3, r1);
    L6:
        e = move-exception;
        e.printStackTrace();
        goto L9
    }

    @Override // com.ycloud.audio.e
    protected void k(long r4) {
        super.k(r4);     // Catch: Exception -> L4
    L6:
        e r0 = this.h;
        if (r0 == null) goto L10;
        r0.j(r4);
    L10:
        if (r4 == 0) goto L12;
        this.j = false;
        return;
    L12:
        if (this.k == false) goto L14;
        return;
    L14:
        if (n(this.l) == true) goto L23;
        this.j = true;
        n r5 = this.i;
        if (r5 == null) goto L24;
        r5.d();
        return;
    L24:
        return;
    L23:
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
        goto L6
    }

    public void m() {
        if (this.l == null) goto L10;
        new File(this.l).delete();     // Catch: Exception -> L6
        return;
    L6:
        com.ycloud.toolbox.log.c.e("FingerMagicAudioFileReader", "delete file error");
        return;
    }
}
