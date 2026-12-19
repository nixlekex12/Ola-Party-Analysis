package com.yy.hiyo.channel.component.act.webact;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.viewpager.widget.ViewPager;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.base.bean.ChannelTagItem;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.hiyo.wallet.base.action.ActivityActionList;
import com.yy.hiyo.wallet.base.action.RoomActivityAction;
import com.yy.hiyo.wallet.base.action.RoomActivityActionList;
import com.yy.hiyo.wallet.base.e;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class WebActsPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements e.a {

    @NotNull
    public static final a r = null;

    @NotNull
    private final j h;

    @Nullable
    private com.yy.hiyo.channel.component.act.rightbanner.viewmanager.b i;

    @Nullable
    private com.yy.hiyo.channel.component.act.rightbanner.ui.a j;

    @NotNull
    private final List<ActivityAction> k;

    @NotNull
    private final List<ActivityAction> l;

    @NotNull
    private final List<RoomActivityAction> m;
    private int n;

    @NotNull
    private ViewPager.OnPageChangeListener o;

    @NotNull
    private final b p;

    @NotNull
    private final c q;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends l.f {
        final /* synthetic */ WebActsPresenter a;

        b(WebActsPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void N8(@NotNull l r1, boolean r2) {
            Intrinsics.checkNotNullParameter(r1, "panel");
            com.yy.hiyo.channel.component.act.rightbanner.viewmanager.b r3 = WebActsPresenter.kf(this.a);
            if (r3 == null) goto L6;
            r3.b();
            return;
        }
    }

    public static final class c implements com.yy.hiyo.channel.cbase.context.pagelifecycle.b {
        c() {
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void I4() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.b(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void T7() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.g(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void g6() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.a(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void i3() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.f(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void l() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.c(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void onDetach() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.d(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void onHidden() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.e(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public void onShown() {
        }
    }

    public static final class d extends ViewPager.SimpleOnPageChangeListener {
        final /* synthetic */ WebActsPresenter a;

        d(WebActsPresenter r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r3) {
            super.onPageSelected(r3);
            if (r3 != WebActsPresenter.jf(this.a)) goto L5;
            return;
        L5:
            com.yy.hiyo.channel.component.act.rightbanner.ui.a r0 = WebActsPresenter.lf(this.a, r3);
            if (r0 == null) goto L8;
            r0.onResume();
        L8:
            WebActsPresenter r1 = this.a;
            com.yy.hiyo.channel.component.act.rightbanner.ui.a r2 = WebActsPresenter.lf(r1, WebActsPresenter.jf(r1));
            if (r2 == null) goto L11;
            r2.onPause();
        L11:
            WebActsPresenter.mf(this.a, r3);
        }
    }

    static {
        r = new a(null);
    }

    public WebActsPresenter() {
        this.h = k.b(WebActsPresenter$mPanel$2.INSTANCE);
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.n = -1;
        this.o = new d(this);
        this.p = new b(this);
        this.q = new c();
    }

    public static final /* synthetic */ int jf(WebActsPresenter r0) {
        return r0.n;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.act.rightbanner.viewmanager.b kf(WebActsPresenter r0) {
        return r0.i;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.act.rightbanner.ui.a lf(WebActsPresenter r0, int r1) {
        return r0.pf(r1);
    }

    private final com.yy.hiyo.wallet.base.action.c m3() {
        ChannelTagItem r0 = Ze().baseInfo.tag.getFirstTag();
        com.yy.hiyo.wallet.base.action.c r1 = new com.yy.hiyo.wallet.base.action.c("" + r0.getTagId(), r0.getName(), getChannel().T2().Eb(com.yy.appbase.account.b.n()));
        r1.m(getChannel().R2().yf().getMode());
        r1.k(getChannel().R2().yf().getPluginId());
        ChannelPluginData r2 = getChannel().R2().yf();
        Intrinsics.checkNotNullExpressionValue(r2, "channel.pluginService.curPluginData");
        r1.l(com.yy.hiyo.channel.base.bean.plugins.a.a(r2));
        r1.j(getChannel().t3().d4());
        return r1;
    }

    public static final /* synthetic */ void mf(WebActsPresenter r0, int r1) {
        r0.n = r1;
    }

    private final void nf() {
        this.k.clear();
        this.l.clear();
    }

    private final com.yy.hiyo.channel.component.act.rightbanner.ui.a pf(int r3) {
        if (r3 >= 0) goto L4;
        return null;
    L4:
        if (r3 > this.m.size()) goto L10;
        RoomActivityAction r4 = this.m.get(r3);
        return qf().d(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), r4);
    L10:
        return null;
    }

    @Override // com.yy.hiyo.wallet.base.e.a
    public /* synthetic */ void E3(List r1) {
        com.yy.hiyo.wallet.base.d.b(this, r1);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L13;
        c0 r4 = ServiceManagerProxy.d();
        if (r4 == null) goto L9;
        e r5 = (e) r4.U(e.class);
        if (r5 == null) goto L9;
        r5.o9(this);
    L9:
        com.yy.hiyo.channel.cbase.context.pagelifecycle.c r6 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).E5();
        if (r6 == null) goto L14;
        r6.G4(this.q);
        return;
    L14:
        return;
    }

    @Override // com.yy.hiyo.wallet.base.e.a
    public void ce(@Nullable List<com.yy.hiyo.wallet.base.action.b<RoomActivityActionList>> r4) {
        c0 r0 = ServiceManagerProxy.d();
        Intrinsics.e(r0);
        com.yy.hiyo.wallet.base.action.b r5 = ((e) r0.U(e.class)).nk(r4, e(), m3());
        if (r5 == null) goto L9;
        RoomActivityActionList r1 = (RoomActivityActionList) r5.d;
        if (r1 == null) goto L9;
        CopyOnWriteArrayList<RoomActivityAction> r2 = r1.list;
        if (r2 == null) goto L9;
        com.yy.hiyo.channel.component.act.a.a.a(r2);
    L9:
        this.k.clear();
        com.yy.hiyo.channel.component.act.a r3 = com.yy.hiyo.channel.component.act.a.a;
        if (r5 == null) goto L12;
        RoomActivityActionList r6 = (RoomActivityActionList) r5.d;
    L13:
        RoomActivityActionList r7 = r3.b(r6);
        if (r7 == null) goto L17;
        List<ActivityAction> r8 = this.k;
        CopyOnWriteArrayList<RoomActivityAction> r9 = r7.list;
        Intrinsics.checkNotNullExpressionValue(r9, "it.list");
        r8.addAll(r9);
        return;
    L17:
        return;
    L12:
        r6 = null;
        goto L13
    }

    @Override // com.yy.hiyo.wallet.base.e.a
    public void k3(@Nullable List<com.yy.hiyo.wallet.base.action.b<ActivityActionList>> r5) {
        com.yy.hiyo.wallet.base.action.b r6 = ((e) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getServiceManager().U(e.class)).Uk(r5, e(), m3(), 17);
        this.l.clear();
        if (r6 == null) goto L5;
        ActivityActionList r0 = (ActivityActionList) r6.d;
    L6:
        if (r0 == null) goto L9;
        List<ActivityAction> r1 = this.l;
        T r7 = r6.d;
        Intrinsics.f(r7, "null cannot be cast to non-null type com.yy.hiyo.wallet.base.action.ActivityActionList");
        List<ActivityAction> r8 = ((ActivityActionList) r7).list;
        Intrinsics.checkNotNullExpressionValue(r8, "activityActionWrapper.ac… ActivityActionList).list");
        r1.addAll(r8);
        return;
    L9:
        return;
    L5:
        r0 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.hiyo.channel.component.act.rightbanner.ui.a r0 = this.j;
        if (r0 == null) goto L5;
        r0.setListener(null);
        qf().e(r0);
    L5:
        com.yy.hiyo.channel.component.act.rightbanner.viewmanager.b r1 = this.i;
        if (r1 == null) goto L8;
        r1.b();
    L8:
        this.i = null;
        this.j = null;
        com.yy.hiyo.channel.cbase.context.pagelifecycle.c r2 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).E5();
        if (r2 == null) goto L11;
        r2.t6(this.q);
    L11:
        c0 r3 = ServiceManagerProxy.d();
        if (r3 == null) goto L16;
        e r4 = (e) r3.U(e.class);
        if (r4 == null) goto L16;
        r4.S7(this);
    L16:
        nf();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        com.yy.hiyo.channel.component.act.rightbanner.ui.a r0 = pf(this.n);
        if (r0 == null) goto L6;
        r0.onPause();
        return;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        com.yy.hiyo.channel.component.act.rightbanner.ui.a r0 = pf(this.n);
        if (r0 == null) goto L6;
        r0.onResume();
        return;
    }

    @NotNull
    public final com.yy.hiyo.channel.component.act.rightbanner.viewmanager.b qf() {
        if (this.i != null) goto L12;
        com.yy.hiyo.channel.component.act.rightbanner.viewmanager.b r0 = new com.yy.hiyo.channel.component.act.rightbanner.viewmanager.b(null);
        if (getChannel().t3().S1() == false) goto L7;
    L10:
        boolean r1 = true;
    L11:
        r0.f(r1);
        this.i = r0;
        goto L12
    L7:
        if (getChannel().t3().N() == true) goto L10;
        r1 = false;
    L12:
        com.yy.hiyo.channel.component.act.rightbanner.viewmanager.b r2 = this.i;
        Intrinsics.e(r2);
        return r2;
    }

    @Override // com.yy.hiyo.wallet.base.e.a
    public /* synthetic */ void x4(List r1) {
        com.yy.hiyo.wallet.base.d.d(this, r1);
    }
}
