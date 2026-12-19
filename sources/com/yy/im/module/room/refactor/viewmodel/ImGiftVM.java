package com.yy.im.module.room.refactor.viewmodel;

import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.alphaplayer.AlphaVideoPlayer;
import com.yy.hiyo.wallet.base.revenue.gift.param.GiftHandlerParam;
import com.yy.hiyo.wallet.base.revenue.gift.param.ShowGiftPanelParam;
import com.yy.im.chatim.IMContext;
import com.yy.im.chatim.IMViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ImGiftVM extends IMViewModel {

    @NotNull
    public static final a p = null;

    @NotNull
    private final kotlin.j f;

    @NotNull
    private final kotlin.j g;

    @NotNull
    private final kotlin.j h;

    @NotNull
    private final kotlin.j i;

    @Nullable
    private AlphaVideoPlayer j;

    @Nullable
    private ViewGroup k;

    @Nullable
    private ViewGroup l;

    @Nullable
    private ViewGroup m;

    @Nullable
    private PriorityQueue<ImMessageDBBean> n;
    private int o;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ ImGiftVM a;
        final /* synthetic */ ImMessageDBBean b;

        public b(ImGiftVM r1, ImMessageDBBean r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ImGiftVM.jf(this.a, this.b);
        }
    }

    @SourceDebugExtension
    public static final class c implements com.yy.im.chatim.d {
        final /* synthetic */ ImGiftVM a;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ ImGiftVM a;
            final /* synthetic */ List b;

            public a(ImGiftVM r1, List r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ImGiftVM.cf(this.a, this.b);
            }
        }

        c(ImGiftVM r1) {
            this.a = r1;
        }

        @Override // com.yy.im.chatim.d
        public void a(@NotNull List<com.yy.hiyo.im.base.data.c> r1, @NotNull com.yy.hiyo.im.base.data.c r2) {
            com.yy.im.chatim.d.a.a(this, r1, r2);
        }

        @Override // com.yy.im.chatim.d
        public void b(@NotNull List<com.yy.hiyo.im.base.data.c> r2, boolean r3) {
            Intrinsics.checkNotNullParameter(r2, "imList");
            com.yy.base.taskexecutor.u.X(new a(this.a, r2), 0);
        }
    }

    @SourceDebugExtension
    public static final class d extends com.yy.hiyo.video.base.player.g {
        final /* synthetic */ ImMessageDBBean a;
        final /* synthetic */ ImGiftVM b;
        final /* synthetic */ int c;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ ImGiftVM a;
            final /* synthetic */ ImMessageDBBean b;
            final /* synthetic */ int c;

            public a(ImGiftVM r1, ImMessageDBBean r2, int r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ImGiftVM.m812if(this.a, this.b, this.c + 1);
            }
        }

        @SourceDebugExtension
        public static final class b implements Runnable {
            final /* synthetic */ ImGiftVM a;

            public b(ImGiftVM r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ImGiftVM.df(this.a);
            }
        }

        d(ImMessageDBBean r1, ImGiftVM r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public static /* synthetic */ void k(ImGiftVM r0) {
            l(r0);
        }

        private static final void l(ImGiftVM r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            ImGiftVM.ef(r1);
            ImGiftVM.df(r1);
        }

        @Override // com.yy.hiyo.video.base.player.g, com.yy.hiyo.video.base.player.a
        public void c(@NotNull com.yy.hiyo.video.base.player.b r4) {
            Intrinsics.checkNotNullParameter(r4, "player");
            super.c(r4);
            int r5 = com.yy.base.g.a();
            if (r5 != 2) goto L5;
            long r0 = 100;
        L9:
            final ImGiftVM r6 = this.b;
            com.yy.base.taskexecutor.u.X(new o(r6), r0);
            return;
        L5:
            if (r5 == 3) goto L7;
            r0 = 150;
            goto L9
        L7:
            r0 = 10;
            goto L9
        }

        @Override // com.yy.hiyo.video.base.player.g, com.yy.hiyo.video.base.player.a
        public void f(@NotNull com.yy.hiyo.video.base.player.b r4, int r5, int r6) {
            Intrinsics.checkNotNullParameter(r4, "player");
            com.yy.base.logger.m.d("IMViewModelGift", "onPlayerError what: " + r5 + ", extra: " + r6 + ", tryCount: " + this.c, new Object[0]);
            ImGiftVM.ef(this.b);
            int r7 = this.c;
            if (r7 >= 2) goto L5;
            com.yy.base.taskexecutor.u.X(new a(this.b, this.a, r7), 200);
            return;
        L5:
            com.yy.base.taskexecutor.u.X(new b(this.b), 100);
        }

        @Override // com.yy.hiyo.video.base.player.g, com.yy.hiyo.video.base.player.a
        public void h(@NotNull com.yy.hiyo.video.base.player.b r2, int r3, int r4, int r5) {
            Intrinsics.checkNotNullParameter(r2, "player");
            super.h(r2, r3, r4, r5);
            this.a.setReserveInt3(1);
            ImGiftVM.ff(this.b, this.a);
        }
    }

    public static final class e extends com.yy.appbase.callback.g {
        final /* synthetic */ ImMessageDBBean a;
        final /* synthetic */ ImGiftVM b;

        e(ImMessageDBBean r1, ImGiftVM r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
        public void onFinished() {
            this.a.setReserveInt3(1);
            ImGiftVM.ff(this.b, this.a);
            ImGiftVM.ef(this.b);
            ImGiftVM.df(this.b);
        }
    }

    static {
        p = new a(null);
    }

    public ImGiftVM() {
        this.f = kotlin.k.b(ImGiftVM$giftBehavior$2.INSTANCE);
        this.g = kotlin.k.b(new ImGiftVM$giftParam$2(this));
        this.h = kotlin.k.b(new ImGiftVM$giftHandler$2(this));
        this.i = kotlin.k.b(new ImGiftVM$showParam$2(this));
    }

    private final boolean Af() {
        ViewGroup r0 = this.l;
        if (r0 == null) goto L5;
        int r1 = r0.getChildCount();
    L6:
        if (r1 > 0) goto L12;
        ViewGroup r2 = this.m;
        if (r2 == null) goto L10;
        int r3 = r2.getChildCount();
    L11:
        if (r3 > 0) goto L12;
        return false;
    L10:
        r3 = 0;
    L12:
        return true;
    L5:
        r1 = 0;
        goto L6
    }

    private final boolean Bf(ImMessageDBBean r2) {
        if (r2.getReserveInt4() == 1) goto L7;
        return false;
    L7:
        return true;
    }

    public static /* synthetic */ void Ff(ImGiftVM r0, ImMessageDBBean r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = true;
    L5:
        r0.Ef(r1, r2);
    }

    private static final int Gf(Function2 r1, Object r2, Object r3) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        return ((Number) r1.invoke(r2, r3)).intValue();
    }

    private final void Hf(ImMessageDBBean r3, int r4) {
        this.o = r4;
        if (CommonExtensionsKt.k(r3.getReserve2()) == false) goto L6;
        Jf(this, r3, 0, 2, null);
        return;
    L6:
        if (CommonExtensionsKt.k(r3.getReserve3()) == false) goto L8;
        Kf(r3);
        return;
    L8:
        com.yy.base.logger.m.d("IMViewModelGift", "showGiftEffect effect resource url is empty, msg: " + r3, new Object[0]);
        this.o = 0;
        lf();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void If(ImMessageDBBean r6, int r7) {
        if (Af() == false) goto L5;
        com.yy.base.logger.m.d("IMViewModelGift", "showVideo last play is not finish?", new Object[0]);
        nf();
    L5:
        String r0 = r6.getReserve2();
        String r4 = null;
        AlphaVideoPlayer r2 = new AlphaVideoPlayer(r4, 1, 0 == true ? 1 : 0);
        this.j = r2;
        ViewGroup r3 = vf(Bf(r6));
        Intrinsics.checkNotNullExpressionValue(r0, "videoUrl");
        r2.G(r3, r0, false, new d(r6, this, r7));
    }

    static /* synthetic */ void Jf(ImGiftVM r0, ImMessageDBBean r1, int r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = 0;
    L5:
        r0.If(r1, r2);
    }

    private final void Kf(ImMessageDBBean r4) {
        if (Af() == false) goto L5;
        com.yy.base.logger.m.d("IMViewModelGift", "showSvga last play is not finish?", new Object[0]);
        nf();
    L5:
        String r0 = r4.getReserve3();
        SVGAImageView r1 = xf(Bf(r4));
        r1.setCallback(new e(r4, this));
        com.yy.framework.core.ui.svga.i.m(r1, r0, true);
    }

    private final void Lf(ImMessageDBBean r3) {
        com.yy.appbase.data.j r0 = ((com.yy.appbase.service.o) ServiceManagerProxy.getService(com.yy.appbase.service.o.class)).Pk(ImMessageDBBean.class);
        if ((r0 instanceof com.yy.appbase.data.j) == true) goto L6;
        r0 = null;
    L6:
        if (r0 == null) goto L9;
        r0.U(r3, true);
        return;
    }

    public static /* synthetic */ int bf(Function2 r0, Object r1, Object r2) {
        return Gf(r0, r1, r2);
    }

    public static final /* synthetic */ void cf(ImGiftVM r0, List r1) {
        r0.kf(r1);
    }

    public static final /* synthetic */ void df(ImGiftVM r0) {
        r0.lf();
    }

    public static final /* synthetic */ void ef(ImGiftVM r0) {
        r0.nf();
    }

    public static final /* synthetic */ void ff(ImGiftVM r0, ImMessageDBBean r1) {
        r0.qf(r1);
    }

    public static final /* synthetic */ ImGiftVM$giftBehavior$2.a gf(ImGiftVM r0) {
        return r0.sf();
    }

    public static final /* synthetic */ GiftHandlerParam hf(ImGiftVM r0) {
        return r0.uf();
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    public static final /* synthetic */ void m812if(ImGiftVM r0, ImMessageDBBean r1, int r2) {
        r0.If(r1, r2);
    }

    public static final /* synthetic */ void jf(ImGiftVM r0, ImMessageDBBean r1) {
        r0.Lf(r1);
    }

    private final void kf(List<? extends com.yy.hiyo.im.base.data.c> r8) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r9 = r8.iterator();
    L3:
        boolean r2 = false;
        if (r9.hasNext() == false) goto L24;
        Object r1 = r9.next();
        com.yy.hiyo.im.base.data.c r3 = (com.yy.hiyo.im.base.data.c) r1;
        ImMessageDBBean r4 = r3.a();
        if (r4 != null) goto L8;
    L10:
        boolean r5 = false;
    L11:
        if (r5 == true) goto L13;
    L22:
        if (r2 == false) goto L3;
        r0.add(r1);
        goto L3
    L13:
        if (yf(r3.a()) == false) goto L22;
        ImMessageDBBean r6 = r3.a();
        if (r6 != null) goto L17;
    L19:
        boolean r7 = false;
    L20:
        if (r7 == false) goto L22;
        r2 = true;
        goto L22
    L17:
        if (r6.isSendByMe() == true) goto L19;
        r7 = true;
        goto L20
    L8:
        if (r4.getMsgType() != 92) goto L10;
        r5 = true;
        goto L11
    L24:
        ArrayList r10 = new ArrayList();
        Iterator r11 = r0.iterator();
    L26:
        if (r11.hasNext() == false) goto L30;
        ImMessageDBBean r12 = ((com.yy.hiyo.im.base.data.c) r11.next()).a();
        if (r12 == null) goto L26;
        r10.add(r12);
        goto L26
    L30:
        Iterator r13 = r10.iterator();
    L32:
        if (r13.hasNext() == false) goto L35;
        Ef((ImMessageDBBean) r13.next(), false);
        goto L32
    L35:
        if (this.l != null) goto L37;
        return;
    L37:
        if (this.m == null) goto L52;
        pf();
        lf();
        return;
    }

    private final void lf() {
        if (this.j != null) goto L20;
        PriorityQueue<ImMessageDBBean> r0 = this.n;
        if (r0 != null) goto L7;
    L10:
        boolean r1 = true;
    L11:
        if (r1 == true) goto L23;
        PriorityQueue<ImMessageDBBean> r2 = this.n;
        Intrinsics.e(r2);
        ImMessageDBBean r3 = r2.poll();
        if (r3 != null) goto L16;
        return;
    L16:
        if (yf(r3) == true) goto L18;
        com.yy.base.logger.m.l("IMViewModelGift", "checkPlayEffect had play, msg: " + r3, new Object[0]);
        lf();
        return;
    L18:
        com.yy.base.logger.m.l("IMViewModelGift", "checkPlayEffect show effect msg: " + r3, new Object[0]);
        Hf(r3, 1);
        return;
    L23:
        return;
    L7:
        if (r0.isEmpty() == true) goto L10;
        r1 = false;
        goto L11
    }

    private final void nf() {
        this.o = 0;
        ViewGroup r0 = this.m;
        if (r0 == null) goto L5;
        r0.removeAllViews();
    L5:
        ViewGroup r1 = this.l;
        if (r1 == null) goto L8;
        r1.removeAllViews();
    L8:
        ViewGroup r2 = this.l;
        if (r2 == null) goto L11;
        com.yy.weight.extensions.k.E(r2);
    L11:
        ViewGroup r3 = this.m;
        if (r3 == null) goto L14;
        com.yy.weight.extensions.k.E(r3);
    L14:
        AlphaVideoPlayer r4 = this.j;
        if (r4 == null) goto L17;
        r4.destroy();
    L17:
        this.j = null;
    }

    private final void pf() {
        PriorityQueue<ImMessageDBBean> r0 = this.n;
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L11;
        return;
    L11:
        PriorityQueue<ImMessageDBBean> r2 = this.n;
        if (r2 == null) goto L14;
        ImMessageDBBean r3 = r2.poll();
    L15:
        PriorityQueue<ImMessageDBBean> r4 = this.n;
        if (r4 == null) goto L21;
        Iterator<T> r5 = r4.iterator();
    L19:
        if (r5.hasNext() == false) goto L21;
        ImMessageDBBean r6 = (ImMessageDBBean) r5.next();
        r6.setReserveInt3(1);
        Intrinsics.checkNotNullExpressionValue(r6, "it");
        qf(r6);
    L21:
        PriorityQueue<ImMessageDBBean> r7 = this.n;
        if (r7 == null) goto L24;
        r7.clear();
    L24:
        PriorityQueue<ImMessageDBBean> r8 = this.n;
        if (r8 == null) goto L29;
        r8.add(r3);
        return;
    L29:
        return;
    L14:
        r3 = null;
        goto L15
    L5:
        if (r0.isEmpty() == true) goto L8;
        r1 = false;
        goto L9
    }

    private final void qf(ImMessageDBBean r2) {
        if (com.yy.base.taskexecutor.u.O() == false) goto L5;
        com.yy.base.taskexecutor.u.S(new b(this, r2));
        return;
    L5:
        jf(this, r2);
    }

    private final ViewGroup.LayoutParams rf(boolean r2) {
        if (r2 == true) goto L6;
        ConstraintLayout.LayoutParams r3 = new ConstraintLayout.LayoutParams(0, 0);
        r3.h = 0;
        r3.q = 0;
        r3.s = 0;
        r3.B = "h,360:260";
        return r3;
    L6:
        return new ViewGroup.LayoutParams(-1, -1);
    }

    private final ImGiftVM$giftBehavior$2.a sf() {
        return (ImGiftVM$giftBehavior$2.a) this.f.getValue();
    }

    private final com.yy.hiyo.wallet.base.revenue.gift.im.a tf() {
        return (com.yy.hiyo.wallet.base.revenue.gift.im.a) this.h.getValue();
    }

    private final GiftHandlerParam uf() {
        return (GiftHandlerParam) this.g.getValue();
    }

    private final ViewGroup vf(boolean r4) {
        if (r4 == false) goto L4;
        ViewGroup r0 = this.m;
    L5:
        Intrinsics.e(r0);
        YYFrameLayout r1 = new YYFrameLayout(r0.getContext());
        r0.addView(r1, rf(r4));
        com.yy.weight.extensions.k.Y(r0);
        return r1;
    L4:
        r0 = this.l;
        goto L5
    }

    private final ShowGiftPanelParam wf() {
        return (ShowGiftPanelParam) this.i.getValue();
    }

    private final SVGAImageView xf(boolean r4) {
        if (r4 == false) goto L4;
        ViewGroup r0 = this.m;
    L5:
        Intrinsics.e(r0);
        YYSvgaImageView r1 = new YYSvgaImageView(r0.getContext());
        r1.setLoops(1);
        r0.addView(r1, rf(r4));
        com.yy.weight.extensions.k.Y(r0);
        return r1;
    L4:
        r0 = this.l;
        goto L5
    }

    private final boolean yf(ImMessageDBBean r2) {
        if (r2 == null) goto L5;
        int r3 = r2.getReserveInt3();
    L6:
        if (r3 > 0) goto L9;
        return true;
    L9:
        return false;
    L5:
        r3 = 0;
        goto L6
    }

    public final boolean Cf() {
        if (tf().B() == false) goto L6;
        tf().j();
        return true;
    L6:
        return false;
    }

    public void Df(@NotNull IMContext r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.onInit(r2);
        r2.A().sf(new c(this));
    }

    public final void Ef(@NotNull ImMessageDBBean r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
        String r0 = r5.getReserve2();
        boolean r1 = true;
        if (r0 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L20;
        String r3 = r5.getReserve3();
        if (r3 != null) goto L13;
    L16:
        if (r1 == false) goto L20;
        com.yy.base.logger.m.d("IMViewModelGift", "queueGiftEffect effect info is null, msg: " + r5, new Object[0]);
        return;
    L13:
        if (r3.length() == 0) goto L16;
        r1 = false;
    L20:
        if (this.n != null) goto L22;
        final ImGiftVM$queueGiftEffect$1 r4 = ImGiftVM$queueGiftEffect$1.INSTANCE;
        this.n = new PriorityQueue(11, new n(r4));
    L22:
        PriorityQueue<ImMessageDBBean> r7 = this.n;
        Intrinsics.e(r7);
        r7.add(r5);
        if (r6 == false) goto L26;
        pf();
        lf();
        return;
    L26:
        return;
    L5:
        if (r0.length() == 0) goto L8;
        r2 = false;
        goto L9
    }

    public final void j0() {
        tf().k(wf());
        getMvpContext().r().mf();
    }

    public final void mf(@NotNull ImMessageDBBean r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        if (Af() == true) goto L5;
    L7:
        Hf(r3, 2);
        return;
    L5:
        if (this.o != 1) goto L7;
        com.yy.base.logger.m.l("IMViewModelGift", "clickShowGiftEffect discard play", new Object[0]);
        ToastUtils.l(com.yy.base.g.b, R.string.tips_wait_to_play_gift);
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        tf().t();
        this.k = null;
        this.m = null;
        this.l = null;
        this.n = null;
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        Df((IMContext) r1);
    }

    public final void zf(@NotNull ViewGroup r2, @NotNull ViewGroup r3, @NotNull ViewGroup r4) {
        Intrinsics.checkNotNullParameter(r2, "giftLayer");
        Intrinsics.checkNotNullParameter(r3, "giftSmallEffectLayer");
        Intrinsics.checkNotNullParameter(r4, "giftBigEffectLayer");
        this.k = r2;
        this.l = r3;
        this.m = r4;
        tf().o(r2);
        pf();
        lf();
    }
}
