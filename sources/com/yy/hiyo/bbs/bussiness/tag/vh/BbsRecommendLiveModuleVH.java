package com.yy.hiyo.bbs.bussiness.tag.vh;

import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.DataSource;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.voice.base.mediav1.bean.From;
import com.yy.mediaservice.PlayerErrorReason;
import com.yy.weight.BiasPlayerContainer;
import com.yy.weight.bubble.BubbleFrameLayout;
import com.yy.weight.bubble.BubbleStyle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class BbsRecommendLiveModuleVH extends BaseVH<com.yy.hiyo.bbs.bussiness.tag.bean.h> implements com.yy.hiyo.bbs.bussiness.post.postitem.c, com.yy.hiyo.bbs.bussiness.post.postitem.d {

    @NotNull
    public static final a t = null;
    private boolean d;
    private boolean f;
    private boolean g;

    @NotNull
    private final TextView h;

    @NotNull
    private final HeadFrameImageView i;

    @NotNull
    private final SVGAImageView j;

    @NotNull
    private final View k;

    @NotNull
    private final RecycleImageView l;

    @NotNull
    private final RecycleImageView m;

    @NotNull
    private final SVGAImageView n;

    @NotNull
    private final BiasPlayerContainer o;
    private boolean p;

    @NotNull
    private final c q;

    @NotNull
    private final kotlin.j r;

    @NotNull
    private final com.yy.framework.core.t s;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.vh.BbsRecommendLiveModuleVH$a$a, reason: collision with other inner class name */
        public static final class C1143a extends BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.bean.h, BbsRecommendLiveModuleVH> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1143a(com.yy.appbase.common.event.c r1) {
                this.b = r1;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @NotNull
            protected BbsRecommendLiveModuleVH q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.layout_bbs_recommend_live_module, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(\n      …, false\n                )");
                BbsRecommendLiveModuleVH r0 = new BbsRecommendLiveModuleVH(r6);
                r0.v(this.b);
                return r0;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.bean.h, BbsRecommendLiveModuleVH> a(@NotNull com.yy.appbase.common.event.c r2) {
            Intrinsics.checkNotNullParameter(r2, "eventHandlerProvider");
            return new C1143a(r2);
        }
    }

    public static final class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ BbsRecommendLiveModuleVH a;

        b(BbsRecommendLiveModuleVH r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable com.opensource.svgaplayer.z r1) {
            BbsRecommendLiveModuleVH.G(this.a).A();
        }
    }

    public static final class c extends com.yy.mediaservice.w0 {
        final /* synthetic */ BbsRecommendLiveModuleVH a;

        c(BbsRecommendLiveModuleVH r1) {
            this.a = r1;
        }

        @Override // com.yy.mediaservice.w0, com.yy.mediaservice.b0
        public void J3(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "stream");
            super.J3(r2, r3, r4);
            BiasPlayerContainer r5 = BbsRecommendLiveModuleVH.F(this.a);
            if (r5 == null) goto L10;
            ViewPropertyAnimator r6 = r5.animate();
            if (r6 == null) goto L11;
            ViewPropertyAnimator r7 = r6.alpha(1.0f);
            if (r7 == null) goto L12;
            r7.start();
            return;
        L12:
            return;
        L11:
            return;
        }

        @Override // com.yy.mediaservice.w0, com.yy.mediaservice.b0
        public void W2(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "stream");
            super.W2(r2, r3, r4);
            BbsRecommendLiveModuleVH.F(this.a).gc(r3, r4);
        }

        @Override // com.yy.mediaservice.w0, com.yy.mediaservice.b0
        public void l9(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r2, @NotNull PlayerErrorReason r3) {
            Intrinsics.checkNotNullParameter(r2, "stream");
            Intrinsics.checkNotNullParameter(r3, "reason");
            super.l9(r2, r3);
            BbsRecommendLiveModuleVH.I(this.a);
        }
    }

    public static final class d implements com.yy.appbase.service.j0 {
        final /* synthetic */ BbsRecommendLiveModuleVH a;
        final /* synthetic */ long b;

        d(BbsRecommendLiveModuleVH r1, long r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.service.j0
        public void n(@Nullable List<Integer> r7) {
            com.yy.hiyo.bbs.bussiness.tag.bean.h r0 = this.a.getData();
            boolean r1 = false;
            if (r0 != null) goto L5;
        L7:
            if (r1 == true) goto L9;
            return;
        L9:
            if (r7 == null) goto L16;
            Integer r8 = (Integer) kotlin.collections.r.j0(r7);
            if (r8 == null) goto L17;
            int r9 = r8.intValue();
            String r10 = ((com.yy.appbase.service.t) ServiceManagerProxy.getService(com.yy.appbase.service.t.class)).JD(r9);
            if (r10 == null) goto L18;
            BbsRecommendLiveModuleVH.D(this.a).setHeadFrame(r10);
            return;
        L18:
            return;
        L17:
            return;
        L16:
            return;
        L5:
            if (r0.e() != this.b) goto L7;
            r1 = true;
            goto L7
        }
    }

    public static final class e implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ BbsRecommendLiveModuleVH a;
        final /* synthetic */ com.yy.hiyo.bbs.bussiness.tag.bean.h b;

        public static final class a implements com.yy.base.imageloader.g.d {
            final /* synthetic */ BbsRecommendLiveModuleVH a;
            final /* synthetic */ com.opensource.svgaplayer.z b;

            a(BbsRecommendLiveModuleVH r1, com.opensource.svgaplayer.z r2) {
                this.a = r1;
                this.b = r2;
            }

            private final void a(Bitmap r6) {
                SVGAImageView r0 = BbsRecommendLiveModuleVH.E(this.a);
                com.opensource.svgaplayer.z r1 = this.b;
                r0.setVisibility(4);
                SVGADynamicEntity r3 = new SVGADynamicEntity();
                if (r6 == null) goto L5;
                r3.n(r6, "img_56");
            L5:
                Unit r7 = Unit.a;
                r0.setImageDrawable(new com.opensource.svgaplayer.h(r1, r3));
                r0.A();
                r0.setVisibility(0);
                BbsRecommendLiveModuleVH.D(this.a).getCircleImageView().setVisibility(4);
            }

            @Override // com.hiyo.hgimage.api.g
            public void onLoadFailed(@NotNull Exception r2) {
                Intrinsics.checkNotNullParameter(r2, "e");
                if (BbsRecommendLiveModuleVH.H(this.a) == true) goto L5;
                return;
            L5:
                a(null);
            }

            @Override // com.yy.base.imageloader.g.d
            public void onResourceReady(@Nullable Bitmap r2) {
                if (BbsRecommendLiveModuleVH.H(this.a) == true) goto L5;
                return;
            L5:
                a(r2);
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

        e(BbsRecommendLiveModuleVH r1, com.yy.hiyo.bbs.bussiness.tag.bean.h r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable com.opensource.svgaplayer.z r5) {
            if (r5 != null) goto L4;
            return;
        L4:
            com.yy.base.imageloader.g.H(this.a.itemView.getContext(), this.b.d() + com.yy.base.utils.x1.j(75), new a(this.a, r5));
        }
    }

    static {
        t = new a(null);
    }

    public BbsRecommendLiveModuleVH(@NotNull final View r5) {
        Intrinsics.checkNotNullParameter(r5, "itemView");
        super(r5, null, 2, null);
        View r0 = r5.findViewById(R.id.recommend_live_module_nick);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.recommend_live_module_nick)");
        this.h = (TextView) r0;
        View r1 = r5.findViewById(R.id.recommend_live_module_avatar);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.recommend_live_module_avatar)");
        this.i = (HeadFrameImageView) r1;
        View r2 = r5.findViewById(R.id.recommend_live_module_avatar_svga);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById(R.id.recomm…_live_module_avatar_svga)");
        this.j = (SVGAImageView) r2;
        View r3 = r5.findViewById(R.id.recommend_live_module_more);
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById(R.id.recommend_live_module_more)");
        this.k = r3;
        View r4 = r5.findViewById(R.id.recommend_live_module_live_cover);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.recomm…d_live_module_live_cover)");
        this.l = (RecycleImageView) r4;
        View r6 = r5.findViewById(R.id.recommend_live_module_live_cover_bg);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.recomm…ive_module_live_cover_bg)");
        RecycleImageView r7 = (RecycleImageView) r6;
        this.m = r7;
        View r8 = r5.findViewById(R.id.recommend_live_module_live_icon);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.recommend_live_module_live_icon)");
        this.n = (SVGAImageView) r8;
        View r9 = r5.findViewById(R.id.recommend_live_module_live_player_container);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.recomm…le_live_player_container)");
        this.o = (BiasPlayerContainer) r9;
        this.q = new c(this);
        this.r = kotlin.k.b(BbsRecommendLiveModuleVH$streamPreviewer$2.INSTANCE);
        this.s = new b0(this);
        r7.setRecycleWhenDetach(false);
        r7.setCanRecycleWhenWindowInvisible(false);
        r3.setOnClickListener(new c0(r5, this));
        r5.setOnClickListener(new d0(this));
    }

    public static /* synthetic */ void A(BbsRecommendLiveModuleVH r0, Ref$ObjectRef r1, View r2) {
        O(r0, r1, r2);
    }

    private static final void B(BbsRecommendLiveModuleVH r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.hiyo.bbs.bussiness.tag.bean.h r5 = r3.getData();
        if (r5 == null) goto L11;
        String r6 = r5.a();
        if (r6 == null) goto L12;
        com.yy.appbase.common.event.b r0 = r3.t();
        if (r0 == null) goto L9;
        com.yy.appbase.common.event.b.a.a(r0, new com.yy.hiyo.bbs.bussiness.tag.event.q(r6), null, 2, null);
    L9:
        com.yy.yylite.commonbase.hiido.a r7 = com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "live_ads_click").p("num_id", String.valueOf(r3.getAdapterPosition() + 1));
        Intrinsics.checkNotNullExpressionValue(r7, "obtain()\n               …Position + 1).toString())");
        com.yy.appbase.extensions.e.b(r7);
        return;
    L12:
        return;
    }

    /* JADX WARN: Type inference failed for: r2v21, types: [T, android.widget.PopupWindow, com.yy.weight.bubble.g] */
    private static final void C(View r6, final BbsRecommendLiveModuleVH r7, View r8) {
        Intrinsics.checkNotNullParameter(r6, "$itemView");
        Intrinsics.checkNotNullParameter(r7, "this$0");
        final Ref$ObjectRef r9 = new Ref$ObjectRef();
        BubbleFrameLayout r0 = new BubbleFrameLayout(r6.getContext());
        YYTextView r1 = new YYTextView(r0.getContext());
        r1.setMaxWidth(com.yy.base.utils.w0.d(170));
        r1.setGravity(17);
        r1.setTextAlignment(4);
        float r2 = 15;
        float r4 = 10;
        r1.setPadding(com.yy.base.utils.w0.d(r2), com.yy.base.utils.w0.d(r4), com.yy.base.utils.w0.d(r2), com.yy.base.utils.w0.d(r4));
        r1.setTextColor(com.yy.base.utils.i.e("#333333"));
        r1.setTextSize(12.0f);
        r1.setText(com.yy.base.utils.x0.k(R.string.tips_close));
        Drawable r3 = com.yy.base.utils.x0.e(R.drawable.bbs_publish_close);
        float r5 = 14;
        r3.setBounds(0, 0, com.yy.base.utils.w0.d(r5), com.yy.base.utils.w0.d(r5));
        r1.setCompoundDrawables(r3, null, null, null);
        r1.setOnClickListener(new e0(r7, r9));
        r0.addView(r1);
        r0.setBorderWidth(1.0f);
        r0.setBorderColor(-3355444);
        r0.setArrowWidth(com.yy.appbase.f.a);
        r0.setArrowHeight(com.yy.base.utils.w0.d(6.0f));
        r0.setFillColor(com.yy.base.utils.i.e("#FFFFFF"));
        BubbleStyle.ArrowDirection r10 = BubbleStyle.ArrowDirection.Up;
        r0.setArrowDirection(r10);
        r0.setCornerRadius(com.yy.base.utils.w0.d(3));
        ?? r11 = new com.yy.weight.bubble.g(r0, r0);
        final PopupWindow r12 = new PopupWindow(r6.getContext());
        View r13 = new View(r6.getContext());
        r13.setBackgroundColor(com.yy.base.utils.i.e("#4c000000"));
        r12.setContentView(r13);
        r12.setWidth(-1);
        r12.setHeight(-1);
        r12.setClippingEnabled(false);
        r12.setBackgroundDrawable(new ColorDrawable(0));
        Object r14 = r6.getParent().getParent();
        Intrinsics.f(r14, "null cannot be cast to non-null type android.view.View");
        r12.showAtLocation((View) r14, 48, 0, 0);
        r11.setOnDismissListener(new f0(r12));
        r11.l(true);
        r11.m(true);
        r11.q(r7.k, r10);
        r9.element = r11;
        com.yy.yylite.commonbase.hiido.a r15 = com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "live_ads_button_click").p("num_id", String.valueOf(r7.getAdapterPosition() + 1));
        Intrinsics.checkNotNullExpressionValue(r15, "obtain()\n               …Position + 1).toString())");
        com.yy.appbase.extensions.e.b(r15);
    }

    public static final /* synthetic */ HeadFrameImageView D(BbsRecommendLiveModuleVH r0) {
        return r0.i;
    }

    public static final /* synthetic */ SVGAImageView E(BbsRecommendLiveModuleVH r0) {
        return r0.j;
    }

    public static final /* synthetic */ BiasPlayerContainer F(BbsRecommendLiveModuleVH r0) {
        return r0.o;
    }

    public static final /* synthetic */ SVGAImageView G(BbsRecommendLiveModuleVH r0) {
        return r0.n;
    }

    public static final /* synthetic */ boolean H(BbsRecommendLiveModuleVH r0) {
        return r0.g;
    }

    public static final /* synthetic */ void I(BbsRecommendLiveModuleVH r0) {
        r0.N();
    }

    private final void J(boolean r4) {
        if (r4 == false) goto L5;
        this.n.setImageResource(R.drawable.icon_bbs_recommend_live);
        DyResLoader r5 = DyResLoader.a;
        SVGAImageView r0 = this.n;
        com.yy.hiyo.dyres.inner.d r1 = com.yy.hiyo.bbs.e1.l;
        Intrinsics.checkNotNullExpressionValue(r1, "icon_bbs_recommend_live");
        r5.k(r0, r1, new b(this));
        return;
    L5:
        this.n.setImageResource(R.drawable.icon_bbs_recommend_live);
        this.n.I();
    }

    private static final void K(BbsRecommendLiveModuleVH r0, com.yy.framework.core.y r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.N();
    }

    private final com.yy.mediaservice.u L() {
        return (com.yy.mediaservice.u) this.r.getValue();
    }

    private final void M() {
        this.i.getCircleImageView().setVisibility(0);
    }

    private final void N() {
        if (this.p == true) goto L5;
        return;
    L5:
        com.yy.base.logger.m.l("BbsRecommendLiveModuleV", "hide live", new Object[0]);
        com.yy.framework.core.z.i().t(com.yy.appbase.notify.a.H, this.s);
        this.p = false;
        L().c(null);
        L().stop();
        this.o.removeAllViews();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void O(BbsRecommendLiveModuleVH r3, Ref$ObjectRef r4, View r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$popupWindow");
        com.yy.appbase.common.event.b r6 = r3.t();
        if (r6 == null) goto L5;
        com.yy.appbase.common.event.b.a.a(r6, com.yy.hiyo.bbs.bussiness.tag.event.k.a, null, 2, null);
    L5:
        com.yy.weight.bubble.g r7 = (com.yy.weight.bubble.g) r4.element;
        if (r7 == null) goto L8;
        r7.dismiss();
    L8:
        com.yy.yylite.commonbase.hiido.a r8 = com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "live_ads_button_close_click").p("num_id", String.valueOf(r3.getAdapterPosition() + 1));
        Intrinsics.checkNotNullExpressionValue(r8, "obtain()\n               …Position + 1).toString())");
        com.yy.appbase.extensions.e.b(r8);
    }

    private static final void P(PopupWindow r1) {
        Intrinsics.checkNotNullParameter(r1, "$popupBg");
        r1.dismiss();
    }

    private final void Q() {
        M();
        N();
        J(false);
    }

    private final void R() {
        U();
        V();
        J(true);
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "square_live_ads_show").p("num_id", String.valueOf(getAdapterPosition() + 1));
        Intrinsics.checkNotNullExpressionValue(r0, "obtain()\n            .ev…Position + 1).toString())");
        com.yy.appbase.extensions.e.b(r0);
    }

    private final void S(boolean r2) {
        if (r2 == this.g) goto L9;
        this.g = r2;
        if (r2 == false) goto L7;
        R();
        return;
    L7:
        Q();
        return;
    }

    private final void U() {
        com.yy.hiyo.bbs.bussiness.tag.bean.h r0 = getData();
        if (r0 != null) goto L5;
        return;
    L5:
        this.i.getCircleImageView().setVisibility(0);
        DyResLoader r1 = DyResLoader.a;
        SVGAImageView r2 = this.j;
        com.yy.hiyo.dyres.inner.d r3 = com.yy.hiyo.channel.base.h.a;
        Intrinsics.checkNotNullExpressionValue(r3, "avatar_in_channel_wave");
        r1.k(r2, r3, new e(this, r0));
    }

    private final void V() {
        com.yy.hiyo.bbs.bussiness.tag.bean.h r0 = getData();
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.c().length() != 0) goto L8;
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        return;
    L12:
        if (this.p == false) goto L14;
        return;
    L14:
        com.yy.appbase.service.c0 r2 = ServiceManagerProxy.d();
        if (r2 == null) goto L21;
        com.yy.hiyo.channel.base.l r3 = (com.yy.hiyo.channel.base.l) r2.U(com.yy.hiyo.channel.base.l.class);
        if (r3 == null) goto L21;
        if (r3.T0() == null) goto L21;
        return;
    L21:
        com.yy.base.logger.m.l("BbsRecommendLiveModuleV", "show live", new Object[0]);
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.H, this.s);
        this.p = true;
        this.o.setAlpha(0.0f);
        L().c(this.q);
        L().b(new com.yy.mediaservice.o0.a(r0.a()).e(r0.c()).f(true).c(From.EXT_LIST_PREVIEW).a(), this.o);
        return;
    L8:
        r1 = false;
        goto L9
    }

    public static /* synthetic */ void w(View r0, BbsRecommendLiveModuleVH r1, View r2) {
        C(r0, r1, r2);
    }

    public static /* synthetic */ void x(BbsRecommendLiveModuleVH r0, View r1) {
        B(r0, r1);
    }

    public static /* synthetic */ void y(BbsRecommendLiveModuleVH r0, com.yy.framework.core.y r1) {
        K(r0, r1);
    }

    public static /* synthetic */ void z(PopupWindow r0) {
        P(r0);
    }

    public void T(@NotNull com.yy.hiyo.bbs.bussiness.tag.bean.h r14) {
        Intrinsics.checkNotNullParameter(r14, RemoteMessageConst.DATA);
        N();
        super.setData(r14);
        com.yy.base.logger.m.l("BbsRecommendLiveModuleV", "setData", new Object[0]);
        TextView r1 = this.h;
        String r2 = r14.f();
        if (r2 != null) goto L6;
        r2 = "";
    L6:
        r1.setText(r2);
        long r3 = r14.e();
        com.yy.base.imageloader.g.R(this.i.getCircleImageView(), r14.d() + com.yy.base.utils.x1.j(75), R.drawable.icon_avatar_default_female);
        this.i.setHeadFrame("");
        com.yy.appbase.service.t r4 = (com.yy.appbase.service.t) ServiceManagerProxy.getService(com.yy.appbase.service.t.class);
        if (r4 == null) goto L9;
        r4.at(r3, new d(this, r3));
    L9:
        String r5 = r14.b();
        if (r5 != null) goto L12;
    L15:
        boolean r6 = true;
    L16:
        if (r6 == false) goto L18;
        String r15 = r14.d();
    L19:
        String r7 = r15;
        if (r7 == null) goto L22;
        String r16 = CommonExtensionsKt.C(r7, 140, 0, false, 6, null);
    L23:
        com.yy.base.imageloader.g.S(this.l, r16, R.drawable.icon_avatar_default_female, R.drawable.icon_avatar_default_female);
        com.yy.base.imageloader.g.M(this.m, r16, 0);
        return;
    L22:
        r16 = null;
        goto L23
    L18:
        r15 = r14.b();
        goto L19
    L12:
        if (kotlin.text.h.C(r5) == true) goto L15;
        r6 = false;
        goto L16
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.d
    public boolean c() {
        return true;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.d
    public void d(boolean r1) {
        this.f = r1;
        S(r1);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.c
    public void p0() {
        this.d = false;
        S(false);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.c
    public void q0() {
        boolean r0 = true;
        this.d = true;
        if (this.f == true) goto L6;
        r0 = false;
    L6:
        S(r0);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        T((com.yy.hiyo.bbs.bussiness.tag.bean.h) r1);
    }
}
