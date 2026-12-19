package com.ycloud.audio;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes4.dex */
public class m extends e {
    private int h;
    private int i;
    private RandomAccessFile j;
    private long k;
    private long l;
    private int m;
    private int n;
    private long o;
    private int p;
    private boolean q;

    public m() {
    }

    private void m(byte[] r1, int r2, int r3) {
        this.m = r1[2];
        this.n = (int) o(r1, 4);
        this.i = r1[14];
    }

    private boolean n() throws IOException {
        byte[] r1 = new byte[8];
        this.q = false;
        if (this.j.read(r1, 0, 4) == 4) goto L6;
    L33:
        boolean r2 = false;
    L34:
        if (r2 == false) goto L46;
        int r3 = this.m;
        if (r3 <= 0) goto L46;
        int r4 = this.i;
        if (r4 != 16) goto L46;
        if (this.n <= 0) goto L46;
        if (this.k <= 0) goto L46;
        this.h = (r3 * r4) / 8;
        this.q = true;
        return true;
    L46:
        return false;
    L6:
        if (new String(r1, 0, 4).equals("RIFF") == false) goto L33;
        if (this.j.read(r1, 0, 4) != 4) goto L33;
        this.o = o(r1, 0);
        if (this.j.read(r1, 0, 4) != 4) goto L33;
        if (new String(r1, 0, 4).equals("WAVE") == false) goto L33;
    L18:
        if (this.j.read(r1, 0, 4) != 4) goto L33;
        String r5 = new String(r1, 0, 4);
        if (this.j.read(r1, 0, 4) != 4) goto L33;
        long r6 = o(r1, 0);
        if (r5.equals(RemoteMessageConst.DATA) == true) goto L25;
        if (r6 > this.l) goto L33;
        if (r5.equals("fmt ") == true) goto L31;
        this.j.skipBytes((int) r6);
        goto L18
    L31:
        int r7 = (int) r6;
        byte[] r8 = new byte[r7];
        if (this.j.read(r8) != r7) goto L33;
        m(r8, 0, r7);
        goto L18
    L25:
        this.k = r6;
        int r9 = (int) this.j.getFilePointer();
        this.p = r9;
        this.k = this.l - ((long) r9);
        r2 = true;
        goto L34
    }

    private static long o(byte[] r2, int r3) {
        return ((r2[r3 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | (((r2[r3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((r2[r3 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | ((r2[r3 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16));
    }

    @Override // com.ycloud.audio.e
    public void b() {
        super.b();
        RandomAccessFile r0 = this.j;     // Catch: IOException -> L7
        if (r0 == null) goto L12;
        r0.close();     // Catch: IOException -> L7
        return;
    L12:
        return;
    L7:
        e = move-exception;
        e.printStackTrace();
    }

    @Override // com.ycloud.audio.e
    public int c() {
        return this.m;
    }

    @Override // com.ycloud.audio.e
    public int d() {
        return this.n;
    }

    @Override // com.ycloud.audio.e
    public long g(String r7) {
        RandomAccessFile r2 = new RandomAccessFile(r7, "r");     // Catch: Exception -> L8
        this.j = r2;     // Catch: Exception -> L8
        this.l = r2.length();     // Catch: Exception -> L8
        if (n() == false) goto L7;
        return (this.k * 1000) / ((long) ((this.n * this.m) * 2));
    L7:
        return 0;
    L8:
        e = move-exception;
        com.ycloud.toolbox.log.c.d("WavFileReader", e.toString());
        return 0;
    }

    @Override // com.ycloud.audio.e
    protected int i(byte[] r4, int r5) {
        if (this.q == true) goto L14;
        return -1;
    L14:
        return this.j.read(r4, 0, r5);
    L11:
        e = move-exception;
        e.printStackTrace();
        return -1;
    }

    @Override // com.ycloud.audio.e
    public void k(long r5) {
        super.k(r5);     // Catch: Exception -> L4
    L6:
        long r0 = (((long) ((this.n * this.m) * 2)) * r5) / 1000;
        int r6 = this.h;
        long r1 = ((r0 / ((long) r6)) * ((long) r6)) + ((long) this.p);
        if (r1 <= this.l) goto L16;
        return;
    L16:
        RandomAccessFile r7 = this.j;     // Catch: IOException -> L13
        if (r7 == null) goto L20;
        r7.seek(r1);     // Catch: IOException -> L13
        return;
    L20:
        return;
    L13:
        e = move-exception;
        e.printStackTrace();
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
        goto L6
    }
}
