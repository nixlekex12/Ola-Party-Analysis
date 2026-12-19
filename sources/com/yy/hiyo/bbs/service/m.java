package com.yy.hiyo.bbs.service;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.yy.hiyo.bbs.base.bean.ChannelPostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.bussiness.common.CommonPostListView;
import com.yy.weight.YYPlaceHolderView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class m implements com.yy.hiyo.bbs.base.l {

    @Nullable
    private CommonPostListView a;

    public static final class a implements CommonPostListView.d {
        a() {
        }

        @Override // com.yy.hiyo.bbs.bussiness.common.CommonPostListView.d
        public boolean a() {
            return true;
        }
    }

    public m() {
    }

    @Override // com.yy.hiyo.bbs.base.l
    public void A() {
        CommonPostListView r0 = this.a;
        if (r0 == null) goto L6;
        r0.hide();
        return;
    }

    @Override // com.yy.hiyo.bbs.base.l
    public void B() {
        CommonPostListView r0 = this.a;
        if (r0 == null) goto L6;
        r0.p1();
        return;
    }

    @Override // com.yy.hiyo.bbs.base.l
    @Nullable
    public List<com.yy.hiyo.bbs.base.bean.e0> C() {
        CommonPostListView r0 = this.a;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getDatas();
    }

    @Override // com.yy.hiyo.bbs.base.l
    public void D(@NotNull List<? extends com.yy.hiyo.bbs.base.bean.e0> r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "dataList");
        CommonPostListView r0 = this.a;
        if (r0 == null) goto L6;
        r0.x1(new com.yy.hiyo.bbs.bussiness.common.a(r3, r4));
        return;
    }

    @Override // com.yy.hiyo.bbs.base.l
    public void E(int r2, @NotNull com.yy.hiyo.bbs.base.bean.e0 r3) {
        Intrinsics.checkNotNullParameter(r3, "info");
        CommonPostListView r0 = this.a;
        if (r0 == null) goto L6;
        r0.J0(r2, r3);
        return;
    }

    @Override // com.yy.hiyo.bbs.base.l
    public void F(int r2) {
        CommonPostListView r0 = this.a;
        if (r0 == null) goto L6;
        r0.setBackGround(r2);
        return;
    }

    @Override // com.yy.hiyo.bbs.base.l
    public void G(@NotNull List<? extends com.yy.hiyo.bbs.base.bean.e0> r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "dataList");
        CommonPostListView r0 = this.a;
        if (r0 == null) goto L6;
        r0.x1(new com.yy.hiyo.bbs.bussiness.common.s(r3, r4));
        return;
    }

    @Override // com.yy.hiyo.bbs.base.l
    public void H(boolean r2) {
        CommonPostListView r0 = this.a;
        if (r0 == null) goto L7;
        r0.setAutoActivityPause(r2);
        return;
    }

    @Override // com.yy.hiyo.bbs.base.l
    public void I() {
        CommonPostListView r0 = this.a;
        if (r0 == null) goto L6;
        r0.show();
        return;
    }

    @Override // com.yy.hiyo.bbs.base.l
    public void J(int r2) {
        CommonPostListView r0 = this.a;
        if (r0 == null) goto L6;
        r0.setFromSource(r2);
        return;
    }

    @Override // com.yy.hiyo.bbs.base.l
    public void K() {
        CommonPostListView r0 = this.a;
        if (r0 == null) goto L6;
        r0.x1(new com.yy.hiyo.bbs.bussiness.common.h0());
        return;
    }

    @Override // com.yy.hiyo.bbs.base.l
    public void L(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "postId");
        CommonPostListView r0 = this.a;
        if (r0 == null) goto L6;
        r0.Z0(r2);
        return;
    }

    @Override // com.yy.hiyo.bbs.base.l
    public void M(@NotNull BasePostInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "info");
        CommonPostListView r0 = this.a;
        if (r0 == null) goto L6;
        r0.w1(r2);
        return;
    }

    @Override // com.yy.hiyo.bbs.base.l
    public void N(boolean r2) {
        CommonPostListView r0 = this.a;
        if (r0 == null) goto L6;
        r0.setEnableRefresh(r2);
        return;
    }

    @Override // com.yy.hiyo.bbs.base.l
    public void O(boolean r2, @Nullable View r3) {
        CommonPostListView r0 = this.a;
        if (r0 == null) goto L6;
        r0.l1(r2, r3);
        return;
    }

    @Override // com.yy.hiyo.bbs.base.l
    public void P(int r2, @Nullable View.OnClickListener r3) {
        CommonPostListView r0 = this.a;
        if (r0 == null) goto L6;
        r0.D0(r2, r3);
        return;
    }

    @Override // com.yy.hiyo.bbs.base.l
    public void Q(@Nullable com.yy.hiyo.bbs.base.callback.q r2) {
        if (r2 == null) goto L7;
        CommonPostListView r0 = this.a;
        if (r0 == null) goto L8;
        Intrinsics.e(r0);
        r0.setCallback(r2);
        return;
    L8:
        return;
    }

    @Override // com.yy.hiyo.bbs.base.l
    public void R() {
        CommonPostListView r0 = this.a;
        if (r0 == null) goto L5;
        r0.W0();
    L5:
        this.a = null;
    }

    @Override // com.yy.hiyo.bbs.base.l
    @Nullable
    public ViewGroup a() {
        return this.a;
    }

    public void b(@NotNull YYPlaceHolderView r4, int r5, int r6, boolean r7) {
        Intrinsics.checkNotNullParameter(r4, "placeViewHolder");
        Context r1 = r4.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "placeViewHolder.context");
        CommonPostListView r0 = new CommonPostListView(r1);
        this.a = r0;
        Intrinsics.e(r0);
        r4.c(r0);
        CommonPostListView r8 = this.a;
        if (r8 == null) goto L6;
        r8.setAutoActivityPause(true);
    L6:
        CommonPostListView r9 = this.a;
        if (r9 == null) goto L9;
        r9.setEnterPostDetailParam(r5);
    L9:
        CommonPostListView r10 = this.a;
        if (r10 == null) goto L12;
        r10.setPostAttachType(r6);
    L12:
        CommonPostListView r11 = this.a;
        if (r11 == null) goto L15;
        CommonPostListView.o1(r11, r7, null, 2, null);
    L15:
        CommonPostListView r12 = this.a;
        if (r12 == null) goto L19;
        r12.setOuterCallback(new a());
        return;
    }

    @Override // com.yy.hiyo.bbs.base.l
    @Nullable
    public BasePostInfo getItem(int r2) {
        CommonPostListView r0 = this.a;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.r0(r2);
    }

    @Override // com.yy.hiyo.bbs.base.l
    public void setChannelPostInfo(@NotNull ChannelPostInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "info");
        CommonPostListView r0 = this.a;
        if (r0 == null) goto L6;
        r0.setChannelPostInfo(r2);
        return;
    }

    @Override // com.yy.hiyo.bbs.base.l
    public void showError() {
        CommonPostListView r0 = this.a;
        if (r0 == null) goto L6;
        r0.x1(new com.yy.hiyo.bbs.bussiness.common.g0(null, 1, null));
        return;
    }

    @Override // com.yy.hiyo.bbs.base.l
    public void showLoading() {
        CommonPostListView r0 = this.a;
        if (r0 == null) goto L6;
        r0.showLoading();
        return;
    }

    @Override // com.yy.hiyo.bbs.base.l
    @Nullable
    public View y(int r2) {
        CommonPostListView r0 = this.a;
        if (r0 == null) goto L6;
        Intrinsics.e(r0);
        return r0.y(r2);
    L6:
        return null;
    }

    @Override // com.yy.hiyo.bbs.base.l
    @Nullable
    public BasePostInfo z(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "postId");
        CommonPostListView r0 = this.a;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.s0(r2);
    }
}
