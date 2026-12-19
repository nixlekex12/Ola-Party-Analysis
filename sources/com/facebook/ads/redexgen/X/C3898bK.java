package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3898bK implements InterfaceC29400k, InterfaceC29440p {
    public static byte[] A0C;
    public static String[] A0D;
    public static final String A0E = null;
    public int A00;
    public AnonymousClass14 A01;
    public AnonymousClass15 A02;
    public AnonymousClass16 A03;
    public JO A04;
    public List<V2> A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public final C3780Yn A0A;
    public final String A0B;

    public static String A02(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0C, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 106);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A04() {
        A0C = new byte[]{124, 89, 92, 77, 73, 88, 79, 29, 92, 81, 79, 88, 92, 89, 68, 29, 81, 82, 92, 89, 88, 89, 29, 89, 92, 73, 92, 93, 114, 119, 125, 117, 62, 118, 127, 110, 110, 123, 112, 123, 122, 62, 113, 112, 62, 114, 113, 125, 117, 109, 125, 108, 123, 123, 112, 62, 127, 122, 104, 71, 66, 72, 64, 11, 71, 68, 76, 76, 78, 79, 11, 9, 4, 4, 13, 26, 60, 17, 24, 13, 64, 66, 81, 71, 64, 77, 87, 54, 52, 39, 49, 60, 59, 49, 92, 75, 37, 42, 47, 55, 38, 49, 38, 39, 28, 32, 47, 42, 32, 40, 28, 39, 38, 47, 34, 58, 28, 46, 48, 93, 71, 107, 87, 70, 81, 85, 64, 93, 66, 81, 107, 85, 71, 107, 87, 64, 85, 107, 66, 6, 79, 82, 93, 76, 79, 84, 83, 72, 23, 12, 11, 19, 23, 7, 43, 6, 94, 65, 77, 95};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 7 out of bounds for length 7
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private void A06(Map<String, String> r5, Map<String, String> r6) {
        new Handler().postDelayed(new C3899bL(this, r6, A03(r5)), this.A01.A07() * 1000);     // Catch: Exception -> L4
        return;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 9 out of bounds for length 9
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final void A0M(Map<String, String> r8) {
        if (A0R() == true) goto L6;
        return;
    L6:
        if (C3369Ih.A1d(this.A0A) == true) goto L8;
    L15:
        HashMap r5 = new HashMap();
        if (r8 == null) goto L19;
        r5.putAll(r8);
    L19:
        if (this.A01.A0h() == false) goto L21;
        String r3 = String.valueOf(A0E().A04());
        r5.put(A02(87, 7, 63), r3);
        String r4 = String.valueOf(A0E().A03());
        r5.put(A02(80, 7, 73), r4);
    L21:
        String r6 = AdPlacementType.NATIVE.name();
        r5.put(A02(70, 10, 2), r6);
        r5.put(A02(148, 8, 8), this.A0B);
        if (this.A01.A0D() == null) goto L24;
        String r7 = String.valueOf(this.A01.A0D().A0l());
        r5.put(A02(119, 21, 94), r7);
        String r9 = String.valueOf(this.A01.A0D().A0H());
        r5.put(A02(96, 23, 41), r9);
    L24:
        C3780Yn r1 = this.A0A;
        AbstractC29370h r2 = C29380i.A00(r1, r1.A09(), this.A01.A0Y(), this.A01.A0B(), r5, null);
        EnumC29360g r10 = EnumC29360g.A08;
        if (r2 == null) goto L28;
        r10 = r2.A0C();
    L28:
        if ((r2 instanceof C3292Fe) == false) goto L30;
    L31:
        boolean r11 = AbstractC3447Lo.A0e(this.A0A, r10, r5);
        String[] r12 = A0D;
        String r13 = r12[0];
        String r0 = r12[7];
        if (r13.length() == r0.length()) goto L42;
        if (r11 == false) goto L45;
    L34:
        boolean r14 = true;
    L35:
        if (r14 == false) goto L37;
        return;
    L37:
        if (r10 == EnumC29360g.A05) goto L47;
        L4.A02(this.A0A, A02(58, 12, 65));
        AnonymousClass15 r15 = this.A02;
        if (r15 == null) goto L48;
        r15.ACM(this);
        return;
    L48:
        return;
    L47:
        return;
    L45:
        r14 = false;
        goto L35
    L42:
        A0D[2] = "05GUJTBpuf";
        if (r11 == false) goto L45;
    L30:
        if ((r2 instanceof C3294Fg) == false) goto L45;
    L8:
        if (C3448Lp.A03(r8) == false) goto L15;
        String r16 = A0E;
        if (A0D[4].charAt(15) != 'f') goto L12;
        A0D[6] = "D3JUlaax70Z19DqZX7Vx94n8SobUQcIP";
        Log.e(r16, A02(27, 31, 116));
        return;
    L12:
        throw new RuntimeException();
    }

    static {
        A0D = new String[]{"OTBhn", "woE0GsYsDC", "jJJsRhZ6eh", "RbmDZKGZyk", "MbYnCV2deeCvNEpfUSPgn7RvJuamywdV", "va4Mi1JJiq4w08mNkhVxy34L1bzftr4W", "QQZqW8pW387BdDH3gcXSwYVoWAeaIxNz", "E72k8"};
        A04();
        A0E = C3898bK.class.getSimpleName();
    }

    public C3898bK(C3780Yn r2) {
        this(r2, new AnonymousClass14());
    }

    public C3898bK(C3780Yn r2, AnonymousClass14 r3) {
        this.A0B = UUID.randomUUID().toString();
        this.A00 = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
        this.A01 = r3;
        this.A0A = r2;
    }

    public static /* synthetic */ AnonymousClass14 A00(C3898bK r0) {
        return r0.A01;
    }

    public static /* synthetic */ C3780Yn A01(C3898bK r0) {
        return r0.A0A;
    }

    private Map<String, String> A03(Map<String, String> r5) {
        HashMap r3 = new HashMap();
        String r1 = A02(156, 4, 66);
        if (r5.containsKey(r1) == false) goto L5;
        r3.put(r1, r5.get(r1));
    L5:
        String r2 = A02(140, 8, 86);
        if (r5.containsKey(r2) == false) goto L8;
        r3.put(r2, r5.get(r2));
    L8:
        return r3;
    }

    private void A05(AnonymousClass14 r10) {
        if (this.A06 == true) goto L15;
        this.A01 = r10;
        List<AnonymousClass14> r8 = r10.A0f();
        if (r8 != null) goto L7;
    L12:
        this.A06 = true;
        this.A07 = A07();
        return;
    L7:
        if (r8.size() <= 0) goto L12;
        int r7 = r8.size();
        ArrayList r6 = new ArrayList(r7);
        int r5 = 0;
    L9:
        if (r5 >= r7) goto L11;
        C3898bK adapter = new C3898bK(this.A0A);
        adapter.A05(r8.get(r5));
        r6.add(new V2(this.A0A, adapter, null, this.A04));
        r5 = r5 + 1;
        goto L9
    L11:
        this.A05 = r6;
        goto L12
    L15:
        throw new IllegalStateException(A02(0, 27, 87));
    }

    private boolean A07() {
        if (this.A01.A0h() == true) goto L7;
        if (TextUtils.isEmpty(this.A01.A0W()) == true) goto L7;
    L11:
        if (this.A01.A0G() == null) goto L13;
    L14:
        JP r3 = this.A01.A0F();
        if (A0D[2].length() != 10) goto L17;
        A0D[6] = "coz4LHwVNN2LSDndRSBnj9WvwXuRM5HO";
        if (r3 == null) goto L22;
    L23:
        return true;
    L22:
        if (A7e() == AdPlacementType.NATIVE_BANNER) goto L23;
    L18:
        return false;
    L17:
        throw new RuntimeException();
    L13:
        if (this.A01.A0h() == false) goto L18;
    L7:
        if (TextUtils.isEmpty(this.A01.A0T()) == true) goto L18;
        if (this.A01.A0h() == false) goto L18;
        goto L18
    }

    public final int A08() {
        return this.A01.A02();
    }

    public final int A09() {
        return this.A01.A05();
    }

    public final int A0A() {
        int r1 = this.A01.A06();
        if (r1 >= 0) goto L5;
        return 0;
    L5:
        if (r1 > 100) goto L9;
        return r1;
    L9:
        return 0;
    }

    public final int A0B() {
        return this.A00;
    }

    public final int A0C() {
        return this.A01.A08();
    }

    public final int A0D() {
        return this.A01.A09();
    }

    public final AnonymousClass14 A0E() {
        return this.A01;
    }

    public final AnonymousClass15 A0F() {
        return this.A02;
    }

    public final String A0G() {
        return this.A01.A0a();
    }

    public final List<V2> A0H() {
        if (A0R() == true) goto L7;
        return null;
    L7:
        return this.A05;
    }

    public final void A0I() {
        if (this.A09 == true) goto L13;
        String r3 = A0E().A0b();
        if (A0D[2].length() != 10) goto L7;
        A0D[5] = "8ArINtb0xmmgo9NmELWQk3NiIhKYvaDc";
        if (r3 == null) goto L11;
        this.A0A.A09().AE1(r3);
    L11:
        this.A09 = true;
        return;
    L7:
        throw new RuntimeException();
    }

    public final void A0J() {
        List<V2> r0 = this.A05;
        if (r0 == null) goto L22;
        boolean r3 = r0.isEmpty();
        if (A0D[6].charAt(13) != 'D') goto L7;
        A0D[6] = "kj4WnsmCok25qDrlf1kxSYggARLvW33C";
        if (r3 == true) goto L28;
        List<V2> r4 = this.A05;
        if (A0D[2].length() == 10) goto L21;
        Iterator<V2> r5 = r4.iterator();
    L13:
        boolean r6 = r5.hasNext();
        if (A0D[2].length() == 10) goto L18;
        A0D[6] = "0lb5BUzW8n1EJDWyWAqaA7d0lZJNpkzV";
        if (r6 == true) goto L17;
        return;
    L17:
        r5.next().unregisterView();
        goto L13
    L18:
        A0D[5] = "QJQdkpg5cmGOeaue26HVF3aLtsB2qwfM";
        if (r6 == true) goto L17;
        return;
    L21:
        A0D[2] = "wGXHpE1nya";
        r5 = r4.iterator();
        goto L13
    L28:
        return;
    L7:
        throw new RuntimeException();
    }

    public final void A0K(AnonymousClass15 r1) {
        this.A02 = r1;
    }

    public final void A0L(C3780Yn r5, AnonymousClass15 r6, J2 r7, C29761v r8, JO r9) {
        this.A02 = r6;
        this.A04 = r9;
        JSONObject r3 = r8.A03();
        C8T r0 = r8.A01();
        if (r0 == null) goto L9;
        int r1 = r0.A06();
    L5:
        this.A00 = r1;
        A05(AnonymousClass17.A00(r5, r3, LJ.A02(r3, A02(94, 2, 85))));
        if (AbstractC29410l.A06(r5, this, r7) == false) goto L10;
        r5.A0E().A4K();
        r6.ACQ(this, C3386Jb.A00(AdErrorType.NO_FILL));
        return;
    L10:
        if (r6 == null) goto L12;
        r6.ACN(this);
    L12:
        AnonymousClass16 r2 = new AnonymousClass16(r5, this.A0B, this, r6);
        this.A03 = r2;
        r2.A02();
        return;
    L9:
        r1 = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
        goto L5
    }

    public final void A0N(Map<String, String> extraData) {
        this.A0A.A09().A9W(this.A01.A0Y(), extraData);
    }

    public final void A0O(Map<String, String> r6) {
        if (A0R() == true) goto L6;
        return;
    L6:
        if (this.A08 == true) goto L29;
        AnonymousClass15 r0 = this.A02;
        if (r0 == null) goto L10;
        r0.ACO(this);
    L10:
        HashMap r2 = new HashMap();
        if (r6 == null) goto L14;
        r2.putAll(r6);
    L14:
        if (this.A01.A0h() == false) goto L17;
        String r4 = String.valueOf(A0E().A04());
        r2.put(A02(87, 7, 63), r4);
        String r5 = String.valueOf(A0E().A03());
        r2.put(A02(80, 7, 73), r5);
    L17:
        if (TextUtils.isEmpty(A6T()) == true) goto L23;
        if (this.A01.A0h() == true) goto L21;
        this.A0A.A0E().A2k();
        C2O.A00(this.A01.A0Z());
    L21:
        this.A0A.A09().A9g(A6T(), r2);
    L23:
        if (A0T() == false) goto L25;
    L26:
        A06(r6, r2);
    L27:
        this.A08 = true;
        return;
    L25:
        if (A0U() == false) goto L27;
    }

    public final boolean A0P() {
        return true;
    }

    public final boolean A0Q() {
        if (A0R() == true) goto L5;
    L8:
        return false;
    L5:
        if (this.A01.A0B() == null) goto L8;
        return true;
    }

    public final boolean A0R() {
        if (this.A06 == true) goto L5;
    L8:
        return false;
    L5:
        if (this.A07 == false) goto L8;
        return true;
    }

    public final boolean A0S() {
        return this.A01.A0g();
    }

    public final boolean A0T() {
        if (C3369Ih.A1B(this.A0A) == true) goto L5;
    L10:
        return false;
    L5:
        if (A0R() == false) goto L10;
        boolean r3 = this.A01.A0i();
        if (A0D[4].charAt(15) != 'f') goto L9;
        A0D[6] = "hsrOxssvGH6abDOIeI9T6FJFSNjQSl4a";
        if (r3 == false) goto L10;
        return true;
    L9:
        throw new RuntimeException();
    }

    public final boolean A0U() {
        if (C3369Ih.A1B(this.A0A) == true) goto L5;
    L10:
        return false;
    L5:
        if (A0R() == false) goto L10;
        boolean r3 = this.A01.A0j();
        String[] r2 = A0D;
        String r1 = r2[0];
        String r0 = r2[7];
        if (r1.length() != r0.length()) goto L9;
        A0D[2] = "qputmJyOXU";
        if (r3 == false) goto L10;
        return true;
    L9:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29400k
    public final String A6T() {
        return this.A01.A0Y();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29400k
    public final Collection<String> A6n() {
        return A0E().A0e();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29400k
    public final EnumC29390j A7E() {
        return A0E().A0C();
    }

    public AdPlacementType A7e() {
        return AdPlacementType.NATIVE;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29440p
    public final boolean AGd() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29440p
    public final void onDestroy() {
        AnonymousClass16 r0 = this.A03;
        if (r0 == null) goto L6;
        r0.A03();
        return;
    }
}
