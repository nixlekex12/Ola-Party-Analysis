package com.applovin.impl;

import android.net.Uri;
import com.facebook.ads.AdError;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes.dex */
public final class op extends z1 {
    private final int e;
    private final byte[] f;
    private final DatagramPacket g;
    private Uri h;
    private DatagramSocket i;
    private MulticastSocket j;
    private InetAddress k;
    private InetSocketAddress l;
    private boolean m;
    private int n;

    public static final class a extends h5 {
        public a(Throwable r1, int r2) {
            super(r1, r2);
        }
    }

    public op() {
        this(AdError.SERVER_ERROR_CODE);
    }

    public op(int r2) {
        this(r2, JosStatusCodes.RTN_CODE_COMMON_ERROR);
    }

    public op(int r3, int r4) {
        super(true);
        this.e = r4;
        byte[] r5 = new byte[r3];
        this.f = r5;
        this.g = new DatagramPacket(r5, 0, r3);
    }

    @Override // com.applovin.impl.e5
    public int a(byte[] r3, int r4, int r5) {
        if (r5 != 0) goto L6;
        return 0;
    L6:
        if (this.n == 0) goto L17;
    L15:
        int r0 = this.g.getLength();
        int r1 = this.n;
        int r6 = Math.min(r1, r5);
        System.arraycopy(this.f, r0 - r1, r3, r4, r6);
        this.n -= r6;
        return r6;
    L17:
        this.i.receive(this.g);     // Catch: IOException -> L9 SocketTimeoutException -> L12
        int r2 = this.g.getLength();
        this.n = r2;
        d(r2);
        goto L15
    L12:
        e = move-exception;
        throw new a(e, AdError.CACHE_ERROR_CODE);
    L9:
        e = move-exception;
        throw new a(e, AdError.INTERNAL_ERROR_CODE);
    }

    @Override // com.applovin.impl.g5
    public long a(j5 r4) {
        Uri r0 = r4.a;
        this.h = r0;
        String r1 = r0.getHost();
        int r2 = this.h.getPort();
        b(r4);
        this.k = InetAddress.getByName(r1);     // Catch: IOException -> L11 SecurityException -> L14
        this.l = new InetSocketAddress(this.k, r2);     // Catch: IOException -> L11 SecurityException -> L14
        if (this.k.isMulticastAddress() == false) goto L7;
        MulticastSocket r3 = new MulticastSocket(this.l);     // Catch: IOException -> L11 SecurityException -> L14
        this.j = r3;     // Catch: IOException -> L11 SecurityException -> L14
        r3.joinGroup(this.k);     // Catch: IOException -> L11 SecurityException -> L14
        DatagramSocket r5 = this.j;     // Catch: IOException -> L11 SecurityException -> L14
    L6:
        this.i = r5;     // Catch: IOException -> L11 SecurityException -> L14
        this.i.setSoTimeout(this.e);     // Catch: IOException -> L11 SecurityException -> L14
        this.m = true;
        c(r4);
        return -1;
    L7:
        r5 = new DatagramSocket(this.l);     // Catch: IOException -> L11 SecurityException -> L14
    L11:
        e = move-exception;
        throw new a(e, AdError.INTERNAL_ERROR_CODE);
    L14:
        e = move-exception;
        throw new a(e, AdError.INTERNAL_ERROR_2006);
    }

    @Override // com.applovin.impl.g5
    public Uri c() {
        return this.h;
    }

    @Override // com.applovin.impl.g5
    public void close() {
        this.h = null;
        MulticastSocket r1 = this.j;
        if (r1 != null) goto L14;
    L6:
        DatagramSocket r2 = this.i;
        if (r2 == null) goto L9;
        r2.close();
        this.i = null;
    L9:
        this.k = null;
        this.l = null;
        this.n = 0;
        if (this.m == false) goto L16;
        this.m = false;
        g();
        return;
    L16:
        return;
    L14:
        r1.leaveGroup(this.k);     // Catch: IOException -> L13
    L5:
        this.j = null;
        goto L6
    }
}
