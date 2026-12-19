package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.text.TextUtils;
import com.facebook.ads.AdError;
import com.facebook.ads.CacheFlag;
import com.facebook.ads.RewardData;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1i, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C29631i {
    public static byte[] A05;
    public static String[] A06;
    public C30856c A00;
    public EnumC3497Nm A01;
    public ArrayList<PB> A02;
    public final C1F A03;
    public final InterfaceC29621h A04;

    public static String A04(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A05, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 96);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A06() {
        A05 = new byte[]{-97, -39, -27, -34, -35, -81, -44, -38, -53, -40, -44, -57, -46, -122, -85, -40, -40, -43, -40, -122, -104, -106, -106, -100, -122, -35, -49, -38, -50, -43, -37, -38, -122, -57, -122, -36, -57, -46, -49, -54, -122, -89, -54, -81, -44, -52, -43, -108, 31, 34, 29, 34, 31, 50, 31, 29, 32, 51, 44, 34, 42, 35, -45, -30, -37, -59, -54, -61, -53, -48, -63, -46, -61, -44, -61, -49, -43, -42, -37, -44, -36, -31, -40, -41, -76, -41, -73, -44, -25, -44, -75, -24, -31, -41, -33, -40, -38, -33, -27, -42, -29, -28, -27, -38, -27, -38, -46, -35};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 11 out of bounds for length 11
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final void A0J(C3780Yn r9, EnumSet<CacheFlag> r10) {
        if (A0E() != KB.A04) goto L10;
        C3881b3 r4 = (C3881b3) this.A03;
        AbstractC3883b5 r5 = r4.A0u();
        if (A0C(r9, r5) == true) goto L7;
        if (r5 == null) goto L17;
        this.A04.AES();
        A0A(r9, r10, r4, r5, 0, this.A04);
        return;
    L17:
        return;
    L7:
        return;
    L10:
        if (A0C(r9, (AbstractC3883b5) this.A03) == false) goto L12;
        return;
    L12:
        this.A04.AES();
        if (A0E() != KB.A0C) goto L16;
        A08(r9, (FU) this.A03);
        return;
    L16:
        A09(r9, r10, (FU) this.A03, -1, this.A04);
    }

    static {
        A06 = new String[]{"jJreqFAWfQsm2UlBXjWleQZy51A8w9r3", "B5vxrqY9e1pfFDILbPSJEQZe5Zep9JAF", "7hwRhDIA2xM98ucsNVPICP0872", "8yYdfjKxcW1uK5E8nS4F9bT", "cwoTvwLLOWGZrFwonmn2qn9xu", "wuc4L", "VoE60CbUCih", "1JGxuEjawtyxaKItdz1AQ1lnM"};
        A06();
    }

    public C29631i(C3780Yn r2, C29761v r3, InterfaceC29621h r4, String r5) {
        this.A01 = EnumC3497Nm.A06;
        this.A02 = new ArrayList();
        JSONObject dataObject = r3.A03();
        this.A03 = A01(r2, r3, r5, dataObject);
        this.A04 = r4;
    }

    private AdError A00(C3780Yn r7, AbstractC3883b5 r8) {
        if (r8 != null) goto L4;
    L5:
        AnonymousClass89 r5 = r7.A07();
        int r4 = C8A.A0Z;
        C8B r3 = new C8B(A04(5, 43, 6));
        r5.A9a(A04(62, 3, 18), r4, r3);
        return AdError.internalError(AdError.INTERNAL_ERROR_2006);
    L4:
        if (r8.A14().isEmpty() == true) goto L5;
        return null;
    }

    public static C1F A01(C3780Yn r4, C29761v r5, String r6, JSONObject r7) {
        C1F r3 = null;
        if (r7.has(A04(65, 12, 2)) == true) goto L13;
    L6:
        if (r3 != null) goto L8;
        r3 = FU.A02(r7, r4);
    L8:
        r3.A0a(r6);
        C8T r0 = r5.A01();
        if (r0 == null) goto L11;
        r3.A0W(r0.A06());
    L11:
        return r3;
    L13:
        r3 = C3881b3.A03(r7, r4, true);     // Catch: JSONException -> L12
        r3.A0e(true);     // Catch: JSONException -> L12
        r3.A0b(A04(96, 12, 17));     // Catch: JSONException -> L12
        goto L6
    }

    public static /* synthetic */ InterfaceC29621h A02(C29631i r0) {
        return r0.A04;
    }

    private C30856c A03(C3780Yn r2) {
        C30856c r0 = this.A00;
        if (r0 == null) goto L6;
        return r0;
    L6:
        return new C30856c(r2);
    }

    public static /* synthetic */ ArrayList A05(C29631i r0) {
        return r0.A02;
    }

    public static /* synthetic */ void A07(C29631i r0, C3780Yn r1, EnumSet r2, C3881b3 r3, AbstractC3883b5 r4, int r5, InterfaceC29621h r6) {
        r0.A0A(r1, r2, r3, r4, r5, r6);
    }

    private void A08(C3780Yn r11, FU r12) {
        C29571c playableData = r12.A0x().A0D().A06();
        if (playableData == null) goto L15;
        EnumC3497Nm r0 = playableData.A0A();
    L5:
        A0B(r0);
        C3872au r2 = new C3872au(this);
        C30856c r4 = new C30856c(r11);
        if (C3369Ih.A1n(r11) == true) goto L8;
    L14:
        boolean r8 = false;
    L10:
        if (r8 == false) goto L13;
        AnonymousClass62 unifiedAssetsLoader = new AnonymousClass62(r4, r12.A0V(), r12.A0P(), r12.A0S(), r8, new C3871at(this));
        r4.A0d(new JA(r12.A12(), r11.A09()));
        unifiedAssetsLoader.A0B();
        return;
    L13:
        AbstractC29731s.A02(r11, r12, true, r2);
        return;
    L8:
        if (AnonymousClass62.A0A(r12.A0V()) == false) goto L14;
        r8 = true;
        goto L10
    L15:
        r0 = EnumC3497Nm.A06;
        goto L5
    }

    private void A09(C3780Yn r25, EnumSet<CacheFlag> r26, AbstractC3883b5 r27, int r28, InterfaceC29621h r29) {
        boolean r21 = r27.A0m();
        C30856c r13 = A03(r25);
        r13.A0d(new JA(r27.A12(), r25.A09()));
        if (C3369Ih.A1n(r25) == true) goto L5;
    L50:
        boolean r17 = false;
    L8:
        if (A06[3].length() == 32) goto L52;
        A06[5] = "QkQhg";
        if (r17 == false) goto L13;
        new AnonymousClass62(r13, r27.A0V(), r27.A0P(), r27.A0S(), r17, new C3875ax(this, r25, r21, r27, r29)).A0B();
        return;
    L13:
        String r1 = A04(96, 12, 17);
        String[] r6 = A06;
        String r5 = r6[1];
        String r7 = r6[0];
        if (r5.charAt(24) == r7.charAt(24)) goto L46;
        String[] r8 = A06;
        r8[1] = "jVhVjw8PHVLop7GyU0UYPYiA56KfUjA6";
        r8[0] = "lzrrt2iICm45JkiVqVLOf6p257fg56KP";
        if (r21 == false) goto L18;
    L17:
        C6Y r9 = new C6Y(r27.A0M(), r27.A0S(), r1);
        r9.A04 = true;
        r9.A03 = A04(0, 5, 17);
        r13.A0X(r9);
    L18:
        r13.A0c(new C30836a(r27.A10().A01(), C3551Po.A04, C3551Po.A04, r27.A0S(), A04(96, 12, 17)));
        boolean r12 = r26.contains(CacheFlag.VIDEO);
        int r11 = 0;
        boolean r10 = C3369Ih.A2R(r25, C3585Qw.A03());
        Iterator<C1G> r14 = r27.A14().iterator();
    L20:
        if (r14.hasNext() == false) goto L49;
        C1G adInfo = r14.next();
        C30836a r15 = new C30836a(adInfo.A0D().A07(), AbstractC29691o.A00(adInfo.A0D()), AbstractC29691o.A01(adInfo.A0D()), r27.A0S(), A04(96, 12, 17));
        if (r11 != 0) goto L45;
        r13.A0b(r15);
    L24:
        List<String> r16 = adInfo.A0G().A01();
        String[] r18 = A06;
        String r19 = r18[6];
        String r20 = r18[2];
        if (r19.length() == r20.length()) goto L44;
        String[] r22 = A06;
        r22[1] = "D8Za7DAeUKhUMlH0nChh1nyf5MUepOev";
        r22[0] = "YMJugZMvnGL61TcEtQKO8oN05ixDNSHw";
        Iterator<String> r23 = r16.iterator();
    L27:
        boolean isDSL = r23.hasNext();
        if (isDSL == false) goto L30;
        r13.A0c(new C30836a(r23.next(), -1, -1, r27.A0S(), A04(96, 12, 17)));
        goto L27
    L30:
        if (r12 == false) goto L38;
        if (TextUtils.isEmpty(adInfo.A0D().A08()) == true) goto L38;
        C6Y r110 = new C6Y(adInfo.A0D().A08(), r27.A0S(), A04(96, 12, 17), adInfo.A0D().A05());
        r110.A04 = false;
        if (r11 != 0) goto L40;
        if (r21 == false) goto L39;
        if (r10 == true) goto L39;
        r13.A0X(r110);
    L39:
        r13.A0a(r110);
        goto L38
    L40:
        if (r21 == false) goto L43;
        if (r10 == true) goto L43;
        r13.A0Y(r110);
    L43:
        r13.A0Z(r110);
    L38:
        r11 = r11 + 1;
        goto L20
    L44:
        r23 = r16.iterator();
        goto L27
    L45:
        r13.A0c(r15);
        goto L24
    L49:
        r13.A0W(new C3873av(this, r25, r21, r27, r29), new C6V(r27.A0S(), r1, r28));
        return;
    L46:
        String[] r24 = A06;
        r24[7] = "mMtIDEEqjJJ695eeXDndb9bWh";
        r24[4] = "Ebj8lqyUqzLrB8iZ5jF9tO70n";
        if (r21 == false) goto L18;
    L52:
        throw new RuntimeException();
    L5:
        if (AnonymousClass62.A0A(r27.A0V()) == false) goto L50;
        r17 = true;
        goto L8
    }

    private void A0A(C3780Yn r15, EnumSet<CacheFlag> r16, C3881b3 r17, AbstractC3883b5 r18, int r19, InterfaceC29621h r20) {
        A09(r15, r16, r18, r19, new C3877az(this, r15, r18, r17, r19, r20, r16));
    }

    private void A0B(EnumC3497Nm r1) {
        this.A01 = r1;
    }

    private boolean A0C(C3780Yn r6, AbstractC3883b5 r7) {
        AdError r4 = A00(r6, r7);
        if (r4 == null) goto L10;
        InterfaceC29621h r3 = this.A04;
        String[] r2 = A06;
        String r1 = r2[1];
        String r5 = r2[0];
        if (r1.charAt(24) != r5.charAt(24)) goto L7;
        String[] r8 = A06;
        r8[1] = "Dm6wm58uJ8qXwjtNx8Vtzbsb5Jkw9mit";
        r8[0] = "fLwuuFNg4tiwPdo6hP9t6x3v5l5Hcavg";
        r3.AAe(r4);
        return true;
    L7:
        throw new RuntimeException();
    L10:
        return false;
    }

    public final C1F A0D() {
        return this.A03;
    }

    public final KB A0E() {
        if (this.A03.A0j() == true) goto L5;
        AbstractC3883b5 r3 = (AbstractC3883b5) this.A03;
        String[] r2 = A06;
        String r1 = r2[6];
        String r0 = r2[2];
        if (r1.length() == r0.length()) goto L17;
        A06[3] = "f4kXngrP8CD5dz";
        if (r3.A0m() == false) goto L13;
        return KB.A06;
    L13:
        if (r3.A14().size() <= 1) goto L21;
        KB r4 = KB.A0A;
        String[] r5 = A06;
        String r6 = r5[7];
        String r7 = r5[4];
        if (r6.length() != r7.length()) goto L17;
        A06[3] = "ny";
        return r4;
    L21:
        if (r3.A0x().A0D().A06() == null) goto L28;
        KB r8 = KB.A0C;
        String[] r9 = A06;
        String r10 = r9[6];
        String r11 = r9[2];
        if (r10.length() == r11.length()) goto L27;
        A06[3] = "JH";
        return r8;
    L27:
        throw new RuntimeException();
    L28:
        boolean r12 = A0L(r3);
        if (A06[3].length() == 32) goto L34;
        String[] r13 = A06;
        r13[1] = "93R6MUXHMTxUt8WfLt1oZ3ea5zubl3sl";
        r13[0] = "9xXPI1nVQC4CSUB4soKlPH985bh9DAt9";
        if (r12 == false) goto L38;
    L33:
        return KB.A0D;
    L38:
        return KB.A0B;
    L34:
        A06[3] = "ySAy4b6nQ";
        if (r12 == false) goto L38;
    L17:
        throw new RuntimeException();
    L5:
        return KB.A04;
    }

    public final EnumC3497Nm A0F() {
        return this.A01;
    }

    public final String A0G() {
        if (this.A03.A0j() == false) goto L7;
        return ((C3881b3) this.A03).A0y();
    L7:
        return ((AbstractC3883b5) this.A03).A12();
    }

    public final void A0H() {
        this.A04.AGm();
    }

    public final void A0I(Intent r4, RewardData r5, String r6) {
        this.A03.A0Y(r5);
        this.A03.A0c(r6);
        if (A0D().A0j() == false) goto L5;
        r4.putExtra(A04(77, 19, 19), this.A03);
    L5:
        r4.putExtra(A04(48, 14, 94), this.A03);
    }

    public final boolean A0K() {
        return this.A03.A0g();
    }

    public final boolean A0L(AbstractC3883b5 r2) {
        return !TextUtils.isEmpty(r2.A0x().A0D().A08());
    }
}
