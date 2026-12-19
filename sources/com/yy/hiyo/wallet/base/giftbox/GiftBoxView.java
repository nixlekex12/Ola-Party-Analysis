package com.yy.hiyo.wallet.base.giftbox;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.h;
import com.opensource.svgaplayer.z;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.rclayout.RCRelativeLayout;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class GiftBoxView extends YYRelativeLayout {
    public static String s = "GiftBoxView";
    private final Context a;
    private com.yy.hiyo.wallet.base.giftbox.b b;
    private List<String> c;
    private RecycleImageView d;
    private RCRelativeLayout f;
    private YYView g;
    private YYTextView h;
    private YYSvgaImageView i;
    private int j;
    private String k;
    private YYSvgaImageView l;
    private CircleImageView m;
    private ViewGroup n;
    private boolean o;
    private boolean p;
    private Runnable q;
    private com.yy.hiyo.wallet.base.giftbox.b.d r;

    class a implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ GiftBoxView a;

        a(GiftBoxView r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r3) {
            GiftBoxView.V(this.a, 2);
            GiftBoxView.W(this.a).setVisibility(0);
            h r1 = new h(r3, new SVGADynamicEntity());
            GiftBoxView.W(this.a).setImageDrawable(r1);
            GiftBoxView.W(this.a).A();
            GiftBoxView.X(this.a).setVisibility(8);
            this.a.b0();
        }
    }

    class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ GiftBoxView a;

        b(GiftBoxView r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r3) {
            h r1 = new h(r3, new SVGADynamicEntity());
            GiftBoxView.Y(this.a).setImageDrawable(r1);
            GiftBoxView.Y(this.a).A();
        }
    }

    class c implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ long b;
        final /* synthetic */ long c;
        final /* synthetic */ GiftBoxView d;

        c(GiftBoxView r1, String r2, long r3, long r5) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.d.o0(this.a, this.b, this.c);
        }
    }

    static {
    }

    public GiftBoxView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.o = true;
        this.a = r1;
        d0();
    }

    public static /* synthetic */ void S(GiftBoxView r0, List r1, int r2, int r3) {
        r0.i0(r1, r2, r3);
    }

    public static /* synthetic */ void T(GiftBoxView r0, List r1, int r2, int r3) {
        r0.h0(r1, r2, r3);
    }

    public static /* synthetic */ void U(GiftBoxView r0, String r1, long r2, long r4) {
        r0.j0(r1, r2, r4);
    }

    static /* synthetic */ int V(GiftBoxView r0, int r1) {
        r0.j = r1;
        return r1;
    }

    static /* synthetic */ YYSvgaImageView W(GiftBoxView r0) {
        return r0.i;
    }

    static /* synthetic */ RCRelativeLayout X(GiftBoxView r0) {
        return r0.f;
    }

    static /* synthetic */ YYSvgaImageView Y(GiftBoxView r0) {
        return r0.l;
    }

    private void c0() {
        m.l(s, "cancelAllAnimInner", new Object[0]);
        this.m.setVisibility(4);
        this.m.yb();
        com.yy.hiyo.wallet.base.giftbox.b r0 = this.b;
        if (r0 == null) goto L5;
        r0.j();
        g.P(this.d, R.drawable.icon_gift_box);
    L5:
        Runnable r1 = this.q;
        if (r1 == null) goto L8;
        u.Z(r1);
        this.q = null;
    L8:
        this.p = false;
        this.r = null;
    }

    private void d0() {
        View.inflate(this.a, R.layout.layout_gift_box, this);
        RCRelativeLayout r0 = (RCRelativeLayout) findViewById(R.id.rc_layout);
        this.f = r0;
        r0.setRoundAsCircle(true);
        this.g = (YYView) findViewById(R.id.gift_red_dot);
        this.m = (CircleImageView) findViewById(R.id.gift_anim);
        this.n = (ViewGroup) findViewById(R.id.ll_gift_container);
        this.h = (YYTextView) findViewById(R.id.gift_unread_red_dot);
        this.d = (RecycleImageView) findViewById(R.id.iv_gift);
        this.i = (YYSvgaImageView) findViewById(R.id.gift_box_svga);
        this.l = (YYSvgaImageView) findViewById(R.id.bg_bubble_svga);
    }

    private boolean g0() {
        YYTextView r0 = this.h;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.getVisibility() != 0) goto L7;
        return true;
    }

    private com.yy.hiyo.wallet.base.giftbox.b getGiftBoxCarouselAnimator() {
        if (this.b != null) goto L6;
        this.b = new com.yy.hiyo.wallet.base.giftbox.b();
    L6:
        return this.b;
    }

    private /* synthetic */ void h0(List r1, int r2, int r3) {
        n8(r1, r1, r2 + 1, r3);
    }

    private /* synthetic */ void i0(final List r2, final int r3, final int r4) {
        if (this.q != null) goto L5;
        this.q = new e(this, r2, r3, r4);
    L5:
        u.X(this.q, 55000);
    }

    private /* synthetic */ void j0(String r9, long r10, long r12) {
        if (this.o == true) goto L5;
        return;
    L5:
        u.X(new c(this, r9, r10, r12), r12);
    }

    public void Lb(com.yy.hiyo.dyres.inner.d r4) {
        if (this.j != 0) goto L6;
        DyResLoader.a.k(this.l, r4, new b(this));
        return;
    }

    public void Z() {
        YYSvgaImageView r0 = this.i;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.f == null) goto L19;
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
        if (r1 == null) goto L10;
        r1.width = w0.d(35.0f);
        r1.height = w0.d(35.0f);
        this.i.setLayoutParams(r1);
    L10:
        ViewGroup.LayoutParams r2 = this.m.getLayoutParams();
        if (r2 == null) goto L13;
        r2.width = w0.d(35.0f);
        r2.height = w0.d(35.0f);
        this.m.setLayoutParams(r2);
    L13:
        ViewGroup.LayoutParams r3 = this.f.getLayoutParams();
        if (r3 == null) goto L18;
        r3.width = w0.d(35.0f);
        r3.height = w0.d(35.0f);
        this.f.setLayoutParams(r3);
        return;
    L18:
        return;
    }

    public void b0() {
        c0();
        this.o = false;
    }

    public boolean f0() {
        return this.p;
    }

    public com.yy.hiyo.wallet.base.revenue.gift.param.c getGiftAnimDesParam() {
        int[] r0 = new int[2];
        this.d.getLocationInWindow(r0);
        return com.yy.hiyo.wallet.base.revenue.gift.param.c.e().g(this.d.getMeasuredHeight()).h(this.d.getMeasuredWidth()).k(this.j).i(r0[0]).j(r0[1]).f();
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void k0() {
        this.d.setVisibility(4);
        DyResLoader.a.k(this.i, com.yy.hiyo.wallet.base.a.e, new a(this));
    }

    public void m0() {
        c0();
    }

    public void n0() {
        this.k = null;
    }

    public void n8(List<String> r11, final List<String> r12, final int r13, final int r14) {
        c0();
        if (r13 >= r14) goto L11;
        if (r14 <= 0) goto L11;
        this.m.setVisibility(0);
        if (this.r != null) goto L9;
        this.r = new d(this, r12, r13, r14);
    L9:
        this.p = true;
        getGiftBoxCarouselAnimator().l(this.m, this.n, r11, r11.size(), 5000, this.r);
        return;
    L11:
        m.l(s, "showCpGiftIconAnim  return currentRepeatTime %s, maxRepeatTime %s", new Object[]{Integer.valueOf(r13), Integer.valueOf(r14)});
        this.q = null;
    }

    public void o0(final String r11, final long r12, final long r14) {
        c0();
        ArrayList r0 = new ArrayList();
        r0.add(r11);
        int r1 = Math.round(r12 / 1380);
        if (this.r != null) goto L5;
        this.r = new com.yy.hiyo.wallet.base.giftbox.c(this, r11, r12, r14);
    L5:
        this.d.setVisibility(0);
        getGiftBoxCarouselAnimator().m(this.d, r0, r1, this.r);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b0();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r1) {
        return true;
    }

    public void onPause() {
        c0();
    }

    public void onResume() {
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r2) {
        if (r2.getAction() != 0) goto L6;
        n0();
        setUnreadRedDot(0);
    L6:
        return super.onTouchEvent(r2);
    }

    public void pb(List<String> r5) {
        if (TextUtils.isEmpty(this.k) == true) goto L5;
        return;
    L5:
        this.c = r5;
        this.d.setVisibility(0);
        getGiftBoxCarouselAnimator().m(this.d, this.c, 5, null);
    }

    public void setGiftRedDot(boolean r3) {
        YYView r0 = this.g;
        if (g0() == true) goto L6;
        if (r3 == false) goto L6;
        int r4 = 0;
    L7:
        r0.setVisibility(r4);
        return;
    L6:
        r4 = 8;
        goto L7
    }

    public void setUnreadRedDot(int r3) {
        if (r3 > 0) goto L5;
        YYTextView r4 = this.h;
        if (r4 != null) goto L20;
        return;
    L20:
        if (r4.getVisibility() == 8) goto L26;
        this.h.setVisibility(8);
        this.h.setText("");
        return;
    L26:
        return;
    L5:
        if (this.h == null) goto L23;
        YYView r1 = this.g;
        if (r1 == null) goto L10;
        r1.setVisibility(8);
    L10:
        if (this.h.getVisibility() == 0) goto L13;
        this.h.setVisibility(0);
    L13:
        if (r3 <= 99) goto L15;
        String r5 = "99+";
    L16:
        this.h.setText(r5);
        return;
    L15:
        r5 = String.valueOf(r3);
        goto L16
    }
}
