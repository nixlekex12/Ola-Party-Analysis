package com.facebook.ads.redexgen.X;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import com.facebook.ads.internal.androidx.support.v7.widget.RecyclerView;
import com.facebook.ads.internal.androidx.support.v7.widget.RecyclerView$SavedState;
import com.facebook.ads.internal.util.parcelable.WrappedParcelable;
import com.google.android.gms.location.LocationRequest;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import okio.Segment;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Eb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3263Eb extends ViewGroup implements C3A {
    public static byte[] A18;
    public static String[] A19;
    public static final Interpolator A1A = null;
    public static final boolean A1B = false;
    public static final boolean A1C = false;
    public static final boolean A1D = false;
    public static final boolean A1E = false;
    public static final boolean A1F = false;
    public static final boolean A1G = false;
    public static final int[] A1H = null;
    public static final int[] A1I = null;
    public static final Class<?>[] A1J = null;
    public C3808Zq A00;
    public C4C A01;
    public C3807Zp A02;
    public C4P A03;
    public AbstractC30344c A04;
    public AbstractC30424k A05;
    public AbstractC30464o A06;
    public InterfaceC30544x A07;
    public AnonymousClass55 A08;
    public C3794Zb A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public float A0L;
    public float A0M;
    public int A0N;
    public int A0O;
    public int A0P;
    public int A0Q;
    public int A0R;
    public int A0S;
    public int A0T;
    public int A0U;
    public int A0V;
    public int A0W;
    public int A0X;
    public VelocityTracker A0Y;
    public EdgeEffect A0Z;
    public EdgeEffect A0a;
    public EdgeEffect A0b;
    public EdgeEffect A0c;
    public C3B A0d;
    public InterfaceC30374f A0e;
    public InterfaceC30404i A0f;
    public AbstractC30494r A0g;
    public InterfaceC30504s A0h;
    public AbstractC30514t A0i;
    public RecyclerView$SavedState A0j;
    public Runnable A0k;
    public List<RecyclerView.OnChildAttachStateChangeListener> A0l;
    public List<AbstractC30514t> A0m;
    public boolean A0n;
    public boolean A0o;
    public final Rect A0p;
    public final RectF A0q;
    public final C30534w A0r;
    public final AnonymousClass53 A0s;
    public final C5E A0t;
    public final Runnable A0u;
    public final ArrayList<RecyclerView.ItemDecoration> A0v;
    public final List<AnonymousClass56> A0w;
    public final int A0x;
    public final int A0y;
    public final Rect A0z;
    public final AccessibilityManager A10;
    public final C3796Ze A11;
    public final C5D A12;
    public final ArrayList<InterfaceC30504s> A13;
    public final int[] A14;
    public final int[] A15;
    public final int[] A16;
    public final int[] A17;

    public static String A0I(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A18, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 85);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 17 out of bounds for length 17
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private void A0N() {
        this.A0s.A04(4);
        A1J();
        A1K();
        this.A0s.A04 = 1;
        if (this.A0s.A0C == false) goto L10;
        int r7 = this.A01.A05() - 1;
    L5:
        if (r7 < 0) goto L9;
        AnonymousClass56 r11 = A0F(this.A01.A09(r7));
        if (r11.A0f() == true) goto L8;
        long r0 = A0C(r11);
        C30414j r8 = this.A05.A08(this.A0s, r11);
        AnonymousClass56 r10 = this.A0t.A05(r0);
        if (r10 != null) goto L26;
    L39:
        this.A0t.A0E(r11, r8);
        goto L8
    L26:
        if (r10.A0f() == true) goto L39;
        boolean r14 = this.A0t.A0H(r10);
        C5E r9 = this.A0t;
        if (A19[5].charAt(2) != 'Y') goto L30;
        A19[1] = "oIS3LUWJBkP0D1bim3OID749wsN9UxnV";
        boolean r15 = r9.A0H(r11);
        if (r14 == false) goto L35;
        if (r10 != r11) goto L35;
        this.A0t.A0E(r11, r8);
    L35:
        C30414j r12 = this.A0t.A04(r10);
        this.A0t.A0E(r11, r8);
        C30414j r13 = this.A0t.A03(r11);
        if (r12 != null) goto L38;
        A0m(r0, r11, r10);
        goto L8
    L38:
        A0t(r10, r11, r12, r13, r14, r15);
    L30:
        throw new RuntimeException();
    L8:
        r7 = r7 - 1;
        goto L5
    L9:
        this.A0t.A0G(this.A12);
    L10:
        this.A06.A1G(this.A0r);
        AnonymousClass53 r1 = this.A0s;
        r1.A05 = r1.A03;
        this.A0C = false;
        this.A0s.A0C = false;
        this.A0s.A0B = false;
        this.A06.A09 = false;
        if (this.A0r.A02 == null) goto L16;
        ArrayList<AnonymousClass56> r4 = this.A0r.A02;
        String[] r2 = A19;
        if (r2[3].length() == r2[0].length()) goto L30;
        A19[1] = "DxhhwSm2KO29M0snTVs4N8QFyNW6c8YZ";
        r4.clear();
    L16:
        if (this.A06.A08 == false) goto L18;
        this.A06.A00 = 0;
        this.A06.A08 = false;
        this.A0r.A0O();
    L18:
        this.A06.A1v(this.A0s);
        A1L();
        A1n(false);
        this.A0t.A06();
        int[] r3 = this.A14;
        if (A11(r3[0], r3[1]) == false) goto L21;
        A1b(0, 0);
    L21:
        A0Q();
        A0S();
    }

    public static void A0W() {
        A18 = new byte[]{-74, -74, -96, -74, -20, -1, -5, 13, -74, -34, 5, 2, -6, -5, 8, -74, -56, -48, -100, -33, -35, -22, -22, -21, -16, -100, -34, -31, -100, -30, -21, -15, -22, -32, -100, -34, -15, -16, -100, -27, -16, -100, -27, -17, -100, -22, -31, -33, -31, -17, -17, -35, -18, -11, -100, -30, -21, -18, -100, 126, -57, -47, 126, -65, -54, -48, -61, -65, -62, -41, 126, -65, -46, -46, -65, -63, -58, -61, -62, 126, -46, -51, 126, -65, 126, -80, -61, -63, -41, -63, -54, -61, -48, -76, -57, -61, -43, -104, -12, 61, 71, -12, 66, 67, 72, -12, 53, -12, 56, 61, 70, 57, 55, 72, -12, 55, 60, 61, 64, 56, -12, 67, 58, -12, -93, -15, -14, -9, -93, -23, -14, -8, -15, -25, -79, -93, -57, -20, -25, -93, -28, -15, -4, -93, -48, -14, -9, -20, -14, -15, -56, -7, -24, -15, -9, -10, -93, -22, -24, -9, -93, -10, -18, -20, -13, -13, -24, -25, -62, -45, -57, 8, 11, 8, 23, 27, 12, 25, -31, -117, 127, -62, -50, -51, -45, -60, -41, -45, -103, -56, -68, 8, -3, 21, 11, 17, 16, -42, 9, -18, 67, 65, 55, 60, 53, -18, 50, 51, 52, 47, 67, 58, 66, -18, 68, 47, 58, 67, 51, -67, -37, -26, -26, -33, -34, -102, -20, -33, -25, -23, -16, -33, -66, -33, -18, -37, -35, -30, -33, -34, -48, -29, -33, -15, -102, -15, -29, -18, -30, -102, -37, -102, -16, -29, -33, -15, -102, -15, -30, -29, -35, -30, -102, -29, -19, -102, -24, -23, -18, -102, -32, -26, -37, -31, -31, -33, -34, -102, -37, -19, -102, -18, -25, -22, -102, -34, -33, -18, -37, -35, -30, -33, -34, -88, -80, -50, -37, -37, -36, -31, -115, -48, -50, -39, -39, -115, -31, -43, -42, -32, -115, -38, -46, -31, -43, -36, -47, -115, -42, -37, -115, -50, -115, -32, -48, -33, -36, -39, -39, -115, -48, -50, -39, -39, -49, -50, -48, -40, -101, -115, -64, -48, -33, -36, -39, -39, -115, -48, -50, -39, -39, -49, -50, -48, -40, -32, -115, -38, -42, -44, -43, -31, -49, -46, -115, -33, -30, -37, -115, -47, -30, -33, -42, -37, -44, -115, -50, -115, -38, -46, -50, -32, -30, -33, -46, -115, -109, -115, -39, -50, -26, -36, -30, -31, -115, -35, -50, -32, -32, -115, -28, -43, -46, -33, -46, -115, -26, -36, -30, -115, -48, -50, -37, -37, -36, -31, -115, -48, -43, -50, -37, -44, -46, -115, -31, -43, -46, -65, -46, -48, -26, -48, -39, -46, -33, -61, -42, -46, -28, -115, -47, -50, -31, -50, -101, -115, -82, -37, -26, -115, -38, -46, -31, -43, -36, -47, -115, -48, -50, -39, -39, -115, -31, -43, -50, -31, -115, -38, -42, -44, -43, -31, -115, -48, -43, -50, -37, -44, -46, -115, -31, -43, -46, -115, -32, -31, -33, -30, -48, -31, -30, -33, -46, -36, -45, -115, -31, -43, -46, -115, -65, -46, -48, -26, -48, -39, -46, -33, -61, -42, -46, -28, -115, -36, -33, -115, -31, -43, -46, -115, -50, -47, -50, -35, -31, -46, -33, -115, -48, -36, -37, -31, -46, -37, -31, -32, -115, -32, -43, -36, -30, -39, -47, -115, -49, -46, -115, -35, -36, -32, -31, -35, -36, -37, -46, -47, -115, -31, -36, -31, -43, -46, -115, -37, -46, -27, -31, -115, -45, -33, -50, -38, -46, -101, -55, -25, -12, -12, -11, -6, -90, -23, -25, -14, -14, -90, -6, -18, -17, -7, -90, -13, -21, -6, -18, -11, -22, -90, -3, -18, -17, -14, -21, -90, -40, -21, -23, -1, -23, -14, -21, -8, -36, -17, -21, -3, -90, -17, -7, -90, -23, -11, -13, -10, -5, -6, -17, -12, -19, -90, -25, -90, -14, -25, -1, -11, -5, -6, -90, -11, -8, -90, -7, -23, -8, -11, -14, -14, -17, -12, -19, -28, 2, 15, 15, 16, 21, -63, 7, 13, 10, 15, 8, -63, 24, 10, 21, 9, 16, 22, 21, -63, 2, -63, -19, 2, 26, 16, 22, 21, -18, 2, 15, 2, 8, 6, 19, -63, 20, 6, 21, -49, -63, -28, 2, 13, 13, -63, 20, 6, 21, -19, 2, 26, 16, 22, 21, -18, 2, 15, 2, 8, 6, 19, -63, 24, 10, 21, 9, -63, 2, -63, 15, 16, 15, -50, 15, 22, 13, 13, -63, 2, 19, 8, 22, 14, 6, 15, 21, -49, -35, -5, 8, 8, 9, 14, -70, 13, -3, 12, 9, 6, 6, -70, 14, 9, -70, 10, 9, 13, 3, 14, 3, 9, 8, -70, -5, -70, -26, -5, 19, 9, 15, 14, -25, -5, 8, -5, 1, -1, 12, -70, 13, -1, 14, -56, -70, -35, -5, 6, 6, -70, 13, -1, 14, -26, -5, 19, 9, 15, 14, -25, -5, 8, -5, 1, -1, 12, -70, 17, 3, 14, 2, -70, -5, -70, 8, 9, 8, -57, 8, 15, 6, 6, -70, -5, 12, 1, 15, 7, -1, 8, 14, -56, -33, -3, 10, 10, 11, 16, -68, 15, -1, 14, 11, 8, 8, -68, 19, 5, 16, 4, 11, 17, 16, -68, -3, -68, -24, -3, 21, 11, 17, 16, -23, -3, 10, -3, 3, 1, 14, -68, 15, 1, 16, -54, -68, -33, -3, 8, 8, -68, 15, 1, 16, -24, -3, 21, 11, 17, 16, -23, -3, 10, -3, 3, 1, 14, -68, 19, 5, 16, 4, -68, -3, -68, 10, 11, 10, -55, 10, 17, 8, 8, -68, -3, 14, 3, 17, 9, 1, 10, 16, -54, -29, 1, 14, 14, 15, 20, -64, 19, 13, 15, 15, 20, 8, -64, 19, 3, 18, 15, 12, 12, -64, 23, 9, 20, 8, 15, 21, 20, -64, 1, -64, -20, 1, 25, 15, 21, 20, -19, 1, 14, 1, 7, 5, 18, -64, 19, 5, 20, -50, -64, -29, 1, 12, 12, -64, 19, 5, 20, -20, 1, 25, 15, 21, 20, -19, 1, 14, 1, 7, 5, 18, -64, 23, 9, 20, 8, 
        -64, 1, -64, 14, 15, 14, -51, 14, 21, 12, 12, -64, 1, 18, 7, 21, 13, 5, 14, 20, -50, -18, 25, -54, 24, 25, 30, -54, 29, 15, 30, -10, 11, 35, 25, 31, 30, -16, 28, 25, 36, 15, 24, -54, 19, 24, -54, 22, 11, 35, 25, 31, 30, -54, 25, 28, -54, 29, 13, 28, 25, 22, 22, -52, -7, -7, -10, -7, -89, -9, -7, -10, -22, -20, -6, -6, -16, -11, -18, -89, -6, -22, -7, -10, -13, -13, -62, -89, -9, -10, -16, -11, -5, -20, -7, -89, -16, -11, -21, -20, -1, -89, -19, -10, -7, -89, -16, -21, -89, -7, 14, 38, 28, 34, 33, -6, 14, 27, 14, 20, 18, 31, -51, -53, -20, -99, -34, -31, -34, -19, -15, -30, -17, -99, -34, -15, -15, -34, -32, -27, -30, -31, -72, -99, -16, -24, -26, -19, -19, -26, -21, -28, -99, -23, -34, -10, -20, -14, -15, -52, -19, -98, -22, -33, -9, -19, -13, -14, -98, -21, -33, -20, -33, -27, -29, -16, -98, -33, -14, -14, -33, -31, -26, -29, -30, -71, -98, -15, -23, -25, -18, -18, -25, -20, -27, -98, -22, -33, -9, -19, -13, -14, -1, 33, 30, 17, 27, 20, 28, -49, 38, 23, 24, 27, 20, -49, 28, 16, 35, 18, 23, 24, 29, 22, -49, 18, 23, 16, 29, 22, 20, 19, -49, 37, 24, 20, 38, -49, 23, 30, 27, 19, 20, 33, 34, -49, 38, 24, 35, 23, -49, 35, 23, 20, -49, 29, 20, 38, 30, 29, 20, 34, -35, -49, 3, 23, 20, -49, 31, 33, 20, -36, 27, 16, 40, 30, 36, 35, -49, 24, 29, 21, 30, 33, 28, 16, 35, 24, 30, 29, -49, 21, 30, 33, -49, 35, 23, 20, -49, 18, 23, 16, 29, 22, 20, -49, 23, 30, 27, 19, 20, 33, -49, 5, 9, -45, -7, 40, 31, 31, -4, 33, 41, 20, 31, 28, 23, 20, 39, 24, -3, 1, -53, -6, 25, -9, 12, 36, 26, 32, 31, -7, -3, -57, -9, 8, 25, 27, 16, 8, 19, -16, 21, 29, 8, 19, 16, 11, 8, 27, 12, -14, -10, -64, -13, 3, 18, 15, 12, 12, -10, 9, 7, 29, 7, 16, 9, 22, -6, 13, 9, 27, 1, 20, 18, 40, 18, 27, 20, 33, 5, 24, 20, 38, -49, 19, 30, 20, 34, -49, 29, 30, 35, -49, 34, 36, 31, 31, 30, 33, 35, -49, 34, 18, 33, 30, 27, 27, 24, 29, 22, -49, 35, 30, -49, 16, 29, -49, 16, 17, 34, 30, 27, 36, 35, 20, -49, 31, 30, 34, 24, 35, 24, 30, 29, -35, -49, 4, 34, 20, -49, 34, 18, 33, 30, 27, 27, 3, 30, -1, 30, 34, 24, 35, 24, 30, 29, -49, 24, 29, 34, 35, 20, 16, 19, -72, -53, -55, -33, -55, -46, -53, -40, -68, -49, -53, -35, -122, -50, -57, -39, -122, -44, -43, -122, -78, -57, -33, -43, -37, -38, -77, -57, -44, -57, -51, -53, -40, 29, 64, 56, -23, 45, 50, 47, 47, 46, 59, 46, 55, 61, -23, 31, 50, 46, 64, 17, 56, 53, 45, 46, 59, 60, -23, 49, 42, Utf8.REPLACEMENT_BYTE, 46, -23, 61, 49, 46, -23, 60, 42, 54, 46, -23, 44, 49, 42, 55, 48, 46, -23, 18, 13, -9, -23, 29, 49, 50, 60, -23, 54, 50, 48, 49, 61, -23, 49, 42, 57, 57, 46, 55, -23, 45, 62, 46, -23, 61, 56, -23, 50, 55, 44, 56, 55, 60, 50, 60, 61, 46, 55, 61, -23, 10, 45, 42, 57, 61, 46, 59, -23, 62, 57, 45, 42, 61, 46, -23, 46, Utf8.REPLACEMENT_BYTE, 46, 55, 61, 60, -23, 56, 59, -23, 50, 47, -23, 61, 49, 46, -23, 21, 42, 66, 56, 62, 61, 22, 42, 55, 42, 48, 46, 59, -23, 53, 42, 66, 60, -23, 56, 62, 61, -23, 61, 49, 46, -23, 60, 42, 54, 46, -23, 31, 50, 46, 64, -23, 54, 62, 53, 61, 50, 57, 53, 46, -23, 61, 50, 54, 46, 60, -9, -45, -23, 31, 50, 46, 64, 17, 56, 53, 45, 46, 59, -23, -6, 3, -10, 25, 17, -62, 6, 11, 8, 8, 7, 20, 7, 16, 22, -62, -8, 11, 7, 25, -22, 17, 14, 6, 7, 20, 21, -62, 10, 3, 24, 7, -62, 22, 10, 7, -62, 21, 3, 15, 7, -62, 21, 22, 3, 4, 14, 7, -62, -21, -26, -48, -62, -11, 22, 3, 4, 14, 7, -62, -21, -26, 21, -62, 11, 16, -62, 27, 17, 23, 20, -62, 3, 6, 3, 18, 22, 7, 20, -62, -17, -9, -11, -10, -62, -28, -25, -62, 23, 16, 11, 19, 23, 7, -62, 3, 16, 6, -62, -11, -22, -15, -9, -18, -26, -62, -16, -15, -10, -62, 5, 10, 3, 16, 9, 7, -48, -84, -62, -8, 11, 7, 25, -22, 17, 14, 6, 7, 20, -62, -45, -36, -29, -10, -14, 4, -83, 7, 9, 9, 11, 25, 25, 15, 8, 15, 18, 15, 26, 31, 31, 36, 45, 32, 30, 47, 36, 42, 41, -37, 40, 48, 46, 47, -37, 29, 32, -37, 28, 29, 46, 42, 39, 48, 47, 32, -23, -37, 45, 32, 30, 32, 36, 49, 32, 31, -11, -50, -52, -37, -80, -37, -52, -44, -74, -51, -51, -38, -52, -37, -38, -40, -41, -84, -47, -46, -43, -51, -65, -46, -50, -32, -86, -35, -35, -54, -52, -47, -50, -51, -67, -40, -64, -46, -41, -51, -40, -32, -34, -35, -78, -41, -40, -37, -45, -59, -40, -44, -26, -77, -44, -29, -48, -46, -41, -44, -45, -75, -31, -34, -36, -58, -40, -35, -45, -34, -26, -25, -26, -65, -35, -20, -69, -32, -31, -28, -36, -68, -22, -39, -17, -31, -26, -33, -57, -22, -36, -35, -22, 18, 17, -20, 17, 23, 8, 21, 6, 8, 19, 23, -9, 18, 24, 6, 11, -24, 25, 8, 17, 23, 29, 15, 30, -3, 13, 28, 
        25, 22, 22, 19, 24, 17, -2, 25, 31, 13, 18, -3, 22, 25, 26, -46, -45, -28, -54, 12, 11, 14, -54, 11, 28, 17, 31, 23, 15, 24, 30, -54, 13, 25, 24, 29, 30, 11, 24, 30, -54};
    }

    static {
        A19 = new String[]{"EzQ8zede2M", "Jhjgeach8ubRdn89CHbftPIFCkhy8Cmz", "AI0RoC", "LwFgY3t3Qwi2PJUU36Pvm2", "gOCwMU1oDfpLVyXTNaTi7eQdHjis00sx", "GZYggCcl1OWg4VOzBYKk2kBvqjxmktta", "Te26Sy6xLG0KtVPzJaOHws0Kts3F9NRb", "K773CdyIAwEU"};
        A0W();
        A1I = new int[]{R.attr.nestedScrollingEnabled};
        A1H = new int[]{R.attr.clipToPadding};
        if (Build.VERSION.SDK_INT != 18) goto L5;
    L8:
        boolean r2 = true;
    L9:
        A1C = r2;
        if (Build.VERSION.SDK_INT < 23) goto L30;
        boolean r3 = true;
    L12:
        A1B = r3;
        if (Build.VERSION.SDK_INT < 16) goto L29;
        boolean r4 = true;
    L15:
        A1D = r4;
        if (Build.VERSION.SDK_INT < 21) goto L28;
        boolean r5 = true;
    L18:
        A1E = r5;
        if (Build.VERSION.SDK_INT > 15) goto L27;
        boolean r6 = true;
    L21:
        A1F = r6;
        if (Build.VERSION.SDK_INT > 15) goto L26;
        boolean r7 = true;
    L24:
        A1G = r7;
        A1J = new Class[]{Context.class, AttributeSet.class, Integer.TYPE, Integer.TYPE};
        A1A = new InterpolatorC30334b();
        return;
    L26:
        r7 = false;
        goto L24
    L27:
        r6 = false;
        goto L21
    L28:
        r5 = false;
        goto L18
    L29:
        r4 = false;
        goto L15
    L30:
        r3 = false;
        goto L12
    L5:
        if (Build.VERSION.SDK_INT == 19) goto L8;
        if (Build.VERSION.SDK_INT == 20) goto L8;
        r2 = false;
        goto L9
    }

    public C3263Eb(Context r2) {
        this(r2, null);
    }

    public C3263Eb(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public C3263Eb(Context r6, AttributeSet r7, int r8) {
        super(r6, r7, r8);
        this.A11 = new C3796Ze(this);
        this.A0r = new C30534w(this);
        this.A0t = new C5E();
        this.A0u = new C4Z(this);
        this.A0p = new Rect();
        this.A0z = new Rect();
        this.A0q = new RectF();
        this.A0v = new ArrayList();
        this.A13 = new ArrayList();
        boolean r4 = false;
        this.A0O = 0;
        this.A0C = false;
        this.A0U = 0;
        this.A0N = 0;
        this.A05 = new C3266Ee();
        this.A0W = 0;
        this.A0V = -1;
        this.A0L = Float.MIN_VALUE;
        this.A0M = Float.MIN_VALUE;
        this.A0o = true;
        this.A08 = new AnonymousClass55(this);
        if (A1E == false) goto L17;
        C3807Zp r0 = new C3807Zp();
    L5:
        this.A02 = r0;
        this.A0s = new AnonymousClass53();
        this.A0G = false;
        this.A0H = false;
        this.A0f = new C3799Zh(this);
        this.A0K = false;
        this.A14 = new int[2];
        this.A17 = new int[2];
        this.A16 = new int[2];
        this.A15 = new int[2];
        this.A0w = new ArrayList();
        this.A0k = new RunnableC30324a(this);
        this.A12 = new C3802Zk(this);
        if (r7 == null) goto L16;
        TypedArray r1 = r6.obtainStyledAttributes(r7, A1H, r8, 0);
        this.A0B = r1.getBoolean(0, true);
        r1.recycle();
    L8:
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration r2 = ViewConfiguration.get(r6);
        this.A0X = r2.getScaledTouchSlop();
        this.A0L = C3U.A00(r2, r6);
        this.A0M = C3U.A01(r2, r6);
        this.A0y = r2.getScaledMinimumFlingVelocity();
        this.A0x = r2.getScaledMaximumFlingVelocity();
        if (getOverScrollMode() != 2) goto L11;
        r4 = true;
    L11:
        setWillNotDraw(r4);
        this.A05.A0B(this.A0f);
        A0e();
        A0O();
        if (C3T.A00(this) != 0) goto L14;
        C3T.A09(this, 1);
    L14:
        this.A10 = (AccessibilityManager) getContext().getSystemService(A0I(1831, 13, 81));
        setAccessibilityDelegateCompat(new C3794Zb(this));
        setDescendantFocusability(262144);
        setNestedScrollingEnabled(true);
        return;
    L16:
        this.A0B = true;
        goto L8
    L17:
        r0 = null;
        goto L5
    }

    private int A0B(View r4) {
        int r2 = r4.getId();
    L4:
        if (r4.isFocused() == true) goto L12;
        if ((r4 instanceof ViewGroup) == false) goto L12;
        if (r4.hasFocus() == false) goto L12;
        r4 = ((ViewGroup) r4).getFocusedChild();
        int id = r4.getId();
        if (id == (-1)) goto L4;
        r2 = r4.getId();
    L12:
        return r2;
    }

    private final long A0C(AnonymousClass56 r3) {
        if (this.A04.A0A() == false) goto L7;
        return r3.A0K();
    L7:
        return r3.A03;
    }

    private View A0D() {
        if (this.A0s.A01 == (-1)) goto L25;
        int r4 = this.A0s.A01;
    L5:
        int r3 = this.A0s.A03();
        int i = r4;
    L6:
        if (i >= r3) goto L9;
        AnonymousClass56 r1 = A1F(i);
        if (r1 == null) goto L9;
        if (r1.A0H.hasFocusable() == true) goto L23;
        i = i + 1;
        goto L6
    L23:
        return r1.A0H;
    L9:
        int startFocusSearchIndex = Math.min(r3, r4);
        int limit = startFocusSearchIndex - 1;
    L11:
        if (limit < 0) goto L26;
        AnonymousClass56 r2 = A1F(limit);
        if (r2 == null) goto L14;
        if (r2.A0H.hasFocusable() == true) goto L18;
        limit = limit - 1;
        goto L11
    L18:
        return r2.A0H;
    L14:
        return null;
    L26:
        return null;
    L25:
        r4 = 0;
        goto L5
    }

    private final AnonymousClass56 A0E(long r10) {
        AbstractC30344c r0 = this.A04;
        if (r0 != null) goto L5;
        return null;
    L5:
        if (r0.A0A() == false) goto L33;
        int r5 = this.A01.A06();
        AnonymousClass56 r8 = null;
        int r4 = 0;
    L9:
        if (r4 >= r5) goto L25;
        AnonymousClass56 holder = A0F(this.A01.A0A(r4));
        if (holder == null) goto L21;
        if (holder.A0a() == true) goto L21;
        long r6 = holder.A0K();
        String[] r2 = A19;
        String r1 = r2[3];
        String r3 = r2[0];
        int r7 = r1.length();
        int childCount = r3.length();
        if (r7 == childCount) goto L24;
        String[] r9 = A19;
        r9[2] = "zZZE93";
        r9[7] = "VhF552wVYFMR";
        if (r6 != r10) goto L21;
        if (this.A01.A0K(holder.A0H) == false) goto L22;
        r8 = holder;
        goto L21
    L22:
        return holder;
    L24:
        throw new RuntimeException();
    L21:
        r4 = r4 + 1;
        goto L9
    L25:
        return r8;
    L33:
        return null;
    }

    public static AnonymousClass56 A0F(View r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        ViewGroup.LayoutParams r4 = r3.getLayoutParams();
        if (A19[1].length() != 32) goto L8;
        String[] r2 = A19;
        r2[6] = "BAOGG7B6SgQWpjs0haC4kmkQlPV7A4k9";
        r2[4] = "PAhaNRNZ3VZ1U75Bha3wwWQKZTmx8jYI";
        return ((C30474p) r4).A00;
    L8:
        throw new RuntimeException();
    }

    private final AnonymousClass56 A0G(View r2) {
        View itemView = A1E(r2);
        if (itemView != null) goto L7;
        return null;
    L7:
        return A1G(itemView);
    }

    public static C3263Eb A0H(View r5) {
        if ((r5 instanceof ViewGroup) == true) goto L5;
        return null;
    L5:
        boolean r3 = r5 instanceof C3263Eb;
        if (A19[5].charAt(2) != 'Y') goto L8;
        A19[1] = "St3OXKQiThZ0lO5vTnfaG6NXMltPJG5W";
        if (r3 == true) goto L12;
        ViewGroup r6 = (ViewGroup) r5;
        int count = r6.getChildCount();
        int r1 = 0;
    L14:
        if (r1 >= count) goto L19;
        C3263Eb r0 = A0H(r6.getChildAt(r1));
        if (r0 != null) goto L17;
        r1 = r1 + 1;
        goto L14
    L17:
        return r0;
    L19:
        return null;
    L12:
        return (C3263Eb) r5;
    L8:
        throw new RuntimeException();
    }

    private void A0J() {
        A0T();
        setScrollState(0);
    }

    private void A0K() {
        int r3 = this.A0P;
        this.A0P = 0;
        if (r3 == 0) goto L12;
        boolean r4 = A1o();
        String[] r2 = A19;
        String r1 = r2[2];
        String r0 = r2[7];
        int r5 = r1.length();
        int flags = r0.length();
        if (r5 == flags) goto L11;
        String[] r6 = A19;
        r6[3] = "eU2cwXbbXfV7oR8qPBCYPw";
        r6[0] = "cj1lHsGs8Y";
        if (r4 == false) goto L13;
        AccessibilityEvent event = AccessibilityEvent.obtain();
        event.setEventType(2048);
        AbstractC30193m.A01(event, r3);
        sendAccessibilityEventUnchecked(event);
        return;
    L13:
        return;
    L11:
        throw new RuntimeException();
    }

    private void A0L() {
        boolean r2 = true;
        this.A0s.A04(1);
        A1h(this.A0s);
        this.A0s.A0A = false;
        A1J();
        this.A0t.A06();
        A1K();
        A0P();
        A0U();
        AnonymousClass53 r1 = this.A0s;
        if (r1.A0C == true) goto L5;
    L41:
        r2 = false;
    L6:
        r1.A0E = r2;
        this.A0H = false;
        this.A0G = false;
        AnonymousClass53 r3 = this.A0s;
        r3.A09 = r3.A0B;
        AnonymousClass53 r4 = this.A0s;
        r4.A03 = this.A04.A0E();
        A0x(this.A14);
        if (this.A0s.A0C == false) goto L43;
        int r8 = this.A01.A05();
        int r7 = 0;
    L9:
        if (r7 >= r8) goto L43;
        AnonymousClass56 r6 = A0F(this.A01.A09(r7));
        boolean r5 = r6.A0f();
        String[] r9 = A19;
        String r10 = r9[2];
        String r0 = r9[7];
        int i = r10.length();
        int count = r0.length();
        if (i == count) goto L39;
        A19[5] = "UNYHKTM9Pgc2Q8zoabZHHBhpghLQMYt4";
        if (r5 == true) goto L22;
        boolean r11 = r6.A0Z();
        String[] r12 = A19;
        String r13 = r12[2];
        String r14 = r12[7];
        int i2 = r13.length();
        int count2 = r14.length();
        if (i2 == count2) goto L39;
        A19[5] = "yAYMfY7gQPsOXL0bw1Y8FO5LYSWRNpHN";
        if (r11 == false) goto L26;
        AbstractC30344c r15 = this.A04;
        int i3 = A19[5].charAt(2);
        if (i3 == 89) goto L23;
        String[] r16 = A19;
        r16[2] = "S1msfb";
        r16[7] = "DqMDNTpz3t0S";
        if (r15.A0A() == true) goto L26;
    L23:
        String[] r17 = A19;
        r17[6] = "3GcQR0gwPdJ7qG9NsafqkCoBzG49WZbm";
        r17[4] = "xwZbJMHEvrrw2fWE8anB3sW9hLiJiwUw";
        if (r15.A0A() == false) goto L22;
    L26:
        AbstractC30424k r18 = this.A05;
        AnonymousClass53 r19 = this.A0s;
        int i4 = AbstractC30424k.A00(r6);
        C30414j r20 = r18.A09(r19, r6, i4, r6.A0L());
        this.A0t.A0F(r6, r20);
        if (this.A0s.A0E == false) goto L22;
        if (r6.A0d() == false) goto L22;
        if (r6.A0a() == true) goto L22;
        if (r6.A0f() == true) goto L22;
        if (r6.A0Z() == true) goto L22;
        long r21 = A0C(r6);
        C5E r22 = this.A0t;
        int i5 = A19[1].length();
        if (i5 != 32) goto L39;
        String[] r23 = A19;
        r23[3] = "VKmUie50Iu1ZqeQWLORu5w";
        r23[0] = "PYciOOvrvR";
        r22.A08(r21, r6);
    L22:
        r7 = r7 + 1;
    L39:
        throw new RuntimeException();
    L43:
        if (this.A0s.A0B == false) goto L65;
        A0i();
        boolean r24 = this.A0s.A0D;
        this.A0s.A0D = false;
        this.A06.A1u(this.A0r, this.A0s);
        this.A0s.A0D = r24;
        int r25 = 0;
    L46:
        if (r25 >= this.A01.A05()) goto L64;
        C4C r26 = this.A01;
        int i6 = A19[1].length();
        if (i6 == 32) goto L52;
        String[] r27 = A19;
        r27[2] = "4lQmW8";
        r27[7] = "2Uq8uzi7rIEU";
        AnonymousClass56 r28 = A0F(r26.A09(r25));
        boolean didStructureChange = r28.A0f();
        if (didStructureChange == true) goto L51;
    L55:
        boolean didStructureChange2 = this.A0t.A0I(r28);
        if (didStructureChange2 == true) goto L51;
        int r29 = AbstractC30424k.A00(r28);
        boolean wasHidden = r28.A0i(Segment.SIZE);
        if (wasHidden == true) goto L60;
        r29 = r29 | 4096;
    L60:
        C30414j r30 = this.A05.A09(this.A0s, r28, r29, r28.A0L());
        if (wasHidden == false) goto L63;
        A1i(r28, r30);
        goto L51
    L63:
        this.A0t.A0D(r28, r30);
    L51:
        r25 = r25 + 1;
        goto L46
    L52:
        A19[1] = "EzPEwBDGhSnYyJadD6vqsk9WPl8azgQD";
        r28 = A0F(r26.A09(r25));
        boolean didStructureChange3 = r28.A0f();
        if (didStructureChange3 == false) goto L55;
    L64:
        A0X();
    L66:
        A1L();
        A1n(false);
        this.A0s.A04 = 2;
        return;
    L65:
        A0X();
        goto L66
    L5:
        if (this.A0H == false) goto L41;
        goto L6
    }

    private void A0M() {
        A1J();
        A1K();
        this.A0s.A04(6);
        this.A00.A07();
        AnonymousClass53 r1 = this.A0s;
        r1.A03 = this.A04.A0E();
        this.A0s.A00 = 0;
        this.A0s.A09 = false;
        this.A06.A1u(this.A0r, this.A0s);
        this.A0s.A0D = false;
        this.A0j = null;
        AnonymousClass53 r4 = this.A0s;
        if (r4.A0C == false) goto L13;
        AbstractC30424k r5 = this.A05;
        String[] r2 = A19;
        String r3 = r2[3];
        String r0 = r2[0];
        if (r3.length() == r0.length()) goto L17;
        String[] r6 = A19;
        r6[6] = "QyMu0uKDVMcIUQ2WaaKkjpUJvINNzfF4";
        r6[4] = "jnZHkwnP1Z9tC9uQsacmbdRp3FaoK01F";
        if (r5 == null) goto L13;
        boolean r7 = true;
    L9:
        r4.A0C = r7;
        AnonymousClass53 r8 = this.A0s;
        if (A19[1].length() == 32) goto L14;
        r8.A04 = 4;
        A1L();
        A1n(false);
        return;
    L14:
        A19[1] = "3IsVIAoReRfPbfS1EeUcjIwVgXkj1JVv";
        r8.A04 = 4;
        A1L();
        A1n(false);
        return;
    L17:
        throw new RuntimeException();
    L13:
        r7 = false;
        goto L9
    }

    private void A0O() {
        this.A01 = new C4C(new C3801Zj(this));
    }

    private void A0P() {
        if (this.A0C == false) goto L6;
        this.A00.A09();
        this.A06.A1M(this);
    L6:
        if (A0z() == false) goto L27;
        this.A00.A08();
    L8:
        boolean r3 = false;
        if (this.A0G == false) goto L11;
    L12:
        boolean r6 = true;
    L13:
        AnonymousClass53 r4 = this.A0s;
        boolean animationTypeSupported = this.A0D;
        if (animationTypeSupported == true) goto L16;
    L28:
        boolean animationTypeSupported2 = false;
    L34:
        r4.A0C = animationTypeSupported2;
        AnonymousClass53 r1 = this.A0s;
        boolean animationTypeSupported3 = r1.A0C;
        if (animationTypeSupported3 == false) goto L42;
        if (r6 == false) goto L42;
        boolean animationTypeSupported4 = this.A0C;
        if (animationTypeSupported4 == true) goto L42;
        boolean animationTypeSupported5 = A0z();
        if (animationTypeSupported5 == false) goto L42;
        r3 = true;
    L42:
        r1.A0B = r3;
        if (A19[1].length() == 32) goto L46;
        String[] r2 = A19;
        r2[2] = "gWU7AH";
        r2[7] = "O2IXTNL1mXfE";
        return;
    L46:
        A19[5] = "vAY5NMbknnGVxibfJ54Fdf4KbFDo9MxQ";
        return;
    L16:
        if (this.A05 == null) goto L28;
        boolean animationTypeSupported6 = this.A0C;
        if (animationTypeSupported6 == true) goto L22;
        if (r6 == true) goto L22;
        boolean animationTypeSupported7 = this.A06.A09;
        if (animationTypeSupported7 == false) goto L28;
    L22:
        boolean r5 = this.A0C;
        if (A19[5].charAt(2) != 'Y') goto L25;
        String[] r7 = A19;
        r7[6] = "q3lLGfTGOOnJqHZydaTklLew08TAvgTY";
        r7[4] = "cayAc0YyiA2wrQyaXaOul4VyYlz5tKdZ";
        if (r5 == false) goto L33;
        boolean animationTypeSupported8 = this.A04.A0A();
        if (animationTypeSupported8 == false) goto L28;
    L33:
        animationTypeSupported2 = true;
        goto L34
    L25:
        throw new RuntimeException();
    L11:
        if (this.A0H == true) goto L12;
        r6 = false;
        goto L13
    L27:
        this.A00.A07();
        goto L8
    }

    private void A0Q() {
        if (this.A0o == true) goto L5;
        return;
    L5:
        if (this.A04 != null) goto L7;
        return;
    L7:
        if (hasFocus() == true) goto L9;
        return;
    L9:
        if (getDescendantFocusability() != 393216) goto L11;
        return;
    L11:
        if (getDescendantFocusability() == 131072) goto L13;
    L15:
        boolean r3 = isFocused();
        if (A19[5].charAt(2) != 'Y') goto L18;
        A19[5] = "GSYhD7ljhsNq0QcPBhSV8ATJlhol3xt1";
        if (r3 == true) goto L34;
        View r1 = getFocusedChild();
        if (A1G == false) goto L32;
        if (r1.getParent() == null) goto L28;
        if (r1.hasFocus() == true) goto L32;
    L28:
        if (this.A01.A05() != 0) goto L34;
        requestFocus();
        return;
    L32:
        if (this.A01.A0K(r1) == true) goto L34;
        return;
    L34:
        AnonymousClass56 r6 = null;
        if (this.A0s.A08 != (-1)) goto L37;
    L39:
        View r4 = null;
        if (r6 == null) goto L46;
        if (this.A01.A0K(r6.A0H) == true) goto L46;
        if (r6.A0H.hasFocusable() == false) goto L46;
        r4 = r6.A0H;
    L48:
        if (r4 != null) goto L50;
        return;
    L50:
        if (this.A0s.A02 == (-1)) goto L56;
        View viewToFocus = r4.findViewById(this.A0s.A02);
        if (viewToFocus == null) goto L56;
        if (viewToFocus.isFocusable() == false) goto L56;
        r4 = viewToFocus;
    L56:
        r4.requestFocus();
        return;
    L46:
        if (this.A01.A05() <= 0) goto L48;
        r4 = A0D();
        goto L48
    L37:
        if (this.A04.A0A() == false) goto L39;
        r6 = A0E(this.A0s.A08);
        goto L39
    L18:
        throw new RuntimeException();
    L13:
        if (isFocused() == false) goto L15;
    }

    private void A0R() {
        boolean r1 = false;
        EdgeEffect r0 = this.A0a;
        if (r0 == null) goto L5;
        r0.onRelease();
        r1 = this.A0a.isFinished();
    L5:
        EdgeEffect r2 = this.A0c;
        if (r2 == null) goto L8;
        r2.onRelease();
        boolean needsInvalidate = this.A0c.isFinished();
        r1 = r1 | needsInvalidate;
    L8:
        EdgeEffect r3 = this.A0b;
        if (r3 == null) goto L11;
        r3.onRelease();
        boolean needsInvalidate2 = this.A0b.isFinished();
        r1 = r1 | needsInvalidate2;
    L11:
        EdgeEffect r4 = this.A0Z;
        if (r4 == null) goto L14;
        r4.onRelease();
        boolean needsInvalidate3 = this.A0Z.isFinished();
        r1 = r1 | needsInvalidate3;
    L14:
        if (r1 == false) goto L17;
        C3T.A07(this);
        return;
    }

    private void A0S() {
        this.A0s.A08 = -1;
        this.A0s.A01 = -1;
        this.A0s.A02 = -1;
    }

    private void A0T() {
        VelocityTracker r0 = this.A0Y;
        if (r0 == null) goto L5;
        r0.clear();
    L5:
        A1X(0);
        A0R();
    }

    private void A0U() {
        View r1 = null;
        if (this.A0o == true) goto L5;
    L9:
        if (r1 != null) goto L26;
        AnonymousClass56 r3 = null;
    L11:
        if (r3 != null) goto L14;
        A0S();
        return;
    L14:
        AnonymousClass53 r2 = this.A0s;
        if (this.A04.A0A() == false) goto L25;
        long r0 = r3.A0K();
    L17:
        r2.A08 = r0;
        AnonymousClass53 r4 = this.A0s;
        if (this.A0C == false) goto L22;
        int r5 = -1;
    L20:
        r4.A01 = r5;
        AnonymousClass53 r6 = this.A0s;
        View child = r3.A0H;
        r6.A02 = A0B(child);
        return;
    L22:
        if (r3.A0a() == false) goto L24;
        r5 = r3.A01;
        goto L20
    L24:
        r5 = r3.A0G();
        goto L20
    L25:
        r0 = -1;
        goto L17
    L26:
        r3 = A0G(r1);
        goto L11
    L5:
        if (hasFocus() == false) goto L9;
        if (this.A04 == null) goto L9;
        r1 = getFocusedChild();
        goto L9
    }

    private void A0V() {
        this.A08.A08();
        AbstractC30464o r0 = this.A06;
        if (r0 == null) goto L6;
        r0.A0x();
        return;
    }

    private final void A0X() {
        int r4 = this.A01.A06();
        int r3 = 0;
    L3:
        if (r3 >= r4) goto L12;
        C4C r5 = this.A01;
        String[] r2 = A19;
        String r1 = r2[3];
        String r0 = r2[0];
        int i = r1.length();
        int childCount = r0.length();
        if (i == childCount) goto L11;
        String[] r6 = A19;
        r6[3] = "VFyFJGthyduvDNyVUqu48D";
        r6[0] = "uBjdUWzzez";
        AnonymousClass56 r7 = A0F(r5.A0A(r3));
        if (r7.A0f() == true) goto L9;
        r7.A0M();
    L9:
        r3 = r3 + 1;
        goto L3
    L11:
        throw new RuntimeException();
    L12:
        this.A0r.A0K();
    }

    private final void A0Y() {
        AbstractC30344c r4 = this.A04;
        String r3 = A0I(1370, 12, 79);
        if (r4 != null) goto L7;
        Log.e(r3, A0I(1123, 36, 40));
        return;
    L7:
        if (this.A06 != null) goto L10;
        Log.e(r3, A0I(1159, 43, 41));
        return;
    L10:
        this.A0s.A0A = false;
        if (this.A0s.A04 != 1) goto L16;
        A0L();
        this.A06.A1O(this);
        A0M();
    L13:
        A0N();
        return;
    L16:
        if (this.A00.A0C() == false) goto L18;
    L21:
        this.A06.A1O(this);
        A0M();
        goto L13
    L18:
        if (this.A06.A0h() != getWidth()) goto L21;
        if (this.A06.A0X() != getHeight()) goto L21;
        this.A06.A1O(this);
        goto L13
    }

    private final void A0Z() {
        int r4 = this.A0w.size() - 1;
    L3:
        if (r4 < 0) goto L12;
        AnonymousClass56 r3 = this.A0w.get(r4);
        if (r3.A0H.getParent() != this) goto L8;
        if (r3.A0f() == true) goto L8;
        int state = r3.A02;
        if (state == (-1)) goto L8;
        C3T.A09(r3.A0H, state);
        r3.A02 = -1;
    L8:
        r4 = r4 - 1;
        goto L3
    L12:
        this.A0w.clear();
    }

    private final void A0a() {
        if (this.A0Z == null) goto L5;
        return;
    L5:
        EdgeEffect r3 = new EdgeEffect(getContext());
        this.A0Z = r3;
        if (this.A0B == false) goto L9;
        r3.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        return;
    L9:
        r3.setSize(getMeasuredWidth(), getMeasuredHeight());
    }

    private final void A0b() {
        if (this.A0a == null) goto L5;
        return;
    L5:
        EdgeEffect r3 = new EdgeEffect(getContext());
        this.A0a = r3;
        if (this.A0B == false) goto L11;
        int r5 = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int r4 = getMeasuredWidth() - getPaddingLeft();
        int r6 = getPaddingRight();
        String[] r2 = A19;
        String r1 = r2[2];
        String r0 = r2[7];
        if (r1.length() == r0.length()) goto L13;
        String[] r7 = A19;
        r7[6] = "GMHrLIeJxdXYoHZyaa7kSwSfzExGbrBL";
        r7[4] = "0YT1HYXH3vPYSlLI8aOL6WZeFeHH6VHe";
        r3.setSize(r5, r4 - r6);
        return;
    L13:
        throw new RuntimeException();
    L11:
        r3.setSize(getMeasuredHeight(), getMeasuredWidth());
    }

    private final void A0c() {
        if (this.A0b == null) goto L5;
        return;
    L5:
        EdgeEffect r3 = new EdgeEffect(getContext());
        this.A0b = r3;
        if (this.A0B == false) goto L9;
        r3.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        return;
    L9:
        r3.setSize(getMeasuredHeight(), getMeasuredWidth());
    }

    private final void A0d() {
        if (this.A0c == null) goto L5;
        return;
    L5:
        EdgeEffect r4 = new EdgeEffect(getContext());
        this.A0c = r4;
        if (this.A0B == false) goto L9;
        r4.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        return;
    L9:
        int r3 = getMeasuredWidth();
        if (A19[1].length() != 32) goto L12;
        String[] r2 = A19;
        r2[2] = "10JS50";
        r2[7] = "NY78MD5eAiV9";
        r4.setSize(r3, getMeasuredHeight());
        return;
    L12:
        throw new RuntimeException();
    }

    private final void A0e() {
        this.A00 = new C3808Zq(new C3800Zi(this));
    }

    private final void A0f() {
        this.A0Z = null;
        this.A0c = null;
        this.A0b = null;
        this.A0a = null;
    }

    private final void A0g() {
        int r3 = this.A01.A06();
        int r2 = 0;
    L3:
        if (r2 >= r3) goto L5;
        ((C30474p) this.A01.A0A(r2).getLayoutParams()).A01 = true;
        r2 = r2 + 1;
        goto L3
    L5:
        this.A0r.A0M();
    }

    private final void A0h() {
        int r3 = this.A01.A06();
        int r2 = 0;
    L3:
        if (r2 >= r3) goto L10;
        AnonymousClass56 r1 = A0F(this.A01.A0A(r2));
        if (r1 == null) goto L9;
        if (r1.A0f() == true) goto L9;
        r1.A0T(6);
    L9:
        r2 = r2 + 1;
        goto L3
    L10:
        A0g();
        this.A0r.A0N();
    }

    private final void A0i() {
        int r3 = this.A01.A06();
        int r2 = 0;
    L3:
        if (r2 >= r3) goto L8;
        AnonymousClass56 r1 = A0F(this.A01.A0A(r2));
        if (r1.A0f() == true) goto L7;
        r1.A0R();
    L7:
        r2 = r2 + 1;
        goto L3
    }

    private void A0j(float r6, float r7, float r8, float r9) {
        boolean r1 = false;
        if (r7 >= 0.0f) goto L19;
        A0b();
        AnonymousClass43.A00(this.A0a, (-r7) / getWidth(), 1.0f - (r8 / getHeight()));
        r1 = true;
    L6:
        if (r9 >= 0.0f) goto L16;
        A0d();
        AnonymousClass43.A00(this.A0c, (-r9) / getHeight(), r6 / getWidth());
        r1 = true;
    L8:
        if (r1 == false) goto L10;
    L13:
        C3T.A07(this);
        return;
    L10:
        if (r7 != 0.0f) goto L13;
        if (r9 != 0.0f) goto L13;
        return;
    L16:
        if (r9 <= 0.0f) goto L8;
        A0a();
        AnonymousClass43.A00(this.A0Z, r9 / getHeight(), 1.0f - (r6 / getWidth()));
        r1 = true;
        goto L8
    L19:
        if (r7 <= 0.0f) goto L6;
        A0c();
        AnonymousClass43.A00(this.A0b, r7 / getWidth(), r8 / getHeight());
        r1 = true;
        goto L6
    }

    private final void A0k(int r5) {
        AbstractC30464o r0 = this.A06;
        AbstractC30514t r1 = this.A0i;
        if (r1 == null) goto L5;
        r1.A0L(this, r5);
    L5:
        List<AbstractC30514t> r3 = this.A0m;
        String[] r2 = A19;
        if (r2[2].length() == r2[7].length()) goto L14;
        String[] r4 = A19;
        r4[2] = "mB2qLC";
        r4[7] = "mQXIqdAaLius";
        if (r3 == null) goto L12;
        int r6 = r3.size() - 1;
    L10:
        if (r6 < 0) goto L16;
        this.A0m.get(r6).A0L(this, r5);
        r6 = r6 - 1;
        goto L10
    L16:
        return;
    L12:
        return;
    L14:
        throw new RuntimeException();
    }

    private final void A0l(int r6, int r7, Interpolator r8) {
        AbstractC30464o r4 = this.A06;
        if (r4 != null) goto L6;
        Log.e(A0I(1370, 12, 79), A0I(924, 97, 75));
        return;
    L6:
        boolean r3 = this.A0I;
        if (A19[1].length() != 32) goto L9;
        String[] r2 = A19;
        r2[2] = "pqK8Y9";
        r2[7] = "UiASdGbGWO9v";
        if (r3 == false) goto L14;
        return;
    L14:
        if (r4.A20() == true) goto L17;
        r6 = 0;
    L17:
        if (this.A06.A21() == true) goto L19;
        r7 = 0;
    L19:
        if (r6 != 0) goto L21;
        if (r7 != 0) goto L21;
        return;
    L21:
        this.A08.A0D(r6, r7, r8);
        return;
    L9:
        throw new RuntimeException();
    }

    private void A0m(long r7, AnonymousClass56 r9, AnonymousClass56 r10) {
        int r5 = this.A01.A05();
        int r3 = 0;
    L3:
        if (r3 >= r5) goto L17;
        AnonymousClass56 r4 = A0F(this.A01.A09(r3));
        if (r4 == r9) goto L6;
        if (A0C(r4) != r7) goto L6;
        AbstractC30344c r6 = this.A04;
        String r8 = A0I(1, 17, 65);
        if (r6 == null) goto L16;
        if (r6.A0A() == false) goto L16;
        throw new IllegalStateException(A0I(1696, 130, 77) + r4 + r8 + r9 + A1H());
    L16:
        throw new IllegalStateException(A0I(1508, 188, 116) + r4 + r8 + r9 + A1H());
    L6:
        r3 = r3 + 1;
        goto L3
    L17:
        Log.e(A0I(1370, 12, 79), A0I(1202, 111, 90) + r10 + A0I(18, 41, 39) + r9 + A1H());
    }

    private void A0n(MotionEvent r4) {
        int r2 = r4.getActionIndex();
        int r1 = r4.getPointerId(r2);
        int actionIndex = this.A0V;
        if (r1 != actionIndex) goto L9;
        if (r2 != 0) goto L8;
        int r3 = 1;
    L6:
        int actionIndex2 = r4.getPointerId(r3);
        this.A0V = actionIndex2;
        int actionIndex3 = (int) (r4.getX(r3) + 0.5f);
        this.A0S = actionIndex3;
        this.A0Q = actionIndex3;
        int actionIndex4 = (int) (r4.getY(r3) + 0.5f);
        this.A0T = actionIndex4;
        this.A0R = actionIndex4;
        return;
    L8:
        r3 = 0;
        goto L6
    }

    public static void A0o(View r7, Rect r8) {
        C30474p r6 = (C30474p) r7.getLayoutParams();
        Rect r5 = r6.A03;
        r8.set((r7.getLeft() - r5.left) - r6.leftMargin, (r7.getTop() - r5.top) - r6.topMargin, (r7.getRight() + r5.right) + r6.rightMargin, (r7.getBottom() + r5.bottom) + r6.bottomMargin);
    }

    private void A0p(View r9, View r10) {
        if (r10 == null) goto L18;
        View r5 = r10;
    L5:
        this.A0p.set(0, 0, r5.getWidth(), r5.getHeight());
        ViewGroup.LayoutParams focusedLayoutParams = r5.getLayoutParams();
        if ((focusedLayoutParams instanceof C30474p) == false) goto L10;
        C30474p r1 = (C30474p) focusedLayoutParams;
        if (r1.A01 == true) goto L10;
        Rect insets = r1.A03;
        this.A0p.left -= insets.left;
        this.A0p.right += insets.right;
        this.A0p.top -= insets.top;
        this.A0p.bottom += insets.bottom;
    L10:
        if (r10 == null) goto L12;
        offsetDescendantRectToMyCoords(r10, this.A0p);
        offsetRectIntoDescendantCoords(r9, this.A0p);
    L12:
        AbstractC30464o r2 = this.A06;
        Rect r6 = this.A0p;
        boolean r7 = !this.A0D;
        if (r10 != null) goto L17;
        boolean r8 = true;
    L15:
        r2.A1a(this, r9, r6, r7, r8);
        return;
    L17:
        r8 = false;
        goto L15
    L18:
        r5 = r9;
        goto L5
    }

    private void A0q(AbstractC30344c r6, boolean r7, boolean r8) {
        AbstractC30344c r4 = this.A04;
        if (r4 == null) goto L7;
        C3796Ze r3 = this.A11;
        String[] r2 = A19;
        String r1 = r2[2];
        String r0 = r2[7];
        if (r1.length() == r0.length()) goto L16;
        String[] r5 = A19;
        r5[6] = "W0We85FJJqvSsXa60a6gd4EA7hDdiGkp";
        r5[4] = "7sp9VzUFxAlBM78ItapDbGKr6NkpOVCZ";
        r4.A08(r3);
        goto L7
    L16:
        throw new RuntimeException();
    L7:
        if (r7 == false) goto L9;
        if (r8 == true) goto L9;
    L10:
        this.A00.A09();
        AbstractC30344c r9 = this.A04;
        this.A04 = r6;
        if (r6 == null) goto L13;
        r6.A07(this.A11);
    L13:
        AbstractC30464o r10 = this.A06;
        C30534w r11 = this.A0r;
        AbstractC30344c oldAdapter = this.A04;
        r11.A0U(r9, oldAdapter, r7);
        this.A0s.A0D = true;
        A1P();
        return;
    L9:
        A1N();
        goto L10
    }

    private void A0r(AnonymousClass56 r7) {
        View r3 = r7.A0H;
        if (r3.getParent() != this) goto L14;
        boolean r2 = true;
    L5:
        this.A0r.A0Y(A1G(r3));
        if (r7.A0c() == false) goto L11;
        C4C r5 = this.A01;
        String[] r4 = A19;
        String r1 = r4[3];
        String r0 = r4[0];
        if (r1.length() == r0.length()) goto L16;
        String[] r6 = A19;
        r6[6] = "yAMck033yUmsKAwrNaBuaPdrYuAtD8a4";
        r6[4] = "2F1g5meBaFaT8Ughfaz4Efd5BOFwzFG2";
        r5.A0H(r3, -1, r3.getLayoutParams(), true);
        return;
    L16:
        throw new RuntimeException();
    L11:
        if (r2 == true) goto L13;
        this.A01.A0J(r3, true);
        return;
    L13:
        this.A01.A0E(r3);
        return;
    L14:
        r2 = false;
        goto L5
    }

    public static void A0s(AnonymousClass56 r4) {
        if (r4.A09 == null) goto L26;
        WeakReference<C3263Eb> r3 = r4.A09;
        if (A19[1].length() != 32) goto L7;
        String[] r2 = A19;
        r2[6] = "Lp0Vudgnjyr9htx58aJuOXSG6zR0Rms0";
        r2[4] = "QnOoNSP4qihOpTYseackLt73SA9jbFjz";
        C3263Eb r1 = r3.get();
    L9:
        if (r1 == null) goto L17;
        View item = r4.A0H;
        if (r1 == item) goto L12;
        Object r5 = r1.getParent();
        if ((r5 instanceof View) == true) goto L15;
        r1 = null;
        goto L9
    L15:
        r1 = (View) r5;
        goto L9
    L12:
        return;
    L17:
        r4.A09 = null;
        return;
    L7:
        throw new RuntimeException();
    }

    private void A0t(AnonymousClass56 r3, AnonymousClass56 r4, C30414j r5, C30414j r6, boolean r7, boolean r8) {
        r3.A0X(false);
        if (r7 == false) goto L5;
        A0r(r3);
    L5:
        if (r3 == r4) goto L10;
        if (r8 == false) goto L8;
        A0r(r4);
    L8:
        r3.A06 = r4;
        A0r(r3);
        this.A0r.A0Y(r3);
        r4.A0X(false);
        r4.A07 = r3;
    L10:
        if (this.A05.A0H(r3, r4, r5, r6) == false) goto L13;
        A1M();
        return;
    }

    public static /* synthetic */ void A0u(C3263Eb r0, int r1) {
        r0.detachViewFromParent(r1);
    }

    public static /* synthetic */ void A0v(C3263Eb r0, int r1, int r2) {
        r0.setMeasuredDimension(r1, r2);
    }

    public static /* synthetic */ void A0w(C3263Eb r0, View r1, int r2, ViewGroup.LayoutParams r3) {
        r0.attachViewToParent(r1, r2, r3);
    }

    private void A0x(int[] r9) {
        int r7 = this.A01.A05();
        if (r7 != 0) goto L6;
        r9[0] = -1;
        r9[1] = -1;
        return;
    L6:
        int maxPositionPreLayout = Integer.MAX_VALUE;
        int minPositionPreLayout = Integer.MIN_VALUE;
        int r2 = 0;
    L7:
        if (r2 >= r7) goto L16;
        AnonymousClass56 r1 = A0F(this.A01.A09(r2));
        if (r1.A0f() == true) goto L10;
        int count = r1.A0I();
        if (count >= maxPositionPreLayout) goto L14;
        maxPositionPreLayout = count;
    L14:
        if (count <= minPositionPreLayout) goto L10;
        minPositionPreLayout = count;
    L10:
        r2 = r2 + 1;
        goto L7
    L16:
        r9[0] = maxPositionPreLayout;
        r9[1] = minPositionPreLayout;
    }

    private boolean A0y() {
        int r3 = this.A01.A05();
        int r2 = 0;
    L3:
        if (r2 >= r3) goto L13;
        AnonymousClass56 r1 = A0F(this.A01.A09(r2));
        if (r1 == null) goto L8;
        if (r1.A0f() == true) goto L8;
        if (r1.A0d() == false) goto L8;
        return true;
    L8:
        r2 = r2 + 1;
        goto L3
    L13:
        return false;
    }

    private boolean A0z() {
        if (this.A05 != null) goto L5;
    L8:
        return false;
    L5:
        if (this.A06.A22() == false) goto L8;
        return true;
    }

    public static /* synthetic */ boolean A10() {
        return A1E;
    }

    private boolean A11(int r5, int r6) {
        A0x(this.A14);
        int[] r3 = this.A14;
        if (r3[0] == r5) goto L5;
    L6:
        return true;
    L5:
        if (r3[1] != r6) goto L6;
        return false;
    }

    private final boolean A12(int r8, int r9) {
        AbstractC30464o r1 = this.A06;
        if (r1 != null) goto L7;
        Log.e(A0I(1370, 12, 79), A0I(651, 89, 76));
        return false;
    L7:
        if (this.A0I == false) goto L9;
        return false;
    L9:
        boolean r5 = r1.A20();
        boolean canScroll = this.A06.A21();
        if (r5 == true) goto L12;
    L13:
        r8 = 0;
    L14:
        if (canScroll == true) goto L16;
    L17:
        r9 = 0;
    L18:
        if (r8 != 0) goto L21;
        if (r9 != 0) goto L21;
        return false;
    L21:
        boolean canScrollHorizontal = dispatchNestedPreFling(r8, r9);
        if (canScrollHorizontal == false) goto L24;
    L41:
        return false;
    L24:
        if (r5 == true) goto L26;
        if (canScroll == true) goto L26;
        boolean canScrollVertical = false;
    L27:
        dispatchNestedFling(r8, r9, canScrollVertical);
        AbstractC30494r r0 = this.A0g;
        if (r0 == null) goto L33;
        boolean canScrollHorizontal2 = r0.A0B(r8, r9);
        if (canScrollHorizontal2 == false) goto L33;
        return true;
    L33:
        if (canScrollVertical == false) goto L41;
        int r2 = 0;
        if (r5 == false) goto L37;
        r2 = 0 | 1;
    L37:
        if (canScroll == false) goto L39;
        r2 = r2 | 2;
    L39:
        A1s(r2, 1);
        int r3 = this.A0x;
        int nestedScrollAxis = -r3;
        int r4 = Math.max(nestedScrollAxis, Math.min(r8, r3));
        int r6 = this.A0x;
        int nestedScrollAxis2 = -r6;
        this.A08.A09(r4, Math.max(nestedScrollAxis2, Math.min(r9, r6)));
        return true;
    L26:
        canScrollVertical = true;
        goto L27
    L16:
        if (Math.abs(r9) >= this.A0y) goto L18;
    L12:
        if (Math.abs(r8) >= this.A0y) goto L14;
        goto L13
    }

    private final boolean A13(int r18, int r19, MotionEvent r20) {
        int unconsumedY = 0;
        int consumedX = 0;
        int r11 = 0;
        int unconsumedX = 0;
        A1I();
        if (this.A04 == null) goto L11;
        A1J();
        A1K();
        AbstractC29972q.A01(A0I(1361, 9, 75));
        A1h(this.A0s);
        if (r18 == 0) goto L7;
        r11 = this.A06.A1d(r18, this.A0r, this.A0s);
        unconsumedY = r18 - r11;
    L7:
        if (r19 == 0) goto L9;
        unconsumedX = this.A06.A1e(r19, this.A0r, this.A0s);
        consumedX = r19 - unconsumedX;
    L9:
        AbstractC29972q.A00();
        A1O();
        A1L();
        A1n(false);
    L11:
        if (this.A0v.isEmpty() == true) goto L14;
        invalidate();
    L14:
        if (A1t(r11, unconsumedX, unconsumedY, consumedX, this.A17, 0) == false) goto L23;
        int r1 = this.A0S;
        int[] r0 = this.A17;
        int r5 = r0[0];
        this.A0S = r1 - r5;
        int r2 = this.A0T;
        int r3 = r0[1];
        this.A0T = r2 - r3;
        if (r20 == null) goto L18;
        r20.offsetLocation(r5, r3);
    L18:
        int[] r6 = this.A15;
        int r7 = r6[0];
        int[] r8 = this.A17;
        int r9 = r7 + r8[0];
        String[] r4 = A19;
        if (r4[6].charAt(17) != r4[4].charAt(17)) goto L21;
        A19[1] = "TzjapWGLjdNwrlMHhQTvw0KTjubTnl9R";
        r6[0] = r9;
        r6[1] = r6[1] + r8[1];
    L34:
        if (r11 != 0) goto L36;
        if (unconsumedX != 0) goto L36;
    L38:
        if (awakenScrollBars() == true) goto L40;
        invalidate();
    L40:
        if (r11 != 0) goto L42;
        if (unconsumedX != 0) goto L42;
        return false;
    L42:
        return true;
    L36:
        A1b(r11, unconsumedX);
        goto L38
    L21:
        throw new RuntimeException();
    L23:
        if (getOverScrollMode() == 2) goto L34;
        if (r20 != null) goto L26;
    L32:
        A1Z(r18, r19);
        goto L34
    L26:
        if (AnonymousClass39.A00(r20, 8194) == true) goto L32;
        float r10 = r20.getX();
        float r12 = unconsumedY;
        float r13 = r20.getY();
        float r14 = consumedX;
        if (A19[1].length() != 32) goto L30;
        A19[1] = "Rb7Wd2rB1Bk4FJnk1H23iqiZozoKDKpI";
        A0j(r10, r12, r13, r14);
        goto L32
    L30:
        throw new RuntimeException();
    }

    private boolean A14(MotionEvent r5) {
        int r3 = r5.getAction();
        if (0 != 0) goto L5;
    L7:
        if (r3 == 0) goto L12;
        int action = this.A13.size();
        if (0 >= action) goto L19;
        this.A13.get(0);
        throw new NullPointerException(A0I(1973, 21, 78));
    L19:
        return false;
    L12:
        return false;
    L5:
        if (r3 != 0) goto L15;
        this.A0h = null;
        goto L7
    L15:
        if (r3 == 3) goto L17;
        if (r3 == 1) goto L17;
    L18:
        return true;
    L17:
        this.A0h = null;
        goto L18
    }

    private boolean A15(MotionEvent r4) {
        int r1 = r4.getAction();
        if (r1 == 3) goto L5;
        if (r1 == 0) goto L5;
    L6:
        int action = this.A13.size();
        if (0 >= action) goto L10;
        this.A13.get(0);
        throw new NullPointerException(A0I(1973, 21, 78));
    L10:
        return false;
    L5:
        this.A0h = null;
        goto L6
    }

    private boolean A16(View r5, View r6, int r7) {
        boolean rtl = false;
        if (r6 == null) goto L5;
        if (r6 == this) goto L5;
        if (r5 != null) goto L10;
        return true;
    L10:
        if (r7 == 2) goto L13;
        if (r7 == 1) goto L13;
        return A17(r5, r6, r7);
    L13:
        if (this.A06.A0a() != 1) goto L24;
        boolean r0 = true;
    L15:
        if (r7 != 2) goto L18;
        rtl = true;
    L18:
        if ((rtl ^ r0) == false) goto L23;
        int absHorizontal = 66;
    L21:
        if (A17(r5, r6, absHorizontal) == false) goto L25;
        return true;
    L25:
        if (r7 != 2) goto L29;
        return A17(r5, r6, 130);
    L29:
        return A17(r5, r6, 33);
    L23:
        absHorizontal = 17;
        goto L21
    L24:
        r0 = false;
    L5:
        return false;
    }

    private boolean A17(View r6, View r7, int r8) {
        this.A0p.set(0, 0, r6.getWidth(), r6.getHeight());
        this.A0z.set(0, 0, r7.getWidth(), r7.getHeight());
        offsetDescendantRectToMyCoords(r6, this.A0p);
        offsetDescendantRectToMyCoords(r7, this.A0z);
        switch(r8) {
            case 17: goto L35;
            case 33: goto L27;
            case 66: goto L14;
            case 130: goto L7;
            default: goto L5;
        };
    L14:
        int r4 = this.A0p.left;
        String[] r2 = A19;
        if (r2[2].length() == r2[7].length()) goto L25;
        String[] r3 = A19;
        r3[3] = "H3chOpt4vkJfacRirYduge";
        r3[0] = "3wUmDedSMI";
        if (r4 < this.A0z.left) goto L21;
        if (this.A0p.right <= this.A0z.left) goto L21;
        return false;
    L21:
        if (this.A0p.right >= this.A0z.right) goto L45;
        return true;
    L45:
        return false;
    L25:
        throw new RuntimeException();
    L5:
        throw new IllegalArgumentException(A0I(1844, 37, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY) + r8 + A1H());
    L7:
        if (this.A0p.top < this.A0z.top) goto L11;
        if (this.A0p.bottom <= this.A0z.top) goto L11;
        return false;
    L11:
        if (this.A0p.bottom >= this.A0z.bottom) goto L43;
        return true;
    L43:
        return false;
    L27:
        if (this.A0p.bottom > this.A0z.bottom) goto L31;
        if (this.A0p.top >= this.A0z.bottom) goto L31;
        return false;
    L31:
        if (this.A0p.top <= this.A0z.top) goto L47;
        return true;
    L47:
        return false;
    L35:
        if (this.A0p.right > this.A0z.right) goto L39;
        if (this.A0p.left >= this.A0z.right) goto L39;
        return false;
    L39:
        if (this.A0p.left <= this.A0z.left) goto L49;
        return true;
    L49:
        return false;
    }

    private final boolean A18(AccessibilityEvent r3) {
        if (A1q() == false) goto L11;
        int r1 = 0;
        if (r3 == null) goto L7;
        r1 = AbstractC30193m.A00(r3);
    L7:
        if (r1 != 0) goto L9;
        r1 = 0;
    L9:
        int type = this.A0P;
        this.A0P = type | r1;
        return true;
    L11:
        return false;
    }

    public static /* synthetic */ boolean A19(C3263Eb r0) {
        return r0.awakenScrollBars();
    }

    public static /* synthetic */ int[] A1A(C3263Eb r0) {
        return r0.A16;
    }

    public final int A1B(View r2) {
        AnonymousClass56 holder = A0F(r2);
        if (holder != null) goto L5;
        return -1;
    L5:
        return holder.A0I();
    }

    public final int A1C(AnonymousClass56 r5) {
        if (r5.A0i(524) == true) goto L7;
        if (r5.A0Y() == false) goto L7;
        return this.A00.A05(r5.A03);
    L7:
        if (A19[5].charAt(2) != 'Y') goto L9;
        String[] r2 = A19;
        r2[2] = "S0wUd1";
        r2[7] = "zF1SY7WsjbFG";
        return -1;
    L9:
        throw new RuntimeException();
    }

    public final Rect A1D(View r6) {
        C30474p r4 = (C30474p) r6.getLayoutParams();
        if (r4.A01 == true) goto L7;
        return r4.A03;
    L7:
        if (this.A0s.A07() == true) goto L9;
    L18:
        Rect r3 = r4.A03;
        r3.set(0, 0, 0, 0);
        if (0 >= this.A0v.size()) goto L22;
        this.A0p.set(0, 0, 0, 0);
        this.A0v.get(0);
        throw new NullPointerException(A0I(1881, 14, 18));
    L22:
        r4.A01 = false;
        return r3;
    L9:
        if (r4.A01() == true) goto L17;
        boolean r5 = r4.A03();
        if (A19[5].charAt(2) != 'Y') goto L13;
        String[] r2 = A19;
        r2[6] = "R8RZJpxNRYJLmE7KdaIYiTLeL7r3Y7bS";
        r2[4] = "BRrnvNJfpVwihHaR5a5gEdBxu0vp26qH";
        if (r5 == false) goto L18;
    L13:
        throw new RuntimeException();
    L17:
        return r4.A03;
    }

    public final View A1E(View r3) {
        ViewParent r1 = r3.getParent();
    L3:
        if (r1 == null) goto L8;
        if (r1 == this) goto L8;
        if ((r1 instanceof View) == false) goto L8;
        r3 = r1;
        r1 = r3.getParent();
    L8:
        if (r1 != this) goto L10;
        return r3;
    L10:
        return null;
    }

    public final AnonymousClass56 A1F(int r6) {
        if (this.A0C == false) goto L6;
        return null;
    L6:
        int r4 = this.A01.A06();
        AnonymousClass56 hidden = null;
        int r3 = 0;
    L7:
        if (r3 >= r4) goto L19;
        AnonymousClass56 r2 = A0F(this.A01.A0A(r3));
        if (r2 == null) goto L17;
        if (r2.A0a() == true) goto L17;
        int childCount = A1C(r2);
        if (childCount != r6) goto L17;
        if (this.A01.A0K(r2.A0H) == false) goto L18;
        hidden = r2;
        goto L17
    L18:
        return r2;
    L17:
        r3 = r3 + 1;
        goto L7
    L19:
        return hidden;
    }

    public final AnonymousClass56 A1G(View r5) {
        ViewParent parent = r5.getParent();
        if (parent == null) goto L6;
        if (parent == this) goto L6;
        throw new IllegalArgumentException(A0I(1826, 5, 56) + r5 + A0I(98, 26, 127) + this);
    L6:
        return A0F(r5);
    }

    public final String A1H() {
        return A0I(0, 1, 65) + super.toString() + A0I(169, 10, 82) + this.A04 + A0I(189, 9, 71) + this.A06 + A0I(179, 10, 10) + getContext();
    }

    public final void A1I() {
        boolean r3 = this.A0D;
        String r4 = A0I(1313, 17, 94);
        if (r3 == true) goto L5;
    L6:
        AbstractC29972q.A01(r4);
        A0Y();
        AbstractC29972q.A00();
        return;
    L5:
        if (this.A0C == true) goto L6;
        if (this.A00.A0B() == true) goto L12;
        return;
    L12:
        if (this.A00.A0D(4) == false) goto L18;
        boolean r5 = this.A00.A0D(11);
        if (A19[5].charAt(2) != 'Y') goto L16;
        String[] r2 = A19;
        r2[6] = "e84NaKOnn7I9zpRn8aasqpcOMtbsg9mo";
        r2[4] = "iuEMZhfSQYSf3gJ7Ya7A7FZe771rQXKi";
        if (r5 == true) goto L18;
        AbstractC29972q.A01(A0I(1341, 20, 82));
        A1J();
        A1K();
        this.A00.A08();
        if (this.A0J == false) goto L25;
    L27:
        A1n(true);
        A1L();
        AbstractC29972q.A00();
        return;
    L25:
        if (A0y() == false) goto L29;
        A0Y();
        goto L27
    L29:
        this.A00.A06();
        goto L27
    L16:
        throw new RuntimeException();
    L18:
        if (this.A00.A0B() == false) goto L30;
        AbstractC29972q.A01(r4);
        A0Y();
        AbstractC29972q.A00();
        return;
    }

    public final void A1J() {
        int r1 = this.A0O + 1;
        this.A0O = r1;
        if (r1 == 1) goto L5;
        return;
    L5:
        if (this.A0I == true) goto L9;
        this.A0J = false;
        return;
    }

    public final void A1K() {
        this.A0U++;
    }

    public final void A1L() {
        A1m(true);
    }

    public final void A1M() {
        if (this.A0K == false) goto L5;
        return;
    L5:
        if (this.A0F == false) goto L9;
        C3T.A0D(this, this.A0k);
        this.A0K = true;
        return;
    }

    public final void A1N() {
        AbstractC30424k r0 = this.A05;
        if (r0 == null) goto L5;
        r0.A0I();
    L5:
        AbstractC30464o r1 = this.A06;
        if (r1 == null) goto L8;
        r1.A1I(this.A0r);
        this.A06.A1G(this.A0r);
    L8:
        this.A0r.A0P();
    }

    public final void A1O() {
        int r8 = this.A01.A05();
        int r7 = 0;
    L3:
        if (r7 >= r8) goto L18;
        View view = this.A01.A09(r7);
        AnonymousClass56 r1 = A1G(view);
        if (r1 == null) goto L15;
        if (r1.A07 == null) goto L15;
        View r6 = r1.A07.A0H;
        int left = view.getLeft();
        int r4 = view.getTop();
        int count = r6.getLeft();
        if (left != count) goto L12;
        int count2 = r6.getTop();
        if (r4 == count2) goto L15;
    L12:
        int r3 = r6.getWidth();
        String[] r2 = A19;
        String r5 = r2[2];
        String r0 = r2[7];
        int i = r5.length();
        int count3 = r0.length();
        if (i == count3) goto L17;
        String[] r9 = A19;
        r9[3] = "Uubm7UlJXcXPQblsDCbwus";
        r9[0] = "kvvVMTFBun";
        int count4 = r6.getHeight();
        r6.layout(left, r4, r3 + left, count4 + r4);
        goto L15
    L17:
        throw new RuntimeException();
    L15:
        r7 = r7 + 1;
        goto L3
    }

    public final void A1P() {
        this.A0C = true;
        A0h();
    }

    public final void A1Q() {
        List<AbstractC30514t> r0 = this.A0m;
        if (r0 == null) goto L6;
        r0.clear();
        return;
    }

    public final void A1R() {
        setScrollState(0);
        A0V();
    }

    public final void A1S(int r4) {
        AbstractC30464o r0 = this.A06;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.A1p(r4);
        awakenScrollBars();
        if (A19[5].charAt(2) != 'Y') goto L8;
        String[] r2 = A19;
        r2[2] = "0QEBPr";
        r2[7] = "MYIDRbA0xlXg";
        return;
    L8:
        throw new RuntimeException();
    }

    public final void A1T(int r4) {
        int r2 = this.A01.A05();
        int i = 0;
    L3:
        if (i >= r2) goto L5;
        this.A01.A09(i).offsetLeftAndRight(r4);
        i = i + 1;
        goto L3
    }

    public final void A1U(int r4) {
        int r2 = this.A01.A05();
        int i = 0;
    L3:
        if (i >= r2) goto L5;
        this.A01.A09(i).offsetTopAndBottom(r4);
        i = i + 1;
        goto L3
    }

    public final void A1V(int r6) {
        if (this.A0I == false) goto L5;
        return;
    L5:
        A1R();
        AbstractC30464o r0 = this.A06;
        if (r0 != null) goto L13;
        String r3 = A0I(1370, 12, 79);
        String[] r2 = A19;
        String r1 = r2[6];
        String r4 = r2[4];
        if (r1.charAt(17) != r4.charAt(17)) goto L10;
        String[] r5 = A19;
        r5[6] = "bKq2dxkRCeugdKx9Xa6GvrcP2g1fh08B";
        r5[4] = "kU2aPHyT0THRQATybaGwdbwAtHBBu9qc";
        Log.e(r3, A0I(740, 94, 69));
        return;
    L10:
        throw new RuntimeException();
    L13:
        r0.A1p(r6);
        awakenScrollBars();
    }

    public final void A1W(int r5) {
        if (this.A0I == false) goto L5;
        return;
    L5:
        AbstractC30464o r3 = this.A06;
        String[] r2 = A19;
        String r1 = r2[3];
        String r0 = r2[0];
        if (r1.length() == r0.length()) goto L18;
        String[] r4 = A19;
        r4[6] = "WdHf0lV4QkHUB6jMNa4hJVyYAF4qnaeC";
        r4[4] = "5gGhKJie0DBDDFfkhapEv4fZOrT4upMj";
        if (r3 != null) goto L15;
        String[] r6 = A19;
        String r7 = r6[6];
        String r8 = r6[4];
        if (r7.charAt(17) == r8.charAt(17)) goto L13;
        String[] r9 = A19;
        r9[6] = "tnW8WJDd0hyAXA7zkanproBVQy0r1bMC";
        r9[4] = "4Fp0w8uFB0Hn5lDXLaIQvmhL07bdVyXH";
        Log.e(A0I(1370, 10, 13), A0I(858, 46, 16));
        return;
    L13:
        String[] r10 = A19;
        r10[3] = "z3A7CLBHtBtrAEYqxn9jPo";
        r10[0] = "loKczzo2gT";
        Log.e(A0I(1370, 12, 79), A0I(924, 97, 75));
        return;
    L15:
        r3.A1x(this, this.A0s, r5);
        return;
    L18:
        throw new RuntimeException();
    }

    public final void A1X(int r2) {
        getScrollingChildHelper().A03(r2);
    }

    public final void A1Y(int r4, int r5) {
        if (r4 >= 0) goto L9;
        A0b();
        this.A0a.onAbsorb(-r4);
    L4:
        if (r5 >= 0) goto L11;
        A0d();
        if (A19[5].charAt(2) != 'Y') goto L8;
        A19[1] = "gyhAwDIMjNJoK3bJ2ki6wxmL7XFPannX";
        this.A0c.onAbsorb(-r5);
    L14:
        if (r4 != 0) goto L16;
        if (r5 != 0) goto L16;
        return;
    L16:
        C3T.A07(this);
        return;
    L8:
        throw new RuntimeException();
    L11:
        if (r5 <= 0) goto L14;
        A0a();
        this.A0Z.onAbsorb(r5);
        goto L14
    L9:
        if (r4 <= 0) goto L4;
        A0c();
        this.A0b.onAbsorb(r4);
        goto L4
    }

    public final void A1Z(int r6, int r7) {
        boolean r4 = false;
        EdgeEffect r0 = this.A0a;
        if (r0 == null) goto L8;
        boolean needsInvalidate = r0.isFinished();
        if (needsInvalidate == true) goto L8;
        if (r6 <= 0) goto L8;
        this.A0a.onRelease();
        r4 = this.A0a.isFinished();
    L8:
        EdgeEffect r1 = this.A0b;
        if (r1 == null) goto L14;
        boolean needsInvalidate2 = r1.isFinished();
        if (needsInvalidate2 == true) goto L14;
        if (r6 >= 0) goto L14;
        this.A0b.onRelease();
        boolean needsInvalidate3 = this.A0b.isFinished();
        r4 = r4 | needsInvalidate3;
    L14:
        EdgeEffect r2 = this.A0c;
        if (r2 == null) goto L24;
        boolean needsInvalidate4 = r2.isFinished();
        if (needsInvalidate4 == true) goto L24;
        if (r7 <= 0) goto L24;
        EdgeEffect r3 = this.A0c;
        if (A19[1].length() != 32) goto L22;
        String[] r5 = A19;
        r5[3] = "CkvbraPTkuNHVjG6c5toq1";
        r5[0] = "anwNoWvWLV";
        r3.onRelease();
        boolean needsInvalidate5 = this.A0c.isFinished();
        r4 = r4 | needsInvalidate5;
        goto L24
    L22:
        throw new RuntimeException();
    L24:
        EdgeEffect r8 = this.A0Z;
        if (r8 == null) goto L30;
        boolean needsInvalidate6 = r8.isFinished();
        if (needsInvalidate6 == true) goto L30;
        if (r7 >= 0) goto L30;
        this.A0Z.onRelease();
        boolean needsInvalidate7 = this.A0Z.isFinished();
        r4 = r4 | needsInvalidate7;
    L30:
        if (r4 == false) goto L33;
        C3T.A07(this);
        return;
    }

    public final void A1a(int r4, int r5) {
        int r2 = AbstractC30464o.A00(r4, getPaddingLeft() + getPaddingRight(), C3T.A03(this));
        int r1 = getPaddingTop();
        int width = getPaddingBottom();
        int r3 = r1 + width;
        int width2 = C3T.A02(this);
        setMeasuredDimension(r2, AbstractC30464o.A00(r5, r3, width2));
    }

    public final void A1b(int r3, int r4) {
        this.A0N++;
        int scrollY = getScrollX();
        int scrollX = getScrollY();
        onScrollChanged(scrollY, scrollX, scrollY, scrollX);
        AbstractC30514t r0 = this.A0i;
        if (r0 == null) goto L5;
        r0.A0M(this, r3, r4);
    L5:
        List<AbstractC30514t> r1 = this.A0m;
        if (r1 == null) goto L10;
        int scrollY2 = r1.size() - 1;
    L8:
        if (scrollY2 < 0) goto L10;
        this.A0m.get(scrollY2).A0M(this, r3, r4);
        scrollY2 = scrollY2 - 1;
    L10:
        this.A0N--;
    }

    public final void A1c(int r2, int r3) {
        A0l(r2, r3, null);
    }

    public final void A1d(View r5) {
        A0F(r5);
        AbstractC30344c r0 = this.A04;
        List<RecyclerView.OnChildAttachStateChangeListener> r3 = this.A0l;
        if (A19[5].charAt(2) != 'Y') goto L5;
        A19[5] = "qDYnzfveQxKkK3O0opuqDthRtcgsED9a";
        if (r3 == null) goto L12;
        int cnt = r3.size() - 1;
        if (cnt < 0) goto L13;
        this.A0l.get(cnt);
        throw new NullPointerException(A0I(1895, 27, 20));
    L13:
        return;
    L12:
        return;
    L5:
        throw new RuntimeException();
    }

    public final void A1e(View r4) {
        A0F(r4);
        AbstractC30344c r0 = this.A04;
        List<RecyclerView.OnChildAttachStateChangeListener> r1 = this.A0l;
        if (r1 == null) goto L8;
        int cnt = r1.size() - 1;
        if (cnt < 0) goto L9;
        this.A0l.get(cnt);
        throw new NullPointerException(A0I(1922, 29, 26));
    L9:
        return;
    }

    public final void A1f(AbstractC30514t r2) {
        if (this.A0m != null) goto L5;
        this.A0m = new ArrayList();
    L5:
        this.A0m.add(r2);
    }

    public final void A1g(AbstractC30514t r2) {
        List<AbstractC30514t> r0 = this.A0m;
        if (r0 == null) goto L6;
        r0.remove(r2);
        return;
    }

    public final void A1h(AnonymousClass53 r4) {
        if (getScrollState() != 2) goto L6;
        OverScroller r2 = this.A08.A01;
        r4.A06 = r2.getFinalX() - r2.getCurrX();
        r4.A07 = r2.getFinalY() - r2.getCurrY();
        return;
    L6:
        r4.A06 = 0;
        r4.A07 = 0;
    }

    public final void A1i(AnonymousClass56 r4, C30414j r5) {
        r4.A0U(0, Segment.SIZE);
        if (this.A0s.A0E == true) goto L5;
    L11:
        this.A0t.A0F(r4, r5);
        return;
    L5:
        if (r4.A0d() == false) goto L11;
        if (r4.A0a() == true) goto L11;
        if (r4.A0f() == true) goto L11;
        long r1 = A0C(r4);
        this.A0t.A08(r1, r4);
        goto L11
    }

    public final void A1j(AnonymousClass56 r2, C30414j r3, C30414j r4) {
        r2.A0X(false);
        if (this.A05.A0E(r2, r3, r4) == false) goto L6;
        A1M();
        return;
    }

    public final void A1k(AnonymousClass56 r2, C30414j r3, C30414j r4) {
        A0r(r2);
        r2.A0X(false);
        if (this.A05.A0F(r2, r3, r4) == false) goto L6;
        A1M();
        return;
    }

    public final void A1l(String r6) {
        if (A1q() == false) goto L10;
        if (r6 != null) goto L8;
        throw new IllegalStateException(A0I(574, 77, 49) + A1H());
    L8:
        throw new IllegalStateException(r6);
    L10:
        if (this.A0N <= 0) goto L13;
        Log.w(A0I(1370, 12, 79), A0I(294, 280, 24), new IllegalStateException(A0I(0, 0, 62) + A1H()));
        return;
    }

    public final void A1m(boolean r4) {
        int r1 = this.A0U - 1;
        this.A0U = r1;
        if (r1 >= 1) goto L12;
        this.A0U = 0;
        if (r4 == false) goto L13;
        A0K();
        if (A19[1].length() != 32) goto L9;
        String[] r2 = A19;
        r2[6] = "clcdgLago0QzUCUQna9RqUvMnx3zufId";
        r2[4] = "dGTmnJIudyc2xKqsUaVYnInX4VXDIHXZ";
        A0Z();
        return;
    L9:
        throw new RuntimeException();
    L13:
        return;
    }

    public final void A1n(boolean r4) {
        if (this.A0O >= 1) goto L6;
        this.A0O = 1;
    L6:
        if (r4 == true) goto L9;
        this.A0J = false;
    L9:
        if (this.A0O != 1) goto L23;
        if (r4 == false) goto L21;
        if (this.A0J == false) goto L21;
        if (this.A0I == true) goto L21;
        if (this.A06 == null) goto L21;
        if (this.A04 == null) goto L21;
        A0Y();
    L21:
        if (this.A0I == true) goto L23;
        this.A0J = false;
    L23:
        this.A0O--;
    }

    public final boolean A1o() {
        AccessibilityManager r0 = this.A10;
        if (r0 == null) goto L8;
        boolean r3 = r0.isEnabled();
        String[] r2 = A19;
        String r1 = r2[6];
        String r4 = r2[4];
        if (r1.charAt(17) != r4.charAt(17)) goto L7;
        A19[5] = "qqYNnQooq1iBe19qNxONRBmcR9jcXf5d";
        if (r3 == false) goto L8;
        return true;
    L7:
        throw new RuntimeException();
    L8:
        return false;
    }

    public final boolean A1p() {
        if (this.A0D == true) goto L5;
    L8:
        return true;
    L5:
        if (this.A0C == true) goto L8;
        if (this.A00.A0B() == true) goto L8;
        return false;
    }

    public final boolean A1q() {
        if (this.A0U <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A1r(int r2) {
        return getScrollingChildHelper().A09(r2);
    }

    public final boolean A1s(int r2, int r3) {
        return getScrollingChildHelper().A0B(r2, r3);
    }

    public final boolean A1t(int r8, int r9, int r10, int r11, int[] r12, int r13) {
        return getScrollingChildHelper().A0D(r8, r9, r10, r11, r12, r13);
    }

    public final boolean A1u(int r7, int r8, int[] r9, int[] r10, int r11) {
        return getScrollingChildHelper().A0F(r7, r8, r9, r10, r11);
    }

    public final boolean A1v(View r5) {
        A1J();
        boolean r3 = this.A01.A0L(r5);
        if (r3 == false) goto L5;
        AnonymousClass56 viewHolder = A0F(r5);
        this.A0r.A0Y(viewHolder);
        this.A0r.A0X(viewHolder);
    L5:
        boolean removed = !r3;
        A1n(removed);
        if (A19[1].length() != 32) goto L8;
        String[] r2 = A19;
        r2[3] = "2BT72D7B0XXfHPWJs3DbS8";
        r2[0] = "RgGvPpmRJD";
        return r3;
    L8:
        throw new RuntimeException();
    }

    public final boolean A1w(AnonymousClass56 r3) {
        AbstractC30424k r1 = this.A05;
        if (r1 != null) goto L5;
    L6:
        return true;
    L5:
        if (r1.A0M(r3, r3.A0L()) == true) goto L6;
        return false;
    }

    public final boolean A1x(AnonymousClass56 r2, int r3) {
        if (A1q() == false) goto L6;
        r2.A02 = r3;
        this.A0w.add(r2);
        return false;
    L6:
        C3T.A09(r2.A0H, r3);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList<View> r5, int r6, int r7) {
        AbstractC30464o r0 = this.A06;
        if (r0 == null) goto L10;
        boolean r3 = r0.A1c(this, r5, r6, r7);
        if (A19[5].charAt(2) != 'Y') goto L7;
        String[] r2 = A19;
        r2[2] = "qzNrCd";
        r2[7] = "bMAkXN6Kp1Dd";
        if (r3 == false) goto L10;
        return;
    L7:
        throw new RuntimeException();
    L10:
        super.addFocusables(r5, r6, r7);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams r2) {
        if ((r2 instanceof C30474p) == true) goto L5;
    L8:
        return false;
    L5:
        if (this.A06.A1Y((C30474p) r2) == false) goto L8;
        return true;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        AbstractC30464o r0 = this.A06;
        if (r0 != null) goto L6;
        return 0;
    L6:
        if (r0.A20() == true) goto L8;
        return 0;
    L8:
        return this.A06.A1f(this.A0s);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        AbstractC30464o r0 = this.A06;
        if (r0 != null) goto L6;
        return 0;
    L6:
        if (r0.A20() == true) goto L8;
        return 0;
    L8:
        return this.A06.A1g(this.A0s);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        AbstractC30464o r0 = this.A06;
        if (r0 != null) goto L5;
        return 0;
    L5:
        boolean r3 = r0.A20();
        if (A19[5].charAt(2) != 'Y') goto L8;
        A19[1] = "GzwOa56ahdwGOmec9vc3XIggLcxaXOnz";
        if (r3 == true) goto L12;
        return 0;
    L12:
        return this.A06.A1h(this.A0s);
    L8:
        throw new RuntimeException();
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        AbstractC30464o r0 = this.A06;
        if (r0 != null) goto L5;
        return 0;
    L5:
        boolean r3 = r0.A21();
        String[] r2 = A19;
        String r1 = r2[3];
        String r4 = r2[0];
        if (r1.length() == r4.length()) goto L14;
        String[] r5 = A19;
        r5[2] = "Wsbuah";
        r5[7] = "lDl9g1VSjrmk";
        if (r3 == false) goto L15;
        AbstractC30464o r6 = this.A06;
        String[] r7 = A19;
        String r8 = r7[3];
        String r9 = r7[0];
        if (r8.length() == r9.length()) goto L14;
        A19[5] = "sfYwg45p3roym5legx720iFNlg07mmUN";
        return r6.A1i(this.A0s);
    L15:
        return 0;
    L14:
        throw new RuntimeException();
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        AbstractC30464o r0 = this.A06;
        if (r0 != null) goto L6;
        return 0;
    L6:
        if (r0.A21() == true) goto L8;
        return 0;
    L8:
        return this.A06.A1j(this.A0s);
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        AbstractC30464o r0 = this.A06;
        if (r0 != null) goto L6;
        return 0;
    L6:
        if (r0.A21() == false) goto L13;
        AbstractC30464o r3 = this.A06;
        if (A19[5].charAt(2) != 'Y') goto L10;
        String[] r2 = A19;
        r2[6] = "NPPquBudgt65Kfhzva46C14iIBYgw5ng";
        r2[4] = "gzaMlk0wrsXS1BjbnaI8sjsGlzE0u55w";
        return r3.A1k(this.A0s);
    L10:
        throw new RuntimeException();
    L13:
        return 0;
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float r2, float r3, boolean r4) {
        return getScrollingChildHelper().A08(r2, r3, r4);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float r2, float r3) {
        return getScrollingChildHelper().A07(r2, r3);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int r2, int r3, int[] r4, int[] r5) {
        return getScrollingChildHelper().A0E(r2, r3, r4, r5);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int r7, int r8, int r9, int r10, int[] r11) {
        return getScrollingChildHelper().A0C(r7, r8, r9, r10, r11);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray<Parcelable> container) {
        dispatchThawSelfOnly(container);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSaveInstanceState(SparseArray<Parcelable> container) {
        dispatchFreezeSelfOnly(container);
    }

    @Override // android.view.View
    public final void draw(Canvas r8) {
        super.draw(r8);
        int r2 = this.A0v.size();
        int i = 0;
    L3:
        if (i >= r2) goto L5;
        this.A0v.get(i);
        i = i + 1;
        goto L3
    L5:
        int padding = 0;
        EdgeEffect r0 = this.A0a;
        int r6 = 1;
        if (r0 != null) goto L8;
    L18:
        EdgeEffect r1 = this.A0c;
        if (r1 != null) goto L21;
    L31:
        EdgeEffect r3 = this.A0b;
        if (r3 != null) goto L34;
    L46:
        EdgeEffect r4 = this.A0Z;
        if (r4 != null) goto L49;
    L58:
        if (padding == 0) goto L60;
    L68:
        if (padding == 0) goto L84;
        C3T.A07(this);
        return;
    L84:
        return;
    L60:
        if (this.A05 == null) goto L68;
        int count = this.A0v.size();
        if (count <= 0) goto L68;
        AbstractC30424k r5 = this.A05;
        if (A19[5].charAt(2) != 'Y') goto L66;
        A19[5] = "slYCg9imVkQI2IB5irC0agqTwBjTAdyw";
        if (r5.A0L() == false) goto L68;
    L67:
        padding = 1;
        goto L68
    L66:
        if (r5.A0L() == false) goto L68;
    L49:
        if (r4.isFinished() == true) goto L58;
        int r7 = r8.save();
        r8.rotate(180.0f);
        if (this.A0B == false) goto L75;
        int count2 = getWidth();
        int r9 = -count2;
        int count3 = getPaddingRight();
        float r10 = r9 + count3;
        int count4 = getHeight();
        int r11 = -count4;
        int count5 = getPaddingBottom();
        r8.translate(r10, r11 + count5);
    L53:
        EdgeEffect r12 = this.A0Z;
        if (r12 != null) goto L56;
    L74:
        r6 = 0;
    L57:
        padding = padding | r6;
        r8.restoreToCount(r7);
        goto L58
    L56:
        if (r12.draw(r8) == false) goto L74;
    L75:
        int count6 = getWidth();
        float r13 = -count6;
        int count7 = getHeight();
        r8.translate(r13, -count7);
        goto L53
    L34:
        if (r3.isFinished() == true) goto L46;
        int r14 = r8.save();
        int restore = getWidth();
        if (this.A0B == false) goto L77;
        int r15 = getPaddingTop();
    L38:
        r8.rotate(90.0f);
        int count8 = -r15;
        float r16 = count8;
        int count9 = -restore;
        r8.translate(r16, count9);
        EdgeEffect r17 = this.A0b;
        if (r17 == null) goto L76;
        boolean r18 = r17.draw(r8);
        String[] r19 = A19;
        String r20 = r19[2];
        String r21 = r19[7];
        int r22 = r20.length();
        int count10 = r21.length();
        if (r22 == count10) goto L82;
        A19[5] = "ItYbouux6ivob9pa5cwYanZ1Qwg84bbh";
        if (r18 == false) goto L76;
        int count11 = 1;
    L45:
        padding = padding | count11;
        r8.restoreToCount(r14);
        goto L46
    L82:
        throw new RuntimeException();
    L76:
        count11 = 0;
        goto L45
    L77:
        r15 = 0;
        goto L38
    L21:
        if (r1.isFinished() == true) goto L31;
        int restore2 = r8.save();
        if (this.A0B == false) goto L25;
        int count12 = getPaddingLeft();
        float r23 = count12;
        int count13 = getPaddingTop();
        r8.translate(r23, count13);
    L25:
        EdgeEffect r24 = this.A0c;
        if (r24 != null) goto L28;
    L78:
        int count14 = 0;
    L30:
        padding = padding | count14;
        r8.restoreToCount(restore2);
        goto L31
    L28:
        if (r24.draw(r8) == false) goto L78;
        count14 = 1;
        goto L30
    L8:
        if (r0.isFinished() == true) goto L18;
        int restore3 = r8.save();
        if (this.A0B == false) goto L80;
        int r25 = getPaddingBottom();
    L12:
        r8.rotate(270.0f);
        int count15 = getHeight();
        r8.translate((-count15) + r25, 0.0f);
        EdgeEffect r26 = this.A0a;
        if (r26 != null) goto L15;
    L79:
        padding = 0;
    L17:
        r8.restoreToCount(restore3);
        goto L18
    L15:
        if (r26.draw(r8) == false) goto L79;
        padding = 1;
        goto L17
    L80:
        r25 = 0;
        goto L12
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas r2, View r3, long r4) {
        return super.drawChild(r2, r3, r4);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View r9, int r10) {
        View result = this.A06.A0u(r9, r10);
        if (result == null) goto L5;
        return result;
    L5:
        int absDir = 1;
        if (this.A04 == null) goto L57;
        AbstractC30464o r4 = this.A06;
        String[] r2 = A19;
        String r1 = r2[2];
        String r0 = r2[7];
        if (r1.length() == r0.length()) goto L81;
        String[] r3 = A19;
        r3[3] = "RhZxCClAx00iKsBYiNgalY";
        r3[0] = "xpwAZ9hAV8";
        if (r4 == null) goto L57;
        if (A1q() == true) goto L57;
        if (this.A0I == true) goto L57;
        boolean r5 = true;
    L16:
        FocusFinder r6 = FocusFinder.getInstance();
        if (r5 == true) goto L19;
    L60:
        View r7 = r6.findNextFocus(this, r9, r10);
        if (r7 != null) goto L67;
        if (r5 == false) goto L67;
        A1I();
        if (A1E(r9) != null) goto L66;
        return null;
    L66:
        A1J();
        r7 = this.A06.A1n(r9, r10, this.A0r, this.A0s);
        A1n(false);
    L67:
        if (r7 == null) goto L77;
        if (r7.hasFocusable() == true) goto L77;
        if (getFocusedChild() == null) goto L73;
        A0p(r7, null);
        return r9;
    L73:
        return super.focusSearch(r9, r10);
    L77:
        if (A16(r9, r7, r10) == false) goto L82;
        return r7;
    L82:
        return super.focusSearch(r9, r10);
    L19:
        if (r10 == 2) goto L21;
        if (r10 != 1) goto L60;
    L21:
        int r8 = 0;
        if (this.A06.A21() == false) goto L31;
        if (r10 != 2) goto L56;
        int r11 = 130;
    L26:
        if (r6.findNextFocus(this, r9, r11) != null) goto L55;
        r8 = 1;
    L29:
        if (A1F == false) goto L31;
        r10 = r11;
        goto L31
    L55:
        r8 = 0;
        goto L29
    L56:
        r11 = 33;
    L31:
        if (r8 == 0) goto L33;
    L47:
        if (r8 == 0) goto L59;
        A1I();
        if (A1E(r9) != null) goto L58;
        return null;
    L58:
        A1J();
        this.A06.A1n(r9, r10, this.A0r, this.A0s);
        A1n(false);
    L59:
        r7 = r6.findNextFocus(this, r9, r10);
        goto L67
    L33:
        if (this.A06.A20() == false) goto L47;
        if (this.A06.A0a() != 1) goto L54;
        boolean canRunFocusFailure = true;
    L37:
        if (r10 != 2) goto L53;
        boolean r12 = true;
    L40:
        if ((r12 ^ canRunFocusFailure) == false) goto L52;
        int r13 = 66;
    L43:
        if (r6.findNextFocus(this, r9, r13) != null) goto L51;
    L44:
        r8 = absDir;
        if (A1F == false) goto L47;
        r10 = r13;
        goto L47
    L51:
        absDir = 0;
        goto L44
    L52:
        r13 = 17;
        goto L43
    L53:
        r12 = false;
        goto L40
    L54:
        canRunFocusFailure = false;
        goto L37
    L81:
        throw new RuntimeException();
    L57:
        r5 = false;
        goto L16
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        AbstractC30464o r0 = this.A06;
        if (r0 == null) goto L7;
        return r0.A1o();
    L7:
        throw new IllegalStateException(A0I(1475, 33, 17) + A1H());
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet r5) {
        AbstractC30464o r1 = this.A06;
        if (r1 == null) goto L7;
        return r1.A0v(getContext(), r5);
    L7:
        throw new IllegalStateException(A0I(1475, 33, 17) + A1H());
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams r5) {
        AbstractC30464o r0 = this.A06;
        if (r0 == null) goto L11;
        C30474p r3 = r0.A0w(r5);
        if (A19[1].length() != 32) goto L7;
        String[] r2 = A19;
        r2[3] = "4uZ9QAUZcjEo06EXHPHPN1";
        r2[0] = "ePNmh1lbEA";
        return r3;
    L7:
        throw new RuntimeException();
    L11:
        throw new IllegalStateException(A0I(1475, 33, 17) + A1H());
    }

    public AbstractC30344c getAdapter() {
        return this.A04;
    }

    @Override // android.view.View
    public int getBaseline() {
        AbstractC30464o r0 = this.A06;
        if (r0 == null) goto L11;
        int r3 = r0.A0V();
        if (A19[1].length() != 32) goto L7;
        A19[1] = "WUntfQVcja1qFzj09nDprclvV6sI7lKs";
        return r3;
    L7:
        throw new RuntimeException();
    L11:
        return super.getBaseline();
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int r4, int r5) {
        if (0 != 0) goto L7;
        return super.getChildDrawingOrder(r4, r5);
    L7:
        throw new NullPointerException(A0I(1951, 22, 35));
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.A0B;
    }

    public C3794Zb getCompatAccessibilityDelegate() {
        return this.A09;
    }

    public AbstractC30424k getItemAnimator() {
        return this.A05;
    }

    public AbstractC30464o getLayoutManager() {
        return this.A06;
    }

    public int getMaxFlingVelocity() {
        return this.A0x;
    }

    public int getMinFlingVelocity() {
        return this.A0y;
    }

    public long getNanoTime() {
        if (A1E == true) goto L5;
        return 0;
    L5:
        return System.nanoTime();
    }

    public AbstractC30494r getOnFlingListener() {
        return this.A0g;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.A0o;
    }

    public C4v getRecycledViewPool() {
        return this.A0r.A0H();
    }

    public int getScrollState() {
        return this.A0W;
    }

    private C3B getScrollingChildHelper() {
        if (this.A0d != null) goto L6;
        this.A0d = new C3B(this);
    L6:
        return this.A0d;
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().A05();
    }

    @Override // android.view.View
    public final boolean isAttachedToWindow() {
        return this.A0F;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().A06();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.A0U = 0;
        boolean r1 = true;
        this.A0F = true;
        if (this.A0D == true) goto L5;
    L24:
        r1 = false;
    L6:
        this.A0D = r1;
        AbstractC30464o r0 = this.A06;
        if (r0 == null) goto L9;
        r0.A1N(this);
    L9:
        this.A0K = false;
        if (A1E == false) goto L27;
        C4P r2 = C4P.A07.get();
        this.A03 = r2;
        if (r2 != null) goto L22;
        this.A03 = new C4P();
        Display r3 = C3T.A04(this);
        float r5 = 60.0f;
        if (isInEditMode() == true) goto L21;
        if (r3 == null) goto L21;
        float r4 = r3.getRefreshRate();
        String[] r6 = A19;
        String r7 = r6[2];
        String r8 = r6[7];
        if (r7.length() == r8.length()) goto L26;
        String[] r9 = A19;
        r9[3] = "HPKMSTrO6rgllPECADdom7";
        r9[0] = "yPSN9KqlOS";
        if (r4 < 30.0f) goto L21;
        r5 = r4;
        goto L21
    L26:
        throw new RuntimeException();
    L21:
        long r10 = (long) (1.0E9f / r5);
        this.A03.A00 = r10;
        C4P.A07.set(this.A03);
    L22:
        this.A03.A09(this);
        return;
    L27:
        return;
    L5:
        if (isLayoutRequested() == true) goto L24;
        goto L6
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AbstractC30424k r0 = this.A05;
        if (r0 == null) goto L5;
        r0.A0I();
    L5:
        A1R();
        this.A0F = false;
        AbstractC30464o r1 = this.A06;
        if (r1 == null) goto L8;
        r1.A1Q(this, this.A0r);
    L8:
        this.A0w.clear();
        removeCallbacks(this.A0k);
        this.A0t.A07();
        if (A1E == false) goto L14;
        C4P r2 = this.A03;
        if (r2 == null) goto L15;
        r2.A0A(this);
        this.A03 = null;
        return;
    L15:
        return;
    }

    @Override // android.view.View
    public final void onDraw(Canvas r4) {
        super.onDraw(r4);
        int r2 = this.A0v.size();
        int i = 0;
    L3:
        if (i >= r2) goto L5;
        this.A0v.get(i);
        i = i + 1;
        goto L3
    }

    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent r7) {
        if (this.A06 != null) goto L5;
        return false;
    L5:
        boolean r3 = this.A0I;
        if (A19[1].length() != 32) goto L8;
        String[] r2 = A19;
        r2[2] = "hfCCVZ";
        r2[7] = "6Rxn0wTGDCgs";
        if (r3 == false) goto L13;
        return false;
    L13:
        if (r7.getAction() == 8) goto L15;
    L27:
        return false;
    L15:
        if ((r7.getSource() & 2) != 0) goto L17;
        int r4 = r7.getSource();
        if (A19[5].charAt(2) != 'Y') goto L33;
        A19[5] = "SrYzqcFycO4E61WX0CCI79FBiQDWLxq8";
        if ((r4 & 4194304) != 0) goto L34;
    L44:
        float vScroll = 0.0f;
        float r1 = 0.0f;
    L23:
        if (vScroll == 0.0f) goto L25;
    L26:
        float hScroll = this.A0L;
        A13((int) (hScroll * r1), (int) (this.A0M * vScroll), r7);
        goto L27
    L25:
        if (r1 == 0.0f) goto L27;
    L34:
        r1 = r7.getAxisValue(26);
        if (this.A06.A21() == false) goto L41;
        vScroll = -r1;
        r1 = 0.0f;
        goto L23
    L41:
        if (this.A06.A20() == false) goto L43;
        vScroll = 0.0f;
        goto L23
    L43:
        vScroll = 0.0f;
        r1 = 0.0f;
        goto L23
    L33:
        if ((r4 & 4194304) == 0) goto L44;
    L17:
        if (this.A06.A21() == false) goto L29;
        vScroll = -r7.getAxisValue(9);
    L20:
        if (this.A06.A20() == false) goto L28;
        r1 = r7.getAxisValue(10);
        goto L23
    L28:
        r1 = 0.0f;
        goto L23
    L29:
        vScroll = 0.0f;
        goto L20
    L8:
        throw new RuntimeException();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent r11) {
        if (this.A0I == false) goto L6;
        return false;
    L6:
        if (A15(r11) == false) goto L9;
        A0J();
        return true;
    L9:
        AbstractC30464o r0 = this.A06;
        if (r0 != null) goto L12;
        return false;
    L12:
        boolean r9 = r0.A20();
        boolean r8 = this.A06.A21();
        if (this.A0Y != null) goto L15;
        this.A0Y = VelocityTracker.obtain();
    L15:
        this.A0Y.addMovement(r11);
        int r7 = r11.getActionMasked();
        int actionIndex = r11.getActionIndex();
        String[] r2 = A19;
        if (r2[2].length() == r2[7].length()) goto L65;
        String[] r3 = A19;
        r3[3] = "Oz3Y31ex0QABqFtFM6aXix";
        r3[0] = "OpGO9pAa6R";
        switch(r7) {
            case 0: goto L52;
            case 1: goto L48;
            case 2: goto L26;
            case 3: goto L25;
            case 4: goto L20;
            case 5: goto L24;
            case 6: goto L23;
            default: goto L20;
        };
    L23:
        A0n(r11);
        goto L20
    L24:
        this.A0V = r11.getPointerId(actionIndex);
        int r1 = (int) (r11.getX(actionIndex) + 0.5f);
        this.A0S = r1;
        this.A0Q = r1;
        int r4 = (int) (r11.getY(actionIndex) + 0.5f);
        this.A0T = r4;
        this.A0R = r4;
        goto L20
    L25:
        A0J();
        goto L20
    L26:
        int r5 = r11.findPointerIndex(this.A0V);
        if (r5 >= 0) goto L30;
        Log.e(A0I(1370, 12, 79), A0I(1063, 46, 50) + this.A0V + A0I(124, 45, 46));
        return false;
    L30:
        int actionIndex2 = (int) (r11.getX(r5) + 0.5f);
        float r10 = r11.getY(r5);
        String[] r6 = A19;
        if (r6[2].length() == r6[7].length()) goto L45;
        String[] r12 = A19;
        r12[3] = "bk8L2DuoR6rlGazYt8IaCt";
        r12[0] = "Sc1G85HZiT";
        int r13 = (int) (r10 + 0.5f);
        if (this.A0W == 1) goto L20;
    L34:
        int r14 = actionIndex2 - this.A0Q;
        int index = r13 - this.A0R;
        int y = 0;
        if (r9 == true) goto L37;
    L39:
        if (r8 == true) goto L41;
    L43:
        if (y == 0) goto L20;
        setScrollState(1);
        goto L20
    L41:
        if (Math.abs(index) <= this.A0X) goto L43;
        this.A0T = r13;
        y = 1;
        goto L43
    L37:
        if (Math.abs(r14) <= this.A0X) goto L39;
        this.A0S = actionIndex2;
        y = 1;
        goto L39
    L45:
        A19[5] = "zyYUBzZDbxt5GKooJMB8Oo5URJ8cGTlk";
        r13 = (int) (r10 + 0.5f);
        if (this.A0W == 1) goto L20;
    L48:
        VelocityTracker r15 = this.A0Y;
        String[] r16 = A19;
        if (r16[6].charAt(17) == r16[4].charAt(17)) goto L51;
        String[] r17 = A19;
        r17[3] = "RX1lNzZl9PHDMcdVrAJc1B";
        r17[0] = "i2qb1YAFuc";
        r15.clear();
        A1X(0);
        goto L20
    L51:
        A19[1] = "VFVZbyoyfkMi6O34miIS2l4U7i7WEKsz";
        r15.clear();
        A1X(0);
        goto L20
    L52:
        boolean canScrollHorizontally = this.A0n;
        if (canScrollHorizontally == false) goto L55;
        this.A0n = false;
    L55:
        this.A0V = r11.getPointerId(0);
        int r18 = (int) (r11.getX() + 0.5f);
        this.A0S = r18;
        this.A0Q = r18;
        int r19 = (int) (r11.getY() + 0.5f);
        this.A0T = r19;
        this.A0R = r19;
        if (this.A0W != 2) goto L58;
        getParent().requestDisallowInterceptTouchEvent(true);
        setScrollState(1);
    L58:
        int[] r20 = this.A15;
        r20[1] = 0;
        r20[0] = 0;
        int r21 = 0;
        if (r9 == false) goto L61;
        r21 = 0 | 1;
    L61:
        if (r8 == false) goto L63;
        r21 = r21 | 2;
    L63:
        A1s(r21, 0);
    L20:
        if (this.A0W != 1) goto L66;
        return true;
    L66:
        return false;
    L65:
        throw new RuntimeException();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r4, int r5, int r6, int r7, int r8) {
        AbstractC29972q.A01(A0I(1330, 11, 86));
        A0Y();
        AbstractC29972q.A00();
        this.A0D = true;
    }

    @Override // android.view.View
    public void onMeasure(int r7, int r8) {
        AbstractC30464o r0 = this.A06;
        if (r0 != null) goto L6;
        A1a(r7, r8);
        return;
    L6:
        int heightMode = 0;
        if (r0.A06 == false) goto L23;
        int r1 = View.MeasureSpec.getMode(r7);
        int widthMode = View.MeasureSpec.getMode(r8);
        if (r1 != 1073741824) goto L12;
        if (widthMode != 1073741824) goto L12;
        heightMode = 1;
    L12:
        this.A06.A1J(this.A0r, this.A0s, r7, r8);
        if (heightMode == 0) goto L15;
        return;
    L15:
        if (this.A04 == null) goto L53;
        int widthMode2 = this.A0s.A04;
        if (widthMode2 != 1) goto L20;
        A0L();
    L20:
        this.A06.A11(r7, r8);
        this.A0s.A0A = true;
        A0M();
        this.A06.A12(r7, r8);
        if (this.A06.A1z() == false) goto L54;
        AbstractC30464o r2 = this.A06;
        int widthMode3 = getMeasuredWidth();
        int r3 = View.MeasureSpec.makeMeasureSpec(widthMode3, 1073741824);
        int widthMode4 = getMeasuredHeight();
        r2.A11(r3, View.MeasureSpec.makeMeasureSpec(widthMode4, 1073741824));
        this.A0s.A0A = true;
        A0M();
        this.A06.A12(r7, r8);
        return;
    L54:
        return;
    L53:
        return;
    L23:
        boolean r5 = this.A0E;
        String[] r4 = A19;
        String r6 = r4[3];
        String r9 = r4[0];
        if (r6.length() == r9.length()) goto L52;
        String[] r10 = A19;
        r10[6] = "KQlS07WJlXQIeKT2EaNKgCMREedmurGg";
        r10[4] = "TSw2akNEB1AJctHCwaDYxiu1Uwr65JPJ";
        if (r5 == false) goto L30;
        this.A06.A1J(this.A0r, this.A0s, r7, r8);
        return;
    L30:
        if (this.A0A == false) goto L42;
        A1J();
        A1K();
        A0P();
        A1L();
        if (this.A0s.A0B == false) goto L41;
        this.A0s.A09 = true;
    L34:
        this.A0A = false;
        A1n(false);
    L35:
        AbstractC30344c r11 = this.A04;
        if (r11 == null) goto L40;
        AnonymousClass53 r12 = this.A0s;
        r12.A03 = r11.A0E();
    L38:
        A1J();
        this.A06.A1J(this.A0r, this.A0s, r7, r8);
        A1n(false);
        this.A0s.A09 = false;
        return;
    L40:
        this.A0s.A03 = 0;
        goto L38
    L41:
        this.A00.A07();
        this.A0s.A09 = false;
        goto L34
    L42:
        boolean r13 = this.A0s.A0B;
        if (A19[1].length() == 32) goto L48;
        String[] r14 = A19;
        r14[6] = "SNs0MIA5NFIkFiTpWaOkIZpcAnFttQ5E";
        r14[4] = "fXihHPq3ps5k4WwfOaG7U1bhyi9cbGtD";
        if (r13 == false) goto L35;
    L46:
        setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
        return;
    L48:
        String[] r15 = A19;
        r15[3] = "mxGjlxdGGYffeE2i6ToSoo";
        r15[0] = "9Nm63BEsB7";
        if (r13 == false) goto L35;
    L52:
        throw new RuntimeException();
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int r2, Rect r3) {
        if (A1q() == false) goto L7;
        return false;
    L7:
        return super.onRequestFocusInDescendants(r2, r3);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable r3) {
        if ((r3 instanceof WrappedParcelable) == true) goto L6;
        super.onRestoreInstanceState(r3);
        return;
    L6:
        ClassLoader classLoader = getClass().getClassLoader();
        if (classLoader != null) goto L9;
        classLoader = getContext().getClassLoader();
    L9:
        Parcelable state = ((WrappedParcelable) r3).unwrap(classLoader);
        if ((state instanceof RecyclerView$SavedState) == true) goto L13;
        super.onRestoreInstanceState(state);
        return;
    L13:
        RecyclerView$SavedState r1 = (RecyclerView$SavedState) state;
        this.A0j = r1;
        super.onRestoreInstanceState(r1.A02());
        if (this.A06 != null) goto L16;
        return;
    L16:
        if (this.A0j.A00 == null) goto L20;
        this.A06.A1s(this.A0j.A00);
        return;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        RecyclerView$SavedState r1 = new RecyclerView$SavedState(super.onSaveInstanceState());
        RecyclerView$SavedState state = this.A0j;
        if (state == null) goto L7;
        r1.A03(state);
    L6:
        return new WrappedParcelable(r1);
    L7:
        AbstractC30464o r0 = this.A06;
        if (r0 == null) goto L10;
        r1.A00 = r0.A1l();
        goto L6
    L10:
        r1.A00 = null;
        goto L6
    }

    @Override // android.view.View
    public final void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        if (r1 != r3) goto L5;
        if (r2 != r4) goto L5;
        return;
    L5:
        A0f();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent r21) {
        int r6 = 0;
        if (this.A0I == false) goto L5;
    L6:
        return false;
    L5:
        if (this.A0n == true) goto L6;
        boolean r3 = A14(r21);
        if (A19[5].charAt(2) != 'Y') goto L10;
        A19[5] = "8sYT0RnpvG2arPES2UJ12JYFoUL9IQDo";
        if (r3 == false) goto L15;
        A0J();
        return true;
    L15:
        AbstractC30464o r0 = this.A06;
        if (r0 != null) goto L18;
        return false;
    L18:
        boolean r13 = r0.A20();
        boolean eventAddedToVelocityTracker = this.A06.A21();
        if (this.A0Y != null) goto L21;
        this.A0Y = VelocityTracker.obtain();
    L21:
        boolean canScrollVertically = false;
        MotionEvent r4 = MotionEvent.obtain(r21);
        int r10 = r21.getActionMasked();
        int r8 = r21.getActionIndex();
        if (r10 != 0) goto L26;
        int[] r9 = this.A15;
        r9[1] = 0;
        String[] r2 = A19;
        if (r2[2].length() == r2[7].length()) goto L106;
        A19[5] = "w9Y7A1oKaVmj8Ov6eZqRiF6tVMdmRve8";
        r9[0] = 0;
        goto L26
    L106:
        String[] r5 = A19;
        r5[6] = "DE62WFMw5Qbi4eBk1auhfUxeLGhnsE7e";
        r5[4] = "A6rUAAhMCRWi1Exz9agrYLVLW1oNRabf";
        r9[0] = 0;
    L26:
        int[] r7 = this.A15;
        r4.offsetLocation(r7[0], r7[1]);
        switch(r10) {
            case 0: goto L100;
            case 1: goto L82;
            case 2: goto L35;
            case 3: goto L34;
            case 4: goto L28;
            case 5: goto L33;
            case 6: goto L32;
            default: goto L28;
        };
    L28:
        if (canScrollVertically == true) goto L30;
        this.A0Y.addMovement(r4);
    L30:
        r4.recycle();
        return true;
    L32:
        A0n(r21);
        goto L28
    L33:
        this.A0V = r21.getPointerId(r8);
        int r1 = (int) (r21.getX(r8) + 0.5f);
        this.A0S = r1;
        this.A0Q = r1;
        int r11 = (int) (r21.getY(r8) + 0.5f);
        this.A0T = r11;
        this.A0R = r11;
        goto L28
    L34:
        A0J();
        goto L28
    L35:
        int r12 = r21.findPointerIndex(this.A0V);
        if (r12 >= 0) goto L39;
        Log.e(A0I(1370, 12, 79), A0I(1063, 46, 50) + this.A0V + A0I(124, 45, 46));
        return false;
    L39:
        int r14 = (int) (r21.getX(r12) + 0.5f);
        int r15 = (int) (r21.getY(r12) + 0.5f);
        int actionIndex = this.A0S - r14;
        int dx = this.A0T - r15;
        if (A1u(actionIndex, dx, this.A16, this.A17, 0) == false) goto L42;
        int[] r16 = this.A16;
        actionIndex = actionIndex - r16[0];
        dx = dx - r16[1];
        int[] r17 = this.A17;
        r4.offsetLocation(r17[0], r17[1]);
        int[] r18 = this.A15;
        int r19 = r18[0];
        int[] r20 = this.A17;
        r18[0] = r19 + r20[0];
        r18[1] = r18[1] + r20[1];
    L42:
        int r110 = this.A0W;
        String[] r22 = A19;
        if (r22[3].length() == r22[0].length()) goto L108;
        A19[1] = "vPk2qMMC5wpKDUMEcolEIRuedMAFiD5T";
        if (r110 == 1) goto L62;
        boolean r23 = false;
        if (r13 == false) goto L53;
        int r24 = Math.abs(actionIndex);
        int dx2 = this.A0X;
        if (r24 <= dx2) goto L53;
        if (actionIndex <= 0) goto L81;
        actionIndex = actionIndex - dx2;
    L52:
        r23 = true;
        goto L53
    L81:
        actionIndex = actionIndex + dx2;
    L53:
        if (eventAddedToVelocityTracker == false) goto L59;
        int r25 = Math.abs(dx);
        int dx3 = this.A0X;
        if (r25 <= dx3) goto L59;
        if (dx <= 0) goto L80;
        dx = dx - dx3;
    L58:
        r23 = true;
        goto L59
    L80:
        dx = dx + dx3;
    L59:
        if (r23 == false) goto L62;
        setScrollState(1);
    L62:
        if (this.A0W != 1) goto L28;
        int[] r26 = this.A17;
        this.A0S = r14 - r26[0];
        this.A0T = r15 - r26[1];
        if (r13 == false) goto L79;
        int dx4 = actionIndex;
    L66:
        if (eventAddedToVelocityTracker == false) goto L69;
        r6 = dx;
    L69:
        if (A13(dx4, r6, r4) == false) goto L73;
        ViewParent r27 = getParent();
        int dy = A19[5].charAt(2);
        if (dy == 89) goto L78;
        r27.requestDisallowInterceptTouchEvent(true);
        goto L73
    L78:
        String[] r28 = A19;
        r28[3] = "9Qb2BcK3cjm46xX51a5wS3";
        r28[0] = "GdK3mOIcF6";
        r27.requestDisallowInterceptTouchEvent(true);
    L73:
        C4P r29 = this.A03;
        if (r29 == null) goto L28;
        if (actionIndex != 0) goto L77;
        if (dx == 0) goto L28;
    L77:
        r29.A0B(this, actionIndex, dx);
        goto L28
    L79:
        dx4 = 0;
        goto L66
    L108:
        throw new RuntimeException();
    L82:
        this.A0Y.addMovement(r4);
        canScrollVertically = true;
        this.A0Y.computeCurrentVelocity(1000, this.A0x);
        if (r13 == false) goto L91;
        float r30 = -this.A0Y.getXVelocity(this.A0V);
    L85:
        if (eventAddedToVelocityTracker == false) goto L90;
        float r31 = -this.A0Y.getYVelocity(this.A0V);
    L87:
        String[] r32 = A19;
        String r33 = r32[6];
        String r34 = r32[4];
        if (r33.charAt(17) != r34.charAt(17)) goto L10;
        A19[5] = "SfYw0o2VnAou7QhBgLkBGelaMPLfL2ni";
        if (r30 != 0.0f) goto L97;
        if (r31 != 0.0f) goto L97;
    L98:
        setScrollState(0);
    L99:
        A0T();
    L97:
        if (A12((int) r30, (int) r31) == true) goto L99;
    L90:
        r31 = 0.0f;
        goto L87
    L91:
        r30 = 0.0f;
        goto L85
    L100:
        this.A0V = r21.getPointerId(0);
        int dx5 = (int) (r21.getX() + 0.5f);
        this.A0S = dx5;
        this.A0Q = dx5;
        int dx6 = (int) (r21.getY() + 0.5f);
        this.A0T = dx6;
        this.A0R = dx6;
        int nestedScrollAxis = 0;
        if (r13 == false) goto L103;
        nestedScrollAxis = 0 | 1;
    L103:
        if (eventAddedToVelocityTracker == false) goto L105;
        nestedScrollAxis = nestedScrollAxis | 2;
    L105:
        A1s(nestedScrollAxis, 0);
    L10:
        throw new RuntimeException();
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View r6, boolean r7) {
        AnonymousClass56 r4 = A0F(r6);
        if (r4 != null) goto L5;
    L7:
        r6.clearAnimation();
        A1e(r6);
        super.removeDetachedView(r6, r7);
        return;
    L5:
        if (r4.A0c() == false) goto L10;
        r4.A0P();
        goto L7
    L10:
        if (r4.A0f() == true) goto L7;
        throw new IllegalArgumentException(A0I(219, 75, 37) + r4 + A1H());
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View r3, View r4) {
        if (this.A06.A1b(this, this.A0s, r3, r4) == true) goto L6;
        if (r4 == null) goto L6;
        A0p(r3, r4);
    L6:
        super.requestChildFocus(r3, r4);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View r2, Rect r3, boolean r4) {
        return this.A06.A1Z(this, r2, r3, r4);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean r4) {
        int r2 = this.A13.size();
        int i = 0;
    L3:
        if (i >= r2) goto L5;
        this.A13.get(i);
        i = i + 1;
        goto L3
    L5:
        super.requestDisallowInterceptTouchEvent(r4);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.A0O == 0) goto L5;
    L8:
        this.A0J = true;
        return;
    L5:
        if (this.A0I == true) goto L8;
        super.requestLayout();
    }

    @Override // android.view.View
    public final void scrollBy(int r5, int r6) {
        AbstractC30464o r1 = this.A06;
        if (r1 != null) goto L7;
        Log.e(A0I(1370, 12, 79), A0I(834, 90, 71));
        return;
    L7:
        if (this.A0I == false) goto L9;
        return;
    L9:
        boolean r2 = r1.A20();
        boolean canScrollHorizontal = this.A06.A21();
        if (r2 == true) goto L12;
        if (canScrollHorizontal == true) goto L12;
        return;
    L12:
        int r3 = 0;
        if (r2 == false) goto L18;
    L14:
        if (canScrollHorizontal == false) goto L16;
        r3 = r6;
    L16:
        A13(r5, r3, null);
        return;
    L18:
        r5 = 0;
        goto L14
    }

    @Override // android.view.View
    public final void scrollTo(int r5, int r6) {
        Log.w(A0I(1370, 12, 79), A0I(1382, 93, 90));
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEventUnchecked(AccessibilityEvent r2) {
        if (A18(r2) == false) goto L5;
        return;
    L5:
        super.sendAccessibilityEventUnchecked(r2);
    }

    public void setAccessibilityDelegateCompat(C3794Zb r1) {
        this.A09 = r1;
        C3T.A0B(this, r1);
    }

    public void setAdapter(AbstractC30344c r3) {
        setLayoutFrozen(false);
        A0q(r3, false, true);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(InterfaceC30374f r2) {
        if (r2 != null) goto L5;
        return;
    L5:
        this.A0e = r2;
        if (r2 == null) goto L10;
        boolean r0 = true;
    L8:
        setChildrenDrawingOrderEnabled(r0);
        return;
    L10:
        r0 = false;
        goto L8
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean r2) {
        if (r2 == this.A0B) goto L5;
        A0f();
    L5:
        this.A0B = r2;
        super.setClipToPadding(r2);
        if (this.A0D == false) goto L9;
        requestLayout();
        return;
    }

    public void setHasFixedSize(boolean r1) {
        this.A0E = r1;
    }

    public void setItemAnimator(AbstractC30424k r5) {
        AbstractC30424k r0 = this.A05;
        if (r0 == null) goto L5;
        r0.A0I();
        this.A05.A0B(null);
    L5:
        this.A05 = r5;
        if (r5 == null) goto L13;
        InterfaceC30404i r3 = this.A0f;
        if (A19[1].length() != 32) goto L10;
        String[] r2 = A19;
        r2[3] = "lbql160khUomfa8gG92Y7q";
        r2[0] = "AtGY6u7EZb";
        r5.A0B(r3);
        return;
    L10:
        throw new RuntimeException();
    }

    public void setItemViewCacheSize(int r2) {
        this.A0r.A0Q(r2);
    }

    public void setLayoutFrozen(boolean r9) {
        if (r9 == this.A0I) goto L16;
        A1l(A0I(1021, 42, 85));
        if (r9 == true) goto L15;
        this.A0I = false;
        if (this.A0J == true) goto L9;
    L13:
        this.A0J = false;
        return;
    L9:
        if (this.A06 == null) goto L13;
        if (this.A04 == null) goto L13;
        requestLayout();
        goto L13
    L15:
        long now = SystemClock.uptimeMillis();
        onTouchEvent(MotionEvent.obtain(now, now, 3, 0.0f, 0.0f, 0));
        this.A0I = true;
        this.A0n = true;
        A1R();
        return;
    }

    public void setLayoutManager(AbstractC30464o r5) {
        if (r5 != this.A06) goto L5;
        return;
    L5:
        A1R();
        if (this.A06 == null) goto L20;
        AbstractC30424k r0 = this.A05;
        if (r0 == null) goto L10;
        r0.A0I();
    L10:
        this.A06.A1I(this.A0r);
        this.A06.A1G(this.A0r);
        this.A0r.A0P();
        if (this.A0F == false) goto L13;
        this.A06.A1Q(this, this.A0r);
    L13:
        this.A06.A1P(null);
        this.A06 = null;
    L14:
        this.A01.A0B();
        this.A06 = r5;
        if (r5 == null) goto L26;
        C3263Eb r3 = r5.A03;
        if (A19[1].length() != 32) goto L19;
        String[] r2 = A19;
        r2[6] = "5zwSvF43vthb6lIFeaOoDRJ244Dq07FI";
        r2[4] = "COyIsU8he0MLuT7wFa9x9SZ5A7LzgdfA";
        if (r3 != null) goto L29;
        this.A06.A1P(this);
        if (this.A0F == false) goto L26;
        this.A06.A1N(this);
        goto L26
    L29:
        throw new IllegalArgumentException(A0I(1109, 14, 88) + r5 + A0I(59, 39, 9) + r5.A03.A1H());
    L19:
        throw new RuntimeException();
    L26:
        this.A0r.A0O();
        requestLayout();
        return;
    L20:
        this.A0r.A0P();
        goto L14
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean r2) {
        getScrollingChildHelper().A04(r2);
    }

    public void setOnFlingListener(AbstractC30494r r1) {
        this.A0g = r1;
    }

    @Deprecated
    public void setOnScrollListener(AbstractC30514t r1) {
        this.A0i = r1;
    }

    public void setPreserveFocusAfterLayout(boolean r1) {
        this.A0o = r1;
    }

    public void setRecycledViewPool(C4v r2) {
        this.A0r.A0V(r2);
    }

    public void setRecyclerListener(InterfaceC30544x r1) {
        this.A07 = r1;
    }

    public void setScrollState(int r2) {
        if (r2 != this.A0W) goto L5;
        return;
    L5:
        this.A0W = r2;
        if (r2 == 2) goto L8;
        A0V();
    L8:
        A0k(r2);
    }

    public void setScrollingTouchSlop(int r6) {
        ViewConfiguration r4 = ViewConfiguration.get(getContext());
        switch(r6) {
            case 0: goto L5;
            case 1: goto L7;
            default: goto L4;
        };
    L4:
        Log.w(A0I(1370, 12, 79), A0I(1994, 47, 85) + r6 + A0I(198, 21, 121));
    L5:
        this.A0X = r4.getScaledTouchSlop();
        return;
    L7:
        this.A0X = r4.getScaledPagingTouchSlop();
    }

    public void setViewCacheExtension(AnonymousClass54 r2) {
        this.A0r.A0W(r2);
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int r2) {
        return getScrollingChildHelper().A0A(r2);
    }

    @Override // android.view.View, com.facebook.ads.redexgen.X.C3A
    public final void stopNestedScroll() {
        getScrollingChildHelper().A02();
    }
}
