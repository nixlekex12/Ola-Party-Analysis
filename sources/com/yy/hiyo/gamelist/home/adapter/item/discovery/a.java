package com.yy.hiyo.gamelist.home.adapter.item.discovery;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.ui.k;
import com.yy.hiyo.gamelist.home.ui.widget.rotate.NewFriendsTipsView;
import com.yy.hiyo.mixmodule.base.discover.RotateListView;
import com.yy.weight.image.RoundImageView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class a<T extends AItemData> extends com.yy.hiyo.gamelist.home.adapter.item.b<T> implements RotateListView.d {
    private static int v = 100;
    protected static String w = "";
    protected RoundImageView f;
    protected TextView g;
    private RotateListView h;
    public NewFriendsTipsView i;
    public int j;
    public boolean k;
    public List<com.yy.hiyo.mixmodule.base.discover.b> l;
    public final List<com.yy.hiyo.mixmodule.base.discover.b> m;
    private int n;
    private boolean o;
    public SVGAImageView p;
    public SVGAImageView q;
    public SVGAImageView r;
    private boolean s;
    private boolean t;
    private Runnable u;

    /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.adapter.item.discovery.a$a, reason: collision with other inner class name */
    class RunnableC1885a implements Runnable {
        final /* synthetic */ a a;

        RunnableC1885a(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.I(this.a);
        }
    }

    class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ a a;

        /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.adapter.item.discovery.a$b$a, reason: collision with other inner class name */
        class C1886a implements com.opensource.svgaplayer.e {
            final /* synthetic */ b a;

            C1886a(b r1) {
                this.a = r1;
            }

            @Override // com.opensource.svgaplayer.e
            public void b(int r1, double r2) {
            }

            @Override // com.opensource.svgaplayer.e
            public void d() {
            }

            @Override // com.opensource.svgaplayer.e
            public void onFinished() {
                this.a.a.q.I();
                a.J(this.a.a);
            }

            @Override // com.opensource.svgaplayer.e
            public void onPause() {
            }
        }

        b(a r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r2) {
            SVGAImageView r3 = this.a.q;
            if (r3 == null) goto L6;
            r3.A();
            this.a.q.setCallback(new C1886a(this));
            return;
        }
    }

    class c implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ a a;

        c(a r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r1) {
            SVGAImageView r2 = this.a.r;
            if (r2 == null) goto L6;
            r2.A();
            return;
        }
    }

    static {
    }

    public a(View r3) {
        super(r3);
        this.j = 4;
        this.k = true;
        this.l = new ArrayList(4);
        this.m = new ArrayList(4);
        this.n = 0;
        this.o = false;
        this.s = false;
        this.t = false;
        this.u = new RunnableC1885a(this);
        this.f = (RoundImageView) r3.findViewById(R.id.card_bg);
        this.g = (TextView) r3.findViewById(R.id.card_title);
        this.h = (RotateListView) r3.findViewById(R.id.card_recommend_list);
        this.i = (NewFriendsTipsView) r3.findViewById(R.id.new_friends_layout);
        this.p = (SVGAImageView) r3.findViewById(R.id.card_recommend_svga);
        this.q = (SVGAImageView) r3.findViewById(R.id.card_new_svga);
        this.r = (SVGAImageView) r3.findViewById(R.id.card_wave_svga);
        this.h.setItemCount(this.j);
        this.h.setRotateCallback(this);
        this.g.setTypeface(FontUtils.b(FontUtils.FontType.WenYueXinQingNianTi));
        com.yy.weight.press.d.c(r3);
        Q(r3);
    }

    static /* synthetic */ void I(a r0) {
        r0.T();
    }

    static /* synthetic */ void J(a r0) {
        r0.N();
    }

    private void N() {
        this.r.setVisibility(0);
        DyResLoader.a.k(this.r, com.yy.hiyo.gamelist.a.f, new c(this));
    }

    private void Q(View r5) {
        int r0 = (int) ((k.d() - w0.d(40.0f)) / 2.0f);
        int r1 = (int) ((r0 * 3.0f) / 8.0f);
        ViewGroup.LayoutParams r2 = r5.getLayoutParams();
        if (r2 != null) goto L5;
        r2 = new ViewGroup.LayoutParams(r0, r1);
    L7:
        if (w.isEmpty() == false) goto L9;
        w = x1.v(r0, r1, true);
    L9:
        r5.setLayoutParams(r2);
        return;
    L5:
        r2.width = r0;
        r2.height = r1;
        goto L7
    }

    private void T() {
        this.t = true;
        NewFriendsTipsView r1 = this.i;
        if (r1 == null) goto L8;
        if (r1.getVisibility() != 0) goto L8;
        this.i.qc();
    L8:
        if (this.h == null) goto L13;
        List<com.yy.hiyo.mixmodule.base.discover.b> r2 = K();
        m.l("BaseRotateHolder", "updateRotateView curRotateIconInfo %d, mRotateIconInfo %d", new Object[]{Integer.valueOf(r.t(r2)), Integer.valueOf(r.t(this.m))});
        if (r.f(r2) == true) goto L14;
        this.h.setItemCount(getItemCount());
        this.h.N(r2);
        return;
    L14:
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public void F() {
        super.F();
        this.o = true;
        RotateListView r0 = this.h;
        if (r0 == null) goto L5;
        r0.setCanAnim(M());
    L5:
        NewFriendsTipsView r1 = this.i;
        if (r1 == null) goto L8;
        r1.setCanAnim(M());
    L8:
        u.Z(this.u);
        u.X(this.u, com.yy.appbase.ui.utils.a.d(10, v));
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public void G(int r1) {
        u.Z(this.u);
        RotateListView r2 = this.h;
        if (r2 == null) goto L5;
        r2.L();
    L5:
        NewFriendsTipsView r3 = this.i;
        if (r3 == null) goto L8;
        r3.stopAllAnimation();
    L8:
        SVGAImageView r4 = this.p;
        if (r4 == null) goto L11;
        r4.v();
    L11:
        SVGAImageView r5 = this.q;
        if (r5 == null) goto L14;
        r5.I();
    L14:
        SVGAImageView r6 = this.r;
        if (r6 == null) goto L18;
        r6.I();
        return;
    }

    public List<com.yy.hiyo.mixmodule.base.discover.b> K() {
        List<com.yy.hiyo.mixmodule.base.discover.b> r0 = this.m;
        monitor-enter(r0);
    L25:
        th = move-exception;
        throw th;
    L5:
        if (r.f(this.m) == true) goto L7;
        int r1 = this.m.size();     // Catch: Throwable -> L25
        if (r1 > this.j) goto L14;
        this.n = 0;     // Catch: Throwable -> L25
        ArrayList r2 = new ArrayList(this.m);     // Catch: Throwable -> L25
        monitor-exit(r0);     // Catch: Throwable -> L25
        return r2;
    L14:
        int r3 = Math.max(0, this.n);     // Catch: Throwable -> L25
        int r4 = this.j;     // Catch: Throwable -> L25
        if ((r3 + r4) >= r1) goto L19;
        this.n = (r4 + r3) - 1;     // Catch: Throwable -> L25
        ArrayList r5 = new ArrayList(this.m.subList(r3, this.n + 1));     // Catch: Throwable -> L25
        monitor-exit(r0);     // Catch: Throwable -> L25
        return r5;
    L19:
        int r6 = r1 - 1;     // Catch: Throwable -> L25
        this.n = r4 - (r6 - r3);     // Catch: Throwable -> L25
        List<com.yy.hiyo.mixmodule.base.discover.b> r7 = this.m.subList(r3, r1);     // Catch: Throwable -> L25
        if ((this.n + 1) <= r1) goto L22;
        this.n = r6;     // Catch: Throwable -> L25
    L22:
        List<com.yy.hiyo.mixmodule.base.discover.b> r8 = this.m.subList(0, this.n + 1);     // Catch: Throwable -> L25
        ArrayList r9 = new ArrayList(r7);     // Catch: Throwable -> L25
        r9.addAll(r8);     // Catch: Throwable -> L25
        monitor-exit(r0);     // Catch: Throwable -> L25
        return r9;
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L25
        return null;
    }

    public void L() {
        if (this.i.getVisibility() != 0) goto L6;
        this.i.setVisibility(8);
        this.h.setVisibility(0);
        return;
    }

    public boolean M() {
        return this.o;
    }

    public void O() {
        this.s = true;
    }

    public void P() {
        this.s = false;
        this.q.setVisibility(0);
        DyResLoader.a.k(this.q, com.yy.hiyo.gamelist.a.k, new b(this));
    }

    public void R() {
        if (this.i.getVisibility() != 8) goto L6;
        this.i.setVisibility(0);
        this.h.setVisibility(4);
        return;
    }

    public void S(List<com.yy.hiyo.mixmodule.base.discover.b> r9, boolean r10) {
        if (r.f(r9) == true) goto L29;
        List<com.yy.hiyo.mixmodule.base.discover.b> r0 = this.m;
        monitor-enter(r0);
        long r3 = 10000;
        if (r10 == true) goto L30;
        long r5 = 10000;
    L10:
        this.m.addAll(r9);     // Catch: Throwable -> L26
        if (r.f(this.m) == true) goto L24;
        RotateListView r11 = this.h;     // Catch: Throwable -> L26
        if (r11 == null) goto L15;
        r11.setCanAnim(M());     // Catch: Throwable -> L26
        this.h.setItemCount(getItemCount());     // Catch: Throwable -> L26
        r5 = this.h.getRemainTime();     // Catch: Throwable -> L26
    L15:
        RotateListView r12 = this.h;     // Catch: Throwable -> L26
        if (r12 != null) goto L18;
    L20:
        u.Z(this.u);     // Catch: Throwable -> L26
        Runnable r13 = this.u;     // Catch: Throwable -> L26
        if (r5 <= 0) goto L23;
        r3 = r5;
    L23:
        u.X(r13, com.yy.appbase.ui.utils.a.d(10, (int) r3));     // Catch: Throwable -> L26
        goto L24
    L18:
        if (r12.getChildCount() > 0) goto L20;
        r5 = 10;
    L24:
        monitor-exit(r0);     // Catch: Throwable -> L26
        return;
    L26:
        th = move-exception;
        throw th;
    L30:
        this.m.clear();     // Catch: Throwable -> L26
        this.n = 0;     // Catch: Throwable -> L26
        r5 = 0;
        goto L10
    }

    @Override // com.yy.hiyo.mixmodule.base.discover.RotateListView.d
    public void b() {
        this.t = false;
        if (this.s == false) goto L6;
        P();
        return;
    }

    protected int getItemCount() {
        int r1 = 4;
        if (this.m.size() > 4) goto L6;
        r1 = this.m.size();
    L6:
        this.j = r1;
        return r1;
    }
}
