package com.facebook.ads.redexgen.X;

import android.util.Log;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3740Wz implements InterfaceC3244Cy {
    public static byte[] A06;
    public static String[] A07;
    public int A00;
    public int A01;
    public long A02;
    public C4 A03;
    public boolean A04;
    public final C3361Hz A05;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A06, r4, r4 + r5);
        int r8 = 0;
    L3:
        int r3 = r7.length;
        if (A07[3].charAt(3) == 'p') goto L11;
        A07[3] = "8BWuaIrledIbOr1Vvmzlm7GxjPqtlOKX";
        if (r8 >= r3) goto L9;
        r7[r8] = (byte) ((r7[r8] ^ r6) ^ 54);
        r8 = r8 + 1;
        goto L3
    L9:
        return new String(r7);
    L11:
        throw new RuntimeException();
    }

    public static void A01() {
        A06 = new byte[]{121, 84, 78, 94, 92, 79, 89, 84, 83, 90, 29, 84, 83, 75, 92, 81, 84, 89, 29, 116, 121, 14, 29, 73, 92, 90, 22, 59, 108, 13, 58, 62, 59, 58, 45, 43, 58, 58, 38, 35, 41, 43, 62, 35, 37, 36, 101, 35, 46, 121};
    }

    static {
        A07 = new String[]{"3GVDuA8wFVUyMgpUpbIewfrR9H99KrEk", "JlICi14zqaUcthBIG11pWTw91wh2yVCw", "SCc1nWfYKQsHAUfYf8T5wZndFViKre8j", "glAeXwJzdtWksZ9B0aFClAzpFAfPstjY", "", "MoUOfVVsEVomZ5Pq9PB", "UtG2kZW99inEJ5Gw9pPEuhVI3SuCWANI", "WpnQHVSEOc3lam6iocwMhSGypVEKzNDF"};
        A01();
    }

    public C3740Wz() {
        this.A05 = new C3361Hz(10);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3244Cy
    public final void A4R(C3361Hz r9) {
        if (this.A04 == true) goto L5;
        return;
    L5:
        int r5 = r9.A04();
        int bytesAvailable = this.A00;
        if (bytesAvailable >= 10) goto L29;
        int r6 = Math.min(r5, 10 - bytesAvailable);
        System.arraycopy(r9.A00, r9.A06(), this.A05.A00, this.A00, r6);
        if ((this.A00 + r6) != 10) goto L29;
        this.A05.A0Y(0);
        int headerBytesAvailable = this.A05.A0E();
        if (73 != headerBytesAvailable) goto L19;
        int r7 = this.A05.A0E();
        int headerBytesAvailable2 = A07[5].length();
        if (headerBytesAvailable2 == 16) goto L27;
        String[] r2 = A07;
        r2[0] = "eZdoRYLyKv4toCemxkiKJA2d6NIzFwiE";
        r2[1] = "sPPG97pGznW8OkCUNxQD0xF7olrTR4ou";
        if (68 != r7) goto L19;
        int r8 = this.A05.A0E();
        int headerBytesAvailable3 = A07[5].length();
        if (headerBytesAvailable3 == 16) goto L23;
        A07[3] = "eu3l96gSDWZf4lrXAqzHcIk6PJ9QX6gD";
        if (51 != r8) goto L19;
    L28:
        this.A05.A0Z(3);
        this.A01 = this.A05.A0D() + 10;
        goto L29
    L23:
        A07[3] = "3RA5HWh0kmfEwFj0aBurDCdRc5WBxEPn";
        if (51 == r8) goto L28;
    L27:
        throw new RuntimeException();
    L19:
        Log.w(A00(26, 9, LocationRequest.PRIORITY_NO_POWER), A00(0, 26, 11));
        int headerBytesAvailable4 = A07[3].charAt(3);
        if (headerBytesAvailable4 == 112) goto L27;
        A07[6] = "G5eroEsu98sAd5xO02g5FkX9fDMbEAxT";
        this.A04 = false;
        return;
    L29:
        int headerBytesAvailable5 = this.A01;
        int bytesToWrite = Math.min(r5, headerBytesAvailable5 - this.A00);
        this.A03.AFR(r9, bytesToWrite);
        this.A00 += bytesToWrite;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3244Cy
    public final void A4p(InterfaceC3220Bu r6, DC r7) {
        r7.A05();
        C4 r4 = r6.AGi(r7.A03(), 4);
        this.A03 = r4;
        r4.A5n(Format.A0B(r7.A04(), A00(35, 15, 124), null, -1, null));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3244Cy
    public final void ADs() {
        if (this.A04 == false) goto L8;
        int r4 = this.A01;
        if (r4 != 0) goto L7;
        return;
    L7:
        if (this.A00 != r4) goto L12;
        this.A03.AFS(this.A02, 1, r4, 0, null);
        this.A04 = false;
        return;
    L12:
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3244Cy
    public final void ADt(long r2, boolean r4) {
        if (r4 == true) goto L4;
        return;
    L4:
        this.A04 = true;
        this.A02 = r2;
        this.A01 = 0;
        this.A00 = 0;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3244Cy
    public final void AFg() {
        this.A04 = false;
    }
}
