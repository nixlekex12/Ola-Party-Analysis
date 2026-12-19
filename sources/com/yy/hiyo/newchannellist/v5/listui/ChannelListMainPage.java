package com.yy.hiyo.newchannellist.v5.listui;

import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.hiyo.hgimage.HgImageLoader;
import com.hiyo.hgimage.api.ImageData;
import com.live.party.R;
import com.yy.appbase.abtest.ABConfig;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.privacy.PrivacyModuleData;
import com.yy.appbase.widget.NetStatusLayoutHelper;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.framework.core.v;
import com.yy.hiyo.newchannellist.ListTab;
import com.yy.hiyo.newchannellist.NewChannelListData;
import com.yy.hiyo.newchannellist.databinding.w;
import com.yy.hiyo.newchannellist.v5.itemtab.TabClickListener;
import com.yy.hiyo.newchannellist.v5.widget.LazyFollowInRoomFloatView;
import com.yy.hiyo.newchannellist.v5.widget.RecommendClosedTipView;
import com.yy.hiyo.newhome.v5.NaviData;
import com.yy.hiyo.search.base.data.HomeSearchModuleData;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.tablayout.AdaptiveSlidingTabLayout;
import com.yy.weight.viewpager.YYViewPager;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class ChannelListMainPage extends YYConstraintLayout {

    @NotNull
    private final com.yy.base.event.kvo.helper.a d;

    @NotNull
    private final com.yy.hiyo.newchannellist.h f;

    @NotNull
    private final kotlin.j g;

    @NotNull
    private final kotlin.j h;

    @NotNull
    private final kotlin.j i;

    @NotNull
    private final kotlin.j j;

    @NotNull
    private final kotlin.j k;

    public static final class a implements AdaptiveSlidingTabLayout.b {
        final /* synthetic */ ChannelListMainPage a;

        a(ChannelListMainPage r1) {
            this.a = r1;
        }

        @Override // com.yy.weight.tablayout.AdaptiveSlidingTabLayout.b
        public void a(int r3) {
            ChannelListMainPage.H3(this.a).M().setSelectedItem(ChannelListMainPage.H3(this.a).M().getTabs().get(r3));
            com.yy.base.logger.m.l("ChannelListMainPage", "OnTabChangeListener onChanged " + r3 + ", " + ChannelListMainPage.H3(this.a).M().getSelectedItem(), new Object[0]);
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ ChannelListMainPage a;
        final /* synthetic */ NaviData b;

        public b(ChannelListMainPage r1, NaviData r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ChannelListMainPage.M3(this.a, this.b);
            ChannelListMainPage.L3(this.a, this.b);
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ ChannelListMainPage a;

        public c(ChannelListMainPage r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ChannelListMainPage.K3(this.a);
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ ChannelListMainPage a;

        public d(ChannelListMainPage r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            RecycleImageView r0 = new RecycleImageView(this.a.getContext());
            r0.setScaleType(ImageView.ScaleType.CENTER_CROP);
            ChannelListMainPage.C3(this.a).g.c(r0);
            float r1 = 36;
            HgImageLoader.t(r0).l("https://o-static.ihago.net/ctest/d997d660c1d157ece8aceb9caa30e6b9/erweima.png").y(w0.d(r1), w0.d(r1)).m();
            r0.setOnClickListener(e.a);
            YYImageView r2 = ChannelListMainPage.C3(this.a).k;
            Intrinsics.checkNotNullExpressionValue(r2, "binding.imgLogo");
            CommonExtensionsKt.u(r2, ChannelListMainPage$setDebugTools$1$2.INSTANCE);
            if (com.yy.base.env.m.e == false) goto L6;
            ChannelListMainPage.C3(this.a).k.setBackgroundColor(-65536);
            ToastUtils.n(this.a.getContext(), "性能测试包");
            return;
        }
    }

    static final class e implements View.OnClickListener {
        public static final e a = null;

        static {
            a = new e();
        }

        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View r2) {
            v.r().a(com.yy.framework.core.d.OPEN_SCANE);
        }
    }

    @SourceDebugExtension
    public static final class f implements Runnable {
        final /* synthetic */ ChannelListMainPage a;

        public f(ChannelListMainPage r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            final ChannelListMainPage r1 = this.a;
            ServiceManagerProxy.b(new g(new ChannelListMainPage$setDynamicEntrance$1$1(r1)));
            YYPlaceHolderView r0 = ChannelListMainPage.C3(this.a).b;
            Intrinsics.checkNotNullExpressionValue(r0, "binding.adRankHolder");
            r0.setVisibility(8);
        }
    }

    @SourceDebugExtension
    public static final class g<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        @SourceDebugExtension
        public static final class a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public g(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(com.yy.hiyo.newhome.v5.b.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    @SourceDebugExtension
    public static final class h<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        @SourceDebugExtension
        public static final class a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public h(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(com.yy.hiyo.search.base.a.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    @SourceDebugExtension
    public static final class i implements Runnable {
        final /* synthetic */ ChannelListMainPage a;

        public i(ChannelListMainPage r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Rect r0 = new Rect();
            ChannelListMainPage.C3(this.a).j.getHitRect(r0);
            float r1 = -10;
            r0.inset(w0.d(r1), w0.d(r1));
            this.a.setTouchDelegate(new TouchDelegate(r0, ChannelListMainPage.C3(this.a).j));
        }
    }

    @SourceDebugExtension
    public static final class j implements Runnable {
        final /* synthetic */ ChannelListMainPage a;

        public j(ChannelListMainPage r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            NaviData r0 = ((com.yy.hiyo.newhome.v5.c) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.c.class)).ns();
            u.X(new b(this.a, r0), 0);
        }
    }

    @JvmOverloads
    public ChannelListMainPage(@NotNull final Context r7, @Nullable AttributeSet r8) {
        Intrinsics.checkNotNullParameter(r7, "context");
        super(r7, r8);
        com.yy.base.event.kvo.helper.a r9 = new com.yy.base.event.kvo.helper.a(this);
        this.d = r9;
        com.yy.hiyo.newchannellist.h r0 = (com.yy.hiyo.newchannellist.h) ServiceManagerProxy.getService(com.yy.hiyo.newchannellist.h.class);
        this.f = r0;
        this.g = kotlin.k.b(new ChannelListMainPage$binding$2(this));
        this.h = kotlin.k.b(new ChannelListMainPage$tabsAdapter$2(r7));
        this.i = kotlin.k.b(new ChannelListMainPage$channelListTabClickListener$2(r7, this));
        this.j = kotlin.k.b(new ChannelListMainPage$netStatusLayoutHelper$2(this));
        this.k = kotlin.k.b(new ChannelListMainPage$firfvFollowRemind$2(this));
        AdaptiveSlidingTabLayout r10 = getBinding().d;
        YYViewPager r1 = getBinding().s;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.viewPager");
        r10.setupViewPager(r1);
        StateListAnimator r11 = new StateListAnimator();
        r11.addState(new int[0], ObjectAnimator.ofFloat(getBinding().d, "elevation", new float[]{0.0f}));
        getBinding().c.setStateListAnimator(r11);
        getBinding().s.setAdapter(getTabsAdapter());
        getBinding().s.f(false);
        getBinding().d.setTabChangeListener(new a(this));
        getBinding().d.setTabClickListener(getChannelListTabClickListener());
        getBinding().s.addOnPageChangeListener(getTabsAdapter());
        r9.d(r0.M());
        r9.d(com.yy.appbase.abtest.newab.d.l.B());
        getBinding().q.setOnClickListener(new com.yy.hiyo.newchannellist.v5.listui.a(this));
        getBinding().n.setOnClickListener(new com.yy.hiyo.newchannellist.v5.listui.b(this));
        YYImageView r12 = getBinding().k;
        if (e0.f() == false) goto L5;
        ImageView.ScaleType r13 = ImageView.ScaleType.FIT_START;
    L6:
        r12.setScaleType(r13);
        getBinding().j.setOnClickListener(new com.yy.hiyo.newchannellist.v5.listui.c(this));
        YYImageView r14 = getBinding().j;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.imgCreate");
        r14.postDelayed(new i(this), 2000);
        getBinding().p.setRequestCallback(new com.yy.hiyo.newchannellist.v5.listui.d(this));
        ServiceManagerProxy.b(new h(new AnonymousClass7(this)));
        X3();
        u.T(new j(this), 0, com.yy.weight.extensions.a.C2724a.b.a());
        if (com.yy.base.utils.g.e() == false) goto L9;
    L12:
        W3();
        return;
    L9:
        if (com.yy.base.env.l.F() == true) goto L12;
        if (com.yy.base.env.m.e == true) goto L12;
        return;
    L5:
        r13 = ImageView.ScaleType.FIT_END;
        goto L6
    }

    public /* synthetic */ ChannelListMainPage(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    private static final void B3(ChannelListMainPage r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.getBinding().p.showLoading();
        T3(r1, null, 1, null);
    }

    public static final /* synthetic */ w C3(ChannelListMainPage r0) {
        return r0.getBinding();
    }

    public static final /* synthetic */ com.yy.base.event.kvo.helper.a D3(ChannelListMainPage r0) {
        return r0.d;
    }

    public static final /* synthetic */ com.yy.hiyo.newchannellist.h H3(ChannelListMainPage r0) {
        return r0.f;
    }

    public static final /* synthetic */ TabViewPageAdapter J3(ChannelListMainPage r0) {
        return r0.getTabsAdapter();
    }

    public static final /* synthetic */ void K3(ChannelListMainPage r0) {
        r0.Y3();
    }

    public static final /* synthetic */ void L3(ChannelListMainPage r0, NaviData r1) {
        r0.a4(r1);
    }

    public static final /* synthetic */ void M3(ChannelListMainPage r0, NaviData r1) {
        r0.c4(r1);
    }

    public static final /* synthetic */ void N3(ChannelListMainPage r0) {
        r0.e4();
    }

    private final void O3() {
        getFirfvFollowRemind().g();
        getTabsAdapter().f();
    }

    private static final void R3(ChannelListMainPage r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.base.logger.m.l("ChannelListMainPage", "release", new Object[0]);
        r3.d.a();
        r3.getTabsAdapter().destroy();
        if (r3.getParent() != null) goto L5;
    L13:
        r3.getNetStatusLayoutHelper().c();
        ((com.yy.hiyo.newhome.v5.b) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.b.class)).Eh();
        return;
    L5:
        if ((r3.getParent() instanceof ViewGroup) == false) goto L13;
        ViewParent r0 = r3.getParent();     // Catch: Exception -> L8
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r0).removeView(r3);     // Catch: Exception -> L8
    L8:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L13;
        throw e;
    }

    private final void S3(final Function0<Unit> r3) {
        this.f.Oq(new ChannelListMainPage$requestData$1(this, r3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void T3(ChannelListMainPage r0, Function0 r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = null;
    L5:
        r0.S3(r1);
    }

    private final void W3() {
        u.X(new d(this), 5000);
    }

    private final void X3() {
        u.X(new f(this), 2000);
    }

    private final void Y3() {
        if (((com.yy.appbase.service.privacy.a) ServiceManagerProxy.getService(com.yy.appbase.service.privacy.a.class)).RJ() == false) goto L19;
        boolean r3 = true;
        if ((getBinding().m.getContentView() instanceof RecommendClosedTipView) == false) goto L12;
        YYPlaceHolderView r1 = getBinding().m;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.recommendClosedTipView");
        if (r1.getVisibility() != 0) goto L9;
        boolean r2 = true;
    L10:
        if (r2 == false) goto L12;
    L13:
        if (r3 == false) goto L15;
        return;
    L15:
        PrivacyModuleData r0 = ((com.yy.appbase.service.privacy.a) ServiceManagerProxy.getService(com.yy.appbase.service.privacy.a.class)).M();
        YYPlaceHolderView r4 = getBinding().m;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        r4.c(new RecommendClosedTipView(r6, null, 0, 6, null));
        if (r0.getForceRefreshHomeList() == false) goto L18;
        this.f.M().setTabs(r.m());
        S3(new ChannelListMainPage$showRecommendClosedTipViewIfNeed$1(this));
        r0.setForceRefreshHomeList(false);
        return;
    L18:
        YYPlaceHolderView r5 = getBinding().m;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.recommendClosedTipView");
        r5.setVisibility(0);
        return;
    L9:
        r2 = false;
    L12:
        r3 = false;
        goto L13
    L19:
        YYPlaceHolderView r7 = getBinding().m;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.recommendClosedTipView");
        r7.setVisibility(8);
    }

    private final void a4(NaviData r5) {
        if (r5.e().length() <= 0) goto L5;
        boolean r0 = true;
    L7:
        if (r0 == false) goto L9;
        YYImageView r1 = getBinding().j;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.imgCreate");
        String r6 = r5.e();
        float r2 = 28;
        ImageData.Builder<Drawable> r7 = HgImageLoader.t(r1).l(r6).y(w0.d(r2), w0.d(r2));
        r7.h(R.drawable.icon_channel_list_home);
        r7.m();
        return;
    L9:
        getBinding().j.setSrcAsync(R.drawable.icon_channel_list_home);
        return;
    L5:
        r0 = false;
        goto L7
    }

    private final void c4(NaviData r5) {
        if (r5.g().length() <= 0) goto L5;
        boolean r0 = true;
    L7:
        if (r0 == false) goto L9;
        YYImageView r1 = getBinding().k;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.imgLogo");
        String r6 = r5.g();
        ImageData.Builder<Drawable> r7 = HgImageLoader.t(r1).l(r6).y(w0.d(82), w0.d(24));
        r7.h(R.drawable.icon_channel_list_hago_logo);
        r7.m();
        return;
    L9:
        getBinding().k.setSrcAsync(R.drawable.icon_channel_list_hago_logo);
        return;
    L5:
        r0 = false;
        goto L7
    }

    private final void d4(String r2) {
        getBinding().r.setText(r2);
    }

    private final void e4() {
        ListTab r0 = this.f.M().getSelectedItem();
        if (r0 == null) goto L10;
        int r1 = this.f.M().getTabs().indexOf(r0);
        com.yy.base.logger.m.l("ChannelListMainPage", "updateSelectedTab " + r1 + ", " + r0, new Object[0]);
        if (r1 >= 0) goto L7;
    L9:
        com.yy.appbase.useractionstat.b.m("Channel", "" + r0.getTabId());
        goto L10
    L7:
        if (r1 == getBinding().s.getCurrentItem()) goto L9;
        getBinding().s.setCurrentItem(r1, false);
    L10:
        getTabsAdapter().i();
    }

    private final w getBinding() {
        return (w) this.g.getValue();
    }

    private final TabClickListener getChannelListTabClickListener() {
        return (TabClickListener) this.i.getValue();
    }

    private final LazyFollowInRoomFloatView getFirfvFollowRemind() {
        return (LazyFollowInRoomFloatView) this.k.getValue();
    }

    private final NetStatusLayoutHelper getNetStatusLayoutHelper() {
        return (NetStatusLayoutHelper) this.j.getValue();
    }

    private final TabViewPageAdapter getTabsAdapter() {
        return (TabViewPageAdapter) this.h.getValue();
    }

    @KvoMethodAnnotation(name = "test", sourceClass = ABConfig.class, thread = 1)
    private final void onAbTestChange(com.yy.base.event.kvo.b r5) {
        if (com.yy.appbase.abtest.newab.d.l.B().matchB() == true) goto L5;
        YYFrameLayout r6 = getBinding().q;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.topViewBox");
        r6.setVisibility(0);
        YYImageView r7 = getBinding().n;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.rightTopSearchV");
        r7.setVisibility(8);
        return;
    L5:
        YYFrameLayout r8 = getBinding().q;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.topViewBox");
        r8.setVisibility(8);
        YYImageView r9 = getBinding().n;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.rightTopSearchV");
        r9.setVisibility(0);
    }

    @KvoMethodAnnotation(name = "divideLine", sourceClass = NewChannelListData.class, thread = 1)
    private final void onDivideLineVisibilityChanged(com.yy.base.event.kvo.b r2) {
        if (Intrinsics.c(r2.o(), Boolean.TRUE) == false) goto L5;
        View r3 = getBinding().h;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.divideLine");
        int r0 = 0;
    L6:
        r3.setVisibility(r0);
        return;
    L5:
        r3 = getBinding().h;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.divideLine");
        r0 = 4;
        goto L6
    }

    @KvoMethodAnnotation(name = "selectedItem", sourceClass = NewChannelListData.class, thread = 1)
    private final void onSelectedChanged(com.yy.base.event.kvo.b r1) {
        e4();
    }

    @KvoMethodAnnotation(name = "tabs", sourceClass = NewChannelListData.class)
    private final void onTabsChanged(final com.yy.base.event.kvo.b r2) {
        com.yy.weight.extensions.k.w(this, new AnonymousClass1(r2, this));
    }

    public static /* synthetic */ void r3(ChannelListMainPage r0, View r1) {
        w3(r0, r1);
    }

    public static /* synthetic */ void s3(ChannelListMainPage r0, View r1) {
        y3(r0, r1);
    }

    public static /* synthetic */ void t3(ChannelListMainPage r0, int r1) {
        B3(r0, r1);
    }

    public static /* synthetic */ void u3(ChannelListMainPage r0, View r1) {
        z3(r0, r1);
    }

    public static /* synthetic */ void v3(ChannelListMainPage r0) {
        R3(r0);
    }

    private static final void w3(ChannelListMainPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.f.b0();
        com.yy.hiyo.newchannellist.hiido.a.a.i();
    }

    private static final void y3(ChannelListMainPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.f.b0();
        com.yy.hiyo.newchannellist.hiido.a.a.i();
    }

    private static final void z3(ChannelListMainPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.O3();
        r0.f.vD();
        com.yy.hiyo.newchannellist.hiido.a.a.h();
    }

    public final void P3() {
        com.yy.base.logger.m.l("ChannelListMainPage", "onTabHide", new Object[0]);
        getFirfvFollowRemind().g();
        getTabsAdapter().f();
    }

    public final void Q3() {
        com.yy.appbase.util.u.a.x("ChannelListMainPage", new com.yy.hiyo.newchannellist.v5.listui.e(this), this, true);
    }

    public final void V3() {
        int r0 = getTabsAdapter().getCount();
        int r1 = getBinding().s.getCurrentItem();
        if (r1 < 0) goto L6;
        if (r1 >= r0) goto L6;
        boolean r2 = true;
    L7:
        if (r2 == false) goto L10;
        com.yy.base.logger.m.l("ChannelListMainPage", "onTabClick, refresh index: " + getBinding().s.getCurrentItem(), new Object[0]);
        getTabsAdapter().a(getBinding().s.getCurrentItem(), new ChannelListMainPage$scrollTopRefresh$1(this));
        return;
    L10:
        return;
    L6:
        r2 = false;
        goto L7
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getFirfvFollowRemind().e();
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getFirfvFollowRemind().f();
    }

    @KvoMethodAnnotation(name = "searchConfig", sourceClass = HomeSearchModuleData.class, thread = 1)
    public final void updateSearchConfig(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        com.yy.hiyo.search.base.data.bean.c r3 = (com.yy.hiyo.search.base.data.bean.c) r2.o();
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.b().length() <= 0) goto L7;
        boolean r0 = true;
    L8:
        if (r0 == false) goto L12;
        d4(r3.b());
        return;
    L12:
        return;
    L7:
        r0 = false;
        goto L8
    }

    public final void z() {
        getFirfvFollowRemind().h();
        getTabsAdapter().g();
        com.yy.hiyo.newchannellist.hiido.a r0 = com.yy.hiyo.newchannellist.hiido.a.a;
        r0.k();
        YYImageView r1 = getBinding().j;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.imgCreate");
        boolean r2 = true;
        if (r1.getVisibility() != 0) goto L5;
        boolean r3 = true;
    L6:
        if (r3 == false) goto L8;
        r0.g();
    L8:
        YYFrameLayout r4 = getBinding().q;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.topViewBox");
        if (r4.getVisibility() == 0) goto L12;
        r2 = false;
    L12:
        if (r2 == false) goto L14;
        r0.j();
    L14:
        u.X(new c(this), 200);
        return;
    L5:
        r3 = false;
        goto L6
    }
}
