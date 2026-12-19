package com.ycloud.audio;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes4.dex */
public class d extends f {
    private boolean c;
    private long d;
    private long e;
    private e f;
    private String g;
    private RandomAccessFile h;
    private boolean i;
    private boolean j;
    private boolean k;
    private long l;
    private long m;
    private long n;
    private long o;
    private boolean p;
    private boolean q;

    public d(int r1) {
        super(r1);
    }

    private void l() {
        com.ycloud.toolbox.log.c.l("AudioFilePlayer", "finishCache");
        this.k = true;
        this.i = false;
        long r0 = this.n - this.l;
        this.l = 0;
        this.n = r0 + 0;
        this.m = 0;
        this.h.seek(0);     // Catch: IOException -> L5
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
    }

    private int n(byte[] r7, int r8) {
        int r1 = 0;
        if (this.k == true) goto L41;
        int r9 = this.f.h(r7, r8);     // Catch: Exception -> L10
    L13:
        if (this.m < this.n) goto L15;
        r9 = -1;
    L15:
        if (r9 <= 0) goto L27;
        if (this.j == true) goto L19;
    L33:
        r1 = r9;
    L34:
        if (r1 <= 0) goto L36;
        this.m += (long) ((r1 * 1000) / 176400);
    L36:
        return r1;
    L19:
        if (this.k == true) goto L33;
        if (this.i == false) goto L33;
        this.h.write(r7, 0, r9);     // Catch: IOException -> L24
    L24:
        e = move-exception;
        e.printStackTrace();
        goto L33
    L27:
        if (this.j == false) goto L33;
        if (this.k == true) goto L33;
        if (this.i == false) goto L33;
        l();
    L10:
        e = move-exception;
        e.printStackTrace();
        r9 = 0;
        goto L13
    L41:
        r1 = this.h.read(r7, 0, r8);     // Catch: IOException -> L6
    L6:
        e = move-exception;
        e.printStackTrace();
        goto L34
    }

    private void o(long r6) {
        if (r6 != this.m) goto L5;
        return;
    L5:
        com.ycloud.toolbox.log.c.k("AudioFilePlayer", "seek %d >> %d", new Object[]{Long.valueOf(r6), Long.valueOf(this.m)});
        if (this.k == false) goto L13;
        long r2 = 4;
        this.h.seek((((176400 * r6) / 1000) / r2) * r2);     // Catch: IOException -> L10
    L12:
        this.m = r6;
        return;
    L10:
        e = move-exception;
        e.printStackTrace();
        goto L12
    L13:
        long r0 = this.l + r6;
        this.f.j(r0);
        this.m = r0;
        if (this.j == true) goto L16;
        return;
    L16:
        if (r6 == 0) goto L19;
        this.i = false;
        return;
    L19:
        if (this.k == true) goto L33;
        this.i = true;
        this.h.setLength(0);     // Catch: IOException -> L23
        return;
    L23:
        e = move-exception;
        e.printStackTrace();
        return;
    }

    @Override // com.ycloud.audio.f
    public boolean e(long r4) {
        if (r4 < this.e) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.ycloud.audio.f
    public int f(byte[] r5, int r6, long r7) {
        boolean r0 = this.c;
        if (r0 == false) goto L5;
        return 0;
    L5:
        if (r0 == false) goto L7;
        return 0;
    L7:
        if (r7 >= this.d) goto L9;
        return 0;
    L9:
        if (r7 >= this.e) goto L19;
        int r1 = n(r5, r6);
        if (r1 <= 0) goto L13;
        return r1;
    L13:
        if (this.p == false) goto L15;
        o(0);
        return n(r5, r6);
    L15:
        k(r7);
        return r1;
    L19:
        return 0;
    }

    @Override // com.ycloud.audio.f
    public void g() {
        this.f.b();
        if (this.j == false) goto L11;
        this.h.close();     // Catch: IOException -> L6
        new File(this.g).delete();     // Catch: IOException -> L6
        return;
    L6:
        e = move-exception;
        e.printStackTrace();
        return;
    }

    @Override // com.ycloud.audio.f
    public void h(long r8) {
        if (r8 >= this.d) goto L5;
        o(0);
    L5:
        long r0 = this.d;
        if (r8 >= r0) goto L8;
        return;
    L8:
        if (r8 >= this.e) goto L15;
        long r9 = r8 - r0;
        long r1 = this.o;
        if (r1 <= 0) goto L12;
        r9 = r9 % r1;
    L12:
        o(r9);
        return;
    }

    @Override // com.ycloud.audio.f
    public void k(long r4) {
        if (this.q == true) goto L13;
        this.e = r4;
        this.q = true;
        if (Math.abs(r4 - this.m) > 200) goto L13;
        if (this.j == false) goto L13;
        if (this.k == true) goto L13;
        if (this.i == false) goto L13;
        l();
    L13:
        com.ycloud.toolbox.log.c.l("AudioFilePlayer", "stop + mStopPlayPositionInMS " + this.e);
    }

    public void m(String r7, long r8, long r10, boolean r12) {
        com.ycloud.toolbox.log.c.k("AudioFilePlayer", "audio prepare path %s", new Object[]{r7});
        this.l = r8;
        this.n = r10;
        this.p = r12;
        this.c = false;
        if (r7.substring(r7.lastIndexOf(".") + 1).equals("wav") == false) goto L5;
        this.f = new m();
        this.j = false;
    L6:
        this.f.l(44100, 2);
        this.o = this.f.g(r7);     // Catch: Exception -> L9
    L11:
        long r9 = this.l;
        if (r9 >= 0) goto L14;
    L15:
        this.l = 0;
    L16:
        long r11 = this.n;
        if (r11 > 0) goto L19;
    L20:
        this.n = this.o;
    L21:
        long r13 = this.n;
        if (r13 == 0) goto L24;
        this.o = r13 - this.l;
    L24:
        long r14 = this.l;
        this.m = r14;
        if (r14 == 0) goto L28;
        this.f.j(r14);
    L28:
        if (this.j == false) goto L34;
        this.i = true;
        this.k = false;
        this.g = c.d().c(r7, 0, 0);
        this.h = new RandomAccessFile(this.g, "rw");     // Catch: Exception -> L32
    L32:
        e = move-exception;
        this.j = false;
        e.printStackTrace();
    L34:
        com.ycloud.toolbox.log.c.k("AudioFilePlayer", "prepare %d", new Object[]{Long.valueOf(this.o)});
        return;
    L19:
        if (r11 < this.o) goto L21;
    L14:
        if (r9 < this.o) goto L16;
    L9:
        e = move-exception;
        e.printStackTrace();
        goto L11
    L5:
        this.f = new j();
        this.j = true;
        goto L6
    }

    public void p(long r4) {
        this.i = true;
        this.d = r4;
        this.e = r4 + 600000;
        long r5 = this.l;
        this.m = r5;
        if (r5 == 0) goto L6;
        this.f.j(r5);
        return;
    }
}
