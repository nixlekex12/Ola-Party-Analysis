package com.ycloud.audio;

/* JADX INFO: loaded from: classes4.dex */
public class FFmpegAudioFileReader extends e {
    private long h;
    byte[] i;
    int j;
    int k;

    public FFmpegAudioFileReader() {
    }

    private native long create(int r1, int r2);

    private native long currentPosition(long r1);

    private native void destroy(long r1);

    private native int getChannelCount(long r1);

    private native int getSampleRate(long r1);

    private native long lenInMS(long r1);

    private native void open(long r1, String r3);

    private native long readFrame(long r1, byte[] r3, int r4, int r5);

    private native void seek(long r1, long r3);

    @Override // com.ycloud.audio.e
    public void b() {
        super.b();
        destroy(this.h);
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
    public long g(String r6) {
        com.ycloud.toolbox.log.c.l("FFmpegAudioFileReader", " open audio path:" + r6);
        long r0 = create(this.a, this.b);
        this.h = r0;
        if (r0 != 0) goto L5;
        return 0;
    L5:
        open(r0, r6);
        if (this.a != 0) goto L9;
        this.a = getSampleRate(this.h);
    L9:
        if (this.b != 0) goto L11;
        this.b = getChannelCount(this.h);
    L11:
        this.j = 0;
        this.i = null;
        return lenInMS(this.h);
    }

    @Override // com.ycloud.audio.e
    protected int i(byte[] r12, int r13) {
        if (this.h != 0) goto L7;
        return -1;
    L7:
        if (this.i != null) goto L9;
        this.i = new byte[((this.a * this.b) * 2) / 10];
    L9:
        byte[] r0 = this.i;
        if (r0 == null) goto L20;
        int r4 = this.j;
        if (r4 <= 0) goto L20;
        if (r13 > r4) goto L16;
        r4 = r13;
    L16:
        System.arraycopy(r0, this.k, r12, 0, r4);
        this.j -= r4;
        r13 = r13 - r4;
        int r1 = r4 + 0;
        this.k += r4;
        if (r13 != 0) goto L19;
        return r1;
    L19:
        int r5 = r1;
    L21:
        if (r13 <= 0) goto L32;
        this.k = 0;
        long r6 = this.h;
        byte[] r8 = this.i;
        long r7 = readFrame(r6, r8, 0, r8.length);
        if (r7 <= 0) goto L32;
        int r9 = (int) r7;
        this.j = r9;
        if (r13 > r9) goto L29;
        r9 = r13;
    L29:
        System.arraycopy(this.i, this.k, r12, r1, r9);
        this.j -= r9;
        r13 = r13 - r9;
        r1 = r1 + r9;
        r5 = r5 + r9;
        this.k += r9;
        if (r13 != 0) goto L21;
        return r5;
    L32:
        return 0;
    L20:
        r1 = 0;
        r5 = 0;
        goto L21
    }

    @Override // com.ycloud.audio.e
    public void k(long r3) {
        super.k(r3);     // Catch: Exception -> L4
    L6:
        this.j = 0;
        this.k = 0;
        seek(this.h, r3);
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
        goto L6
    }
}
