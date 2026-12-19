package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.Window;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.facebook.ads.AudienceNetworkActivity;
import com.facebook.ads.internal.api.AudienceNetworkActivityApi;
import com.facebook.ads.internal.context.Repairable;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderImpl;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.google.android.gms.location.LocationRequest;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import okio.Segment;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5V, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C5V implements AudienceNetworkActivityApi, Repairable {
    public static byte[] A0P;
    public static String[] A0Q;
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04;
    public Intent A05;
    public RelativeLayout A06;
    public KB A07;
    public MD A08;
    public AbstractC3473Mo A09;
    public C3491Ng A0A;
    public C3560Px A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public final AudienceNetworkActivity A0L;
    public final AudienceNetworkActivityApi A0M;
    public final C3780Yn A0N;
    public final List<C5T> A0O;

    public static String A06(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0P, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 111);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A0B() {
        A0P = new byte[]{-3, 38, 71, 68, 87, 73, -36, -11, -24, -23, -13, -20, -89, -5, -10, -89, -16, -11, -19, -20, -7, -89, -3, -16, -20, -2, -37, 0, -9, -20, -89, -19, -7, -10, -12, -89, -16, -11, -5, -20, -11, -5, -89, -10, -7, -89, -6, -24, -3, -20, -21, -48, -11, -6, -5, -24, -11, -22, -20, -38, -5, -24, -5, -20, -12, 1, -14, -12, -10, 7, -4, 9, -4, 7, 12, -44, -46, -35, -35, -42, -29, -59, -22, -31, -42, 1, 10, 7, 3, 12, 18, -14, 13, 9, 3, 12, -32, -20, -22, -85, -29, -34, -32, -30, -33, -20, -20, -24, -85, -34, -31, -16, -85, -34, -31, -17, -30, -19, -20, -17, -15, -26, -21, -28, -85, -61, -58, -53, -58, -48, -59, -36, -66, -63, -36, -49, -62, -51, -52, -49, -47, -58, -53, -60, -36, -61, -55, -52, -44, 15, 27, 25, -38, 18, 13, 15, 17, 14, 27, 27, 23, -38, 13, 16, 31, -38, 21, 26, 32, 17, 30, 31, 32, 21, 32, 21, 13, 24, -38, 13, 15, 32, 21, 34, 21, 32, 37, 11, 16, 17, 31, 32, 30, 27, 37, 17, 16, -23, -11, -13, -76, -20, -25, -23, -21, -24, -11, -11, -15, -76, -25, -22, -7, -76, -17, -12, -6, -21, -8, -7, -6, -17, -6, -17, -25, -14, -76, -22, -17, -7, -13, -17, -7, -7, -21, -22, 16, 28, 26, -37, 19, 14, 16, 18, 15, 28, 28, 24, -37, 14, 17, 32, -37, 22, 27, 33, 18, 31, 32, 33, 22, 33, 22, 14, 25, -37, 17, 22, 32, 29, 25, 14, 38, 18, 17, 54, 66, 64, 1, 57, 52, 54, 56, 53, 66, 66, 62, 1, 52, 55, 70, 1, 60, 65, 71, 56, 69, 70, 71, 60, 71, 60, 52, Utf8.REPLACEMENT_BYTE, 1, 56, 69, 69, 66, 69, 75, 87, 85, 22, 78, 73, 75, 77, 74, 87, 87, 83, 22, 73, 76, 91, 22, 81, 86, 92, 77, 90, 91, 92, 81, 92, 81, 73, 84, 22, 78, 81, 86, 81, 91, 80, 71, 73, 75, 92, 81, 94, 81, 92, 97, 40, 52, 50, -13, 43, 38, 40, 42, 39, 52, 52, 48, -13, 38, 41, 56, -13, 46, 51, 57, 42, 55, 56, 57, 46, 57, 46, 38, 49, -13, 46, 50, 53, 55, 42, 56, 56, 46, 52, 51, -13, 49, 52, 44, 44, 42, 41, 61, 78, 61, 70, 76, 14, 3, 16, 6, 21, 5, 3, 18, 7, -10, -18, -19, -14, -22, -3, -14, -8, -9, -51, -22, -3, -22, 85, 92, 83, 83, 75, 82, 65, 78, 78, 69, 64, 65, 32, 81, 73, 76, 79, 85, 79, -10, -14, -25, -23, -21, -13, -21, -12, -6, -49, -22, 41, 40, 43, 45, 43, 26, 34, 45, -16, -14, -27, -28, -27, -26, -23, -18, -27, -28, -49, -14, -23, -27, -18, -12, -31, -12, -23, -17, -18, -53, -27, -7, 54, 41, 53, 57, 41, 55, 56, 24, 45, 49, 41, 87, 79, 77, 84, 37, 74, 88, 73, 86, 55, 73, 71, 83, 82, 72, 87, -4, -9, -25, -9, -6, -15, -19, -10, -4, -23, -4, -15, -9, -10, 95, 88, 83, 91, 95, 79, 51, 78, -17, -30, -34, -16, -51, -14, -23, -34};
    }

    static {
        A0Q = new String[]{"6hyfNvrTK6t0uOk4ZUiKTcly4lO9QIT3", "Cx5XWQG9gTlQcsVl0OO6K9WlulTSTZ", "4fLDdlgMQ2q", "AM05mUF2qaDkDYU3MyDNTK", "rN7iVf06fBiMXo1UDWoI2bEJDxOmVmjv", "9bqAz3M9pAQkcUJXzFdGLS", "1D1uNCEUmAwDpqE", "h0QQnxfLOYpp7kAK6sPhgGYv8wQTA65G"};
        A0B();
    }

    public C5V(AudienceNetworkActivity r2, AudienceNetworkActivityApi r3) {
        this.A0O = new ArrayList();
        this.A01 = -1;
        this.A0F = false;
        this.A0L = r2;
        this.A0M = r3;
        C3780Yn r0 = C30595c.A02(r2);
        this.A0N = r0;
        r0.A0L(this);
    }

    private int A00() {
        Rect r2 = new Rect();
        Window r0 = this.A0L.getWindow();
        if (r0 != null) goto L6;
        return 2;
    L6:
        r0.getDecorView().getWindowVisibleDisplayFrame(r2);
        if (r2.top < 200) goto L9;
    L12:
        return 0;
    L9:
        if (r2.left >= 200) goto L12;
        return 1;
    }

    public static /* synthetic */ RelativeLayout A01(C5V r0) {
        return r0.A06;
    }

    private MD A02(Intent r10) {
        C5S r3 = new C5S(this, r10, this.A0N.A09(), this.A0N, null);
        if (this.A07 != null) goto L6;
        return null;
    L6:
        switch(C5R.A00[this.A07.ordinal()]) {
            case 1: goto L51;
            case 2: goto L49;
            case 3: goto L42;
            case 4: goto L41;
            case 5: goto L39;
            case 6: goto L37;
            case 7: goto L35;
            case 8: goto L33;
            case 9: goto L26;
            case 10: goto L25;
            case 11: goto L18;
            case 12: goto L17;
            case 13: goto L10;
            case 14: goto L10;
            case 15: goto L9;
            default: goto L7;
        };
    L7:
        return null;
    L10:
        MD r4 = C5S.A0F(r3, this.A07);
        if (A0Q[7].charAt(27) == 'B') goto L15;
        A0Q[1] = "x";
        return r4;
    L15:
        throw new RuntimeException();
    L18:
        MD r5 = C5S.A06(r3);
        if (A0Q[2].length() == 25) goto L23;
        A0Q[7] = "st3v0TpfdqXoPWlO02nQcse4uCAIapoF";
        return r5;
    L23:
        throw new RuntimeException();
    L26:
        MD r6 = C5S.A04(r3);
        if (A0Q[1].length() == 0) goto L30;
        A0Q[1] = "wwrXZHO6We2";
        return r6;
    L30:
        A0Q[1] = "bd05r2lrBXgQHiU8zhW56DndFWzJq";
        return r6;
    L42:
        MD r7 = C5S.A09(r3);
        if (A0Q[6].length() != 15) goto L45;
        A0Q[2] = "9AjKOltSNiH";
        return r7;
    L45:
        throw new RuntimeException();
    L9:
        return r3.A0U();
    L17:
        return C5S.A07(r3);
    L25:
        return C5S.A05(r3);
    L33:
        return C5S.A03(r3);
    L35:
        return C5S.A0D(r3);
    L37:
        return C5S.A0C(r3);
    L39:
        return C5S.A0B(r3);
    L41:
        return C5S.A0A(r3);
    L49:
        return C5S.A08(r3);
    L51:
        return C5S.A0E(r3, this.A06);
    }

    public static /* synthetic */ C3491Ng A03(C5V r0) {
        return r0.A0A;
    }

    public static /* synthetic */ C3560Px A04(C5V r0) {
        return r0.A0B;
    }

    private String A05() {
        KB r0 = this.A07;
        if (r0 == null) goto L8;
        String value = r0.A02();
    L5:
        if (value == null) goto L7;
        return value;
    L7:
        String value2 = A06(429, 4, 120);
        return value2;
    L8:
        value = null;
        goto L5
    }

    public static /* synthetic */ String A07(C5V r0) {
        return r0.A0C;
    }

    private void A08() {
        String r1 = this.A0E;
        if (r1 == null) goto L8;
        C3560Px r0 = AbstractC3559Pw.A01(this.A0N, r1);
        this.A0B = r0;
        if (r0 == null) goto L9;
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams(-1, -1);
        this.A06.addView(this.A0B, r2);
        return;
    L9:
        return;
    }

    private void A09() {
        if (this.A0N.A0F().A01() == true) goto L7;
        if (C3369Ih.A1c(this.A0N) == true) goto L7;
        return;
    L7:
        if (Build.VERSION.SDK_INT < 24) goto L11;
        new Handler(Looper.getMainLooper()).postDelayed(new C5Q(this), 1000);
        return;
    }

    private void A0A() {
        if (this.A0J == true) goto L5;
    L6:
        boolean r1 = true;
    L7:
        boolean shouldCallOnDestroy = this.A0I;
        if (shouldCallOnDestroy == true) goto L17;
        if (r1 == false) goto L18;
        boolean shouldCallOnDestroy2 = A0I();
        if (shouldCallOnDestroy2 == false) goto L15;
        A0G(QP.A03.A02());
    L13:
        this.A0I = true;
        return;
    L15:
        A0G(A06(149, 48, 61));
        goto L13
    L18:
        return;
    L17:
        return;
    L5:
        if (C3369Ih.A1a(this.A0N) == true) goto L6;
        r1 = false;
        goto L7
    }

    private void A0C(Intent r6) {
        if (C3369Ih.A11(this.A0L) == false) goto L17;
        KB r4 = this.A07;
        KB r3 = KB.A03;
        if (A0Q[2].length() == 25) goto L16;
        A0Q[1] = "ROWUzhbvPevH2";
        if (r4 != r3) goto L9;
        return;
    L9:
        if (Build.VERSION.SDK_INT < 18) goto L19;
        this.A0A = new C3491Ng();
        String r1 = r6.getStringExtra(A06(448, 11, 23));
        this.A0A.A0C(r1);
        C3491Ng r2 = this.A0A;
        String placementId = this.A0L.getPackageName();
        r2.A0B(placementId);
        String placementId2 = A06(491, 11, 85);
        long r5 = r6.getLongExtra(placementId2, 0);
        if (r5 == 0) goto L13;
        this.A0A.A09(r5);
    L13:
        TextView r7 = new TextView(this.A0L);
        String placementId3 = A06(1, 5, 115);
        r7.setText(placementId3);
        r7.setTextColor(-1);
        AbstractC3447Lo.A0M(r7, Color.argb(160, 0, 0, 0));
        r7.setPadding(5, 5, 5, 5);
        RelativeLayout.LayoutParams r8 = new RelativeLayout.LayoutParams(-2, -2);
        r8.addRule(12, -1);
        r8.addRule(11, -1);
        r7.setLayoutParams(r8);
        C5U r9 = new C5U(this, null);
        r7.setOnLongClickListener(r9);
        this.A06.setOnLongClickListener(r9);
        this.A06.getOverlay().add(this.A0A);
        return;
    L19:
        return;
    L16:
        throw new RuntimeException();
    }

    private void A0D(Intent r7, Bundle r8) {
        String r4 = A06(540, 8, 10);
        String r5 = A06(532, 8, 123);
        String r2 = A06(467, 24, 17);
        if (r8 == null) goto L6;
        Bundle r1 = C3418Kj.A02(r8, DynamicLoaderImpl.class.getClassLoader());
        this.A01 = r1.getInt(r2, -1);
        this.A0C = r1.getString(r5);
        this.A07 = (KB) r1.getSerializable(r4);
        return;
    L6:
        this.A01 = r7.getIntExtra(r2, -1);
        this.A0C = r7.getStringExtra(r5);
        this.A07 = (KB) r7.getSerializableExtra(r4);
        this.A02 = r7.getIntExtra(A06(502, 16, 117), 0) * 1000;
    }

    public static /* synthetic */ void A0E(C5V r0, String r1) {
        r0.A0G(r1);
    }

    public static /* synthetic */ void A0F(C5V r0, String r1, C29551a r2) {
        r0.A0H(r1, r2);
    }

    private void A0G(String r6) {
        if (A06(355, 47, 86).equals(r6) == false) goto L5;
    L6:
        this.A0H = true;
    L8:
        if (A06(275, 35, 100).equals(r6) == true) goto L15;
        String r3 = QP.A09.A02();
        if (A0Q[6].length() != 15) goto L12;
        String[] r2 = A0Q;
        r2[5] = "BsUqgJlN3izr4734FAkiK4";
        r2[3] = "DZ4pb9dksBh2p0w2isnwDh";
        if (r3.equals(r6) == true) goto L15;
    L17:
        if (A06(96, 53, 14).equals(r6) == false) goto L21;
        finish(9);
        return;
    L21:
        if (A06(310, 45, 121).equals(r6) == false) goto L24;
        finish(10);
        return;
    L24:
        A0P(r6, null);
        return;
    L12:
        throw new RuntimeException();
    L15:
        this.A0G = true;
        goto L17
    L5:
        if (QP.A0A.A02().equals(r6) == false) goto L8;
        goto L6
    }

    private void A0H(String r8, C29551a r9) {
        if (this.A08 != null) goto L6;
        return;
    L6:
        if (this.A09 != null) goto L8;
        C3780Yn r1 = this.A0N;
        this.A09 = AbstractC3474Mp.A02(r1, r1.A09(), r8, r9, this.A08, new ZW(this, null));
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams(-1, -1);
        this.A09.setLayoutParams(r2);
    L8:
        AbstractC3447Lo.A0J(this.A09);
        AbstractC3447Lo.A0T(this.A06);
        this.A06.addView(this.A09);
        this.A09.A0K();
    }

    private boolean A0I() {
        if (this.A07 != KB.A0H) goto L5;
    L12:
        return true;
    L5:
        if (this.A07 == KB.A0G) goto L12;
        if (this.A07 == KB.A08) goto L12;
        if (this.A07 == KB.A05) goto L12;
        if (this.A07 == KB.A0F) goto L12;
        return false;
    }

    public final AudienceNetworkActivity A0J() {
        return this.A0L;
    }

    public final C3780Yn A0K() {
        return this.A0N;
    }

    public final void A0L() {
        if (A0I() == false) goto L6;
        A0G(QP.A09.A02());
        return;
    L6:
        A0G(A06(275, 35, 100));
    }

    public final /* synthetic */ void A0M() {
        if (this.A0L.isInMultiWindowMode() == false) goto L6;
        this.A0N.A0E().AA6(A00());
        return;
    }

    public final void A0N(C5T r2) {
        this.A0O.add(r2);
    }

    public final void A0O(C5T r2) {
        this.A0O.remove(r2);
    }

    public final void A0P(String r5, C31408q r6) {
        Intent r3 = new Intent(r5 + A06(0, 1, 84) + this.A0C);
        if (r6 == null) goto L5;
        r3.putExtra(A06(402, 5, LocationRequest.PRIORITY_NO_POWER), r6);
    L5:
        C29952o.A00(this.A0L).A07(r3);
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public final void dump(String r4, FileDescriptor r5, PrintWriter r6, String[] r7) {
        AbstractC3424Kr.A00();
        if (0 != 0) goto L5;
        this.A0M.dump(r4, r5, r6, r7);
        return;
    L5:
        throw new NullPointerException(A06(433, 15, 109));
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public final void finish(int r4) {
        this.A0N.A0E().A2c(String.valueOf(A0J().hashCode()), r4, A05());
        if (this.A0L.isFinishing() == false) goto L6;
        return;
    L6:
        if (C3369Ih.A1U(this.A0N) == false) goto L13;
        if (this.A0H == true) goto L13;
        if (this.A0G == true) goto L13;
        this.A0N.A0E().AAX();
        A0L();
    L13:
        if (A0I() == true) goto L15;
    L19:
        A0G(A06(197, 39, 23));
    L17:
        this.A0J = true;
        A0A();
        this.A0M.finish(r4);
        return;
    L15:
        if (this.A0F == true) goto L19;
        A0G(QP.A05.A02());
        goto L17
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public final void onActivityResult(int r2, int r3, Intent r4) {
        MD r0 = this.A08;
        if (r0 != null) goto L5;
    L7:
        U1.A09(r2, r3, r4);
        return;
    L5:
        if (r0.onActivityResult(r2, r3, r4) == false) goto L7;
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public final void onBackPressed() {
        long r7 = System.currentTimeMillis();
        long r3 = this.A03;
        long currentTime = r7 - this.A04;
        long r4 = r3 + currentTime;
        this.A03 = r4;
        this.A04 = r7;
        if (r4 <= this.A02) goto L18;
        boolean shouldIntercept = false;
        Iterator<C5T> r1 = this.A0O.iterator();
    L6:
        if (r1.hasNext() == false) goto L10;
        if (r1.next().A8u() == false) goto L6;
        shouldIntercept = true;
        goto L6
    L10:
        if (shouldIntercept == true) goto L19;
        this.A0M.onBackPressed();
        return;
    L19:
        return;
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public final void onConfigurationChanged(Configuration r8) {
        if (this.A00 == r8.orientation) goto L14;
        HashMap r4 = new HashMap();
        int r6 = r8.orientation;
        String r3 = A06(518, 14, 25);
        if (r6 != 1) goto L13;
        r4.put(r3, A06(459, 8, 74));
    L7:
        J9 r5 = J9.A0K;
        MD r0 = this.A08;
        if (r0 != null) goto L12;
        String r1 = A06(0, 0, 50);
    L10:
        JA.A02(r5, r4, r1, this.A0N.A09());
        this.A00 = r8.orientation;
        A09();
        return;
    L12:
        r1 = r0.getCurrentClientToken();
        goto L10
    L13:
        r4.put(r3, A06(407, 9, 51));
        goto L7
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public final void onCreate(Bundle r7) {
        AbstractC3449Lq.A02();
        if (C3369Ih.A1p(this.A0L) == false) goto L9;
        Window r4 = this.A0L.getWindow();
        String[] r2 = A0Q;
        String r1 = r2[0];
        String r3 = r2[4];
        if (r1.charAt(26) != r3.charAt(26)) goto L7;
        A0Q[6] = "7njofUp2AYjKONZ";
        r4.setFlags(16777216, 16777216);
        goto L9
    L7:
        throw new RuntimeException();
    L9:
        Intent intent = C3418Kj.A01(this.A0L.getIntent(), DynamicLoaderImpl.class.getClassLoader());
        this.A05 = intent;
        C3780Yn r5 = C3418Kj.A03(intent);
        if (r5 == null) goto L12;
        C3780Yn startAdContext = this.A0N;
        startAdContext.A0J(r5.A0E());
        C3780Yn startAdContext2 = this.A0N;
        startAdContext2.A0C(r5.A0B());
        C3780Yn startAdContext3 = this.A0N;
        startAdContext3.A0M(r5.A0G());
    L12:
        A0D(this.A05, r7);
        this.A0N.A0E().A2d(String.valueOf(A0J().hashCode()), A05());
        String r6 = this.A05.getStringExtra(A06(75, 10, 2));
        if (r6 != null) goto L15;
    L18:
        boolean r8 = true;
    L20:
        if (C3369Ih.A2N(this.A0N) == true) goto L22;
    L29:
        this.A0L.requestWindowFeature(1);
        this.A0L.getWindow().setFlags(Segment.SHARE_MINIMUM, Segment.SHARE_MINIMUM);
    L25:
        RelativeLayout r0 = new RelativeLayout(this.A0L);
        this.A06 = r0;
        AbstractC3447Lo.A0M(r0, 0);
        this.A0L.setContentView(this.A06, new RelativeLayout.LayoutParams(-1, -1));
        MD r9 = A02(this.A05);
        this.A08 = r9;
        if (r9 != null) goto L31;
        AnonymousClass89 r10 = this.A0N.A07();
        int r11 = C8A.A0A;
        C8B r12 = new C8B(A06(6, 58, 24));
        r10.A9a(A06(64, 11, 36), r11, r12);
        A0L();
        finish(7);
        return;
    L31:
        r9.A9Q(this.A05, r7, this);
        A0G(A06(236, 39, 62));
        this.A04 = System.currentTimeMillis();
        this.A0E = this.A05.getStringExtra(A06(416, 13, 26));
        A08();
        A0C(this.A05);
        this.A00 = this.A0L.getResources().getConfiguration().orientation;
        String r13 = A06(85, 11, 47);
        if (r7 == null) goto L40;
        this.A0D = r7.getString(r13);
    L35:
        if (C3369Ih.A1x(this.A0L) == true) goto L37;
        return;
    L37:
        if (this.A0L.getWindow() == null) goto L42;
        this.A0L.getWindow().addFlags(org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3);
        return;
    L42:
        return;
    L40:
        this.A0D = this.A05.getStringExtra(r13);
        goto L35
    L22:
        if (this.A07 != KB.A03) goto L29;
        if (r8 == false) goto L29;
        this.A0L.getWindow().setFlags(512, 512);
        goto L25
    L15:
        if (r6.equals(AdPlacementType.INTERSTITIAL.name()) == false) goto L17;
    L30:
        r8 = false;
        goto L20
    L17:
        if (r6.equals(AdPlacementType.REWARDED_VIDEO.name()) == true) goto L30;
        goto L18
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public final void onDestroy() {
        this.A0N.A0E().A2e(String.valueOf(A0J().hashCode()), A05());
        A0A();
        RelativeLayout r0 = this.A06;
        if (r0 == null) goto L5;
        r0.removeAllViews();
    L5:
        MD r1 = this.A08;
        if (r1 == null) goto L12;
        r1.onDestroy();
        String[] r2 = A0Q;
        String r3 = r2[0];
        String r4 = r2[4];
        if (r3.charAt(26) != r4.charAt(26)) goto L10;
        A0Q[1] = "BK5JyIukG";
        this.A08 = null;
        goto L12
    L10:
        throw new RuntimeException();
    L12:
        C3491Ng r5 = this.A0A;
        String[] r6 = A0Q;
        String r7 = r6[0];
        String r8 = r6[4];
        if (r7.charAt(26) == r8.charAt(26)) goto L26;
        if (r5 != null) goto L16;
    L18:
        AbstractC3473Mo r9 = this.A09;
        if (A0Q[2].length() == 25) goto L24;
        String[] r10 = A0Q;
        r10[5] = "rHb3ILEFnyWtMYiOwcguj0";
        r10[3] = "XKBHK5KZoSEcfbvzOM5yLt";
        if (r9 == null) goto L29;
    L22:
        r9.A0J();
        return;
    L29:
        return;
    L24:
        if (r9 != null) goto L22;
        return;
    L16:
        if (C3369Ih.A11(this.A0L) == false) goto L18;
        this.A0A.A07();
        goto L18
    L26:
        A0Q[2] = "VoJV9dI9dal5KZ60JkB8i5Bpps";
        if (r5 == null) goto L18;
        goto L18
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public final void onPause() {
        this.A0N.A0E().A2f(String.valueOf(A0J().hashCode()), A05());
        this.A03 += System.currentTimeMillis() - this.A04;
        MD r1 = this.A08;
        if (r1 == null) goto L8;
        r1.ACW(false);
        if (this.A0L.isFinishing() == true) goto L9;
        JA.A02(J9.A0E, null, this.A08.getCurrentClientToken(), this.A0N.A09());
        this.A0K = true;
        return;
    L9:
        return;
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public final void onResume() {
        this.A0N.A0E().A2g(String.valueOf(A0J().hashCode()), A05());
        this.A04 = System.currentTimeMillis();
        MD r1 = this.A08;
        if (r1 == null) goto L8;
        r1.ACu(false);
        if (this.A0K == false) goto L9;
        JA.A02(J9.A0F, null, this.A08.getCurrentClientToken(), this.A0N.A09());
        return;
    L9:
        return;
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public final void onSaveInstanceState(Bundle r5) {
        Bundle r3 = new Bundle();
        MD r0 = this.A08;
        if (r0 == null) goto L5;
        r0.AFT(r3);
    L5:
        r3.putInt(A06(467, 24, 17), this.A01);
        r3.putString(A06(532, 8, 123), this.A0C);
        r3.putString(A06(85, 11, 47), this.A0D);
        r3.putSerializable(A06(540, 8, 10), this.A07);
        C3418Kj.A09(r5, r3);
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public final void onStart() {
        this.A0N.A0E().A2h(String.valueOf(A0J().hashCode()), A05());
        int r2 = this.A01;
        if (r2 == (-1)) goto L6;
        M7.A02(this.A0L, r2, this.A0N);
        return;
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public final void onStop() {
        this.A0N.A0E().A2i(String.valueOf(A0J().hashCode()), A05());
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public final boolean onTouchEvent(MotionEvent r2) {
        return this.A0M.onTouchEvent(r2);
    }

    @Override // com.facebook.ads.internal.context.Repairable
    public final void repair(Throwable r2) {
        A0L();
        finish(5);
    }
}
