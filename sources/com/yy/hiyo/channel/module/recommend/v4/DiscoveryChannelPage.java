package com.yy.hiyo.channel.module.recommend.v4;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.utils.d1;
import com.yy.hiyo.channel.base.bean.DiscoveryChannelParams;
import com.yy.hiyo.channel.module.recommend.channelhiido.RoomTrack;
import common.Page;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.api.relationchainrrec.ERecommendType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class DiscoveryChannelPage extends CommonStatusLayout implements androidx.lifecycle.n {

    @NotNull
    private final DiscoveryChannelParams a;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.b b;

    @NotNull
    private final com.yy.hiyo.mvp.base.q c;
    private boolean d;

    @Nullable
    private List<com.yy.appbase.recommend.bean.c> f;

    @NotNull
    private final DiscoveryChannelPageVM g;

    @NotNull
    private final me.drakeet.multitype.f h;

    public static final class a implements com.yy.appbase.common.event.c {
        final /* synthetic */ DiscoveryChannelPage a;
        final /* synthetic */ com.yy.appbase.recommend.bean.j b;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v4.DiscoveryChannelPage$a$a, reason: collision with other inner class name */
        public static final class C1495a implements com.yy.appbase.common.event.b {
            final /* synthetic */ DiscoveryChannelPage a;
            final /* synthetic */ com.yy.appbase.recommend.bean.j b;

            C1495a(DiscoveryChannelPage r1, com.yy.appbase.recommend.bean.j r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.appbase.common.event.b
            public void ne(@NotNull com.yy.appbase.common.event.a r13, @Nullable Map<String, ? extends Object> r14) {
                Intrinsics.checkNotNullParameter(r13, "event");
                Integer r4 = null;
                if ((r13 instanceof com.yy.appbase.recommend.common.c) == false) goto L38;
                List r0 = DiscoveryChannelPage.Bc(this.a);
                if (r0 == null) goto L7;
                Integer r1 = Integer.valueOf(r0.indexOf(((com.yy.appbase.recommend.common.c) r13).a()));
            L8:
                boolean r5 = true;
                if (r14 != null) goto L11;
            L13:
                r5 = false;
            L14:
                com.yy.appbase.recommend.common.c r15 = (com.yy.appbase.recommend.common.c) r13;
                DiscoveryChannelPage.Fc(this.a).Xe(r15.a().getId(), r5, DiscoveryChannelPage.Ec(this.a).a());
                com.yy.appbase.recommend.bean.c r16 = r15.a();
                if ((r16 instanceof com.yy.appbase.recommend.bean.d) == false) goto L17;
                com.yy.appbase.recommend.bean.d r17 = (com.yy.appbase.recommend.bean.d) r16;
            L18:
                if (r17 == null) goto L20;
                r4 = Integer.valueOf(r17.b());
            L20:
                int r18 = ERecommendType.ERT_RELATION.getValue();
                if (r4 != null) goto L24;
            L26:
                int r19 = ERecommendType.ERT_HOT.getValue();
                if (r4 != null) goto L30;
            L32:
                String r11 = "0";
            L33:
                RoomTrack r6 = RoomTrack.INSTANCE;
                String r7 = r15.a().getId();
                String r8 = String.valueOf(DiscoveryChannelPage.Ec(this.a).a().getIndex());
                String r9 = String.valueOf(this.b.d());
                String r10 = String.valueOf(r1);
                if (r5 == false) goto L36;
                r6.channelImGroupJoinClick(r7, r8, r9, r10, r11);
                return;
            L36:
                r6.channelImGroupClick(r7, r8, r9, r10, r11);
                return;
            L30:
                if (r4.intValue() != r19) goto L32;
                r11 = "2";
                goto L33
            L24:
                if (r4.intValue() != r18) goto L26;
                r11 = "1";
                goto L33
            L17:
                r17 = null;
                goto L18
            L11:
                if (r14.containsKey("enter_channel_and_join") != true) goto L13;
            L7:
                r1 = null;
                goto L8
            L38:
                if ((r13 instanceof com.yy.appbase.recommend.common.d) == false) goto L66;
                List r110 = DiscoveryChannelPage.Bc(this.a);
                if (r110 == null) goto L42;
                Integer r111 = Integer.valueOf(r110.indexOf(((com.yy.appbase.recommend.common.d) r13).a()));
            L43:
                com.yy.appbase.recommend.common.d r112 = (com.yy.appbase.recommend.common.d) r13;
                com.yy.appbase.recommend.bean.c r2 = r112.a();
                if ((r2 instanceof com.yy.appbase.recommend.bean.d) == false) goto L46;
                com.yy.appbase.recommend.bean.d r3 = (com.yy.appbase.recommend.bean.d) r2;
            L47:
                if (r3 == null) goto L49;
                r4 = Integer.valueOf(r3.b());
            L49:
                int r12 = ERecommendType.ERT_RELATION.getValue();
                if (r4 != null) goto L53;
            L55:
                int r20 = ERecommendType.ERT_HOT.getValue();
                if (r4 != null) goto L59;
            L61:
                String r21 = "0";
            L62:
                RoomTrack.INSTANCE.channelImGroupItemShow(r112.a().getId(), String.valueOf(DiscoveryChannelParams.From.HOME_DISCOVER_GROUP.getIndex()), String.valueOf(this.b.d()), String.valueOf(r111), r21);
                return;
            L59:
                if (r4.intValue() != r20) goto L61;
                r21 = "2";
                goto L62
            L53:
                if (r4.intValue() != r12) goto L55;
                r21 = "1";
                goto L62
            L46:
                r3 = null;
                goto L47
            L42:
                r111 = null;
                goto L43
            }
        }

        a(DiscoveryChannelPage r1, com.yy.appbase.recommend.bean.j r2) {
            this.a = r1;
            this.b = r2;
        }

        @NotNull
        public C1495a a() {
            return new C1495a(this.a, this.b);
        }

        @Override // com.yy.appbase.common.event.c
        public /* bridge */ /* synthetic */ com.yy.appbase.common.event.b getEventHandler() {
            return a();
        }
    }

    public static abstract class b {

        public static final class a extends b {
            private final int a;

            public a(int r2) {
                super(null);
                this.a = r2;
            }

            public final int a() {
                return this.a;
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static abstract class c {

        public static final class a extends c {

            @NotNull
            private final List<com.yy.appbase.recommend.bean.c> a;

            @Nullable
            private final b b;

            @Nullable
            private final Page c;

            @Nullable
            private final Page d;

            /* JADX WARN: Multi-variable type inference failed */
            public a(@NotNull List<? extends com.yy.appbase.recommend.bean.c> r2, @Nullable b r3, @Nullable Page r4, @Nullable Page r5) {
                Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
                super(null);
                this.a = r2;
                this.b = r3;
                this.c = r4;
                this.d = r5;
            }

            public /* synthetic */ a(List r2, b r3, Page r4, Page r5, int r6, DefaultConstructorMarker r7) {
                if ((r6 & 2) == 0) goto L6;
                r3 = null;
            L6:
                if ((r6 & 4) == 0) goto L9;
                r4 = null;
            L9:
                if ((r6 & 8) == 0) goto L11;
                r5 = null;
            L11:
                this(r2, r3, r4, r5);
            }

            @Nullable
            public final Page a() {
                return this.d;
            }

            @NotNull
            public final List<com.yy.appbase.recommend.bean.c> b() {
                return this.a;
            }

            @Nullable
            public final Page c() {
                return this.c;
            }

            @Nullable
            public final b d() {
                return this.b;
            }
        }

        public static final class b extends c {

            @NotNull
            public static final b a = null;

            static {
                a = new b();
            }

            private b() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v4.DiscoveryChannelPage$c$c, reason: collision with other inner class name */
        public static final class C1496c extends c {

            @NotNull
            public static final C1496c a = null;

            static {
                a = new C1496c();
            }

            private C1496c() {
                super(null);
            }
        }

        private c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker r1) {
            this();
        }
    }

    public DiscoveryChannelPage(@NotNull com.yy.hiyo.mvp.base.h r11, @NotNull final com.yy.appbase.recommend.bean.j r12, @NotNull DiscoveryChannelParams r13) {
        Intrinsics.checkNotNullParameter(r11, "mvpContext");
        Intrinsics.checkNotNullParameter(r12, "mCurrentTab");
        Intrinsics.checkNotNullParameter(r13, RemoteMessageConst.MessageBody.PARAM);
        super(r11.getContext());
        this.a = r13;
        Context r14 = getContext();
        Intrinsics.checkNotNullExpressionValue(r14, "context");
        LayoutInflater r1 = LayoutInflater.from(r14);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.module.recommend.databinding.b r15 = com.yy.hiyo.channel.module.recommend.databinding.b.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r15, "bindingInflate(this, Cha…ChatPageBinding::inflate)");
        this.b = r15;
        com.yy.hiyo.mvp.base.q r0 = new com.yy.hiyo.mvp.base.q(this);
        this.c = r0;
        this.f = r12.b();
        androidx.lifecycle.h0 r2 = new androidx.lifecycle.h0();
        androidx.lifecycle.f0.a.C0067a r3 = androidx.lifecycle.f0.a.d;
        Activity r4 = com.yy.weight.extensions.k.n(this);
        Intrinsics.e(r4);
        Application r5 = r4.getApplication();
        Intrinsics.checkNotNullExpressionValue(r5, "getActivity()!!.application");
        DiscoveryChannelPageVM r6 = (DiscoveryChannelPageVM) new androidx.lifecycle.f0(r2, r3.b(r5)).a(DiscoveryChannelPageVM.class);
        this.g = r6;
        me.drakeet.multitype.f r7 = new me.drakeet.multitype.f();
        this.h = r7;
        r11.getLifecycle().a(new AnonymousClass1(this));
        r0.j(Lifecycle.State.INITIALIZED);
        setNoDataCallback(new r(this, r12));
        SmartRefreshLayout r16 = r15.b;
        if (r16 == null) goto L11;
        r16.L(true);
    L11:
        SmartRefreshLayout r17 = r15.b;
        if (r17 == null) goto L14;
        r17.T(new s(this, r12));
    L14:
        SmartRefreshLayout r18 = r15.b;
        if (r18 == null) goto L17;
        r18.R(new t(this, r12));
    L17:
        List<com.yy.appbase.recommend.bean.c> r19 = r12.b();
        if (r19 != null) goto L20;
    L23:
        boolean r8 = true;
    L24:
        if (r8 == false) goto L26;
        r6.cf(r12.d(), true);
    L31:
        r7.w(com.yy.appbase.recommend.bean.d.class, com.yy.hiyo.channel.base.viewholder.g.g.a(new a(this, r12)));
        YYRecyclerView r110 = r15.c;
        r110.setLayoutManager(new LinearLayoutManager(r110.getContext(), 1, false));
        r110.setAdapter(r7);
        setRequestCallback(new u(this, r12));
        r6.bf().j(this, new v(this));
        getLifecycle().a(new AnonymousClass9(this));
        return;
    L26:
        this.f = r19;
        r7.y(r19);
        r7.notifyDataSetChanged();
        if (r12.f() == null) goto L29;
        Page r111 = r12.f();
    L30:
        r6.ef(r111);
        goto L31
    L29:
        r111 = new Page(0L, Long.valueOf(r6.af()), Long.valueOf(r6.af()), 0L);
        goto L30
    L20:
        if (r19.isEmpty() == true) goto L23;
        r8 = false;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r14, e);
        LayoutInflater r112 = LayoutInflater.from(r14);
        Intrinsics.checkNotNullExpressionValue(r112, "from(context)");
        r15 = com.yy.hiyo.channel.module.recommend.databinding.b.b(r112, this);
        goto L7
    }

    public static final /* synthetic */ boolean Ac(DiscoveryChannelPage r0) {
        return r0.d;
    }

    public static final /* synthetic */ List Bc(DiscoveryChannelPage r0) {
        return r0.f;
    }

    public static final /* synthetic */ com.yy.hiyo.mvp.base.q Cc(DiscoveryChannelPage r0) {
        return r0.c;
    }

    public static final /* synthetic */ DiscoveryChannelParams Ec(DiscoveryChannelPage r0) {
        return r0.a;
    }

    public static final /* synthetic */ DiscoveryChannelPageVM Fc(DiscoveryChannelPage r0) {
        return r0.g;
    }

    public static /* synthetic */ void gc(DiscoveryChannelPage r0, com.yy.appbase.recommend.bean.j r1, int r2) {
        wc(r0, r1, r2);
    }

    public static /* synthetic */ void hc(DiscoveryChannelPage r0, com.yy.appbase.recommend.bean.j r1, com.scwang.smartrefresh.layout.api.i r2) {
        qc(r0, r1, r2);
    }

    public static /* synthetic */ void jc(DiscoveryChannelPage r0, c r1) {
        xc(r0, r1);
    }

    public static /* synthetic */ void lc(DiscoveryChannelPage r0, com.yy.appbase.recommend.bean.j r1, com.scwang.smartrefresh.layout.api.i r2) {
        uc(r0, r1, r2);
    }

    public static /* synthetic */ void mc(DiscoveryChannelPage r0, com.yy.appbase.recommend.bean.j r1) {
        pc(r0, r1);
    }

    private static final void pc(DiscoveryChannelPage r7, com.yy.appbase.recommend.bean.j r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        Intrinsics.checkNotNullParameter(r8, "$mCurrentTab");
        DiscoveryChannelPageVM.df(r7.g, r8.d(), false, 2, null);
    }

    private static final void qc(DiscoveryChannelPage r1, com.yy.appbase.recommend.bean.j r2, com.scwang.smartrefresh.layout.api.i r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$mCurrentTab");
        Intrinsics.checkNotNullParameter(r3, "it");
        r3.e(true);
        r1.g.cf(r2.d(), true);
    }

    private static final void uc(DiscoveryChannelPage r7, com.yy.appbase.recommend.bean.j r8, com.scwang.smartrefresh.layout.api.i r9) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        Intrinsics.checkNotNullParameter(r8, "$mCurrentTab");
        Intrinsics.checkNotNullParameter(r9, "it");
        DiscoveryChannelPageVM.df(r7.g, r8.d(), false, 2, null);
    }

    private static final void wc(DiscoveryChannelPage r7, com.yy.appbase.recommend.bean.j r8, int r9) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        Intrinsics.checkNotNullParameter(r8, "$mCurrentTab");
        if (r9 != 1) goto L6;
        DiscoveryChannelPageVM.df(r7.g, r8.d(), false, 2, null);
        return;
    }

    private static final void xc(DiscoveryChannelPage r8, c r9) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        if (r9 == null) goto L98;
        if (Intrinsics.c(r9, c.b.a) == false) goto L14;
        r8.hideAllStatus();
        SmartRefreshLayout r10 = r8.b.b;
        if (r10 == null) goto L9;
        r10.w();
    L9:
        SmartRefreshLayout r11 = r8.b.b;
        if (r11 == null) goto L12;
        r11.r();
    L12:
        r8.showError();
        return;
    L14:
        if ((r9 instanceof c.a) == false) goto L102;
        r8.hideAllStatus();
        SmartRefreshLayout r0 = r8.b.b;
        if (r0 == null) goto L18;
        r0.w();
    L18:
        SmartRefreshLayout r1 = r8.b.b;
        if (r1 == null) goto L21;
        r1.r();
    L21:
        List<?> r2 = r8.h.s();
        boolean r3 = true;
        if (r2 != null) goto L24;
    L27:
        boolean r4 = true;
    L29:
        if (r4 == false) goto L47;
        c.a r5 = (c.a) r9;
        Page r6 = r5.a();
        if (r6 == null) goto L38;
        Long r7 = r6.offset;
        if (r7 == null) goto L38;
        if (r7.longValue() != 0) goto L38;
        boolean r12 = true;
    L39:
        if (r12 == false) goto L47;
        if (r5.b().isEmpty() == false) goto L47;
        r8.showNoData();
        SmartRefreshLayout r13 = r8.b.b;
        if (r13 == null) goto L99;
        r13.K(false);
        return;
    L99:
        return;
    L38:
        r12 = false;
    L47:
        c.a r14 = (c.a) r9;
        List<com.yy.appbase.recommend.bean.c> r15 = r14.b();
        if (r15 != null) goto L50;
    L53:
        boolean r16 = true;
    L54:
        if (r16 == false) goto L60;
        SmartRefreshLayout r17 = r8.b.b;
        if (r17 == null) goto L100;
        r17.K(false);
        return;
    L100:
        return;
    L60:
        Page r18 = r14.c();
        Long r19 = null;
        if (r18 == null) goto L63;
        Long r20 = r18.offset;
    L64:
        Page r21 = r14.c();
        if (r21 == null) goto L68;
        r19 = r21.total;
    L68:
        if (Intrinsics.c(r20, r19) == false) goto L73;
        SmartRefreshLayout r22 = r8.b.b;
        if (r22 == null) goto L73;
        r22.K(false);
    L73:
        r8.showContent();
        if (r8.f != null) goto L76;
        r8.f = new ArrayList();
    L76:
        Page r23 = r14.a();
        if (r23 == null) goto L84;
        Long r24 = r23.offset;
        if (r24 == null) goto L84;
        if (r24.longValue() != 0) goto L84;
    L85:
        if (r3 == false) goto L89;
        List<com.yy.appbase.recommend.bean.c> r25 = r8.f;
        if (r25 == null) goto L89;
        r25.clear();
    L89:
        List<com.yy.appbase.recommend.bean.c> r26 = r8.f;
        if (r26 == null) goto L92;
        r26.addAll(r14.b());
    L92:
        me.drakeet.multitype.f r27 = r8.h;
        List<com.yy.appbase.recommend.bean.c> r28 = r8.f;
        Intrinsics.f(r28, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yy.appbase.recommend.bean.Channel>");
        r27.y(kotlin.jvm.internal.e0.c(r28));
        boolean r29 = r14.d() instanceof b.a;
        me.drakeet.multitype.f r30 = r8.h;
        if (r29 == false) goto L95;
        r30.notifyItemChanged(((b.a) r14.d()).a(), com.yy.hiyo.channel.base.viewholder.e.b.a.a);
        return;
    L95:
        r30.notifyDataSetChanged();
        return;
    L84:
        r3 = false;
        goto L85
    L63:
        r20 = null;
        goto L64
    L50:
        if (r15.isEmpty() == true) goto L53;
        r16 = false;
        goto L54
    L24:
        if (r2.isEmpty() == true) goto L27;
        r4 = false;
        goto L29
    L102:
        return;
    L98:
        throw new IllegalStateException("Required value was null.".toString());
    }

    public final void Ic() {
        if (d1.g("key_boolean_showed_discover_channel_guide", false) == false) goto L5;
        return;
    L5:
        if (this.c.b() != Lifecycle.State.STARTED) goto L16;
        List<com.yy.appbase.recommend.bean.c> r0 = this.f;
        if (r0 == null) goto L9;
        int r1 = r0.size();
    L10:
        if (r1 <= 0) goto L17;
        RecyclerView.m r2 = this.b.c.getLayoutManager();
        Intrinsics.f(r2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        final View r3 = ((LinearLayoutManager) r2).findViewByPosition(0);
        com.yy.hiyo.highlight.a.C1941a r4 = com.yy.hiyo.highlight.a.b;
        Context r5 = getContext();
        Intrinsics.f(r5, "null cannot be cast to non-null type android.app.Activity");
        com.yy.hiyo.highlight.a r6 = r4.a((Activity) r5, true);
        if (r3 == null) goto L18;
        r6.d(new DiscoveryChannelPage$checkShowGuide$1(r3));
        r6.b(true).f(DiscoveryChannelPage$checkShowGuide$2.INSTANCE).g(DiscoveryChannelPage$checkShowGuide$3.INSTANCE).h();
        return;
    L18:
        return;
    L17:
        return;
    L9:
        r1 = 0;
        goto L10
    }

    @Override // androidx.lifecycle.n
    public /* bridge */ /* synthetic */ Lifecycle getLifecycle() {
        return getLifecycle();
    }

    @Override // androidx.lifecycle.n
    @NotNull
    public com.yy.hiyo.mvp.base.q getLifecycle() {
        return this.c;
    }

    @Override // com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d = true;
        this.c.j(Lifecycle.State.STARTED);
    }

    @Override // com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d = false;
        this.c.j(Lifecycle.State.CREATED);
    }
}
