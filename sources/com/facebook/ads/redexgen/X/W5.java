package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class W5 implements InterfaceC3331Gu {
    public static byte[] A06;
    public static String[] A07;
    public long A00;
    public Uri A01;
    public InputStream A02;
    public boolean A03;
    public final AssetManager A04;
    public final HG<? super W5> A05;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A06, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r2 = A07;
        if (r2[6].length() != r2[7].length()) goto L6;
        A07[3] = "kcdTjQCUlglhSnU2yukjc";
        if (r7 >= r8) goto L11;
        r3[r7] = (byte) ((r3[r7] - r6) - 41);
        r7 = r7 + 1;
        goto L3
    L11:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A01() {
        A06 = new byte[]{100, 107, -99, -86, -96, -82, -85, -91, -96, -101, -99, -81, -81, -95, -80, 107};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 12 out of bounds for length 10
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // com.facebook.ads.redexgen.X.InterfaceC3331Gu
    public final long ADl(C3335Gy r9) throws C3324Gn {
        Uri r0 = r9.A04;     // Catch: IOException -> L23
        this.A01 = r0;     // Catch: IOException -> L23
        String r3 = r0.getPath();     // Catch: IOException -> L23
        if (r3.startsWith(A00(1, 15, 19)) == false) goto L11;
        r3 = r3.substring(15);     // Catch: IOException -> L23
    L5:
        InputStream r2 = this.A04.open(r3, 1);     // Catch: IOException -> L23
        this.A02 = r2;     // Catch: IOException -> L23
        if (r2.skip(r9.A03) < r9.A03) goto L22;
        if (r9.A02 == (-1)) goto L13;
        this.A00 = r9.A02;     // Catch: IOException -> L23
    L16:
        this.A03 = true;
        HG<? super W5> r1 = this.A05;
        if (r1 == null) goto L20;
        r1.ADP(this, r9);
    L20:
        return this.A00;
    L13:
        long r4 = this.A02.available();     // Catch: IOException -> L23
        this.A00 = r4;     // Catch: IOException -> L23
        if (r4 != 2147483647L) goto L16;
        this.A00 = -1;     // Catch: IOException -> L23
        goto L16
    L22:
        throw new EOFException();     // Catch: IOException -> L23
    L11:
        if (r3.startsWith(A00(0, 1, 12)) == false) goto L5;
        r3 = r3.substring(1);     // Catch: IOException -> L23
    L23:
        e = move-exception;
        throw new C3324Gn(e);
    }

    static {
        A07 = new String[]{"LZDHzUEPY8huLib8qPH1v7czaaxlCYVW", "Hfajs1uaSYD8XiY9EEWii1aSJKbCXH1k", "56ilEDtV1sbTjQDLh", "Yd2dmsZ5", "tr3yrs0rtPd5aa0L", "Zl3VJckSqinxve9JbD33GDfHo4YeuNba", "", ""};
        A01();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.HG != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.AssetDataSource> */
    public W5(Context r2, HG<? super W5> r3) {
        this.A04 = r2.getAssets();
        this.A05 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3331Gu
    public final Uri A8E() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3331Gu
    public final void close() throws C3324Gn {
        this.A01 = null;
        InputStream r0 = this.A02;     // Catch: IOException -> L12 Throwable -> L15
        if (r0 == null) goto L6;
        r0.close();     // Catch: IOException -> L12 Throwable -> L15
    L6:
        this.A02 = null;
        if (this.A03 == false) goto L24;
        this.A03 = false;
        HG<? super W5> r1 = this.A05;
        if (r1 == null) goto L25;
        r1.ADO(this);
        return;
    L25:
        return;
    L24:
        return;
    L15:
        th = move-exception;
        this.A02 = null;
        if (this.A03 == false) goto L21;
        this.A03 = false;
        HG<? super W5> r2 = this.A05;
        if (r2 == null) goto L21;
        r2.ADO(this);
    L21:
        throw th;
    L12:
        e = move-exception;
        throw new C3324Gn(e);     // Catch: Throwable -> L15
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3331Gu
    public final int read(byte[] r11, int r12, int r13) throws C3324Gn {
        if (r13 != 0) goto L5;
        return 0;
    L5:
        long r0 = this.A00;
        if (r0 != 0) goto L9;
        return -1;
    L9:
        if (r0 != (-1)) goto L34;
    L13:
        int r7 = this.A02.read(r11, r12, r13);     // Catch: IOException -> L31
        if (r7 == (-1)) goto L16;
        long r5 = this.A00;
        if (r5 == (-1)) goto L25;
        long r3 = r7;
        if (A07[3].length() == 13) goto L30;
        A07[4] = "Doxe12teItAf98KBLMhQOs4gzgBHzz";
        this.A00 = r5 - r3;
        goto L25
    L30:
        throw new RuntimeException();
    L25:
        HG<? super W5> r1 = this.A05;
        if (r1 == null) goto L28;
        r1.AB1(this, r7);
    L28:
        return r7;
    L16:
        if (this.A00 != (-1)) goto L19;
        return -1;
    L19:
        throw new C3324Gn(new EOFException());
    L31:
        e = move-exception;
        throw new C3324Gn(e);
    L34:
        r13 = (int) Math.min(r0, r13);     // Catch: IOException -> L31
        goto L13
    }
}
