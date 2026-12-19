package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3702Vk implements InterfaceC3331Gu {
    public static byte[] A0L;
    public static String[] A0M;
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public Uri A05;
    public Uri A06;
    public InterfaceC3331Gu A07;
    public HO A08;
    public String A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public final InterfaceC3331Gu A0D;
    public final InterfaceC3331Gu A0E;
    public final InterfaceC3331Gu A0F;
    public final HK A0G;
    public final HM A0H;
    public final boolean A0I;
    public final boolean A0J;
    public final boolean A0K;

    public static String A02(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0L, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 35);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A06() {
        A0L = new byte[]{-92, -93, 120, -106, -104, -99, -102, -103, 119, -82, -87, -102, -88, -121, -102, -106, -103};
    }

    static {
        A0M = new String[]{"BZiYu5nwNf87X3b9kN", "UgTeeMN2jxyMd9Kylf", "PJ", "CPqLt3pCFfCSwfi", "XN4Dvc1", "tWEaaCCiJhgiXtacO5se5vgeqa", "S002dfR", "J7ycXdK5d"};
        A06();
    }

    public C3702Vk(HK r3, InterfaceC3331Gu r4, InterfaceC3331Gu r5, InterfaceC3329Gs r6, int r7, HM r8) {
        this.A0G = r3;
        this.A0D = r5;
        boolean r1 = false;
        if ((r7 & 1) == 0) goto L18;
        boolean r0 = true;
    L5:
        this.A0I = r0;
        if ((r7 & 2) == 0) goto L17;
        boolean r2 = true;
    L8:
        this.A0K = r2;
        if ((r7 & 4) == 0) goto L11;
        r1 = true;
    L11:
        this.A0J = r1;
        this.A0F = r4;
        if (r6 == null) goto L16;
        this.A0E = new C3705Vn(r4, r6);
    L14:
        this.A0H = r8;
        return;
    L16:
        this.A0E = null;
        goto L14
    L17:
        r2 = false;
        goto L8
    L18:
        r0 = false;
        goto L5
    }

    private int A00(C3335Gy r6) {
        if (this.A0K == false) goto L17;
        boolean r3 = this.A0C;
        String[] r2 = A0M;
        String r1 = r2[3];
        String r0 = r2[6];
        if (r1.length() == r0.length()) goto L15;
        String[] r4 = A0M;
        r4[3] = "r97zDVaaptRGknr";
        r4[6] = "AimjfMN";
        if (r3 == false) goto L17;
        if (A0M[7].length() == 14) goto L12;
        A0M[7] = "lgdHkpCnxjAeRqVRog4eGXXV3TVVS";
        return 0;
    L12:
        A0M[4] = "GvTYan8nqvP";
        return 0;
    L15:
        throw new RuntimeException();
    L17:
        if (this.A0J == true) goto L19;
        return -1;
    L19:
        if (r6.A02 != (-1)) goto L24;
        return 1;
    L24:
        return -1;
    }

    public static Uri A01(HK r0, String r1, Uri r2) {
        HU contentMetadata = r0.A6X(r1);
        Uri r3 = HV.A01(contentMetadata);
        if (r3 != null) goto L6;
        return r2;
    L6:
        return r3;
    }

    private void A03() throws IOException {
        InterfaceC3331Gu r1 = this.A07;
        if (r1 != null) goto L20;
        return;
    L20:
        r1.close();     // Catch: Throwable -> L15
        this.A07 = null;
        this.A0A = false;
        HO r4 = this.A08;
        if (A0M[5].length() != 26) goto L10;
        String[] r2 = A0M;
        r2[3] = "f78PdfdQFRIsoy9";
        r2[6] = "Xl8bArW";
        if (r4 == null) goto L22;
        this.A0G.AEZ(r4);
        this.A08 = null;
        return;
    L22:
        return;
    L10:
        throw new RuntimeException();
    L15:
        th = move-exception;
        this.A07 = null;
        this.A0A = false;
        HO r3 = this.A08;
        if (r3 == null) goto L19;
        this.A0G.AEZ(r3);
        this.A08 = null;
    L19:
        throw th;
    }

    private void A04() {
        if (0 != 0) goto L5;
        return;
    L5:
        if (this.A04 <= 0) goto L9;
        this.A0G.A6F();
        throw new NullPointerException(A02(0, 17, 18));
    }

    private void A05() throws IOException {
        this.A01 = 0;
        if (A0C() == false) goto L6;
        this.A0G.AFx(this.A09, this.A03);
        return;
    }

    private void A07(IOException r2) {
        if (A0A() == false) goto L5;
    L6:
        this.A0C = true;
        return;
    L5:
        if ((r2 instanceof HI) == true) goto L6;
    }

    private void A08(boolean r22) throws IOException {
        if (this.A0B == false) goto L36;
        HO r1 = null;
    L6:
        if (r1 != null) goto L20;
        InterfaceC3331Gu nextDataSource = this.A0F;
        C3335Gy r11 = new C3335Gy(this.A06, this.A03, this.A01, this.A09, this.A00);
    L9:
        if (this.A0B == false) goto L11;
    L18:
        long r2 = Long.MAX_VALUE;
    L13:
        this.A02 = r2;
        if (r22 == false) goto L45;
        AbstractC3336Ha.A04(A09());
        if (nextDataSource != this.A0F) goto L77;
        return;
    L77:
        A03();     // Catch: Throwable -> L40
    L40:
        th = move-exception;
        if (r1.A01() == false) goto L44;
        this.A0G.AEZ(r1);
    L44:
        throw th;
    L45:
        if (r1 != null) goto L47;
    L49:
        this.A07 = nextDataSource;
        if (r11.A02 != (-1)) goto L58;
        boolean r3 = true;
    L52:
        this.A0A = r3;
        long r5 = nextDataSource.ADl(r11);
        HW r4 = new HW();
        if (this.A0A == false) goto L63;
        if (A0M[2].length() != 2) goto L57;
        A0M[7] = "GQ8HbidAJ3";
        if (r5 == (-1)) goto L63;
        this.A01 = r5;
        HV.A05(r4, this.A03 + r5);
        goto L63
    L57:
        throw new RuntimeException();
    L63:
        if (A0B() == false) goto L70;
        Uri r6 = this.A07.A8E();
        this.A05 = r6;
        if ((true ^ this.A06.equals(r6)) == false) goto L74;
        Uri r7 = this.A05;
        if (A0M[5].length() == 26) goto L73;
        HV.A06(r4, r7);
        goto L70
    L73:
        A0M[4] = "mDcPGOd9V6d2O";
        HV.A06(r4, r7);
        goto L70
    L74:
        HV.A04(r4);
    L70:
        if (A0C() == false) goto L81;
        this.A0G.A3a(this.A09, r4);
        return;
    L81:
        return;
    L58:
        r3 = false;
        goto L52
    L47:
        if (r1.A01() == false) goto L49;
        this.A08 = r1;
        goto L49
    L11:
        if (nextDataSource != this.A0F) goto L18;
        r2 = this.A03 + 102400;
        goto L13
    L20:
        if (r1.A05 == false) goto L26;
        Uri r12 = Uri.fromFile(r1.A03);
        long filePosition = this.A03 - r1.A02;
        long r8 = r1.A01 - filePosition;
        long r9 = this.A01;
        if (r9 == (-1)) goto L24;
        r8 = Math.min(r8, r9);
    L24:
        long length = r8;
        r11 = new C3335Gy(r12, this.A03, filePosition, length, this.A09, this.A00);
        nextDataSource = this.A0D;
        goto L9
    L26:
        if (r1.A02() == false) goto L31;
        long r10 = this.A01;
    L28:
        long r15 = r10;
        r11 = new C3335Gy(this.A06, this.A03, r15, this.A09, this.A00);
        if (this.A0E == null) goto L34;
        nextDataSource = this.A0E;
        goto L9
    L34:
        nextDataSource = this.A0F;
        this.A0G.AEZ(r1);
        r1 = null;
        goto L9
    L31:
        r10 = r1.A01;
        long length2 = this.A01;
        if (length2 == (-1)) goto L28;
        r10 = Math.min(r10, length2);
        goto L28
    L36:
        if (this.A0I == true) goto L79;
        r1 = this.A0G.AGW(this.A09, this.A03);
        goto L6
    L79:
        r1 = this.A0G.AGV(this.A09, this.A03);     // Catch: InterruptedException -> L75
    L75:
        Thread.currentThread().interrupt();
        throw new InterruptedIOException();
    }

    private boolean A09() {
        if (this.A07 != this.A0F) goto L6;
        return true;
    L6:
        return false;
    }

    private boolean A0A() {
        if (this.A07 != this.A0D) goto L6;
        return true;
    L6:
        return false;
    }

    private boolean A0B() {
        return !A0A();
    }

    private boolean A0C() {
        if (this.A07 != this.A0E) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean A0D(IOException r1) {
    L2:
        if (r1 == null) goto L10;
        if ((r1 instanceof C3332Gv) == false) goto L9;
        if (((C3332Gv) r1).A00 != 0) goto L9;
        return true;
    L9:
        Throwable r2 = r2.getCause();
        goto L2
    L10:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3331Gu
    public final Uri A8E() {
        return this.A05;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3331Gu
    public final long ADl(C3335Gy r9) throws IOException {
        this.A09 = HQ.A02(r9);     // Catch: IOException -> L20
        Uri r2 = r9.A04;     // Catch: IOException -> L20
        this.A06 = r2;     // Catch: IOException -> L20
        this.A05 = A01(this.A0G, this.A09, r2);     // Catch: IOException -> L20
        this.A00 = r9.A00;     // Catch: IOException -> L20
        this.A03 = r9.A03;     // Catch: IOException -> L20
        if (A00(r9) == (-1)) goto L5;
        boolean r0 = true;
    L6:
        this.A0B = r0;     // Catch: IOException -> L20
        if (r9.A02 == (-1)) goto L9;
    L10:
        this.A01 = r9.A02;     // Catch: IOException -> L20
    L11:
        A08(false);     // Catch: IOException -> L20
        return this.A01;
    L9:
        if (this.A0B == true) goto L10;
        long r3 = this.A0G.A6W(this.A09);     // Catch: IOException -> L20
        this.A01 = r3;     // Catch: IOException -> L20
        if (r3 == (-1)) goto L11;
        long r4 = r3 - r9.A03;     // Catch: IOException -> L20
        this.A01 = r4;     // Catch: IOException -> L20
        if (r4 > 0) goto L11;
        throw new C3332Gv(0);     // Catch: IOException -> L20
    L5:
        r0 = false;
    L20:
        e = move-exception;
        A07(e);
        throw e;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3331Gu
    public final void close() throws IOException {
        this.A06 = null;
        this.A05 = null;
        A04();
        A03();     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        A07(e);
        throw e;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3331Gu
    public final int read(byte[] r12, int r13, int r14) throws IOException {
        if (r14 != 0) goto L6;
        return 0;
    L6:
        if (this.A01 != 0) goto L39;
        return -1;
    L39:
    L30:
        e = move-exception;
        if (this.A0A == true) goto L34;
    L37:
        A07(e);
        throw e;
    L34:
        if (A0D(e) == false) goto L37;
        A05();
        return -1;
    L9:
        if (this.A03 < this.A02) goto L11;
        A08(true);     // Catch: IOException -> L30
    L11:
        int r3 = this.A07.read(r12, r13, r14);     // Catch: IOException -> L30
        if (r3 == (-1)) goto L20;
        if (A0A() == false) goto L16;
        this.A04 += (long) r3;     // Catch: IOException -> L30
    L16:
        this.A03 += (long) r3;     // Catch: IOException -> L30
        long r5 = this.A01;     // Catch: IOException -> L30
        if (r5 == (-1)) goto L27;
        this.A01 = r5 - ((long) r3);     // Catch: IOException -> L30
    L27:
        return r3;
    L20:
        if (this.A0A == false) goto L22;
        A05();     // Catch: IOException -> L30
        goto L27
    L22:
        long r1 = this.A01;     // Catch: IOException -> L30
        if (r1 <= 0) goto L25;
    L28:
        A03();     // Catch: IOException -> L30
        A08(false);     // Catch: IOException -> L30
        return read(r12, r13, r14);
    L25:
        if (r1 != (-1)) goto L27;
        goto L27
    }
}
