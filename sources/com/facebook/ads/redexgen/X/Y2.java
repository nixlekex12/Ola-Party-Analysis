package com.facebook.ads.redexgen.X;

import android.view.Surface;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.analytics.AnalyticsCollector;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class Y2 implements A0, DZ, InterfaceC3183Aj, InterfaceC3365Id, F4, InterfaceC3325Go {
    public static byte[] A05;
    public static String[] A06;
    public A5 A00;
    public final AG A01;
    public final AJ A02;
    public final InterfaceC3339Hd A03;
    public final CopyOnWriteArraySet<AM> A04;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private final AL A04(int r16, C3276Eo r17) {
        AbstractC3336Ha.A01(this.A00);
        long r4 = this.A03.A5T();
        AH r6 = this.A00.A6f();
        if (r16 != this.A00.A6g()) goto L17;
        if (r17 != null) goto L6;
    L15:
        long r9 = this.A00.A6Y();
    L12:
        long r13 = this.A00.A6C() - this.A00.A6Y();
        return new AL(r4, r6, r16, r17, r9, this.A00.A6d(), r13);
    L6:
        if (r17.A01() == false) goto L15;
        if (this.A00.A6a() == r17.A00) goto L10;
    L14:
        r9 = 0;
        goto L12
    L10:
        if (this.A00.A6b() != r17.A01) goto L14;
        r9 = this.A00.A6d();
        goto L12
    L17:
        if (r16 >= r6.A01()) goto L21;
        if (r17 != null) goto L20;
    L22:
        r9 = r6.A0B(r16, this.A01).A00();
        goto L12
    L20:
        if (r17.A01() == false) goto L22;
    L21:
        r9 = 0;
        goto L12
    }

    public static String A06(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A05, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        if (A06[1].length() == 6) goto L14;
        A06[7] = "xkcvOVIbsJfh1oKhiKwgfFf4IsGYyVdI";
        if (r7 >= r8) goto L12;
        byte r9 = (byte) ((r3[r7] - r6) - 49);
        String[] r2 = A06;
        if (r2[5].charAt(24) != r2[3].charAt(24)) goto L9;
        String[] r10 = A06;
        r10[4] = "JgGC4AoHPHqaA2mu6Lv3HYh9P7bVUWI6";
        r10[2] = "XnIEFTr01SOX1dEJLAecLnyBN6G9spdC";
        r3[r7] = r9;
        r7 = r7 + 1;
        goto L3
    L9:
        r3[r7] = r9;
        r7 = r7 + 1;
        goto L3
    L12:
        return new String(r3);
    L14:
        throw new RuntimeException();
    }

    public static void A07() {
        A05 = new byte[]{-12, -13, -58, -6, -23, -18, -12, -40, -22, -8, -8, -18, -12, -13, -50, -23, -77, -78, -123, -71, -88, -83, -77, -103, -78, -88, -87, -74, -74, -71, -78, -76, -77, -119, -86, -88, -76, -87, -86, -73, -119, -82, -72, -90, -89, -79, -86, -87, -27, -28, -70, -37, -39, -27, -38, -37, -24, -69, -28, -41, -40, -30, -37, -38, 27, 26, -16, 17, 15, 27, 16, 17, 30, -11, 26, 21, 32, 21, 13, 24, 21, 38, 17, 16, 20, 19, -23, 10, 8, 20, 9, 10, 23, -18, 19, 21, 26, 25, -21, 20, 23, 18, 6, 25, -24, 13, 6, 19, 12, 10, 9, -76, -77, -119, -76, -68, -77, -72, -71, -73, -86, -90, -78, -117, -76, -73, -78, -90, -71, -120, -83, -90, -77, -84, -86, -87, -57, -58, -100, -54, -57, -56, -56, -67, -68, -82, -63, -68, -67, -57, -98, -54, -71, -59, -67, -53, -71, -72, -106, -71, -85, -82, -113, -68, -68, -71, -68, -19, -20, -54, -19, -33, -30, -25, -20, -27, -63, -26, -33, -20, -27, -29, -30, -3, -4, -37, -13, -14, -9, -17, -34, -13, 0, -9, -3, -14, -47, 0, -13, -17, 2, -13, -14, 1, 0, -33, -9, -10, -5, -13, -30, -9, 4, -5, 1, -10, -28, -9, -2, -9, -13, 5, -9, -10, -92, -93, -126, -102, -87, -106, -103, -106, -87, -106, 5, 4, -26, 2, -9, 15, -8, -9, -7, 1, -26, -9, 8, -9, 3, -5, 10, -5, 8, 9, -39, -2, -9, 4, -3, -5, -6, -30, -31, -61, -33, -44, -20, -40, -27, -72, -27, -27, -30, -27, 1, 0, -30, -2, -13, 11, -9, 4, -27, 6, -13, 6, -9, -43, -6, -13, 0, -7, -9, -10, 30, 29, -1, 30, 34, 24, 35, 24, 30, 29, -13, 24, 34, 18, 30, 29, 35, 24, 29, 36, 24, 35, 40, 24, 23, -5, 14, 10, 13, 18, 23, 16, -4, 29, 10, 27, 29, 14, 13, 23, 22, -6, 13, 22, 12, 13, 26, 13, 12, -18, 17, 26, 27, 28, -18, 26, 9, 21, 13, -36, -37, -64, -46, -46, -40, -67, -33, -36, -48, -46, -32, -32, -46, -47, 24, 23, -4, 14, 14, 20, -4, 29, 10, 27, 29, 14, 13, -4, -5, -31, -10, -6, -14, -7, -10, -5, -14, -48, -11, -18, -5, -12, -14, -15, -44, -45, -71, -41, -58, -56, -48, -40, -88, -51, -58, -45, -52, -54, -55, -52, -53, -77, -58, -63, -62, -52, -80, -58, -41, -62, -96, -59, -66, -53, -60, -62, -63};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.InterfaceC3183Aj
    public final void AAt(int r4, long r5, long r7) {
        A03();
        Iterator<AM> r1 = this.A04.iterator();
        if (r1.hasNext() == false) goto L6;
        r1.next();
        throw new NullPointerException(A06(16, 15, 19));
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.InterfaceC3325Go
    public final void AAw(int r3, long r4, long r6) {
        A01();
        Iterator<AM> r1 = this.A04.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        r1.next();
        goto L4
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.InterfaceC3365Id
    public final void ADf(int r4, int r5, int r6, float r7) {
        A03();
        Iterator<AM> r1 = this.A04.iterator();
        if (r1.hasNext() == false) goto L6;
        r1.next();
        throw new NullPointerException(A06(413, 18, 44));
    }

    static {
        A06 = new String[]{"3ui7943oJKQ0earBMheCpqpPzXrDt0u1", "Y87VavrouiKi9z", "P6cMiRGLac5hfjC0tRGIGRLUUUjxE7XX", "Gp12Iojej9PCs1Iei8EmhswJ2d7MPPra", "iPLJe15l61uvnh9YTjVALhylcUuC36cq", "JkCpp1uc3ZLfv8H0X3nexU5u26UQU15j", "bG94g9DZx4SnKjROolD8g6Osz0P9GRGH", "l5hRkIxgm3MuCDpPoC4K2VrrhVSesDup"};
        A07();
    }

    public Y2(A5 r2, InterfaceC3339Hd r3) {
        this.A00 = r2;
        this.A03 = (InterfaceC3339Hd) AbstractC3336Ha.A01(r3);
        this.A04 = new CopyOnWriteArraySet();
        this.A02 = new AJ();
        this.A01 = new AG();
    }

    private AL A00() {
        return A05(this.A02.A03());
    }

    private AL A01() {
        return A05(this.A02.A04());
    }

    private AL A02() {
        return A05(this.A02.A05());
    }

    private AL A03() {
        return A05(this.A02.A06());
    }

    private AL A05(AK r5) {
        if (r5 != null) goto L10;
        Object r3 = AbstractC3336Ha.A01(this.A00);
        String[] r2 = A06;
        String r1 = r2[5];
        String r4 = r2[3];
        if (r1.charAt(24) != r4.charAt(24)) goto L6;
        String[] r6 = A06;
        r6[4] = "It2FvVQ6GuD0QkNXfVFrE8OCooaDSMpJ";
        r6[2] = "a2HOGJm5UwCLA4g7R7QNf278R1ClTDAB";
        int r7 = ((A5) r3).A6g();
        return A04(r7, this.A02.A07(r7));
    L6:
        throw new RuntimeException();
    L10:
        return A04(r5.A00, r5.A01);
    }

    public final void A08() {
        if (this.A02.A0F() == true) goto L12;
        A02();
        AJ r3 = this.A02;
        if (A06[7].charAt(15) == 'w') goto L11;
        String[] r2 = A06;
        r2[4] = "qsPEDs7YPcMFbl4XVvGjNAFSUVJ30e5d";
        r2[2] = "wNEtz3pAWSMGqURdz3XYnwNQJEjBbTAW";
        r3.A09();
        Iterator<AM> r0 = this.A04.iterator();
        if (r0.hasNext() == false) goto L13;
        r0.next();
        throw new NullPointerException(A06(368, 13, 120));
    L13:
        return;
    L11:
        throw new RuntimeException();
    }

    public final void A09() {
        List<AnalyticsCollector.WindowAndMediaPeriodId> activeMediaPeriods = new ArrayList(AJ.A01(this.A02));
        Iterator<AnalyticsCollector.WindowAndMediaPeriodId> r2 = activeMediaPeriods.iterator();
    L4:
        if (r2.hasNext() == false) goto L6;
        AK r0 = (AK) r2.next();
        ACH(r0.A00, r0.A01);
        goto L4
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3183Aj
    public final void AAo(String r4, long r5, long r7) {
        A03();
        Iterator<AM> r1 = this.A04.iterator();
        if (r1.hasNext() == false) goto L6;
        r1.next();
        throw new NullPointerException(A06(64, 20, 123));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3183Aj
    public final void AAp(BC r4) {
        A00();
        Iterator<AM> r1 = this.A04.iterator();
        if (r1.hasNext() == false) goto L6;
        r1.next();
        throw new NullPointerException(A06(31, 17, 20));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3183Aj
    public final void AAq(BC r4) {
        A02();
        Iterator<AM> r1 = this.A04.iterator();
        if (r1.hasNext() == false) goto L6;
        r1.next();
        throw new NullPointerException(A06(48, 16, 69));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3183Aj
    public final void AAr(Format r4) {
        A03();
        Iterator<AM> r1 = this.A04.iterator();
        if (r1.hasNext() == false) goto L6;
        r1.next();
        throw new NullPointerException(A06(84, 27, 116));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3183Aj
    public final void AAs(int r4) {
        A03();
        Iterator<AM> r1 = this.A04.iterator();
        if (r1.hasNext() == false) goto L6;
        r1.next();
        throw new NullPointerException(A06(0, 16, 84));
    }

    @Override // com.facebook.ads.redexgen.X.F4
    public final void ABM(int r6, C3276Eo r7, F3 r8) {
        A04(r6, r7);
        Iterator<AM> r4 = this.A04.iterator();
        boolean r3 = r4.hasNext();
        if (A06[7].charAt(15) == 'w') goto L10;
        A06[7] = "A4QXCUmAUOBVX64TvaZ46B5z8oAUnNZh";
        if (r3 == false) goto L8;
        r4.next();
        throw new NullPointerException(A06(111, 25, 20));
    L8:
        return;
    L10:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3365Id
    public final void ABN(int r4, long r5) {
        A00();
        Iterator<AM> r1 = this.A04.iterator();
        if (r1.hasNext() == false) goto L6;
        r1.next();
        throw new NullPointerException(A06(136, 20, 39));
    }

    @Override // com.facebook.ads.redexgen.X.F4
    public final void ABy(int r3, C3276Eo r4, F2 r5, F3 r6) {
        A04(r3, r4);
        Iterator<AM> r1 = this.A04.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        r1.next();
        goto L4
    }

    @Override // com.facebook.ads.redexgen.X.F4
    public final void AC0(int r6, C3276Eo r7, F2 r8, F3 r9) {
        A04(r6, r7);
        Iterator<AM> r4 = this.A04.iterator();
    L3:
        boolean r3 = r4.hasNext();
        if (A06[7].charAt(15) == 'w') goto L10;
        String[] r2 = A06;
        r2[0] = "U0y5Da5mII5YR5LLA1Yw3vUoz2XQzjRa";
        r2[6] = "AsACfu1w80VTJMOzwO3g8Y2nz7gc0iIE";
        if (r3 == false) goto L8;
        r4.next();
        goto L3
    L8:
        return;
    L10:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.F4
    public final void AC3(int r4, C3276Eo r5, F2 r6, F3 r7, IOException r8, boolean r9) {
        A04(r4, r5);
        Iterator<AM> r1 = this.A04.iterator();
        if (r1.hasNext() == false) goto L6;
        r1.next();
        throw new NullPointerException(A06(156, 11, 25));
    }

    @Override // com.facebook.ads.redexgen.X.F4
    public final void AC5(int r3, C3276Eo r4, F2 r5, F3 r6) {
        A04(r3, r4);
        Iterator<AM> r1 = this.A04.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        r1.next();
        goto L4
    }

    @Override // com.facebook.ads.redexgen.X.A0
    public final void AC7(boolean r4) {
        A02();
        Iterator<AM> r1 = this.A04.iterator();
        if (r1.hasNext() == false) goto L6;
        r1.next();
        throw new NullPointerException(A06(167, 16, 77));
    }

    @Override // com.facebook.ads.redexgen.X.F4
    public final void ACG(int r4, C3276Eo r5) {
        this.A02.A0B(r4, r5);
        A04(r4, r5);
        Iterator<AM> r1 = this.A04.iterator();
        if (r1.hasNext() == false) goto L6;
        r1.next();
        throw new NullPointerException(A06(183, 20, 93));
    }

    @Override // com.facebook.ads.redexgen.X.F4
    public final void ACH(int r4, C3276Eo r5) {
        this.A02.A0C(r4, r5);
        A04(r4, r5);
        Iterator<AM> r1 = this.A04.iterator();
        if (r1.hasNext() == false) goto L6;
        r1.next();
        throw new NullPointerException(A06(203, 21, 97));
    }

    @Override // com.facebook.ads.redexgen.X.DZ
    public final void ACK(Metadata r4) {
        A02();
        Iterator<AM> r1 = this.A04.iterator();
        if (r1.hasNext() == false) goto L6;
        r1.next();
        throw new NullPointerException(A06(224, 10, 4));
    }

    @Override // com.facebook.ads.redexgen.X.A0
    public final void ACb(C31719x r4) {
        A02();
        Iterator<AM> r1 = this.A04.iterator();
        if (r1.hasNext() == false) goto L6;
        r1.next();
        throw new NullPointerException(A06(234, 27, 101));
    }

    @Override // com.facebook.ads.redexgen.X.A0
    public final void ACd(C31519c r4) {
        A02();
        Iterator<AM> r1 = this.A04.iterator();
        if (r1.hasNext() == false) goto L6;
        r1.next();
        throw new NullPointerException(A06(261, 13, 66));
    }

    @Override // com.facebook.ads.redexgen.X.A0
    public final void ACf(boolean r6, int r7) {
        A02();
        Iterator<AM> r4 = this.A04.iterator();
        boolean r3 = r4.hasNext();
        String[] r2 = A06;
        String r1 = r2[0];
        String r5 = r2[6];
        if (r1.charAt(24) != r5.charAt(24)) goto L5;
        A06[1] = "LXJ0q";
        if (r3 == false) goto L10;
        r4.next();
        throw new NullPointerException(A06(274, 20, 97));
    L10:
        return;
    L5:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.A0
    public final void ACh(int r4) {
        this.A02.A0A(r4);
        A02();
        Iterator<AM> r1 = this.A04.iterator();
        if (r1.hasNext() == false) goto L6;
        r1.next();
        throw new NullPointerException(A06(294, 23, 126));
    }

    @Override // com.facebook.ads.redexgen.X.F4
    public final void ACp(int r4, C3276Eo r5) {
        this.A02.A0D(r4, r5);
        A04(r4, r5);
        Iterator<AM> r1 = this.A04.iterator();
        if (r1.hasNext() == false) goto L6;
        r1.next();
        throw new NullPointerException(A06(317, 16, 120));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3365Id
    public final void ACt(Surface r4) {
        A03();
        Iterator<AM> r1 = this.A04.iterator();
        if (r1.hasNext() == false) goto L6;
        r1.next();
        throw new NullPointerException(A06(333, 20, 119));
    }

    @Override // com.facebook.ads.redexgen.X.A0
    public final void AD4() {
        if (this.A02.A0F() == false) goto L8;
        this.A02.A08();
        A02();
        Iterator<AM> r1 = this.A04.iterator();
        if (r1.hasNext() == false) goto L9;
        r1.next();
        throw new NullPointerException(A06(353, 15, 60));
    L9:
        return;
    }

    @Override // com.facebook.ads.redexgen.X.A0
    public final void ADJ(AH r4, Object r5, int r6) {
        this.A02.A0E(r4);
        A02();
        Iterator<AM> r1 = this.A04.iterator();
        if (r1.hasNext() == false) goto L6;
        r1.next();
        throw new NullPointerException(A06(381, 17, 92));
    }

    @Override // com.facebook.ads.redexgen.X.A0
    public final void ADM(TrackGroupArray r4, C3318Gh r5) {
        A02();
        Iterator<AM> r1 = this.A04.iterator();
        if (r1.hasNext() == false) goto L6;
        r1.next();
        throw new NullPointerException(A06(398, 15, 52));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3365Id
    public final void ADU(String r4, long r5, long r7) {
        A03();
        Iterator<AM> r1 = this.A04.iterator();
        if (r1.hasNext() == false) goto L6;
        r1.next();
        throw new NullPointerException(A06(64, 20, 123));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3365Id
    public final void ADV(BC r4) {
        A00();
        Iterator<AM> r1 = this.A04.iterator();
        if (r1.hasNext() == false) goto L6;
        r1.next();
        throw new NullPointerException(A06(31, 17, 20));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3365Id
    public final void ADW(BC r4) {
        A02();
        Iterator<AM> r1 = this.A04.iterator();
        if (r1.hasNext() == false) goto L6;
        r1.next();
        throw new NullPointerException(A06(48, 16, 69));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3365Id
    public final void ADa(Format r4) {
        A03();
        Iterator<AM> r1 = this.A04.iterator();
        if (r1.hasNext() == false) goto L6;
        r1.next();
        throw new NullPointerException(A06(84, 27, 116));
    }
}
