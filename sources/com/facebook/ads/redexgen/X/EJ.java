package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class EJ implements Y6 {
    public static byte[] A0M;
    public static String[] A0N;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public C31519c A05;
    public C31709w A06;
    public C31719x A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public final Handler A0C;
    public final Handler A0D;
    public final EI A0E;
    public final AF A0F;
    public final AG A0G;
    public final AbstractC3320Gj A0H;
    public final C3321Gk A0I;
    public final ArrayDeque<C31559g> A0J;
    public final CopyOnWriteArraySet<A0> A0K;
    public final Y5[] A0L;

    public static String A02(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0M, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L11;
        r6[r7] = (byte) ((r6[r7] - r5) - 6);
        if (A0N[6].length() == 15) goto L9;
        String[] r2 = A0N;
        r2[0] = "Q2Fud838jOFv6puDYoQ5JAWfmkdvAH2h";
        r2[3] = "Px66e0ytNEnQno4fNGUkfPLcZSToOlLf";
        r7 = r7 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r6);
    }

    public static void A03() {
        A0M = new byte[]{121, -76, -93, -42, -51, -82, -54, -65, -41, -61, -48, -89, -53, -50, -54, 116, -89, -98, 127, -101, -112, -88, -108, -95, 123, -104, -111, 94, 97, 93, 103, 93, 99, -125, -88, -93, -82, 90, -107, -88, -81, -88, -92, -74, -88, 99, -97, -101, 94, -103, -14, -28, -28, -22, -45, -18, -97, -24, -26, -19, -18, -15, -28, -29, -97, -31, -28, -30, -32, -12, -14, -28, -97, -32, -19, -97, -32, -29, -97, -24, -14, -97, -17, -21, -32, -8, -24, -19, -26};
    }

    static {
        A0N = new String[]{"m3Tqgcaf5Zwh2KVI4lshI8Y9OWjAyKiW", "grdEJ2UvF2rVdGgR2IFX1R9SZI3Oow9U", "adSXB2DteQqbyu8FZt3lmhGSn0N0giaq", "NRdDTd6ed3Jg0yXdfuAl28VADrUF9IBW", "O75rLRuL5gqpexSF7Nk4cqg8fxEEp65Y", "atjqzip57QIi0KmRPtssGorCsXfOnHh4", "4ftStqMBHRnBf64I9Tdbb6", "F7xqVaNkoKYb3tQw5W1HE7EtQtFRVx9Y"};
        A03();
    }

    public EJ(Y5[] r20, AbstractC3320Gj r21, InterfaceC31659r r22, InterfaceC3339Hd r23) {
        Log.i(A02(2, 13, 88), A02(33, 5, 52) + Integer.toHexString(System.identityHashCode(this)) + A02(0, 2, 83) + A02(15, 18, 41) + A02(47, 3, 56) + IF.A04 + A02(46, 1, 60));
        if (r20.length <= 0) goto L11;
        boolean r0 = true;
    L5:
        AbstractC3336Ha.A04(r0);
        this.A0L = (Y5[]) AbstractC3336Ha.A01(r20);
        this.A0H = (AbstractC3320Gj) AbstractC3336Ha.A01(r21);
        this.A0A = false;
        this.A03 = 0;
        this.A0B = false;
        this.A0K = new CopyOnWriteArraySet();
        C3321Gk r7 = new C3321Gk(new AB[r20.length], new InterfaceC3317Gg[r20.length], null);
        this.A0I = r7;
        this.A0G = new AG();
        this.A0F = new AF();
        this.A07 = C31719x.A04;
        if (Looper.myLooper() == null) goto L10;
        final Looper r1 = Looper.myLooper();
    L8:
        Handler r12 = new HandlerC31549f(this, r1);
        this.A0C = r12;
        this.A06 = new C31709w(AH.A01, 0, TrackGroupArray.A04, r7);
        this.A0J = new ArrayDeque();
        EI r4 = new EI(r20, r21, r7, r22, this.A0A, this.A03, this.A0B, r12, this, r23);
        this.A0E = r4;
        this.A0D = new Handler(r4.A0w());
        return;
    L10:
        r1 = Looper.getMainLooper();
        goto L8
    L11:
        r0 = false;
        goto L5
    }

    private long A00(long r6) {
        long r3 = C9W.A01(r6);
        if (this.A06.A04.A01() == true) goto L6;
        this.A06.A03.A09(this.A06.A04.A02, this.A0F);
        long positionMs = this.A0F.A08();
        return r3 + positionMs;
    L6:
        return r3;
    }

    private C31709w A01(boolean r17, boolean r18, int r19) {
        if (r17 == false) goto L24;
        this.A01 = 0;
        this.A00 = 0;
        this.A04 = 0;
    L6:
        if (r18 == false) goto L23;
        AH r5 = AH.A01;
    L9:
        if (A0N[1].charAt(17) == 'a') goto L26;
        String[] r3 = A0N;
        r3[0] = "HCeOoliCNtIhqJVVEoV7ODJTUFyfMCgc";
        r3[3] = "jOBrxCepwz9IOjYxDZZOtd2HpuVunHZu";
        if (r18 == false) goto L22;
        Object r6 = null;
    L13:
        C3276Eo r7 = this.A06.A04;
        long r8 = this.A06.A02;
        long r10 = this.A06.A01;
        if (r18 == false) goto L21;
        TrackGroupArray r14 = TrackGroupArray.A04;
    L16:
        if (r18 == false) goto L20;
        C3321Gk r15 = this.A0I;
    L19:
        return new C31709w(r5, r6, r7, r8, r10, r19, false, r14, r15);
    L20:
        r15 = this.A06.A06;
        goto L19
    L21:
        r14 = this.A06.A05;
        goto L16
    L22:
        r6 = this.A06.A07;
        goto L13
    L26:
        throw new RuntimeException();
    L23:
        r5 = this.A06.A03;
        goto L9
    L24:
        this.A01 = A6g();
        this.A00 = A07();
        this.A04 = A6d();
        goto L6
    }

    private void A04(C31709w r14, int r15, boolean r16, int r17) {
        C31709w r7 = r14;
        int r0 = this.A02 - r15;
        this.A02 = r0;
        if (r0 == 0) goto L5;
        return;
    L5:
        if (r7.A02 != (-9223372036854775807L)) goto L8;
        r7 = r7.A04(r7.A04, 0, r7.A01);
    L8:
        if (this.A06.A03.A0E() == false) goto L12;
        if (this.A08 == true) goto L12;
    L15:
        if (this.A08 == false) goto L19;
        int r10 = 0;
    L17:
        boolean r11 = this.A09;
        this.A08 = false;
        this.A09 = false;
        A05(r7, r16, r17, r10, r11, false);
        return;
    L19:
        r10 = 2;
    L12:
        if (r7.A03.A0E() == false) goto L15;
        this.A00 = 0;
        this.A01 = 0;
        this.A04 = 0;
        goto L15
    }

    private void A05(final C31709w r15, final boolean r16, final int r17, final int r18, final boolean r19, final boolean r20) {
        boolean r1 = !this.A0J.isEmpty();
        ArrayDeque<C31559g> r0 = this.A0J;
        final C31709w r5 = this.A06;
        final CopyOnWriteArraySet<A0> r6 = this.A0K;
        final AbstractC3320Gj r7 = this.A0H;
        final boolean r12 = this.A0A;
        r0.addLast((C31559g) new C31559g(r15, r5, r6, r7, r16, r17, r18, r19, r12, r20));
        this.A06 = r15;
        if (r1 == false) goto L6;
        return;
    L6:
        if (this.A0J.isEmpty() == true) goto L8;
        this.A0J.peekFirst().A00();
        this.A0J.removeFirst();
        goto L6
    }

    private boolean A06() {
        if (this.A06.A03.A0E() == false) goto L5;
    L6:
        return true;
    L5:
        if (this.A02 > 0) goto L6;
        return false;
    }

    public final int A07() {
        if (A06() == false) goto L7;
        return this.A00;
    L7:
        return this.A06.A04.A02;
    }

    public final void A08(int r3) {
        A09(r3, -9223372036854775807L);
    }

    public final void A09(int r13, long r14) {
        AH r6 = this.A06.A03;
        if (r13 < 0) goto L40;
        if (r6.A0E() == false) goto L7;
    L8:
        this.A09 = true;
        this.A02++;
        boolean r4 = A0B();
        String[] r2 = A0N;
        if (r2[7].charAt(11) != r2[2].charAt(11)) goto L11;
        String[] r3 = A0N;
        r3[0] = "5JrPhprFhX8le0yHjhtYDABd6qn7MJv2";
        r3[3] = "AcgEDj7anvk4CRi6YuD76A9KphiljDlH";
        if (r4 == false) goto L16;
        Log.w(A02(2, 13, 88), A02(50, 39, 121));
        this.A0C.obtainMessage(0, 1, -1, this.A06).sendToTarget();
        return;
    L16:
        this.A01 = r13;
        if (r6.A0E() == false) goto L28;
        if (r14 != (-9223372036854775807L)) goto L26;
        long r0 = 0;
    L21:
        this.A04 = r0;
        this.A00 = 0;
    L22:
        this.A0E.A0y(r6, r13, C9W.A00(r14));
        Iterator<A0> r1 = this.A0K.iterator();
    L24:
        if (r1.hasNext() == false) goto L36;
        r1.next().ACh(1);
        goto L24
    L36:
        return;
    L26:
        r0 = r14;
        goto L21
    L28:
        if (r14 != (-9223372036854775807L)) goto L33;
        AG r5 = this.A0G;
        String[] r7 = A0N;
        if (r7[0].charAt(24) == r7[3].charAt(24)) goto L11;
        A0N[5] = "nEFnc7B5wfhj7ivnhhzsBLpbkebEETny";
        long r10 = r6.A0B(r13, r5).A01();
    L32:
        Pair<Integer, Long> r8 = r6.A07(this.A0G, this.A0F, r13, r10);
        this.A04 = C9W.A01(r10);
        this.A00 = ((Integer) r8.first).intValue();
        goto L22
    L33:
        r10 = C9W.A00(r14);
        if (A0N[5].charAt(0) == 'S') goto L38;
        String[] r9 = A0N;
        r9[0] = "wxFThwrlUUeaJzWEA8zt6g3O6WvT4NEY";
        r9[3] = "Cn8KVFPYAIX7JaaKfRlHGvTkFrF10J5Z";
        goto L32
    L38:
        throw new RuntimeException();
    L11:
        throw new RuntimeException();
    L7:
        if (r13 < r6.A01()) goto L8;
    L40:
        throw new C31649q(r6, r13, r14);
    }

    public final void A0A(Message r7) {
        switch(r7.what) {
            case 0: goto L24;
            case 1: goto L18;
            case 2: goto L6;
            default: goto L5;
        };
    L6:
        C31519c r4 = (C31519c) r7.obj;
        this.A05 = r4;
        String[] r2 = A0N;
        String r1 = r2[0];
        String r3 = r2[3];
        if (r1.charAt(24) == r3.charAt(24)) goto L17;
        A0N[6] = "4yvjfA5Kw";
        Iterator<A0> r5 = this.A0K.iterator();
    L9:
        boolean r6 = r5.hasNext();
        if (A0N[6].length() == 15) goto L15;
        String[] r8 = A0N;
        r8[0] = "M6bFWga7XOh4Nv4psw4qaL9KmcGoAikz";
        r8[3] = "g5TiVjLanBSgFn2xszzFJfFzrFRrWctq";
        if (r6 == false) goto L34;
        r5.next().ACd(r4);
        goto L9
    L34:
        return;
    L15:
        throw new RuntimeException();
    L17:
        throw new RuntimeException();
    L18:
        C31719x r9 = (C31719x) r7.obj;
        C31719x playbackParameters = this.A07;
        if (playbackParameters.equals(r9) == true) goto L33;
        this.A07 = r9;
        Iterator<A0> r10 = this.A0K.iterator();
    L22:
        if (r10.hasNext() == false) goto L35;
        r10.next().ACb(r9);
        goto L22
    L35:
        return;
    L33:
        return;
    L24:
        C31709w r11 = (C31709w) r7.obj;
        int r12 = r7.arg1;
        if (r7.arg2 == (-1)) goto L29;
        boolean r13 = true;
    L27:
        A04(r11, r12, r13, r7.arg2);
        return;
    L29:
        r13 = false;
        goto L27
    L5:
        throw new IllegalStateException();
    }

    public final boolean A0B() {
        if (A06() == false) goto L5;
    L8:
        return false;
    L5:
        if (this.A06.A04.A01() == false) goto L8;
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.A5
    public final void A3Q(A0 r2) {
        this.A0K.add(r2);
    }

    @Override // com.facebook.ads.redexgen.X.Y6
    public final A8 A4f(A7 r8) {
        return new A8(this.A0E, r8, this.A06.A03, A6g(), this.A0D);
    }

    @Override // com.facebook.ads.redexgen.X.A5
    public final int A6B() {
        long r7 = A6C();
        long r5 = A6q();
        if (r7 != (-9223372036854775807L)) goto L5;
        return 0;
    L5:
        if (r5 != (-9223372036854775807L)) goto L8;
        return 0;
    L8:
        if (r5 != 0) goto L13;
        return 100;
    L13:
        return IF.A06((int) ((100 * r7) / r5), 0, 100);
    }

    @Override // com.facebook.ads.redexgen.X.A5
    public final long A6C() {
        if (A06() == false) goto L7;
        return this.A04;
    L7:
        return A00(this.A06.A09);
    }

    @Override // com.facebook.ads.redexgen.X.A5
    public final long A6Y() {
        if (A0B() == false) goto L11;
        this.A06.A03.A09(this.A06.A04.A02, this.A0F);
        AF r3 = this.A0F;
        if (A0N[4].charAt(19) == 'z') goto L9;
        A0N[4] = "eLr0wKhVkEyrTiyBT4e5CdZ3SmFaaZ0Y";
        return r3.A08() + C9W.A01(this.A06.A01);
    L9:
        throw new RuntimeException();
    L11:
        return A6d();
    }

    @Override // com.facebook.ads.redexgen.X.A5
    public final int A6a() {
        if (A0B() == true) goto L5;
        return -1;
    L5:
        return this.A06.A04.A00;
    }

    @Override // com.facebook.ads.redexgen.X.A5
    public final int A6b() {
        if (A0B() == true) goto L5;
        return -1;
    L5:
        return this.A06.A04.A01;
    }

    @Override // com.facebook.ads.redexgen.X.A5
    public final long A6d() {
        if (A06() == false) goto L7;
        return this.A04;
    L7:
        return A00(this.A06.A0A);
    }

    @Override // com.facebook.ads.redexgen.X.A5
    public final AH A6f() {
        return this.A06.A03;
    }

    @Override // com.facebook.ads.redexgen.X.A5
    public final int A6g() {
        if (A06() == false) goto L11;
        int r3 = this.A01;
        if (A0N[4].charAt(19) == 'z') goto L9;
        A0N[6] = "IPV6VHeKuNfhgMSHvhaXB";
        return r3;
    L9:
        throw new RuntimeException();
    L11:
        return this.A06.A03.A09(this.A06.A04.A02, this.A0F).A00;
    }

    @Override // com.facebook.ads.redexgen.X.A5
    public final long A6q() {
        AH r2 = this.A06.A03;
        if (r2.A0E() == false) goto L7;
        return -9223372036854775807L;
    L7:
        if (A0B() == false) goto L11;
        C3276Eo r3 = this.A06.A04;
        r2.A09(r3.A02, this.A0F);
        return C9W.A01(this.A0F.A0A(r3.A00, r3.A01));
    L11:
        return r2.A0B(A6g(), this.A0G).A02();
    }

    @Override // com.facebook.ads.redexgen.X.A5
    public final boolean A7g() {
        return this.A0A;
    }

    @Override // com.facebook.ads.redexgen.X.Y6
    public final void AE5(InterfaceC3278Eq r9, boolean r10, boolean r11) {
        this.A05 = null;
        C31709w r2 = A01(r10, r11, 2);
        this.A08 = true;
        this.A02++;
        this.A0E.A0z(r9, r10, r11);
        A05(r2, false, 4, 1, false, false);
    }

    @Override // com.facebook.ads.redexgen.X.A5
    public final void AEV() {
        StringBuilder r3 = new StringBuilder().append(A02(38, 8, 61)).append(Integer.toHexString(System.identityHashCode(this))).append(A02(0, 2, 83)).append(A02(15, 18, 41));
        String r2 = A02(47, 3, 56);
        String r4 = r3.append(r2).append(IF.A04).append(r2).append(C31619m.A00()).append(A02(46, 1, 60)).toString();
        Log.i(A02(2, 13, 88), r4);
        this.A0E.A0x();
        this.A0C.removeCallbacksAndMessages(null);
    }

    @Override // com.facebook.ads.redexgen.X.A5
    public final void AFj(long r2) {
        A09(A6g(), r2);
    }

    @Override // com.facebook.ads.redexgen.X.A5
    public final void AFk() {
        A08(A6g());
    }

    @Override // com.facebook.ads.redexgen.X.A5
    public final void AG9(boolean r8) {
        if (this.A0A == r8) goto L6;
        this.A0A = r8;
        this.A0E.A10(r8);
        A05(this.A06, false, 4, 1, false, true);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.A5
    public final void AGa(boolean r9) {
        if (r9 == false) goto L4;
        this.A05 = null;
    L4:
        C31709w r2 = A01(r9, r9, 1);
        this.A02++;
        this.A0E.A11(r9);
        A05(r2, false, 4, 1, false, false);
    }
}
