package com.yy.hiyo.channel.plugins.radio.bubble;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.ra;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.plugins.radio.RadioPresenter;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.proto.r;
import com.yy.weight.YYPlaceHolderView;
import com.yy.yylite.commonbase.hiido.i;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import kotlin.random.Random;
import net.ihago.money.api.touchbubble.BubbleInfo;
import net.ihago.money.api.touchbubble.BubbleNotifyMsg;
import net.ihago.money.api.touchbubble.ENotifyUri;
import net.ihago.money.api.touchbubble.GetConfigRes;
import net.ihago.money.api.touchbubble.SendBubbleNotify;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class BubblePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.cbase.context.e, com.yy.hiyo.channel.plugins.radio.bubble.a, com.yy.hiyo.channel.plugins.radio.b {

    @NotNull
    public static final a B = null;

    @NotNull
    private final c A;
    private boolean h;
    private int i;
    private int j;
    private int k;
    private long l;
    private int m;
    private boolean n;
    private long o;

    @Nullable
    private BubbleInfo p;

    @Nullable
    private YYFrameLayout q;
    private boolean r;

    @Nullable
    private GetConfigRes s;
    private d t;

    @Nullable
    private com.yy.hiyo.channel.plugins.radio.bubble.widget.d u;

    @Nullable
    private g v;

    @NotNull
    private final j w;

    @NotNull
    private final b x;

    @NotNull
    private final Comparator<com.yy.hiyo.channel.plugins.radio.bubble.data.a> y;

    @NotNull
    private final j z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.appbase.callback.f {
        final /* synthetic */ BubblePresenter a;

        b(BubblePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            BubblePresenter r0 = this.a;
            BubblePresenter.wf(r0, BubblePresenter.pf(r0) - 1);
            super.onAnimationEnd(r3);
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            BubblePresenter r0 = this.a;
            BubblePresenter.wf(r0, BubblePresenter.pf(r0) + 1);
            super.onAnimationStart(r3);
        }
    }

    public static final class c implements com.yy.hiyo.proto.callback.f<BubbleNotifyMsg> {
        final /* synthetic */ BubblePresenter a;

        public static final class a implements d1.f {
            final /* synthetic */ BubblePresenter a;
            final /* synthetic */ SendBubbleNotify b;

            a(BubblePresenter r1, SendBubbleNotify r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.hiyo.channel.base.service.d1.f
            public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
            }

            @Override // com.yy.hiyo.channel.base.service.d1.f
            public void onSuccess(@Nullable String r8, int r9) {
                BubblePresenter r10 = this.a;
                Integer r0 = this.b.bubble_id;
                Intrinsics.checkNotNullExpressionValue(r0, "notify.bubble_id");
                String r5 = BubblePresenter.kf(r10, r0.intValue());
                BubblePresenter r1 = this.a;
                Long r11 = this.b.sender;
                Intrinsics.checkNotNullExpressionValue(r11, "notify.sender");
                long r2 = r11.longValue();
                Integer r12 = this.b.times;
                Intrinsics.checkNotNullExpressionValue(r12, "notify.times");
                BubblePresenter.sf(r1, r2, r12.intValue(), r5, r9);
            }
        }

        c(BubblePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull BubbleNotifyMsg r7) {
            Intrinsics.checkNotNullParameter(r7, "notify");
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            Integer r0 = r7.uri;
            int r1 = ENotifyUri.URI_SEND_GOT_BUBBLE.getValue();
            if (r0 != null) goto L9;
            return;
        L9:
            if (r0.intValue() != r1) goto L28;
            SendBubbleNotify r8 = r7.send_notify;
            if (r8 == null) goto L29;
            BubblePresenter r2 = this.a;
            if (Intrinsics.c(r8.room_id, r2.e()) == false) goto L30;
            long r3 = com.yy.appbase.account.b.n();
            Long r4 = r8.sender;
            if (r4 != null) goto L18;
        L19:
            BubblePresenter.vf(r2, BubblePresenter.nf(r2) + 1);
            BubblePresenter.Af(r2, BubblePresenter.nf(r2));
            Integer r5 = r8.bubble_id;
            Intrinsics.checkNotNullExpressionValue(r5, "notify.bubble_id");
            BubblePresenter.tf(r2, r2.Ef(r5.intValue()));
            Integer r6 = r8.times;
            if (r6 == null) goto L25;
            if (r6.intValue() != 1) goto L25;
        L26:
            d1 r9 = r2.getChannel().t3();
            Long r10 = r8.sender;
            Intrinsics.checkNotNullExpressionValue(r10, "notify.sender");
            r9.pa(r10.longValue(), new a(r2, r8));
            return;
        L25:
            if ((r8.times.intValue() % 100) == 0) goto L26;
            return;
        L18:
            if (r3 != r4.longValue()) goto L19;
            return;
        L30:
            return;
        L29:
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.money.api.touchbubble";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((BubbleNotifyMsg) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    static {
        B = new a(null);
    }

    public BubblePresenter() {
        this.h = true;
        this.w = k.b(new BubblePresenter$mDataListener$2(this));
        this.x = new b(this);
        this.y = new f();
        this.z = k.b(new BubblePresenter$mSceneOptLimiter$2(this));
        this.A = new c(this);
    }

    public static final /* synthetic */ void Af(BubblePresenter r0, int r1) {
        r0.Vf(r1);
    }

    private final void Bf(BubbleInfo r9) {
        int r0 = this.i;
        if (r0 != 1) goto L5;
    L10:
        long r3 = com.yy.appbase.account.b.n();
        int r5 = this.i;
        String r6 = r9.icon_url;
        d1 r1 = getChannel().t3();
        if (r1 == null) goto L13;
        int r7 = r1.d4();
    L14:
        Nf(r3, r5, r6, r7);
    L15:
        Integer r10 = r9.id;
        Intrinsics.checkNotNullExpressionValue(r10, "bubbleInfo.id");
        Qf(r10.intValue(), this.i);
        return;
    L13:
        r7 = 0;
        goto L14
    L5:
        if ((r0 % 100) == 0) goto L10;
        if ((System.currentTimeMillis() - this.l) > 2000) goto L15;
    }

    private final void Cf() {
        com.yy.hiyo.channel.plugins.radio.bubble.widget.d r0 = new com.yy.hiyo.channel.plugins.radio.bubble.widget.d(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), this);
        this.u = r0;
        Intrinsics.e(r0);
        StatusBarManager r1 = StatusBarManager.INSTANCE;
        m r2 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getEnv();
        if (r2 == null) goto L7;
        com.yy.framework.core.ui.f r3 = r2.k2();
        if (r3 == null) goto L7;
        AbstractWindow r4 = r3.f();
    L8:
        r0.setMStatusBarTranslucent(r1.isTranslucent(r4));
        return;
    L7:
        r4 = null;
        goto L8
    }

    private static final int Df(com.yy.hiyo.channel.plugins.radio.bubble.data.a r1, com.yy.hiyo.channel.plugins.radio.bubble.data.a r2) {
        Intrinsics.checkNotNullParameter(r1, "o1");
        Intrinsics.checkNotNullParameter(r2, "o2");
        int r3 = r1.a().id.intValue();
        Integer r4 = r2.a().id;
        Intrinsics.checkNotNullExpressionValue(r4, "o2.bubbleInfo.id");
        return r3 - r4.intValue();
    }

    private final String Gf(int r6) {
        GetConfigRes r0 = this.s;
        if (r0 == null) goto L15;
        List<BubbleInfo> r1 = r0.bubble_list;
        if (r1 == null) goto L15;
        Iterator<T> r2 = r1.iterator();
        BubbleInfo r3 = null;
    L8:
        if (r2.hasNext() == false) goto L16;
        BubbleInfo r4 = (BubbleInfo) r2.next();
        Integer r5 = r4.id;
        if (r5 == null) goto L8;
        if (r5.intValue() != r6) goto L8;
        r3 = r4;
    L16:
        if (r3 != null) goto L18;
        return null;
    L18:
        return r3.icon_url;
    L15:
        r3 = null;
        goto L16
    }

    private final BubbleInfo Hf() {
        String r1 = null;
        if (this.s == null) goto L9;
        GetConfigRes r3 = this.s;
        if (r3 == null) goto L8;
        r1 = r3.free_gift_icon_url;
    L8:
        return new BubbleInfo(0, r1);
    L9:
        return null;
    }

    private final BubblePresenter$mDataListener$2.a If() {
        return (BubblePresenter$mDataListener$2.a) this.w.getValue();
    }

    private final com.yy.appbase.degrade.b<com.yy.hiyo.channel.plugins.radio.bubble.data.a> Jf() {
        return (com.yy.appbase.degrade.b) this.z.getValue();
    }

    private final void Lf() {
        d r0 = this.t;
        if (r0 != null) goto L5;
        Intrinsics.x("mModel");
        r0 = null;
    L5:
        r0.d(new BubblePresenter$getServerBubbleConfig$1(this));
    }

    private final void Mf(BubbleInfo r4) {
        com.yy.hiyo.channel.plugins.radio.bubble.widget.d r0 = this.u;
        if (r0 == null) goto L6;
        r0.hc(r4, false, this.x);
        return;
    }

    private final void Nf(long r9, int r11, String r12, int r13) {
        if (r12 != null) goto L4;
        return;
    L4:
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).isDestroy() == true) goto L12;
        BaseImMsg r10 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().o0(r9, r11, r12, r13, e());
        com.yy.hiyo.channel.cbase.publicscreen.callback.j r14 = ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r14 == null) goto L11;
        r14.b8(r10);
        return;
    L11:
        return;
    }

    private final void Of(BubbleInfo r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (this.r == false) goto L9;
        Jf().a(new com.yy.hiyo.channel.plugins.radio.bubble.data.a(r4, false), this.k);
        return;
    }

    private final void Pf() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20044745").p("function_id", "gift_trigger").p("roomid", e()).p("gid", ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).Nd().getId()));
    }

    private final void Qf(int r3, int r4) {
        this.l = System.currentTimeMillis();
        d r0 = this.t;
        if (r0 != null) goto L5;
        Intrinsics.x("mModel");
        r0 = null;
    L5:
        r0.h(r3, r4);
    }

    private final void Rf(boolean r1) {
        this.r = r1;
    }

    private final void Tf() {
        if (this.h == true) goto L5;
        return;
    L5:
        if (this.n == true) goto L25;
        int r0 = this.m + 1;
        this.m = r0;
        if (r0 != 3) goto L11;
    L9:
        boolean r1 = Random.Default.nextBoolean();
    L17:
        if (r1 == false) goto L24;
        this.n = true;
        this.m = 0;
        d r2 = this.t;
        if (r2 != null) goto L21;
        Intrinsics.x("mModel");
        r2 = null;
    L21:
        r2.c(new BubblePresenter$tryClaimFreeGift$1(this));
        return;
    L24:
        return;
    L11:
        if (r0 == 4) goto L9;
        if (r0 < 5) goto L16;
        r1 = true;
        goto L17
    L16:
        r1 = false;
        goto L17
    }

    private final void Uf(int r3) {
        if (r3 != 1) goto L5;
    L6:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20044745").p("function_id", "bubble_trigger_click").p("roomid", e()).p("gid", ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).Nd().getId()));
        return;
    L5:
        if (((r3 - 1) % 5) == 0) goto L6;
    }

    private final void Vf(int r3) {
        if (r3 != 1) goto L5;
    L6:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20044745").p("function_id", "screen_bubble_show").p("roomid", e()).p("gid", ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).Nd().getId()));
        return;
    L5:
        if (((r3 - 1) % 5) == 0) goto L6;
    }

    public static /* synthetic */ int jf(com.yy.hiyo.channel.plugins.radio.bubble.data.a r0, com.yy.hiyo.channel.plugins.radio.bubble.data.a r1) {
        return Df(r0, r1);
    }

    public static final /* synthetic */ String kf(BubblePresenter r0, int r1) {
        return r0.Gf(r1);
    }

    public static final /* synthetic */ Comparator lf(BubblePresenter r0) {
        return r0.y;
    }

    public static final /* synthetic */ BubbleInfo mf(BubblePresenter r0) {
        return r0.Hf();
    }

    public static final /* synthetic */ int nf(BubblePresenter r0) {
        return r0.j;
    }

    public static final /* synthetic */ int pf(BubblePresenter r0) {
        return r0.k;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.radio.bubble.widget.d qf(BubblePresenter r0) {
        return r0.u;
    }

    public static final /* synthetic */ void rf(BubblePresenter r0, BubbleInfo r1) {
        r0.Mf(r1);
    }

    public static final /* synthetic */ void sf(BubblePresenter r0, long r1, int r3, String r4, int r5) {
        r0.Nf(r1, r3, r4, r5);
    }

    public static final /* synthetic */ void tf(BubblePresenter r0, BubbleInfo r1) {
        r0.Of(r1);
    }

    public static final /* synthetic */ void uf(BubblePresenter r0) {
        r0.Pf();
    }

    public static final /* synthetic */ void vf(BubblePresenter r0, int r1) {
        r0.j = r1;
    }

    public static final /* synthetic */ void wf(BubblePresenter r0, int r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void xf(BubblePresenter r0, GetConfigRes r1) {
        r0.s = r1;
    }

    public static final /* synthetic */ void yf(BubblePresenter r0, boolean r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void zf(BubblePresenter r0, boolean r1) {
        r0.n = r1;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.b
    public void Da(boolean r1, int r2, boolean r3) {
        if (r2 != (-1)) goto L5;
        return;
    L5:
        Rf(r3);
    }

    @Nullable
    public BubbleInfo Ef(int r5) {
        GetConfigRes r0 = this.s;
        BubbleInfo r1 = null;
        if (r0 == null) goto L15;
        List<BubbleInfo> r2 = r0.bubble_list;
        if (r2 == null) goto L15;
        Iterator<T> r3 = r2.iterator();
    L8:
        if (r3.hasNext() == false) goto L15;
        BubbleInfo r4 = (BubbleInfo) r3.next();
        Integer r6 = r4.id;
        if (r6 == null) goto L8;
        if (r6.intValue() != r5) goto L8;
        r1 = r4;
    L15:
        return r1;
    }

    public void Ff() {
    }

    @Nullable
    public BubbleInfo Kf() {
        GetConfigRes r0 = this.s;
        boolean r1 = false;
        if (r0 == null) goto L9;
        List<BubbleInfo> r2 = r0.bubble_list;
        if (r2 == null) goto L9;
        if ((!r2.isEmpty()) != true) goto L9;
        r1 = true;
    L9:
        List<BubbleInfo> r3 = null;
        if (r1 == false) goto L20;
        GetConfigRes r4 = this.s;
        if (r4 == null) goto L14;
        List<BubbleInfo> r5 = r4.bubble_list;
    L15:
        Intrinsics.e(r5);
        Random.Default r6 = Random.Default;
        GetConfigRes r7 = this.s;
        if (r7 == null) goto L18;
        r3 = r7.bubble_list;
    L18:
        Intrinsics.e(r3);
        return r5.get(r6.nextInt(r3.size()));
    L14:
        r5 = null;
        goto L15
    L20:
        return null;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.b
    public void Q5(boolean r1, int r2, boolean r3) {
        com.yy.hiyo.channel.plugins.radio.b.a.a(this, r1, r2, r3);
    }

    public final void Sf(boolean r1) {
        this.r = r1;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r4) {
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        super.mo751if(r4);
        this.t = new d();
        this.r = getChannel().R2().yf().isVideoMode();
        getChannel().R2().Y2(If());
        r.o().B(this.A);
        Lf();
        if (com.yy.hiyo.channel.plugins.radio.i.a.c() == false) goto L6;
        com.yy.hiyo.mvp.base.e r5 = getPresenter(RadioPresenter.class);
        Intrinsics.checkNotNullExpressionValue(r5, "getPresenter(RadioPresenter::class.java)");
        com.yy.hiyo.channel.plugins.radio.c.a.a((com.yy.hiyo.channel.plugins.radio.c) r5, this, false, 2, null);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.bubble.a
    public void j8() {
        if (this.r == true) goto L6;
        return;
    L6:
        if ((this.o + ((long) 300)) <= System.currentTimeMillis()) goto L10;
        BubbleInfo r0 = this.p;
        if (r0 == null) goto L10;
    L11:
        if (r0 != null) goto L14;
        Ff();
        return;
    L14:
        this.p = r0;
        Jf().a(new com.yy.hiyo.channel.plugins.radio.bubble.data.a(r0, true), this.k);
        this.i++;
        this.j++;
        Bf(r0);
        Tf();
        Uf(this.i);
        Vf(this.j);
        if (ra.a("bubble") == true) goto L17;
        return;
    L17:
        if (this.v != null) goto L21;
        g r1 = new g(Jf());
        this.v = r1;
        Intrinsics.e(r1);
        r1.f(r0);
        return;
    L21:
        return;
    L10:
        this.o = System.currentTimeMillis();
        r0 = Kf();
        goto L11
    }

    @Override // com.yy.hiyo.channel.plugins.radio.bubble.a
    public void od() {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        BottomPresenter r0 = (BottomPresenter) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getPresenter(BottomPresenter.class);
        com.yy.hiyo.dyres.inner.d r1 = com.yy.hiyo.channel.plugins.radio.a.e;
        Intrinsics.checkNotNullExpressionValue(r1, "fangda");
        r0.Ci(r1);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        if (ff() == false) goto L7;
        com.yy.hiyo.channel.plugins.radio.bubble.widget.d r0 = this.u;
        if (r0 == null) goto L7;
        r0.ec();
    L7:
        Jf().destroy();
        getChannel().R2().k1(If());
        r.o().S(this.A);
        g r1 = this.v;
        if (r1 == null) goto L10;
        r1.c();
    L10:
        YYFrameLayout r2 = this.q;
        if (r2 != null) goto L13;
    L23:
        this.u = null;
        return;
    L13:
        if (r2.getParent() == null) goto L23;
        if ((r2.getParent() instanceof ViewGroup) == false) goto L23;
        ViewParent r3 = r2.getParent();     // Catch: Exception -> L18
        Intrinsics.f(r3, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L18
        ((ViewGroup) r3).removeView(r2);     // Catch: Exception -> L18
    L18:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L23;
        throw e;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    public final void setVisible(boolean r2) {
        com.yy.hiyo.channel.plugins.radio.bubble.widget.d r0 = this.u;
        if (r0 == null) goto L10;
        if (r2 == false) goto L7;
        int r3 = 0;
    L8:
        r0.setVisibility(r3);
        return;
    L7:
        r3 = 8;
        goto L8
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "container");
        if ((r3 instanceof YYPlaceHolderView) == false) goto L6;
        Cf();
        com.yy.hiyo.channel.plugins.radio.bubble.widget.d r0 = this.u;
        Intrinsics.e(r0);
        ((YYPlaceHolderView) r3).c(r0);
    L14:
        this.q = new YYFrameLayout(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        ViewGroup.LayoutParams r4 = new ViewGroup.LayoutParams(-1, -1);
        ef().getExtLayer().addView(this.q, r4);
        com.yy.hiyo.channel.plugins.radio.bubble.widget.d r5 = this.u;
        Intrinsics.e(r5);
        r5.setMAnimLayout(this.q);
        return;
    L6:
        if ((r3 instanceof com.yy.hiyo.channel.plugins.radio.bubble.widget.d) == false) goto L14;
        if (ff() == true) goto L10;
        return;
    L10:
        if (this.u != null) goto L16;
        com.yy.hiyo.channel.cbase.utils.a.a(r3.getClass());
        com.yy.hiyo.channel.plugins.radio.bubble.widget.d r6 = (com.yy.hiyo.channel.plugins.radio.bubble.widget.d) r3;
        this.u = r6;
        Intrinsics.e(r6);
        r6.setCallback(this);
        goto L14
    }
}
