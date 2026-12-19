package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.Toast;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class SA extends RelativeLayout implements RC, QE {
    public static byte[] A0E;
    public static String[] A0F;
    public static final C3556Pt A0G = null;
    public static final O8 A0H = null;
    public static final C3498Nn A0I = null;
    public static final C3464Mf A0J = null;
    public static final C3459Ma A0K = null;
    public static final MW A0L = null;
    public static final MU A0M = null;
    public static final C3453Lu A0N = null;
    public int A00;
    public JA A01;
    public QJ A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public final Handler A07;
    public final Handler A08;
    public final View.OnTouchListener A09;
    public final C3780Yn A0A;
    public final C31418r<AbstractC31428s, C31408q> A0B;
    public final List<QN> A0C;
    public final R9 A0D;

    public static String A0F(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0E, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 103);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A0I() {
        byte[] r3 = {4, 87, 73, 71, 4, 88, 83, 88, 69, 80, 4, 91, 69, 88, 71, 76, 4, 88, 77, 81, 73, 38, 88, 85, 85, 72, 81, 87, 79, 92, 3, 68, 87, 3};
        if (A0F[6].length() != 24) goto L5;
        String[] r2 = A0F;
        r2[5] = "dnbQEbQJ0095hjHrUlDt4BBpkj0Wp";
        r2[7] = "GI";
        A0E = r3;
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A0F = new String[]{"bTF0mPynjITMPKd7AWnGFE0wjuUHqGk", "NLuteA0O4hImypGMVaagZ7KROvpQko", "vHIsSgA1dNPe0TxNLDw8T5r", "Tu3OEd7", "fTm", "FLX2LFKD3Z9kyRG7iyj3Ajj18EKg1", "ES7oyLysdjBWPeOJZDQ9P8Sn", "e8"};
        A0I();
        A0I = new C3498Nn();
        A0G = new C3556Pt();
        A0J = new C3464Mf();
        A0K = new C3459Ma();
        A0H = new O8();
        A0L = new MW();
        A0N = new C3453Lu();
        A0M = new MU();
    }

    public SA(C3780Yn r2) {
        super(r2);
        this.A0C = new ArrayList();
        this.A07 = new Handler();
        this.A08 = new Handler();
        this.A0B = new C31418r();
        this.A05 = true;
        this.A00 = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
        this.A09 = new QD(this);
        this.A0A = r2;
        if (A0S(r2) == false) goto L7;
        this.A0D = new TextureViewSurfaceTextureListenerC3405Jv(r2);
    L5:
        A0G();
        return;
    L7:
        this.A0D = new TextureViewSurfaceTextureListenerC3404Ju(r2);
        goto L5
    }

    public SA(C3780Yn r2, AttributeSet r3) {
        super(r2, r3);
        this.A0C = new ArrayList();
        this.A07 = new Handler();
        this.A08 = new Handler();
        this.A0B = new C31418r();
        this.A05 = true;
        this.A00 = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
        this.A09 = new QD(this);
        this.A0A = r2;
        if (A0S(r2) == false) goto L7;
        this.A0D = new TextureViewSurfaceTextureListenerC3405Jv(r2, r3);
    L5:
        A0G();
        return;
    L7:
        this.A0D = new TextureViewSurfaceTextureListenerC3404Ju(r2, r3);
        goto L5
    }

    public SA(C3780Yn r2, AttributeSet r3, int r4) {
        super(r2, r3, r4);
        this.A0C = new ArrayList();
        this.A07 = new Handler();
        this.A08 = new Handler();
        this.A0B = new C31418r();
        this.A05 = true;
        this.A00 = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
        this.A09 = new QD(this);
        this.A0A = r2;
        if (A0S(r2) == false) goto L7;
        this.A0D = new TextureViewSurfaceTextureListenerC3405Jv(r2, r3, r4);
    L5:
        A0G();
        return;
    L7:
        this.A0D = new TextureViewSurfaceTextureListenerC3404Ju(r2, r3, r4);
        goto L5
    }

    public static /* synthetic */ int A06(SA r0) {
        return r0.A00;
    }

    public static /* synthetic */ Handler A07(SA r0) {
        return r0.A07;
    }

    public static /* synthetic */ C3780Yn A08(SA r0) {
        return r0.A0A;
    }

    public static /* synthetic */ C31418r A09(SA r0) {
        return r0.A0B;
    }

    public static /* synthetic */ C3556Pt A0A() {
        return A0G;
    }

    public static /* synthetic */ O8 A0B() {
        return A0H;
    }

    public static /* synthetic */ C3498Nn A0C() {
        C3498Nn r3 = A0I;
        if (A0F[0].length() != 31) goto L5;
        A0F[6] = "XnBln0F0zo0j2g49JSScdoR2";
        return r3;
    L5:
        throw new RuntimeException();
    }

    public static /* synthetic */ C3464Mf A0D() {
        return A0J;
    }

    public static /* synthetic */ C3459Ma A0E() {
        return A0K;
    }

    private void A0G() {
        this.A06 = C3369Ih.A0o(this.A0A);
        this.A0A.A0E().A32();
        this.A0D.setRequestedVolume(1.0f);
        this.A0D.setVideoStateChangeListener(this);
        this.A02 = new QJ(this.A0A, this.A0D);
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(-1, -1);
        r1.addRule(13);
        addView(this.A02, r1);
        setOnTouchListener(this.A09);
    }

    private void A0H() {
        this.A07.postDelayed(new SE(this), this.A00);
    }

    private final void A0J() {
        Iterator<QN> r2 = this.A0C.iterator();
    L4:
        if (r2.hasNext() == false) goto L9;
        QN plugin = r2.next();
        if ((plugin instanceof QQ) == false) goto L8;
        A0Q((QQ) plugin);
    L8:
        plugin.A9R(this);
        goto L4
    }

    private void A0K(int r7) {
        if (C3369Ih.A0s(this.A0A) == false) goto L6;
        Toast.makeText(this.A0A, new StringBuilder().append(A0F(21, 13, 124)).append(r7 / 1000.0f).append(A0F(0, 21, 125)).toString(), 1).show();
        return;
    }

    private void A0L(J9 r3) {
        JA r1 = this.A01;
        if (r1 != null) goto L5;
        return;
    L5:
        r1.A04(r3, null);
    }

    public static /* synthetic */ void A0M(SA r0) {
        r0.A0H();
    }

    public static /* synthetic */ void A0N(SA r0, int r1) {
        r0.A0K(r1);
    }

    public static /* synthetic */ void A0O(SA r0, J9 r1) {
        r0.A0L(r1);
    }

    private void A0P(QN r2) {
        if ((r2 instanceof QQ) == false) goto L5;
        A0R((QQ) r2);
    L5:
        r2.AGl(this);
    }

    private void A0Q(QQ r2) {
        if (r2.getParent() == null) goto L5;
        return;
    L5:
        if ((r2 instanceof C7R) == false) goto L8;
        this.A02.A00(r2);
        return;
    L8:
        addView(r2);
    }

    private void A0R(QQ r2) {
        if ((r2 instanceof C7R) == false) goto L6;
        this.A02.A01(r2);
        return;
    L6:
        AbstractC3447Lo.A0J(r2);
    }

    private boolean A0S(C3780Yn r2) {
        return C3369Ih.A2S(r2, C3585Qw.A03());
    }

    public static /* synthetic */ boolean A0T(SA r0) {
        return r0.A03;
    }

    public static /* synthetic */ boolean A0U(SA r0, boolean r1) {
        r0.A03 = r1;
        return r1;
    }

    public final void A0V() {
        this.A0D.setVideoStateChangeListener(null);
        this.A0D.destroy();
    }

    public final void A0W() {
        if (A0i() == false) goto L5;
        return;
    L5:
        this.A0D.A8Q();
    }

    public final void A0X() {
        Iterator<QN> r4 = this.A0C.iterator();
    L3:
        boolean r3 = r4.hasNext();
        if (A0F[0].length() != 31) goto L6;
        A0F[0] = "GYUlZXdJo7nruMh2UHaMalRUd7rYm0D";
        if (r3 == false) goto L10;
        A0P(r4.next());
        goto L3
    L10:
        this.A0C.clear();
        String[] r2 = A0F;
        String r1 = r2[4];
        String r0 = r2[3];
        if (r1.length() == r0.length()) goto L14;
        String[] r5 = A0F;
        r5[4] = "dBG";
        r5[3] = "pEPub8w";
        return;
    L14:
        return;
    L6:
        throw new RuntimeException();
    }

    public final void A0Y(int r3) {
        this.A07.removeCallbacksAndMessages(null);
        this.A0D.seekTo(r3);
    }

    public final void A0Z(int r2) {
        this.A0D.AGZ(r2);
    }

    public final void A0a(QH r6) {
        SB r4 = new SB(this);
        if (this.A06 == false) goto L7;
        ExecutorC3441Li.A00(r4);
    L5:
        this.A0D.AGN(r6.A02());
        return;
    L7:
        Handler r3 = this.A08;
        if (A0F[6].length() != 24) goto L10;
        A0F[6] = "kK0l9LoMdPIpLA2D0gOeof4W";
        r3.post(r4);
        goto L5
    L10:
        throw new RuntimeException();
    }

    public final void A0b(QM r3, int r4) {
        if (this.A03 == true) goto L5;
    L7:
        this.A0D.AGS(r3, r4);
        return;
    L5:
        if (this.A0D.getState() != RB.A06) goto L7;
        this.A03 = false;
        goto L7
    }

    public final void A0c(QN r2) {
        this.A0C.add(r2);
    }

    public final void A0d(QN r2) {
        this.A0C.remove(r2);
        A0P(r2);
    }

    public final void A0e(boolean r2, int r3) {
        if (A0i() == false) goto L5;
        return;
    L5:
        this.A0D.ADu(r2, r3);
    }

    public final void A0f(boolean r1, boolean r2, int r3) {
        this.A05 = r2;
        A0e(r1, r3);
    }

    public final boolean A0g() {
        return this.A0D.A8b();
    }

    public final boolean A0h() {
        if (getVolume() != 0.0f) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A0i() {
        if (getState() != RB.A05) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A0j() {
        if (A0i() == true) goto L5;
    L8:
        return false;
    L5:
        if (this.A0D.A9B() == false) goto L8;
        return true;
    }

    public final boolean A0k() {
        if (getState() != RB.A0A) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A0l() {
        return this.A06;
    }

    @Override // com.facebook.ads.redexgen.X.QE
    public final boolean A92() {
        return A0S(this.A0A);
    }

    @Override // com.facebook.ads.redexgen.X.QE
    public final boolean A95() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.X.RC
    public final void ABa(final long r10, final long r12, final long r14, final float r16) {
        if (C3369Ih.A1X(this.A0A) == true) goto L5;
        return;
    L5:
        this.A0B.A02(new C9F(r10, r12, r14, r16));
    }

    @Override // com.facebook.ads.redexgen.X.RC
    public final void ACD() {
        A0e(true, 4);
    }

    @Override // com.facebook.ads.redexgen.X.RC
    public final void ACE() {
        A0b(QM.A04, 6);
    }

    @Override // com.facebook.ads.redexgen.X.RC
    public final void AD3(int r3, int r4) {
        SC r1 = new SC(this, r3, r4);
        if (this.A06 == false) goto L7;
        ExecutorC3441Li.A00(r1);
    L5:
        A0H();
        return;
    L7:
        this.A08.post(r1);
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.RC
    public final void ADh(RB r4) {
        int r2 = getCurrentPositionInMillis();
        int currentPositionMS = getDuration();
        SD r1 = new SD(this, r4, r2, currentPositionMS);
        if (this.A06 == false) goto L6;
        ExecutorC3441Li.A00(r1);
        return;
    L6:
        this.A08.post(r1);
    }

    @Override // com.facebook.ads.redexgen.X.QE
    public int getCurrentPositionInMillis() {
        return this.A0D.getCurrentPosition();
    }

    public int getDuration() {
        return this.A0D.getDuration();
    }

    public C31418r<AbstractC31428s, C31408q> getEventBus() {
        return this.A0B;
    }

    @Override // com.facebook.ads.redexgen.X.QE
    public long getInitialBufferTime() {
        return this.A0D.getInitialBufferTime();
    }

    public RB getState() {
        return this.A0D.getState();
    }

    public Handler getStateHandler() {
        return this.A08;
    }

    public TextureView getTextureView() {
        return (TextureView) this.A0D;
    }

    public int getVideoHeight() {
        return this.A0D.getVideoHeight();
    }

    public View getVideoImplView() {
        return this.A0D.getView();
    }

    public int getVideoProgressReportIntervalMs() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.QE
    public QM getVideoStartReason() {
        return this.A0D.getStartReason();
    }

    public View getVideoView() {
        return this.A02;
    }

    public int getVideoWidth() {
        return this.A0D.getVideoWidth();
    }

    @Override // com.facebook.ads.redexgen.X.QE
    public float getVolume() {
        return this.A0D.getVolume();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        this.A0B.A02(A0M);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.A0B.A02(A0N);
        super.onDetachedFromWindow();
    }

    public void setControlsAnchorView(View r2) {
        R9 r0 = this.A0D;
        if (r0 == null) goto L6;
        r0.setControlsAnchorView(r2);
        return;
    }

    public void setFunnelLoggingHandler(JA r1) {
        this.A01 = r1;
    }

    public void setIsFullScreen(boolean r2) {
        this.A04 = r2;
        this.A0D.setFullScreen(r2);
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams r1) {
        super.setLayoutParams(r1);
    }

    public void setVideoMPD(String r2) {
        this.A0D.setVideoMPD(r2);
    }

    public void setVideoProgressReportIntervalMs(int r1) {
        this.A00 = r1;
    }

    public void setVideoURI(Uri r2) {
        if (r2 != null) goto L6;
        A0X();
    L4:
        this.A03 = false;
        return;
    L6:
        A0J();
        this.A0D.setup(r2);
        goto L4
    }

    public void setVideoURI(String r2) {
        this.A0A.A0E().A39(r2);
        if (r2 == null) goto L7;
        Uri r0 = AbstractC3431Ky.A00(r2);
    L5:
        setVideoURI(r0);
        return;
    L7:
        r0 = null;
        goto L5
    }

    public void setVolume(float r5) {
        if (r5 != 1.0f) goto L9;
        A0L(J9.A0f);
        this.A0A.A0E().A3D();
    L5:
        this.A0D.setRequestedVolume(r5);
        C31418r<AbstractC31428s, C31408q> r3 = getEventBus();
        if (A0F[2].length() == 19) goto L11;
        A0F[2] = "etD2zaPMct9y2wbR2YehsJmmTem";
        r3.A02(A0L);
        return;
    L11:
        throw new RuntimeException();
    L9:
        A0L(J9.A0e);
        this.A0A.A0E().A3C();
        goto L5
    }
}
