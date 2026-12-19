package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.widget.RelativeLayout;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5S, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C5S {
    public static byte[] A04;
    public final Intent A00;
    public final C5V A01;
    public final C3780Yn A02;
    public final J2 A03;

    static {
        A0T();
    }

    public static String A0S(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A04, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 79);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A0T() {
        A04 = new byte[]{127, 99, 29, 24, 35, 24, 29, 8, 29, 35, 30, 9, 18, 24, 16, 25, 88, 90, 87, 87, 94, 73, 111, 66, 75, 94, 80, 91, 82, 90, 93, 86, 87, 114, 87, 119, 82, 71, 82, 113, 70, 93, 87, 95, 86, 0, 15, 10, 18, 3, 20, 3, 2, 57, 5, 10, 15, 5, 13, 57, 2, 3, 10, 7, 31, 57, 11, 21, 52, 59, 46, 51, 44, Utf8.REPLACEMENT_BYTE, 27, 62, 30, 59, 46, 59, 24, 47, 52, 62, 54, Utf8.REPLACEMENT_BYTE, 22, 1, 19, 5, 22, 0, 1, 0, 50, 13, 0, 1, 11, 37, 0, 32, 5, 16, 5, 38, 17, 10, 0, 8, 1, 79, 80, 93, 92, 86, 102, 77, 80, 84, 92, 102, 73, 86, 85, 85, 80, 87, 94, 102, 80, 87, 77, 92, 75, 79, 88, 85};
    }

    public C5S(C5V r1, Intent r2, J2 r3, C3780Yn r4) {
        this.A01 = r1;
        this.A00 = r2;
        this.A03 = r3;
        this.A02 = r4;
    }

    public /* synthetic */ C5S(C5V r1, Intent r2, J2 r3, C3780Yn r4, C5R r5) {
        this(r1, r2, r3, r4);
    }

    private FU A00() {
        return (FU) this.A00.getSerializableExtra(A0S(2, 14, 51));
    }

    public static /* synthetic */ C5V A01(C5S r0) {
        return r0.A01;
    }

    private MD A02() {
        if (C3369Ih.A2N(this.A02) == false) goto L9;
        String r4 = this.A00.getStringExtra(A0S(45, 23, 41));
        C5V r7 = this.A01;
        C3780Yn r8 = this.A02;
        J2 r9 = this.A03;
        ZW r10 = new ZW(r7, null);
        Intent r3 = this.A00;
        String clickDelayMs = A0S(16, 10, 116);
        String r11 = r3.getStringExtra(clickDelayMs);
        if (r4 != null) goto L8;
        r4 = A0S(0, 2, 29);
    L8:
        return new ViewOnClickListenerC3208Bi(r7, r8, r9, r10, r11, Integer.parseInt(r4));
    L9:
        C5V r5 = this.A01;
        return new UT(r5, this.A02, this.A03, new ZW(r5, null));
    }

    public static /* synthetic */ MD A03(C5S r0) {
        return r0.A0Q();
    }

    public static /* synthetic */ MD A04(C5S r0) {
        return r0.A0G();
    }

    public static /* synthetic */ MD A05(C5S r0) {
        return r0.A0L();
    }

    public static /* synthetic */ MD A06(C5S r0) {
        return r0.A0J();
    }

    public static /* synthetic */ MD A07(C5S r0) {
        return r0.A0K();
    }

    public static /* synthetic */ MD A08(C5S r0) {
        return r0.A0R();
    }

    public static /* synthetic */ MD A09(C5S r0) {
        return r0.A0P();
    }

    public static /* synthetic */ MD A0A(C5S r0) {
        return r0.A0H();
    }

    public static /* synthetic */ MD A0B(C5S r0) {
        return r0.A02();
    }

    public static /* synthetic */ MD A0C(C5S r0) {
        return r0.A0O();
    }

    public static /* synthetic */ MD A0D(C5S r0) {
        return r0.A0N();
    }

    public static /* synthetic */ MD A0E(C5S r0, RelativeLayout r1) {
        return r0.A0I(r1);
    }

    public static /* synthetic */ MD A0F(C5S r0, KB r1) {
        return r0.A0M(r1);
    }

    private UD A0G() {
        return new UD(this.A02, this.A03, new ZW(this.A01, null), A00(), null, new U9());
    }

    private UD A0H() {
        FS r6 = (FS) this.A00.getSerializableExtra(A0S(86, 25, 43));
        return new UD(this.A02, this.A03, new C3262Ea(this.A01, null), r6, r6.A0T(), new U8());
    }

    private UA A0I(RelativeLayout r8) {
        UA r4 = new UA(this.A02, new ZV(this), this.A03, new ZW(this.A01, null));
        r4.A05(r8);
        r4.A04(this.A00.getIntExtra(A0S(111, 27, 118), CrashConfig.DEFAULT_MAX_NO_OF_LINES));
        AbstractC3447Lo.A0M(r8, -16777216);
        return r4;
    }

    private B3 A0J() {
        return new B3(this.A02, this.A03, new ZW(this.A01, null), A00(), new U9(), 1);
    }

    private B3 A0K() {
        FS r6 = (FS) this.A00.getSerializableExtra(A0S(86, 25, 43));
        return new B3(this.A02, this.A03, new ZW(this.A01, null), r6, new U8(), 0);
    }

    private TI A0L() {
        AbstractC3883b5 r5 = (AbstractC3883b5) this.A00.getSerializableExtra(A0S(68, 18, 21));
        if (r5 != null) goto L5;
        return null;
    L5:
        PB r4 = PC.A02(r5.A0S());
        if (r4 != null) goto L9;
        return null;
    L9:
        return new TI(this.A02, new ZW(this.A01, null), r4, r5.A12());
    }

    private C3629So A0M(KB r9) {
        C3881b3 r5 = (C3881b3) this.A00.getSerializableExtra(A0S(26, 19, 124));
        C5R r1 = null;
        if (r9 != KB.A04) goto L7;
        InterfaceC3468Mj r3 = new U9();
        MC r7 = new ZW(this.A01, null);
    L6:
        return new C3629So(this.A02, r3, this.A03, r5, new C30856c(this.A02), r7);
    L7:
        r3 = new U8();
        r7 = new C3262Ea(this.A01, r1);
        goto L6
    }

    private C9Y A0N() {
        return new C9Y(this.A02, new U9(), this.A03, A00(), new C30856c(this.A02), new ZW(this.A01, null));
    }

    private C9Q A0O() {
        return new C9Q(this.A02, new U9(), this.A03, A00(), new C30856c(this.A02), new ZW(this.A01, null));
    }

    private C9Q A0P() {
        FS r6 = (FS) this.A00.getSerializableExtra(A0S(86, 25, 43));
        return new C9Q(this.A02, new U8(), this.A03, r6, new C30856c(this.A02), new C3262Ea(this.A01, null));
    }

    private C9P A0Q() {
        FU r7 = A00();
        r7.A0Z(C5V.A07(this.A01));
        return new C9P(this.A02, this.A03, new C30856c(this.A02), new ZW(this.A01, null), r7);
    }

    private C9P A0R() {
        FS r7 = (FS) this.A00.getSerializableExtra(A0S(86, 25, 43));
        r7.A0Z(C5V.A07(this.A01));
        return new C9P(this.A02, this.A03, new C30856c(this.A02), new ZW(this.A01, null), r7);
    }

    public final UC A0U() {
        return new UC(this.A02, this.A01);
    }
}
