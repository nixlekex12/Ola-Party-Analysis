package com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.appbase.widget.MarqueeTextView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.bbs.base.bean.e0;
import com.yy.hiyo.bbs.base.callback.q;
import com.yy.hiyo.bbs.bussiness.common.CommonPostListView;
import com.yy.hiyo.bbs.bussiness.common.h0;
import com.yy.hiyo.bbs.bussiness.common.s;
import com.yy.hiyo.bbs.bussiness.tag.tagdetail.filter.PostFilterParam;
import com.yy.hiyo.bbs.bussiness.tag.tagdetail.filter.SexOption;
import com.yy.hiyo.bbs.bussiness.tag.tagdetail.view.PostFilterView;
import com.yy.hiyo.bbs.databinding.z1;
import com.yy.hiyo.bbs.widget.TagNoDataWithPostBtn;
import java.util.List;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class TagDetailTabPage extends YYConstraintLayout implements b, q, com.yy.appbase.common.event.b {

    @NotNull
    private final Context d;

    @NotNull
    private final com.yy.hiyo.bbs.bussiness.tag.tagdetail.a f;

    @Nullable
    private final String g;
    private final int h;
    private final boolean i;

    @NotNull
    private final z1 j;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.tag.tagdetail.filter.c k;

    @NotNull
    private PostFilterParam l;

    @NotNull
    private final kotlin.j m;

    @NotNull
    private final kotlin.j n;

    @NotNull
    private final kotlin.j o;

    @NotNull
    private final kotlin.j p;

    @SourceDebugExtension
    public static final class a extends RecyclerView.q {
        final /* synthetic */ TagDetailTabPage a;

        a(TagDetailTabPage r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(@NotNull RecyclerView r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "recyclerView");
            super.onScrollStateChanged(r2, r3);
            MarqueeTextView r4 = TagDetailTabPage.t3(this.a).d;
            Intrinsics.checkNotNullExpressionValue(r4, "binding.tipTv");
            if (r4.getVisibility() != 0) goto L5;
            boolean r5 = true;
        L6:
            if (r5 == false) goto L9;
            MarqueeTextView r6 = TagDetailTabPage.t3(this.a).d;
            Intrinsics.checkNotNullExpressionValue(r6, "binding.tipTv");
            com.yy.weight.extensions.k.E(r6);
            u.Z(TagDetailTabPage.v3(this.a));
            u.Z(TagDetailTabPage.y3(this.a));
            return;
        L9:
            return;
        L5:
            r5 = false;
            goto L6
        }
    }

    public TagDetailTabPage(@NotNull Context r3, @NotNull com.yy.hiyo.bbs.bussiness.tag.tagdetail.a r4, @Nullable String r5, int r6, boolean r7) {
        Intrinsics.checkNotNullParameter(r3, "mContext");
        Intrinsics.checkNotNullParameter(r4, "callback");
        super(r3);
        this.d = r3;
        this.f = r4;
        this.g = r5;
        this.h = r6;
        this.i = r7;
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r9 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");     // Catch: Exception -> L5
        z1 r10 = z1.b(r9, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(this, Lay…PostPageBinding::inflate)");
        this.j = r10;
        this.l = new PostFilterParam(new com.yy.appbase.util.p(Integer.valueOf(PostFilterParam.f), Integer.valueOf(PostFilterParam.g)), SexOption.ALL, false);
        this.m = kotlin.k.b(new TagDetailTabPage$thisEventHandlerProvider$2(this));
        LazyThreadSafetyMode r11 = LazyThreadSafetyMode.NONE;
        this.n = kotlin.k.a(r11, new TagDetailTabPage$showTipRunnable$2(this));
        this.o = kotlin.k.a(r11, new TagDetailTabPage$tipRunRunnable$2(this));
        this.p = kotlin.k.a(r11, new TagDetailTabPage$hideTipRunnable$2(this));
        D3();
        B3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r12 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");
        r10 = z1.b(r12, this);
        goto L7
    }

    private final void B3() {
        if (this.h != 2) goto L5;
        this.j.c.setEnablePublishNotification(false);
    L5:
        CommonPostListView r0 = this.j.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.postListView");
        CommonPostListView.G0(r0, 2, null, 2, null);
        this.j.c.setEventHandlerProvider(getThisEventHandlerProvider());
        this.j.c.setAutoActivityPause(true);
        this.j.c.setCallback(this);
        this.j.c.setEnterPostDetailParam(3);
        this.j.c.setPostAttachType(3);
        CommonPostListView r1 = this.j.c;
        TagNoDataWithPostBtn r2 = new TagNoDataWithPostBtn(this.d);
        r2.setPostOnclickListener(new g(this));
        Unit r3 = Unit.a;
        r1.l1(true, r2);
    }

    private static final void C3(TagDetailTabPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.f.G0();
    }

    private final void D3() {
        if (this.i == false) goto L6;
        PostFilterView r0 = this.j.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.filterLayout");
        com.yy.weight.extensions.k.E(r0);
        this.j.b.setOnClickListener(new f(this));
        return;
    }

    private static final void H3(TagDetailTabPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        b1.a.T1();
        r0.O3();
    }

    private final void J3() {
        if (this.h == 2) goto L5;
        return;
    L5:
        if (d1.g("key_tag_tip", true) == false) goto L9;
        u.X(getShowTipRunnable(), 200);
        u.X(getHideTipRunnable(), 5500);
        this.j.c.h0(new a(this));
        return;
    }

    private final void O3() {
        if (this.k != null) goto L5;
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.filter.c r0 = new com.yy.hiyo.bbs.bussiness.tag.tagdetail.filter.c();
        this.k = r0;
        Intrinsics.e(r0);
        r0.h(new TagDetailTabPage$showPostFilterPanel$1(this));
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.filter.c r1 = this.k;
        Intrinsics.e(r1);
        r1.k(new TagDetailTabPage$showPostFilterPanel$2(this));
    L5:
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.filter.c r2 = this.k;
        if (r2 == null) goto L8;
        r2.i(this.l);
    L8:
        new com.yy.framework.core.ui.dialog.frame.h(getContext()).x(this.k);
    }

    private final Runnable getHideTipRunnable() {
        return (Runnable) this.p.getValue();
    }

    private final Runnable getShowTipRunnable() {
        return (Runnable) this.n.getValue();
    }

    private final TagDetailTabPage$thisEventHandlerProvider$2.a getThisEventHandlerProvider() {
        return (TagDetailTabPage$thisEventHandlerProvider$2.a) this.m.getValue();
    }

    private final Runnable getTipRunRunnable() {
        return (Runnable) this.o.getValue();
    }

    public static /* synthetic */ void r3(TagDetailTabPage r0, View r1) {
        C3(r0, r1);
    }

    public static /* synthetic */ void s3(TagDetailTabPage r0, View r1) {
        H3(r0, r1);
    }

    public static final /* synthetic */ z1 t3(TagDetailTabPage r0) {
        return r0.j;
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.bussiness.tag.tagdetail.a u3(TagDetailTabPage r0) {
        return r0.f;
    }

    public static final /* synthetic */ Runnable v3(TagDetailTabPage r0) {
        return r0.getHideTipRunnable();
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.bussiness.tag.tagdetail.filter.c w3(TagDetailTabPage r0) {
        return r0.k;
    }

    public static final /* synthetic */ Runnable y3(TagDetailTabPage r0) {
        return r0.getTipRunRunnable();
    }

    public static final /* synthetic */ void z3(TagDetailTabPage r0, PostFilterParam r1) {
        r0.l = r1;
    }

    @Override // com.yy.hiyo.bbs.base.callback.q
    public void C() {
        this.f.C();
    }

    public final void K3(@NotNull List<? extends e0> r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "dataList");
        this.j.c.x1(new com.yy.hiyo.bbs.bussiness.common.a(r3, r4));
    }

    public final void L3() {
        u.Z(getShowTipRunnable());
        u.Z(getHideTipRunnable());
        u.Z(getTipRunRunnable());
        this.j.c.W0();
    }

    public final void M3(@NotNull List<? extends e0> r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "dataList");
        this.j.c.x1(new s(r3, r4));
        J3();
    }

    public final void N3() {
        this.j.c.x1(new h0());
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.b
    public void Ra() {
        onPageHide();
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.b
    public void Sb() {
        onPageShow();
    }

    @Override // com.yy.hiyo.bbs.base.callback.q
    public void T() {
        this.f.T();
    }

    public final int getTagPageTabType() {
        return this.h;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.bbs.base.callback.q
    public void h() {
        this.f.aK();
    }

    @Override // com.yy.hiyo.bbs.base.callback.q
    public void i() {
        this.f.wu();
    }

    @Override // com.yy.appbase.common.event.b
    public void ne(@NotNull com.yy.appbase.common.event.a r1, @Nullable Map<String, ? extends Object> r2) {
        Intrinsics.checkNotNullParameter(r1, "event");
    }

    public final void onPageHide() {
        this.j.c.hide();
    }

    public final void onPageShow() {
        this.j.c.show();
    }

    public final void setItemShowHandler(@NotNull CommonPostListView.c r2) {
        Intrinsics.checkNotNullParameter(r2, "handler");
        this.j.c.setItemShowHandler(r2);
    }
}
