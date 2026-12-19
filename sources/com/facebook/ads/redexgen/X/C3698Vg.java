package com.facebook.ads.redexgen.X;

import android.os.ConditionVariable;
import android.util.Log;
import com.google.android.gms.location.LocationRequest;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.TreeSet;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3698Vg implements HK {
    public static boolean A06;
    public static byte[] A07;
    public static String[] A08;
    public static final HashSet<File> A09 = null;
    public long A00;
    public boolean A01;
    public final InterfaceC3700Vi A02;
    public final HS A03;
    public final File A04;
    public final HashMap<String, ArrayList<HJ>> A05;

    public static String A03(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A07, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 90);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A06() {
        String[] r2 = A08;
        String r1 = r2[1];
        String r3 = r2[2];
        if (r1.charAt(16) != r3.charAt(16)) goto L5;
        A08[3] = "N0vjWbyGqBS98Run3kOI6tTmnpu8bGoB";
        A07 = new byte[]{67, 108, 109, 118, 106, 103, 112, 34, 81, 107, 111, 114, 110, 103, 65, 99, 97, 106, 103, 34, 107, 108, 113, 118, 99, 108, 97, 103, 34, 119, 113, 103, 113, 34, 118, 106, 103, 34, 100, 109, 110, 102, 103, 112, 56, 34, 48, 10, 14, 19, 15, 6, 32, 2, 0, 11, 6, 121, 67, 71, 90, 70, 79, 105, 75, 73, 66, 79, 4, 67, 68, 67, 94, 67, 75, 70, 67, 80, 79, 2, 3, 96, 71, 92, 65, 90, 93, 84, 19, 90, 93, 87, 86, 75, 19, 85, 90, 95, 86, 19, 85, 82, 90, 95, 86, 87, 20, 22, 20, 31, 18, 19, 40, 20, 24, 25, 3, 18, 25, 3, 40, 30, 25, 19, 18, 15, 89, 18, 15, 30};
        return;
    L5:
        throw new RuntimeException();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.HK
    public final synchronized void A4N(File r9) throws HI {
        monitor-enter(this);
        boolean r7 = true;
        if (this.A01 == true) goto L6;
        boolean r0 = true;
    L7:
        AbstractC3336Ha.A04(r0);     // Catch: Throwable -> L29
        C3697Vf r6 = C3697Vf.A00(r9, this.A03);     // Catch: Throwable -> L29
        if (r6 == null) goto L10;
        boolean r1 = true;
    L11:
        AbstractC3336Ha.A04(r1);     // Catch: Throwable -> L29
        HR r5 = this.A03.A09(r6.A04);     // Catch: Throwable -> L29
        AbstractC3336Ha.A01(r5);     // Catch: Throwable -> L29
        AbstractC3336Ha.A04(r5.A0D());     // Catch: Throwable -> L29
        if (r9.exists() == true) goto L16;
        monitor-exit(this);
        return;
    L16:
        if (r9.length() != 0) goto L20;
        r9.delete();     // Catch: Throwable -> L29
        monitor-exit(this);
        return;
    L20:
        long r4 = HV.A00(r5.A05());     // Catch: Throwable -> L29
        if (r4 != (-1)) goto L23;
    L25:
        A0A(r6);     // Catch: Throwable -> L29
        this.A03.A0G();     // Catch: Throwable -> L29
        notifyAll();     // Catch: Throwable -> L29
        monitor-exit(this);
        return;
    L23:
        if ((r6.A02 + r6.A01) > r4) goto L26;
    L24:
        AbstractC3336Ha.A04(r7);     // Catch: Throwable -> L29
        goto L25
    L26:
        r7 = false;
        goto L24
    L10:
        r1 = false;
        goto L11
    L6:
        r0 = false;
    L29:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.HK
    public final synchronized NavigableSet<HO> A6H(String r3) {
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L4:
        if (this.A01 == true) goto L6;
        boolean r0 = true;
    L7:
        AbstractC3336Ha.A04(r0);     // Catch: Throwable -> L15
        HR r1 = this.A03.A09(r3);     // Catch: Throwable -> L15
        if (r1 != null) goto L10;
    L11:
        TreeSet r2 = new TreeSet();     // Catch: Throwable -> L15
    L13:
        monitor-exit(this);
        return r2;
    L10:
        if (r1.A0C() == true) goto L11;
        r2 = new TreeSet(r1.A08());     // Catch: Throwable -> L15
        goto L13
    L6:
        r0 = false;
        goto L7
    }

    static {
        A08 = new String[]{"PZs3vIZtp1syVhF", "iN5G7Jyo65HiG11v5U3JAI3rcjEJu9Fh", "jWadhCo9gqYR1xuZ5eOebDdRLwIuwzoe", "5aVgPmkb9WO9SFxkSTOlcah0CKuDVehn", "Qok3N", "7mg38N8lomez8u4EtBpwlNJo", "Crj8XVI7aaG6XCZYe", "vguL8XPuWTEOQDWRTomV5"};
        A06();
        A09 = new HashSet();
    }

    public C3698Vg(File r3, InterfaceC3700Vi r4) {
        this(r3, r4, null, false);
    }

    public C3698Vg(File r5, InterfaceC3700Vi r6, HS r7) {
        if (A0D(r5) == false) goto L7;
        this.A04 = r5;
        this.A02 = r6;
        this.A03 = r7;
        this.A05 = new HashMap();
        ConditionVariable r3 = new ConditionVariable();
        new HX(this, A03(57, 24, 112), r3).start();
        r3.block();
        return;
    L7:
        throw new IllegalStateException(A03(0, 46, 88) + r5);
    }

    public C3698Vg(File r2, InterfaceC3700Vi r3, byte[] r4, boolean r5) {
        this(r2, r3, new HS(r2, r4, r5));
    }

    private C3697Vf A00(String r5, long r6) throws HI {
        HR r2 = this.A03.A09(r5);
        if (r2 != null) goto L10;
        C3697Vf r3 = C3697Vf.A02(r5, r6);
        if (A08[7].length() == 15) goto L9;
        A08[3] = "R7TEvDOiyk4OKBf9PsOT39P5pIR22NMD";
        return r3;
    L9:
        throw new RuntimeException();
    L10:
        C3697Vf span = r2.A06(r6);
        if (span.A05 == false) goto L15;
        if (span.A03.exists() == true) goto L15;
        A05();
    L15:
        return span;
    }

    private final synchronized C3697Vf A01(String r2, long r3) throws InterruptedException, HI {
        monitor-enter(this);
    L12:
        C3697Vf span = A02(r2, r3);     // Catch: Throwable -> L9
        if (span != null) goto L7;
        wait();     // Catch: Throwable -> L9
        goto L12
    L7:
        monitor-exit(this);
        return span;
    L9:
        th = move-exception;
        throw th;
    }

    private final synchronized C3697Vf A02(String r5, long r6) throws HI {
        monitor-enter(this);
    L20:
        th = move-exception;
        throw th;
    L4:
        if (this.A01 == true) goto L6;
        boolean r0 = true;
    L7:
        AbstractC3336Ha.A04(r0);     // Catch: Throwable -> L20
        C3697Vf r2 = A00(r5, r6);     // Catch: Throwable -> L20
        if (r2.A05 == false) goto L12;
        C3697Vf cacheSpan = this.A03.A09(r5).A07(r2);     // Catch: Throwable -> L20
        A0C(r2, cacheSpan);     // Catch: Throwable -> L20
        monitor-exit(this);
        return cacheSpan;
    L12:
        HR r1 = this.A03.A0A(r5);     // Catch: Throwable -> L20
        if (r1.A0D() == true) goto L17;
        r1.A0B(true);     // Catch: Throwable -> L20
        monitor-exit(this);
        return r2;
    L17:
        monitor-exit(this);
        return null;
    L6:
        r0 = false;
        goto L7
    }

    private void A04() {
        if (this.A04.exists() == true) goto L6;
        this.A04.mkdirs();
        return;
    L6:
        this.A03.A0E();
        File[] r8 = this.A04.listFiles();
        if (r8 != null) goto L9;
        return;
    L9:
        int r7 = r8.length;
        int r6 = 0;
    L10:
        if (r6 >= r7) goto L21;
        File r5 = r8[r6];
        if (r5.getName().equals(A03(106, 24, 45)) == true) goto L13;
        if (r5.length() <= 0) goto L19;
        C3697Vf r0 = C3697Vf.A00(r5, this.A03);
    L17:
        if (r0 == null) goto L20;
        A0A(r0);
        goto L13
    L20:
        r5.delete();
        goto L13
    L19:
        r0 = null;
    L13:
        r6 = r6 + 1;
        goto L10
    L21:
        this.A03.A0F();
        this.A03.A0G();     // Catch: HI -> L23
        return;
    L23:
        e = move-exception;
        Log.e(A03(46, 11, 57), A03(81, 25, LocationRequest.PRIORITY_NO_POWER), e);
    }

    private void A05() throws HI {
        ArrayList r4 = new ArrayList();
        Iterator<HR> r3 = this.A03.A0D().iterator();
    L4:
        if (r3.hasNext() == false) goto L11;
        Iterator<C3697Vf> r2 = r3.next().A08().iterator();
    L7:
        if (r2.hasNext() == false) goto L4;
        C3697Vf r1 = r2.next();
        if (r1.A03.exists() == true) goto L7;
        r4.add(r1);
        goto L7
    L11:
        int r5 = 0;
    L13:
        if (r5 >= r4.size()) goto L15;
        A08((HO) r4.get(r5), false);
        r5 = r5 + 1;
        goto L13
    L15:
        this.A03.A0F();
        this.A03.A0G();
    }

    private void A07(HO r4) {
        ArrayList<HJ> r2 = this.A05.get(r4.A04);
        if (r2 == null) goto L7;
        int i = r2.size() - 1;
    L5:
        if (i < 0) goto L7;
        r2.get(i).ADC(this, r4);
        i = i - 1;
    L7:
        this.A02.ADC(this, r4);
    }

    private void A08(HO r6, boolean r7) throws HI {
        HR r4 = this.A03.A09(r6.A04);
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.A0E(r6) == false) goto L17;
        this.A00 -= r6.A01;
        if (r7 == true) goto L15;
    L13:
        A07(r6);
        return;
    L15:
        this.A03.A0H(r4.A03);     // Catch: Throwable -> L10
        this.A03.A0G();     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        A07(r6);
        throw th;
    }

    public static /* synthetic */ void A09(C3698Vg r0) {
        r0.A04();
    }

    private void A0A(C3697Vf r5) {
        this.A03.A0A(r5.A04).A09(r5);
        this.A00 += r5.A01;
        A0B(r5);
    }

    private void A0B(C3697Vf r4) {
        ArrayList<HJ> r2 = this.A05.get(r4.A04);
        if (r2 == null) goto L7;
        int i = r2.size() - 1;
    L5:
        if (i < 0) goto L7;
        r2.get(i).ADB(this, r4);
        i = i - 1;
    L7:
        this.A02.ADB(this, r4);
    }

    private void A0C(C3697Vf r6, HO r7) {
        ArrayList<HJ> r3 = this.A05.get(r6.A04);
        if (r3 == null) goto L11;
        int r4 = r3.size();
        String[] r2 = A08;
        if (r2[1].charAt(16) != r2[2].charAt(16)) goto L7;
        String[] r5 = A08;
        r5[0] = "YjLi8Ea68WiaTq3";
        r5[4] = "ACi8R";
        int r0 = r4 - 1;
    L9:
        if (r0 < 0) goto L11;
        r3.get(r0).ADD(this, r6, r7);
        r0 = r0 - 1;
        goto L9
    L7:
        throw new RuntimeException();
    L11:
        this.A02.ADD(this, r6, r7);
    }

    public static synchronized boolean A0D(File r3) {
        monitor-enter(C3698Vg.class);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (A06 == false) goto L9;
        monitor-exit(C3698Vg.class);
        return true;
    L9:
        boolean r0 = A09.add(r3.getAbsoluteFile());     // Catch: Throwable -> L12
        monitor-exit(C3698Vg.class);
        return r0;
    }

    @Override // com.facebook.ads.redexgen.X.HK
    public final synchronized void A3a(String r2, HW r3) throws HI {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.A01 == true) goto L6;
        boolean r0 = true;
    L7:
        AbstractC3336Ha.A04(r0);     // Catch: Throwable -> L10
        this.A03.A0I(r2, r3);     // Catch: Throwable -> L10
        this.A03.A0G();     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L6:
        r0 = false;
        goto L7
    }

    @Override // com.facebook.ads.redexgen.X.HK
    public final synchronized long A6F() {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.A01 == true) goto L6;
        boolean r0 = true;
    L7:
        AbstractC3336Ha.A04(r0);     // Catch: Throwable -> L10
        long r1 = this.A00;     // Catch: Throwable -> L10
        monitor-exit(this);
        return r1;
    L6:
        r0 = false;
        goto L7
    }

    @Override // com.facebook.ads.redexgen.X.HK
    public final synchronized long A6G(String r3, long r4, long r6) {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (this.A01 == true) goto L6;
        boolean r0 = true;
    L7:
        AbstractC3336Ha.A04(r0);     // Catch: Throwable -> L13
        HR cachedContent = this.A03.A09(r3);     // Catch: Throwable -> L13
        if (cachedContent == null) goto L10;
        long r1 = cachedContent.A04(r4, r6);     // Catch: Throwable -> L13
    L11:
        monitor-exit(this);
        return r1;
    L10:
        r1 = -r6;
        goto L11
    L6:
        r0 = false;
        goto L7
    }

    @Override // com.facebook.ads.redexgen.X.HK
    public final synchronized long A6W(String r3) {
        monitor-enter(this);
        long r0 = HV.A00(A6X(r3));     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.facebook.ads.redexgen.X.HK
    public final synchronized HU A6X(String r2) {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.A01 == true) goto L6;
        boolean r0 = true;
    L7:
        AbstractC3336Ha.A04(r0);     // Catch: Throwable -> L10
        HU r1 = this.A03.A0B(r2);     // Catch: Throwable -> L10
        monitor-exit(this);
        return r1;
    L6:
        r0 = false;
        goto L7
    }

    @Override // com.facebook.ads.redexgen.X.HK
    public final synchronized void AEZ(HO r5) {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.A01 == true) goto L6;
        boolean r0 = true;
    L7:
        AbstractC3336Ha.A04(r0);     // Catch: Throwable -> L10
        HR r2 = this.A03.A09(r5.A04);     // Catch: Throwable -> L10
        AbstractC3336Ha.A01(r2);     // Catch: Throwable -> L10
        AbstractC3336Ha.A04(r2.A0D());     // Catch: Throwable -> L10
        r2.A0B(false);     // Catch: Throwable -> L10
        this.A03.A0H(r2.A03);     // Catch: Throwable -> L10
        notifyAll();     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L6:
        r0 = false;
        goto L7
    }

    @Override // com.facebook.ads.redexgen.X.HK
    public final synchronized void AF9(HO r3) throws HI {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.A01 == true) goto L6;
        boolean r0 = true;
    L7:
        AbstractC3336Ha.A04(r0);     // Catch: Throwable -> L10
        A08(r3, true);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L6:
        r0 = false;
        goto L7
    }

    @Override // com.facebook.ads.redexgen.X.HK
    public final synchronized void AFx(String r2, long r3) throws HI {
        monitor-enter(this);
        HW mutations = new HW();     // Catch: Throwable -> L6
        HV.A05(mutations, r3);     // Catch: Throwable -> L6
        A3a(r2, mutations);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.facebook.ads.redexgen.X.HK
    public final synchronized File AGT(String r10, long r11, long r13) throws HI {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (this.A01 == true) goto L6;
        boolean r0 = true;
    L7:
        AbstractC3336Ha.A04(r0);     // Catch: Throwable -> L13
        HR r1 = this.A03.A09(r10);     // Catch: Throwable -> L13
        AbstractC3336Ha.A01(r1);     // Catch: Throwable -> L13
        AbstractC3336Ha.A04(r1.A0D());     // Catch: Throwable -> L13
        if (this.A04.exists() == true) goto L10;
        this.A04.mkdirs();     // Catch: Throwable -> L13
        A05();     // Catch: Throwable -> L13
    L10:
        this.A02.ADE(this, r10, r11, r13);     // Catch: Throwable -> L13
        File r2 = C3697Vf.A04(this.A04, r1.A02, r11, System.currentTimeMillis());     // Catch: Throwable -> L13
        monitor-exit(this);
        return r2;
    L6:
        r0 = false;
        goto L7
    }

    @Override // com.facebook.ads.redexgen.X.HK
    public final /* bridge */ /* synthetic */ HO AGV(String r2, long r3) throws InterruptedException, HI {
        return A01(r2, r3);
    }

    @Override // com.facebook.ads.redexgen.X.HK
    public final /* bridge */ /* synthetic */ HO AGW(String r2, long r3) throws HI {
        return A02(r2, r3);
    }
}
