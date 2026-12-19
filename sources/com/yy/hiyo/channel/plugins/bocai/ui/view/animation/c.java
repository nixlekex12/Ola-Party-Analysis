package com.yy.hiyo.channel.plugins.bocai.ui.view.animation;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.lifecycle.u;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.e;
import com.opensource.svgaplayer.h;
import com.opensource.svgaplayer.z;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.k;
import com.yy.base.utils.e0;
import com.yy.base.utils.i;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.component.seat.SeatLocationPresenter;
import com.yy.hiyo.channel.plugins.bocai.data.WealthDataService;
import com.yy.hiyo.channel.plugins.bocai.seat.bean.WealthSeatItem;
import com.yy.hiyo.dyres.api.DyResLoader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class c {
    private List<WealthSeatItem> a;
    private com.yy.hiyo.channel.plugins.voiceroom.b b;
    private d c;
    private SeatLocationPresenter d;
    private Map<Long, Point> e;

    class a implements e {
        private boolean a;
        final /* synthetic */ WealthSeatItem b;
        final /* synthetic */ WealthSeatItem c;
        final /* synthetic */ c d;

        a(c r1, WealthSeatItem r2, WealthSeatItem r3) {
            this.d = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.opensource.svgaplayer.e
        public void b(int r4, double r5) {
            if (r4 != 100) goto L10;
            if (ServiceManagerProxy.d() == null) goto L10;
            if (ServiceManagerProxy.d().U(com.yy.hiyo.game.service.e.class) == null) goto L10;
            ((com.yy.hiyo.game.service.e) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.e.class)).play("wealth_open");
        L10:
            if (r4 == 160) goto L12;
        L16:
            if (r4 == 100) goto L18;
            return;
        L18:
            if (c.c(this.d) != null) goto L20;
            return;
        L20:
            if (this.a == true) goto L25;
            c.c(this.d).Hb(this.c);
            this.a = true;
            return;
        L25:
            return;
        L12:
            if (c.c(this.d) == null) goto L16;
            if (this.b.hasShowResult() == true) goto L16;
            com.yy.base.featurelog.d.b("FTWealth", "onStep", new Object[0]);
            c.c(this.d).cb(this.b, this.c);
            this.b.setHasShowResult(true);
            goto L16
        }

        @Override // com.opensource.svgaplayer.e
        public void d() {
        }

        @Override // com.opensource.svgaplayer.e
        public void onFinished() {
            if (c.c(this.d) != null) goto L5;
            return;
        L5:
            if (this.b.hasShowResult() == true) goto L9;
            this.b.setHasShowResult(true);
            com.yy.base.featurelog.d.b("FTWealth", "svga onFinished:%s", new Object[]{this.b});
            c.c(this.d).cb(this.b, this.c);
            c.c(this.d).Hb(this.c);
            return;
        }

        @Override // com.opensource.svgaplayer.e
        public void onPause() {
        }
    }

    class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ WealthSeatItem a;
        final /* synthetic */ SVGAImageView b;
        final /* synthetic */ c c;

        class a implements g.d {
            final /* synthetic */ z a;
            final /* synthetic */ b b;

            a(b r1, z r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.hiyo.hgimage.api.g
            public void onLoadFailed(Exception r5) {
                Bitmap r6 = BitmapFactory.decodeResource(this.b.b.getResources(), R.drawable.icon_gift_default);
                b r0 = this.b;
                c.d(r0.c, r0.b, r6, r0.a.getGameResultInfo(), this.a);
            }

            @Override // com.yy.base.imageloader.g.d
            public void onResourceReady(Bitmap r5) {
                b r0 = this.b;
                c.d(r0.c, r0.b, r5, r0.a.getGameResultInfo(), this.a);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.yy.base.imageloader.g.d
            public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
                k.a(this, r1, r2, r3);
            }

            @Override // com.hiyo.hgimage.api.g
            public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
                k.b(this, r1, r2, r3);
            }
        }

        b(c r1, WealthSeatItem r2, SVGAImageView r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r3) {
            com.yy.base.featurelog.d.b("FTWealth", "onFailed:%s", new Object[]{r3.toString()});
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r5) {
            com.yy.base.featurelog.d.b("FTWealth", "onFinished", new Object[0]);
            WealthSeatItem r1 = this.a;
            if (r1 != null) goto L7;
            com.yy.base.featurelog.d.b("FTWealth", "onFinished wealthSeatItem null", new Object[0]);
            return;
        L7:
            if (r1.getGameResultInfo() != null) goto L11;
            com.yy.base.featurelog.d.b("FTWealth", "onFinished gameResult null", new Object[0]);
            return;
        L11:
            if (TextUtils.isEmpty(this.a.getGameResultInfo().c()) == false) goto L14;
            Bitmap r0 = com.yy.base.memoryrecycle.b.l(this.b.getResources(), R.drawable.icon_gift_default);
            c.d(this.c, this.b, r0, this.a.getGameResultInfo(), r5);
            return;
        L14:
            g.H(this.b.getContext(), this.a.getGameResultInfo().c(), new a(this, r5));
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.bocai.ui.view.animation.c$c, reason: collision with other inner class name */
    class C1557c implements u<Map<Long, Point>> {
        final /* synthetic */ c a;

        C1557c(c r1) {
            this.a = r1;
        }

        public void a(@Nullable Map<Long, Point> r6) {
            com.yy.base.featurelog.d.b("FTWealth", "onChanged:%s", new Object[]{r6});
            if (r.g(r6) == true) goto L8;
            Iterator<Long> r0 = r6.keySet().iterator();
        L6:
            if (r0.hasNext() == false) goto L10;
            long r1 = r0.next().longValue();
            c.e(this.a).put(Long.valueOf(r1), r6.get(Long.valueOf(r1)));
            goto L6
        L10:
            return;
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(@Nullable Map<Long, Point> r1) {
            a(r1);
        }
    }

    public interface d {
        void Hb(WealthSeatItem r1);

        void cb(WealthSeatItem r1, WealthSeatItem r2);
    }

    public c(com.yy.hiyo.channel.cbase.context.c r2, d r3) {
        this.a = new ArrayList();
        this.e = new HashMap();
        this.d = (SeatLocationPresenter) r2.getPresenter(SeatLocationPresenter.class);
        this.c = r3;
    }

    public static /* synthetic */ void a(c r0, WealthSeatItem r1, WealthSeatItem r2) {
        r0.l(r1, r2);
    }

    public static /* synthetic */ void b(c r0, WealthSeatItem r1, WealthSeatItem r2) {
        r0.k(r1, r2);
    }

    static /* synthetic */ d c(c r0) {
        return r0.c;
    }

    static /* synthetic */ void d(c r0, SVGAImageView r1, Bitmap r2, com.yy.hiyo.channel.plugins.bocai.data.bean.a r3, z r4) {
        r0.m(r1, r2, r3, r4);
    }

    static /* synthetic */ Map e(c r0) {
        return r0.e;
    }

    private void f(long r4, SVGAImageView r6) {
        SeatLocationPresenter r0 = this.d;
        if (r0 != null) goto L7;
        com.yy.base.featurelog.d.b("FTWealth", "addSvga presenter null", new Object[0]);
        return;
    L7:
        if (r0.isDestroyed() == false) goto L11;
        com.yy.base.featurelog.d.b("FTWealth", "addSvga presenter destroy", new Object[0]);
        return;
    L11:
        if (this.d.K1(false).f() != null) goto L17;
        if (this.e.containsKey(Long.valueOf(r4)) == false) goto L20;
        g(this.e.get(Long.valueOf(r4)), r6);
        return;
    L20:
        return;
    L17:
        if (this.d.K1(false).f().containsKey(Long.valueOf(r4)) == false) goto L21;
        g(this.d.K1(false).f().get(Long.valueOf(r4)), r6);
        return;
    }

    private void g(Point r6, SVGAImageView r7) {
        com.yy.base.featurelog.d.b("FTWealth", "addSvgaToPage:%s", new Object[]{r6});
        if (r6 != null) goto L6;
        com.yy.base.featurelog.d.b("FTWealth", "addSvgaToPage point null", new Object[0]);
        return;
    L6:
        r7.setLayoutParams(new ViewGroup.LayoutParams(w0.d(50.0f), w0.d(50.0f)));
        if ((this.b.o() instanceof ViewGroup) == false) goto L9;
        ((ViewGroup) this.b.o()).addView(r7);
    L9:
        r7.setLoops(1);
        if (e0.i() == false) goto L12;
        int r0 = r6.x + (w0.d(50.0f) / 2);
    L13:
        r7.setX(r0);
        r7.setY(r6.y - (w0.d(50.0f) / 2));
        return;
    L12:
        r0 = r6.x - (w0.d(50.0f) / 2);
        goto L13
    }

    private SVGAImageView i(WealthSeatItem r7) {
        SeatLocationPresenter r0 = this.d;
        if (r0 != null) goto L6;
        return null;
    L6:
        if (r0.isDestroyed() == false) goto L9;
        return null;
    L9:
        if (this.d.K1(false).f() != null) goto L20;
        if (this.e.containsKey(Long.valueOf(r7.uid)) == false) goto L18;
        Point r8 = this.e.get(Long.valueOf(r7.uid));
        if (r8 == null) goto L18;
        if (r8.y < 300) goto L18;
        return new YYSvgaImageView(((com.yy.hiyo.channel.cbase.context.c) this.d.getMvpContext()).getContext());
    L18:
        return null;
    L20:
        if (this.d.K1(false).f().containsKey(Long.valueOf(r7.uid)) == false) goto L28;
        Point r9 = this.d.K1(false).f().get(Long.valueOf(r7.uid));
        if (r9 == null) goto L27;
        if (r9.y >= 300) goto L27;
        return null;
    L27:
        return new YYSvgaImageView(((com.yy.hiyo.channel.cbase.context.c) this.d.getMvpContext()).getContext());
    L28:
        return null;
    }

    private com.yy.hiyo.dyres.inner.d j() {
        com.yy.hiyo.dyres.inner.d r0 = com.yy.hiyo.channel.plugins.bocai.e.a;
        com.yy.hiyo.channel.plugins.bocai.data.bean.d r1 = WealthDataService.INSTANCE.getWealthDataModel().b();
        if (r1 == null) goto L17;
        int r2 = r1.c();
        if (r2 != 1) goto L8;
        return r0;
    L8:
        if (r2 != 2) goto L11;
        return com.yy.hiyo.channel.plugins.bocai.e.g;
    L11:
        if (r2 != 3) goto L14;
        return com.yy.hiyo.channel.plugins.bocai.e.h;
    L14:
        if (r2 == 4) goto L16;
        return r0;
    L16:
        return com.yy.hiyo.channel.plugins.bocai.e.b;
    L17:
        return r0;
    }

    private /* synthetic */ void k(WealthSeatItem r2, WealthSeatItem r3) {
        d r0 = this.c;
        if (r0 == null) goto L6;
        r0.cb(r2, r3);
        this.c.Hb(r3);
        return;
    }

    private /* synthetic */ void l(WealthSeatItem r2, WealthSeatItem r3) {
        d r0 = this.c;
        if (r0 == null) goto L6;
        r0.cb(r2, r3);
        this.c.Hb(r3);
        return;
    }

    private void m(SVGAImageView r4, Bitmap r5, com.yy.hiyo.channel.plugins.bocai.data.bean.a r6, z r7) {
        SVGADynamicEntity r0 = new SVGADynamicEntity();
        r0.n(r5, "gift");
        TextPaint r8 = new TextPaint();
        r8.setColor(i.e("#ffec00"));
        r8.setTextSize(24.0f);
        r0.r("x" + r6.b(), r8, "number");
        r4.setImageDrawable(new h(r7, r0));
        r4.A();
        WealthDataService.INSTANCE.getWealthDataModel().y(r6.d());
    }

    private void n(SVGAImageView r4, WealthSeatItem r5) {
        DyResLoader.a.k(r4, j(), new b(this, r5, r4));
    }

    private void s(SVGAImageView r2, WealthSeatItem r3, WealthSeatItem r4) {
        if (r3 != null) goto L5;
        com.yy.base.featurelog.d.b("FTWealth", "showSvga wealthSeatItem null", new Object[0]);
        return;
    L5:
        n(r2, r3);
        r2.setCallback(new a(this, r3, r4));
    }

    public void h() {
        this.a.clear();
        this.c = null;
    }

    public void o(List<WealthSeatItem> r1) {
        this.a = r1;
    }

    public void p(com.yy.hiyo.channel.plugins.voiceroom.b r1) {
        this.b = r1;
    }

    public void q(com.yy.hiyo.channel.cbase.context.c r2, com.yy.hiyo.channel.cbase.tools.h r3) {
        if (r3 != null) goto L6;
        com.yy.base.featurelog.d.b("FTWealth", "setSeatLocationCallback callback null", new Object[0]);
        return;
    L6:
        r3.K1(false).j(r2.G2(), new C1557c(this));
    }

    public void r(final WealthSeatItem r7) {
        if (r7 != null) goto L6;
        com.yy.base.featurelog.d.b("FTWealth", "showSeatAnimation list null", new Object[0]);
        return;
    L6:
        com.yy.base.featurelog.d.b("FTWealth", "showSeatAnimation:%s", new Object[]{r7});
        SVGAImageView r3 = i(r7);
        final WealthSeatItem r5 = null;
        int r4 = this.a.indexOf(r7) + 1;
        if (r4 >= this.a.size()) goto L9;
        r5 = this.a.get(r4);
    L9:
        if (r3 != null) goto L13;
        com.yy.base.featurelog.d.b("FTWealth", "showSeatAnimation svga null", new Object[0]);
        com.yy.base.taskexecutor.u.X(new com.yy.hiyo.channel.plugins.bocai.ui.view.animation.a(this, r7, r5), 3600);
        return;
    L13:
        if (r7.hasShowResult() == false) goto L16;
        com.yy.base.featurelog.d.b("FTWealth", "showSeatAnimation hasShowResult true", new Object[0]);
        com.yy.base.taskexecutor.u.W(new com.yy.hiyo.channel.plugins.bocai.ui.view.animation.b(this, r7, r5));
        return;
    L16:
        f(r7.uid, r3);
        s(r3, r7, r5);
    }
}
