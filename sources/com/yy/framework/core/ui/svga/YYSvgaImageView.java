package com.yy.framework.core.ui.svga;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Looper;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.l;
import com.yy.base.memoryrecycle.views.p;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.r;
import java.lang.ref.WeakReference;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class YYSvgaImageView extends SVGAImageView implements com.yy.base.memoryrecycle.views.g, com.yy.base.memoryrecycle.views.g.a {
    private static a G;
    private boolean A;
    private WeakReference<Animator.AnimatorListener> B;
    private p C;
    private String D;
    private String E;
    private String F;
    private boolean s;
    private boolean t;
    private long u;
    private long v;
    private long w;
    private boolean x;
    private boolean y;
    private boolean z;

    public interface a {
        void a(YYSvgaImageView r1);

        int b(YYSvgaImageView r1);

        boolean c(YYSvgaImageView r1);

        int d(YYSvgaImageView r1, Animator r2, boolean r3);

        void e(YYSvgaImageView r1);

        void f(YYSvgaImageView r1);

        void g(YYSvgaImageView r1);
    }

    public YYSvgaImageView(@Nullable Context r3) {
        super(r3);
        this.u = -1;
        this.v = -1;
        this.w = -1;
        this.C = new p("YYSvgaImageView");
        this.D = "";
        this.E = "";
        this.F = "";
        addListener(this);
    }

    public YYSvgaImageView(@Nullable Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
        this.u = -1;
        this.v = -1;
        this.w = -1;
        this.C = new p("YYSvgaImageView");
        this.D = "";
        this.E = "";
        this.F = "";
        addListener(this);
    }

    public YYSvgaImageView(@Nullable Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.u = -1;
        this.v = -1;
        this.w = -1;
        this.C = new p("YYSvgaImageView");
        this.D = "";
        this.E = "";
        this.F = "";
        addListener(this);
    }

    private void K(Animator r2) {
        L(r2, false);
    }

    private void L(Animator r10, boolean r11) {
        if (G != null) goto L5;
        return;
    L5:
        if (m() == true) goto L7;
        return;
    L7:
        if (N() == true) goto L10;
        return;
    L10:
        if (this.A == true) goto L12;
        this.A = true;
        int r12 = G.d(this, r10, r11);
        if (r12 == 2) goto L18;
        if (r12 != 3) goto L37;
        if (com.yy.base.g.f == false) goto L35;
        m.l("AniManager_YYSvgaImageView_Opt", "auto stopSvga:%s!", new Object[]{this});
    L35:
        U();
        G.a(this);
    L46:
        this.A = false;
        return;
    L37:
        if (r12 == 4) goto L39;
        G.g(this);
        if (com.yy.base.g.f == false) goto L46;
        m.d("AniManager_YYSvgaImageView_Opt", "not auto stopSvga:%s!", new Object[]{this});
        goto L46
    L39:
        if (com.yy.base.g.f == false) goto L41;
        m.l("AniManager_YYSvgaImageView_Opt", "auto step_to_first:%s!", new Object[]{this});
    L41:
        T(0, false);
    L42:
        G.f(this);
        goto L46
    L18:
        if (this.u > 0) goto L20;
        this.u = SystemClock.elapsedRealtime();
    L20:
        this.w = 0;
        this.v = 0;
        if (r10 == null) goto L28;
        this.v = r10.getDuration();
        if (getLoops() <= 0) goto L28;
        long r13 = this.v;
        if (r13 <= 0) goto L28;
        this.w = r13 + (((long) (getLoops() - 1)) * this.v);
    L28:
        if (com.yy.base.g.f == false) goto L30;
        m.l("AniManager_YYSvgaImageView_Opt", "auto pauseSvga:%s, loopCount:%d, duration:%d", new Object[]{this, Integer.valueOf(getLoops()), Integer.valueOf((int) this.v)});
    L30:
        R();
        setTag(R.id.yy_svga_auto_recycle_id, Boolean.TRUE);
        goto L42
    L12:
        if (com.yy.base.g.f == false) goto L48;
        m.d("AniManager_YYSvgaImageView_Opt", "not auto pauseSvga by isPauseOrStoping", new Object[]{this});
        return;
    }

    private void M(Animator r13) {
        boolean r4 = false;
        if (O() == false) goto L10;
        Object[] r14 = new Object[4];
        r14[0] = this;
        r14[1] = Boolean.valueOf(m());
        if (getVisibility() != 0) goto L7;
        r4 = true;
    L7:
        r14[2] = Boolean.valueOf(r4);
        r14[3] = Boolean.valueOf(this.z);
        m.l("AniManager_YYSvgaImageView_Opt", "not resumeSvga:%s, isAnimating:%b,visible:%b, isStarted:%b by closeRecovery!", r14);
        return;
    L10:
        if (m() == true) goto L70;
        if (getVisibility() != 0) goto L70;
        if (this.z == false) goto L70;
        a r15 = G;
        if (r15 == null) goto L70;
        if (r15.c(this) == true) goto L21;
        Object r0 = getTag(R.id.yy_svga_auto_recycle_id);
        if ((r0 instanceof Boolean) == true) goto L28;
        return;
    L28:
        if (((Boolean) r0).booleanValue() == true) goto L30;
        return;
    L30:
        if (P() == true) goto L32;
        setTag(R.id.yy_svga_auto_recycle_id, Boolean.FALSE);
        long r6 = SystemClock.elapsedRealtime() - this.u;
        long r8 = this.w;
        if (r8 <= 0) goto L44;
        if (r6 <= r8) goto L44;
        if (com.yy.base.g.f == false) goto L42;
        m.l("AniManager_YYSvgaImageView_Opt", "not resumeAni:%s, by timeout", new Object[]{this});
    L42:
        U();
        return;
    L44:
        if (r8 > 0) goto L46;
    L57:
        long r9 = (getLoops() + 1) * 1000;
        if (r6 > r9) goto L60;
        int r16 = getLoops();
        int r1 = (int) ((r9 - r6) / 1000);
        if (r1 <= 0) goto L66;
        setLoops(r1);
    L66:
        if (com.yy.base.g.f == true) goto L67;
    L34:
        S();
        return;
    L67:
        m.l("AniManager_YYSvgaImageView_Opt", "resumeAni:%s, by use default duration:%d, oldLoopNum:%d!", new Object[]{this, Integer.valueOf(r1), Integer.valueOf(r16)});
        goto L34
    L60:
        if (com.yy.base.g.f == false) goto L42;
        m.l("AniManager_YYSvgaImageView_Opt", "not resumeAni:%s, by no duration info!", new Object[]{this});
        goto L42
    L46:
        if (this.v <= 0) goto L57;
        int r17 = getLoops();
        int r2 = (int) ((this.w - r6) / this.v);
        if (r2 > 0) goto L53;
        if (com.yy.base.g.f == false) goto L42;
        m.l("AniManager_YYSvgaImageView_Opt", "not resumeAni:%s, by timeout2", new Object[]{this});
        goto L42
    L53:
        if (com.yy.base.g.f == false) goto L55;
        m.l("AniManager_YYSvgaImageView_Opt", "resumeAni:%s, loopNum:%s, oldLoopNum:%d", new Object[]{this, Integer.valueOf(r2), Integer.valueOf(r17)});
    L55:
        if (r2 <= 0) goto L34;
        setLoops(r2);
        goto L34
    L32:
        if (com.yy.base.g.f == false) goto L34;
        m.l("AniManager_YYSvgaImageView_Opt", "resumeSvga:%s", new Object[]{this});
        goto L34
    L21:
        if (com.yy.base.g.f == false) goto L23;
        m.l("AniManager_YYSvgaImageView_Opt", "default resumeSvga:%s, loopcount:%d!", new Object[]{this, Integer.valueOf(getLoops())});
    L23:
        S();
        return;
    L70:
        if (SystemUtils.w() == true) goto L72;
        return;
    L72:
        if (P() == true) goto L74;
        return;
    L74:
        if (com.yy.base.g.f == false) goto L85;
        Object[] r18 = new Object[4];
        r18[0] = this;
        r18[1] = Boolean.valueOf(m());
        if (getVisibility() != 0) goto L78;
        r4 = true;
    L78:
        r18[2] = Boolean.valueOf(r4);
        r18[3] = Boolean.valueOf(this.z);
        m.l("AniManager_YYSvgaImageView_Opt", "not resumeSvga:%s, isAnimating:%b,visible:%b, isStarted:%b!", r18);
        return;
    }

    private boolean O() {
        if (isInEditMode() == false) goto L5;
        return false;
    L5:
        if (SystemUtils.w() == true) goto L7;
        return false;
    L7:
        if (d1.l("image_auto_recycle", 0) != 2) goto L12;
        return true;
    L12:
        return false;
    }

    private void Q(Animator r2, boolean r3) {
        if (isWindowInVisible() == false) goto L5;
    L7:
        L(r2, r3);
        return;
    L5:
        if (this.t == true) goto L7;
    }

    private void R() {
        this.x = true;
        super.v();
        this.x = false;
    }

    private void S() {
        this.u = SystemClock.elapsedRealtime();
        setTag(R.id.yy_svga_auto_recycle_id, Boolean.FALSE);
        this.x = true;
        this.y = true;
        super.A();
        this.x = false;
        this.y = false;
    }

    private void T(int r2, boolean r3) {
        this.x = true;
        super.G(r2, r3);
        this.x = false;
    }

    private void U() {
        this.x = true;
        super.I();
        this.x = false;
    }

    public static void setSvgaOpt(a r0) {
        G = r0;
    }

    @Override // com.opensource.svgaplayer.SVGAImageView
    public void A() {
        this.z = true;
        if (this.t == false) goto L5;
    L8:
        a r1 = G;
        if (r1 != null) goto L12;
        S();
        return;
    L12:
        int r2 = r1.b(this);
        if (r2 != 1) goto L18;
        this.u = SystemClock.elapsedRealtime();
        setTag(R.id.yy_svga_auto_recycle_id, Boolean.TRUE);
        if (com.yy.base.g.f == false) goto L17;
        m.l("AniManager_YYSvgaImageView_Opt", "not startAnimation:%s loopcount:%d", new Object[]{this, Integer.valueOf(getLoops())});
    L17:
        G.e(this);
        return;
    L18:
        if (r2 != 2) goto L27;
        if (this.A == true) goto L27;
        this.A = true;
        if (com.yy.base.g.f == false) goto L24;
        m.l("AniManager_YYSvgaImageView_Opt", "not startAnimation2:%s loopcount:%d", new Object[]{this, Integer.valueOf(getLoops())});
    L24:
        R();
    L25:
        this.A = false;
        setTag(R.id.yy_svga_auto_recycle_id, Boolean.TRUE);
    L27:
        if (r2 != 3) goto L35;
        if (this.A == true) goto L35;
        this.A = true;
        if (com.yy.base.g.f == false) goto L33;
        m.l("AniManager_YYSvgaImageView_Opt", "not startAnimation3:%s loopcount:%d", new Object[]{this, Integer.valueOf(getLoops())});
    L33:
        U();
    L35:
        if (r2 == 4) goto L37;
    L42:
        G.g(this);
        if (this.A == true) goto L48;
        if (com.yy.base.g.f == false) goto L50;
        m.l("AniManager_YYSvgaImageView_Opt", "startAnimation:%s loopcount:%d!", new Object[]{this, Integer.valueOf(getLoops())});
    L50:
        S();
        return;
    L48:
        if (com.yy.base.g.f == false) goto L50;
        m.d("AniManager_YYSvgaImageView_Opt", "startAnimation:%s loopcount:%d, isPauseOrStoping:%b", new Object[]{this, Integer.valueOf(getLoops()), Boolean.valueOf(this.A)});
        goto L50
    L37:
        if (this.A == true) goto L42;
        this.A = true;
        if (com.yy.base.g.f == false) goto L41;
        m.l("AniManager_YYSvgaImageView_Opt", "not startAnimation4:%s loopcount:%d", new Object[]{this, Integer.valueOf(getLoops())});
    L41:
        G(0, false);
        goto L25
    L5:
        if (isWindowInVisible() == true) goto L8;
        S();
    }

    @Override // com.opensource.svgaplayer.SVGAImageView
    public void C(com.opensource.svgaplayer.utils.d r3, boolean r4) {
        if (this.y == true) goto L5;
        this.z = true;
    L5:
        this.x = true;
        super.C(r3, r4);
        this.x = false;
    }

    @Override // com.opensource.svgaplayer.SVGAImageView
    public void G(int r1, boolean r2) {
        T(r1, r2);
        if (r2 == true) goto L6;
        this.z = false;
        return;
    }

    @Override // com.opensource.svgaplayer.SVGAImageView
    public void I() {
        if (this.x == true) goto L5;
        this.z = false;
    L5:
        U();
    }

    @Override // com.opensource.svgaplayer.SVGAImageView
    public void J(boolean r2) {
        if (this.x == true) goto L5;
        this.z = false;
    L5:
        super.J(r2);
    }

    public boolean N() {
        return true;
    }

    public boolean P() {
        if (getLoops() > 0) goto L5;
        return true;
    L5:
        return false;
    }

    public void V(String r1) {
        this.F = r1;
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public void addListener(com.yy.base.memoryrecycle.views.g.a r2) {
        this.C.a(r2);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public /* synthetic */ boolean canRecycleRes() {
        return com.yy.base.memoryrecycle.views.e.a(this);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public boolean closeAutoRecycleDrawables() {
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas r4) {
        if (com.yy.base.g.f == false) goto L26;
        super.draw(r4);
        return;
    L26:
        super.draw(r4);     // Catch: StackOverflowError -> L6 RuntimeException -> L12
    L30:
        return;
    L12:
        e = move-exception;
        boolean r0 = false;
        String r1 = e.getMessage();
        if (p1.G(r1) == true) goto L16;
    L18:
        if (r0 == false) goto L23;
        m.e("YYSvgaImageView", e);
        com.yy.base.memoryrecycle.views.h.a r2 = com.yy.base.memoryrecycle.views.h.a();
        if (r2 == null) goto L28;
        r2.a(e);
        return;
    L28:
        return;
    L23:
        throw new RuntimeException(e);
    L16:
        if (r1.contains("Canvas: trying to use a recycled bitmap") == false) goto L18;
        r0 = true;
    L6:
        e = move-exception;
        if (SystemUtils.t() == false) goto L11;
        return;
    L11:
        throw new RuntimeException(e);
    }

    @Override // android.view.View
    public void forceLayout() {
        p r0 = this.C;
        if (r0 != null) goto L5;
    L7:
        super.forceLayout();
        return;
    L5:
        if (com.yy.base.memoryrecycle.views.j.a(r0.d(this)) == false) goto L7;
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public Drawable getBackgroundInner() {
        return super.getBackground();
    }

    public String getIdName() {
        String r0 = this.F;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    public String getName() {
        return this.D;
    }

    @Override // android.view.View
    public Object getTag(int r2) {
        return super.getTag(r2);
    L4:
        e = move-exception;
        m.e("YYSvgaImageView", e);
        return null;
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public View getTheRealView() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public String getWindowName() {
        return this.E;
    }

    @Override // android.view.View
    public void invalidate() {
        p r0 = this.C;
        if (r0 != null) goto L5;
    L7:
        super.invalidate();
        return;
    L5:
        if (com.yy.base.memoryrecycle.views.j.a(r0.f(this)) == false) goto L7;
    }

    @Override // android.view.View
    @Deprecated
    public void invalidate(int r7, int r8, int r9, int r10) {
        p r0 = this.C;
        if (r0 != null) goto L5;
    L7:
        super.invalidate(r7, r8, r9, r10);
        return;
    L5:
        if (com.yy.base.memoryrecycle.views.j.a(r0.g(this, r7, r8, r9, r10)) == false) goto L7;
    }

    @Override // android.view.View
    @Deprecated
    public void invalidate(Rect r2) {
        p r0 = this.C;
        if (r0 != null) goto L5;
    L7:
        super.invalidate(r2);
        return;
    L5:
        if (com.yy.base.memoryrecycle.views.j.a(r0.h(this, r2)) == false) goto L7;
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable r2) {
        p r0 = this.C;
        if (r0 != null) goto L5;
    L7:
        super.invalidateDrawable(r2);
        return;
    L5:
        if (com.yy.base.memoryrecycle.views.j.a(r0.i(this, r2)) == false) goto L7;
    }

    @Override // android.view.View
    public void invalidateOutline() {
        p r0 = this.C;
        if (r0 != null) goto L5;
    L7:
        super.invalidateOutline();
        return;
    L5:
        if (com.yy.base.memoryrecycle.views.j.a(r0.j(this)) == false) goto L7;
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public boolean isAttachToWindow() {
        return this.s;
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public boolean isWindowInVisible() {
        return this.C.k();
    }

    @Override // com.opensource.svgaplayer.SVGAImageView
    public void o(@Nullable Animator r4) {
        super.o(r4);
        if (com.yy.base.g.f == false) goto L5;
        m.l("AniManager_YYSvgaImageView_Event", "onAnimationCancel:%s", new Object[]{this});
    L5:
        WeakReference<Animator.AnimatorListener> r0 = this.B;
        if (r0 != null) goto L8;
        return;
    L8:
        if (r0.get() == null) goto L12;
        this.B.get().onAnimationCancel(r4);
        return;
    }

    @Override // com.opensource.svgaplayer.SVGAImageView, android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        this.s = true;
        this.t = false;
        super.onAttachedToWindow();
        this.C.l(this);
        AbstractWindow r0 = r.getHisWidow(this);
        if (r0 == null) goto L6;
        this.E = r0.getName();
        return;
    }

    @Override // com.opensource.svgaplayer.SVGAImageView, android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        this.s = false;
        this.t = true;
        this.x = true;
        super.onDetachedFromWindow();
        this.C.m(this);
        this.x = false;
    }

    @Override // com.yy.base.memoryrecycle.views.g.a
    public /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    @Override // com.yy.base.memoryrecycle.views.g.a
    public void onViewInvisible(com.yy.base.memoryrecycle.views.g r1) {
        K(null);
    }

    @Override // com.yy.base.memoryrecycle.views.g.a
    public void onViewVisible(com.yy.base.memoryrecycle.views.g r1) {
        M(null);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public void onWindowInvisible() {
        this.C.p(this);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public void onWindowRealVisible() {
        this.C.q(this);
    }

    @Override // com.opensource.svgaplayer.SVGAImageView
    public void p(@Nullable Animator r4) {
        super.p(r4);
        if (com.yy.base.g.f == false) goto L5;
        m.l("AniManager_YYSvgaImageView_Event", "onAnimationEnd:%s", new Object[]{this});
    L5:
        WeakReference<Animator.AnimatorListener> r0 = this.B;
        if (r0 != null) goto L8;
        return;
    L8:
        if (r0.get() == null) goto L12;
        this.B.get().onAnimationEnd(r4);
        return;
    }

    @Override // com.opensource.svgaplayer.SVGAImageView
    public void q(@Nullable Animator r5) {
        super.q(r5);
        if (SystemUtils.w() == false) goto L5;
        m.l("AniManager_YYSvgaImageView_Event", "onAnimationRepeat:%s", new Object[]{this});
    L5:
        WeakReference<Animator.AnimatorListener> r0 = this.B;
        if (r0 != null) goto L8;
    L10:
        Q(r5, true);
        return;
    L8:
        if (r0.get() == null) goto L10;
        this.B.get().onAnimationRepeat(r5);
        goto L10
    }

    @Override // com.opensource.svgaplayer.SVGAImageView
    public void r(@Nullable Animator r5) {
        super.r(r5);
        if (com.yy.base.g.f == false) goto L5;
        m.l("AniManager_YYSvgaImageView_Event", "onAnimationStart:%s", new Object[]{this});
    L5:
        WeakReference<Animator.AnimatorListener> r0 = this.B;
        if (r0 != null) goto L8;
    L10:
        this.v = 0;
        this.w = 0;
        Q(r5, false);
        return;
    L8:
        if (r0.get() == null) goto L10;
        this.B.get().onAnimationStart(r5);
        goto L10
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public /* synthetic */ boolean recycleRes() {
        return com.yy.base.memoryrecycle.views.e.d(this);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public void removeListener(com.yy.base.memoryrecycle.views.g.a r2) {
        this.C.s(r2);
    }

    @Override // android.view.View
    public void requestLayout() {
        p r0 = this.C;
        if (r0 != null) goto L5;
    L7:
        super.requestLayout();
        return;
    L5:
        if (com.yy.base.memoryrecycle.views.j.a(r0.t(this)) == false) goto L7;
    }

    public void setAnimatorListener(Animator.AnimatorListener r2) {
        this.B = new WeakReference(r2);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
    public void setBackgroundDrawable(Drawable r1) {
        super.setBackgroundDrawable(r1);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public void setBackgroundToNull() {
        super.setBackgroundDrawable(null);
    }

    @Override // android.view.View
    public void setForeground(Drawable r1) {
        super.setForeground(r1);
    }

    @Override // com.opensource.svgaplayer.SVGAImageView, androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(@androidx.annotation.Nullable Drawable r1) {
        super.setImageDrawable(r1);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int r1) {
        super.setImageResource(r1);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(@androidx.annotation.Nullable Uri r1) {
        super.setImageURI(r1);
    }

    public void setName(String r1) {
        this.D = r1;
    }

    @Override // android.view.View
    public void setTag(int r3, Object r4) {
        if (Looper.myLooper() != Looper.getMainLooper()) goto L5;
        super.setTag(r3, r4);
        return;
    L5:
        post(new l(this, r3, r4));
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int r2) {
        int r0 = super.getVisibility();
        super.setVisibility(r2);
        if (r0 != r2) goto L5;
        return;
    L5:
        if (r2 != 0) goto L12;
        if (isWindowInVisible() == false) goto L9;
        return;
    L9:
        if (this.t == true) goto L19;
        M(null);
        return;
    L19:
        return;
    L12:
        if (isWindowInVisible() == false) goto L14;
        return;
    L14:
        if (this.t == true) goto L22;
        K(null);
        return;
    }

    @Override // android.view.View
    public void startAnimation(Animation r2) {
        super.startAnimation(r2);
        this.C.x(this, r2);
    }

    @Override // android.view.View
    public String toString() {
        if (SystemUtils.w() == false) goto L7;
        return super.toString();
    L7:
        return super.toString();
    }

    @Override // com.opensource.svgaplayer.SVGAImageView
    public void v() {
        if (this.x == true) goto L5;
        this.z = false;
    L5:
        R();
    }
}
