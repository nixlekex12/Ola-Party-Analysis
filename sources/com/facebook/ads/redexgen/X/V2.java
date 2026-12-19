package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.facebook.ads.AdError;
import com.facebook.ads.AdSettings;
import com.facebook.ads.ExtraHints;
import com.facebook.ads.MediaView;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdBase;
import com.facebook.ads.NativeAdLayout;
import com.facebook.ads.NativeAdListener;
import com.facebook.ads.NativeBannerAd;
import com.facebook.ads.internal.api.AdNativeComponentView;
import com.facebook.ads.internal.api.NativeAdBaseApi;
import com.facebook.ads.internal.api.NativeAdImageApi;
import com.facebook.ads.internal.api.NativeAdRatingApi;
import com.facebook.ads.internal.context.Repairable;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.facebook.ads.internal.settings.AdInternalSettings;
import java.lang.ref.WeakReference;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class V2 implements com.facebook.ads.Ad, NativeAdBaseApi, Repairable, JX {
    public static C30856c A0k;
    public static byte[] A0l;
    public static String[] A0m;
    public static final String A0n = null;
    public static final WeakHashMap<View, WeakReference<V2>> A0o = null;
    public long A00;
    public Drawable A01;
    public View.OnTouchListener A02;
    public View A03;
    public View A04;
    public View A05;
    public View A06;
    public NativeAdLayout A07;
    public AnonymousClass12 A08;
    public C3888bA A09;
    public FO A0A;
    public C3858ag A0B;
    public C6i A0C;
    public C8T A0D;
    public JL A0E;
    public V4 A0F;
    public V1 A0G;
    public JR A0H;
    public JS A0I;
    public EnumC3390Jg A0J;
    public C3467Mi A0K;
    public C3491Ng A0L;
    public PB A0M;
    public C3560Px A0N;
    public RD A0O;
    public RD A0P;
    public RE A0Q;
    public RE A0R;
    public String A0S;
    public String A0T;
    public WeakReference<ZX> A0U;
    public WeakReference<RD> A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;
    public C3898bK A0a;
    public final C30856c A0b;
    public final C3780Yn A0c;
    public final JO A0d;
    public final JZ A0e;
    public final C3439Lg A0f;
    public final String A0g;
    public final String A0h;
    public final List<View> A0i;
    public volatile boolean A0j;

    public static String A0W(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0l, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 40);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A0d() {
        A0l = new byte[]{86, -112, -100, -107, -108, -91, -84, -39, -41, -39, -92, -88, -41, -75, -77, -30, -78, -25, -75, -28, -29, -36, 12, -37, -39, -33, 9, 7, 12, 125, -96, 92, -86, -85, -80, 92, -88, -85, -99, -96, -95, -96, -67, -32, -48, -31, -23, -20, -24, -35, -16, -31, -100, -93, -95, -17, -93, -100, -27, -17, -100, -22, -21, -16, -100, -35, -100, -22, -35, -16, -27, -14, -31, -100, -35, -32, -105, -109, -110, -58, -75, -70, -74, -65, -76, -74, -97, -74, -59, -56, -64, -61, -68, -83, -56, -48, -45, -52, -53, -121, -37, -42, -121, -45, -42, -56, -53, -121, -76, -52, -53, -48, -56, -107, -96, -69, -61, -58, -65, -66, 122, -50, -55, 122, -55, -68, -50, -69, -61, -56, 122, -50, -65, -57, -54, -58, -69, -50, -65, 122, -93, -98, 122, -64, -52, -55, -57, 122, -68, -61, -66, 122, -54, -69, -45, -58, -55, -69, -66, 122, -127, 127, -51, -127, -79, -42, -36, -51, -38, -42, -55, -44, -120, -51, -38, -38, -41, -38, -106, 114, -47, -10, -2, -23, -12, -15, -20, -88, -5, -19, -4, -88, -9, -18, -88, -21, -12, -15, -21, -13, -23, -22, -12, -19, -88, -2, -15, -19, -1, -5, -73, -49, -50, -45, -53, -64, -45, -49, -31, -118, -48, -39, -36, -118, -45, -51, -39, -40, -118, -45, -35, -118, -45, -35, -118, -41, -45, -35, -35, -45, -40, -47, -104, -71, -47, -48, -43, -51, -62, -43, -47, -29, -116, -43, -33, -116, -39, -43, -33, -33, -43, -38, -45, -102, -117, -77, -79, -78, 94, -82, -80, -83, -76, -89, -94, -93, 94, -97, 94, -108, -89, -93, -75, -49, -30, -11, -22, -9, -26, -95, -62, -27, -95, -8, -30, -12, -95, -30, -19, -13, -26, -30, -27, -6, -95, -13, -26, -24, -22, -12, -11, -26, -13, -26, -27, -95, -8, -22, -11, -23, -95, -30, -95, -41, -22, -26, -8, -81, -95, -62, -10, -11, -16, -95, -10, -17, -13, -26, -24, -22, -12, -11, -26, -13, -22, -17, -24, -95, -30, -17, -27, -95, -15, -13, -16, -28, -26, -26, -27, -22, -17, -24, -81, -115, -96, -77, -88, -75, -92, 95, -96, -93, 95, -93, -92, -78, -77, -79, -82, -72, -92, -93, -40, -21, -2, -13, 0, -17, -86, -21, -18, -86, -10, -7, -21, -18, -86, -4, -17, -5, -1, -17, -3, -2, -17, -18, -115, -96, -100, -82, 87, -104, -93, -87, -100, -104, -101, -80, 87, -87, -100, -98, -96, -86, -85, -100, -87, -100, -101, 87, -82, -96, -85, -97, 87, -104, 87, -123, -104, -85, -96, -83, -100, 120, -101, 101, 87, 120, -84, -85, -90, 87, -84, -91, -87, -100, -98, -96, -86, -85, -100, -87, -96, -91, -98, 87, -104, -91, -101, 87, -89, -87, -90, -102, -100, -100, -101, -96, -91, -98, 101, -58, -39, -43, -25, -112, -34, -33, -28, -112, -30, -43, -41, -39, -29, -28, -43, -30, -43, -44, -112, -25, -39, -28, -40, -112, -28, -40, -39, -29, -112, -66, -47, -28, -39, -26, -43, -79, -44, -104, -101, 87, -92, -100, -101, -96, -104, 87, -85, -80, -89, -100, 87, -96, -86, 87, -91, -90, -85, 87, -86, -84, -89, -89, -90, -87, -85, -100, -101, 101, -116, -101, -108, -109, -108, -94, -93, -95, -98, -88, -94, -91, -105, -102, 119, -102, 7, 10, -4, -1, -36, -1, -61, -60, -69, -2, -4, 7, 7, 0, -1, -69, 8, 10, 13, 0, -69, 15, 3, -4, 9, -69, 10, 9, -2, 0, -17, -30, -11, -22, -9, -26};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 24 out of bounds for length 18
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private void A0f(View r14, View r15, List<View> r16, boolean r17) {
        if (A0q() == true) goto L5;
        this.A0c.A0E().AEU();
    L5:
        if (r14 != null) goto L12;
        String r1 = A0W(264, 19, 22);
        if (A0q() == true) goto L10;
        this.A0c.A0E().AET(r1);
    L10:
        throw new IllegalArgumentException(r1);
    L12:
        if (r16 != null) goto L14;
    L15:
        String r2 = A0W(180, 30, 96);
        if (A0q() == true) goto L19;
        this.A0c.A0E().AET(r2);
    L19:
        throw new IllegalArgumentException(r2);
    L14:
        if (r16.size() == 0) goto L15;
        C3898bK r5 = A0C();
        if (r5 != null) goto L31;
        String r3 = A0W(29, 13, 20);
        if (A0q() == true) goto L25;
        this.A0c.A0E().AET(r3);
    L25:
        Log.e(A0n, r3);
        C3386Jb r6 = new C3386Jb(AdErrorType.NATIVE_AD_IS_NOT_LOADED, r3);
        A11().A0E().A2m(C3438Lf.A01(this.A00), r6.A03().getErrorCode(), r6.A04());
        if (C3369Ih.A2F(this.A0c) == false) goto L141;
        V1 r0 = this.A0G;
        if (r0 == null) goto L142;
        r0.ABR(r6);
        return;
    L142:
        return;
    L141:
        return;
    L31:
        String r4 = this.A0T;
        boolean r7 = r14 instanceof FrameLayout;
        String[] r8 = A0m;
        String r9 = r8[7];
        String r10 = r8[5];
        if (r9.length() != r10.length()) goto L34;
        String[] r11 = A0m;
        r11[0] = "EctJGKY0XxsuqG0UQd3u1zsk6i1LiKEB";
        r11[2] = "xfmrtxxFdZMJNwdY4ICwqytBKlocc6OO";
        if (r7 == false) goto L39;
        if (r4 == null) goto L39;
        A0g((FrameLayout) r14, r4);
    L39:
        NativeAdLayout r12 = this.A07;
        if (r12 == null) goto L42;
        ((ZG) r12.getNativeAdLayoutApi()).A02();
    L42:
        ZX r13 = this.A0U.get();
        if (r13 != null) goto L45;
    L47:
        if (r15 != null) goto L64;
        if (this.A0J != EnumC3390Jg.A05) goto L57;
        AdErrorType r18 = AdErrorType.NO_MEDIAVIEW_IN_NATIVEAD;
        String r19 = A0W(243, 21, 68);
        C3386Jb r20 = new C3386Jb(r18, r19);
        A11().A0E().A2m(C3438Lf.A01(this.A00), r20.A03().getErrorCode(), r20.A04());
        V1 r21 = this.A0G;
        if (r21 == null) goto L54;
        r21.ABR(r20);
    L54:
        if (AdInternalSettings.isDebugBuild() == false) goto L143;
        Log.e(A0n, r19);
        return;
    L143:
        return;
    L57:
        AdErrorType r22 = AdErrorType.NO_MEDIAVIEW_IN_NATIVEBANNERAD;
        String r23 = A0W(210, 33, 66);
        C3386Jb r24 = new C3386Jb(r22, r23);
        A11().A0E().A2m(C3438Lf.A01(this.A00), r24.A03().getErrorCode(), r24.A04());
        V1 r25 = this.A0G;
        if (r25 == null) goto L61;
        r25.ABR(r24);
    L61:
        if (AdInternalSettings.isDebugBuild() == false) goto L144;
        Log.e(A0n, r23);
        return;
    L144:
        return;
    L64:
        if ((r15 instanceof AdNativeComponentView) == true) goto L66;
    L79:
        boolean r26 = false;
    L68:
        if (r17 == true) goto L70;
    L78:
        boolean r27 = false;
    L72:
        if (r26 == true) goto L81;
        if (r27 == true) goto L81;
        if (this.A0G == null) goto L146;
        C3386Jb r28 = new C3386Jb(AdErrorType.UNSUPPORTED_AD_ASSET_NATIVEAD, A0W(519, 31, 15));
        A11().A0E().A2m(C3438Lf.A01(this.A00), r28.A03().getErrorCode(), r28.A04());
        this.A0G.ABR(r28);
        return;
    L146:
        return;
    L81:
        if (this.A04 == null) goto L87;
        Log.w(A0n, A0W(283, 80, 89));
        String[] r29 = A0m;
        String r30 = r29[7];
        String r31 = r29[5];
        if (r30.length() != r31.length()) goto L85;
        String[] r32 = A0m;
        r32[7] = "Yitqb4l5O5wHhToyiUZG328";
        r32[5] = "n4uNZUYEyoiQJdMJgH58rRy";
        unregisterView();
        goto L87
    L85:
        throw new RuntimeException();
    L87:
        WeakHashMap<View, WeakReference<V2>> r110 = A0o;
        if (r110.containsKey(r14) == true) goto L90;
    L92:
        this.A0F = new V4(this, this.A0c, null);
        this.A04 = r14;
        this.A06 = r15;
        if ((r14 instanceof ViewGroup) == false) goto L96;
        C3467Mi r33 = new C3467Mi(this.A0c, new V8(this));
        this.A0K = r33;
        ((ViewGroup) r14).addView(r33);
    L96:
        if (r5.A0S() == false) goto L98;
        this.A0O = new V7(this);
        RE r34 = new RE(r14, 1, new WeakReference(this.A0O), this.A0c);
        this.A0Q = r34;
        r34.A0Y(false);
        this.A0Q.A0X(r5.A09());
        this.A0Q.A0U();
        this.A0c.A0E().AAT();
    L98:
        ArrayList r35 = new ArrayList(r16);
        View r36 = this.A05;
        if (r36 == null) goto L101;
        r35.add(r36);
    L101:
        Iterator r37 = r35.iterator();
    L103:
        if (r37.hasNext() == false) goto L105;
        A1K((View) r37.next());
        goto L103
    L105:
        int r38 = A00();
        this.A0P = new V6(this, r15, r27, r5);
        if ((r15 instanceof AdNativeComponentView) == false) goto L139;
        this.A03 = ((AdNativeComponentView) r15).getAdContentsView();
    L109:
        if (C3369Ih.A1W(this.A0c) == false) goto L114;
        String r39 = A1B();
        JE r40 = A11().A0A();
        View r41 = this.A03;
        if (r39 != null) goto L113;
        r39 = A0W(0, 0, 21);
    L113:
        r40.AGw(r41, r39, r41 instanceof QJ, true);
    L114:
        RE r42 = new RE(this.A03, r38, A03(), true, new WeakReference(this.A0P), this.A0c);
        this.A0R = r42;
        r42.A0Y(true ^ A0q());
        this.A0R.A0W(A01());
        this.A0R.A0X(A02());
        View r43 = this.A03;
        if ((r43 instanceof NW) == false) goto L117;
        ((NW) r43).A06(this.A0R);
    L117:
        C3888bA r44 = new C3888bA(this.A0c, new V3(this, null), this.A0R, this.A0a);
        this.A09 = r44;
        r44.A0D(r35);
        A0o.put(r14, new WeakReference(this));
        if (Build.VERSION.SDK_INT >= 18) goto L120;
        return;
    L120:
        if (C3369Ih.A11(this.A0c) == false) goto L148;
        C3491Ng r45 = new C3491Ng();
        this.A0L = r45;
        r45.A0C(this.A0g);
        this.A0L.A0B(this.A0c.getPackageName());
        this.A0L.A0A(this.A0R);
        C3898bK r46 = this.A0a;
        if (r46 != null) goto L124;
    L126:
        C8T r47 = this.A0D;
        if (r47 == null) goto L134;
        this.A0L.A09(r47.A0C());
    L129:
        View r48 = this.A04;
        String[] r49 = A0m;
        String r50 = r49[4];
        String r51 = r49[6];
        if (r50.length() == r51.length()) goto L133;
        String[] r52 = A0m;
        r52[4] = "DFdj5aRKmThGOYGM";
        r52[6] = "4rU7VADNdisg";
        r48.getOverlay().add(this.A0L);
        return;
    L133:
        String[] r53 = A0m;
        r53[7] = "HovrQjOKGOU1glve9p8eAJs";
        r53[5] = "lnqkcQfVF9X2NaZpGo2NogE";
        r48.getOverlay().add(this.A0L);
        return;
    L134:
        FO r54 = this.A0A;
        if (r54 == null) goto L129;
        if (r54.A0H() == null) goto L129;
        this.A0L.A09(this.A0A.A0H().A0C());
        goto L129
    L124:
        if (r46.A0E().A03() <= 0) goto L126;
        AnonymousClass14 r55 = this.A0a.A0E();
        this.A0L.A08(r55.A03(), r55.A04());
        goto L126
    L148:
        return;
    L139:
        this.A03 = r15;
        goto L109
    L90:
        if (r110.get(r14).get() == null) goto L92;
        Log.w(A0n, A0W(406, 75, 15));
        r110.get(r14).get().unregisterView();
        goto L92
    L70:
        if ((r15 instanceof ImageView) == false) goto L78;
        r27 = true;
        goto L72
    L66:
        if (((AdNativeComponentView) r15).getAdContentsView() == null) goto L79;
        r26 = true;
        goto L68
    L45:
        if (r5.A08() != 1) goto L47;
        r13.A03(EnumC3455Lw.A08);
        goto L47
    L34:
        throw new RuntimeException();
    }

    static {
        A0m = new String[]{"Bl7Z7O36thNMsAQG86cT5hXAswukL2TU", "w0l3kgVUfrf8f1EzcfbBJ9JqF1JIQyF1", "3FYeVZ4P9Hva0brxRfDXnSutu97odoaf", "TkemScCQ72wM3yeu7V5OcaIZTlgQuG0T", "aV5nfdXEnoj7uvLi", "brDFWAS69jf159nGVdOYVvf", "WGIwYSb5Wjcv", "W7skGFSknqdZoaqu210O1mF"};
        A0d();
        A0n = V2.class.getSimpleName();
        A0o = new WeakHashMap();
    }

    public V2(Context r3, String r4, JO r5, boolean r6) {
        this.A0h = UUID.randomUUID().toString();
        this.A0J = EnumC3390Jg.A05;
        this.A0E = JL.A04;
        this.A08 = AnonymousClass12.A03;
        this.A0U = new WeakReference(null);
        this.A0i = new ArrayList();
        this.A0f = new C3439Lg();
        this.A0Z = false;
        this.A0Y = false;
        this.A00 = -1;
        if ((r3 instanceof C3780Yn) == false) goto L11;
        this.A0c = (C3780Yn) r3;
    L5:
        this.A0c.A0L(this);
        this.A0g = r4;
        this.A0d = r5;
        C30856c r0 = A0k;
        if (r0 == null) goto L10;
        this.A0b = r0;
    L8:
        this.A05 = new View(r3);
        this.A0e = new JZ(this.A0c, this);
        return;
    L10:
        this.A0b = new C30856c(this.A0c);
        goto L8
    L11:
        if (r6 == true) goto L13;
        this.A0c = C30595c.A04(r3);
        goto L5
    L13:
        this.A0c = C30595c.A03(r3);
        goto L5
    }

    public V2(V2 r5) {
        this(r5.A0c, null, r5.A0d, true);
        this.A0D = r5.A0D;
        this.A0a = r5.A0a;
        this.A0B = r5.A0B;
        this.A0j = true;
        this.A05 = new View(this.A0c);
    }

    public V2(C3780Yn r3, C3898bK r4, C8T r5, JO r6) {
        this(r3, null, r6, true);
        this.A0a = r4;
        this.A0D = r5;
        this.A0j = true;
        this.A05 = new View(r3);
    }

    public V2(C3780Yn r1, C3898bK r2, C8T r3, JO r4, C3858ag r5) {
        this(r1, r2, r3, r4);
        this.A0B = r5;
    }

    private int A00() {
        C8T r0 = this.A0D;
        if (r0 != null) goto L5;
        FO r1 = this.A0A;
        if (r1 != null) goto L9;
        return 1;
    L9:
        if (r1.A0H() != null) goto L13;
        return 1;
    L13:
        return this.A0A.A0H().A04();
    L5:
        return r0.A04();
    }

    private int A01() {
        C8T r0 = this.A0D;
        if (r0 != null) goto L5;
        C3898bK r1 = this.A0a;
        if (r1 == null) goto L14;
        int r3 = r1.A0C();
        String[] r2 = A0m;
        String r4 = r2[1];
        String r5 = r2[3];
        if (r4.charAt(16) == r5.charAt(16)) goto L13;
        String[] r6 = A0m;
        r6[7] = "EUscbuPuA5cZxxPx7y6ncGc";
        r6[5] = "07NrZ6juCFttxvE5hiFlF8c";
        return r3;
    L13:
        throw new RuntimeException();
    L14:
        FO r7 = this.A0A;
        if (r7 != null) goto L17;
        return 0;
    L17:
        if (r7.A0H() != null) goto L19;
        return 0;
    L19:
        return this.A0A.A0H().A07();
    L5:
        return r0.A07();
    }

    private int A02() {
        C8T r0 = this.A0D;
        if (r0 != null) goto L5;
        C3898bK r1 = this.A0a;
        if (r1 == null) goto L14;
        int r3 = r1.A0D();
        String[] r2 = A0m;
        String r4 = r2[0];
        String r5 = r2[2];
        if (r4.charAt(5) == r5.charAt(5)) goto L13;
        String[] r6 = A0m;
        r6[1] = "wlXrbCoONy6aNPfJSLZ4JGG9g8lWOQWJ";
        r6[3] = "zMDzXw8vWIk5v34E7N5RdIcOKoPIh5je";
        return r3;
    L13:
        throw new RuntimeException();
    L14:
        FO r7 = this.A0A;
        String[] r8 = A0m;
        String r9 = r8[4];
        String r10 = r8[6];
        if (r9.length() == r10.length()) goto L22;
        String[] r11 = A0m;
        r11[7] = "IJhE7OuQr9AUmHg0gZAU0NE";
        r11[5] = "Tpbr9nnLmrgR8Cas3OKWnYo";
        if (r7 != null) goto L19;
        return 1000;
    L19:
        if (r7.A0H() != null) goto L21;
        return 1000;
    L21:
        return this.A0A.A0H().A08();
    L22:
        String[] r12 = A0m;
        r12[0] = "x7i9CQzVOJPdqJX1dHOWNRL80PPtBuUS";
        r12[2] = "xh5QtfSCbDAINUU48h4MV8p0ljd4aaCa";
        if (r7 != null) goto L19;
        return 1000;
    L5:
        return r0.A08();
    }

    private int A03() {
        C8T r0 = this.A0D;
        if (r0 != null) goto L5;
        FO r1 = this.A0A;
        if (r1 != null) goto L9;
        return 0;
    L9:
        if (r1.A0H() != null) goto L13;
        return 0;
    L13:
        return this.A0A.A0H().A09();
    L5:
        return r0.A09();
    }

    public static /* synthetic */ long A04(V2 r1) {
        return r1.A00;
    }

    public static Drawable A05(C3780Yn r4, Bitmap r5, boolean r6, String r7) {
        BitmapDrawable r3 = new BitmapDrawable(r4.getResources(), r5);
        if (r6 == false) goto L8;
        BitmapDrawable r2 = AbstractC3559Pw.A00(r4, r7);
        if (r2 == null) goto L8;
        Drawable iconViewDrawable = new LayerDrawable(new Drawable[]{r3, r2});
        return iconViewDrawable;
    L8:
        return r3;
    }

    public static /* synthetic */ Drawable A06(V2 r0) {
        return r0.A01;
    }

    public static /* synthetic */ View.OnTouchListener A07(V2 r0) {
        return r0.A02;
    }

    public static /* synthetic */ View A08(V2 r0) {
        return r0.A04;
    }

    public static /* synthetic */ View A09(V2 r0) {
        return r0.A06;
    }

    public static NativeAdBase A0A(Context r8, String r9, String r10) throws C3387Jc {
        EnumC3390Jg r6 = C3395Jl.A00(r10);
        if (r6 == null) goto L19;
        EnumC3390Jg r4 = EnumC3390Jg.A04;
        String[] r2 = A0m;
        if (r2[7].length() != r2[5].length()) goto L7;
        String[] r3 = A0m;
        r3[0] = "9sjWaS9CbZxjWOFrlYfgckD2h0ahWze6";
        r3[2] = "CgLfFBC4KJYZcdRIWMiGUMQeYT9XpqO1";
        if (r6 == r4) goto L11;
        EnumC3390Jg template = EnumC3390Jg.A05;
        if (r6 != template) goto L17;
        return new NativeAd(r8, r9);
    L17:
        throw new C3387Jc(AdErrorType.BID_PAYLOAD_ERROR, String.format(Locale.US, A0W(42, 34, 84), new Object[]{r6}));
    L11:
        return new NativeBannerAd(r8, r9);
    L7:
        throw new RuntimeException();
    L19:
        throw new C3387Jc(AdErrorType.BID_PAYLOAD_ERROR, String.format(Locale.US, A0W(114, 50, 50), new Object[]{r10}));
    }

    public static /* synthetic */ NativeAdLayout A0B(V2 r0) {
        return r0.A07;
    }

    private final C3898bK A0C() {
        C3898bK r1 = this.A0a;
        if (r1 != null) goto L5;
        return null;
    L5:
        if (r1.A0R() == false) goto L9;
        return r1;
    L9:
        return null;
    }

    public static /* synthetic */ AnonymousClass12 A0D(V2 r0) {
        return r0.A08;
    }

    public static /* synthetic */ C3888bA A0E(V2 r0) {
        return r0.A09;
    }

    private AnonymousClass14 A0F() {
        return A0G(false);
    }

    private AnonymousClass14 A0G(boolean r5) {
        C3898bK r0 = this.A0a;
        if (r0 == null) goto L15;
        if (r0.A0R() == false) goto L15;
        if (r5 == false) goto L8;
        this.A0a.A0I();
    L8:
        C3898bK r3 = this.A0a;
        String[] r2 = A0m;
        String r1 = r2[0];
        String r4 = r2[2];
        if (r1.charAt(5) == r4.charAt(5)) goto L13;
        String[] r6 = A0m;
        r6[7] = "bGIdjP48JCmqHZjd8yMcvy0";
        r6[5] = "TixE3qv3ULKos9kbBUakVg1";
        return r3.A0E();
    L13:
        throw new RuntimeException();
    L15:
        return new AnonymousClass14();
    }

    public static /* synthetic */ FO A0H(V2 r0) {
        return r0.A0A;
    }

    public static /* synthetic */ C3780Yn A0I(V2 r0) {
        return r0.A0c;
    }

    public static /* synthetic */ JL A0J(V2 r0) {
        return r0.A0E;
    }

    public static V5 A0K() {
        return new V5();
    }

    public static V2 A0L(NativeAdBaseApi r1) {
        if ((r1 instanceof Proxy) == false) goto L7;
        return (V2) ((C5L) Proxy.getInvocationHandler(r1)).A04();
    L7:
        return (V2) r1;
    }

    private final JP A0M() {
        return A0F().A0E();
    }

    public static /* synthetic */ V1 A0N(V2 r0) {
        return r0.A0G;
    }

    private final JQ A0O() {
        return A0F().A0H();
    }

    public static /* synthetic */ JS A0P(V2 r0) {
        return r0.A0I;
    }

    public static /* synthetic */ JZ A0Q(V2 r0) {
        return r0.A0e;
    }

    private AdPlacementType A0R() {
        if (this.A0J != EnumC3390Jg.A05) goto L7;
        return AdPlacementType.NATIVE;
    L7:
        return AdPlacementType.NATIVE_BANNER;
    }

    public static /* synthetic */ C3439Lg A0S(V2 r0) {
        return r0.A0f;
    }

    public static /* synthetic */ C3491Ng A0T(V2 r0) {
        return r0.A0L;
    }

    public static /* synthetic */ PB A0U(V2 r0, PB r1) {
        r0.A0M = r1;
        return r1;
    }

    public static /* synthetic */ RE A0V(V2 r0) {
        return r0.A0R;
    }

    public static /* synthetic */ String A0X(V2 r0) {
        return r0.A0S;
    }

    public static /* synthetic */ WeakReference A0Y(V2 r0) {
        return r0.A0V;
    }

    private void A0Z() {
        Iterator<View> r2 = this.A0i.iterator();
    L4:
        if (r2.hasNext() == false) goto L6;
        View v = r2.next();
        v.setOnClickListener(null);
        v.setOnTouchListener(null);
        v.setOnLongClickListener(null);
        goto L4
    L6:
        this.A0i.clear();
    }

    private void A0a() {
        if (TextUtils.isEmpty(getAdChoicesLinkUrl()) == true) goto L6;
        C3428Kv.A0M(new C3428Kv(), this.A0c, AbstractC3431Ky.A00(getAdChoicesLinkUrl()), A1B());
        return;
    }

    private void A0b() {
        this.A0f.A05();
        this.A0e.A05();
    }

    private void A0c() {
        RE r0 = this.A0Q;
        if (r0 == null) goto L6;
        r0.A0V();
        this.A0c.A0E().AAU();
        this.A0Q = null;
        return;
    }

    public static void A0e(Drawable r2, ImageView r3) {
        r3.setScaleType(ImageView.ScaleType.FIT_XY);
        if (r2 == null) goto L6;
        r3.setImageDrawable(r2);
    L6:
        if (Build.VERSION.SDK_INT < 16) goto L9;
        r3.setBackground(null);
        return;
    L9:
        r3.setBackgroundDrawable(null);
    }

    private void A0g(FrameLayout r4, String r5) {
        View r0 = this.A0N;
        if (r0 == null) goto L5;
        r4.removeView(r0);
    L5:
        C3560Px r2 = AbstractC3559Pw.A01(C30595c.A03(this.A0c), r5);
        this.A0N = r2;
        if (r2 == null) goto L9;
        r4.addView(r2, new FrameLayout.LayoutParams(-1, -1));
        r4.bringChildToFront(this.A0N);
        return;
    }

    private void A0h(C3898bK r15, boolean r16) {
        if (r15 != null) goto L5;
        return;
    L5:
        boolean r4 = this.A0E.equals(JL.A04);
        String r1 = A0W(596, 6, 89);
        if (r4 == false) goto L38;
        AnonymousClass14 r7 = r15.A0E();
        String clientToken = r15.A6T();
        if (TextUtils.isEmpty(clientToken) == true) goto L11;
        JA r3 = new JA(clientToken, this.A0c.A09());
        this.A0b.A0d(r3);
    L11:
        if (r7.A0G() == null) goto L14;
        C30836a r8 = new C30836a(r7.A0G().getUrl(), r7.A0G().getHeight(), r7.A0G().getWidth(), r15.A0G(), A0W(596, 6, 89));
        r8.A00 = this.A0C;
        this.A0b.A0V();
        this.A0b.A0b(r8);
    L14:
        if (this.A0J.equals(EnumC3390Jg.A04) == false) goto L16;
    L33:
        AbstractC3883b5 r5 = r7.A0D();
        if (r5 == null) goto L38;
        if (r5.A0m() == false) goto L38;
        C6Y r6 = new C6Y(r5.A0M(), r5.A0S(), r1);
        r6.A04 = true;
        r6.A03 = A0W(0, 5, 0);
        this.A0b.A0X(r6);
        goto L38
    L16:
        if (r7.A0F() == null) goto L18;
        this.A0b.A0b(new C30836a(r7.A0F().getUrl(), r7.A0F().getHeight(), r7.A0F().getWidth(), r15.A0G(), A0W(596, 6, 89)));
    L18:
        List<V2> r9 = r15.A0H();
        String[] r10 = A0m;
        String r11 = r10[1];
        String clientToken2 = r10[3];
        if (r11.charAt(16) == clientToken2.charAt(16)) goto L29;
        String[] r12 = A0m;
        r12[1] = "BiVeVWtUTguxpSjeMqAkCwQXeKWOVTz4";
        r12[3] = "8sdR9nWPZ664Gt9BvBocaDJi5It1hBkX";
        if (r9 == null) goto L30;
        Iterator<V2> r13 = r15.A0H().iterator();
    L24:
        if (r13.hasNext() == false) goto L30;
        V2 r14 = r13.next();
        if (r14.A13() == null) goto L24;
        this.A0b.A0b(new C30836a(r14.A13().getUrl(), r14.A13().getHeight(), r14.A13().getWidth(), r15.A0G(), A0W(596, 6, 89)));
    L30:
        String r17 = r7.A0d();
        if (TextUtils.isEmpty(r17) == true) goto L33;
        this.A0b.A0a(new C6Y(r17, r15.A0G(), A0W(596, 6, 89), r7.A0A()));
        goto L33
    L29:
        throw new RuntimeException();
    L38:
        this.A0b.A0W(new V9(this, r15, r16), new C6V(r15.A0G(), r1));
    }

    private void A0i(AnonymousClass15 r2) {
        C3898bK r0 = this.A0a;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.A0K(r2);
    }

    public static void A0j(NativeAdImageApi r3, ImageView r4, C3780Yn r5) {
        if (r3 == null) goto L6;
        if (r4 == null) goto L7;
        new AsyncTaskC3657Tq(r4, r5).A05(r3.getHeight(), r3.getWidth()).A07(r3.getUrl());
        return;
    L7:
        return;
    }

    public static /* synthetic */ void A0k(V2 r0) {
        r0.A0b();
    }

    public static /* synthetic */ void A0l(V2 r0) {
        r0.A0c();
    }

    private final void A0m(V1 r1) {
        this.A0G = r1;
    }

    private final void A0n(String r1) {
        this.A0S = r1;
    }

    private void A0o(List<View> r6, View r7) {
        JO r0 = this.A0d;
        if (r0 == null) goto L8;
        if (r0.AGK(r7) == false) goto L8;
        return;
    L8:
        if ((r7 instanceof ViewGroup) == false) goto L17;
        ViewGroup r8 = (ViewGroup) r7;
        int r4 = 0;
    L11:
        if (r4 >= r8.getChildCount()) goto L21;
        View r3 = r8.getChildAt(r4);
        String[] r2 = A0m;
        String r1 = r2[7];
        String r5 = r2[5];
        int i = r1.length();
        if (i != r5.length()) goto L15;
        String[] r9 = A0m;
        r9[1] = "SQxDsveS3BVeMl0nUnJayKxDlwKiSRwM";
        r9[3] = "CPUPH8uU8pe6dd8URnD7AGDEQ4lKFlLs";
        A0o(r6, r3);
        r4 = r4 + 1;
        goto L11
    L15:
        throw new RuntimeException();
    L21:
        return;
    L17:
        r6.add(r7);
    }

    private boolean A0p() {
        if (A18() != JU.A05) goto L5;
    L6:
        return true;
    L5:
        if (A18() == JU.A03) goto L6;
        return false;
    }

    private boolean A0q() {
        return A0F().A0h();
    }

    public static /* synthetic */ boolean A0r(V2 r0) {
        return r0.A0W;
    }

    public static /* synthetic */ boolean A0s(V2 r0) {
        return r0.A0Z;
    }

    public static /* synthetic */ boolean A0t(V2 r0) {
        return r0.A0Y;
    }

    public static /* synthetic */ boolean A0u(V2 r0) {
        return r0.A0p();
    }

    public static /* synthetic */ boolean A0v(V2 r0) {
        return r0.A0X;
    }

    public static /* synthetic */ boolean A0w(V2 r0) {
        return r0.A0q();
    }

    public final long A0x() {
        return this.A00;
    }

    public final C3898bK A0y() {
        return this.A0a;
    }

    public final AbstractC3883b5 A0z() {
        return A0F().A0D();
    }

    public final C30856c A10() {
        return this.A0b;
    }

    public final C3780Yn A11() {
        return this.A0c;
    }

    public final V4 A12() {
        return this.A0F;
    }

    public final JP A13() {
        return A0F().A0F();
    }

    public final JP A14() {
        return A0F().A0G();
    }

    public final V1 A15() {
        return this.A0G;
    }

    public final JR A16() {
        return this.A0H;
    }

    public final JS A17() {
        return this.A0I;
    }

    public final JU A18() {
        return A0F().A0I();
    }

    public final C3439Lg A19() {
        return this.A0f;
    }

    public final RE A1A() {
        return this.A0R;
    }

    public final String A1B() {
        if (this.A0a != null) goto L5;
        return null;
    L5:
        if (isAdLoaded() == true) goto L9;
        return null;
    L9:
        return this.A0a.A6T();
    }

    public final String A1C() {
        return this.A0T;
    }

    public final String A1D() {
        return A0G(true).A0O();
    }

    public final String A1E() {
        return A0G(true).A0P();
    }

    public final String A1F() {
        return A0F().A0c();
    }

    public final String A1G() {
        C3898bK r0 = this.A0a;
        if (r0 != null) goto L5;
        return null;
    L5:
        if (TextUtils.isEmpty(r0.A0E().A0d()) == false) goto L9;
        return null;
    L9:
        return this.A0b.A0S(this.A0a.A0E().A0d());
    }

    public final List<V2> A1H() {
        if (this.A0a != null) goto L5;
        return null;
    L5:
        if (isAdLoaded() == true) goto L9;
        return null;
    L9:
        return this.A0a.A0H();
    }

    public final void A1I() {
        if (C2T.A00(this.A0c.A01()).A0O(this.A0c, false) == true) goto L6;
        A0a();
        return;
    L6:
        C3780Yn r3 = this.A0c;
        AbstractC3473Mo r1 = AbstractC3474Mp.A01(r3, r3.A09(), A1B(), this.A07);
        if (r1 != null) goto L10;
        A0a();
        return;
    L10:
        ((ZG) this.A07.getNativeAdLayoutApi()).A03(r1);
        r1.A0K();
    }

    public final void A1J(Drawable r4) {
        this.A01 = r4;
        if (r4 == null) goto L9;
        boolean r0 = true;
    L5:
        A1c(r0, true);
        String[] r2 = A0m;
        String r1 = r2[4];
        String r3 = r2[6];
        if (r1.length() == r3.length()) goto L11;
        String[] r5 = A0m;
        r5[4] = "Q96JEqttX0oIb74l";
        r5[6] = "mqYIcYUMJzEb";
        return;
    L11:
        throw new RuntimeException();
    L9:
        r0 = false;
        goto L5
    }

    public final void A1K(View r5) {
        this.A0i.add(r5);
        r5.setOnClickListener(this.A0F);
        r5.setOnTouchListener(this.A0F);
        if (Build.VERSION.SDK_INT < 18) goto L12;
        boolean r3 = C3369Ih.A11(r5.getContext());
        String[] r2 = A0m;
        String r1 = r2[1];
        String r4 = r2[3];
        if (r1.charAt(16) == r4.charAt(16)) goto L11;
        String[] r6 = A0m;
        r6[4] = "GeTsVetQiODT9yUx";
        r6[6] = "UPeG8QvAHkrx";
        if (r3 == false) goto L13;
        r5.setOnLongClickListener(this.A0F);
        return;
    L13:
        return;
    L11:
        throw new RuntimeException();
    }

    public final void A1L(View r3, ImageView r4) {
        ArrayList r1 = new ArrayList();
        A0o(r1, r3);
        A0f(r3, r4, r1, true);
    }

    public final void A1M(View r2, ImageView r3, List<View> clickableViews) {
        A0f(r2, r3, clickableViews, true);
    }

    public final void A1N(View r3, AdNativeComponentView r4) {
        ArrayList r1 = new ArrayList();
        A0o(r1, r3);
        A0f(r3, r4, r1, false);
    }

    public final void A1O(View r2, AdNativeComponentView r3, List<View> clickableViews) {
        A0f(r2, r3, clickableViews, false);
    }

    public final void A1P(MediaView r2) {
        if (r2 == null) goto L5;
        this.A0Y = true;
        return;
    }

    public final void A1Q(MediaView r2) {
        if (r2 == null) goto L5;
        this.A0Z = true;
        return;
    }

    public final void A1R(NativeAdBase r2, NativeAdListener r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        A0m(new C3209Bj(r3, r2));
    }

    public final void A1S(NativeAdLayout r1) {
        this.A07 = r1;
    }

    public final void A1T(C3898bK r5) {
        A0h(r5, true);
        if (this.A0G == null) goto L14;
        List<V2> r3 = r5.A0H();
        String[] r2 = A0m;
        String r1 = r2[7];
        String r0 = r2[5];
        if (r1.length() != r0.length()) goto L7;
        String[] r4 = A0m;
        r4[0] = "OfB2JsewzcYgCxMvn97l0AOaUV28WOmd";
        r4[2] = "fN7XzjPm8qHCAEGwTiZWrbsVWAwnjwvJ";
        if (r3 == null) goto L16;
        VB r6 = new VB(this);
        Iterator<V2> r7 = r5.A0H().iterator();
    L12:
        if (r7.hasNext() == false) goto L17;
        r7.next().A0i(r6);
        goto L12
    L17:
        return;
    L16:
        return;
    L7:
        throw new RuntimeException();
    }

    public final void A1U(ZX r2) {
        this.A0U = new WeakReference(r2);
    }

    public final void A1V(JL r10, String r11, C6i r12) {
        if (r11 != null) goto L18;
        this.A0c.A0E().A2p();
    L4:
        this.A00 = System.currentTimeMillis();
        if (this.A0j == false) goto L12;
        AdSettings.IntegrationErrorMode r3 = AbstractC29781x.A00(this.A0c);
        String r4 = A0W(566, 30, 115);
        AdSettings.IntegrationErrorMode integrationErrorMode = AdSettings.IntegrationErrorMode.INTEGRATION_ERROR_CRASH_DEBUG_MODE;
        if (integrationErrorMode.equals(r3) == true) goto L20;
        C3386Jb r6 = new C3386Jb(AdErrorType.LOAD_AD_CALLED_MORE_THAN_ONCE, A0W(566, 30, 115));
        A11().A0E().A2m(C3438Lf.A01(this.A00), r6.A03().getErrorCode(), r6.A04());
        V1 r0 = this.A0G;
        if (r0 == null) goto L17;
        r0.ABR(r6);
    L11:
        C8B r5 = new C8B(r4);
        AnonymousClass89 r7 = A11().A07();
        int r8 = C8A.A0c;
        r7.A9a(A0W(550, 3, 3), r8, r5);
        goto L12
    L17:
        Log.e(A0W(76, 17, 41), r4);
        goto L11
    L20:
        throw new AnonymousClass22(r4);
    L12:
        this.A0j = true;
        this.A0E = r10;
        if (r10.equals(JL.A05) == false) goto L15;
        this.A08 = AnonymousClass12.A05;
    L15:
        this.A0C = r12;
        C29751u r2 = new C29751u(this.A0g, this.A0J, A0R(), null, 1, new C3851aZ());
        r2.A05(r10);
        r2.A06(this.A0S);
        r2.A07(this.A0T);
        FO r1 = new FO(this.A0c, r2);
        this.A0A = r1;
        r1.A0P(new VC(this));
        this.A0A.A0T(r11);
        return;
    L18:
        this.A0c.A0E().A2o();
        goto L4
    }

    public final void A1W(JR r1) {
        this.A0H = r1;
    }

    public final void A1X(JS r1) {
        this.A0I = r1;
    }

    public final void A1Y(EnumC3390Jg r5) {
        if (A0q() == false) goto L5;
    L12:
        this.A0J = r5;
        return;
    L5:
        if (EnumC3390Jg.A04.equals(r5) == false) goto L10;
        C3780Yn r3 = this.A0c;
        String[] r2 = A0m;
        String r1 = r2[7];
        String r0 = r2[5];
        if (r1.length() != r0.length()) goto L9;
        String[] r4 = A0m;
        r4[7] = "er71GFUENUkH6mVEmd80tsw";
        r4[5] = "eRFgtOOg0hnVr16Te1PNaNs";
        r3.A0E().A2s(AdPlacementType.NATIVE_BANNER.toString(), this.A0g);
        goto L12
    L9:
        throw new RuntimeException();
    L10:
        this.A0c.A0E().A2s(AdPlacementType.NATIVE.toString(), this.A0g);
        goto L12
    }

    public final void A1Z(RD r2) {
        this.A0V = new WeakReference(r2);
    }

    public final void A1a(boolean r1) {
        this.A0W = r1;
    }

    public final void A1b(boolean r1) {
        this.A0X = r1;
    }

    public final void A1c(boolean r7, boolean r8) {
        if (r7 == false) goto L17;
        boolean r3 = this.A0E.equals(JL.A05);
        String[] r2 = A0m;
        String r1 = r2[0];
        String r4 = r2[2];
        if (r1.charAt(5) == r4.charAt(5)) goto L37;
        String[] r5 = A0m;
        r5[7] = "JLY2qeoxINM9b6rKgxvdoo5";
        r5[5] = "SO3TgjdXtMDnoN5cYw5MldE";
        if (r3 == true) goto L8;
    L12:
        RE r0 = this.A0R;
        if (r0 == null) goto L38;
        r0.A0U();
        this.A0e.A09();
        return;
    L38:
        return;
    L8:
        if (A0q() == true) goto L12;
        V1 r6 = this.A0G;
        if (r6 == null) goto L12;
        r6.ACF();
        goto L12
    L37:
        throw new RuntimeException();
    L17:
        if (this.A0R == null) goto L24;
        C3898bK r9 = A0y();
        String[] r10 = A0m;
        String r11 = r10[7];
        String r12 = r10[5];
        if (r11.length() == r12.length()) goto L32;
        String[] r13 = A0m;
        r13[7] = "USSBWMStI3ylD2K7nffeYBb";
        r13[5] = "raKwme25MGMDEpiUbEFBbTJ";
        if (r9 == null) goto L35;
    L22:
        String r14 = r9.A0G();
    L23:
        this.A0e.A0C(this.A0c, r14);
        this.A0R.A0V();
    L35:
        r14 = A0W(0, 0, 21);
        goto L23
    L32:
        String[] r15 = A0m;
        r15[0] = "bG4PdUDVMluUNyK8pZyXt2dq2VQBZyfQ";
        r15[2] = "sHMyAJzOe9OYyidAIXRm3TyTiII6Suie";
        if (r9 == null) goto L35;
    L24:
        V1 r16 = this.A0G;
        String[] r17 = A0m;
        String r18 = r17[4];
        String r19 = r17[6];
        if (r18.length() == r19.length()) goto L30;
        String[] r20 = A0m;
        r20[0] = "FypWWsEn8bqXdPqUiIsc7hG8qhiMqauF";
        r20[2] = "IXlSBRmtDoTZUwhzIwgkgymkT50eT72S";
        if (r16 == null) goto L39;
    L28:
        if (r8 == false) goto L40;
        C3386Jb r21 = C3386Jb.A01(AdErrorType.BROKEN_MEDIA_ERROR, A0W(93, 21, 63));
        A11().A0E().A2m(C3438Lf.A01(this.A00), r21.A03().getErrorCode(), r21.A04());
        this.A0G.ABR(r21);
        return;
    L40:
        return;
    L39:
        return;
    L30:
        if (r16 != null) goto L28;
    }

    public final boolean A1d() {
        if (this.A07 != null) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.JX
    public final int A6c() {
        View r1 = this.A06;
        if ((r1 instanceof AdNativeComponentView) == false) goto L8;
        View videoView = ((AdNativeComponentView) r1).getAdContentsView();
        if ((videoView instanceof QJ) == true) goto L7;
        return -1;
    L7:
        return ((QJ) videoView).getCurrentPosition();
    L8:
        return -1;
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final NativeAdBase.NativeAdLoadConfigBuilder buildLoadAdConfig(NativeAdBase r2) {
        return new JV(this, r2);
    }

    @Override // com.facebook.ads.Ad
    public final void destroy() {
        String r4 = A0W(363, 19, 23);
        String r3 = A0W(5, 8, 76);
        AbstractC3399Jp.A05(A0W(553, 7, 7), r4, r3);
        if (C3369Ih.A1W(this.A0c) == false) goto L6;
        A11().A0A().AGk(this.A03);
    L6:
        if (A0q() == true) goto L8;
        this.A0c.A0E().A2t();
    L8:
        FO r1 = this.A0A;
        if (r1 == null) goto L12;
        r1.A0V(true);
        this.A0A = null;
        return;
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final void downloadMedia() {
        if (this.A0E.equals(JL.A05) == false) goto L5;
        this.A08 = AnonymousClass12.A04;
    L5:
        this.A0E = JL.A04;
        A0h(this.A0a, false);
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final String getAdBodyText() {
        return A0G(true).A0J();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final String getAdCallToAction() {
        return A0G(true).A0X();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final /* bridge */ /* synthetic */ NativeAdImageApi getAdChoicesIcon() {
        return A0M();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final String getAdChoicesImageUrl() {
        if (A0M() != null) goto L6;
        return null;
    L6:
        JP r3 = A0M();
        String[] r2 = A0m;
        String r1 = r2[0];
        String r4 = r2[2];
        if (r1.charAt(5) == r4.charAt(5)) goto L10;
        String[] r5 = A0m;
        r5[7] = "MRTmAh7YnfwjJHGdoro5GGF";
        r5[5] = "5NAjexdbITBZf7E7VHPXfXw";
        return r3.getUrl();
    L10:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final String getAdChoicesLinkUrl() {
        return A0F().A0K();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final String getAdChoicesText() {
        return A0F().A0L();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final /* bridge */ /* synthetic */ NativeAdImageApi getAdCoverImage() {
        return A13();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final String getAdHeadline() {
        return A0G(true).A0M();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final /* bridge */ /* synthetic */ NativeAdImageApi getAdIcon() {
        return A14();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final String getAdLinkDescription() {
        return A0G(true).A0N();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final String getAdSocialContext() {
        return A0G(true).A0R();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final /* bridge */ /* synthetic */ NativeAdRatingApi getAdStarRating() {
        return A0O();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final String getAdTranslation() {
        return A0G(true).A0U();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final String getAdUntrimmedBodyText() {
        return A0G(true).A0V();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final String getAdvertiserName() {
        return A0G(true).A0W();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final float getAspectRatio() {
        C3898bK r0 = this.A0a;
        if (r0 == null) goto L14;
        AnonymousClass14 r4 = r0.A0E();
        String[] r2 = A0m;
        if (r2[7].length() != r2[5].length()) goto L7;
        String[] r3 = A0m;
        r3[1] = "Gk0JtmCCXYpL8dPDyrRdSPBqQO7pSw2M";
        r3[3] = "hZFl2ZrFl9W40ZKmdwMt57qcTxbjzHrP";
        JP nativeAdImage = r4.A0F();
        if (nativeAdImage == null) goto L14;
        int r1 = nativeAdImage.getWidth();
        int r5 = nativeAdImage.getHeight();
        if (r5 > 0) goto L13;
        return 0.0f;
    L13:
        return r1 / r5;
    L7:
        throw new RuntimeException();
    L14:
        return 0.0f;
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final String getId() {
        if (isAdLoaded() == true) goto L6;
        return null;
    L6:
        String r3 = this.A0h;
        String[] r2 = A0m;
        String r1 = r2[4];
        String r0 = r2[6];
        if (r1.length() == r0.length()) goto L11;
        String[] r4 = A0m;
        r4[7] = "iawtn5ImZtHDfKUJHK1ePg9";
        r4[5] = "61vZsTsWUXSHOR043CjOsZn";
        return r3;
    L11:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.Ad
    public final String getPlacementId() {
        return this.A0g;
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final Drawable getPreloadedIconViewDrawable() {
        C3898bK adapter = this.A0a;
        if (adapter == null) goto L14;
        JP r0 = A0F().A0G();
        if (r0 == null) goto L16;
        Bitmap r5 = this.A0b.A0M(r0.getUrl());
        if (r5 == null) goto L17;
        C3780Yn r4 = A11();
        boolean r3 = A1d();
        String[] r2 = A0m;
        String r1 = r2[0];
        String r6 = r2[2];
        if (r1.charAt(5) == r6.charAt(5)) goto L13;
        String[] r7 = A0m;
        r7[4] = "5rXv1LFjMRKkpcU7";
        r7[6] = "SFgDKFOuseBk";
        return A05(r4, r5, r3, A1C());
    L13:
        throw new RuntimeException();
    L17:
        return null;
    L16:
        return null;
    L14:
        return null;
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final String getPromotedTranslation() {
        return A0G(true).A0Q();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final String getSponsoredTranslation() {
        return A0G(true).A0S();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final boolean hasCallToAction() {
        C3898bK r0 = this.A0a;
        if (r0 != null) goto L5;
    L8:
        return false;
    L5:
        if (r0.A0Q() == false) goto L8;
        return true;
    }

    @Override // com.facebook.ads.Ad
    public final boolean isAdInvalidated() {
        boolean r4 = true;
        FO r0 = this.A0A;
        if (r0 == null) goto L7;
        r4 = r0.A0W();
    L5:
        this.A0c.A0E().A4s(r4);
        return r4;
    L7:
        C3858ag r3 = this.A0B;
        String[] r2 = A0m;
        String r1 = r2[1];
        String r5 = r2[3];
        if (r1.charAt(16) == r5.charAt(16)) goto L13;
        String[] r6 = A0m;
        r6[7] = "v5uFzvuQ32LyebguaenlI2Y";
        r6[5] = "nsJGpwd0QPZOfVeZMyNRGWR";
        if (r3 == null) goto L5;
        r4 = r3.A0A();
        goto L5
    L13:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final boolean isAdLoaded() {
        C3898bK r0 = this.A0a;
        if (r0 != null) goto L5;
    L8:
        return false;
    L5:
        if (r0.A0R() == false) goto L8;
        return true;
    }

    @Override // com.facebook.ads.Ad
    public final void loadAd() {
        String r4 = A0W(382, 24, 98);
        String r3 = A0W(13, 8, 89);
        AbstractC3399Jp.A05(A0W(560, 6, 14), r4, r3);
        A1V(JL.A00(NativeAdBase.MediaCacheFlag.ALL), null, new C6i(false, -1, -1));
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final void loadAd(NativeAdBase.NativeLoadAdConfig r6) {
        String r4 = A0W(382, 24, 98);
        String r3 = A0W(21, 8, 126);
        AbstractC3399Jp.A05(A0W(560, 6, 14), r4, r3);
        ((JV) r6).A00();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final void onCtaBroadcast() {
        View r0 = this.A05;
        if (r0 == null) goto L6;
        r0.performClick();
        return;
    }

    @Override // com.facebook.ads.internal.context.Repairable
    public final void repair(Throwable r6) {
        View r1 = this.A04;
        if (r1 == null) goto L5;
        r1.post(new VD(this));
    L5:
        String r3 = A0W(164, 16, 64) + LW.A03(this.A0c, r6);
        A11().A0E().A2m(C3438Lf.A01(this.A00), AdError.INTERNAL_ERROR_CODE, r3);
        V1 r2 = this.A0G;
        if (r2 == null) goto L9;
        r2.ABR(new C3386Jb(AdError.INTERNAL_ERROR_CODE, r3));
        return;
    }

    @Override // com.facebook.ads.Ad
    public final void setExtraHints(ExtraHints r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        A0n(r2.getHints());
        this.A0T = r2.getMediationData();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final void setOnTouchListener(View.OnTouchListener r1) {
        this.A02 = r1;
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final void unregisterView() {
        C3560Px r2 = this.A0N;
        if (r2 == null) goto L9;
        ViewParent r1 = r2.getParent();
        if ((r1 instanceof ViewGroup) == false) goto L7;
        ((ViewGroup) r1).removeView(r2);
    L7:
        this.A0N = null;
    L9:
        if (this.A04 != null) goto L11;
        return;
    L11:
        if (this.A06 != null) goto L14;
        return;
    L14:
        if (A0q() == true) goto L18;
        C0S r4 = this.A0c.A0E();
        String[] r3 = A0m;
        String r5 = r3[4];
        String r0 = r3[6];
        if (r5.length() == r0.length()) goto L57;
        String[] r6 = A0m;
        r6[1] = "cYEHlIHF7Qe4IYNxEGisZavvdYqfT1NQ";
        r6[3] = "IvkWoeS5LcA5RnG3xI5yLmU1spuVl7qW";
        r4.unregisterView();
        goto L18
    L57:
        throw new RuntimeException();
    L18:
        C3780Yn r7 = this.A0c;
        String[] r8 = A0m;
        String r9 = r8[1];
        String r10 = r8[3];
        if (r9.charAt(16) == r10.charAt(16)) goto L52;
        String[] r11 = A0m;
        r11[0] = "MOnirYFFQGBOpDM1usFuy9dITQXNjsmg";
        r11[2] = "BENjy9ISBGpLCtRbprsy2gYEceZw0rIm";
        if (C3369Ih.A1W(r7) == false) goto L23;
    L22:
        A11().A0A().AGk(this.A03);
    L23:
        WeakHashMap<View, WeakReference<V2>> r12 = A0o;
        if (r12.containsKey(this.A04) == false) goto L55;
        if (r12.get(this.A04).get() != this) goto L55;
        View r13 = this.A04;
        boolean r14 = r13 instanceof ViewGroup;
        String[] r15 = A0m;
        String r16 = r15[4];
        String r17 = r15[6];
        if (r16.length() == r17.length()) goto L49;
        String[] r18 = A0m;
        r18[0] = "lVWmVGygxw0UbRbggHe19cSptvLLteak";
        r18[2] = "yD1YSLWVotW9RM3Ng5RpEu8J61bKeSm7";
        if (r14 == false) goto L34;
    L31:
        C3467Mi r19 = this.A0K;
        if (r19 == null) goto L34;
        ((ViewGroup) r13).removeView(r19);
        this.A0K = null;
    L34:
        C3898bK r20 = this.A0a;
        if (r20 == null) goto L38;
        r20.A0J();
    L38:
        if (Build.VERSION.SDK_INT >= 18) goto L40;
    L44:
        r12.remove(this.A04);
        A0Z();
        this.A04 = null;
        this.A06 = null;
        RE r21 = this.A0R;
        if (r21 == null) goto L47;
        r21.A0V();
        this.A0R = null;
    L47:
        A0c();
        this.A09 = null;
        return;
    L40:
        if (this.A0L == null) goto L44;
        if (C3369Ih.A11(this.A0c) == false) goto L44;
        this.A0L.A07();
        this.A04.getOverlay().remove(this.A0L);
        goto L44
    L49:
        if (r14 == false) goto L34;
    L55:
        throw new IllegalStateException(A0W(481, 38, 72));
    L52:
        if (C3369Ih.A1W(r7) == false) goto L23;
        goto L23
    }
}
