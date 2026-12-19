package com.yy.hiyo.linkmic.business.invitepanel;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.Group;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.ui.BallRecyclerHeader;
import com.yy.appbase.ui.CommonFooter;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.mvp.base.PageMvpContext;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.JoinMicStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class LinkMicInviteTab extends YYConstraintLayout {

    @NotNull
    private final com.yy.hiyo.linkmic.business.invitepanel.c d;

    @NotNull
    private final PageMvpContext f;

    @NotNull
    private final String g;

    @NotNull
    private final List<com.yy.hiyo.linkmic.data.entity.f> h;

    @NotNull
    private final com.yy.hiyo.linkmic.business.invitepanel.c i;

    @NotNull
    private final String j;

    @NotNull
    private final kotlin.j k;

    @NotNull
    private final com.yy.hiyo.linkmic.databinding.f l;

    public static final class a extends RecyclerView.l {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            int r6 = r4.getChildAdapterPosition(r3);
            RecyclerView.Adapter r7 = r4.getAdapter();
            if (r7 == null) goto L5;
            int r8 = r7.getItemCount();
        L7:
            if (r6 != (r8 - 1)) goto L9;
            int r9 = com.yy.appbase.f.h;
        L10:
            r2.set(0, 0, 0, r9);
            return;
        L9:
            r9 = 0;
            goto L10
        L5:
            r8 = 0;
            goto L7
        }
    }

    public static final class b implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ Function0<Unit> a;
        final /* synthetic */ LinkMicInviteTab b;

        b(Function0<Unit> r1, LinkMicInviteTab r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            ToastUtils.l(this.b.getContext(), R.string.tips_no_audio_permission);
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            this.a.invoke();
        }
    }

    public static final class c implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ LinkMicInviteTab a;
        final /* synthetic */ Function0<Unit> b;

        c(LinkMicInviteTab r1, Function0<Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            ToastUtils.l(this.a.getContext(), R.string.tips_no_video_permission);
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            LinkMicInviteTab.O3(this.a, this.b);
        }
    }

    public LinkMicInviteTab(@NotNull Context r4, @NotNull com.yy.hiyo.linkmic.business.invitepanel.c r5, @NotNull PageMvpContext r6, @NotNull String r7, @NotNull List<com.yy.hiyo.linkmic.data.entity.f> r8, @NotNull LiveData<com.yy.hiyo.linkmic.data.entity.e> r9) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "callback");
        Intrinsics.checkNotNullParameter(r6, "lifeContext");
        Intrinsics.checkNotNullParameter(r7, "type");
        Intrinsics.checkNotNullParameter(r8, "list");
        Intrinsics.checkNotNullParameter(r9, "linkMicStatus");
        super(r4);
        this.d = r5;
        this.f = r6;
        this.g = r7;
        this.h = r8;
        this.i = r5;
        this.j = r7;
        this.k = kotlin.k.b(new LinkMicInviteTab$adapter$2(this));
        LayoutInflater r10 = LayoutInflater.from(r4);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.linkmic.databinding.f r11 = com.yy.hiyo.linkmic.databinding.f.c(r10, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(context, …nkInviteBinding::inflate)");
        this.l = r11;
        j4();
        r11.b.setLayoutManager(new LinearLayoutManager(r4, 1, false));
        getAdapter().v(com.yy.hiyo.linkmic.data.entity.f.class).c(new me.drakeet.multitype.d[]{y.g.a(this.d, this.j), com.yy.hiyo.linkmic.business.invitepanel.a.b.a(this.d, this.j)}).a(new l());
        r11.b.addItemDecoration(new a());
        r11.b.setAdapter(getAdapter());
        r11.f.setTabType(this.g);
        r11.d.showLoading();
        r11.c.R(new m(this));
        r11.c.T(new n(this));
        r11.g.b.setOnClickListener(new o(this));
        r11.g.j.setOnClickListener(new p(this));
        r11.g.i.setOnClickListener(new q(this));
        c4(this, false, 1, null);
        R3(r9.f());
        r9.j(this.f, new r(this));
        W3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r4, e);
        LayoutInflater r12 = LayoutInflater.from(r4);
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");
        r11 = com.yy.hiyo.linkmic.databinding.f.c(r12, this, true);
        goto L7
    }

    private static final int B3(int r0, com.yy.hiyo.linkmic.data.entity.f r1) {
        Intrinsics.checkNotNullParameter(r1, "t");
        return !r1.d() ? 1 : 0;
    }

    private static final void C3(LinkMicInviteTab r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.a4(false);
    }

    private static final void D3(LinkMicInviteTab r2, com.scwang.smartrefresh.layout.api.i r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "it");
        c4(r2, false, 1, null);
    }

    private static final void H3(final LinkMicInviteTab r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r3.S3() == true) goto L6;
        r3.d4(new LinkMicInviteTab$5$1(r3));
        return;
    L6:
        r3.d.p1(false);
        com.yy.hiyo.linkmic.report.a.a.b(r3.d.c(), r3.d.l1());
    }

    private static final void J3(final LinkMicInviteTab r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r3.T3() == true) goto L5;
    L9:
        r3.e4(new LinkMicInviteTab$6$1(r3));
        return;
    L5:
        if (r3.S3() == false) goto L9;
        r3.d.q1(false);
        com.yy.hiyo.linkmic.report.a.a.d(r3.d.c(), r3.d.l1());
    }

    private static final void K3(LinkMicInviteTab r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.i.d(com.yy.appbase.account.b.n(), false);
    }

    private static final void L3(LinkMicInviteTab r1, com.yy.hiyo.linkmic.data.entity.e r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 == null) goto L6;
        r1.R3(r2);
        return;
    }

    public static final /* synthetic */ com.yy.hiyo.linkmic.business.invitepanel.c M3(LinkMicInviteTab r0) {
        return r0.d;
    }

    public static final /* synthetic */ List N3(LinkMicInviteTab r0) {
        return r0.h;
    }

    public static final /* synthetic */ void O3(LinkMicInviteTab r0, Function0 r1) {
        r0.d4(r1);
    }

    public static final /* synthetic */ void P3(LinkMicInviteTab r0, long r1, long r3) {
        r0.i4(r1, r3);
    }

    private final void R3(com.yy.hiyo.linkmic.data.entity.e r7) {
        if (Intrinsics.c(this.g, "3") == false) goto L17;
        boolean r0 = false;
        if (r7 != null) goto L7;
    L9:
        if (r0 == false) goto L16;
        Long r8 = r7.f();
        long r2 = com.yy.appbase.account.b.n();
        if (r8 == null) goto L16;
        if (r8.longValue() == r2) goto L17;
    L16:
        YYConstraintLayout r9 = this.l.g.b();
        Intrinsics.checkNotNullExpressionValue(r9, "binding.llInviteBtn.root");
        com.yy.weight.extensions.k.Y(r9);
        return;
    L7:
        if (r7.h() != JoinMicStatus.JOIN_MIC_GOING.getValue()) goto L9;
        r0 = true;
    L17:
        YYConstraintLayout r10 = this.l.g.b();
        Intrinsics.checkNotNullExpressionValue(r10, "binding.llInviteBtn.root");
        com.yy.weight.extensions.k.E(r10);
    }

    private final boolean S3() {
        Context r0 = getContext();
        if ((r0 instanceof Activity) == false) goto L5;
        Activity r1 = (Activity) r0;
    L6:
        if (r1 != null) goto L8;
        return false;
    L8:
        return com.yy.appbase.permission.helper.e.z(r1);
    L5:
        r1 = null;
        goto L6
    }

    private final boolean T3() {
        Context r0 = getContext();
        if ((r0 instanceof Activity) == false) goto L5;
        Activity r1 = (Activity) r0;
    L6:
        if (r1 != null) goto L8;
        return false;
    L8:
        return com.yy.appbase.permission.helper.e.q(r1);
    L5:
        r1 = null;
        goto L6
    }

    private final void W3() {
        LiveData<Long> r0 = this.d.u1();
        PageMvpContext r1 = this.f;
        final Function1<Long, Unit> r2 = new LinkMicInviteTab$initPriceObserve$1(this);
        r0.j(r1, new s(r2));
    }

    private static final void X3(Function1 r1, Object r2) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke(r2);
    }

    private final void Y3(boolean r3) {
        this.i.r1(this.j, r3);
    }

    public static /* synthetic */ void c4(LinkMicInviteTab r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = true;
    L5:
        r0.a4(r1);
    }

    private final void d4(Function0<Unit> r3) {
        Context r0 = getContext();
        if ((r0 instanceof Activity) == false) goto L5;
        Activity r1 = (Activity) r0;
    L6:
        if (r1 == null) goto L9;
        com.yy.appbase.permission.helper.e.J(r1, new b(r3, this));
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private final void e4(Function0<Unit> r3) {
        Context r0 = getContext();
        if ((r0 instanceof Activity) == false) goto L5;
        Activity r1 = (Activity) r0;
    L6:
        if (r1 == null) goto L9;
        com.yy.appbase.permission.helper.e.D(r1, new c(this, r3));
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private final me.drakeet.multitype.f getAdapter() {
        return (me.drakeet.multitype.f) this.k.getValue();
    }

    private final int getCurrentUserPosition() {
        Iterator<T> r0 = this.h.iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L12;
        Object r2 = r0.next();
        int r3 = r1 + 1;
        if (r1 >= 0) goto L9;
        kotlin.collections.r.v();
    L9:
        if (((com.yy.hiyo.linkmic.data.entity.f) r2).c().uid == com.yy.appbase.account.b.n()) goto L10;
        r1 = r3;
        goto L4
    L10:
        return r1;
    L12:
        return -1;
    }

    private final void i4(long r6, long r8) {
        YYTextView r0 = this.l.g.f;
        Intrinsics.checkNotNullExpressionValue(r0, "setLinkPrice$lambda$14");
        if (r6 <= 0) goto L5;
        com.yy.weight.extensions.k.Y(r0);
        r0.setText(String.valueOf(r6));
    L6:
        YYTextView r7 = this.l.g.m;
        Intrinsics.checkNotNullExpressionValue(r7, "setLinkPrice$lambda$15");
        if (r8 <= 0) goto L9;
        com.yy.weight.extensions.k.Y(r7);
        r7.setText(String.valueOf(r8));
        return;
    L9:
        com.yy.weight.extensions.k.E(r7);
        return;
    L5:
        com.yy.weight.extensions.k.E(r0);
        goto L6
    }

    private final void j4() {
        YYLinearLayout r0 = new YYLinearLayout(getContext());
        r0.setBackgroundColor(x0.b(R.color.color_272735));
        this.l.c.X(new BallRecyclerHeader(r0));
        this.l.c.V(new CommonFooter(getContext()));
    }

    public static /* synthetic */ int r3(int r0, com.yy.hiyo.linkmic.data.entity.f r1) {
        return B3(r0, r1);
    }

    public static /* synthetic */ void s3(LinkMicInviteTab r0, View r1) {
        H3(r0, r1);
    }

    public static /* synthetic */ void t3(Function1 r0, Object r1) {
        X3(r0, r1);
    }

    public static /* synthetic */ void u3(LinkMicInviteTab r0, com.scwang.smartrefresh.layout.api.i r1) {
        D3(r0, r1);
    }

    public static /* synthetic */ void v3(LinkMicInviteTab r0, View r1) {
        J3(r0, r1);
    }

    public static /* synthetic */ void w3(LinkMicInviteTab r0, com.scwang.smartrefresh.layout.api.i r1) {
        C3(r0, r1);
    }

    public static /* synthetic */ void y3(LinkMicInviteTab r0, View r1) {
        K3(r0, r1);
    }

    public static /* synthetic */ void z3(LinkMicInviteTab r0, com.yy.hiyo.linkmic.data.entity.e r1) {
        L3(r0, r1);
    }

    public final void Q3(boolean r3) {
        if (r3 == false) goto L5;
        YYTextView r4 = this.l.g.i;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.llInviteBtn.quitBtn");
        com.yy.weight.extensions.k.Y(r4);
        View r5 = this.l.g.h;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.llInviteBtn.btnGroup");
    L6:
        com.yy.weight.extensions.k.E(r5);
        return;
    L5:
        Group r6 = this.l.g.h;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.llInviteBtn.btnGroup");
        com.yy.weight.extensions.k.Y(r6);
        r5 = this.l.g.i;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.llInviteBtn.quitBtn");
        goto L6
    }

    public final void V3() {
        this.l.d.hideAllStatus();
        this.l.c.r();
        this.l.c.w();
    }

    public final void a4(boolean r2) {
        if (com.yy.base.utils.network.g.N(getContext()) == true) goto L6;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.network_error), 0);
        this.l.c.r();
        return;
    L6:
        Y3(r2);
    }

    public final void f4() {
        int r0 = getCurrentUserPosition();
        if (r0 >= 0) goto L5;
        return;
    L5:
        if (this.h.size() <= 2) goto L9;
        this.l.b.scrollToPosition(r0);
        return;
    }

    @Nullable
    public final me.drakeet.multitype.f getMyAdapter() {
        return getAdapter();
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void l4(boolean r1) {
        if (r1 == false) goto L4;
        this.l.f.show();
        return;
    L4:
        this.l.f.hide();
    }

    public final void setHasMore(boolean r2) {
        SmartRefreshLayout r0 = this.l.c;
        if (r0 == null) goto L7;
        r0.K(r2);
        return;
    }
}
