package com.facebook.ads.redexgen.X;

import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.facebook.ads.internal.api.BuildConfigApi;
import java.lang.ref.WeakReference;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Vector;
import okio.Utf8;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class RE {
    public static byte[] A0G;
    public static String[] A0H;
    public static final String A0I = null;
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public KT A04;
    public RF A05;
    public Map<String, Integer> A06;
    public boolean A07;
    public boolean A08;
    public final int A09;
    public final int A0A;
    public final Handler A0B;
    public final View A0C;
    public final C3780Yn A0D;
    public final WeakReference<RD> A0E;
    public final boolean A0F;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 17 out of bounds for length 13
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static int A08(Vector<Rect> r12) {
        int r7 = r12.size();
        int[] r6 = new int[r7 * 2];
        int[] r5 = new int[r7 * 2];
        boolean[][] r4 = (boolean[][]) Array.newInstance(Boolean.TYPE, new int[]{r7 * 2, r7 * 2});
        int r2 = 0;
        int r1 = 0;
        int r10 = 0;
    L3:
        if (r10 >= r7) goto L5;
        Rect r9 = r12.elementAt(r10);
        int r8 = r2 + 1;
        r6[r2] = r9.left;
        int r3 = r1 + 1;
        r5[r1] = r9.bottom;
        r2 = r8 + 1;
        r6[r8] = r9.right;
        r1 = r3 + 1;
        r5[r3] = r9.top;
        r10 = r10 + 1;
        goto L3
    L5:
        Arrays.sort(r6);
        Arrays.sort(r5);
        int r11 = 0;
    L6:
        if (r11 >= r7) goto L18;
        Rect r13 = r12.elementAt(r11);
        int r14 = A09(r6, r13.left);
        int r15 = A09(r6, r13.right);
        int r16 = A09(r5, r13.top);
        int r17 = r13.bottom;
        if (A0H[0].charAt(24) != 'e') goto L10;
        A0H[5] = "OkBp9M6GoSG";
        int r0 = A09(r5, r17);
        int r18 = r14 + 1;
    L12:
        if (r18 > r15) goto L17;
        int r19 = r16 + 1;
    L14:
        if (r19 > r0) goto L16;
        r4[r18][r19] = true;
        r19 = r19 + 1;
        goto L14
    L16:
        r18 = r18 + 1;
        goto L12
    L17:
        r11 = r11 + 1;
        goto L6
    L10:
        throw new RuntimeException();
    L18:
        int r110 = 0;
        int r20 = 0;
    L20:
        if (r20 >= (r7 * 2)) goto L37;
        int r21 = 0;
    L22:
        int r22 = r7 * 2;
        String[] r23 = A0H;
        if (r23[3].length() == r23[6].length()) goto L36;
        A0H[5] = "8mdjYFfHzfR";
        if (r21 >= r22) goto L34;
        if (r4[r20][r21] == false) goto L33;
        int r24 = (r6[r20] - r6[r20 - 1]) * (r5[r21] - r5[r21 - 1]);
    L29:
        r110 = r110 + r24;
        String[] r25 = A0H;
        if (r25[3].length() != r25[6].length()) goto L31;
        String[] r26 = A0H;
        r26[3] = "Va2huEuqJLy8G9";
        r26[6] = "xLD3f1Ctst12pSyAioan4nQjy";
        r21 = r21 + 0;
        goto L22
    L31:
        A0H[5] = "Lo9ucXqSR57";
        r21 = r21 + 1;
        goto L22
    L33:
        r24 = 0;
        goto L29
    L34:
        r20 = r20 + 1;
        goto L20
    L36:
        throw new RuntimeException();
    L37:
        return r110;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 9 out of bounds for length 9
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static RF A0E(View r6, int r7, C3780Yn r8) {
        if (r6 != null) goto L6;
        A0N(null, false, A0H(353, 16, 31));
        return new RF(C0Q.A08);
    L6:
        boolean r5 = C3369Ih.A2H(r8);
        String r4 = A0H(415, 37, 113);
        String r1 = A0H(331, 22, 99);
        if (r5 == false) goto L17;
        if (r6.getParent() != null) goto L13;
        A0N(r6, false, r1);
        return new RF(C0Q.A0K);
    L13:
        if (r6.isShown() == true) goto L25;
        A0N(r6, false, r4);
        return new RF(C0Q.A0N);
    L25:
        if (r6.getWindowVisibility() == 0) goto L29;
        A0N(r6, false, A0H(528, 37, 99));
        return new RF(C0Q.A0I);
    L29:
        if (r6.getMeasuredWidth() > 0) goto L31;
    L32:
        A0N(r6, false, A0H(295, 36, 57) + r6.getMeasuredWidth() + A0H(27, 4, 45) + r6.getMeasuredHeight());
        return new RF(C0Q.A0G);
    L31:
        if (r6.getMeasuredHeight() <= 0) goto L32;
        if (A00(r6) >= 0.9f) goto L38;
        A0N(r6, false, A0H(369, 27, 30));
        return new RF(C0Q.A0B);
    L38:
        r6.getWidth();
        r6.getHeight();
        if (A0H[4].charAt(15) != 'A') goto L41;
        A0H[4] = "6urEtCeD4ew6lB3ALfyGXwnH3LBfrVYN";
        r6.getLocationOnScreen(new int[2]);     // Catch: NullPointerException -> L79
        Rect r9 = new Rect();
        if (r6.getGlobalVisibleRect(r9) == false) goto L47;
        int r10 = Build.VERSION.SDK_INT;
        if (A0H[1].length() != 16) goto L41;
        A0H[1] = "Od97VXu84qI514kY";
        if (r10 < 17) goto L58;
        ((WindowManager) r8.getSystemService(A0H(594, 6, 109))).getDefaultDisplay().getRealMetrics(new DisplayMetrics());
    L54:
        Vector<Rect> r2 = A0K(r6);
        int r0 = A08(r2);
        r2.add(r9);
        float r11 = ((A08(r2) - r0) * 1.0f) / (r6.getMeasuredHeight() * r6.getMeasuredWidth());
        float r3 = A01(r7, r6) / 100.0f;
        if (r11 >= r3) goto L64;
        A0N(r6, false, String.format(Locale.US, A0H(452, 76, 42), new Object[]{Float.valueOf(r11), Float.valueOf(r3)}));
        return new RF(C0Q.A04, r11);
    L64:
        if (M5.A03(r8) == true) goto L67;
        A0N(r6, false, A0H(185, 26, 62));
        return new RF(C0Q.A0L, r11);
    L67:
        Map<String, String> r12 = M6.A01(r8);
        if (C3448Lp.A04(r12) == false) goto L72;
        A0N(r6, false, A0H(156, 29, 77));
        return new RF(C0Q.A0A, r11);
    L72:
        if (C3369Ih.A1d(r8) == true) goto L74;
    L77:
        A0N(r6, true, A0H(396, 19, 63));
        return new RF(C0Q.A0J, r11, r12);
    L74:
        if (C3448Lp.A03(r12) == false) goto L77;
        A0N(r6, false, A0H(31, 31, 14));
        return new RF(C0Q.A05, r11, r12);
    L58:
        Resources r13 = r8.getResources();
        if (A0H[5].length() != 11) goto L61;
        A0H[5] = "7BlUoPG8r9G";
        r13.getDisplayMetrics();
        goto L54
    L61:
        throw new RuntimeException();
    L47:
        return new RF(C0Q.A07);
    L79:
        A0N(r6, false, A0H(62, 30, 43));
        return new RF(C0Q.A0G);
    L41:
        throw new RuntimeException();
    L17:
        if (r6.getParent() != null) goto L21;
        A0N(r6, false, r1);
        return new RF(C0Q.A0H);
    L21:
        if (r6.isShown() == true) goto L25;
        A0N(r6, false, r4);
        return new RF(C0Q.A0H);
    }

    public static String A0H(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0G, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 88);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A0M() {
        A0G = new byte[]{-40, -32, -35, -26, -23, 30, -35, -35, -31, -28, 45, 55, -28, -60, 27, 13, 24, 12, -60, 22, 9, 5, 23, 19, 18, -34, -60, -79, -91, -19, -62, -89, -54, -122, -49, -39, -122, -43, -44, -122, -38, -43, -42, -122, -43, -52, -122, -38, -50, -53, -122, -78, -43, -55, -47, -39, -55, -40, -53, -53, -44, -108, -58, -28, -15, -15, -14, -9, -93, -22, -24, -9, -93, -17, -14, -26, -28, -9, -20, -14, -15, -93, -14, -15, -93, -10, -26, -11, -24, -24, -15, -79, -86, -43, -53, -39, -44, -115, -38, -122, -45, -57, -47, -53, -122, -39, -53, -44, -39, -53, -122, -38, -43, -122, -39, -53, -38, -122, -55, -50, -53, -55, -47, -122, -49, -44, -38, -53, -40, -36, -57, -46, -122, -52, -43, -40, -122, -44, -43, -44, -109, -40, -53, -42, -53, -57, -38, -122, -55, -50, -53, -55, -47, -53, -40, -108, -16, 10, 30, 12, 26, 6, 23, 9, -59, 14, 24, -59, 20, 7, 24, 25, 23, 26, 8, 25, 14, 19, 12, -59, 27, 14, 10, 28, -45, -23, -7, 8, -5, -5, 4, -74, -1, 9, -74, 4, 5, 10, -74, -1, 4, 10, -5, 8, -9, -7, 10, -1, 12, -5, -60, -64, -44, -47, -116, -32, -43, -49, -41, -47, -34, -116, -49, -51, -38, -38, -37, -32, -116, -50, -47, -116, -38, -47, -45, -51, -32, -43, -30, -47, 28, 47, 43, 61, -26, -31, -19, -21, -84, -28, -33, -31, -29, -32, -19, -19, -23, -84, -33, -30, -15, -84, -25, -20, -14, -29, -16, -20, -33, -22, -84, -12, -25, -29, -11, -84, -60, -13, -22, -22, -47, -31, -16, -29, -29, -20, -65, -30, -46, -19, -19, -22, -32, -33, -16, -2, -46, -11, -25, -6, -10, 8, -79, -7, -14, 4, -79, -6, -1, 7, -6, 4, -6, -13, -3, -10, -79, -11, -6, -2, -10, -1, 4, -6, 0, -1, 4, -79, -71, 8, -50, 40, -4, 31, 17, 36, 32, 50, -37, 35, 28, 46, -37, 41, 42, -37, 43, 28, 45, 32, 41, 47, -23, -28, -72, -37, -51, -32, -36, -18, -105, -32, -22, -105, -27, -20, -29, -29, -91, -29, -73, -38, -52, -33, -37, -19, -106, -33, -23, -106, -22, -27, -27, -106, -22, -24, -41, -28, -23, -26, -41, -24, -37, -28, -22, -92, 4, -40, -5, -19, 0, -4, 14, -73, 0, 10, -73, 13, 0, 10, 0, -7, 3, -4, -59, 54, 10, 45, 31, 50, 46, 64, -23, 57, 42, 59, 46, 55, 61, -23, 50, 60, -23, 55, 56, 61, -23, 60, 46, 61, -23, 61, 56, -23, 31, 18, 28, 18, 11, 21, 14, -9, -17, -61, -26, -40, -21, -25, -7, -94, -8, -21, -11, -21, -28, -18, -25, -94, -29, -12, -25, -29, -94, -21, -11, -94, -10, -15, -15, -94, -11, -17, -29, -18, -18, -94, -35, -89, -80, -76, -24, -89, -89, -94, -8, -21, -11, -21, -28, -18, -25, -82, -94, -27, -9, -12, -12, -25, -16, -10, -94, -10, -22, -12, -25, -11, -22, -15, -18, -26, -94, -89, -80, -76, -24, -89, -89, -33, 40, -4, 31, 17, 36, 32, 50, -37, 50, 36, 41, 31, 42, 50, -37, 36, 46, -37, 41, 42, 47, -37, 46, 32, 47, -37, 47, 42, -37, 17, 4, 14, 4, -3, 7, 0, -23, Utf8.REPLACEMENT_BYTE, 64, 69, -15, 71, 58, 54, 72, 50, 51, 61, 54, 73, 59, 31, 18, 14, 32, 10, 11, 21, 14, 47, 41, 34, 30, 15, 18, 16, 60, 46, 51, 41, 52, 60};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 7 out of bounds for length 7
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final synchronized String A0R() {
        monitor-enter(this);
        String r0 = C0Q.values()[this.A05.A01()].toString() + String.format(Locale.US, A0H(0, 9, 96), new Object[]{Float.valueOf(this.A05.A00() * 100.0f)});     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    static {
        A0H = new String[]{"4lWoymCKcFFqvR4KGqpukkAdeBkDHFLG", "4SfXhahvn2cvHTwc", "1H78NFRDPNrHyZuRtW6OfnE16", "5zR7eGXCNOES3F", "tNutlosLurIud7dAWRzPLPvdzTHVgEY0", "XrTXE7Mp98Q", "ALMz8CaD4gcY6rgjWR0f79B0Q", "oMfYSWXrIKFBNYq7bMfMNj8ewYt05Dn"};
        A0M();
        A0I = RE.class.getSimpleName();
    }

    public RE(View r5, int r6, int r7, boolean r8, WeakReference<RD> r9, C3780Yn r10) {
        this.A0B = new Handler();
        this.A01 = 0;
        this.A02 = 1000;
        this.A08 = true;
        this.A05 = new RF(C0Q.A0M);
        this.A06 = new HashMap();
        this.A03 = 0;
        this.A00 = 0;
        this.A07 = true;
        this.A0D = r10;
        this.A0C = r5;
        if (r5.getId() != (-1)) goto L5;
        AbstractC3447Lo.A0K(r5);
    L5:
        this.A0A = r6;
        this.A0E = r9;
        this.A0F = r8;
        if (r7 < 0) goto L8;
    L11:
        this.A09 = r7;
        return;
    L8:
        if (BuildConfigApi.isDebug() == false) goto L10;
        Log.w(A0I, A0H(211, 29, 20));
    L10:
        r7 = 0;
        goto L11
    }

    public RE(View r8, int r9, WeakReference<RD> r10, C3780Yn r11) {
        this(r8, r9, 0, false, r10, r11);
    }

    public RE(View r8, int r9, boolean r10, WeakReference<RD> r11, C3780Yn r12) {
        this(r8, r9, 0, r10, r11, r12);
    }

    public static float A00(View r3) {
        float alpha = r3.getAlpha();
    L4:
        if ((r3.getParent() instanceof ViewGroup) == false) goto L12;
        r3 = (View) r3.getParent();
        float r1 = r3.getAlpha();
        if (r1 >= 0.0f) goto L9;
        r1 = 0.0f;
    L9:
        if (r1 <= 1.0f) goto L11;
        r1 = 1.0f;
    L11:
        alpha = alpha * r1;
        goto L4
    L12:
        return alpha;
    }

    public static int A01(int r3, View r4) {
        int r2 = r4.getWidth() * r4.getHeight();
        float onePixelPercentage = 100.0f;
        if (r2 <= 0) goto L5;
        onePixelPercentage = 100.0f / r2;
    L5:
        int viewArea = (int) Math.max(r3, Math.ceil(onePixelPercentage));
        return viewArea;
    }

    public static /* synthetic */ int A02(RE r0) {
        return r0.A02;
    }

    public static /* synthetic */ int A03(RE r0) {
        return r0.A0A;
    }

    public static /* synthetic */ int A04(RE r0) {
        return r0.A00;
    }

    public static /* synthetic */ int A05(RE r2) {
        int r1 = r2.A00;
        r2.A00 = r1 + 1;
        return r1;
    }

    public static /* synthetic */ int A06(RE r0) {
        return r0.A09;
    }

    public static /* synthetic */ int A07(RE r0, int r1) {
        r0.A00 = r1;
        return r1;
    }

    public static int A09(int[] r7, int r8) {
        int r6 = 0;
        int r5 = r7.length;
    L3:
        if (r6 >= r5) goto L15;
        int low = r5 - r6;
        int r4 = (low / 2) + r6;
        int low2 = r7[r4];
        if (low2 == r8) goto L6;
        int r3 = r7[r4];
        String[] r2 = A0H;
        String r1 = r2[2];
        String r0 = r2[7];
        int high = r1.length();
        int low3 = r0.length();
        if (high == low3) goto L14;
        A0H[0] = "QqEyOv5K4c2a7TamOIPTrCyFewVDGSxi";
        if (r3 > r8) goto L11;
        r6 = r4 + 1;
        goto L3
    L11:
        r5 = r4;
        goto L3
    L14:
        throw new RuntimeException();
    L6:
        return r4;
    L15:
        return -1;
    }

    public static /* synthetic */ long A0A(RE r0, long r1) {
        r0.A03 = r1;
        return r1;
    }

    public static /* synthetic */ Handler A0B(RE r0) {
        return r0.A0B;
    }

    public static /* synthetic */ View A0C(RE r0) {
        return r0.A0C;
    }

    public static /* synthetic */ KT A0D(RE r0) {
        return r0.A04;
    }

    public static /* synthetic */ RF A0F(RE r0) {
        return r0.A05;
    }

    public static /* synthetic */ RF A0G(RE r0, RF r1) {
        r0.A05 = r1;
        return r1;
    }

    public static /* synthetic */ WeakReference A0I(RE r0) {
        return r0.A0E;
    }

    public static /* synthetic */ Map A0J(RE r0) {
        return r0.A06;
    }

    public static Vector<Rect> A0K(View r7) {
        Vector<Rect> r6 = new Vector();
        if ((r7.getParent() instanceof ViewGroup) == true) goto L5;
        return r6;
    L5:
        ViewGroup r5 = (ViewGroup) r7.getParent();
        int r4 = r5.indexOfChild(r7) + 1;
    L7:
        if (r4 >= r5.getChildCount()) goto L17;
        View r3 = r5.getChildAt(r4);
        boolean r1 = true;
        boolean r2 = !(r3 instanceof C3560Px);
        if ((r3 instanceof TE) == true) goto L11;
    L12:
        if (r2 == false) goto L15;
        if (r1 == false) goto L15;
        Vector<Rect> rectVector = A0L(r3);
        r6.addAll(rectVector);
    L15:
        r4 = r4 + 1;
        goto L7
    L11:
        if (RG.A00(r3) == false) goto L12;
        r1 = false;
        goto L12
    L17:
        Vector<Rect> rectVector2 = A0K(r5);
        r6.addAll(rectVector2);
        return r6;
    }

    public static Vector<Rect> A0L(View r5) {
        Vector<Rect> r2 = new Vector();
        if (r5.isShown() == true) goto L5;
    L8:
        return r2;
    L5:
        if (Build.VERSION.SDK_INT < 11) goto L10;
        if (r5.getAlpha() <= 0.0f) goto L8;
    L10:
        if (r5.getClass().getName().equals(A0H(245, 50, 38)) == true) goto L12;
    L25:
        boolean isTransparentToolbar = false;
    L17:
        if ((r5 instanceof ViewGroup) == true) goto L19;
    L27:
        Rect r1 = new Rect();
        if (r5.getGlobalVisibleRect(r1) == false) goto L30;
        r2.add(r1);
    L30:
        return r2;
    L19:
        if (RG.A00(r5) == true) goto L21;
        if (isTransparentToolbar == false) goto L27;
    L21:
        ViewGroup r6 = (ViewGroup) r5;
        int r3 = 0;
    L23:
        if (r3 >= r6.getChildCount()) goto L26;
        Vector<Rect> visibleRectInView = A0L(r6.getChildAt(r3));
        r2.addAll(visibleRectInView);
        r3 = r3 + 1;
        goto L23
    L26:
        return r2;
    L12:
        if (r5.getBackground() == null) goto L25;
        if ((r5.getBackground() instanceof GradientDrawable) == false) goto L25;
        isTransparentToolbar = true;
        goto L17
    }

    public static void A0N(View r4, boolean r5, String r6) {
        if (BuildConfigApi.isDebug() == false) goto L10;
        StringBuilder r3 = new StringBuilder().append(A0H(240, 5, 110)).append(r4).append(A0H(9, 4, 108));
        if (r5 == false) goto L9;
        String r0 = A0H(579, 8, 81);
    L7:
        r3.append(r0).append(A0H(13, 14, 76)).append(r6).toString();
        return;
    L9:
        r0 = A0H(565, 12, 121);
        goto L7
    }

    public static /* synthetic */ boolean A0O(RE r0) {
        return r0.A08;
    }

    public static /* synthetic */ boolean A0P(RE r0) {
        return r0.A07;
    }

    public static /* synthetic */ boolean A0Q(RE r0) {
        return r0.A0F;
    }

    public final synchronized Map<String, String> A0S() {
        monitor-enter(this);
        HashMap r3 = new HashMap();     // Catch: Throwable -> L6
        r3.put(A0H(589, 3, 84), String.valueOf(this.A05.A01()));     // Catch: Throwable -> L6
        r3.put(A0H(587, 2, 97), String.valueOf(this.A05.A00()));     // Catch: Throwable -> L6
        r3.put(A0H(577, 2, 123), new JSONObject(this.A06).toString());     // Catch: Throwable -> L6
        r3.put(A0H(592, 2, 68), C3438Lf.A05(this.A03));     // Catch: Throwable -> L6
        Map<String, String> viewabilityData = this.A05.A03();     // Catch: Throwable -> L6
        r3.putAll(viewabilityData);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void A0T() {
        monitor-enter(this);
        this.A05 = new RF(C0Q.A0M);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void A0U() {
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L4:
        if (this.A04 == null) goto L7;
        A0V();     // Catch: Throwable -> L12
    L7:
        if (this.A07 == false) goto L9;
        this.A0D.A0E().A3H();     // Catch: Throwable -> L12
    L9:
        AnonymousClass77 r0 = new AnonymousClass77(this, this.A0D);     // Catch: Throwable -> L12
        this.A04 = r0;     // Catch: Throwable -> L12
        this.A0B.postDelayed(r0, this.A01);     // Catch: Throwable -> L12
        this.A08 = false;     // Catch: Throwable -> L12
        this.A00 = 0;     // Catch: Throwable -> L12
        this.A05 = new RF(C0Q.A0M);     // Catch: Throwable -> L12
        this.A06 = new HashMap();     // Catch: Throwable -> L12
        monitor-exit(this);
    }

    public final synchronized void A0V() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.A07 == false) goto L6;
        this.A0D.A0E().A3I();     // Catch: Throwable -> L9
    L6:
        this.A0B.removeCallbacks(this.A04);     // Catch: Throwable -> L9
        this.A04 = null;     // Catch: Throwable -> L9
        this.A08 = true;     // Catch: Throwable -> L9
        this.A00 = 0;     // Catch: Throwable -> L9
        monitor-exit(this);
    }

    public final void A0W(int r1) {
        this.A01 = r1;
    }

    public final void A0X(int r5) {
        if (BuildConfigApi.isDebug() == true) goto L5;
    L7:
        this.A02 = r5;
        return;
    L5:
        if (this.A0F == true) goto L7;
        Log.w(A0I, A0H(92, 64, 14));
        goto L7
    }

    public final void A0Y(boolean r1) {
        this.A07 = r1;
    }

    public final synchronized boolean A0Z() {
        monitor-enter(this);
        boolean r0 = this.A08;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }
}
