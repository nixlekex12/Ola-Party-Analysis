package com.facebook.ads.redexgen.X;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import com.google.android.gms.location.LocationRequest;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3729Wo implements InterfaceC3218Bs {
    public static byte[] A0C;
    public static String[] A0D;
    public static final InterfaceC3221Bv A0E = null;
    public static final long A0F = 0;
    public static final long A0G = 0;
    public static final long A0H = 0;
    public int A00;
    public int A01;
    public InterfaceC3220Bu A02;
    public DD A03;
    public boolean A04;
    public final int A05;
    public final SparseArray<DD> A06;
    public final SparseBooleanArray A07;
    public final SparseIntArray A08;
    public final DB A09;
    public final C3361Hz A0A;
    public final List<IB> A0B;

    public static String A0D(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0C, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 25);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A0G() {
        A0C = new byte[]{-64, -62, -84, -78, -106, -76, -63, -63, -62, -57, 115, -71, -68, -63, -73, 115, -58, -52, -63, -74, 115, -75, -52, -57, -72, -127, 115, -96, -62, -58, -57, 115, -65, -68, -66, -72, -65, -52, 115, -63, -62, -57, 115, -76, 115, -89, -59, -76, -63, -58, -61, -62, -59, -57, 115, -90, -57, -59, -72, -76, -64, -127, 115, 111, 113, 97, -53, -56, -39, -58};
    }

    static {
        A0D = new String[]{"1uxTk9uu8NGqb4bRD7SiE7", "Ssi3SEW4IwUGp9bqpG4lGM81x4BmU482", "xmiG4gye91jMk16VeYAf2JsNYB9ZLAXn", "P3M63oXZ4RlItM7d6tCP0FhU4UJB0VVm", "pvrI0I2hPgkxZ7mKqcVNCE", "IViSy7bNMMRqTObQqgQHZJ03ioQVAxI3", "AKSfxMAYbymYkKmkIHXjHayRWnu0Srjs", "XaZNcJans0E3GSdApjoK7oUba6xaED3H"};
        A0G();
        A0E = new C3732Wr();
        A0F = IF.A08(A0D(0, 4, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY));
        A0G = IF.A08(A0D(62, 4, 21));
        A0H = IF.A08(A0D(66, 4, 106));
    }

    public C3729Wo() {
        this(0);
    }

    public C3729Wo(int r2) {
        this(1, r2);
    }

    public C3729Wo(int r5, int r6) {
        this(r5, new IB(0), new X5(r6));
    }

    public C3729Wo(int r4, IB r5, DB r6) {
        this.A09 = (DB) AbstractC3336Ha.A01(r6);
        this.A05 = r4;
        if (r4 != 1) goto L5;
    L6:
        this.A0B = Collections.singletonList(r5);
    L7:
        this.A0A = new C3361Hz(new byte[9400], 0);
        this.A07 = new SparseBooleanArray();
        this.A06 = new SparseArray();
        this.A08 = new SparseIntArray();
        A0F();
        return;
    L5:
        if (r4 == 2) goto L6;
        ArrayList r0 = new ArrayList();
        this.A0B = r0;
        r0.add(r5);
        goto L7
    }

    public static /* synthetic */ int A00(C3729Wo r0) {
        return r0.A01;
    }

    public static /* synthetic */ int A01(C3729Wo r2) {
        int r1 = r2.A01;
        r2.A01 = r1 + 1;
        return r1;
    }

    public static /* synthetic */ int A02(C3729Wo r0) {
        return r0.A05;
    }

    public static /* synthetic */ int A03(C3729Wo r0, int r1) {
        r0.A01 = r1;
        return r1;
    }

    public static /* synthetic */ long A04() {
        return A0G;
    }

    public static /* synthetic */ long A05() {
        return A0H;
    }

    public static /* synthetic */ long A06() {
        return A0F;
    }

    public static /* synthetic */ SparseArray A07(C3729Wo r0) {
        return r0.A06;
    }

    public static /* synthetic */ SparseBooleanArray A08(C3729Wo r0) {
        return r0.A07;
    }

    public static /* synthetic */ InterfaceC3220Bu A09(C3729Wo r0) {
        return r0.A02;
    }

    public static /* synthetic */ DB A0A(C3729Wo r0) {
        return r0.A09;
    }

    public static /* synthetic */ DD A0B(C3729Wo r0) {
        return r0.A03;
    }

    public static /* synthetic */ DD A0C(C3729Wo r0, DD r1) {
        r0.A03 = r1;
        return r1;
    }

    public static /* synthetic */ List A0E(C3729Wo r0) {
        return r0.A0B;
    }

    private void A0F() {
        this.A07.clear();
        this.A06.clear();
        SparseArray<DD> r5 = this.A09.A4d();
        int r4 = r5.size();
        int r3 = 0;
    L3:
        if (r3 >= r4) goto L5;
        SparseArray<DD> r2 = this.A06;
        int initialPayloadReadersSize = r5.keyAt(r3);
        r2.put(initialPayloadReadersSize, r5.valueAt(r3));
        r3 = r3 + 1;
        goto L3
    L5:
        this.A06.put(0, new C3734Wt(new C3731Wq(this)));
        this.A03 = null;
    }

    public static /* synthetic */ boolean A0H(C3729Wo r0) {
        return r0.A04;
    }

    public static /* synthetic */ boolean A0I(C3729Wo r0, boolean r1) {
        r0.A04 = r1;
        return r1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3218Bs
    public final void A8o(InterfaceC3220Bu r4) {
        this.A02 = r4;
        r4.AFi(new C3750Xj(-9223372036854775807L));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3218Bs
    public final int AEH(InterfaceC3219Bt r14, C3223Bz r15) throws IOException, InterruptedException {
        byte[] r6 = this.A0A.A00;
        if ((9400 - this.A0A.A06()) >= 188) goto L10;
        C3361Hz r7 = this.A0A;
        String[] r2 = A0D;
        if (r2[6].charAt(6) == r2[5].charAt(6)) goto L13;
        A0D[2] = "ymaFHNFZf9gck8KWGcKKw0IXvc03QQI3";
        int r0 = r7.A04();
        if (r0 <= 0) goto L9;
        System.arraycopy(r6, this.A0A.A06(), r6, 0, r0);
    L9:
        this.A0A.A0b(r6, r0);
    L13:
        throw new RuntimeException();
    L10:
        int r8 = this.A0A.A04();
        if (A0D[3].charAt(10) != 'l') goto L13;
        String[] r3 = A0D;
        r3[7] = "MGe5GBh04RQe2KloppfecB6ZEIGbEoYE";
        r3[1] = "8AA3i6ilZVOjG9C6pEzYz1yKwgxBoNn5";
        if (r8 >= 188) goto L25;
        int r9 = this.A0A.A07();
        String[] r4 = A0D;
        if (r4[6].charAt(6) == r4[5].charAt(6)) goto L21;
        A0D[2] = "eAgKulLwfpKF0SfrtEP0OqsbKpe9pzNg";
        int r1 = r14.read(r6, r9, 9400 - r9);
        int r5 = -1;
        if (r1 != (-1)) goto L24;
    L20:
        return r5;
    L24:
        this.A0A.A0X(r9 + r1);
        goto L10
    L21:
        A0D[2] = "ccJ4V0ZamX9fhOj5uoAuEbTRuDAY2nBM";
        r1 = r14.read(r6, r9, 9400 - r9);
        r5 = -1;
        if (r1 != (-1)) goto L24;
    L25:
        int endOfPacket = this.A0A.A07();
        int limit = this.A0A.A06();
    L26:
        if (limit >= endOfPacket) goto L30;
        if (r6[limit] == 71) goto L30;
        limit = limit + 1;
    L30:
        this.A0A.A0Y(limit);
        int searchStart = limit + 188;
        if (searchStart <= endOfPacket) goto L39;
        int r10 = this.A00 + (limit - limit);
        this.A00 = r10;
        if (this.A05 == 2) goto L35;
    L36:
        return 0;
    L35:
        if (r10 <= 376) goto L36;
        throw new C31699v(A0D(4, 58, 58));
    L39:
        this.A00 = 0;
        int pid = this.A0A.A08();
        if ((8388608 & pid) == 0) goto L47;
        C3361Hz r11 = this.A0A;
        if (A0D[2].charAt(24) == 'y') goto L46;
        A0D[2] = "qLJ3C4wpvTds0ZGN514bh2BsPTU2CCIl";
        r11.A0Y(searchStart);
        return 0;
    L46:
        throw new RuntimeException();
    L47:
        boolean payloadExists = true;
        if ((4194304 & pid) == 0) goto L68;
        boolean r12 = true;
    L50:
        int r13 = 2096896 & pid;
        if (A0D[3].charAt(10) == 'l') goto L64;
        int r16 = r13 >> 8;
        if ((pid & 32) == 0) goto L67;
    L54:
        boolean payloadUnitStartIndicator = true;
    L56:
        if ((pid & 16) == 0) goto L63;
    L57:
        if (payloadExists == false) goto L62;
        DD r17 = this.A06.get(r16);
    L59:
        if (r17 != null) goto L70;
        this.A0A.A0Y(searchStart);
        return 0;
    L70:
        if (this.A05 == 2) goto L78;
        int previousCounter = pid & 15;
        int limit2 = this.A08.get(r16, previousCounter - 1);
        this.A08.put(r16, previousCounter);
        if (limit2 != previousCounter) goto L76;
        this.A0A.A0Y(searchStart);
        return 0;
    L76:
        if (previousCounter == ((limit2 + 1) & 15)) goto L78;
        r17.AFg();
    L78:
        if (payloadUnitStartIndicator == false) goto L80;
        this.A0A.A0Z(this.A0A.A0E());
    L80:
        this.A0A.A0X(searchStart);
        r17.A4S(this.A0A, r12);
        this.A0A.A0X(endOfPacket);
        this.A0A.A0Y(searchStart);
        return 0;
    L62:
        r17 = null;
        goto L59
    L63:
        payloadExists = false;
    L67:
        payloadUnitStartIndicator = false;
        goto L56
    L64:
        String[] r18 = A0D;
        r18[6] = "UZBxTRohCkbmbL8TgZyccBrw6EXqioJ8";
        r18[5] = "skRCCiBSOhxOXswyaciW8E5zJph5e4sW";
        r16 = r13 >> 8;
        if ((pid & 32) == 0) goto L67;
    L68:
        r12 = false;
        goto L50
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3218Bs
    public final void AFh(long r4, long r6) {
        int r2 = this.A0B.size();
        int i = 0;
    L3:
        if (i >= r2) goto L5;
        this.A0B.get(i).A08();
        i = i + 1;
        goto L3
    L5:
        this.A0A.A0V();
        this.A08.clear();
        A0F();
        this.A00 = 0;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3218Bs
    public final boolean AGR(InterfaceC3219Bt r7) throws IOException, InterruptedException {
        byte[] r5 = this.A0A.A00;
        r7.ADv(r5, 0, 940);
        int i = 0;
    L4:
        if (i >= 188) goto L14;
        int r2 = 0;
    L7:
        if (r2 == 5) goto L8;
        int j = r5[(r2 * 188) + i];
        if (j != 71) goto L12;
        r2 = r2 + 1;
        goto L7
    L12:
        i = i + 1;
        goto L4
    L8:
        r7.AGP(i);
        return true;
    L14:
        return false;
    }
}
