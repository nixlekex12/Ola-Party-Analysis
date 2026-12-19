package com.yy.hiyo.bbs.home.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.data.BBSBlockBean;
import com.yy.appbase.extensions.ViewExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.utils.d1;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.apm.pagespeed.PageSpeedMonitor;
import com.yy.hiyo.bbs.base.PublishPostGuideView;
import com.yy.hiyo.bbs.base.bean.a1;
import com.yy.hiyo.bbs.base.bean.discoverpeople.DiscoverPeopleModuleData;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.databinding.e1;
import com.yy.hiyo.bbs.databinding.p1;
import com.yy.hiyo.bbs.h1;
import com.yy.hiyo.bbs.home.header.NewFollowHeader;
import com.yy.hiyo.relation.base.RelationNumInfo;
import com.yy.weight.YYPlaceHolderView;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.srv.follow.FollowNotify;
import net.ihago.room.srv.follow.Uri;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class NewDiscoveryFollowPage extends com.yy.hiyo.bbs.base.view.a {
    private final int a;

    @Nullable
    private e1 b;

    @NotNull
    private com.yy.hiyo.bbs.home.page.a c;

    @NotNull
    private final CopyOnWriteArrayList<BasePostInfo> d;
    private boolean f;

    @Nullable
    private com.yy.hiyo.bbs.base.l g;

    @NotNull
    private final com.yy.hiyo.bbs.base.p h;
    private boolean i;

    @Nullable
    private String j;

    @Nullable
    private NewFollowHeader k;

    @Nullable
    private PublishPostGuideView l;
    private long m;
    private long n;

    @NotNull
    private final kotlin.j o;

    @NotNull
    private final kotlin.j p;

    @NotNull
    private final com.yy.base.event.kvo.helper.a q;
    private boolean r;
    private boolean s;
    private boolean t;

    @NotNull
    private final a u;

    public static final class a implements com.yy.hiyo.proto.callback.f<FollowNotify> {
        final /* synthetic */ NewDiscoveryFollowPage a;

        a(NewDiscoveryFollowPage r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(NewDiscoveryFollowPage r0, View r1) {
            c(r0, r1);
        }

        private static final void c(NewDiscoveryFollowPage r2, View r3) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            YYFrameLayout r4 = null;
            com.yy.hiyo.bbs.base.m.a.c(r2, null, false, 2, null);
            e1 r5 = NewDiscoveryFollowPage.Ac(r2);
            if (r5 == null) goto L7;
            p1 r6 = r5.d;
            if (r6 == null) goto L7;
            r4 = r6.b();
        L7:
            if (r4 == null) goto L11;
            r4.setVisibility(8);
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void b(@NotNull FollowNotify r3) {
            Intrinsics.checkNotNullParameter(r3, "notify");
            Uri r4 = r3.uri;
            if (r4 == Uri.UriFollowNewPostNotify) goto L9;
            if (r4 == Uri.UriFollowNewTagPostNotify) goto L9;
            if (r4 == Uri.UriChannelOnPlayNotify) goto L9;
            return;
        L9:
            if (NewDiscoveryFollowPage.Uc(this.a) == false) goto L28;
            e1 r5 = NewDiscoveryFollowPage.Ac(this.a);
            if (r5 == null) goto L15;
            p1 r6 = r5.d;
            if (r6 == null) goto L15;
            YYFrameLayout r7 = r6.b();
        L16:
            if (r7 == null) goto L19;
            r7.setVisibility(0);
        L19:
            e1 r8 = NewDiscoveryFollowPage.Ac(this.a);
            if (r8 == null) goto L29;
            p1 r9 = r8.d;
            if (r9 == null) goto L30;
            YYFrameLayout r10 = r9.b();
            if (r10 == null) goto L31;
            final NewDiscoveryFollowPage r0 = this.a;
            r10.setOnClickListener(new q(r0));
            return;
        L31:
            return;
        L30:
            return;
        L29:
            return;
        L15:
            r7 = null;
            goto L16
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.room.srv.follow";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            b((FollowNotify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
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
            r4.d(com.yy.hiyo.relation.base.a.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    @SourceDebugExtension
    public static final class c<T> implements com.yy.base.callback.a {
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

        public c(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(com.yy.hiyo.voice.base.voiceprogressbar.b.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    @SourceDebugExtension
    public static final class d<T> implements com.yy.base.callback.a {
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

        public d(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(com.yy.hiyo.bbs.base.service.f.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    public NewDiscoveryFollowPage(@NotNull Context r8, int r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        super(r8);
        this.a = r9;
        Context r10 = getContext();
        Intrinsics.checkNotNullExpressionValue(r10, "context");
        LayoutInflater r1 = LayoutInflater.from(r10);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        e1 r11 = e1.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        this.b = r11;
        this.c = new com.yy.hiyo.bbs.home.page.a();
        this.d = new CopyOnWriteArrayList();
        com.yy.hiyo.bbs.base.l r2 = null;
        YYPlaceHolderView r3 = null;
        com.yy.hiyo.bbs.base.p r12 = new com.yy.hiyo.bbs.base.p(false, 1, null);
        this.h = r12;
        LazyThreadSafetyMode r4 = LazyThreadSafetyMode.SYNCHRONIZED;
        this.o = kotlin.k.a(r4, NewDiscoveryFollowPage$discoverUserMapper$2.INSTANCE);
        this.p = kotlin.k.a(r4, new NewDiscoveryFollowPage$discoverUserListMapper$2(this));
        this.q = new com.yy.base.event.kvo.helper.a(this);
        PageSpeedMonitor r5 = PageSpeedMonitor.a;
        r5.b("friend_follow");
        e1 r6 = this.b;
        if (r6 == null) goto L12;
        YYLinearLayout r7 = r6.b;
        if (r7 == null) goto L12;
        r7.setOnClickListener(new k());
    L12:
        ServiceManagerProxy.b(new c(new AnonymousClass2(this)));
        com.yy.hiyo.bbs.base.service.g r13 = (com.yy.hiyo.bbs.base.service.g) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.g.class);
        if (r13 == null) goto L18;
        e1 r14 = this.b;
        if (r14 == null) goto L17;
        r3 = r14.c;
    L17:
        Intrinsics.e(r3);
        r2 = r13.hF(r3, 9, 8, false);
    L18:
        this.g = r2;
        if (r2 == null) goto L21;
        r2.J(this.a);
    L21:
        com.yy.hiyo.bbs.base.l r15 = this.g;
        if (r15 == null) goto L24;
        r15.Q(this);
    L24:
        com.yy.hiyo.bbs.base.l r16 = this.g;
        if (r16 == null) goto L27;
        r16.showLoading();
    L27:
        com.yy.hiyo.bbs.base.l r17 = this.g;
        if (r17 == null) goto L30;
        r17.N(false);
    L30:
        com.yy.hiyo.bbs.base.l r18 = this.g;
        if (r18 == null) goto L33;
        r18.H(false);
    L33:
        this.c = new com.yy.hiyo.bbs.home.page.a();
        this.t = true;
        pd();
        r12.b(this);
        r5.a("friend_follow");
        e1 r19 = this.b;
        if (r19 == null) goto L38;
        SmartRefreshLayout r20 = r19.f;
        if (r20 == null) goto L38;
        r20.T(new l(this));
    L38:
        e1 r21 = this.b;
        if (r21 == null) goto L43;
        SmartRefreshLayout r22 = r21.f;
        if (r22 == null) goto L43;
        r22.R(new m(this));
    L43:
        ServiceManagerProxy.b(new d(new AnonymousClass5(this)));
        this.u = new a(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r10, e);
        LayoutInflater r23 = LayoutInflater.from(r10);
        Intrinsics.checkNotNullExpressionValue(r23, "from(context)");
        r11 = e1.c(r23, this, true);
        goto L7
    }

    public static final /* synthetic */ e1 Ac(NewDiscoveryFollowPage r0) {
        return r0.b;
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.home.mapper.a Bc(NewDiscoveryFollowPage r0) {
        return r0.getDiscoverUserListMapper();
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.home.mapper.b Cc(NewDiscoveryFollowPage r0) {
        return r0.getDiscoverUserMapper();
    }

    public static final /* synthetic */ CopyOnWriteArrayList Ec(NewDiscoveryFollowPage r0) {
        return r0.d;
    }

    public static final /* synthetic */ boolean Fc(NewDiscoveryFollowPage r0) {
        return r0.s;
    }

    public static final /* synthetic */ long Ic(NewDiscoveryFollowPage r2) {
        return r2.n;
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.base.p Jc(NewDiscoveryFollowPage r0) {
        return r0.h;
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.home.page.a Kc(NewDiscoveryFollowPage r0) {
        return r0.c;
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.base.l Mc(NewDiscoveryFollowPage r0) {
        return r0.g;
    }

    public static final /* synthetic */ long Nc(NewDiscoveryFollowPage r2) {
        return r2.m;
    }

    public static final /* synthetic */ PublishPostGuideView Oc(NewDiscoveryFollowPage r0) {
        return r0.l;
    }

    public static final /* synthetic */ String Sc(NewDiscoveryFollowPage r0) {
        return r0.j;
    }

    public static final /* synthetic */ void Tc(NewDiscoveryFollowPage r0) {
        r0.hd();
    }

    public static final /* synthetic */ boolean Uc(NewDiscoveryFollowPage r0) {
        return r0.f;
    }

    public static final /* synthetic */ void Vc(NewDiscoveryFollowPage r0, Function1 r1) {
        r0.kd(r1);
    }

    public static final /* synthetic */ void Yc(NewDiscoveryFollowPage r0, boolean r1) {
        r0.s = r1;
    }

    public static final /* synthetic */ void ad(NewDiscoveryFollowPage r0, boolean r1) {
        r0.t = r1;
    }

    public static final /* synthetic */ void bd(NewDiscoveryFollowPage r0, long r1) {
        r0.n = r1;
    }

    public static final /* synthetic */ void cd(NewDiscoveryFollowPage r0, long r1) {
        r0.m = r1;
    }

    public static final /* synthetic */ void dd(NewDiscoveryFollowPage r0, String r1) {
        r0.j = r1;
    }

    private final void ed(boolean r4, final boolean r5) {
        com.yy.hiyo.bbs.home.model.b.a.a(r4, this.c, new NewDiscoveryFollowPage$initData$1(r5, this));
    }

    public static /* synthetic */ void gc(NewDiscoveryFollowPage r0, com.scwang.smartrefresh.layout.api.i r1) {
        wc(r0, r1);
    }

    static /* synthetic */ void gd(NewDiscoveryFollowPage r1, boolean r2, boolean r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r2 = false;
    L6:
        if ((r4 & 2) == 0) goto L8;
        r3 = false;
    L8:
        r1.ed(r2, r3);
    }

    private final com.yy.hiyo.bbs.home.mapper.a getDiscoverUserListMapper() {
        return (com.yy.hiyo.bbs.home.mapper.a) this.p.getValue();
    }

    private final com.yy.hiyo.bbs.home.mapper.b getDiscoverUserMapper() {
        return (com.yy.hiyo.bbs.home.mapper.b) this.o.getValue();
    }

    public static /* synthetic */ void hc(View r0) {
        qc(r0);
    }

    private final void hd() {
        post(new n(this));
    }

    private static final void id(NewDiscoveryFollowPage r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        com.yy.hiyo.bbs.base.l r0 = r4.g;
        PublishPostGuideView r2 = null;
        if (r0 == null) goto L5;
        View r1 = r0.y(0);
    L7:
        if ((r1 instanceof YYLinearLayout) == false) goto L9;
        YYLinearLayout r3 = (YYLinearLayout) r1;
    L11:
        if (r4.k != null) goto L19;
        if (r3 == null) goto L19;
        View r5 = r3.getChildAt(0);
        if ((r5 instanceof NewFollowHeader) == false) goto L16;
        NewFollowHeader r6 = (NewFollowHeader) r5;
    L17:
        r4.k = r6;
        goto L19
    L16:
        r6 = null;
    L19:
        if (r4.l != null) goto L26;
        if (r3 == null) goto L27;
        View r7 = r3.getChildAt(1);
        if ((r7 instanceof PublishPostGuideView) == false) goto L24;
        r2 = (PublishPostGuideView) r7;
    L24:
        r4.l = r2;
        return;
    L27:
        return;
    L26:
        return;
    L9:
        r3 = null;
        goto L11
    L5:
        r1 = null;
        goto L7
    }

    public static /* synthetic */ void jc(NewDiscoveryFollowPage r0) {
        id(r0);
    }

    private final void kd(final Function1<? super ArrayList<BBSBlockBean>, Unit> r4) {
        com.yy.appbase.service.o r0 = (com.yy.appbase.service.o) ServiceManagerProxy.getService(com.yy.appbase.service.o.class);
        if (r0 == null) goto L5;
        com.yy.appbase.data.j r1 = r0.Pk(BBSBlockBean.class);
    L6:
        if (r1 == null) goto L8;
        r1.F(new p(r4));
        return;
    L8:
        r4.invoke(null);
        return;
    L5:
        r1 = null;
        goto L6
    }

    public static /* synthetic */ void lc(NewDiscoveryFollowPage r0, com.scwang.smartrefresh.layout.api.i r1) {
        uc(r0, r1);
    }

    public static /* synthetic */ void mc(NewDiscoveryFollowPage r0) {
        sd(r0);
    }

    private static final void od(Function1 r1, ArrayList r2) {
        Intrinsics.checkNotNullParameter(r1, "$callback");
        r1.invoke(r2);
    }

    public static /* synthetic */ void pc(Function1 r0, ArrayList r1) {
        od(r0, r1);
    }

    private final void pd() {
        ServiceManagerProxy.b(new b(new NewDiscoveryFollowPage$requestFollowNum$1(this)));
    }

    private static final void qc(View r1) {
        Intrinsics.checkNotNullExpressionValue(r1, "it");
        com.yy.weight.extensions.k.E(r1);
    }

    private static final RecyclerView qd(ViewGroup r4) {
        if ((r4 instanceof RecyclerView) == true) goto L5;
        int r0 = 0;
        int r1 = r4.getChildCount();
    L7:
        if (r0 >= r1) goto L14;
        View r2 = r4.getChildAt(r0);
        Intrinsics.checkNotNullExpressionValue(r2, "getChildAt(index)");
        if ((r2 instanceof ViewGroup) == false) goto L13;
        RecyclerView r3 = qd((ViewGroup) r2);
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

    private final void rd() {
        if (d1.g("key_d_follow_guide", false) == true) goto L6;
        d1.u("key_d_follow_guide", true);
        com.yy.base.taskexecutor.u.X(new o(this), 5000);
        return;
    }

    private static final void sd(NewDiscoveryFollowPage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        e1 r2 = r1.b;
        if (r2 == null) goto L8;
        YYLinearLayout r3 = r2.b;
        if (r3 == null) goto L9;
        com.yy.weight.extensions.k.E(r3);
        return;
    L9:
        return;
    }

    private static final void uc(NewDiscoveryFollowPage r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.i();
        NewFollowHeader r3 = r1.k;
        if (r3 == null) goto L6;
        r3.r();
        return;
    }

    private static final void wc(NewDiscoveryFollowPage r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.h();
    }

    public static final /* synthetic */ com.yy.base.event.kvo.helper.a xc(NewDiscoveryFollowPage r0) {
        return r0.q;
    }

    @Override // com.yy.hiyo.bbs.base.view.a, com.yy.hiyo.bbs.base.callback.q
    public void C() {
        super.C();
        this.c = new com.yy.hiyo.bbs.home.page.a();
        com.yy.hiyo.bbs.base.l r0 = this.g;
        if (r0 == null) goto L5;
        r0.showLoading();
    L5:
        gd(this, false, false, 3, null);
    }

    @Override // com.yy.hiyo.bbs.base.view.a, com.yy.hiyo.bbs.base.callback.q
    public void T() {
        super.T();
        this.c = new com.yy.hiyo.bbs.home.page.a();
        com.yy.hiyo.bbs.base.l r0 = this.g;
        if (r0 == null) goto L5;
        r0.showLoading();
    L5:
        gd(this, false, false, 3, null);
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

    public final int getFromSource() {
        return this.a;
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
        this.n = r0;
        com.yy.hiyo.bbs.base.a.a.g(8, r0);
        super.h();
        gd(this, false, true, 1, null);
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void hide() {
        v.r().e(com.yy.appbase.a.C0726a.p, Boolean.FALSE);
        this.f = false;
        com.yy.hiyo.bbs.base.l r0 = this.g;
        if (r0 == null) goto L5;
        r0.A();
    L5:
        PublishPostGuideView r1 = this.l;
        if (r1 == null) goto L9;
        com.yy.weight.extensions.k.E(r1);
        return;
    }

    @Override // com.yy.hiyo.bbs.base.view.a, com.yy.hiyo.bbs.base.callback.q
    public void i() {
        super.i();
        long r0 = System.currentTimeMillis();
        this.m = r0;
        com.yy.hiyo.bbs.base.a.a.i(8, r0);
        this.c = new com.yy.hiyo.bbs.home.page.a();
        if (this.t == true) goto L5;
        this.d.clear();
        gd(this, false, false, 3, null);
    L5:
        z.i().l(y.a(com.yy.hiyo.home.base.a.a.b()));
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void init() {
    }

    @Override // com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.framework.core.t
    public void notify(@Nullable y r3) {
        super.notify(r3);
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.a != com.yy.framework.core.e.r) goto L26;
        e1 r4 = this.b;
        YYPlaceHolderView r0 = null;
        if (r4 == null) goto L11;
        YYPlaceHolderView r5 = r4.c;
        if (r5 == null) goto L11;
        ViewGroup.LayoutParams r6 = r5.getLayoutParams();
    L12:
        if (r6 == null) goto L15;
        r6.height = -1;
    L15:
        e1 r1 = this.b;
        if (r1 == null) goto L18;
        r0 = r1.c;
    L18:
        if (r0 == null) goto L21;
        r0.setLayoutParams(r6);
    L21:
        com.yy.hiyo.bbs.base.l r7 = this.g;
        if (r7 == null) goto L27;
        r7.K();
        return;
    L27:
        return;
    L11:
        r6 = null;
        goto L12
    }

    @Override // com.yy.architecture.a, com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.yy.hiyo.proto.r.o().B(this.u);
        z.i().p(com.yy.framework.core.e.r, this);
    }

    @Override // com.yy.architecture.a, com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.yy.hiyo.proto.r.o().S(this.u);
        z.i().t(com.yy.framework.core.e.r, this);
        this.q.a();
        com.yy.hiyo.bbs.base.l r0 = this.g;
        if (r0 == null) goto L5;
        r0.Q(null);
    L5:
        com.yy.hiyo.bbs.base.l r1 = this.g;
        if (r1 == null) goto L9;
        r1.R();
        return;
    }

    @KvoMethodAnnotation(name = "hasFollowAction", sourceClass = DiscoverPeopleModuleData.class, thread = 1)
    public final void onFollowActionUpdate(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        Object r3 = r2.n(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(r3, "eventIntent.caseNewValue(false)");
        this.r = ((Boolean) r3).booleanValue();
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
        this.s = r7;
        return;
    L10:
        r7 = false;
        goto L11
    }

    @Override // com.yy.hiyo.bbs.base.view.a
    public void publishPost(@Nullable Object r3) {
        if ((r3 instanceof h1) == true) goto L5;
        return;
    L5:
        if (((h1) r3).c() != 2) goto L15;
        PublishPostGuideView r0 = this.l;
        if (r0 == null) goto L9;
        com.yy.weight.extensions.k.E(r0);
    L9:
        PublishPostGuideView r1 = this.l;
        if (r1 == null) goto L12;
        r1.D3(r3, 8);
    L12:
        com.yy.yylite.commonbase.hiido.a r4 = com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "share_panel_show").p("share_source", "9");
        Intrinsics.checkNotNullExpressionValue(r4, "obtain().eventId(\"200368….put(\"share_source\", \"9\")");
        com.yy.appbase.extensions.e.b(r4);
        return;
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void scrollTopRefresh(@Nullable final kotlin.jvm.functions.n<? super Boolean, ? super Boolean, ? super Boolean, Unit> r4, boolean r5) {
        com.yy.hiyo.bbs.base.l r0 = this.g;
        if (r0 == null) goto L6;
        ViewGroup r1 = r0.a();
        if (r1 == null) goto L6;
    L7:
        RecyclerView r2 = qd(r1);
        if (r2 == null) goto L23;
        if (r5 == false) goto L12;
        Function1<Boolean, Unit> r6 = new NewDiscoveryFollowPage$scrollTopRefresh$1$1(r4);
    L11:
        ViewExtensionsKt.n(r2, r6);
        return;
    L12:
        RecyclerView.m r7 = r2.getLayoutManager();
        if ((r7 instanceof LinearLayoutManager) == false) goto L18;
        if (((LinearLayoutManager) r7).findFirstVisibleItemPosition() < 2) goto L25;
        r6 = new NewDiscoveryFollowPage$scrollTopRefresh$1$2(r4);
        goto L11
    L25:
        return;
    L18:
        if ((r7 instanceof GridLayoutManager) == true) goto L20;
        r6 = new NewDiscoveryFollowPage$scrollTopRefresh$1$4(r4);
        goto L11
    L20:
        if (((GridLayoutManager) r7).findFirstVisibleItemPosition() < 2) goto L26;
        r6 = new NewDiscoveryFollowPage$scrollTopRefresh$1$3(r4);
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
    public void setRefreshEnable(boolean r2) {
        e1 r0 = this.b;
        if (r0 == null) goto L5;
        SmartRefreshLayout r1 = r0.f;
    L6:
        if (r1 == null) goto L10;
        r1.L(r2);
        return;
    L10:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.bbs.base.view.a
    public void setUpdateText(@Nullable String r1) {
        this.j = r1;
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void show() {
        this.f = true;
        com.yy.hiyo.bbs.base.l r0 = this.g;
        if (r0 == null) goto L6;
        r0.I();
    L6:
        if (this.i == false) goto L9;
        rd();
    L9:
        if (this.r == false) goto L15;
        gd(this, false, false, 3, null);
        com.yy.hiyo.bbs.base.service.f r1 = (com.yy.hiyo.bbs.base.service.f) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.f.class);
        if (r1 == null) goto L15;
        DiscoverPeopleModuleData r2 = r1.M();
        if (r2 == null) goto L15;
        r2.setValue("hasFollowAction", Boolean.FALSE);
    L15:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "follow_page_show").p("list_source", "2"));
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void shown() {
        v.r().e(com.yy.appbase.a.C0726a.p, Boolean.TRUE);
    }
}
