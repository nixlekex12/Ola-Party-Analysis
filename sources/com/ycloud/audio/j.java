package com.ycloud.audio;

import android.annotation.TargetApi;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(16)
public class j extends e {
    private e h;
    private String i;
    private long j;

    public j() {
        this.h = new FFmpegAudioFileReader();
    }

    private long m() {
        this.h.b();
        FFmpegAudioFileReader r0 = new FFmpegAudioFileReader();
        this.h = r0;
        r0.l(this.a, this.b);
        com.ycloud.toolbox.log.c.l("EncodedAudioFileReader", " switch reader: " + this.j);
        long r2 = this.h.g(this.i);     // Catch: Exception -> L13
    L11:
        e = e;
    L15:
        e.printStackTrace();
    L16:
        long r4 = this.j;
        if (r4 == 0) goto L19;
        this.h.j(r4);
    L19:
        return r2;
    L5:
        if (this.a != 0) goto L8;
        this.a = this.h.d();     // Catch: Exception -> L11
    L8:
        if (this.b != 0) goto L16;
        this.b = this.h.c();     // Catch: Exception -> L11
    L13:
        e = e;
        r2 = 0;
        goto L15
    }

    @Override // com.ycloud.audio.e
    public void b() {
        super.b();
        this.h.b();
        this.h = null;
    }

    @Override // com.ycloud.audio.e
    public int c() {
        return this.b;
    }

    @Override // com.ycloud.audio.e
    public int d() {
        return this.a;
    }

    @Override // com.ycloud.audio.e
    public long g(String r4) {
        this.i = r4;
        this.j = 0;
        this.h.l(this.a, this.b);     // Catch: Exception -> L10
        long r0 = this.h.g(r4);     // Catch: Exception -> L10
        if (this.a != 0) goto L7;
        this.a = this.h.d();     // Catch: Exception -> L10
    L7:
        if (this.b != 0) goto L9;
        this.b = this.h.c();     // Catch: Exception -> L10
    L9:
        return r0;
    L10:
        e = move-exception;
        com.ycloud.toolbox.log.c.d("EncodedAudioFileReader", " open: " + e.toString());
        return m();
    }

    @Override // com.ycloud.audio.e
    protected int i(byte[] r6, int r7) {
        int r0 = this.h.h(r6, r7);     // Catch: Exception -> L6
        if (r0 <= 0) goto L5;
        this.j += (r0 * 1000) / ((f() * e()) * 2);     // Catch: Exception -> L6
    L5:
        return r0;
    L6:
        e = move-exception;
        com.ycloud.toolbox.log.c.d("EncodedAudioFileReader", " read_inner" + e.toString());
        m();
        return i(r6, r7);
    }

    @Override // com.ycloud.audio.e
    protected void k(long r2) {
        this.j = r2;
        super.k(r2);     // Catch: Exception -> L5
        this.h.j(r2);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
        m();
        this.h.j(r2);     // Catch: Exception -> L9
        return;
    L9:
        e = move-exception;
        e.printStackTrace();
    }
}
