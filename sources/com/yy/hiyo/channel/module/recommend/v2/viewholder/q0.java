package com.yy.hiyo.channel.module.recommend.v2.viewholder;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class q0 extends BaseVH<com.yy.hiyo.channel.module.recommend.base.bean.r> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.o d;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v2.viewholder.q0$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1478a extends BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.r, q0> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1478a(com.yy.appbase.common.event.c r1) {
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
            protected q0 q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.module.recommend.databinding.o r8 = com.yy.hiyo.channel.module.recommend.databinding.o.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                q0 r9 = new q0(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.channel.module.recommend.databinding.o.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.r, q0> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1478a(r2);
        }
    }

    static {
        f = new a(null);
    }

    public q0(@NotNull com.yy.hiyo.channel.module.recommend.databinding.o r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        this.itemView.setOnClickListener(new p0(this));
        YYTextView r5 = r4.d;
        if (r5 == null) goto L5;
        com.yy.weight.extensions.k.H(r5);
    L5:
        com.yy.weight.press.d.d(this.itemView, true);
    }

    public static /* synthetic */ void w(q0 r0, View r1) {
        x(r0, r1);
    }

    private static final void x(q0 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.hiyo.channel.module.recommend.base.bean.r r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.hiyo.channel.module.recommend.v2.common.r(r5), null, 2, null);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        y((com.yy.hiyo.channel.module.recommend.base.bean.r) r1);
    }

    public void y(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.r r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        Drawable r0 = this.d.h.getBackground();
        if ((r0 instanceof GradientDrawable) == false) goto L5;
        GradientDrawable r1 = (GradientDrawable) r0;
    L6:
        if (r1 == null) goto L8;
        r1.setColor(-1);
    L8:
        this.d.g.setText(r4.d());
        this.d.d.setText(String.valueOf(r4.s()));
        this.d.f.setText(r4.b());
        this.d.c.setUrls(kotlin.collections.r.N0(r4.r(), 3));
        com.yy.base.imageloader.g.Q(this.d.b, r4.q() + com.yy.base.utils.x1.v((com.yy.base.utils.w0.j(this.itemView.getContext()) / 2) - com.yy.base.utils.w0.d(10.0f), com.yy.base.utils.w0.d(190.0f), true));
        return;
    L5:
        r1 = null;
        goto L6
    }
}
