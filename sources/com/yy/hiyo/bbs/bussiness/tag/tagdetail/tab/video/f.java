package com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.video;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.utils.w0;
import com.yy.hiyo.bbs.base.bean.e0;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.l;
import com.yy.hiyo.bbs.bussiness.common.CommonPostListView;
import com.yy.hiyo.bbs.databinding.b2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class f extends YYConstraintLayout implements com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.b, com.yy.appbase.common.helper.c {

    @Nullable
    private final com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.video.a d;

    @NotNull
    private final b2 f;
    private me.drakeet.multitype.f g;

    @NotNull
    private List<e0> h;

    @NotNull
    private final StaggeredGridLayoutManager i;

    @NotNull
    private final com.yy.appbase.common.helper.f j;

    @Nullable
    private CommonPostListView.c k;

    public static final class a extends RecyclerView.l {
        private final int a;
        private final int b;

        a() {
            this.a = w0.d(1.0f);
            this.b = w0.d(2.0f);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            int r6 = this.a;
            r2.set(r6, 0, r6, this.b);
        }
    }

    public f(@NotNull Context r5, @Nullable com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.video.a r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5);
        this.d = r6;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        b2 r9 = b2.b(r8, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Lay…TagVideoBinding::inflate)");
        this.f = r9;
        this.h = new ArrayList();
        this.i = new StaggeredGridLayoutManager(2, 1);
        long r2 = 0;
        com.yy.appbase.common.helper.f r10 = new com.yy.appbase.common.helper.f(r2, 1, null);
        this.j = r10;
        v3();
        r10.d(this);
        YYRecyclerView r11 = r9.d;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.recyclerView");
        r10.m(r11);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r12 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");
        r9 = b2.b(r12, this);
        goto L7
    }

    public static /* synthetic */ void r3(f r0, com.scwang.smartrefresh.layout.api.i r1) {
        w3(r0, r1);
    }

    public static /* synthetic */ void s3(f r0, View r1) {
        z3(r0, r1);
    }

    public static /* synthetic */ void t3(f r0, com.scwang.smartrefresh.layout.api.i r1) {
        y3(r0, r1);
    }

    private final void v3() {
        this.f.d.setLayoutManager(this.i);
        this.f.d.addItemDecoration(new a());
        me.drakeet.multitype.f r0 = new me.drakeet.multitype.f();
        this.g = r0;
        r0.y(this.h);
        me.drakeet.multitype.f r1 = this.g;
        me.drakeet.multitype.f r2 = null;
        if (r1 != null) goto L5;
        Intrinsics.x("mAdapter");
        r1 = null;
    L5:
        r1.w(BasePostInfo.class, com.yy.hiyo.bbs.bussiness.tag.tagdetail.vh.g.s.a(this.d));
        YYRecyclerView r3 = this.f.d;
        me.drakeet.multitype.f r4 = this.g;
        if (r4 != null) goto L8;
        Intrinsics.x("mAdapter");
    L9:
        r3.setAdapter(r2);
        this.f.b.L(true);
        this.f.b.R(new c(this));
        this.f.b.T(new d(this));
        this.f.c.setOnStatusClickListener(new e(this));
        this.f.c.showLoading();
        return;
    L8:
        r2 = r4;
        goto L9
    }

    private static final void w3(f r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.video.a r3 = r1.d;
        if (r3 == null) goto L6;
        r3.loadMore();
        return;
    }

    private static final void y3(f r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.video.a r3 = r1.d;
        if (r3 == null) goto L6;
        r3.refresh();
        return;
    }

    private static final void z3(f r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.f.c.showLoading();
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.video.a r2 = r0.d;
        if (r2 == null) goto L6;
        r2.refresh();
        return;
    }

    public final boolean B3() {
        return true;
    }

    public final void C3(@NotNull List<? extends e0> r4) {
        Intrinsics.checkNotNullParameter(r4, "datas");
        if ((!r4.isEmpty()) == false) goto L17;
        int r0 = 0;
        Iterator<T> r5 = r4.iterator();
    L6:
        if (r5.hasNext() == false) goto L12;
        e0 r1 = (e0) r5.next();
        if ((r1 instanceof l) == false) goto L6;
        if (((l) r1).getVideoSectionInfo() == null) goto L6;
        this.h.add(r1);
        r0 = r0 + 1;
        goto L6
    L12:
        if (r0 <= 0) goto L17;
        me.drakeet.multitype.f r6 = this.g;
        if (r6 != null) goto L16;
        Intrinsics.x("mAdapter");
        r6 = null;
    L16:
        r6.notifyItemInserted(this.h.size() - r0);
    L17:
        this.f.b.r();
    }

    public final void D3() {
        this.f.d.setAdapter(null);
    }

    @Override // com.yy.appbase.common.helper.c
    public void E3(int r3, @NotNull com.yy.appbase.common.helper.i r4) {
        Intrinsics.checkNotNullParameter(r4, "info");
        boolean r0 = false;
        if (r3 >= 0) goto L5;
    L7:
        if (r0 == true) goto L9;
        return;
    L9:
        e0 r1 = this.h.get(r3);
        CommonPostListView.c r2 = this.k;
        if (r2 == null) goto L13;
        r2.a(r3, r1, r4);
        return;
    L13:
        return;
    L5:
        if (r3 > r.o(this.h)) goto L7;
        r0 = true;
        goto L7
    }

    public final void H3(@NotNull BasePostInfo r6) {
        Intrinsics.checkNotNullParameter(r6, "postInfo");
        Iterator<T> r0 = this.h.iterator();
        int r2 = 0;
    L4:
        if (r0.hasNext() == false) goto L12;
        Object r3 = r0.next();
        int r4 = r2 + 1;
        if (r2 >= 0) goto L9;
        r.v();
    L9:
        if (Intrinsics.c((e0) r3, r6) == false) goto L11;
        this.i.scrollToPositionWithOffset(r2, 0);
    L11:
        r2 = r4;
        goto L4
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.b
    public void Ra() {
        onPageHide();
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.b
    public void Sb() {
        onPageShow();
    }

    @NotNull
    public final List<e0> getData() {
        return this.h;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void onPageHide() {
        this.j.u();
    }

    public final void onPageShow() {
        this.j.t();
    }

    public final void setData(@NotNull List<? extends e0> r3) {
        Intrinsics.checkNotNullParameter(r3, "datas");
        this.j.r();
        this.f.c.hideAllStatus();
        this.f.b.w();
        if ((!r3.isEmpty()) == false) goto L16;
        this.h.clear();
        Iterator<T> r4 = r3.iterator();
    L6:
        if (r4.hasNext() == false) goto L12;
        e0 r0 = (e0) r4.next();
        if ((r0 instanceof l) == false) goto L6;
        if (((l) r0).getVideoSectionInfo() == null) goto L6;
        this.h.add(r0);
        goto L6
    L12:
        me.drakeet.multitype.f r5 = this.g;
        if (r5 != null) goto L15;
        Intrinsics.x("mAdapter");
        r5 = null;
    L15:
        r5.notifyDataSetChanged();
        return;
    L16:
        showError();
    }

    public final void setVideoItemShowHandler(@NotNull CommonPostListView.c r2) {
        Intrinsics.checkNotNullParameter(r2, "handler");
        this.k = r2;
    }

    public final void showError() {
        this.f.c.showError();
    }

    public final void u3(@NotNull e0 r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        if ((r3 instanceof l) == true) goto L5;
        return;
    L5:
        if (((l) r3).getVideoSectionInfo() == null) goto L12;
        this.h.add(0, r3);
        me.drakeet.multitype.f r4 = this.g;
        if (r4 != null) goto L9;
        Intrinsics.x("mAdapter");
        r4 = null;
    L9:
        r4.notifyDataSetChanged();
        return;
    }
}
