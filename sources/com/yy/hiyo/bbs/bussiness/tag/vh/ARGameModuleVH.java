package com.yy.hiyo.bbs.bussiness.tag.vh;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.base.tag.Tag;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class ARGameModuleVH extends BaseVH<com.yy.hiyo.bbs.bussiness.tag.bean.b> {

    @NotNull
    public static final a j = null;

    @NotNull
    private final com.yy.hiyo.bbs.databinding.t d;

    @NotNull
    private final List<com.yy.hiyo.bbs.bussiness.tag.bean.a> f;

    @NotNull
    private final me.drakeet.multitype.f g;
    private LinearLayoutManager h;

    @NotNull
    private final Function1<com.yy.hiyo.bbs.bussiness.tag.bean.a, Unit> i;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.vh.ARGameModuleVH$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1140a extends BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.bean.b, ARGameModuleVH> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1140a(com.yy.appbase.common.event.c r1) {
                this.b = r1;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ void i(RecyclerView.a0 r1) {
                r((ARGameModuleVH) r1);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ void p(BaseItemBinder.ViewHolder r1) {
                r((ARGameModuleVH) r1);
            }

            @NotNull
            protected ARGameModuleVH q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.bbs.databinding.t r8 = com.yy.hiyo.bbs.databinding.t.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                ARGameModuleVH r9 = new ARGameModuleVH(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.bbs.databinding.t.c(r10, r6, false);
                goto L7
            }

            protected void r(@NotNull ARGameModuleVH r2) {
                Intrinsics.checkNotNullParameter(r2, "holder");
                super.p(r2);
                r2.y();
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.bean.b, ARGameModuleVH> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1140a(r2);
        }
    }

    static {
        j = new a(null);
    }

    public ARGameModuleVH(@NotNull com.yy.hiyo.bbs.databinding.t r6) {
        Intrinsics.checkNotNullParameter(r6, "binding");
        YYConstraintLayout r0 = r6.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r6;
        ArrayList r1 = new ArrayList();
        this.f = r1;
        me.drakeet.multitype.f r2 = new me.drakeet.multitype.f(r1);
        this.g = r2;
        Function1<com.yy.hiyo.bbs.bussiness.tag.bean.a, Unit> r3 = new ARGameModuleVH$mOnCardClickListener$1(this);
        this.i = r3;
        r2.w(com.yy.hiyo.bbs.bussiness.tag.bean.a.class, b.g.a(r3));
        YYRecyclerView r4 = r6.d;
        if (r4 == null) goto L5;
        LinearLayoutManager r5 = new LinearLayoutManager(r4.getContext(), 0, false);
        this.h = r5;
        r4.setLayoutManager(r5);
        r4.setAdapter(r2);
    L5:
        RecycleImageView r7 = r6.c;
        if (r7 == null) goto L9;
        r7.setOnClickListener(new c(this));
        return;
    }

    public static /* synthetic */ void w(ARGameModuleVH r0, View r1) {
        x(r0, r1);
    }

    private static final void x(ARGameModuleVH r9, View r10) {
        Intrinsics.checkNotNullParameter(r9, "this$0");
        Tag r11 = r9.getData().b();
        if (r11 == null) goto L5;
        com.yy.framework.core.v r0 = com.yy.framework.core.v.r();
        int r1 = com.yy.appbase.a.s.a;
        String r3 = r11.tid;
        Intrinsics.checkNotNullExpressionValue(r3, "it.tid");
        r0.d(r1, -1, -1, new com.yy.hiyo.bbs.base.bean.w0(r3, 10, false, 4, null));
    L5:
        com.yy.hiyo.bbs.bussiness.tag.square.g1.a.d(r9.getData().c(), r9.getData().d());
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        z((com.yy.hiyo.bbs.bussiness.tag.bean.b) r1);
    }

    public final void y() {
        LinearLayoutManager r0 = this.h;
        LinearLayoutManager r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("mLayoutManager");
        r0 = null;
    L5:
        int r2 = r0.findFirstVisibleItemPosition();
        LinearLayoutManager r3 = this.h;
        if (r3 != null) goto L8;
        Intrinsics.x("mLayoutManager");
    L9:
        int r4 = r1.findLastVisibleItemPosition();
        if (r2 >= 0) goto L12;
        return;
    L12:
        if (r4 >= this.f.size()) goto L19;
        if (r2 > r4) goto L20;
    L14:
        com.yy.hiyo.bbs.bussiness.tag.bean.a r5 = this.f.get(r2);
        int r9 = r2 + 1;
        com.yy.hiyo.bbs.bussiness.tag.square.g1.a.c(r5.c(), r5.b(), r9, r5.h());
        if (r2 == r4) goto L21;
        r2 = r9;
        goto L14
    L21:
        return;
    L20:
        return;
    L19:
        return;
    L8:
        r1 = r3;
        goto L9
    }

    public void z(@NotNull com.yy.hiyo.bbs.bussiness.tag.bean.b r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        YYTextView r0 = this.d.b;
        if (r0 == null) goto L6;
        r0.setText(r3.c());
    L6:
        this.f.clear();
        this.f.addAll(r3.a());
        this.g.notifyDataSetChanged();
    }
}
