package com.facebook.ads.redexgen.X;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.facebook.ads.AdExperienceType;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.ads.internal.protocol.AdErrorType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import okio.Utf8;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.am, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3864am implements K3 {
    public static byte[] A0D;
    public static String[] A0E;
    public static final Handler A0F = null;
    public static final C29490u A0G = null;
    public static final K4 A0H = null;
    public static final String A0I = null;
    public InterfaceC29440p A00;
    public InterfaceC29440p A01;
    public String A02;
    public long A03;
    public C8S A04;
    public K1 A05;
    public AbstractC29450q A06;
    public final C29751u A07;
    public final J2 A08;
    public final C29490u A09;
    public final K4 A0A;
    public final C3780Yn A0B;
    public volatile boolean A0C;

    public static String A07(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0D, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 8);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A08() {
        A0D = new byte[]{75, 110, 107, 122, 126, 111, 120, 42, 110, 101, 111, 121, 42, 100, 101, 126, 42, 111, 114, 99, 121, 126, 78, 107, 110, 127, 123, 106, 125, 47, 102, 124, 47, 97, 122, 99, 99, 47, 39, 108, 103, 110, 102, 97, 47, 97, 96, 123, 47, 99, 96, 110, 107, 106, 107, 38, 57, 28, 25, 8, 12, 29, 10, 88, 17, 11, 88, 22, 13, 20, 20, 88, 80, 27, 16, 25, 17, 22, 29, 28, 81, 45, 8, 13, 28, 24, 9, 30, 76, 5, 31, 76, 2, 25, 0, 0, 76, 68, 2, 3, 76, 15, 4, 13, 5, 2, 69, 78, 107, 110, 127, 123, 106, 125, 47, 102, 124, 47, 97, 122, 99, 99, 47, 96, 97, 47, 124, 123, 110, 125, 123, 78, 107, 5, 36, 107, 38, 36, 57, 46, 107, 42, 47, 107, 40, 42, 37, 47, 34, 47, 42, Utf8.REPLACEMENT_BYTE, 46, 56, 101, 122, 95, 66, 67, 74, 13, 76, 73, 76, 93, 89, 72, 95, 13, 89, 84, 93, 72, 3, 46, 43, 111, 46, 35, 61, 42, 46, 43, 54, 111, 60, 59, 46, 61, 59, 42, 43, 94, 91, 76, 52, 37, 60, 26, 17, 24, 16, 23, 38, 9, 24, 11, 24, 20, 10, 76, 91, 74, 79, 90, 79, 97, 76, 68, 75, 77, 90, 14, 71, 93, 14, 64, 91, 66, 66, 38, 45, 32, 49, 58, 51, 55, 38, 39, 28, 42, 39, 122, 113, 105, 118, 109, 112, 113, 114, 122, 113, 107, Utf8.REPLACEMENT_BYTE, 118, 108, Utf8.REPLACEMENT_BYTE, 122, 114, 111, 107, 102, 38, 50, 37, 49, 53, 37, 46, 35, 57, 31, 35, 33, 48, 48, 41, 46, 39, 28, 27, 3, 20, 25, 28, 17, 85, 5, 25, 20, 22, 16, 24, 16, 27, 1, 85, 28, 27, 85, 7, 16, 6, 5, 26, 27, 6, 16, 10, 9, 7, 2, 57, 18, 15, 11, 3, 57, 11, 21, 44, 59, 47, 43, 59, 45, 42, 1, 55, 58};
    }

    public abstract void A0M();

    public abstract void A0O(InterfaceC29440p r1, C8S r2, C8Q r3, C29761v r4);

    static {
        A0E = new String[]{"4yJhIog9RzpC9w4XHjq79o6hmz2pMXrt", "bLneqHgNlbzxjE", "P7gevZ65hMGDm5VmgpkLcWEi46YxYduR", "Pajg2XTKXpS0pN0AoGLcPnQoa2IWF6Z7", "YyJRdl3XxpBTstTmsw", "OvgbPt0JG7dlaj99kqPbJKVmb9CPKTVr", "21VbiQWRKHmC0d4xB3zoTsbqXtN2ZOxw", "Q3Y9mBD7X4l0uaedlY7FP5X0xCsXbtIX"};
        A08();
        AbstractC3449Lq.A02();
        A0I = AbstractC3864am.class.getSimpleName();
        A0F = new Handler(Looper.getMainLooper());
    }

    public AbstractC3864am(C3780Yn r3, C29751u r4) {
        this.A03 = -1;
        this.A02 = null;
        this.A0B = r3;
        this.A07 = r4;
        K4 r0 = A0H;
        if (r0 == null) goto L11;
        this.A0A = r0;
    L5:
        this.A0A.A0P(this);
        C29490u r1 = A0G;
        if (r1 == null) goto L10;
        this.A09 = r1;
    L8:
        DynamicLoaderFactory.makeLoader(r3).getInitApi().onAdLoadInvoked(r3);
        this.A08 = r3.A09();
        r3.A0E().A4r();
        return;
    L10:
        this.A09 = new C29490u();
        goto L8
    L11:
        this.A0A = new K4(r3);
        goto L5
    }

    private void A09(C3682Up r16) {
        C8S placement = r16.A00();
        if (placement != null) goto L5;
    L6:
        String r4 = A07(279, 29, 125);
        C3386Jb error = new C3386Jb(AdErrorType.NO_AD_PLACEMENT, r4);
        this.A0B.A0E().A4t(error.A03().getErrorCode(), r4);
        AbstractC29450q r0 = this.A06;
        if (r0 == null) goto L70;
        r0.A0G(error);
        return;
    L70:
        return;
    L5:
        if (placement.A05() == null) goto L6;
        this.A04 = placement;
        this.A00 = null;
        C8S r1 = this.A04;
        JSONObject r5 = r1.A09();
        String r7 = A07(195, 3, 93);
        if (r5 != null) goto L20;
        C8Q r3 = r1.A04();
        if (A0D(r1, r3) == true) goto L16;
        return;
    L16:
        if (this.A00 != null) goto L19;
        AnonymousClass89 r6 = this.A0B.A07();
        int r8 = C8A.A0a;
        String r9 = r3.A02();
        r6.A9a(r7, r8, new C8B(A07(81, 26, 100), r9));
        ABR(C3386Jb.A00(AdErrorType.INTERNAL_ERROR));
        return;
    L19:
        C29761v loadConfig = new C29761v(r3.A04(), r1.A05(), this.A07.A0A, r1.A05().A0C());
        A0O(this.A00, r1, r3, loadConfig);
        return;
    L20:
        ArrayList r10 = new ArrayList();
        C8Q r11 = r1.A04();
    L22:
        if (r10.isEmpty() == false) goto L33;
        if (A0D(r1, r11) == false) goto L63;
        r10.add(r11);
    L26:
        r11 = r1.A04();
        if (r11 != null) goto L22;
        if (this.A00 != null) goto L35;
        AnonymousClass89 r12 = this.A0B.A07();
        int r13 = C8A.A0a;
        String r14 = ((C8Q) r10.get(0)).A02();
        r12.A9a(r7, r13, new C8B(A07(56, 25, 112), r14));
        ABR(C3386Jb.A00(AdErrorType.INTERNAL_ERROR));
        return;
    L35:
        boolean loaded = false;
    L45:
        loaded = false;
    L46:
        if (loaded == false) goto L48;
        return;
    L48:
        if (r10.isEmpty() == false) goto L53;
        C3386Jb r15 = C3386Jb.A01(AdErrorType.NO_FILL, A07(0, 0, 73));
        this.A0B.A0E().A4t(r15.A03().getErrorCode(), A07(133, 22, 67));
        AbstractC29450q r2 = this.A06;
        if (r2 == null) goto L71;
        r2.A0G(r15);
        return;
    L71:
        return;
    L53:
        InterfaceC29440p r17 = this.A00;
        String[] r18 = A0E;
        String r19 = r18[4];
        String r20 = r18[1];
        if (r19.length() == r20.length()) goto L60;
        String[] r21 = A0E;
        r21[0] = "F2ixlBYVHNYJB4bAHADqJrSynawwg1yM";
        r21[5] = "djkwyiiWLTaQwWMcVWQWfq0o8Ww2Jgo9";
        if (r17 != null) goto L61;
        AnonymousClass89 r22 = this.A0B.A07();
        int r23 = C8A.A0a;
        String r24 = ((C8Q) r10.get(0)).A02();
        r22.A9a(r7, r23, new C8B(A07(22, 34, 7), r24));
        ABR(C3386Jb.A00(AdErrorType.INTERNAL_ERROR));
        return;
    L61:
        C8Q r25 = (C8Q) r10.get(0);
        C29761v loadConfig2 = new C29761v(r25.A04(), r1.A05(), this.A07.A0A, r1.A05().A0C());
        A0O(this.A00, r1, r25, loadConfig2);
        return;
    L60:
        throw new RuntimeException();
    L37:
        if (r10.size() <= 1) goto L46;
        if (this.A00.AGd() == false) goto L46;
        JSONObject r110 = new JSONObject();     // Catch: Exception -> L45
        JSONArray r26 = new JSONArray();     // Catch: Exception -> L45
        Iterator r27 = r10.iterator();     // Catch: Exception -> L45
    L42:
        if (r27.hasNext() == false) goto L44;
        r26.put(((C8Q) r27.next()).A04());     // Catch: Exception -> L45
        goto L42
    L44:
        r110.put(A07(192, 3, 55), r26);     // Catch: Exception -> L45
        r110.put(A07(198, 12, 113), r1.A09());     // Catch: Exception -> L45
        C29761v loadConfig3 = new C29761v(r110, r1.A05(), this.A07.A0A, r1.A05().A0C());     // Catch: Exception -> L45
        A0O(this.A00, r1, r11, loadConfig3);     // Catch: Exception -> L45
        loaded = true;
        goto L46
    L63:
        return;
    L33:
        if (A0C(r11) == false) goto L26;
        r10.add(r11);
        goto L26
    }

    private final void A0A(String r5, AdExperienceType r6) {
        C0S r1 = this.A0B.A0E();
        if (r5 == null) goto L9;
        boolean r0 = true;
    L5:
        r1.A4u(r0);
        this.A03 = System.currentTimeMillis();
        if (Build.VERSION.SDK_INT >= 17) goto L20;
        ABR(new C3386Jb(AdErrorType.API_NOT_SUPPORTED, A07(0, 0, 73)));
        return;
    L20:
        C3395Jl bidPayload = new C3395Jl(this.A0B, r5, this.A07.A0A, this.A07.A09);     // Catch: C3387Jc -> L13
        K1 r2 = this.A07.A01(this.A0B, bidPayload, r6);
        this.A05 = r2;
        this.A0A.A0O(r2);
        return;
    L13:
        e = move-exception;
        C3386Jb r3 = C3386Jb.A02(e);
        if (A0E[6].charAt(21) == '6') goto L19;
        String[] r4 = A0E;
        r4[4] = "3q2wB1pMY3UXfOrLgu";
        r4[1] = "CsXqAZILgfX2KA";
        ABR(r3);
        return;
    L19:
        throw new RuntimeException();
    L9:
        r0 = false;
        goto L5
    }

    private void A0B(JSONObject r4) {
        if (r4 == null) goto L5;
        this.A02 = r4.optString(A07(230, 12, 75));
        C29510w.A01(this.A0B).A0O(r4);
        return;
    }

    private boolean A0C(C8Q r2) {
        if (r2 != null) goto L4;
    L7:
        return false;
    L4:
        if (r2.A04() == null) goto L7;
        return true;
    }

    private boolean A0D(C8S r9, C8Q r10) {
        String r3 = A07(0, 0, 73);
        if (r10 != null) goto L8;
        C3386Jb r5 = C3386Jb.A01(AdErrorType.NO_FILL, r3);
        this.A0B.A0E().A4t(r5.A03().getErrorCode(), A07(133, 22, 67));
        AbstractC29450q r0 = this.A06;
        if (r0 == null) goto L7;
        r0.A0G(r5);
    L7:
        return false;
    L8:
        String r6 = r10.A02();
        InterfaceC29440p r2 = this.A09.A00(this.A0B, r9.A05().A0D());
        if (r2 != null) goto L13;
        AnonymousClass89 r7 = this.A0B.A07();
        int r4 = C8A.A0a;
        C8B r8 = new C8B(A07(0, 22, 2), r6);
        r7.A9a(A07(195, 3, 93), r4, r8);
        ABR(C3386Jb.A00(AdErrorType.INTERNAL_ERROR));
        return false;
    L13:
        if (this.A07.A00() == r2.A7e()) goto L18;
        C3386Jb r11 = C3386Jb.A01(AdErrorType.INTERNAL_ERROR, r3);
        this.A0B.A0E().A4t(r11.A03().getErrorCode(), A07(155, 19, 37));
        AbstractC29450q r1 = this.A06;
        if (r1 == null) goto L17;
        r1.A0G(r11);
    L17:
        return false;
    L18:
        this.A00 = r2;
        String[] r12 = A0E;
        String r13 = r12[4];
        String r14 = r12[1];
        if (r13.length() == r14.length()) goto L38;
        String[] r15 = A0E;
        r15[0] = "MKxF4EMWgzzLH5X7HNcHVA2i4zdAiZz9";
        r15[5] = "4tfdEW2uI31voJBW941pIR5b1aNGKiQe";
        JSONObject dataObject = r10.A04();
        if (dataObject == null) goto L33;
        String adapterName = dataObject.optString(A07(320, 10, 86));
        this.A0B.A0E().AGD(adapterName);
        this.A0B.A0C(adapterName);
        C3779Ym r16 = AbstractC31077e.A00();
        if (r16 == null) goto L25;
        r16.A0C(adapterName);
    L25:
        A0B(dataObject.optJSONObject(A07(262, 17, 72)));
        if (this.A05 != null) goto L31;
        String r17 = A07(242, 20, 23);
        C3386Jb r18 = C3386Jb.A01(AdErrorType.UNKNOWN_ERROR, r17);
        this.A0B.A0E().A4t(r18.A03().getErrorCode(), r17);
        AbstractC29450q r19 = this.A06;
        if (r19 == null) goto L30;
        r19.A0G(r18);
    L30:
        return false;
    L31:
        return true;
    L33:
        String r20 = A07(212, 18, 38);
        C3386Jb r21 = C3386Jb.A01(AdErrorType.UNKNOWN_ERROR, r20);
        this.A0B.A0E().A4t(r21.A03().getErrorCode(), r20);
        AbstractC29450q r22 = this.A06;
        if (r22 == null) goto L36;
        r22.A0G(r21);
    L36:
        return false;
    L38:
        throw new RuntimeException();
    }

    public final long A0E() {
        C8S r0 = this.A04;
        if (r0 != null) goto L5;
        return -1;
    L5:
        return r0.A03();
    }

    public final Handler A0F() {
        return A0F;
    }

    public C1F A0G() {
        return ((AbstractC3887b9) this.A01).A0H();
    }

    public final C8T A0H() {
        C8S r0 = this.A04;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.A05();
    }

    public final void A0I() {
        this.A0B.A0E().A2q(C3438Lf.A01(this.A03));
        InterfaceC29440p r0 = this.A01;
        if (r0 != null) goto L5;
        return;
    L5:
        String r5 = r0.A6T();
        if (r5 != null) goto L8;
        return;
    L8:
        HashMap r4 = new HashMap();
        String r3 = C3438Lf.A04(this.A03);
        String clientToken = A07(308, 12, 110);
        r4.put(clientToken, r3);
        new JA(r5, this.A08).A04(J9.A08, r4);
    }

    public final void A0J() {
        InterfaceC29440p r3 = this.A01;
        String r4 = A07(195, 3, 93);
        if (r3 != null) goto L10;
        String r5 = A07(107, 26, 7);
        this.A0B.A07().A9a(r4, C8A.A0Q, new C8B(r5));
        AdErrorType r2 = AdErrorType.INTERNAL_ERROR;
        this.A0B.A0E().A4t(r2.getErrorCode(), r5);
        AbstractC29450q r1 = this.A06;
        if (r1 == null) goto L7;
        String errorMessage = r2.getDefaultErrorMessage();
        r1.A0G(C3386Jb.A01(r2, errorMessage));
    L7:
        this.A0B.A0E().A4w();
        return;
    L10:
        if (this.A0C == false) goto L17;
        String r6 = A07(174, 18, 71);
        this.A0B.A07().A9a(r4, C8A.A0M, new C8B(r6));
        AdErrorType r7 = AdErrorType.AD_ALREADY_STARTED;
        this.A0B.A0E().A4t(r7.getErrorCode(), r6);
        AbstractC29450q r8 = this.A06;
        if (r8 == null) goto L14;
        String errorMessage2 = r7.getDefaultErrorMessage();
        r8.A0G(C3386Jb.A01(r7, errorMessage2));
    L14:
        this.A0B.A0E().A4v();
        return;
    L17:
        if (TextUtils.isEmpty(this.A01.A6T()) == true) goto L19;
        this.A08.AA3(this.A01.A6T());
    L19:
        this.A0B.A0E().A4x();
        this.A0C = true;
        A0M();
    }

    public final void A0K() {
        A0V(false);
    }

    public final void A0L() {
        if (this.A02 == null) goto L6;
        C29510w.A01(this.A0B).A0N(this.A02);
        return;
    }

    public final void A0N(InterfaceC29440p r1) {
        if (r1 == null) goto L5;
        r1.onDestroy();
        return;
    }

    public final void A0P(AbstractC29450q r1) {
        this.A06 = r1;
    }

    public final void A0Q(C29761v r5) {
        A0S(r5.A03().optString(A07(210, 2, 39)));
    }

    public void A0R(String r2) {
        A0A(r2, null);
    }

    public final void A0S(String r4) {
        this.A0B.A0E().A4q();
        if (TextUtils.isEmpty(r4) == true) goto L6;
        new JA(r4, this.A08).A04(J9.A04, null);
        return;
    }

    public final void A0T(String r1) {
        A0R(r1);
    }

    public final void A0U(String r1, AdExperienceType r2) {
        A0A(r1, r2);
    }

    public void A0V(boolean r2) {
        if (r2 == false) goto L4;
    L6:
        this.A0B.A0E().A4y();
        A0N(this.A01);
        this.A0C = false;
        return;
    L4:
        if (this.A0C == true) goto L6;
    }

    public final boolean A0W() {
        C8S r0 = this.A04;
        if (r0 != null) goto L5;
    L6:
        return true;
    L5:
        if (r0.A0C() == true) goto L6;
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.K3
    public final synchronized void ABR(C3386Jb r3) {
        monitor-enter(this);
        A0F().post(new C3865an(this, r3));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.facebook.ads.redexgen.X.K3
    public final synchronized void ADG(C3682Up r6) {
        monitor-enter(this);
        A09(r6);     // Catch: Exception -> L4 Throwable -> L8
    L6:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    L4:
        e = move-exception;
        this.A0B.A07().A9a(A07(195, 3, 93), C8A.A0T, new C8B(e));     // Catch: Throwable -> L8
        goto L6
    }
}
