package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.location.LocationRequest;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3706Vo implements InterfaceC3331Gu {
    public static byte[] A07;
    public static String[] A08;
    public long A00;
    public AssetFileDescriptor A01;
    public Uri A02;
    public InputStream A03;
    public boolean A04;
    public final Resources A05;
    public final HG<? super C3706Vo> A06;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A07, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 71);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A07 = new byte[]{-9, 10, 24, 20, 26, 23, 8, 10, -59, 14, 9, 10, 19, 25, 14, 11, 14, 10, 23, -59, 18, 26, 24, 25, -59, 7, 10, -59, 6, 19, -59, 14, 19, 25, 10, 12, 10, 23, -45, 5, 2, -7, -48, 29, 37, 35, 36, -48, 37, 35, 21, -48, 35, 19, 24, 21, 29, 21, -48, 34, 17, 39, 34, 21, 35, 31, 37, 34, 19, 21, 36, 19, 41, 36, 23, 37, 33, 39, 36, 21, 23};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 9 out of bounds for length 8
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // com.facebook.ads.redexgen.X.InterfaceC3331Gu
    public final long ADl(C3335Gy r7) throws HF {
        Uri r3 = r7.A04;     // Catch: IOException -> L25
        this.A02 = r3;     // Catch: IOException -> L25
        if (TextUtils.equals(A00(70, 11, 107), r3.getScheme()) == false) goto L24;
        int r1 = Integer.parseInt(this.A02.getLastPathSegment());     // Catch: NumberFormatException -> L21 IOException -> L25
        this.A01 = this.A05.openRawResourceFd(r1);     // Catch: IOException -> L25
        FileInputStream r0 = new FileInputStream(this.A01.getFileDescriptor());     // Catch: IOException -> L25
        this.A03 = r0;     // Catch: IOException -> L25
        r0.skip(this.A01.getStartOffset());     // Catch: IOException -> L25
        if (this.A03.skip(r7.A03) < r7.A03) goto L20;
        long r4 = -1;
        if (r7.A02 == (-1)) goto L10;
        this.A00 = r7.A02;     // Catch: IOException -> L25
    L14:
        this.A04 = true;
        HG<? super C3706Vo> r2 = this.A06;
        if (r2 == null) goto L18;
        r2.ADP(this, r7);
    L18:
        return this.A00;
    L10:
        long r5 = this.A01.getLength();     // Catch: IOException -> L25
        if (r5 != (-1)) goto L13;
    L12:
        this.A00 = r4;     // Catch: IOException -> L25
        goto L14
    L13:
        r4 = r5 - r7.A03;     // Catch: IOException -> L25
        goto L12
    L20:
        throw new EOFException();     // Catch: IOException -> L25
    L22:
        throw new HF(A00(0, 39, 94));     // Catch: IOException -> L25
    L24:
        throw new HF(A00(39, 31, LocationRequest.PRIORITY_NO_POWER));     // Catch: IOException -> L25
    L25:
        e = move-exception;
        throw new HF(e);
    }

    static {
        A08 = new String[]{"CpiOlZ", "ukFexlYSIMwQqH0UvFPWGqG0YthdqpHq", "2yw2Gs2GC2jxZI0Hgcr1UjVZgWf7BNvx", "7SwPVGS0jIrCQlvIcpAA6U9bhm4jPR5r", "7pQ8HXcSNS6Xqd33VYljkiTEbCcLAkDq", "kKrkJSZnynA87WgMdnYScFfJH7qszUrQ", "lo5", "kH5jcAc5XMYXCXQVRoC"};
        A01();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.HG != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.RawResourceDataSource> */
    public C3706Vo(Context r2, HG<? super C3706Vo> r3) {
        this.A05 = r2.getResources();
        this.A06 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3331Gu
    public final Uri A8E() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3331Gu
    public final void close() throws HF {
        this.A02 = null;
        InputStream r0 = this.A03;     // Catch: IOException -> L26 Throwable -> L29
        if (r0 == null) goto L6;
        r0.close();     // Catch: IOException -> L26 Throwable -> L29
    L6:
        this.A03 = null;
        AssetFileDescriptor r1 = this.A01;     // Catch: IOException -> L16 Throwable -> L19
        if (r1 == null) goto L10;
        r1.close();     // Catch: IOException -> L16 Throwable -> L19
    L10:
        this.A01 = null;
        if (this.A04 == false) goto L57;
        this.A04 = false;
        HG<? super C3706Vo> r2 = this.A06;
        if (r2 == null) goto L58;
        r2.ADO(this);
        return;
    L58:
        return;
    L57:
        return;
    L16:
        e = move-exception;
        throw new HF(e);     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        this.A01 = null;
        if (this.A04 == false) goto L25;
        this.A04 = false;
        HG<? super C3706Vo> r3 = this.A06;
        if (r3 == null) goto L25;
        r3.ADO(this);
    L25:
        throw th;
    L29:
        th = move-exception;
        this.A03 = null;
        AssetFileDescriptor r4 = this.A01;     // Catch: IOException -> L40 Throwable -> L43
        if (r4 == null) goto L34;
        r4.close();     // Catch: IOException -> L40 Throwable -> L43
    L34:
        this.A01 = null;
        if (this.A04 == false) goto L39;
        this.A04 = false;
        HG<? super C3706Vo> r5 = this.A06;
        if (r5 == null) goto L39;
        r5.ADO(this);
    L39:
        throw th;
    L43:
        th = move-exception;
        this.A01 = null;
        if (this.A04 == false) goto L49;
        this.A04 = false;
        HG<? super C3706Vo> r6 = this.A06;
        if (r6 == null) goto L49;
        r6.ADO(this);
    L49:
        throw th;
    L40:
        e = move-exception;
        throw new HF(e);     // Catch: Throwable -> L43
    L26:
        e = move-exception;
        throw new HF(e);     // Catch: Throwable -> L29
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3331Gu
    public final int read(byte[] r9, int r10, int r11) throws HF {
        if (r11 != 0) goto L5;
        return 0;
    L5:
        long r0 = this.A00;
        if (A08[3].charAt(24) == 'w') goto L33;
        A08[0] = "oumASG";
        if (r0 != 0) goto L11;
        return -1;
    L11:
        if (r0 != (-1)) goto L34;
    L15:
        int r5 = this.A03.read(r9, r10, r11);     // Catch: IOException -> L29
        if (r5 == (-1)) goto L18;
        long r2 = this.A00;
        if (r2 == (-1)) goto L25;
        this.A00 = r2 - ((long) r5);
    L25:
        HG<? super C3706Vo> r1 = this.A06;
        if (r1 == null) goto L28;
        r1.AB1(this, r5);
    L28:
        return r5;
    L18:
        if (this.A00 != (-1)) goto L21;
        return -1;
    L21:
        throw new HF(new EOFException());
    L29:
        e = move-exception;
        throw new HF(e);
    L34:
        r11 = (int) Math.min(r0, r11);     // Catch: IOException -> L29
        goto L15
    L33:
        throw new RuntimeException();
    }
}
