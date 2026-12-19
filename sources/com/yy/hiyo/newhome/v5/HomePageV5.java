package com.yy.hiyo.newhome.v5;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.viewpager.widget.PagerAdapter;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.hiyo.newhome.ad.HomePageAdHelper;
import com.yy.hiyo.x2c.X2CUtils;
import com.yy.weight.viewpager.NoScrollerViewPager;
import java.util.Iterator;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class HomePageV5 extends FrameLayout implements com.yy.hiyo.newhome.internal.d {

    @NotNull
    private final com.yy.framework.core.m a;
    private boolean b;

    @NotNull
    private final kotlin.j c;

    @NotNull
    private final com.yy.base.event.kvo.helper.a d;

    @NotNull
    private final HomePageV5 f;

    @NotNull
    private final NaviBarV5 g;

    @NotNull
    private final NoScrollerViewPager h;

    @NotNull
    private final HomePageAdHelper i;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[HomeNaviType.values().length];
            r0[HomeNaviType.CHANNEL.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L15:
            r0[HomeNaviType.GAME.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L23:
            r0[HomeNaviType.DISCOVER.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L17:
            r0[HomeNaviType.CHAT.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L19:
            r0[HomeNaviType.ME.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L8:
            a = r0;
        }
    }

    @SourceDebugExtension
    public static final class b<T> implements com.yy.base.callback.a {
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

        public b(Function1 r1) {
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

    @JvmOverloads
    public HomePageV5(@NotNull com.yy.framework.core.m r2, @NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r2, "env");
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        this.a = r2;
        this.c = kotlin.k.b(HomePageV5$data$2.INSTANCE);
        com.yy.base.event.kvo.helper.a r5 = new com.yy.base.event.kvo.helper.a(this);
        this.d = r5;
        this.f = this;
        this.i = new HomePageAdHelper();
        X2CUtils.mergeInflate(r3, R.layout.home_page_v5, this);
        View r6 = findViewById(R.id.navBar);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.navBar)");
        NaviBarV5 r7 = (NaviBarV5) r6;
        this.g = r7;
        View r8 = findViewById(R.id.viewPager);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.viewPager)");
        this.h = (NoScrollerViewPager) r8;
        r5.d(((d) ServiceManagerProxy.getService(d.class)).M());
        r7.setOnItemClick(new AnonymousClass1(this));
    }

    public /* synthetic */ HomePageV5(com.yy.framework.core.m r1, Context r2, AttributeSet r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = null;
    L5:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ HomePageAdHelper a(HomePageV5 r0) {
        return r0.i;
    }

    public static final /* synthetic */ IHomeTabModule b(HomePageV5 r0, int r1) {
        return r0.h(r1);
    }

    public static final /* synthetic */ NoScrollerViewPager c(HomePageV5 r0) {
        return r0.h;
    }

    public static final /* synthetic */ void d(HomePageV5 r0, NaviItemV5 r1) {
        r0.i(r1);
    }

    public static final /* synthetic */ boolean e(HomePageV5 r0) {
        return r0.b;
    }

    public static final /* synthetic */ void f(HomePageV5 r0, IHomeTabModule r1) {
        r0.j(r1);
    }

    public static final /* synthetic */ void g(HomePageV5 r0, NaviItemV5 r1) {
        r0.k(r1);
    }

    private final HomeData getData() {
        return (HomeData) this.c.getValue();
    }

    private final IHomeTabModule h(int r4) {
        HomeNaviType r5 = getData().getNaviItems().get(r4).getType();
        Iterator<T> r0 = getData().getNaviModules().iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        Object r1 = r0.next();
        if (((IHomeTabModule) r1).getTabStatus().getNaviType() != r5) goto L8;
        boolean r2 = true;
    L9:
        if (r2 == false) goto L4;
    L12:
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.hiyo.newhome.v5.IHomeTabModule");
        return (IHomeTabModule) r1;
    L8:
        r2 = false;
        goto L9
    L11:
        r1 = null;
        goto L12
    }

    private final void i(NaviItemV5 r7) {
        d r0 = (d) ServiceManagerProxy.getService(d.class);
        IHomeTabModule r1 = r0.ao(r7.getType());
        if (r1 == null) goto L13;
        NaviItemV5 r4 = r0.M().getSelectedItem();
        if (r4 == null) goto L7;
        HomeNaviType r5 = r4.getType();
    L9:
        if (r5 == r7.getType()) goto L11;
        boolean r6 = true;
    L12:
        r1.onTabClick(r6);
        goto L13
    L11:
        r6 = false;
        goto L12
    L7:
        r5 = null;
    L13:
        int r8 = a.a[r7.getType().ordinal()];
        if (r8 != 1) goto L16;
        d.a.b(r0, null, null, 3, null);
    L28:
        ServiceManagerProxy.b(new b(HomePageV5$handleClick$2.INSTANCE));
        return;
    L16:
        if (r8 == 2) goto L26;
        if (r8 != 3) goto L19;
        d.a.d(r0, null, 1, null);
        goto L28
    L19:
        if (r8 != 4) goto L21;
        d.a.c(r0, null, 1, null);
        goto L28
    L21:
        if (r8 != 5) goto L28;
        d.a.f(r0, null, 1, null);
        goto L28
    L26:
        d.a.e(r0, null, 1, null);
        goto L28
    }

    private final void j(IHomeTabModule r2) {
        HomeData r0 = ((d) ServiceManagerProxy.getService(d.class)).M();
        if (r2 == null) goto L7;
        IHomeTabModule.TabStatus r3 = r2.getTabStatus();
        if (r3 == null) goto L7;
        HomeNaviType r4 = r3.getNaviType();
    L8:
        r0.setRealShowingNaviType(r4);
        return;
    L7:
        r4 = null;
        goto L8
    }

    private final void k(NaviItemV5 r5) {
        Iterator<T> r0 = ((d) ServiceManagerProxy.getService(d.class)).M().getNaviModules().iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        Object r1 = r0.next();
        if (((IHomeTabModule) r1).getTabStatus().getNaviType() != r5.getType()) goto L8;
        boolean r2 = true;
    L9:
        if (r2 == false) goto L4;
    L12:
        IHomeTabModule r3 = (IHomeTabModule) r1;
        if (r3 == null) goto L25;
        IHomeTabModule.TabStatus r4 = r3.getTabStatus();
        if (r4 == null) goto L26;
        IHomeTabModule.RedDotData r6 = r4.getRedDotData();
        if (r6 == null) goto L27;
        com.yy.hiyo.newhome.hiido.a.a.b(r5.getType(), r6.getRedDotCount());
        com.yy.appbase.useractionstat.b.q("" + r5.getType(), "userclick");
        return;
    L27:
        return;
    L26:
        return;
    L25:
        return;
    L8:
        r2 = false;
        goto L9
    L11:
        r1 = null;
        goto L12
    }

    @KvoMethodAnnotation(name = "naviModules", sourceClass = HomeData.class)
    private final void onItemChanged(final com.yy.base.event.kvo.b r2) {
        com.yy.weight.extensions.k.w(this, new C40311(r2, this));
    }

    @KvoMethodAnnotation(name = "selectedItem", sourceClass = HomeData.class)
    private final void onTabSelected(final com.yy.base.event.kvo.b r2) {
        com.yy.weight.extensions.k.w(this, new C40321(r2, this));
    }

    @Override // com.yy.hiyo.newhome.internal.d
    public void K0() {
        ((com.yy.hiyo.newhome.v5.dialog.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.dialog.d.class)).K0();
    }

    @Override // com.yy.hiyo.newhome.internal.d
    public void L0() {
        this.b = true;
        PagerAdapter r0 = this.h.getAdapter();
        if (r0 == null) goto L5;
        Integer r1 = Integer.valueOf(r0.getCount());
    L7:
        if (CommonExtensionsKt.o(r1) > 0) goto L9;
        return;
    L9:
        if (this.h.getCurrentItem() < 0) goto L13;
        com.yy.base.logger.m.l("HomeV5.HomePageV5", "onHomeShow", new Object[0]);
        IHomeTabModule r2 = h(this.h.getCurrentItem());
        r2.onTabShow(false);
        j(r2);
        return;
    L13:
        return;
    L5:
        r1 = null;
        goto L7
    }

    @Override // com.yy.hiyo.newhome.internal.d
    public void M0() {
        this.b = false;
        PagerAdapter r1 = this.h.getAdapter();
        if (r1 == null) goto L5;
        Integer r2 = Integer.valueOf(r1.getCount());
    L7:
        if (CommonExtensionsKt.o(r2) > 0) goto L9;
        return;
    L9:
        if (this.h.getCurrentItem() < 0) goto L13;
        com.yy.base.logger.m.l("HomeV5.HomePageV5", "onHomeHide", new Object[0]);
        h(this.h.getCurrentItem()).onTabHide(false);
        j(null);
        return;
    L13:
        return;
    L5:
        r2 = null;
        goto L7
    }

    @Override // com.yy.hiyo.newhome.internal.d
    public /* bridge */ /* synthetic */ View getContentView() {
        return getContentView();
    }

    @Override // com.yy.hiyo.newhome.internal.d
    @NotNull
    public HomePageV5 getContentView() {
        return this.f;
    }

    @NotNull
    public final com.yy.framework.core.m getEnv() {
        return this.a;
    }

    @Override // com.yy.hiyo.newhome.internal.d
    public boolean onBackPress() {
        return h(this.h.getCurrentItem()).onBackPress();
    }
}
