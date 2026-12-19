package com.facebook.ads.redexgen.X;

import android.app.Activity;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.MediaController;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Jv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class TextureViewSurfaceTextureListenerC3405Jv extends TextureView implements TextureView.SurfaceTextureListener, InterfaceC3582Qt, R9, InterfaceC3584Qv {
    public static byte[] A0O;
    public static String[] A0P;
    public static final String A0Q = null;
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public long A05;
    public Uri A06;
    public Surface A07;
    public View A08;
    public MediaController A09;
    public C3780Yn A0A;
    public QM A0B;
    public C3585Qw A0C;
    public RB A0D;
    public RB A0E;
    public RC A0F;
    public String A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;

    public static String A03(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0O, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 68);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A07() {
        A0O = new byte[]{86, 126, 126, 118, 125, 116, 49, 112, 125, 102, 112, 104, 98, 49, 101, 121, 99, 126, 102, 49, 112, 127, 49, 116, 105, 114, 116, 97, 101, 120, 126, 127, 49, 102, 120, 101, 121, 49, 98, 116, 101, 83, 112, 114, 122, 118, 99, 126, 100, 127, 117, 85, 99, 112, 102, 112, 115, 125, 116, 49, 126, 127, 49, 95, 126, 100, 118, 112, 101, 49, 112, 115, 126, 103, 116, Utf8.REPLACEMENT_BYTE, 49, 98, 126, 49, 102, 116, 49, 98, 120, 125, 116, 127, 101, 125, 104, 49, 120, 118, 127, 126, 99, 116, 49, 120, 101, Utf8.REPLACEMENT_BYTE, 76, 100, 100, 108, 103, 110, 43, 106, 103, 124, 106, 114, 120, 43, 127, 99, 121, 100, 124, 43, 106, 101, 43, 110, 115, 104, 110, 123, 127, 98, 100, 101, 43, 124, 98, 127, 99, 43, 120, 110, 127, 77, 100, 121, 110, 108, 121, 100, 126, 101, 111, 43, 100, 101, 43, 69, 100, 126, 108, 106, 127, 43, 106, 105, 100, 125, 110, 37, 43, 120, 100, 43, 124, 110, 43, 120, 98, 103, 110, 101, 127, 103, 114, 43, 98, 108, 101, 100, 121, 110, 43, 98, 127, 37, 33, 30, 19, 18, 24, 87, 4, 3, 22, 3, 18, 87, 20, 31, 22, 25, 16, 18, 19, 87, 3, 24, 87, 95, 93, 86, 93, 74, 81, 91};
        String[] r2 = A0P;
        String r1 = r2[4];
        String r3 = r2[6];
        if (r1.charAt(4) == r3.charAt(4)) goto L7;
        String[] r4 = A0P;
        r4[3] = "4Rjqxy3w03hT2rk3wOaPN94qCv";
        r4[0] = "J56YrdEaTg6GnpCj3tljjm9xxp";
        return;
    L7:
        throw new RuntimeException();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 12 out of bounds for length 12
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture r11) {
        if (C3369Ih.A1X(this.A0A) == true) goto L6;
        return;
    L6:
        if (this.A0D != RB.A08) goto L9;
        return;
    L9:
        if (this.A0L == true) goto L11;
        this.A0L = true;
        this.A0A.A0E().AFY();
    L11:
        long r3 = getCurrentPosition();
        long r5 = getCurrentPosition();
        long r7 = System.currentTimeMillis();
        float r9 = getVolume();
        RC r2 = this.A0F;
        if (r2 == null) goto L15;
        r2.ABa(r3, r5, r7, r9);
        return;
    }

    static {
        A0P = new String[]{"5i34yksohRV8hSvEB2dTOBGqhO", "V2RNkeamXobpzSRVkM4sjlG", "1HR", "8SLqGCa2wxiVkGjIaPVK9LXerY", "SSmTkZgpl4jZsKBndOsNgmbhAq5FKejN", "hgMiihLf1lx1lIiVFZ8jC", "euSTtDnbG06q2RqThlQcyR1Es6oMHQDw", "iHXqYQoKvaPWKvo"};
        A07();
        A0Q = TextureViewSurfaceTextureListenerC3405Jv.class.getSimpleName();
    }

    public TextureViewSurfaceTextureListenerC3405Jv(C3780Yn r3) {
        super(r3);
        this.A0D = RB.A04;
        this.A0E = RB.A04;
        this.A0M = false;
        this.A0N = false;
        this.A0J = false;
        this.A03 = 0;
        this.A02 = 0;
        this.A00 = 1.0f;
        this.A01 = -1;
        this.A0I = false;
        this.A0H = false;
        this.A0B = QM.A03;
        this.A0K = false;
        this.A0L = false;
        this.A0A = r3;
    }

    public TextureViewSurfaceTextureListenerC3405Jv(C3780Yn r3, AttributeSet r4) {
        super(r3, r4);
        this.A0D = RB.A04;
        this.A0E = RB.A04;
        this.A0M = false;
        this.A0N = false;
        this.A0J = false;
        this.A03 = 0;
        this.A02 = 0;
        this.A00 = 1.0f;
        this.A01 = -1;
        this.A0I = false;
        this.A0H = false;
        this.A0B = QM.A03;
        this.A0K = false;
        this.A0L = false;
        this.A0A = r3;
    }

    public TextureViewSurfaceTextureListenerC3405Jv(C3780Yn r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.A0D = RB.A04;
        this.A0E = RB.A04;
        this.A0M = false;
        this.A0N = false;
        this.A0J = false;
        this.A03 = 0;
        this.A02 = 0;
        this.A00 = 1.0f;
        this.A01 = -1;
        this.A0I = false;
        this.A0H = false;
        this.A0B = QM.A03;
        this.A0K = false;
        this.A0L = false;
        this.A0A = r3;
    }

    public static /* synthetic */ MediaController A00(TextureViewSurfaceTextureListenerC3405Jv r0) {
        return r0.A09;
    }

    public static /* synthetic */ C3585Qw A01(TextureViewSurfaceTextureListenerC3405Jv r0) {
        return r0.A0C;
    }

    public static /* synthetic */ RC A02(TextureViewSurfaceTextureListenerC3405Jv r0) {
        return r0.A0F;
    }

    private void A04() {
        C3585Qw r0 = new C3585Qw(this.A0A);
        this.A0C = r0;
        r0.A0H(this);
        this.A0C.A0G(this);
        this.A0C.A0I(false);
        if (this.A0J == true) goto L5;
    L16:
        String r4 = this.A0G;
        String[] r2 = A0P;
        String r1 = r2[4];
        String r3 = r2[6];
        if (r1.charAt(4) == r3.charAt(4)) goto L29;
        A0P[1] = "7OzxCvlMe7OewOex";
        if (r4 != null) goto L21;
    L24:
        this.A0C.A0F(this.A0A.A01(), this.A06);
    L25:
        setVideoState(RB.A08);
        if (isAvailable() == false) goto L33;
        onSurfaceTextureAvailable(getSurfaceTexture(), 0, 0);
        return;
    L33:
        return;
    L21:
        if (r4.length() == 0) goto L24;
        if (this.A0K == false) goto L25;
    L29:
        String[] r5 = A0P;
        r5[4] = "NXAVCVHzJxAz58YH1UEgH4PHy83Kp8aQ";
        r5[6] = "f1ODdwAOeVqSGvJpvEMDUKedn4FgojKu";
        if (r4 == null) goto L24;
    L5:
        if (this.A0I == true) goto L16;
        Activity r6 = this.A0A.A0D();
        if (A0P[5].length() != 21) goto L9;
        String[] r7 = A0P;
        r7[4] = "kOzpobq3cn2ENPvO1dz11rE9gYrdsM2t";
        r7[6] = "XeC6T5eSgweGxN3AGx0qK1AhpVQau6BW";
        if (r6 == null) goto L32;
        MediaController r8 = new MediaController(r6);
        this.A09 = r8;
        View r9 = this.A08;
        if (r9 != null) goto L15;
        r9 = this;
    L15:
        r8.setAnchorView(r9);
        this.A09.setMediaPlayer(new R2(this));
        this.A09.setEnabled(true);
        goto L16
    L32:
        this.A09 = null;
        goto L16
    L9:
        throw new RuntimeException();
    }

    private void A05() {
        C3585Qw r0 = this.A0C;
        if (r0 != null) goto L5;
        return;
    L5:
        C3583Qu r3 = r0.A08();
        String[] r2 = A0P;
        String r1 = r2[3];
        String r4 = r2[0];
        if (r1.length() != r4.length()) goto L8;
        String[] r5 = A0P;
        r5[3] = "yniwio37QFCiL85s5GWvJngxgc";
        r5[0] = "95HbvmBBNGyB2bovEph22CE4vZ";
        if (r3 == null) goto L13;
        A08(r3.A01, r3.A00);
        return;
    L13:
        return;
    L8:
        throw new RuntimeException();
    }

    private void A06() {
        Surface r0 = this.A07;
        if (r0 == null) goto L5;
        r0.release();
        this.A07 = null;
    L5:
        C3585Qw r1 = this.A0C;
        if (r1 == null) goto L12;
        r1.A09();
        if (A0P[5].length() != 21) goto L10;
        String[] r2 = A0P;
        r2[3] = "he0jjWxzFB8qDestWT3k7cDZmQ";
        r2[0] = "YQusGxI3ZRGEiRLtvLIlZ3cCdg";
        this.A0C = null;
        goto L12
    L10:
        throw new RuntimeException();
    L12:
        this.A09 = null;
        this.A0N = false;
        setVideoState(RB.A04);
    }

    private void A08(int r2, int r3) {
        if (r2 == this.A03) goto L5;
    L6:
        this.A03 = r2;
        this.A02 = r3;
        if (r2 == 0) goto L12;
        if (r3 == 0) goto L13;
        requestLayout();
        return;
    L13:
        return;
    L12:
        return;
    L5:
        if (r3 != this.A02) goto L6;
    }

    public static boolean A09() {
        return C3585Qw.A03();
    }

    public final /* synthetic */ void A0A() {
        Activity activity = this.A0A.A0D();
        if (activity != null) goto L5;
    L7:
        A8Q();
        if (A0P[1].length() == 30) goto L12;
        String[] r2 = A0P;
        r2[3] = "ibP83lPIHp18E6DzSXuO582r7E";
        r2[0] = "bqS8XhAkEDMP7WptTe4caNAUJi";
        return;
    L12:
        throw new RuntimeException();
    L5:
        if (activity.isInMultiWindowMode() == false) goto L7;
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public final void A8Q() {
        if (this.A0H == true) goto L6;
        ADu(false, 3);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public final boolean A8b() {
        C3585Qw r0 = this.A0C;
        if (r0 != null) goto L5;
    L8:
        return false;
    L5:
        if (r0.A0K() == false) goto L8;
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public final boolean A8c() {
        return this.A0N;
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public final boolean A9B() {
        return this.A0M;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3582Qt
    public final void ACe(String r7, Exception r8) {
        this.A0A.A0E().AAR(r7);
        this.A0A.A0E().A37(1);
        setVideoState(RB.A03);
        AnonymousClass89 r5 = this.A0A.A07();
        int r4 = C8A.A1N;
        C8B r3 = new C8B(r8);
        r5.A9a(A03(219, 7, 124), r4, r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3582Qt
    public final void ACf(boolean r8, int r9) {
        if (this.A0C != null) goto L5;
        return;
    L5:
        switch(r9) {
            case 1: goto L39;
            case 2: goto L32;
            case 3: goto L15;
            case 4: goto L7;
            default: goto L6;
        };
    L6:
        return;
    L7:
        if (r8 == false) goto L9;
        setVideoState(RB.A06);
    L9:
        C3585Qw r0 = this.A0C;
        if (r0 == null) goto L14;
        r0.A0I(false);
        if (r8 == true) goto L14;
        this.A0C.A0A();
    L14:
        this.A0N = false;
        return;
    L15:
        A05();
        this.A04 = System.currentTimeMillis();
        setRequestedVolume(this.A00);
        long r5 = this.A05;
        if (r5 <= 0) goto L21;
        if (r5 >= this.A0C.A07()) goto L21;
        this.A0C.A0D(this.A05);
        this.A05 = 0;
    L21:
        if (this.A0C.A06() == 0) goto L26;
        if (r8 == true) goto L26;
        if (this.A0N == false) goto L26;
        setVideoState(RB.A05);
        return;
    L26:
        if (r8 == false) goto L28;
        return;
    L28:
        if (this.A0D == RB.A06) goto L45;
        setVideoState(RB.A07);
        if (this.A0E != RB.A0A) goto L46;
        AGS(this.A0B, 8);
        this.A0E = RB.A04;
        return;
    L46:
        return;
    L45:
        return;
    L32:
        A05();
        if (this.A01 < 0) goto L48;
        int r4 = this.A01;
        this.A01 = -1;
        RC r3 = this.A0F;
        String[] r2 = A0P;
        String r1 = r2[2];
        String r6 = r2[7];
        int r7 = r1.length();
        int seekFrom = r6.length();
        if (r7 == seekFrom) goto L41;
        A0P[1] = "rrPXv2FoHSgfFGcrQjG2fRVM";
        if (r3 == null) goto L49;
        int seekFrom2 = getCurrentPosition();
        r3.AD3(r4, seekFrom2);
        return;
    L49:
        return;
    L41:
        throw new RuntimeException();
    L48:
        return;
    L39:
        setVideoState(RB.A04);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3584Qv
    public final void ADf(int r1, int r2, int r3, float r4) {
        A08(r1, r2);
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public final void ADu(boolean r3, int r4) {
        this.A0A.A0E().A33(r4);
        this.A0E = RB.A05;
        this.A0M = r3;
        C3585Qw r1 = this.A0C;
        if (r1 == null) goto L6;
        r1.A0I(false);
        return;
    L6:
        setVideoState(RB.A04);
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public final void AGN(int r3) {
        this.A0A.A0E().AAS(r3);
        setVideoState(RB.A09);
        AGZ(5);
        this.A05 = 0;
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public final void AGS(QM r3, int r4) {
        this.A0A.A0E().A3E(r4);
        this.A0M = false;
        this.A0E = RB.A0A;
        this.A0B = r3;
        if (this.A0C != null) goto L7;
        setup(this.A06);
        return;
    L7:
        if (this.A0D != RB.A07) goto L9;
    L12:
        this.A0C.A0I(true);
        setVideoState(RB.A0A);
        return;
    L9:
        if (this.A0D == RB.A05) goto L12;
        if (this.A0D == RB.A06) goto L12;
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public final void AGZ(int r2) {
        this.A0A.A0E().A3G(r2);
        this.A0E = RB.A04;
        C3585Qw r0 = this.A0C;
        if (r0 == null) goto L5;
        r0.A0B();
        this.A0C.A09();
        this.A0C = null;
    L5:
        setVideoState(RB.A04);
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public final void destroy() {
        A06();
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public int getCurrentPosition() {
        C3585Qw r0 = this.A0C;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return (int) r0.A06();
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public int getDuration() {
        C3585Qw r0 = this.A0C;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return (int) r0.A07();
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public long getInitialBufferTime() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public QM getStartReason() {
        return this.A0B;
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public RB getState() {
        return this.A0D;
    }

    public RB getTargetState() {
        return this.A0E;
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public int getVideoHeight() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public int getVideoWidth() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public View getView() {
        return this;
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public float getVolume() {
        return this.A00;
    }

    @Override // android.view.TextureView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (C3369Ih.A2D(getContext()) == true) goto L5;
        return;
    L5:
        if (isHardwareAccelerated() == true) goto L9;
        setVideoState(RB.A03);
        AGZ(8);
        return;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture r3, int r4, int r5) {
        Surface r0 = this.A07;
        if (r0 == null) goto L5;
        r0.release();
    L5:
        Surface r1 = new Surface(r3);
        this.A07 = r1;
        C3585Qw r2 = this.A0C;
        if (r2 != null) goto L8;
        return;
    L8:
        r2.A0E(r1);
        if (this.A0D == RB.A05) goto L11;
        return;
    L11:
        if (this.A0M == true) goto L15;
        AGS(this.A0B, 7);
        return;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture r5) {
        Surface r0 = this.A07;
        if (r0 == null) goto L8;
        r0.release();
        this.A07 = null;
        C3585Qw r1 = this.A0C;
        if (r1 == null) goto L8;
        r1.A0E(null);
    L8:
        if (this.A0D != RB.A05) goto L10;
        return true;
    L10:
        if (A0P[5].length() != 21) goto L12;
        A0P[5] = "TScQzo9LVHiM3saFvXTgi";
        ADu(false, 5);
        return true;
    L12:
        throw new RuntimeException();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture r1, int r2, int r3) {
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean r5) {
        super.onWindowFocusChanged(r5);
        if (this.A0C != null) goto L5;
        return;
    L5:
        MediaController r0 = this.A09;
        if (r0 != null) goto L8;
    L10:
        if (r5 == true) goto L23;
        if (this.A0D != RB.A05) goto L14;
        return;
    L14:
        if (this.A0A.A0F().A01() == true) goto L18;
        if (C3369Ih.A1c(this.A0A) == true) goto L18;
    L21:
        A8Q();
        return;
    L18:
        if (Build.VERSION.SDK_INT < 24) goto L21;
        new Handler(Looper.getMainLooper()).postDelayed(new R1(this), 1000);
        return;
    L23:
        if (this.A0D == RB.A05) goto L25;
        return;
    L25:
        if (this.A0M == true) goto L30;
        AGS(this.A0B, 9);
        return;
    L30:
        return;
    L8:
        if (r0.isShowing() == false) goto L10;
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public final void seekTo(int r6) {
        if (this.A0C == null) goto L6;
        this.A01 = getCurrentPosition();
        this.A0C.A0D(r6);
        return;
    L6:
        long r3 = r6;
        String[] r2 = A0P;
        if (r2[2].length() == r2[7].length()) goto L10;
        A0P[5] = "kfjJwAtkK1UY2s6fcoM3d";
        this.A05 = r3;
        return;
    L10:
        throw new RuntimeException();
    }

    @Override // android.view.TextureView, android.view.View
    public void setBackgroundDrawable(Drawable r5) {
        if (Build.VERSION.SDK_INT >= 24) goto L6;
        super.setBackgroundDrawable(r5);
        return;
    L6:
        boolean r3 = AdInternalSettings.isDebugBuild();
        if (A0P[5].length() != 21) goto L9;
        A0P[1] = "HF5JdwiOlRNKOfaOH";
        if (r3 == false) goto L13;
        Log.w(A0Q, A03(0, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, 85));
        return;
    L13:
        return;
    L9:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public void setBackgroundPlaybackEnabled(boolean r1) {
        this.A0H = r1;
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public void setControlsAnchorView(View r2) {
        this.A08 = r2;
        r2.setOnTouchListener(new R4(this));
    }

    @Override // android.view.TextureView, android.view.View
    public void setForeground(Drawable r6) {
        if (Build.VERSION.SDK_INT >= 24) goto L7;
        super.setForeground(r6);
        return;
    L7:
        if (AdInternalSettings.isDebugBuild() == false) goto L13;
        String r3 = A0Q;
        String[] r2 = A0P;
        String r1 = r2[3];
        String r0 = r2[0];
        if (r1.length() != r0.length()) goto L11;
        String[] r4 = A0P;
        r4[4] = "adR4uJi1AjYNmamYU7fKdN8LPQzpuqJY";
        r4[6] = "LCKmfGi2Ka9VnYBnqFwdGZK0MZJmec2m";
        Log.w(r3, A03(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, 94, 79));
        return;
    L11:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public void setFullScreen(boolean r2) {
        this.A0J = r2;
        if (r2 == true) goto L5;
        return;
    L5:
        if (this.A0I == true) goto L9;
        setOnTouchListener(new R3(this));
        return;
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public void setRequestedVolume(float r3) {
        this.A00 = r3;
        if (this.A0C != null) goto L5;
        return;
    L5:
        if (this.A0D != RB.A08) goto L7;
        return;
    L7:
        if (this.A0D == RB.A04) goto L12;
        this.A0C.A0C(r3);
        return;
    }

    public void setTestMode(boolean r1) {
        this.A0K = r1;
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public void setVideoMPD(String r1) {
        this.A0G = r1;
    }

    private void setVideoState(RB r5) {
        if (r5 != this.A0D) goto L5;
        return;
    L5:
        if (this.A0A.A04().A8z() == false) goto L7;
        String r0 = A03(196, 23, 51) + r5;
    L7:
        this.A0D = r5;
        if (r5 != RB.A0A) goto L10;
        this.A0N = true;
    L10:
        RC r1 = this.A0F;
        if (r1 == null) goto L15;
        r1.ADh(r5);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public void setVideoStateChangeListener(RC r1) {
        this.A0F = r1;
    }

    @Override // com.facebook.ads.redexgen.X.R9
    public void setup(Uri r2) {
        this.A0A.A0E().A36();
        if (this.A0C == null) goto L5;
        A06();
    L5:
        this.A06 = r2;
        setSurfaceTextureListener(this);
        A04();
    }
}
