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
import com.yy.hiyo.bbs.bussiness.tag.topcontribution.vh.k;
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
public final class h extends YYConstraintLayout implements b {

    @Nullable
    private final com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a d;

    @NotNull
    private final d2 f;
    private me.drakeet.multitype.f g;

    @NotNull
    private List<Object> h;

    public static final class a implements com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a {
        final /* synthetic */ h a;

        a(h r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a
        public void b(long r2) {
            com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a r0 = h.t3(this.a);
            if (r0 == null) goto L6;
            r0.b(r2);
            return;
        }

        @Override // com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a
        public void c(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "id");
            com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a r0 = h.t3(this.a);
            if (r0 == null) goto L6;
            r0.c(r2);
            return;
        }

        @Override // com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a
        public void d(long r2) {
            com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a r0 = h.t3(this.a);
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

    public h(@NotNull Context r3, @Nullable com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3);
        this.d = r4;
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        d2 r7 = d2.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…utionTabBinding::inflate)");
        this.f = r7;
        this.h = new ArrayList();
        u3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = d2.b(r8, this);
        goto L7
    }

    public static /* synthetic */ void r3(h r0, i r1) {
        v3(r0, r1);
    }

    public static /* synthetic */ void s3(h r0, View r1) {
        w3(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a t3(h r0) {
        return r0.d;
    }

    private final void u3() {
        this.f.d.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f.d.setHasFixedSize(true);
        me.drakeet.multitype.f r0 = new me.drakeet.multitype.f();
        this.g = r0;
        r0.y(this.h);
        me.drakeet.multitype.f r1 = this.g;
        me.drakeet.multitype.f r2 = null;
        if (r1 != null) goto L5;
        Intrinsics.x("mAdapter");
        r1 = null;
    L5:
        r1.w(String.class, l.d.a());
        me.drakeet.multitype.f r3 = this.g;
        if (r3 != null) goto L8;
        Intrinsics.x("mAdapter");
        r3 = null;
    L8:
        r3.w(com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.a.class, k.h.a(new a(this)));
        YYRecyclerView r4 = this.f.d;
        me.drakeet.multitype.f r5 = this.g;
        if (r5 != null) goto L11;
        Intrinsics.x("mAdapter");
    L12:
        r4.setAdapter(r2);
        this.f.b.L(false);
        this.f.b.R(new f(this));
        this.f.c.setOnStatusClickListener(new g(this));
        this.f.c.showLoading();
        return;
    L11:
        r2 = r5;
        goto L12
    }

    private static final void v3(h r1, i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a r3 = r1.d;
        if (r3 == null) goto L6;
        r3.loadMore();
        return;
    }

    private static final void w3(h r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.f.c.showLoading();
        com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a r2 = r0.d;
        if (r2 == null) goto L6;
        r2.refresh();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setData(@NotNull List<com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.a> r4) {
        Intrinsics.checkNotNullParameter(r4, "datas");
        this.f.c.hideAllStatus();
        if ((!r4.isEmpty()) == false) goto L8;
        this.h.clear();
        List<Object> r0 = this.h;
        String r1 = x0.k(R.string.title_updated_weekly);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.title_updated_weekly)");
        r0.add(r1);
        this.h.addAll(r4);
        me.drakeet.multitype.f r5 = this.g;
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
        this.f.c.showError();
    }

    public final void y3() {
        this.f.b.v();
    }

    public final void z3(@NotNull List<com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.a> r3) {
        Intrinsics.checkNotNullParameter(r3, "datas");
        if ((!r3.isEmpty()) == false) goto L8;
        this.h.addAll(r3);
        me.drakeet.multitype.f r0 = this.g;
        if (r0 != null) goto L7;
        Intrinsics.x("mAdapter");
        r0 = null;
    L7:
        r0.notifyItemInserted(this.h.size() - r3.size());
    L8:
        this.f.b.r();
    }
}
