package com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.live.party.R;
import com.scwang.smartrefresh.layout.api.i;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.utils.x0;
import com.yy.hiyo.bbs.bussiness.tag.topcontribution.vh.l;
import com.yy.hiyo.bbs.databinding.d2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class e extends YYConstraintLayout implements b {
    private int d;

    @Nullable
    private final com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a f;

    @NotNull
    private final d2 g;
    private me.drakeet.multitype.f h;

    @NotNull
    private List<Object> i;

    public static final class a implements com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a {
        final /* synthetic */ e a;

        a(e r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a
        public void b(long r2) {
            com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a r0 = e.t3(this.a);
            if (r0 == null) goto L6;
            r0.b(r2);
            return;
        }

        @Override // com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a
        public void c(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "id");
            com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a r0 = e.t3(this.a);
            if (r0 == null) goto L6;
            r0.c(r2);
            return;
        }

        @Override // com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a
        public void d(long r2) {
            com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a r0 = e.t3(this.a);
            if (r0 == null) goto L6;
            r0.d(r2);
            return;
        }

        @Override // com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a
        public void loadMore() {
        }

        @Override // com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a
        public void refresh() {
        }
    }

    public e(@NotNull Context r3, int r4, @Nullable com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3);
        this.d = r4;
        this.f = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        d2 r8 = d2.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…utionTabBinding::inflate)");
        this.g = r8;
        this.i = new ArrayList();
        u3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = d2.b(r9, this);
        goto L7
    }

    public static /* synthetic */ void r3(e r0, View r1) {
        w3(r0, r1);
    }

    public static /* synthetic */ void s3(e r0, i r1) {
        v3(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a t3(e r0) {
        return r0.f;
    }

    private final void u3() {
        this.g.d.setLayoutManager(new LinearLayoutManager(getContext()));
        me.drakeet.multitype.f r0 = new me.drakeet.multitype.f();
        this.h = r0;
        r0.y(this.i);
        me.drakeet.multitype.f r1 = this.h;
        me.drakeet.multitype.f r2 = null;
        if (r1 != null) goto L5;
        Intrinsics.x("mAdapter");
        r1 = null;
    L5:
        r1.w(String.class, l.d.a());
        me.drakeet.multitype.f r3 = this.h;
        if (r3 != null) goto L8;
        Intrinsics.x("mAdapter");
        r3 = null;
    L8:
        r3.w(com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.b.class, com.yy.hiyo.bbs.bussiness.tag.topcontribution.vh.i.p.a(this.d, new a(this)));
        YYRecyclerView r4 = this.g.d;
        me.drakeet.multitype.f r5 = this.h;
        if (r5 != null) goto L11;
        Intrinsics.x("mAdapter");
    L12:
        r4.setAdapter(r2);
        this.g.b.L(false);
        this.g.b.R(new c(this));
        this.g.c.setOnStatusClickListener(new d(this));
        this.g.c.showLoading();
        return;
    L11:
        r2 = r5;
        goto L12
    }

    private static final void v3(e r1, i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a r3 = r1.f;
        if (r3 == null) goto L6;
        r3.loadMore();
        return;
    }

    private static final void w3(e r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.g.c.showLoading();
        com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a r2 = r0.f;
        if (r2 == null) goto L6;
        r2.refresh();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setData(@NotNull List<com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.b> r4) {
        Intrinsics.checkNotNullParameter(r4, "datas");
        this.g.c.hideAllStatus();
        if ((!r4.isEmpty()) == false) goto L8;
        this.i.clear();
        List<Object> r0 = this.i;
        String r1 = x0.k(R.string.title_updated_weekly);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.title_updated_weekly)");
        r0.add(r1);
        this.i.addAll(r4);
        me.drakeet.multitype.f r5 = this.h;
        if (r5 != null) goto L7;
        Intrinsics.x("mAdapter");
        r5 = null;
    L7:
        r5.notifyDataSetChanged();
        return;
    L8:
        showError();
    }

    public final void showError() {
        this.g.c.showError();
    }

    public final void y3() {
        this.g.b.K(false);
        this.g.b.v();
    }

    public final void z3(@NotNull List<com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.b> r3) {
        Intrinsics.checkNotNullParameter(r3, "datas");
        if ((!r3.isEmpty()) == false) goto L8;
        this.i.addAll(r3);
        me.drakeet.multitype.f r0 = this.h;
        if (r0 != null) goto L7;
        Intrinsics.x("mAdapter");
        r0 = null;
    L7:
        r0.notifyItemInserted(this.i.size() - r3.size());
    L8:
        this.g.b.r();
    }
}
