package com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.page;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.plugins.bocai.ui.view.game.view.ResultGiftListView;
import com.yy.hiyo.dyres.api.DyResLoader;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes7.dex */
public class r extends u {
    private static final com.yy.hiyo.dyres.inner.d[] u = null;
    private static final int v = 0;
    private static final int w = 0;
    private int m;
    private com.yy.hiyo.channel.plugins.bocai.data.bean.c n;
    private int o;
    private ImageView p;
    private ImageView q;
    private final List<View> r;
    private Random s;
    private SVGAImageView t;

    class a implements com.yy.appbase.service.callback.t {
        final /* synthetic */ long a;
        final /* synthetic */ boolean b;
        final /* synthetic */ r c;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.page.r$a$a, reason: collision with other inner class name */
        class C1560a implements com.yy.base.imageloader.g.d {
            final /* synthetic */ a a;

            C1560a(a r1) {
                this.a = r1;
            }

            @Override // com.hiyo.hgimage.api.g
            public void onLoadFailed(Exception r2) {
                if (com.yy.appbase.util.u.j(this.a.c.e) == true) goto L6;
                this.a.c.e.setImageResource(R.drawable.ic_bocai_default_avatar);
                return;
            }

            @Override // com.yy.base.imageloader.g.d
            public void onResourceReady(Bitmap r3) {
                if (com.yy.appbase.util.u.j(this.a.c.e) == true) goto L6;
                this.a.c.e.setImageDrawable(new BitmapDrawable(r3));
                return;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.yy.base.imageloader.g.d
            public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
                com.yy.base.imageloader.k.a(this, r1, r2, r3);
            }

            @Override // com.hiyo.hgimage.api.g
            public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
                com.yy.base.imageloader.k.b(this, r1, r2, r3);
            }
        }

        a(r r1, long r2, boolean r4) {
            this.c = r1;
            this.a = r2;
            this.b = r4;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@NonNull String r1, long r2) {
            com.yy.base.logger.m.d("FTWealthResultPublishPanelPage", "updateWinPlayer uid=%d, getUserInfo error", new Object[]{Long.valueOf(this.a)});
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NonNull List<UserInfoKS> r5) {
            if (r5.isEmpty() == false) goto L6;
            com.yy.base.logger.m.d("FTWealthResultPublishPanelPage", "updateWinPlayer uid=%d, getUserInfo empty", new Object[]{Long.valueOf(this.a)});
            return;
        L6:
            UserInfoKS r6 = r5.get(0);
            com.yy.base.imageloader.g.H(this.c.e.getContext(), r6.avatar + x1.s(38), new C1560a(this));
            this.c.f.setText(r6.nick);
            if (this.b == false) goto L9;
            this.c.g.setVisibility(8);
            return;
        L9:
            this.c.g.setVisibility(0);
        }
    }

    class b implements h {
        final /* synthetic */ r a;

        b(r r1) {
            this.a = r1;
        }

        public static /* synthetic */ void c(b r0) {
            r0.d();
        }

        private /* synthetic */ void d() {
            r.m(this.a);
        }

        @Override // com.yy.hiyo.channel.plugins.bocai.base.e
        public void a() {
        }

        @Override // com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.page.r.h
        public void b() {
            r.l(this.a, new s(this));
        }
    }

    class c implements com.yy.framework.core.ui.svga.a {
        private int a;
        private boolean b;
        final /* synthetic */ List c;
        final /* synthetic */ h d;
        final /* synthetic */ r e;

        class a extends com.yy.hiyo.channel.plugins.bocai.base.f {
            final /* synthetic */ c a;

            a(c r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.plugins.bocai.base.f, com.opensource.svgaplayer.e
            public void b(int r1, double r2) {
                if (r1 != 40) goto L9;
                h r3 = this.a.d;
                if (r3 == null) goto L7;
                r3.b();
            L7:
                c.b(this.a, true);
                return;
            }

            @Override // com.opensource.svgaplayer.e
            public void onFinished() {
                c r0 = this.a;
                if (r0.d != null) goto L5;
                return;
            L5:
                if (c.a(r0) == true) goto L7;
                this.a.d.b();
            L7:
                this.a.d.a();
            }
        }

        c(r r1, List r2, h r3) {
            this.e = r1;
            this.c = r2;
            this.d = r3;
        }

        static /* synthetic */ boolean a(c r0) {
            return r0.b;
        }

        static /* synthetic */ boolean b(c r0, boolean r1) {
            r0.b = r1;
            return r1;
        }

        private void c() {
            if (this.a != this.c.size()) goto L6;
            d();
            return;
        }

        private void d() {
            Iterator r1 = this.c.iterator();
        L4:
            if (r1.hasNext() == false) goto L6;
            ((SVGAImageView) r1.next()).A();
            goto L4
        L6:
            List r2 = this.c;
            ((SVGAImageView) r2.get(r2.size() - 1)).setCallback(new a(this));
            if (ServiceManagerProxy.d() != null) goto L9;
            return;
        L9:
            if (ServiceManagerProxy.d().U(com.yy.hiyo.game.service.e.class) == null) goto L14;
            ((com.yy.hiyo.game.service.e) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.e.class)).play("wealth_winner");
            return;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
            this.a++;
            c();
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r1) {
            this.a++;
            c();
        }
    }

    class d extends AnimatorListenerAdapter {
        final /* synthetic */ ImageView a;
        final /* synthetic */ r b;

        d(r r1, ImageView r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            this.a.setVisibility(8);
        }
    }

    class e implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ SVGAImageView a;
        final /* synthetic */ r b;

        e(r r1, SVGAImageView r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r1) {
            this.a.A();
        }
    }

    class f extends com.yy.hiyo.channel.plugins.bocai.base.f {
        final /* synthetic */ com.yy.hiyo.channel.plugins.bocai.base.e a;
        final /* synthetic */ r b;

        f(r r1, com.yy.hiyo.channel.plugins.bocai.base.e r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.opensource.svgaplayer.e
        public void onFinished() {
            com.yy.hiyo.channel.plugins.bocai.base.e r0 = this.a;
            if (r0 == null) goto L6;
            r0.a();
            return;
        }
    }

    class g implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ AnimatorSet a;
        final /* synthetic */ r b;

        g(r r1, AnimatorSet r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r1) {
            if (r.n(this.b) == null) goto L5;
            r.n(this.b).A();
        L5:
            this.a.start();
        }
    }

    interface h extends com.yy.hiyo.channel.plugins.bocai.base.e {
        void b();
    }

    static {
        u = new com.yy.hiyo.dyres.inner.d[]{com.yy.hiyo.channel.plugins.bocai.e.c, com.yy.hiyo.channel.plugins.bocai.e.d, com.yy.hiyo.channel.plugins.bocai.e.e};
        v = w0.d(12.0f);
        w = w0.d(60.0f);
    }

    public r() {
        this.r = new LinkedList();
        this.s = new Random(System.currentTimeMillis());
    }

    public static /* synthetic */ void k(r r0, SVGAImageView r1, com.yy.hiyo.channel.plugins.bocai.base.e r2) {
        r0.r(r1, r2);
    }

    static /* synthetic */ void l(r r0, com.yy.hiyo.channel.plugins.bocai.base.e r1) {
        r0.t(r1);
    }

    static /* synthetic */ void m(r r0) {
        r0.u();
    }

    static /* synthetic */ SVGAImageView n(r r0) {
        return r0.t;
    }

    private SVGAImageView o(RelativeLayout r12, ResultGiftListView.c r13) {
        RecycleImageView r0 = r13.d();
        int[] r2 = new int[2];
        r0.getLocationInWindow(r2);
        int[] r3 = new int[2];
        r12.getLocationInWindow(r3);
        YYSvgaImageView r4 = new YYSvgaImageView(r12.getContext());
        r4.setLoops(1);
        int r6 = r0.getMeasuredWidth();
        int r1 = r0.getMeasuredHeight();
        int r14 = r13.e().getMeasuredWidth() + w0.d(5.0f);
        int r7 = (r14 * 4) / 3;
        int[] r8 = {((r2[0] + (r6 / 2)) - (r14 / 2)) - r3[0], ((r2[1] + (r1 / 2)) - (r7 / 2)) - r3[1]};
        RelativeLayout.LayoutParams r5 = new RelativeLayout.LayoutParams(r14, r7);
        int r15 = r8[0];
        r5.leftMargin = r15;
        r5.topMargin = r8[1];
        r5.setMarginStart(r15);
        r12.addView(r4, r5);
        return r4;
    }

    private ImageView p(RelativeLayout r10, ResultGiftListView.c r11, int[] r12) {
        int[] r1 = new int[2];
        r11.d().getLocationInWindow(r1);
        int[] r2 = new int[2];
        r10.getLocationInWindow(r2);
        int r3 = (v * (this.s.nextInt(20) + 80)) / 100;
        int r6 = r1[0] + (r11.d().getMeasuredWidth() / 2);
        int r7 = r3 / 2;
        int r4 = ((r1[1] + (r11.d().getMeasuredHeight() / 2)) - r7) - r2[1];
        int[] r5 = {(r6 - r7) - r2[0], r4};
        if (r12 != null) goto L5;
    L10:
        RecycleImageView r13 = new RecycleImageView(r10.getContext());
        RelativeLayout.LayoutParams r14 = new RelativeLayout.LayoutParams(r3, r3);
        int r0 = r5[0];
        r14.leftMargin = r0;
        r14.topMargin = r5[1];
        r14.setMarginStart(r0);
        r10.addView(r13, r14);
        r13.setImageResource(R.drawable.ic_bocai_gold);
        return r13;
    L5:
        if (r12.length <= 0) goto L8;
        r12[0] = r5[0] + r7;
    L8:
        if (r12.length <= 1) goto L10;
        r12[1] = r4 + r7;
        goto L10
    }

    private /* synthetic */ void r(SVGAImageView r4, com.yy.hiyo.channel.plugins.bocai.base.e r5) {
        DyResLoader.a.k(r4, com.yy.hiyo.channel.plugins.bocai.e.f, new e(this, r4));
        r4.setLoops(1);
        r4.setCallback(new f(this, r5));
    }

    private void s(h r9) {
        if (c() == true) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.f r0 = this.a;
        if (r0 != null) goto L8;
        return;
    L8:
        if (this.l == null) goto L23;
        RelativeLayout r1 = r0.getRootPanelView();
        LinkedList r2 = new LinkedList();
        List<ResultGiftListView.c> r3 = this.l.getViewHolderList();
        c r4 = new c(this, r2, r9);
        int r5 = 0;
    L12:
        if (r5 >= r3.size()) goto L15;
        SVGAImageView r6 = o(r1, r3.get(r5));
        com.yy.hiyo.dyres.inner.d[] r7 = u;
        com.yy.hiyo.dyres.inner.d r8 = r7[r5 % r7.length];
        DyResLoader.a.k(r6, r8, r4);
        r2.add(r6);
        this.r.add(r6);
        r5 = r5 + 1;
        goto L12
    L15:
        if (r2.size() != 0) goto L21;
        if (r9 == null) goto L22;
        r9.a();
        return;
    L22:
        return;
    L21:
        return;
    }

    private void t(final com.yy.hiyo.channel.plugins.bocai.base.e r17) {
        if (c() == true) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.f r1 = this.a;
        if (r1 != null) goto L8;
        return;
    L8:
        if (this.l == null) goto L31;
        RelativeLayout r2 = r1.getRootPanelView();
        int[] r3 = new int[2];
        r2.getLocationInWindow(r3);
        int[] r4 = new int[2];
        this.d.getLocationInWindow(r4);
        int[] r5 = {(r4[0] + (this.d.getMeasuredWidth() / 2)) - r3[0], (r4[1] + (this.d.getMeasuredHeight() / 2)) - r3[1]};
        final YYSvgaImageView r6 = new YYSvgaImageView(r2.getContext());
        int r8 = w;
        RelativeLayout.LayoutParams r7 = new RelativeLayout.LayoutParams(r8, r8);
        int r9 = r5[0] - (r8 / 2);
        int r10 = r5[1] - (r8 / 2);
        r7.leftMargin = r9;
        r7.topMargin = r10;
        r7.setMarginStart(r9);
        r7.setMarginEnd(r10);
        r2.addView(r6, r7);
        this.r.add(r6);
        List<ResultGiftListView.c> r11 = this.l.getViewHolderList();
        AnimatorSet r12 = com.yy.base.ani.f.a();
        Iterator<ResultGiftListView.c> r13 = r11.iterator();
        boolean r14 = false;
    L12:
        if (r13.hasNext() == false) goto L25;
        ResultGiftListView.c r15 = r13.next();
        if (r14 == false) goto L16;
    L21:
        r12.playTogether(new Animator[]{com.yy.base.ani.g.b(r15.e(), "alpha", new float[]{1.0f, 0.0f})});
        int[] r16 = new int[2];
        ImageView r18 = p(r2, r15, r16);
        this.r.add(r18);
        int r19 = r5[0] - r16[0];
        int r110 = r5[1] - r16[1];
        if (e0.i() == false) goto L24;
        r19 = -r19;
    L24:
        ObjectAnimator r111 = com.yy.base.ani.g.b(r18, "translationX", new float[]{0.0f, r19});
        ObjectAnimator r112 = com.yy.base.ani.g.b(r18, "translationY", new float[]{0.0f, r110});
        AnimatorSet r113 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.b(r113, r18, "");
        r113.playTogether(new Animator[]{r111, r112});
        r113.setDuration(this.s.nextInt(130) + 430);
        r113.addListener(new d(this, r18));
        r113.start();
        goto L12
    L16:
        if (r15.e() != null) goto L18;
    L20:
        r14 = true;
        goto L21
    L18:
        if ((r15.e().getParent() instanceof View) == false) goto L20;
        com.yy.base.ani.a.c(r12, (View) r15.e().getParent(), "");
        goto L20
    L25:
        r12.setDuration(430);
        r12.start();
        com.yy.base.taskexecutor.u.X(new q(this, r6, r17), 560);
        return;
    }

    private void u() {
        if (c() == true) goto L6;
        return;
    L6:
        if (this.a != null) goto L8;
        return;
    L8:
        if (this.l == null) goto L16;
        AnimatorSet r0 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r0, this.d, "");
        r0.setDuration(330);
        RelativeLayout r1 = this.h;
        r0.playTogether(new Animator[]{ObjectAnimator.ofFloat(r1, "translationY", new float[]{0.0f, r1.getMeasuredHeight()}), com.yy.base.ani.g.b(this.h, "alpha", new float[]{1.0f, 0.0f})});
        r0.playTogether(new Animator[]{com.yy.base.ani.g.b(this.d, "translationY", new float[]{0.0f, w0.d(32.0f)}), com.yy.base.ani.g.b(this.d, "scaleX", new float[]{1.0f, 1.6f}), com.yy.base.ani.g.b(this.d, "scaleY", new float[]{1.0f, 1.6f})});
        r0.playTogether(new Animator[]{com.yy.base.ani.g.b(this.f, "translationY", new float[]{0.0f, w0.d(46.0f)})});
        FrameLayout r2 = this.a.getBgContainer();
        SVGAImageView r3 = this.t;
        if (r3 == null) goto L13;
        r2.removeView(r3);
    L13:
        YYSvgaImageView r4 = new YYSvgaImageView(r2.getContext());
        this.t = r4;
        r4.setLoops(1);
        r2.addView(this.t, new FrameLayout.LayoutParams(-1, -1));
        DyResLoader.a.k(this.t, com.yy.hiyo.channel.plugins.bocai.e.i, new g(this, r0));
        return;
    }

    private void y(long r3, boolean r5) {
        ((g0) ServiceManagerProxy.getService(g0.class)).EB(r3, new a(this, r3, r5));
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.page.u
    protected void g() {
        this.p = (ImageView) this.d.findViewById(R.id.iv_winner_ring);
        this.q = (ImageView) this.d.findViewById(R.id.iv_winner_crown);
        j(0);
        this.k.setVisibility(8);
        this.g.setVisibility(8);
        int r0 = w0.j(this.l.getContext()) - w0.d(40.0f);
        this.l.setAvailableWidth(r0);
        this.l.setItemCount(this.o);
        this.g.setTypeface(FontUtils.b(FontUtils.FontType.WenYueXinQingNianTi));
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.page.u
    protected void h() {
        if (ServiceManagerProxy.d() != null) goto L5;
    L7:
        RelativeLayout r0 = this.a.getRootPanelView();
        int r2 = 0;
    L19:
    L12:
        e = move-exception;
        com.yy.base.logger.m.d("FTWealthResultPublishPanelPage", "onRemoveViews error, " + e.getMessage(), new Object[0]);
    L14:
        this.r.clear();
        FrameLayout r1 = this.a.getBgContainer();
        SVGAImageView r3 = this.t;
        if (r3 == null) goto L17;
        r1.removeView(r3);
    L17:
        this.t = null;
        return;
    L9:
        if (r2 >= this.r.size()) goto L14;
        r0.removeView(this.r.get(r2));     // Catch: Exception -> L12
        r2 = r2 + 1;
        goto L19
    L5:
        if (ServiceManagerProxy.d().U(com.yy.hiyo.game.service.e.class) == null) goto L7;
        ((com.yy.hiyo.game.service.e) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.e.class)).ra("wealth_winner");
        goto L7
    }

    public void q(com.yy.hiyo.channel.plugins.bocai.data.bean.c r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        int r0 = this.m + r4.a().e();
        this.m = r0;
        j(r0);
        com.yy.hiyo.channel.plugins.bocai.data.bean.c r1 = this.n;
        if (r1 != null) goto L7;
    L8:
        this.n = r4;
        y(r4.a().f(), r4.b());
    L9:
        this.l.jc(r4);
        return;
    L7:
        if (r1.a().e() >= r4.a().e()) goto L9;
        goto L8
    }

    public void v(int r2) {
        ResultGiftListView r0 = this.l;
        if (r0 == null) goto L5;
        r0.setItemCount(r2);
    L5:
        this.o = r2;
    }

    public void w(List<com.yy.hiyo.channel.plugins.bocai.data.bean.c> r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        this.m = 0;
        this.n = null;
        Iterator<com.yy.hiyo.channel.plugins.bocai.data.bean.c> r0 = r5.iterator();
    L6:
        if (r0.hasNext() == false) goto L13;
        com.yy.hiyo.channel.plugins.bocai.data.bean.c r1 = r0.next();
        this.m += r1.a().e();
        com.yy.hiyo.channel.plugins.bocai.data.bean.c r2 = this.n;
        if (r2 == null) goto L9;
        if (r2.a().e() >= r1.a().e()) goto L6;
    L9:
        this.n = r1;
        goto L6
    L13:
        j(this.m);
        com.yy.hiyo.channel.plugins.bocai.data.bean.c r3 = this.n;
        if (r3 == null) goto L16;
        y(r3.a().f(), this.n.b());
    L16:
        this.l.setResultGiftItems(r5);
    }

    public void x() {
        this.p.setVisibility(0);
        this.q.setVisibility(0);
        s(new b(this));
    }
}
