package com.yy.hiyo.bbs.bussiness.publish.mention.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.scwang.smartrefresh.layout.api.i;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.bbs.databinding.u0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public class b extends YYFrameLayout {

    @NotNull
    private final u0 a;

    @Nullable
    private final com.yy.hiyo.bbs.bussiness.publish.mention.b b;

    @Nullable
    private com.yy.appbase.ui.adapter.d c;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.publish.mention.a d;

    public static final class a implements com.scwang.smartrefresh.layout.listener.e {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // com.scwang.smartrefresh.layout.listener.b
        public void d(@NotNull i r2) {
            Intrinsics.checkNotNullParameter(r2, "refreshLayout");
            this.a.Bc();
        }

        @Override // com.scwang.smartrefresh.layout.listener.d
        public void v0(@NotNull i r2) {
            Intrinsics.checkNotNullParameter(r2, "refreshLayout");
            this.a.Cc();
        }
    }

    public b(@Nullable com.yy.hiyo.bbs.bussiness.publish.mention.b r5, @Nullable Context r6, @Nullable com.yy.hiyo.bbs.bussiness.publish.mention.a r7) {
        super(r6);
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r2 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        u0 r9 = u0.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Lay…llowPageBinding::inflate)");
        this.a = r9;
        this.b = r5;
        this.d = r7;
        jc();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r10 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = u0.c(r10, this, true);
        goto L7
    }

    public static /* synthetic */ void gc(b r0, View r1) {
        lc(r0, r1);
    }

    private final void jc() {
        this.a.d.U(new a(this));
        this.a.f.setOnStatusClickListener(new com.yy.hiyo.bbs.bussiness.publish.mention.ui.a(this));
        this.a.c.setLayoutManager(new LinearLayoutManager(getContext()));
        com.yy.appbase.ui.adapter.d r0 = new com.yy.appbase.ui.adapter.d();
        this.c = r0;
        r0.w(com.yy.hiyo.bbs.bussiness.publish.mention.data.b.class, g.c.a(this.d));
        com.yy.appbase.ui.adapter.d r1 = this.c;
        if (r1 == null) goto L5;
        r1.w(com.yy.hiyo.bbs.bussiness.publish.mention.data.a.class, e.c.a(this.d));
    L5:
        this.a.c.setAdapter(this.c);
    }

    private static final void lc(b r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Ec();
    }

    public final void Ac() {
        this.a.f.showNetworkError();
    }

    public final void Bc() {
        com.yy.hiyo.bbs.bussiness.publish.mention.b r0 = this.b;
        if (r0 == null) goto L6;
        r0.loadMore();
        return;
    }

    public final void Cc() {
        com.yy.hiyo.bbs.bussiness.publish.mention.b r0 = this.b;
        if (r0 == null) goto L6;
        r0.request();
        return;
    }

    public final void Ec() {
        com.yy.hiyo.bbs.bussiness.publish.mention.b r0 = this.b;
        if (r0 == null) goto L6;
        r0.request();
        return;
    }

    public final void O6() {
        this.a.f.showLoading();
    }

    @Nullable
    public final com.yy.hiyo.bbs.bussiness.publish.mention.b getPresenter() {
        return this.b;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void hc(@NotNull List<Object> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        com.yy.appbase.ui.adapter.d r0 = this.c;
        if (r0 == null) goto L6;
        r0.z(r2);
        return;
    }

    public final void l5() {
        this.a.f.showError();
    }

    public final void mc(boolean r2) {
        this.a.d.K(r2);
    }

    public final void pc(boolean r2) {
        this.a.d.L(r2);
    }

    public final void qc() {
        this.a.d.w();
    }

    public final void setCountVisible(int r2) {
        this.a.g.setVisibility(r2);
    }

    public final void setData(@NotNull List<Object> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        com.yy.appbase.ui.adapter.d r0 = this.c;
        if (r0 == null) goto L6;
        r0.A(r2);
        return;
    }

    public final void uc() {
        this.a.f.hideAllStatus();
    }

    public final void wc() {
        this.a.d.r();
    }

    public final void xc() {
        this.a.f.showNoData();
    }
}
