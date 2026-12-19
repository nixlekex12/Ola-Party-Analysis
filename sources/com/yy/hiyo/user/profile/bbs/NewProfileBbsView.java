package com.yy.hiyo.user.profile.bbs;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.lifecycle.t;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.hiyo.bbs.base.bean.e0;
import com.yy.hiyo.mvp.base.PageMvpContext;
import com.yy.weight.YYPlaceHolderView;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class NewProfileBbsView extends YYLinearLayout implements com.yy.hiyo.user.profile.bean.e {
    private final long a;

    @Nullable
    private com.yy.hiyo.bbs.base.l b;

    @NotNull
    private final t<Boolean> c;

    @Nullable
    private Boolean d;

    @Nullable
    private com.yy.hiyo.user.profile.widget.j f;

    @Nullable
    private List<? extends e0> g;

    @NotNull
    private final kotlin.j h;
    private boolean i;

    public NewProfileBbsView(@NotNull final Context r2, boolean r3, long r4, @NotNull PageMvpContext r6, @NotNull NewProfileBbsPresenter r7) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r6, "pageMvpContext");
        Intrinsics.checkNotNullParameter(r7, "presenter");
        super(r2);
        this.a = r4;
        this.c = new t();
        this.h = kotlin.k.a(LazyThreadSafetyMode.NONE, new NewProfileBbsView$headerView$2(r2));
        LayoutInflater.from(r2).inflate(R.layout.layout_profile_bbs_new, this);
        setOrientation(1);
        com.yy.hiyo.bbs.base.service.g r5 = (com.yy.hiyo.bbs.base.service.g) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.g.class);
        View r8 = findViewById(R.id.postListView);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.postListView)");
        com.yy.hiyo.bbs.base.l r9 = r5.hF((YYPlaceHolderView) r8, 4, 10, r3);
        this.b = r9;
        if (r9 == null) goto L5;
        com.yy.hiyo.bbs.base.l.a.a(r9, 6, null, 2, null);
    L5:
        com.yy.hiyo.bbs.base.l r10 = this.b;
        if (r10 == null) goto L8;
        r10.N(false);
    L8:
        com.yy.hiyo.bbs.base.l r11 = this.b;
        if (r11 == null) goto L11;
        r11.F(R.color.color_fafafa);
    L11:
        com.yy.hiyo.bbs.base.l r12 = this.b;
        if (r12 == null) goto L14;
        r12.Q(r7);
    L14:
        r7.f().j(r6.G2(), new g(this));
        r7.d().j(r6.G2(), new h(this));
        r7.b().j(r6.G2(), new i(this));
        r7.c().j(r6.G2(), new j(this));
    }

    public static /* synthetic */ void A(NewProfileBbsView r0, d r1) {
        C(r0, r1);
    }

    private static final void B(NewProfileBbsView r1, d r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 != null) goto L5;
        return;
    L5:
        if (r2.a().isEmpty() == false) goto L7;
        r1.M();
        com.yy.hiyo.bbs.base.a.a.s();
        return;
    L7:
        r1.L(r2.a(), r2.b().d());
    }

    private static final void C(NewProfileBbsView r1, d r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 == null) goto L6;
        r1.F(r2.a(), r2.b().d());
        return;
    }

    private static final void D(NewProfileBbsView r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (Intrinsics.c(r2, Boolean.TRUE) == false) goto L6;
        r1.showError();
        return;
    }

    private static final void E(NewProfileBbsView r1, com.yy.hiyo.user.profile.bbs.data.a r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.N(r2);
    }

    private static final void J(com.yy.hiyo.voice.base.voiceprogressbar.b r1) {
        r1.Ip(6);
    }

    private final void N(com.yy.hiyo.user.profile.bbs.data.a r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (r5.b() == false) goto L10;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20033151").p("function_id", "musicer_enter_show"));
        if (r5.a() <= 0) goto L11;
        Boolean r6 = Boolean.TRUE;
        this.d = r6;
        this.c.q(r6);
        return;
    L11:
        return;
    }

    private final BbsCountAndCommentCountView getHeaderView() {
        return (BbsCountAndCommentCountView) this.h.getValue();
    }

    public static /* synthetic */ void r(NewProfileBbsView r0, Boolean r1) {
        D(r0, r1);
    }

    public static /* synthetic */ void s(com.yy.hiyo.voice.base.voiceprogressbar.b r0) {
        J(r0);
    }

    public static /* synthetic */ void u(NewProfileBbsView r0, d r1) {
        B(r0, r1);
    }

    public static /* synthetic */ void z(NewProfileBbsView r0, com.yy.hiyo.user.profile.bbs.data.a r1) {
        E(r0, r1);
    }

    public final void F(@NotNull List<? extends e0> r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        com.yy.hiyo.bbs.base.l r0 = this.b;
        if (r0 == null) goto L6;
        r0.D(r2, r3);
        return;
    }

    public final void H(long r2) {
        getHeaderView().t3(r2);
    }

    public void K() {
        com.yy.hiyo.bbs.base.l r0 = this.b;
        if (r0 == null) goto L5;
        r0.Q(null);
    L5:
        com.yy.hiyo.bbs.base.l r1 = this.b;
        if (r1 == null) goto L9;
        r1.R();
        return;
    }

    public final void L(@NotNull List<? extends e0> r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        com.yy.hiyo.user.profile.widget.j r0 = this.f;
        if (r0 == null) goto L5;
        r0.i();
    L5:
        com.yy.hiyo.bbs.base.l r1 = this.b;
        if (r1 == null) goto L8;
        r1.G(r2, r3);
    L8:
        this.g = r2;
    }

    public final void M() {
        com.yy.hiyo.user.profile.widget.j r0 = this.f;
        if (r0 == null) goto L5;
        r0.i();
    L5:
        com.yy.hiyo.bbs.base.l r1 = this.b;
        if (r1 == null) goto L9;
        r1.K();
        return;
    }

    public final void O(@NotNull com.yy.hiyo.bbs.base.bean.d r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        View r0 = findViewById(R.id.header_view);
        if ((r0 instanceof YYPlaceHolderView) == false) goto L5;
        YYPlaceHolderView r1 = (YYPlaceHolderView) r0;
    L6:
        if (r1 == null) goto L8;
        r1.c(getHeaderView());
    L8:
        getHeaderView().u3(r3);
        return;
    L5:
        r1 = null;
        goto L6
    }

    public final boolean getHasQualityComment() {
        return this.i;
    }

    @NotNull
    public final t<Boolean> getMusicPerson() {
        return this.c;
    }

    @Nullable
    public final Boolean getPersonMusic() {
        return this.d;
    }

    public final long getUid() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L6;
        r0.d(com.yy.hiyo.voice.base.voiceprogressbar.b.class, new k());
        return;
    }

    @Override // com.yy.hiyo.user.profile.bean.e
    public void onPageShown() {
        com.yy.hiyo.bbs.base.l r0 = this.b;
        if (r0 == null) goto L6;
        r0.I();
        return;
    }

    @Override // com.yy.hiyo.user.profile.bean.e
    public void p0() {
        com.yy.hiyo.bbs.base.l r0 = this.b;
        if (r0 == null) goto L6;
        r0.A();
        return;
    }

    public final void setRefresh(@NotNull com.yy.hiyo.user.profile.widget.j r2) {
        Intrinsics.checkNotNullParameter(r2, "profileHeaderAnimator");
        this.f = r2;
        com.yy.hiyo.bbs.base.l r3 = this.b;
        if (r3 == null) goto L6;
        r3.B();
        return;
    }

    public final void showError() {
        com.yy.hiyo.user.profile.widget.j r0 = this.f;
        if (r0 == null) goto L5;
        r0.i();
    L5:
        com.yy.hiyo.bbs.base.l r1 = this.b;
        if (r1 == null) goto L8;
        r1.showError();
    L8:
        com.yy.hiyo.user.profile.widget.j r2 = this.f;
        if (r2 == null) goto L12;
        r2.i();
        return;
    }
}
