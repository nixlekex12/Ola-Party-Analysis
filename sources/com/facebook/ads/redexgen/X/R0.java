package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import com.facebook.ads.internal.exoplayer2.thirdparty.offline.DownloadAction;
import java.io.File;
import java.net.URI;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class R0 {
    public static R0 A09;
    public static byte[] A0A;
    public static final DownloadAction.Deserializer[] A0B = null;
    public EG A00;
    public HK A01;
    public File A02;
    public boolean A03;
    public final Handler A04;
    public final SparseArray<C3587Qy> A05;
    public final C3779Ym A06;
    public final E9 A07;
    public final Runnable A08;

    public static String A07(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0A, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 103);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A0C() {
        A0A = new byte[]{-103, -69, -14, -19, -34, -20, -77, -103, -69, -3, 20, 15, 0, 14, -69, -24, 19, 27, 18, 16, 19, 5, 8, 9, 8, -46, -60, -9, 24, 5, 24, 9, -34, -60, 27, 72, 72, 69, 72, 4, -10, 41, 74, 55, 74, 59, 16, -10, -44, -31, -13, -21, 33, 36, 46, 55, -19, 33, 35, 52, 41, 47, 46, 51, -40, -37, -27, -18, -92, -37, -26, -18, -27, -29, -26, -40, -37, -22, 33, 36, 51, -40, -42, -40, -35, -38};
    }

    static {
        A0C();
        A0B = new DownloadAction.Deserializer[]{WY.A03};
    }

    public R0(C3779Ym r3, EG r4) {
        this.A04 = new Handler(Looper.getMainLooper());
        this.A05 = new SparseArray();
        this.A08 = new RunnableC3586Qx(this);
        C3406Jw r0 = new C3406Jw(this);
        this.A07 = r0;
        this.A06 = r3;
        if (r4 == null) goto L5;
        this.A00 = r4;
        r4.A0Q(r0);
    L5:
        A01().A0P();
    }

    public static /* synthetic */ Handler A00(R0 r0) {
        return r0.A04;
    }

    private synchronized EG A01() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.A00 != null) goto L6;
        EG r4 = new EG(new EL(A03(), A02()), 10, 5, new File(A06(), A07(52, 12, 89)), A0B);     // Catch: Throwable -> L9
        this.A00 = r4;     // Catch: Throwable -> L9
        r4.A0Q(this.A07);     // Catch: Throwable -> L9
    L6:
        EG r0 = this.A00;     // Catch: Throwable -> L9
        monitor-exit(this);
        return r0;
    }

    private AnonymousClass41 A02() {
        return new AnonymousClass41(A07(78, 3, 89), null);
    }

    private final synchronized HK A03() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.A01 != null) goto L6;
        this.A01 = new C3698Vg(new File(A06(), A07(64, 14, 16)), new C3210Bk(C3369Ih.A0P(this.A06)));     // Catch: Throwable -> L9
    L6:
        HK r0 = this.A01;     // Catch: Throwable -> L9
        monitor-exit(this);
        return r0;
    }

    public static C3701Vj A04(C3717Vz r7, HK r8) {
        return new C3701Vj(r8, r7, new C3713Vv(), null, 2, null);
    }

    public static synchronized R0 A05(C3779Ym r3) {
        monitor-enter(R0.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (A09 != null) goto L7;
        A09 = new R0(r3, null);     // Catch: Throwable -> L10
    L7:
        R0 r0 = A09;     // Catch: Throwable -> L10
        monitor-exit(R0.class);
        return r0;
    }

    private File A06() {
        if (this.A02 != null) goto L6;
        this.A02 = this.A06.getCacheDir();
    L6:
        return this.A02;
    }

    public static String A08(C3779Ym r7, Uri r8) {
    L8:
        e = move-exception;
        AnonymousClass89 r5 = r7.A07();
        int r4 = C8A.A0u;
        C8B r3 = new C8B(e);
        r5.A9a(A07(81, 5, 14), r4, r3);
        return null;
    L4:
        if (C3369Ih.A1T(r7) == false) goto L7;
        return new URI(r8.getScheme(), r8.getAuthority(), r8.getPath(), null, r8.getFragment()).toString();
    L7:
        return null;
    }

    private void A09() {
        EF[] r8 = A01().A0S();
        int r7 = r8.length;
        int r6 = 0;
    L3:
        if (r6 >= r7) goto L17;
        EF r5 = r8[r6];
        int taskId = r5.A02;
        C3587Qy r9 = this.A05.get(taskId);
        if (r9 == null) goto L11;
        int r10 = r5.A01;
        if (r10 != 2) goto L9;
    L10:
        String r0 = A07(15, 19, 61) + r10 + A07(0, 8, 18) + r5.A03;
        r9.A01.ABL(r9.A02);
        this.A05.remove(taskId);
        goto L11
    L9:
        if (r5.A03 > r9.A00) goto L10;
        if (r10 != 4) goto L15;
    L16:
        String r1 = A07(34, 14, 111) + r10;
        r9.A01.ABT(r5.A05);
        this.A05.remove(taskId);
        goto L11
    L15:
        if (r10 == 3) goto L16;
    L11:
        String r2 = A07(48, 4, 25) + taskId + A07(8, 7, 52) + r5.A03;
        r6 = r6 + 1;
        goto L3
    }

    private void A0A() {
        if (this.A03 == true) goto L6;
        this.A03 = true;
        this.A04.post(this.A08);
        return;
    }

    private void A0B() {
        this.A04.removeCallbacks(this.A08);
        this.A03 = false;
    }

    public static /* synthetic */ void A0D(R0 r0) {
        r0.A09();
    }

    public static /* synthetic */ void A0E(R0 r0) {
        r0.A0B();
    }

    public final C3701Vj A0F(Context r4) {
        return A04(new C3717Vz(r4, null, A02()), A03());
    }

    public final void A0G(Uri r9, InterfaceC3588Qz r10, long r11) {
        String r3 = A08(this.A06, r9);
        if (r3 != null) goto L5;
        r3 = r9.toString();
    L5:
        boolean r6 = A0H(r3);
        WY r1 = new WY(r9, false, null, r3);
        int r2 = A01().A0O(r1);
        this.A05.put(r2, new C3587Qy(r10, r11, r6, null));
        A0A();
    }

    public final boolean A0H(String r8) {
        if (A03().A6G(r8, 0, 1) <= 0) goto L6;
        return true;
    L6:
        return false;
    }
}
