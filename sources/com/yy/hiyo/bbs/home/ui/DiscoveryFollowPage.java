package com.yy.hiyo.bbs.home.ui;

import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.appbase.extensions.ViewExtensionsKt;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.apm.pagespeed.PageSpeedMonitor;
import com.yy.hiyo.bbs.base.bean.a1;
import com.yy.hiyo.bbs.base.bean.discoverpeople.DiscoverPeopleModuleData;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.databinding.q0;
import com.yy.hiyo.bbs.h1;
import com.yy.hiyo.relation.base.RelationNumInfo;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class DiscoveryFollowPage extends com.yy.hiyo.bbs.base.view.a {

    @NotNull
    private com.yy.hiyo.bbs.home.page.a a;

    @NotNull
    private final CopyOnWriteArrayList<BasePostInfo> b;
    private boolean c;

    @Nullable
    private com.yy.hiyo.bbs.base.l d;

    @NotNull
    private final com.yy.hiyo.bbs.base.p f;

    @Nullable
    private View g;
    private boolean h;

    @Nullable
    private String i;
    private long j;
    private long k;

    @NotNull
    private final kotlin.j l;

    @NotNull
    private final kotlin.j m;

    @NotNull
    private final kotlin.j n;

    @NotNull
    private final kotlin.j o;

    @NotNull
    private final com.yy.base.event.kvo.helper.a p;
    private boolean q;
    private boolean r;
    private boolean s;

    /* JADX INFO: renamed from: com.yy.hiyo.bbs.home.ui.DiscoveryFollowPage$1, reason: invalid class name */
    final class AnonymousClass1 extends Lambda implements Function1<com.yy.hiyo.voice.base.voiceprogressbar.b, Unit> {
        final /* synthetic */ DiscoveryFollowPage this$0;

        AnonymousClass1(DiscoveryFollowPage r1) {
            this.this$0 = r1;
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.yy.hiyo.voice.base.voiceprogressbar.b r1) {
            invoke2(r1);
            return Unit.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull com.yy.hiyo.voice.base.voiceprogressbar.b r2) {
            Intrinsics.checkNotNullParameter(r2, "$this$observeService");
            DiscoveryFollowPage.hc(this.this$0);
            throw null;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.bbs.home.ui.DiscoveryFollowPage$5, reason: invalid class name */
    final class AnonymousClass5 extends Lambda implements Function1<com.yy.hiyo.bbs.base.service.f, Unit> {
        final /* synthetic */ DiscoveryFollowPage this$0;

        AnonymousClass5(DiscoveryFollowPage r1) {
            this.this$0 = r1;
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.yy.hiyo.bbs.base.service.f r1) {
            invoke2(r1);
            return Unit.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull com.yy.hiyo.bbs.base.service.f r2) {
            Intrinsics.checkNotNullParameter(r2, "$this$observeService");
            DiscoveryFollowPage.gc(this.this$0).d(r2.M());
        }
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.base.l Ac(DiscoveryFollowPage r0) {
        return r0.d;
    }

    public static final /* synthetic */ long Bc(DiscoveryFollowPage r2) {
        return r2.j;
    }

    public static final /* synthetic */ String Cc(DiscoveryFollowPage r0) {
        return r0.i;
    }

    public static final /* synthetic */ void Ec(DiscoveryFollowPage r0) {
        r0.Vc();
    }

    public static final /* synthetic */ void Fc(DiscoveryFollowPage r0) {
        r0.Yc();
    }

    public static final /* synthetic */ boolean Ic(DiscoveryFollowPage r0) {
        return r0.c;
    }

    public static final /* synthetic */ void Jc(DiscoveryFollowPage r0, boolean r1, boolean r2) {
        r0.cd(r1, r2);
    }

    public static final /* synthetic */ void Kc(DiscoveryFollowPage r0, boolean r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void Mc(DiscoveryFollowPage r0, boolean r1) {
        r0.r = r1;
    }

    public static final /* synthetic */ void Nc(DiscoveryFollowPage r0, boolean r1) {
        r0.s = r1;
    }

    public static final /* synthetic */ void Oc(DiscoveryFollowPage r0, long r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void Sc(DiscoveryFollowPage r0, long r1) {
        r0.j = r1;
    }

    public static final /* synthetic */ void Tc(DiscoveryFollowPage r0, String r1) {
        r0.i = r1;
    }

    public static final /* synthetic */ void Uc(DiscoveryFollowPage r0) {
        r0.hd();
    }

    private final void Vc() {
    }

    private final void Yc() {
        throw null;
    }

    private final void ad(final boolean r2, final boolean r3) {
        ed(r2, new DiscoveryFollowPage$initData$1(r2, this, r3));
    }

    static /* synthetic */ void bd(DiscoveryFollowPage r1, boolean r2, boolean r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r2 = false;
    L6:
        if ((r4 & 2) == 0) goto L8;
        r3 = false;
    L8:
        r1.ad(r2, r3);
    }

    private final void cd(boolean r1, boolean r2) {
        if (r1 == false) goto L5;
        return;
    L5:
        throw null;
    }

    private final void dd() {
        com.yy.hiyo.proto.r.o().B(null);
    }

    private final void ed(boolean r1, final Function1<? super Boolean, Unit> r2) {
        if (r1 == true) goto L9;
        if (this.r == true) goto L10;
        com.yy.weight.extensions.k.w(this, new DiscoveryFollowPage$requestFollowNotice$3(this, r2));
        return;
    L10:
        return;
    L9:
        throw null;
    }

    public static final /* synthetic */ com.yy.base.event.kvo.helper.a gc(DiscoveryFollowPage r0) {
        return r0.p;
    }

    private static final RecyclerView gd(ViewGroup r4) {
        if ((r4 instanceof RecyclerView) == true) goto L5;
        int r0 = 0;
        int r1 = r4.getChildCount();
    L7:
        if (r0 >= r1) goto L14;
        View r2 = r4.getChildAt(r0);
        Intrinsics.checkNotNullExpressionValue(r2, "getChildAt(index)");
        if ((r2 instanceof ViewGroup) == false) goto L13;
        RecyclerView r3 = gd((ViewGroup) r2);
        if (r3 == null) goto L13;
        return r3;
    L13:
        r0 = r0 + 1;
        goto L7
    L14:
        return null;
    L5:
        return (RecyclerView) r4;
    }

    private final FollowTabDiscoverPeoplePage getDiscoverPage() {
        return (FollowTabDiscoverPeoplePage) this.o.getValue();
    }

    private final com.yy.hiyo.bbs.home.mapper.a getDiscoverUserListMapper() {
        return (com.yy.hiyo.bbs.home.mapper.a) this.n.getValue();
    }

    private final com.yy.hiyo.bbs.home.mapper.b getDiscoverUserMapper() {
        return (com.yy.hiyo.bbs.home.mapper.b) this.m.getValue();
    }

    private final Runnable getHideFollowGuideRunnable() {
        return (Runnable) this.l.getValue();
    }

    public static final /* synthetic */ q0 hc(DiscoveryFollowPage r0) {
        r0.getClass();
        return null;
    }

    private final void hd() {
    }

    private final void id() {
        com.yy.hiyo.proto.r.o().S(null);
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.home.mapper.a jc(DiscoveryFollowPage r0) {
        return r0.getDiscoverUserListMapper();
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.home.mapper.b lc(DiscoveryFollowPage r0) {
        return r0.getDiscoverUserMapper();
    }

    public static final /* synthetic */ View mc(DiscoveryFollowPage r0) {
        return r0.g;
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.home.header.c pc(DiscoveryFollowPage r0) {
        r0.getClass();
        return null;
    }

    public static final /* synthetic */ CopyOnWriteArrayList qc(DiscoveryFollowPage r0) {
        return r0.b;
    }

    public static final /* synthetic */ long uc(DiscoveryFollowPage r2) {
        return r2.k;
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.base.p wc(DiscoveryFollowPage r0) {
        return r0.f;
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.home.page.a xc(DiscoveryFollowPage r0) {
        return r0.a;
    }

    @Override // com.yy.hiyo.bbs.base.view.a, com.yy.hiyo.bbs.base.callback.q
    public void C() {
        super.C();
        this.a = new com.yy.hiyo.bbs.home.page.a();
        com.yy.hiyo.bbs.base.l r0 = this.d;
        if (r0 == null) goto L5;
        r0.showLoading();
    L5:
        bd(this, false, false, 3, null);
    }

    @Override // com.yy.hiyo.bbs.base.view.a, com.yy.hiyo.bbs.base.callback.q
    public void T() {
        super.T();
        this.a = new com.yy.hiyo.bbs.home.page.a();
        com.yy.hiyo.bbs.base.l r0 = this.d;
        if (r0 == null) goto L5;
        r0.showLoading();
    L5:
        bd(this, false, false, 3, null);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(@NotNull Canvas r2) {
        Intrinsics.checkNotNullParameter(r2, "canvas");
        super.dispatchDraw(r2);
        PageSpeedMonitor.a.c("friend_follow");
    }

    @Override // com.yy.hiyo.bbs.base.view.a, com.yy.hiyo.bbs.base.m
    @Nullable
    public a1 getCurrTopic() {
        return null;
    }

    @Override // com.yy.hiyo.bbs.base.view.a, com.yy.hiyo.bbs.base.m
    @NotNull
    public View getView() {
        return this;
    }

    @Override // com.yy.hiyo.bbs.base.view.a, com.yy.architecture.a, com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.bbs.base.view.a, com.yy.hiyo.bbs.base.callback.q
    public void h() {
        long r0 = System.currentTimeMillis();
        this.k = r0;
        com.yy.hiyo.bbs.base.a.a.g(8, r0);
        super.h();
        bd(this, false, true, 1, null);
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void hide() {
        v.r().e(com.yy.appbase.a.C0726a.p, Boolean.FALSE);
        this.c = false;
        com.yy.hiyo.bbs.base.l r0 = this.d;
        if (r0 == null) goto L5;
        r0.A();
    L5:
        Vc();
    }

    @Override // com.yy.hiyo.bbs.base.view.a, com.yy.hiyo.bbs.base.callback.q
    public void i() {
        super.i();
        long r0 = System.currentTimeMillis();
        this.j = r0;
        com.yy.hiyo.bbs.base.a.a.i(8, r0);
        this.a = new com.yy.hiyo.bbs.home.page.a();
        if (this.s == true) goto L5;
        this.b.clear();
        bd(this, false, false, 3, null);
    L5:
        z.i().l(y.a(com.yy.hiyo.home.base.a.a.b()));
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void init() {
    }

    @Override // com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.framework.core.t
    public void notify(@Nullable y r2) {
        super.notify(r2);
        if (r2 != null) goto L5;
        return;
    L5:
        if (r2.a == com.yy.framework.core.e.r) goto L8;
        return;
    L8:
        throw null;
    }

    @Override // com.yy.architecture.a, com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        dd();
        z.i().p(com.yy.framework.core.e.r, this);
    }

    @Override // com.yy.architecture.a, com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        id();
        com.yy.base.taskexecutor.u.Z(getHideFollowGuideRunnable());
        z.i().t(com.yy.framework.core.e.r, this);
        this.p.a();
        com.yy.hiyo.bbs.base.l r0 = this.d;
        if (r0 == null) goto L5;
        r0.Q(null);
    L5:
        com.yy.hiyo.bbs.base.l r1 = this.d;
        if (r1 == null) goto L9;
        r1.R();
        return;
    }

    @KvoMethodAnnotation(name = "hasFollowAction", sourceClass = DiscoverPeopleModuleData.class, thread = 1)
    public final void onFollowActionUpdate(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        Object r3 = r2.n(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(r3, "eventIntent.caseNewValue(false)");
        this.q = ((Boolean) r3).booleanValue();
    }

    @KvoMethodAnnotation(name = "followNum", sourceClass = RelationNumInfo.class, thread = 1)
    public final void onFollowNumUpdate(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, "event");
        Long r6 = (Long) r5.o();
        if (r6 != null) goto L5;
        return;
    L5:
        long r0 = r6.longValue();
        if (r0 >= 0) goto L8;
        return;
    L8:
        if (r0 <= 0) goto L10;
        boolean r7 = true;
    L11:
        this.r = r7;
        return;
    L10:
        r7 = false;
        goto L11
    }

    @Override // com.yy.hiyo.bbs.base.view.a
    public void publishPost(@Nullable Object r2) {
        if ((r2 instanceof h1) == false) goto L6;
        ((h1) r2).c();
        return;
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void scrollTopRefresh(@Nullable final kotlin.jvm.functions.n<? super Boolean, ? super Boolean, ? super Boolean, Unit> r4, boolean r5) {
        com.yy.hiyo.bbs.base.l r0 = this.d;
        if (r0 == null) goto L6;
        ViewGroup r1 = r0.a();
        if (r1 == null) goto L6;
    L7:
        RecyclerView r2 = gd(r1);
        if (r2 == null) goto L23;
        if (r5 == false) goto L12;
        Function1<Boolean, Unit> r6 = new DiscoveryFollowPage$scrollTopRefresh$1$1(r4);
    L11:
        ViewExtensionsKt.n(r2, r6);
        return;
    L12:
        RecyclerView.m r7 = r2.getLayoutManager();
        if ((r7 instanceof LinearLayoutManager) == false) goto L18;
        if (((LinearLayoutManager) r7).findFirstVisibleItemPosition() < 2) goto L25;
        r6 = new DiscoveryFollowPage$scrollTopRefresh$1$2(r4);
        goto L11
    L25:
        return;
    L18:
        if ((r7 instanceof GridLayoutManager) == true) goto L20;
        r6 = new DiscoveryFollowPage$scrollTopRefresh$1$4(r4);
        goto L11
    L20:
        if (((GridLayoutManager) r7).findFirstVisibleItemPosition() < 2) goto L26;
        r6 = new DiscoveryFollowPage$scrollTopRefresh$1$3(r4);
        goto L11
    L26:
        return;
    L23:
        return;
    L6:
        r1 = this;
        goto L7
    }

    @Override // com.yy.hiyo.bbs.base.view.a
    public void setRefreshEnable(boolean r1) {
        throw null;
    }

    @Override // com.yy.hiyo.bbs.base.view.a
    public void setUpdateText(@Nullable String r1) {
        this.i = r1;
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void show() {
        this.c = true;
        com.yy.hiyo.bbs.base.l r0 = this.d;
        if (r0 == null) goto L6;
        r0.I();
    L6:
        throw null;
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void shown() {
        v.r().e(com.yy.appbase.a.C0726a.p, Boolean.TRUE);
    }
}
