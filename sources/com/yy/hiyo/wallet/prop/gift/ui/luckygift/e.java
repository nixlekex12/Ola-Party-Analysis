package com.yy.hiyo.wallet.prop.gift.ui.luckygift;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import biz.ESexType;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.a0;
import com.yy.appbase.service.g0;
import com.yy.appbase.util.x;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.e0;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.wallet.base.k;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.weight.image.CircleImageView;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class e extends YYConstraintLayout implements com.yy.hiyo.wallet.prop.gift.ui.luckygift.b {
    private ViewGroup d;
    private YYTextView f;
    private YYTextView g;
    private CircleImageView h;
    private ConstraintLayout i;
    private ConstraintLayout j;
    private com.yy.hiyo.wallet.prop.gift.ui.luckygift.a k;
    private boolean l;
    private boolean m;
    private boolean n;
    private boolean o;
    private AnimatorSet p;
    private AnimatorSet q;
    private ObjectAnimator r;
    private ObjectAnimator s;

    class a implements com.yy.hiyo.wallet.base.revenue.gift.event.e<GiftItemInfo> {
        final /* synthetic */ com.yy.hiyo.wallet.prop.gift.data.bean.f a;
        final /* synthetic */ UserInfoKS b;
        final /* synthetic */ e c;

        a(e r1, com.yy.hiyo.wallet.prop.gift.data.bean.f r2, UserInfoKS r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        public void a(GiftItemInfo r4) {
            e.r3(this.c, this.a, this.b, r4);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(GiftItemInfo r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r2, String r3) {
            com.yy.base.featurelog.d.b("FTLuckyGift", "showCurUserWin (INSTANT), onFailed giftItemInfo = null", new Object[0]);
        }
    }

    class b implements com.yy.hiyo.wallet.base.revenue.gift.event.e<GiftItemInfo> {
        final /* synthetic */ com.yy.hiyo.wallet.prop.gift.data.bean.f a;
        final /* synthetic */ e b;

        b(e r1, com.yy.hiyo.wallet.prop.gift.data.bean.f r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(GiftItemInfo r7) {
            if (r7 == null) goto L5;
            ToastUtils.q(this.b.getContext(), String.format(x0.k(R.string.tips_new_lucky_gift_toast), new Object[]{r7.getName(), Long.valueOf(this.a.a())}), 0);
        L5:
            if (r7 != null) goto L8;
            com.yy.base.featurelog.d.b("FTLuckyGift", "showCurUserWin (INSTANT), giftItemInfo = null", new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(GiftItemInfo r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r2, String r3) {
            com.yy.base.featurelog.d.b("FTLuckyGift", "showCurUserWin (INSTANT), onFailed giftItemInfo = null", new Object[0]);
        }
    }

    class c implements View.OnClickListener {
        final /* synthetic */ e a;

        c(e r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            e.s3(this.a);
        }
    }

    class d implements a0 {
        final /* synthetic */ com.yy.hiyo.wallet.prop.gift.data.bean.e a;
        final /* synthetic */ e b;

        class a implements com.yy.hiyo.wallet.base.revenue.gift.event.e<GiftItemInfo> {
            final /* synthetic */ List a;
            final /* synthetic */ d b;

            a(d r1, List r2) {
                this.b = r1;
                this.a = r2;
            }

            public void a(GiftItemInfo r4) {
                d r0 = this.b;
                e.t3(r0.b, this.a, r4, r0.a);
            }

            @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
            public /* bridge */ /* synthetic */ void b(GiftItemInfo r1) {
                a(r1);
            }

            @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
            public void onFailed(int r2, String r3) {
                com.yy.base.featurelog.d.b("FTLuckyGift", "showWinBroadcast, giftItemInfo = null", new Object[0]);
            }
        }

        d(e r1, com.yy.hiyo.wallet.prop.gift.data.bean.e r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r1, String r2, String r3) {
            com.yy.base.featurelog.d.b("FTLuckyGift", "showWinBroadcast, get user info error : %s", new Object[]{r3});
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r3, List<UserInfoKS> r4) {
            ((k) ServiceManagerProxy.getService(k.class)).K6(this.a.b(), new a(this, r4));
        }

        @Override // com.yy.appbase.service.callback.a0
        public int id() {
            return 0;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.prop.gift.ui.luckygift.e$e, reason: collision with other inner class name */
    class RunnableC2533e implements Runnable {
        final /* synthetic */ e a;

        RunnableC2533e(e r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            e.u3(this.a);
        }
    }

    class f implements Runnable {
        final /* synthetic */ e a;

        class a implements Runnable {
            final /* synthetic */ f a;

            a(f r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                e.w3(this.a.a);
            }
        }

        f(e r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            e.v3(this.a).start();
            com.yy.base.featurelog.d.b("FTLuckyGift", "BroadcastAnimOut start", new Object[0]);
            u.X(new a(this), 300);
        }
    }

    class g implements Runnable {
        final /* synthetic */ e a;

        g(e r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            e.y3(this.a);
        }
    }

    class h implements Runnable {
        final /* synthetic */ e a;

        h(e r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            e.s3(this.a);
        }
    }

    class i implements Runnable {
        final /* synthetic */ e a;

        i(e r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            e.z3(this.a);
        }
    }

    private e(Context r2) {
        this(r2, null);
    }

    private e(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    private e(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    public e(ViewGroup r2) {
        this(r2.getContext());
        this.d = r2;
        B3();
    }

    private void B3() {
        LayoutInflater.from(getContext()).inflate(R.layout.layout_lucky_gift, this);
        this.h = (CircleImageView) findViewById(R.id.civ_avatar);
        this.i = (ConstraintLayout) findViewById(R.id.cl_pool_win_container);
        this.j = (ConstraintLayout) findViewById(R.id.cl_broadcast_container);
        this.f = (YYTextView) findViewById(R.id.tv_win_pool);
        this.g = (YYTextView) findViewById(R.id.tv_broadcast);
        if (e0.f() == false) goto L5;
        YYTextView r0 = this.g;
        int r1 = 3;
    L6:
        r0.setTextDirection(r1);
        if (this.d != null) goto L9;
    L12:
        D3();
        return;
    L9:
        if (getParent() == null) goto L11;
        ((ViewGroup) getParent()).removeView(this);
    L11:
        this.d.addView(this);
        goto L12
    L5:
        r0 = this.g;
        r1 = 4;
        goto L6
    }

    private void C3() {
        com.yy.base.featurelog.d.b("FTLuckyGift", "hidePrizePool, mIsPrizePoolWinShowing = %s, mIsPrizePoolWinIn = %s, mIsPrizePoolWinOut = %s", new Object[]{Boolean.valueOf(this.n), Boolean.valueOf(this.l), Boolean.valueOf(this.m)});
        if (this.n == true) goto L5;
        return;
    L5:
        if (this.l == false) goto L7;
        return;
    L7:
        if (this.m == true) goto L12;
        this.q.start();
        O3();
        u.X(new i(this), 300);
        return;
    }

    private void D3() {
        AnimatorSet r0 = com.yy.base.ani.f.a();
        this.p = r0;
        com.yy.base.ani.a.c(r0, this, "");
        AnimatorSet r1 = com.yy.base.ani.f.a();
        this.q = r1;
        com.yy.base.ani.a.c(r1, this, "");
        this.p.play(com.yy.base.ani.g.b(this.i, "scaleX", new float[]{0.0f, 1.0f})).with(com.yy.base.ani.g.b(this.i, "scaleY", new float[]{0.0f, 1.0f}));
        this.q.play(com.yy.base.ani.g.b(this.i, "scaleX", new float[]{1.0f, 0.0f})).with(com.yy.base.ani.g.b(this.i, "scaleY", new float[]{1.0f, 0.0f}));
        this.p.setDuration(300);
        this.q.setDuration(300);
        this.r = ObjectAnimator.ofFloat(this.j, "translationX", new float[]{a1.f().m(), 0.0f});
        this.s = ObjectAnimator.ofFloat(this.j, "translationX", new float[]{0.0f, a1.f().m()});
        this.r.setDuration(300);
        this.s.setDuration(300);
    }

    private void H3() {
        com.yy.base.featurelog.d.b("FTLuckyGift", "onBroadcastAnimInEnd", new Object[0]);
        u.X(new f(this), 3000);
    }

    private void J3() {
        this.o = true;
        com.yy.base.featurelog.d.b("FTLuckyGift", "onBroadcastAnimInStart", new Object[0]);
    }

    private void K3() {
        this.o = false;
        this.j.setVisibility(8);
        ((YYImageView) findViewById(R.id.iv_bg_win)).setImageDrawable(null);
        this.k.C6();
        com.yy.base.featurelog.d.b("FTLuckyGift", "onBroadcastAnimOutEnd", new Object[0]);
    }

    private void L3() {
        this.l = false;
        u.X(new h(this), 3000);
        com.yy.base.featurelog.d.b("FTLuckyGift", "onPrizePoolAnimInEnd", new Object[0]);
    }

    private void M3() {
        this.l = true;
        this.n = true;
        com.yy.base.featurelog.d.b("FTLuckyGift", "onPrizePoolAnimInStart", new Object[0]);
    }

    private void N3() {
        setBackgroundColor(0);
        this.m = false;
        this.n = false;
        setClickable(false);
        this.i.setVisibility(8);
        this.k.hc();
        com.yy.base.featurelog.d.b("FTLuckyGift", "onPrizePoolAnimOutStart", new Object[0]);
    }

    private void O3() {
        this.m = true;
        com.yy.base.featurelog.d.b("FTLuckyGift", "onPrizePoolAnimOutStart", new Object[0]);
    }

    private void P3(List<UserInfoKS> r8, GiftItemInfo r9, com.yy.hiyo.wallet.prop.gift.data.bean.e r10) {
        if (r9 != null) goto L5;
    L10:
        if (r9 != null) goto L13;
        com.yy.base.featurelog.d.b("FTLuckyGift", "showWinBroadcast, giftItemInfo = null", new Object[0]);
    L13:
        if (r.f(r8) == false) goto L16;
        com.yy.base.featurelog.d.b("FTLuckyGift", "showWinBroadcast, get user info list is empty", new Object[0]);
        return;
    L16:
        return;
    L5:
        if (r.f(r8) == true) goto L10;
        UserInfoKS r2 = r8.get(0);
        if (r2 == null) goto L9;
        this.g.setText(String.format(x0.k(R.string.tips_lucky_gift_win_broadcast), new Object[]{x.b(r2.nick, 7), p1.t(r10.a(), 1), r9.getName()}));
        Q3();
        goto L10
    L9:
        com.yy.base.featurelog.d.b("FTLuckyGift", "showWinBroadcast, userInfo = null", new Object[0]);
        goto L10
    }

    private void Q3() {
        com.yy.base.featurelog.d.b("FTLuckyGift", "startBroadcastAnimIn", new Object[0]);
        this.j.setVisibility(0);
        RecycleImageView r0 = (RecycleImageView) findViewById(R.id.iv_bg_win);
        DyResLoader.a.f(r0, com.yy.hiyo.wallet.a.a);
        this.r.start();
        J3();
        u.X(new RunnableC2533e(this), 300);
    }

    private void R3() {
        this.i.setVisibility(0);
        setBackgroundColor(1275068416);
        this.p.start();
        M3();
        u.X(new g(this), 300);
        com.yy.base.featurelog.d.b("FTLuckyGift", "startPrizePoolAnimIn", new Object[0]);
    }

    private void S3(com.yy.hiyo.wallet.prop.gift.data.bean.f r7, UserInfoKS r8, GiftItemInfo r9) {
        if (r9 != null) goto L5;
    L13:
        if (r9 != null) goto L16;
        com.yy.base.featurelog.d.b("FTLuckyGift", "showCurUserWin (PERIOD), giftItemInfo = null", new Object[0]);
        return;
    L16:
        return;
    L5:
        if (e0.f() == false) goto L7;
        String r10 = String.format(x0.k(R.string.tips_lucky_gift_pool_win), new Object[]{r9.getName(), Long.valueOf(r7.a())});
    L8:
        this.f.setText(r10);
        CircleImageView r11 = this.h;
        String r1 = r8.avatar;
        if (r8.sex != ESexType.ESTFemale.getValue()) goto L11;
        int r12 = R.drawable.icon_avatar_default_female;
    L12:
        com.yy.base.imageloader.g.R(r11, r1, r12);
        R3();
        setOnClickListener(new c(this));
        goto L13
    L11:
        r12 = R.drawable.icon_avatar_default_male;
        goto L12
    L7:
        r10 = String.format(x0.k(R.string.tips_lucky_gift_pool_win), new Object[]{Long.valueOf(r7.a()), r9.getName()});
        goto L8
    }

    static /* synthetic */ void r3(e r0, com.yy.hiyo.wallet.prop.gift.data.bean.f r1, UserInfoKS r2, GiftItemInfo r3) {
        r0.S3(r1, r2, r3);
    }

    static /* synthetic */ void s3(e r0) {
        r0.C3();
    }

    static /* synthetic */ void t3(e r0, List r1, GiftItemInfo r2, com.yy.hiyo.wallet.prop.gift.data.bean.e r3) {
        r0.P3(r1, r2, r3);
    }

    static /* synthetic */ void u3(e r0) {
        r0.H3();
    }

    static /* synthetic */ ObjectAnimator v3(e r0) {
        return r0.s;
    }

    static /* synthetic */ void w3(e r0) {
        r0.K3();
    }

    static /* synthetic */ void y3(e r0) {
        r0.L3();
    }

    static /* synthetic */ void z3(e r0) {
        r0.N3();
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.luckygift.b
    public void J7(com.yy.hiyo.wallet.prop.gift.data.bean.e r5) {
        if (r5 == null) goto L5;
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p(r5.c(), new d(this, r5));
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.luckygift.b
    public void Q8(com.yy.hiyo.wallet.prop.gift.data.bean.f r7) {
        if (r7 != null) goto L5;
        return;
    L5:
        if (r7.d() == com.yy.appbase.account.b.n()) goto L7;
        return;
    L7:
        if (r7.c() != com.yy.hiyo.wallet.prop.gift.data.a.b) goto L10;
        UserInfoKS r1 = ((g0) ServiceManagerProxy.d().U(g0.class)).u3(r7.d());
        ((k) ServiceManagerProxy.getService(k.class)).K6(r7.b(), new a(this, r7, r1));
        return;
    L10:
        if (r7.c() != com.yy.hiyo.wallet.prop.gift.data.a.a) goto L16;
        ((k) ServiceManagerProxy.getService(k.class)).K6(r7.b(), new b(this, r7));
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.luckygift.b
    public boolean Xb() {
        return this.o;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.luckygift.b
    public boolean m4() {
        return this.n;
    }

    /* JADX INFO: renamed from: setPresenter, reason: avoid collision after fix types in other method */
    public void setPresenter2(com.yy.hiyo.wallet.prop.gift.ui.luckygift.a r1) {
        this.k = r1;
    }

    @Override // com.yy.appbase.basecontract.b
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.wallet.prop.gift.ui.luckygift.a r1) {
        setPresenter2(r1);
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.luckygift.b
    public void ua() {
        if (getParent() == null) goto L6;
        ((ViewGroup) getParent()).removeView(this);
        return;
    }
}
