package com.yy.hiyo.bbs.bussiness.tag.vh;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class w3 extends BaseVH<com.yy.hiyo.bbs.bussiness.tag.bean.x> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final com.yy.hiyo.bbs.databinding.e2 d;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.vh.w3$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1169a extends BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.bean.x, w3> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1169a(com.yy.appbase.common.event.c r1) {
                this.b = r1;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @NotNull
            protected w3 q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.bbs.databinding.e2 r8 = com.yy.hiyo.bbs.databinding.e2.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                w3 r9 = new w3(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.bbs.databinding.e2.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.bean.x, w3> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1169a(r2);
        }
    }

    static {
        f = new a(null);
    }

    public w3(@NotNull com.yy.hiyo.bbs.databinding.e2 r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        this.itemView.setOnClickListener(new v3(this));
        com.yy.weight.press.d.d(this.itemView, true);
    }

    public static /* synthetic */ void w(w3 r0, View r1) {
        x(r0, r1);
    }

    private static final void x(w3 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.hiyo.bbs.bussiness.tag.event.r(r2.getData().b()), null, 2, null);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        super.onViewAttach();
        com.yy.hiyo.bbs.b1.a.u1(getData().b().a());
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        y((com.yy.hiyo.bbs.bussiness.tag.bean.x) r1);
    }

    public void y(@NotNull com.yy.hiyo.bbs.bussiness.tag.bean.x r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        if (r5.a() == false) goto L5;
        this.d.c.setVisibility(0);
        this.d.g.setVisibility(8);
        this.d.f.setVisibility(8);
        this.d.d.setVisibility(0);
    L6:
        com.yy.base.imageloader.g.Q(this.d.b, r5.b().b() + com.yy.base.utils.x1.v(com.yy.base.utils.w0.d(120.0f), com.yy.base.utils.w0.d(40.0f), true));
        this.d.d.setText(r5.b().c());
        this.d.f.setText(r5.b().c());
        return;
    L5:
        this.d.c.setVisibility(8);
        this.d.g.setVisibility(0);
        this.d.f.setVisibility(0);
        this.d.d.setVisibility(8);
        goto L6
    }
}
