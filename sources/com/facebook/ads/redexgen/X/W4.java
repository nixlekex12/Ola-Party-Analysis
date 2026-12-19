package com.facebook.ads.redexgen.X;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import com.google.android.gms.location.LocationRequest;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class W4 implements InterfaceC3331Gu {
    public static byte[] A07;
    public static String[] A08;
    public long A00;
    public AssetFileDescriptor A01;
    public Uri A02;
    public FileInputStream A03;
    public boolean A04;
    public final ContentResolver A05;
    public final HG<? super W4> A06;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A07, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ LocationRequest.PRIORITY_LOW_POWER);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A07 = new byte[]{77, 97, 123, 98, 106, 46, 96, 97, 122, 46, 97, 126, 107, 96, 46, 104, 103, 98, 107, 46, 106, 107, 125, 109, 124, 103, 126, 122, 97, 124, 46, 104, 97, 124, 52, 46, 88};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 15 out of bounds for length 10
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // com.facebook.ads.redexgen.X.InterfaceC3331Gu
    public final long ADl(C3335Gy r9) throws C3327Gq {
        Uri r4 = r9.A04;     // Catch: IOException -> L25
        this.A02 = r4;     // Catch: IOException -> L25
        AssetFileDescriptor r0 = this.A05.openAssetFileDescriptor(r4, A00(36, 1, 66));     // Catch: IOException -> L25
        this.A01 = r0;     // Catch: IOException -> L25
        if (r0 == null) goto L24;
        this.A03 = new FileInputStream(this.A01.getFileDescriptor());     // Catch: IOException -> L25
        long r3 = this.A01.getStartOffset();     // Catch: IOException -> L25
        long r5 = this.A03.skip(r9.A03 + r3) - r3;     // Catch: IOException -> L25
        if (r5 != r9.A03) goto L22;
        long r6 = -1;
        if (r9.A02 == (-1)) goto L9;
        this.A00 = r9.A02;     // Catch: IOException -> L25
    L16:
        this.A04 = true;
        HG<? super W4> r1 = this.A06;
        if (r1 == null) goto L20;
        r1.ADP(this, r9);
    L20:
        return this.A00;
    L9:
        long r2 = this.A01.getLength();     // Catch: IOException -> L25
        if (r2 != (-1)) goto L15;
        FileChannel r7 = this.A03.getChannel();     // Catch: IOException -> L25
        long r8 = r7.size();     // Catch: IOException -> L25
        if (r8 != 0) goto L14;
    L13:
        this.A00 = r6;     // Catch: IOException -> L25
        goto L16
    L14:
        r6 = r8 - r7.position();     // Catch: IOException -> L25
        goto L13
    L15:
        this.A00 = r2 - r5;     // Catch: IOException -> L25
        goto L16
    L22:
        throw new EOFException();     // Catch: IOException -> L25
    L24:
        throw new FileNotFoundException(A00(0, 36, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY) + this.A02);     // Catch: IOException -> L25
    L25:
        e = move-exception;
        throw new C3327Gq(e);
    }

    static {
        A08 = new String[]{"LByWpbEPJA", "7zBd1gTQe", "KuygTrv8nulqhNSWOngA1uKtSEuZHgRN", "Njgdt1gsnhQwK4o", "BeNPg2roj36bAWsP0", "RQRmVWofVgKwOSOG8v2k1lAFTXU782LE", "P3wGsXlJvJ2cmEHDxz1oaqJg", "cQN91p4HTGgxD32"};
        A01();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.HG != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.ContentDataSource> */
    public W4(Context r2, HG<? super W4> r3) {
        this.A05 = r2.getContentResolver();
        this.A06 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3331Gu
    public final Uri A8E() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3331Gu
    public final void close() throws C3327Gq {
        this.A02 = null;
        FileInputStream r0 = this.A03;     // Catch: IOException -> L26 Throwable -> L29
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
        HG<? super W4> r2 = this.A06;
        if (r2 == null) goto L58;
        r2.ADO(this);
        return;
    L58:
        return;
    L57:
        return;
    L16:
        e = move-exception;
        throw new C3327Gq(e);     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        this.A01 = null;
        if (this.A04 == false) goto L25;
        this.A04 = false;
        HG<? super W4> r3 = this.A06;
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
        HG<? super W4> r5 = this.A06;
        if (r5 == null) goto L39;
        r5.ADO(this);
    L39:
        throw th;
    L43:
        th = move-exception;
        this.A01 = null;
        if (this.A04 == false) goto L49;
        this.A04 = false;
        HG<? super W4> r6 = this.A06;
        if (r6 == null) goto L49;
        r6.ADO(this);
    L49:
        throw th;
    L40:
        e = move-exception;
        throw new C3327Gq(e);     // Catch: Throwable -> L43
    L26:
        e = move-exception;
        throw new C3327Gq(e);     // Catch: Throwable -> L29
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3331Gu
    public final int read(byte[] r9, int r10, int r11) throws C3327Gq {
        if (r11 != 0) goto L5;
        return 0;
    L5:
        long r0 = this.A00;
        if (r0 != 0) goto L9;
        return -1;
    L9:
        if (r0 != (-1)) goto L44;
    L13:
        int r4 = this.A03.read(r9, r10, r11);     // Catch: IOException -> L41
        if (r4 != (-1)) goto L24;
        long r3 = this.A00;
        String[] r2 = A08;
        String r1 = r2[3];
        String r5 = r2[7];
        int r6 = r1.length();
        int bytesRead = r5.length();
        if (r6 != bytesRead) goto L18;
        A08[0] = "iixlGiSV2y9Sj4FhSzJ8n8KndyylS";
        if (r3 != (-1)) goto L23;
        return -1;
    L23:
        throw new C3327Gq(new EOFException());
    L18:
        throw new RuntimeException();
    L24:
        long r7 = this.A00;
        if (A08[0].length() == 5) goto L39;
        A08[0] = "YPxf1aEs9O2Lc7g4LGclNCu";
        if (r7 == (-1)) goto L29;
    L28:
        this.A00 = r7 - ((long) r4);
    L29:
        HG<? super W4> r8 = this.A06;
        if (A08[4].length() == 17) goto L35;
        A08[0] = "Oz3XLfSc2A979xkKdF0NMgeVRm8";
        if (r8 == null) goto L34;
    L33:
        r8.AB1(this, r4);
    L34:
        return r4;
    L35:
        String[] r12 = A08;
        r12[1] = "uqZ1tM2xm";
        r12[6] = "4bkl7P4p23vj4jNsoeIfag2n";
        if (r8 == null) goto L34;
    L39:
        if (r7 == (-1)) goto L29;
    L41:
        e = move-exception;
        throw new C3327Gq(e);
    L44:
        r11 = (int) Math.min(r0, r11);     // Catch: IOException -> L41
        goto L13
    }
}
