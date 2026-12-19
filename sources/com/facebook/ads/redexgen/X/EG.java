package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.facebook.ads.internal.exoplayer2.thirdparty.offline.DownloadAction;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class EG {
    public static byte[] A0F;
    public static String[] A0G;
    public int A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public final int A04;
    public final int A05;
    public final Handler A06;
    public final Handler A07;
    public final HandlerThread A08;
    public final C3260Dw A09;
    public final EL A0A;
    public final ArrayList<ED> A0B;
    public final ArrayList<ED> A0C;
    public final CopyOnWriteArraySet<E9> A0D;
    public final DownloadAction.Deserializer[] A0E;

    public static String A05(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0F, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 37);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A0C() {
        A0F = new byte[]{6, 69, 74, 71, 85, 78, 67, 85, 6, 81, 79, 82, 78, 6, 62, 36, 64, 117, 33, 109, 100, 96, 114, 117, 33, 110, 111, 100, 33, 69, 100, 114, 100, 115, 104, 96, 109, 104, 123, 100, 115, 33, 104, 114, 33, 115, 100, 112, 116, 104, 115, 100, 101, 47, 82, 121, 97, 120, 122, 121, 119, 114, 91, 119, 120, 119, 113, 115, 100, 54, 112, 127, 122, 115, 54, 127, 57, 121, 42, 31, 13, 21, 94, 23, 13, 94, 31, 26, 26, 27, 26, 9, 60, 46, 54, 125, 46, 41, 60, 41, 56, 125, 52, 46, 125, 62, 53, 60, 51, 58, 56, 57};
    }

    static {
        A0G = new String[]{"68X6mTnOwXdfZzYVO84LiBNlITu89iQX", "mcCM", "SB1U", "GkXNtRrGsWIfNkCQn88aLdXmD8Z6vhvm", "Qey5CsRmzWj382X", "n9", "Qz1jsOzCfP5BXHleCyslZPCOD1Jlt2Hf", "OEfF4KTHhKUz1ci9ksApPyeCZN0rEDYT"};
        A0C();
    }

    public EG(EL r6, int r7, int r8, File r9, DownloadAction.Deserializer... r10) {
        if (r10.length <= 0) goto L10;
        boolean r3 = true;
    L5:
        AbstractC3336Ha.A05(r3, A05(16, 38, 36));
        this.A0A = r6;
        this.A04 = r7;
        this.A05 = r8;
        this.A09 = new C3260Dw(r9);
        this.A0E = r10;
        this.A01 = true;
        this.A0C = new ArrayList();
        this.A0B = new ArrayList();
        Looper r1 = Looper.myLooper();
        if (r1 != null) goto L8;
        r1 = Looper.getMainLooper();
    L8:
        this.A07 = new Handler(r1);
        HandlerThread r0 = new HandlerThread(A05(54, 24, 51));
        this.A08 = r0;
        r0.start();
        this.A06 = new Handler(r0.getLooper());
        this.A0D = new CopyOnWriteArraySet();
        A08();
        return;
    L10:
        r3 = false;
        goto L5
    }

    public static /* synthetic */ Handler A00(EG r0) {
        return r0.A07;
    }

    public static /* synthetic */ C3260Dw A01(EG r0) {
        return r0.A09;
    }

    private ED A02(DownloadAction r10) {
        int r4 = this.A00;
        this.A00 = r4 + 1;
        ED r3 = new ED(r4, this, r10, this.A05, null);
        this.A0C.add(r3);
        A0J(A05(78, 13, 91), r3);
        return r3;
    }

    public static /* synthetic */ ED A03(EG r0, DownloadAction r1) {
        return r0.A02(r1);
    }

    public static /* synthetic */ EL A04(EG r0) {
        return r0.A0A;
    }

    public static /* synthetic */ ArrayList A06(EG r0) {
        return r0.A0C;
    }

    public static /* synthetic */ CopyOnWriteArraySet A07(EG r0) {
        return r0.A0D;
    }

    private void A08() {
        this.A06.post(new E7(this));
    }

    private void A09() {
        if (A0R() == true) goto L5;
        return;
    L5:
        Iterator<E9> r4 = this.A0D.iterator();
    L6:
        boolean r3 = r4.hasNext();
        if (A0G[3].charAt(7) == 'd') goto L13;
        String[] r2 = A0G;
        r2[5] = "Uj";
        r2[4] = "M47RheKcpZxFkBs";
        if (r3 == false) goto L11;
        r4.next().ABg(this);
        goto L6
    L11:
        return;
    L13:
        throw new RuntimeException();
    }

    private void A0A() {
        if (this.A02 == true) goto L5;
        return;
    L5:
        if (this.A03 == false) goto L8;
        return;
    L8:
        if (this.A01 == false) goto L10;
    L11:
        int i = 1;
    L12:
        int r4 = 0;
    L14:
        if (r4 >= this.A0C.size()) goto L44;
        ED r5 = this.A0C.get(r4);
        boolean r6 = ED.A0H(r5);
        if (A0G[0].charAt(7) == 'Z') goto L43;
        String[] r2 = A0G;
        r2[5] = "ZZ";
        r2[4] = "k3SOhcJE6F5rWIN";
        if (r6 == false) goto L19;
        DownloadAction r9 = ED.A06(r5);
        boolean r8 = r9.A03;
        if (r8 == true) goto L24;
        if (i != 0) goto L19;
    L24:
        boolean r11 = true;
        int r7 = 0;
    L25:
        if (r7 >= r4) goto L34;
        ED r10 = this.A0C.get(r7);
        boolean skipDownloadActions = ED.A06(r10).A09(r9);
        if (skipDownloadActions == false) goto L30;
        if (r8 == false) goto L31;
        r11 = false;
        String r0 = r5 + A05(0, 14, 3) + r10;
        ED.A0C(r10);
        goto L30
    L31:
        boolean skipDownloadActions2 = ED.A06(r10).A03;
        if (skipDownloadActions2 == false) goto L30;
        r11 = false;
        i = 1;
    L30:
        r7 = r7 + 1;
    L34:
        if (r11 == false) goto L19;
        ED.A0D(r5);
        if (r8 == true) goto L19;
        this.A0B.add(r5);
        if (this.A0B.size() != this.A04) goto L40;
        i = 1;
        goto L19
    L40:
        i = 0;
    L19:
        r4 = r4 + 1;
        goto L14
    L43:
        throw new RuntimeException();
    L44:
        return;
    L10:
        if (this.A0B.size() == this.A04) goto L11;
        i = 0;
        goto L12
    }

    private void A0B() {
        if (this.A03 == false) goto L5;
        return;
    L5:
        DownloadAction[] r2 = new DownloadAction[this.A0C.size()];
        int i = 0;
    L7:
        if (i >= this.A0C.size()) goto L9;
        r2[i] = ED.A06(this.A0C.get(i));
        i = i + 1;
        goto L7
    L9:
        this.A06.post(new E8(this, r2));
    }

    private void A0D(ED r7) {
        A0J(A05(91, 21, 120), r7);
        EF r5 = r7.A0K();
        Iterator<E9> r4 = this.A0D.iterator();
    L3:
        boolean r3 = r4.hasNext();
        if (A0G[0].charAt(7) == 'Z') goto L10;
        A0G[0] = "TUrgn6We5nsrVkZlQG2KUeV0nEHaGaai";
        if (r3 == false) goto L8;
        r4.next().ADI(this, r5);
        goto L3
    L8:
        return;
    L10:
        throw new RuntimeException();
    }

    private void A0E(ED r5) {
        if (this.A03 == false) goto L5;
        return;
    L5:
        boolean r3 = !r5.A0L();
        if (r3 == false) goto L8;
        this.A0B.remove(r5);
    L8:
        A0D(r5);
        if (A0G[3].charAt(7) == 'd') goto L17;
        A0G[6] = "xCRZPuTuqF5VhljpIGNZbvIN3H6gjFvE";
        boolean stopped = r5.A0M();
        if (stopped == false) goto L13;
        this.A0C.remove(r5);
        A0B();
    L13:
        if (r3 == false) goto L18;
        A0A();
        A09();
        return;
    L18:
        return;
    L17:
        throw new RuntimeException();
    }

    public static /* synthetic */ void A0F(EG r0) {
        r0.A0B();
    }

    public static /* synthetic */ void A0G(EG r0) {
        r0.A0A();
    }

    public static /* synthetic */ void A0H(EG r0, ED r1) {
        r0.A0D(r1);
    }

    public static /* synthetic */ void A0I(EG r0, ED r1) {
        r0.A0E(r1);
    }

    public static void A0J(String r3, ED r4) {
        String r0 = r3 + A05(14, 2, 33) + r4;
    }

    public static /* synthetic */ void A0K(String r0, ED r1) {
        A0J(r0, r1);
    }

    public static /* synthetic */ boolean A0L(EG r0) {
        return r0.A03;
    }

    public static /* synthetic */ boolean A0M(EG r0, boolean r1) {
        r0.A02 = r1;
        return r1;
    }

    public static /* synthetic */ DownloadAction.Deserializer[] A0N(EG r0) {
        return r0.A0E;
    }

    public final int A0O(DownloadAction r3) {
        AbstractC3336Ha.A04(!this.A03);
        ED r1 = A02(r3);
        if (this.A02 == false) goto L8;
        A0B();
        A0A();
        if (ED.A03(r1) != 0) goto L8;
        A0D(r1);
    L8:
        return ED.A04(r1);
    }

    public final void A0P() {
        AbstractC3336Ha.A04(!this.A03);
        if (this.A01 == false) goto L6;
        this.A01 = false;
        A0A();
        return;
    }

    public final void A0Q(E9 r2) {
        this.A0D.add(r2);
    }

    public final boolean A0R() {
        AbstractC3336Ha.A04(!this.A03);
        if (this.A02 == true) goto L5;
        return false;
    L5:
        int r1 = 0;
    L6:
        int i = this.A0C.size();
        if (r1 >= i) goto L12;
        if (this.A0C.get(r1).A0L() == true) goto L10;
        r1 = r1 + 1;
        goto L6
    L10:
        return false;
    L12:
        return true;
    }

    public final EF[] A0S() {
        AbstractC3336Ha.A04(!this.A03);
        EF[] r2 = new EF[this.A0C.size()];
        int i = 0;
    L4:
        if (i >= r2.length) goto L6;
        r2[i] = this.A0C.get(i).A0K();
        i = i + 1;
        goto L4
    L6:
        return r2;
    }
}
