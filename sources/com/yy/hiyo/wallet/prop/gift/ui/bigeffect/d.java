package com.yy.hiyo.wallet.prop.gift.ui.bigeffect;

import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.alphaplayer.AlphaVideoPlayer;
import com.yy.hiyo.channel.base.service.v;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import okio.Segment;

/* JADX INFO: loaded from: classes9.dex */
public class d extends com.yy.hiyo.wallet.prop.gift.effect.a<com.yy.hiyo.wallet.prop.gift.ui.bigeffect.a> {
    private ViewGroup c;
    private n d;
    private com.yy.hiyo.wallet.base.revenue.gift.event.d f;
    private com.yy.hiyo.wallet.base.revenue.gift.event.a g;
    private boolean h;
    private boolean i;
    private s j;

    class a implements com.yy.hiyo.wallet.base.revenue.gift.event.e<GiftItemInfo> {
        final /* synthetic */ com.yy.hiyo.wallet.base.revenue.gift.bean.d a;
        final /* synthetic */ d b;

        a(d r1, com.yy.hiyo.wallet.base.revenue.gift.bean.d r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(GiftItemInfo r3) {
            d.s(this.b, this.a, r3);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(GiftItemInfo r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r2, String r3) {
            d.s(this.b, this.a, null);
        }
    }

    class b implements com.yy.hiyo.wallet.base.revenue.gift.event.e<GiftItemInfo> {
        final /* synthetic */ com.yy.hiyo.wallet.base.revenue.gift.bean.d a;
        final /* synthetic */ d b;

        b(d r1, com.yy.hiyo.wallet.base.revenue.gift.bean.d r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(GiftItemInfo r12) {
            if (r12 == null) goto L5;
            GiftItemInfo.EffectResourceConfig r13 = r12.getCpEffectResource();
            d.u(this.b, this.a, r13.getReplaceConfig(), r13.getSvga(), r13.getFullScreenSvga(), r13.getReplaceSvga(), "", r13.getVideo(), r13.getVideoSize(), r13.getVideoReplaceSvga(), r13.getVideoReplaceConfig());
            d.v(this.b);
            return;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(GiftItemInfo r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r1, String r2) {
        }
    }

    class c implements m {
        final /* synthetic */ com.yy.base.callback.a a;
        final /* synthetic */ d b;

        c(d r1, com.yy.base.callback.a r2) {
            this.b = r1;
            this.a = r2;
        }

        public static /* synthetic */ void c(c r0, com.yy.base.callback.a r1) {
            r0.d(r1);
        }

        private /* synthetic */ void d(com.yy.base.callback.a r3) {
            ((com.yy.appbase.degrade.a) ServiceManagerProxy.getService(com.yy.appbase.degrade.a.class)).nB("big_effect");
            d.x(this.b);
            r3.onResponse(Boolean.TRUE);
        }

        @Override // com.yy.hiyo.wallet.prop.gift.ui.bigeffect.m
        public boolean a() {
            if (d.w(this.b).u() != 2) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.yy.hiyo.wallet.prop.gift.ui.bigeffect.m
        public void b() {
            final com.yy.base.callback.a r0 = this.a;
            com.yy.base.taskexecutor.u.W(new e(this, r0));
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.prop.gift.ui.bigeffect.d$d, reason: collision with other inner class name */
    class C2526d extends v {
        final /* synthetic */ d c;

        C2526d(d r1, int r2) {
            this.c = r1;
            super(r2);
        }

        public static /* synthetic */ void c(C2526d r0, Function0 r1, Boolean r2) {
            r0.e(r1, r2);
        }

        public static /* synthetic */ Unit d(C2526d r0, com.yy.hiyo.wallet.prop.gift.ui.bigeffect.a r1, Function0 r2) {
            return r0.f(r1, r2);
        }

        private /* synthetic */ void e(Function0 r1, Boolean r2) {
            r1.invoke();
            d.v(this.c);
        }

        private /* synthetic */ Unit f(com.yy.hiyo.wallet.prop.gift.ui.bigeffect.a r3, final Function0 r4) {
            this.c.J(r3, new g(this, r4));
            return null;
        }

        @Override // com.yy.hiyo.channel.base.service.v
        public void b(@NonNull final Function0<Unit> r4) {
            final com.yy.hiyo.wallet.prop.gift.ui.bigeffect.a r0 = (com.yy.hiyo.wallet.prop.gift.ui.bigeffect.a) d.y(this.c);
            d.z(this.c).e(r0, new f(this, r0, r4));
        }
    }

    public d(ViewGroup r2, com.yy.hiyo.wallet.base.revenue.gift.event.d r3, com.yy.hiyo.wallet.base.revenue.gift.event.a r4) {
        super(r3);
        this.j = new s();
        this.c = r2;
        this.f = r3;
        this.g = r4;
    }

    private /* synthetic */ void E() {
        if (this.d == null) goto L5;
        ((com.yy.appbase.degrade.a) ServiceManagerProxy.getService(com.yy.appbase.degrade.a.class)).nB("big_effect");
    L5:
        K();
        this.d = null;
        this.c = null;
    }

    private void G() {
        int r1 = 0;
        if (this.i == false) goto L5;
    L32:
        com.yy.base.logger.m.d("BigEffectPresenter", "next isDestroy %s, cid %s", new Object[]{Boolean.valueOf(this.i), com.yy.base.env.l.l()});
        return;
    L5:
        if (com.yy.base.utils.r.e(com.yy.base.env.l.l()) == true) goto L32;
        if (j() == false) goto L14;
        com.yy.hiyo.wallet.base.revenue.gift.event.a r0 = this.g;
        if (r0 == null) goto L34;
        r0.onFinish();
        return;
    L34:
        return;
    L14:
        if (this.d == null) goto L16;
        return;
    L16:
        if (this.h == true) goto L37;
        com.yy.hiyo.wallet.prop.gift.ui.bigeffect.a r2 = m();
        if (r2 != null) goto L21;
    L30:
        G();
        return;
    L21:
        if (com.yy.base.utils.r.e(com.yy.base.env.l.l()) == true) goto L30;
        com.yy.hiyo.channel.base.service.j r3 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(com.yy.base.env.l.l());
        if (r3 != null) goto L26;
        G();
        return;
    L26:
        com.yy.hiyo.channel.base.service.u r4 = r3.U2();
        if (r2.f != com.yy.appbase.account.b.n()) goto L29;
        r1 = -128;
    L29:
        r4.b(new C2526d(this, r1));
        return;
    }

    private p H(GiftItemInfo.ReplaceConfig r8, String r9) {
        if (r8 != null) goto L6;
        com.yy.base.logger.m.d("BigEffectPresenter", "parseReplaceSvga parse expand fail, for jo is null", new Object[0]);
        return null;
    L6:
        return new p(r8.getSvgaSize(), r8.getReplaceType(), r8.getTextColor(), r8.getTextSize(), r9);
    }

    private void K() {
        ViewGroup r0 = this.c;
        if (r0 == null) goto L9;
        n r1 = this.d;
        if (r1 == null) goto L9;
        if (r0.indexOfChild(r1.getContentView()) < 0) goto L9;
        this.c.removeView(this.d.getContentView());
    L9:
        this.d = null;
    }

    private void N(@NonNull com.yy.hiyo.wallet.base.revenue.gift.bean.d r13, GiftItemInfo r14) {
        if (r14 != null) goto L4;
    L8:
        if (r14 != null) goto L10;
    L19:
        G();
        return;
    L10:
        if (r13.i() == null) goto L19;
        if (TextUtils.isEmpty(r13.i().c()) == true) goto L19;
        HashMap<String, GiftItemInfo.LevelMultipleSvgas> r0 = r14.getLevelMultipleSvgas();
        if (r0 == null) goto L19;
        GiftItemInfo.LevelMultipleSvgas r1 = r0.get(r13.i().c());
        if (r1 == null) goto L18;
        String r4 = r1.getSvga();
        String r5 = r1.getFullScreenSvga();
        String r6 = r1.getReplaceSvga();
        String r8 = r1.getVideo();
        String r9 = r1.getVideoSize();
        String r10 = r14.getVideoReplaceSvga();
        GiftItemInfo.ReplaceConfig r11 = r14.getVideoReplaceConfig();
        O(r13, r1.getReplaceConfig(), r4, r5, r6, "", r8, r9, r10, r11);
        goto L19
    L18:
        com.yy.base.logger.m.d("BigEffectPresenter", "levelMultipleSvgas is null", new Object[0]);
        goto L19
    L4:
        if (r13.A(8) == false) goto L6;
    L7:
        String r7 = r14.getSvga();
        String r12 = r14.getFullScreenSvga();
        String r15 = r14.getReplaceSvga();
        String r16 = r14.getVideo();
        String r17 = r14.getVideoSize();
        String r18 = r14.getVideoReplaceSvga();
        GiftItemInfo.ReplaceConfig r19 = r14.getVideoReplaceConfig();
        O(r13, r14.getSvgaReplaceConfig(), r7, r12, r15, r14.getTinySvga(), r16, r17, r18, r19);
        goto L8
    L6:
        if (r13.A(Segment.SHARE_MINIMUM) == false) goto L8;
        goto L7
    }

    private void O(com.yy.hiyo.wallet.base.revenue.gift.bean.d r4, GiftItemInfo.ReplaceConfig r5, String r6, String r7, String r8, String r9, String r10, String r11, String r12, GiftItemInfo.ReplaceConfig r13) {
        p r1 = null;
        if (TextUtils.isEmpty(r10) == true) goto L5;
        l r0 = new l(r10, r11, r12, r13);
    L6:
        int r14 = 1;
        if (TextUtils.isEmpty(r9) == true) goto L10;
        r14 = 2;
        r6 = r9;
    L10:
        if (TextUtils.isEmpty(r7) == true) goto L13;
        String r15 = r7;
        int r16 = 3;
    L17:
        if (TextUtils.isEmpty(r15) == false) goto L21;
        if (TextUtils.isEmpty(r10) == false) goto L21;
        return;
    L21:
        if (r4.h().h() != null) goto L23;
        return;
    L23:
        if ((r4 instanceof com.yy.hiyo.wallet.base.revenue.gift.bean.c) == false) goto L30;
        Iterator<com.yy.hiyo.wallet.base.revenue.gift.bean.f> r2 = r4.h().h().iterator();
    L26:
        if (r2.hasNext() == false) goto L42;
        com.yy.hiyo.wallet.base.revenue.gift.bean.f r17 = r2.next();
        if (((com.yy.hiyo.wallet.base.revenue.gift.bean.c) r4).E().contains(Long.valueOf(r17.b())) == false) goto L26;
        l(C(r4, r15, r0, r1, r16, r17));
        goto L26
    L42:
        return;
    L30:
        Iterator<com.yy.hiyo.wallet.base.revenue.gift.bean.f> r3 = r4.h().h().iterator();
    L32:
        if (r3.hasNext() == false) goto L43;
        l(C(r4, r15, r0, r1, r16, r3.next()));
        goto L32
    L43:
        return;
    L13:
        if (TextUtils.isEmpty(r8) == true) goto L15;
        r1 = H(r5, r8);
        r15 = r8;
        r16 = 4;
        goto L17
    L15:
        r15 = r6;
        r16 = r14;
        goto L17
    L5:
        r0 = null;
        goto L6
    }

    public static /* synthetic */ void p(d r0) {
        r0.G();
    }

    public static /* synthetic */ void r(d r0) {
        r0.E();
    }

    static /* synthetic */ void s(d r0, com.yy.hiyo.wallet.base.revenue.gift.bean.d r1, GiftItemInfo r2) {
        r0.N(r1, r2);
    }

    static /* synthetic */ void u(d r0, com.yy.hiyo.wallet.base.revenue.gift.bean.d r1, GiftItemInfo.ReplaceConfig r2, String r3, String r4, String r5, String r6, String r7, String r8, String r9, GiftItemInfo.ReplaceConfig r10) {
        r0.O(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10);
    }

    static /* synthetic */ void v(d r0) {
        r0.G();
    }

    static /* synthetic */ com.yy.hiyo.wallet.base.revenue.gift.event.d w(d r0) {
        return r0.f;
    }

    static /* synthetic */ void x(d r0) {
        r0.K();
    }

    static /* synthetic */ Object y(d r0) {
        return r0.o();
    }

    static /* synthetic */ s z(d r0) {
        return r0.j;
    }

    public void A(@NonNull com.yy.hiyo.wallet.base.revenue.gift.bean.d r2) {
        com.yy.base.logger.m.o();
        if (r2.x() == false) goto L5;
        return;
    L5:
        D(r2, new a(this, r2));
    }

    public void B(com.yy.hiyo.wallet.base.revenue.gift.bean.d r2) {
        D(r2, new b(this, r2));
    }

    @NonNull
    public com.yy.hiyo.wallet.prop.gift.ui.bigeffect.a C(com.yy.hiyo.wallet.base.revenue.gift.bean.d r11, String r12, l r13, p r14, int r15, com.yy.hiyo.wallet.base.revenue.gift.bean.f r16) {
        return new com.yy.hiyo.wallet.prop.gift.ui.bigeffect.a(r11, r12, r15, r14, r16.b(), r16.a(), r13);
    }

    @Nullable
    public void D(@NonNull com.yy.hiyo.wallet.base.revenue.gift.bean.d r1, com.yy.hiyo.wallet.base.revenue.gift.event.e<GiftItemInfo> r2) {
        r2.b(r1.p());
    }

    public void I() {
        this.h = true;
        com.yy.base.logger.m.l("BigEffectPresenter", "pauseSvgaQueue", new Object[0]);
    }

    public void J(com.yy.hiyo.wallet.prop.gift.ui.bigeffect.a r3, com.yy.base.callback.a<Boolean> r4) {
        if (this.c != null) goto L7;
    L4:
        r4.onResponse(Boolean.TRUE);
        return;
    L7:
        if (this.f.l() != 19) goto L9;
        M(((com.yy.hiyo.wallet.base.k) ServiceManagerProxy.c().U(com.yy.hiyo.wallet.base.k.class)).SI());
    L9:
        if (r3 == null) goto L4;
        ((com.yy.appbase.degrade.a) ServiceManagerProxy.getService(com.yy.appbase.degrade.a.class)).d5("big_effect");
        if (r3.t != null) goto L14;
    L16:
        n r0 = new BigEffectView(this.c.getContext());
    L17:
        this.d = r0;
        this.d.setPresenter(new c(this, r4));
        ViewGroup.LayoutParams r5 = new ViewGroup.LayoutParams(-1, -1);
        this.c.addView(this.d.getContentView(), r5);
        this.d.Z8(r3);
        com.yy.hiyo.wallet.base.revenue.gift.event.a r6 = this.g;
        if (r6 == null) goto L21;
        r6.v();
        return;
    L21:
        return;
    L14:
        if (AlphaVideoPlayer.F() == false) goto L16;
        r0 = new u(this.c.getContext());
        goto L17
    }

    public void L() {
        this.h = false;
        com.yy.base.logger.m.l("BigEffectPresenter", "resumeSvgaQueue", new Object[0]);
        com.yy.base.taskexecutor.u.W(new com.yy.hiyo.wallet.prop.gift.ui.bigeffect.b(this));
    }

    public void M(boolean r2) {
        if (r2 == true) goto L4;
        int r0 = 4;
        if (this.c.getVisibility() != 4) goto L10;
        return;
    L10:
        ViewGroup r3 = this.c;
    L11:
        r3.setVisibility(r0);
        return;
    L4:
        if (this.c.getVisibility() != 0) goto L6;
        return;
    L6:
        r3 = this.c;
        r0 = 0;
        goto L11
    }

    @Override // com.yy.hiyo.wallet.prop.gift.effect.a
    public void h() {
        com.yy.base.logger.m.l("BigEffectPresenter", "destroy", new Object[0]);
        super.h();
        this.i = true;
        com.yy.base.taskexecutor.u.W(new com.yy.hiyo.wallet.prop.gift.ui.bigeffect.c(this));
    }
}
