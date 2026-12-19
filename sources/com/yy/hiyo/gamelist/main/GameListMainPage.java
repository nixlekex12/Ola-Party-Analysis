package com.yy.hiyo.gamelist.main;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.Keep;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.abtest.ABConfig;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.widget.NetStatusLayoutHelper;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.game.service.v;
import com.yy.hiyo.gamelist.base.service.GameTabData;
import com.yy.hiyo.gamelist.main.gamelist.GameListTabPage;
import com.yy.hiyo.search.base.data.HomeSearchModuleData;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.tablayout.AdaptiveSlidingTabLayout;
import com.yy.weight.viewpager.YYViewPager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.r;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class GameListMainPage extends YYConstraintLayout implements t {

    @NotNull
    private final com.yy.hiyo.gamelist.databinding.c d;

    @NotNull
    private final com.yy.base.event.kvo.helper.a f;

    @NotNull
    private List<? extends Pair<com.yy.hiyo.gamelist.base.service.e, ? extends h>> g;

    @Keep
    @NotNull
    private final NetStatusLayoutHelper netStatusLayoutHelper;

    @SourceDebugExtension
    public static final class a<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        /* JADX INFO: renamed from: com.yy.hiyo.gamelist.main.GameListMainPage$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1935a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public C1935a(Function1 r1) {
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

        public a(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(v.class, new C1935a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.hiyo.gamelist.base.service.b.a.c((com.yy.hiyo.gamelist.base.service.b) ServiceManagerProxy.getService(com.yy.hiyo.gamelist.base.service.b.class), null, 1, null);
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            new com.yy.hiyo.gamelist.main.internal.b().b();
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ServiceManagerProxy.b(new a(GameListMainPage$9$1.INSTANCE));
        }
    }

    @SourceDebugExtension
    public static final class e<T> implements com.yy.base.callback.a {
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

        public e(Function1 r1) {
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
    public static final class f<T> implements com.yy.base.callback.a {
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

        public f(Function1 r1) {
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
    public GameListMainPage(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.gamelist.databinding.c r7 = com.yy.hiyo.gamelist.databinding.c.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, GameListMainBinding::inflate)");
        this.d = r7;
        YYPlaceHolderView r0 = r7.f;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.networkLayout");
        this.netStatusLayoutHelper = new NetStatusLayoutHelper(r0);
        com.yy.base.event.kvo.helper.a r8 = new com.yy.base.event.kvo.helper.a(this);
        this.f = r8;
        this.g = r.m();
        ((com.yy.hiyo.gamelist.base.service.b) ServiceManagerProxy.getService(com.yy.hiyo.gamelist.base.service.b.class)).uA(new AnonymousClass1(this));
        r8.d(com.yy.appbase.abtest.newab.d.l.B());
        AdaptiveSlidingTabLayout r9 = r7.i;
        YYViewPager r1 = r7.n;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.viewPager");
        r9.setupViewPager(r1);
        r7.j.setNoDataCallback(new com.yy.hiyo.gamelist.main.a(this));
        r7.j.setRequestCallback(new com.yy.hiyo.gamelist.main.b(this));
        r7.k.setOnClickListener(new com.yy.hiyo.gamelist.main.c());
        r7.g.setOnClickListener(new com.yy.hiyo.gamelist.main.d());
        ServiceManagerProxy.b(new e(new AnonymousClass6(this)));
        ServiceManagerProxy.b(new f(new AnonymousClass7(this)));
        u.X(new c(), 4000);
        z.i().p(com.yy.framework.core.e.q, this);
        com.yy.weight.extensions.a.C2724a r2 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new d(), 2000, r2.a());
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r10 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r7 = com.yy.hiyo.gamelist.databinding.c.b(r10, this);
        goto L7
    }

    public /* synthetic */ GameListMainPage(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static final /* synthetic */ com.yy.hiyo.gamelist.databinding.c B3(GameListMainPage r0) {
        return r0.d;
    }

    public static final /* synthetic */ com.yy.base.event.kvo.helper.a C3(GameListMainPage r0) {
        return r0.f;
    }

    private final void K3() {
        this.d.j.showLoading();
        com.yy.hiyo.gamelist.base.service.b.a.c((com.yy.hiyo.gamelist.base.service.b) ServiceManagerProxy.getService(com.yy.hiyo.gamelist.base.service.b.class), null, 1, null);
    }

    private final void L3(com.yy.hiyo.gamelist.base.service.c r7) {
        Iterator<com.yy.hiyo.gamelist.base.service.e> r0 = ((com.yy.hiyo.gamelist.base.service.b) ServiceManagerProxy.getService(com.yy.hiyo.gamelist.base.service.b.class)).M().getTabs().iterator();
        int r2 = 0;
    L4:
        if (r0.hasNext() == false) goto L9;
        if (Intrinsics.c(r0.next().d(), r7.b().d()) == true) goto L10;
        r2 = r2 + 1;
    L10:
        m.l("HomeGameTab.GameListMainPage", "switchToTab: " + r7 + ", " + r2 + ", " + this.d.n.getCurrentItem(), new Object[0]);
        if (r7.c() == true) goto L19;
        if (r2 >= 0) goto L14;
        return;
    L14:
        if (r2 == this.d.n.getCurrentItem()) goto L21;
        m.l("HomeGameTab.GameListMainPage", "switchToTab: " + r7 + ", from " + this.d.n.getCurrentItem() + ", to " + r2, new Object[0]);
        r7.d(true);
        this.d.n.setCurrentItem(r2, false);
        return;
    L21:
        return;
    L19:
        return;
    L9:
        r2 = -1;
        goto L10
    }

    @KvoMethodAnnotation(name = "test", sourceClass = ABConfig.class, thread = 1)
    private final void onAbTestChange(com.yy.base.event.kvo.b r3) {
        if (com.yy.appbase.abtest.newab.d.l.B().matchB() == true) goto L5;
        this.d.k.setVisibility(0);
        this.d.g.setVisibility(8);
        return;
    L5:
        this.d.k.setVisibility(8);
        this.d.g.setVisibility(0);
    }

    @KvoMethodAnnotation(name = "isDeviderVisible", sourceClass = GameTabData.class, thread = 1)
    private final void onDividerVisibleChanged(com.yy.base.event.kvo.b r5) {
        int r1 = 0;
        m.l("HomeGameTab.GameListMainPage", "onDividerVisibleChanged: newValue " + r5.o() + ", isDividerVisible " + ((com.yy.hiyo.gamelist.base.service.b) ServiceManagerProxy.getService(com.yy.hiyo.gamelist.base.service.b.class)).M().isDividerVisible(), new Object[0]);
        YYView r6 = this.d.c;
        if (((com.yy.hiyo.gamelist.base.service.b) ServiceManagerProxy.getService(com.yy.hiyo.gamelist.base.service.b.class)).M().isDividerVisible() == true) goto L6;
        r1 = 8;
    L6:
        r6.setVisibility(r1);
    }

    @KvoMethodAnnotation(name = "switchToTab", sourceClass = GameTabData.class, thread = 1)
    private final void onSwitchTabEvent(com.yy.base.event.kvo.b r2) {
        com.yy.hiyo.gamelist.base.service.c r3 = ((com.yy.hiyo.gamelist.base.service.b) ServiceManagerProxy.getService(com.yy.hiyo.gamelist.base.service.b.class)).M().getSwitchToTab();
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.c() == false) goto L7;
        return;
    L7:
        if ((!this.g.isEmpty()) == false) goto L12;
        L3(r3);
        return;
    }

    @KvoMethodAnnotation(name = "tabs_changed", sourceClass = GameTabData.class, thread = 1)
    private final void onTabsChanged(com.yy.base.event.kvo.b r8) {
        List<com.yy.hiyo.gamelist.base.service.e> r0 = ((com.yy.hiyo.gamelist.base.service.b) ServiceManagerProxy.getService(com.yy.hiyo.gamelist.base.service.b.class)).M().getTabs();
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L14;
        com.yy.hiyo.gamelist.base.service.e r3 = (com.yy.hiyo.gamelist.base.service.e) r2.next();
        com.yy.hiyo.gamelist.base.service.d r4 = r3.a();
        if ((r4 instanceof com.yy.hiyo.gamelist.base.service.d.a) == false) goto L9;
        Pair r5 = new Pair(r3, new GameListTabPage(r3));
    L12:
        if (r5 == null) goto L4;
        r1.add(r5);
        goto L4
    L9:
        if ((r4 instanceof com.yy.hiyo.gamelist.base.service.d.b) == false) goto L11;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        r5 = new Pair(r3, new com.yy.hiyo.gamelist.main.h5tab.d(r3, r6));
        goto L12
    L11:
        r5 = null;
        goto L12
    L14:
        this.g = r1;
        int r7 = 0;
        m.l("HomeGameTab.GameListMainPage", "onTabsChanged: size " + this.g.size() + ", " + this.g, new Object[0]);
        if ((!this.g.isEmpty()) == false) goto L17;
        this.d.n.setOffscreenPageLimit(this.g.size());
        this.d.n.setAdapter(new i(this.g));
        AdaptiveSlidingTabLayout r9 = this.d.i;
        Context r10 = getContext();
        Intrinsics.checkNotNullExpressionValue(r10, "context");
        r9.setTabAdapter(new g(r10, this.g));
        this.d.j.showContent();
        this.d.n.setCurrentItem(0);
    L19:
        if (this.g.size() > 1) goto L21;
        AdaptiveSlidingTabLayout r11 = this.d.i;
        r7 = 8;
    L22:
        r11.setVisibility(r7);
        if ((!this.g.isEmpty()) == false) goto L35;
        com.yy.hiyo.gamelist.base.service.c r12 = ((com.yy.hiyo.gamelist.base.service.b) ServiceManagerProxy.getService(com.yy.hiyo.gamelist.base.service.b.class)).M().getSwitchToTab();
        if (r12 != null) goto L27;
        return;
    L27:
        if (r12.c() == true) goto L37;
        L3(r12);
        return;
    L37:
        return;
    L35:
        return;
    L21:
        r11 = this.d.i;
        goto L22
    L17:
        this.d.j.showError();
        goto L19
    }

    public static /* synthetic */ void r3(View r0) {
        y3(r0);
    }

    public static /* synthetic */ void s3(GameListMainPage r0, int r1) {
        w3(r0, r1);
    }

    public static /* synthetic */ void t3(View r0) {
        z3(r0);
    }

    public static /* synthetic */ void u3(GameListMainPage r0) {
        v3(r0);
    }

    private static final void v3(GameListMainPage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.K3();
    }

    private static final void w3(GameListMainPage r0, int r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.K3();
    }

    private static final void y3(View r0) {
        ((com.yy.hiyo.gamelist.base.service.b) ServiceManagerProxy.getService(com.yy.hiyo.gamelist.base.service.b.class)).b0();
    }

    private static final void z3(View r0) {
        ((com.yy.hiyo.gamelist.base.service.b) ServiceManagerProxy.getService(com.yy.hiyo.gamelist.base.service.b.class)).b0();
    }

    @NotNull
    public final String D3() {
        return this.g.get(this.d.n.getCurrentItem()).getFirst().d();
    L4:
        e = move-exception;
        m.d("HomeGameTab.GameListMainPage", "currentTabId error: " + e.getStackTrace(), new Object[0]);
        Iterator<T> r0 = ((com.yy.hiyo.gamelist.base.service.b) ServiceManagerProxy.getService(com.yy.hiyo.gamelist.base.service.b.class)).M().getTabs().iterator();
    L7:
        if (r0.hasNext() == false) goto L11;
        Object r1 = r0.next();
        if ((((com.yy.hiyo.gamelist.base.service.e) r1).a() instanceof com.yy.hiyo.gamelist.base.service.d.a) == false) goto L7;
    L12:
        com.yy.hiyo.gamelist.base.service.e r2 = (com.yy.hiyo.gamelist.base.service.e) r1;
        if (r2 != null) goto L15;
        return "";
    L15:
        return r2.d();
    L11:
        r1 = null;
        goto L12
    }

    public final void H3(boolean r4) {
        m.l("HomeGameTab.GameListMainPage", "onTabHide: " + r4, new Object[0]);
        Pair r0 = (Pair) r.k0(this.g, this.d.n.getCurrentItem());
        if (r0 == null) goto L8;
        h r1 = (h) r0.getSecond();
        if (r1 == null) goto L9;
        r1.onTabHide(r4);
        return;
    L9:
        return;
    }

    public final void J3(boolean r4) {
        m.l("HomeGameTab.GameListMainPage", "onTabShow: " + r4, new Object[0]);
        Pair r0 = (Pair) r.k0(this.g, this.d.n.getCurrentItem());
        if (r0 == null) goto L8;
        h r1 = (h) r0.getSecond();
        if (r1 == null) goto L9;
        r1.onTabShow(r4);
        return;
    L9:
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull y r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.NOTIFICATION);
        if (r4.a != com.yy.framework.core.e.q) goto L6;
        com.yy.weight.extensions.a.C2724a r5 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new b(), 2000, r5.a());
        return;
    }

    public final void onDestroy() {
        m.l("HomeGameTab.GameListMainPage", "onDestroy", new Object[0]);
        if (getParent() != null) goto L5;
    L13:
        ((com.yy.hiyo.newhome.v5.b) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.b.class)).iA();
        ((com.yy.hiyo.gamelist.base.service.a) ServiceManagerProxy.getService(com.yy.hiyo.gamelist.base.service.a.class)).k().onTrimMemory();
        return;
    L5:
        if ((getParent() instanceof ViewGroup) == false) goto L13;
        ViewParent r0 = getParent();     // Catch: Exception -> L8
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r0).removeView(this);     // Catch: Exception -> L8
    L8:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L13;
        throw e;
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
        this.d.l.setText(r3.b());
        return;
    L12:
        return;
    L7:
        r0 = false;
        goto L8
    }
}
