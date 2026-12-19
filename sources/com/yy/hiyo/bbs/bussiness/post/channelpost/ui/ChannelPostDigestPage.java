package com.yy.hiyo.bbs.bussiness.post.channelpost.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.appbase.extensions.ViewExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.bbs.base.bean.ChannelPostInfo;
import com.yy.hiyo.bbs.base.bean.a1;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.bussiness.post.channelpost.ChannelPostVM;
import com.yy.hiyo.bbs.bussiness.tag.bean.u;
import com.yy.hiyo.bbs.databinding.m0;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.weight.YYPlaceHolderView;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class ChannelPostDigestPage extends com.yy.architecture.a implements com.yy.hiyo.bbs.base.m, com.yy.hiyo.bbs.base.callback.q {

    @NotNull
    private final com.yy.hiyo.mvp.base.h a;

    @NotNull
    private final ChannelDetailInfo b;
    private final int c;

    @NotNull
    private final m0 d;

    @Nullable
    private com.yy.hiyo.bbs.base.l f;
    private ChannelPostVM g;

    @Nullable
    private Boolean h;

    public static final class a implements com.yy.appbase.callback.b<Boolean> {
        a() {
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            com.yy.base.logger.m.d("ChannelPostController", "reportChannelPostListRead error, code=" + r2 + ", msg=" + r3, new Object[0]);
        }

        public void a(@Nullable Boolean r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            com.yy.base.logger.m.l("ChannelPostController", "reportChannelPostListRead success", new Object[0]);
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ u a;
        final /* synthetic */ ChannelPostDigestPage b;

        public b(u r1, ChannelPostDigestPage r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.a.a().isEmpty() == false) goto L7;
            com.yy.hiyo.bbs.base.l r0 = ChannelPostDigestPage.mc(this.b);
            if (r0 == null) goto L11;
            r0.K();
            return;
        L11:
            return;
        L7:
            com.yy.hiyo.bbs.base.l r1 = ChannelPostDigestPage.mc(this.b);
            if (r1 == null) goto L13;
            r1.G(this.a.a(), this.a.b().e());
            return;
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ ChannelPostDigestPage a;
        final /* synthetic */ u b;

        public c(ChannelPostDigestPage r1, u r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.hiyo.bbs.base.l r0 = ChannelPostDigestPage.mc(this.a);
            if (r0 == null) goto L6;
            r0.D(this.b.a(), this.b.b().e());
            return;
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ ChannelPostDigestPage a;

        public d(ChannelPostDigestPage r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.hiyo.bbs.base.l r0 = ChannelPostDigestPage.mc(this.a);
            if (r0 == null) goto L6;
            r0.showError();
            return;
        }
    }

    public ChannelPostDigestPage(@NotNull com.yy.hiyo.mvp.base.h r4, @NotNull ChannelDetailInfo r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        Intrinsics.checkNotNullParameter(r5, "channelInfo");
        super(r4.getContext());
        this.a = r4;
        this.b = r5;
        this.c = r6;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        m0 r9 = m0.c(r8, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Lay…ListPageBinding::inflate)");
        this.d = r9;
        this.h = Boolean.FALSE;
        com.yy.hiyo.bbs.base.service.g r10 = (com.yy.hiyo.bbs.base.service.g) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.g.class);
        YYPlaceHolderView r11 = r9.b;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.discoveryFollowPlaceHolder");
        com.yy.hiyo.bbs.base.l r12 = r10.hF(r11, 17, 21, false);
        this.f = r12;
        if (r12 == null) goto L10;
        r12.Q(this);
    L10:
        com.yy.hiyo.bbs.base.l r13 = this.f;
        if (r13 == null) goto L13;
        r13.O(true, new NoDataView(getContext()));
    L13:
        com.yy.hiyo.bbs.base.l r14 = this.f;
        if (r14 == null) goto L16;
        com.yy.hiyo.bbs.base.l.a.a(r14, 9, null, 2, null);
    L16:
        ChannelPostInfo r15 = new ChannelPostInfo();
        r15.setMyChannelId(this.b.baseInfo.getChannelId());
        r15.setMyChannelRole(Integer.valueOf(this.c));
        r15.setMyChannelPostOper(Integer.valueOf(this.b.baseInfo.postOperRole));
        com.yy.hiyo.bbs.base.l r16 = this.f;
        if (r16 == null) goto L19;
        r16.setChannelPostInfo(r15);
    L19:
        com.yy.hiyo.bbs.base.l r17 = this.f;
        if (r17 == null) goto L22;
        r17.showLoading();
    L22:
        pc();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r18 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r18, "from(context)");
        r9 = m0.c(r18, this, true);
        goto L7
    }

    private static final void Ac(ChannelPostDigestPage r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        ChannelPostVM r0 = r3.g;
        if (r0 != null) goto L5;
        Intrinsics.x("channelPostVM");
        r0 = null;
    L5:
        String r4 = r3.b.baseInfo.getChannelId();
        Intrinsics.checkNotNullExpressionValue(r4, "channelInfo.baseInfo.channelId");
        r0.d(r4, 8);
    }

    public static /* synthetic */ void gc(ChannelPostDigestPage r0, u r1) {
        qc(r0, r1);
    }

    public static /* synthetic */ void hc(ChannelPostDigestPage r0, u r1) {
        uc(r0, r1);
    }

    public static /* synthetic */ void jc(ChannelPostDigestPage r0, Boolean r1) {
        wc(r0, r1);
    }

    public static /* synthetic */ void lc(ChannelPostDigestPage r0) {
        Ac(r0);
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.base.l mc(ChannelPostDigestPage r0) {
        return r0.f;
    }

    private final void pc() {
        ChannelPostVM r0 = new ChannelPostVM();
        r0.k().j(this.a.G2(), new com.yy.hiyo.bbs.bussiness.post.channelpost.ui.b(this));
        r0.j().j(this.a.G2(), new com.yy.hiyo.bbs.bussiness.post.channelpost.ui.c(this));
        r0.i().j(this.a.G2(), new com.yy.hiyo.bbs.bussiness.post.channelpost.ui.d(this));
        this.g = r0;
    }

    private static final void qc(ChannelPostDigestPage r3, u r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r4 == null) goto L15;
        com.yy.base.taskexecutor.u.X(new b(r4, r3), 0);
        BasePostInfo r5 = (BasePostInfo) kotlin.collections.r.j0(r4.a());
        if (r5 == null) goto L16;
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L17;
        com.yy.hiyo.bbs.base.service.g r1 = (com.yy.hiyo.bbs.base.service.g) r0.U(com.yy.hiyo.bbs.base.service.g.class);
        if (r1 == null) goto L18;
        String r6 = r3.b.baseInfo.getChannelId();
        Intrinsics.checkNotNullExpressionValue(r6, "channelInfo.baseInfo.channelId");
        String r7 = r5.getPostId();
        if (r7 != null) goto L13;
        r7 = "";
    L13:
        r1.lN(r6, r7, new a());
        return;
    L18:
        return;
    L17:
        return;
    L16:
        return;
    }

    private static final void uc(ChannelPostDigestPage r3, u r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r4 == null) goto L6;
        com.yy.base.taskexecutor.u.X(new c(r3, r4), 0);
        return;
    }

    private static final void wc(ChannelPostDigestPage r2, Boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (Intrinsics.c(r3, Boolean.TRUE) == false) goto L6;
        com.yy.base.taskexecutor.u.X(new d(r2), 0);
        return;
    }

    private static final RecyclerView xc(ViewGroup r4) {
        if ((r4 instanceof RecyclerView) == true) goto L5;
        int r0 = 0;
        int r1 = r4.getChildCount();
    L7:
        if (r0 >= r1) goto L14;
        View r2 = r4.getChildAt(r0);
        Intrinsics.checkNotNullExpressionValue(r2, "getChildAt(index)");
        if ((r2 instanceof ViewGroup) == false) goto L13;
        RecyclerView r3 = xc((ViewGroup) r2);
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

    @Override // com.yy.hiyo.bbs.base.callback.q
    public void C() {
        com.yy.hiyo.bbs.base.callback.q.a.b(this);
        com.yy.hiyo.bbs.base.l r0 = this.f;
        if (r0 == null) goto L5;
        r0.showLoading();
    L5:
        ChannelPostVM r1 = this.g;
        if (r1 != null) goto L8;
        Intrinsics.x("channelPostVM");
        r1 = null;
    L8:
        String r2 = this.b.baseInfo.getChannelId();
        Intrinsics.checkNotNullExpressionValue(r2, "channelInfo.baseInfo.channelId");
        r1.d(r2, 8);
    }

    @Override // com.yy.hiyo.bbs.base.callback.q
    public void T() {
        com.yy.hiyo.bbs.base.callback.q.a.d(this);
        com.yy.hiyo.bbs.base.l r0 = this.f;
        if (r0 == null) goto L5;
        r0.showLoading();
    L5:
        ChannelPostVM r1 = this.g;
        if (r1 != null) goto L8;
        Intrinsics.x("channelPostVM");
        r1 = null;
    L8:
        String r2 = this.b.baseInfo.getChannelId();
        Intrinsics.checkNotNullExpressionValue(r2, "channelInfo.baseInfo.channelId");
        r1.d(r2, 8);
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void disableRefresh() {
        com.yy.hiyo.bbs.base.m.a.a(this);
    }

    @Override // com.yy.hiyo.bbs.base.m
    @Nullable
    public a1 getCurrTopic() {
        return null;
    }

    @Override // com.yy.hiyo.bbs.base.m
    @NotNull
    public View getView() {
        return this;
    }

    @Override // com.yy.architecture.a, com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.bbs.base.callback.q
    public void h() {
        com.yy.hiyo.bbs.base.callback.q.a.a(this);
        ChannelPostVM r0 = this.g;
        if (r0 != null) goto L5;
        Intrinsics.x("channelPostVM");
        r0 = null;
    L5:
        r0.l();
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void hide() {
        com.yy.hiyo.bbs.base.l r0 = this.f;
        if (r0 == null) goto L6;
        r0.A();
        return;
    }

    @Override // com.yy.hiyo.bbs.base.callback.q
    public void i() {
        com.yy.hiyo.bbs.base.callback.q.a.c(this);
        ChannelPostVM r0 = this.g;
        if (r0 != null) goto L5;
        Intrinsics.x("channelPostVM");
        r0 = null;
    L5:
        String r1 = this.b.baseInfo.getChannelId();
        Intrinsics.checkNotNullExpressionValue(r1, "channelInfo.baseInfo.channelId");
        r0.d(r1, 8);
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void init() {
    }

    @Override // com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.framework.core.t
    public void notify(@Nullable y r6) {
        if (r6 == null) goto L5;
        Integer r1 = Integer.valueOf(r6.a);
    L6:
        com.yy.hiyo.bbs.a1 r2 = com.yy.hiyo.bbs.a1.a;
        int r3 = r2.b();
        if (r1 != null) goto L10;
    L12:
        int r0 = r2.c();
        if (r1 != null) goto L16;
    L22:
        int r4 = r2.e();
        if (r1 != null) goto L26;
        return;
    L26:
        if (r1.intValue() != r4) goto L36;
        Object r7 = r6.b;
        if ((r7 instanceof String) == false) goto L37;
        com.yy.hiyo.bbs.base.l r5 = this.f;
        if (r5 == null) goto L38;
    L21:
        Intrinsics.f(r7, "null cannot be cast to non-null type kotlin.String");
        r5.L((String) r7);
        return;
    L38:
        return;
    L37:
        return;
    L36:
        return;
    L16:
        if (r1.intValue() != r0) goto L22;
        r7 = r6.b;
        if ((r7 instanceof String) == false) goto L33;
        r5 = this.f;
        if (r5 != null) goto L21;
        return;
    L33:
        return;
    L10:
        if (r1.intValue() != r3) goto L12;
        com.yy.hiyo.bbs.base.m.a.c(this, null, false, 2, null);
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.architecture.a, com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        z r0 = z.i();
        com.yy.hiyo.bbs.a1 r1 = com.yy.hiyo.bbs.a1.a;
        r0.p(r1.b(), this);
        z.i().p(r1.c(), this);
        z.i().p(r1.e(), this);
    }

    @Override // com.yy.architecture.a, com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        z r0 = z.i();
        com.yy.hiyo.bbs.a1 r1 = com.yy.hiyo.bbs.a1.a;
        r0.t(r1.b(), this);
        z.i().t(r1.c(), this);
        z.i().t(r1.e(), this);
        com.yy.hiyo.bbs.base.l r2 = this.f;
        if (r2 == null) goto L5;
        r2.Q(null);
    L5:
        com.yy.hiyo.bbs.base.l r3 = this.f;
        if (r3 == null) goto L9;
        r3.R();
        return;
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void refreshData() {
        com.yy.hiyo.bbs.base.m.a.b(this);
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void scrollTopRefresh(@Nullable final kotlin.jvm.functions.n<? super Boolean, ? super Boolean, ? super Boolean, Unit> r2, boolean r3) {
        RecyclerView r4 = xc(this);
        if (r4 == null) goto L6;
        ViewExtensionsKt.n(r4, new AnonymousClass1(r2));
        return;
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void show() {
        if (Intrinsics.c(this.h, Boolean.FALSE) == false) goto L5;
        this.h = Boolean.TRUE;
        com.yy.base.taskexecutor.u.X(new com.yy.hiyo.bbs.bussiness.post.channelpost.ui.a(this), 100);
    L5:
        com.yy.hiyo.bbs.base.l r0 = this.f;
        if (r0 == null) goto L8;
        r0.I();
    L8:
        com.yy.hiyo.bbs.bussiness.post.channelpost.track.a.a.i();
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void shown() {
    }
}
