package com.yy.hiyo.channel.module.recommend.v6.viewholder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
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
public final class h1 extends BaseVH<com.yy.hiyo.channel.module.recommend.base.bean.w0> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.b1 d;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v6.viewholder.h1$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1518a extends BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.w0, h1> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1518a(com.yy.appbase.common.event.c r1) {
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
            protected h1 q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.module.recommend.databinding.b1 r8 = com.yy.hiyo.channel.module.recommend.databinding.b1.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                h1 r9 = new h1(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.channel.module.recommend.databinding.b1.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.w0, h1> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1518a(r2);
        }
    }

    static {
        f = new a(null);
    }

    public h1(@NotNull com.yy.hiyo.channel.module.recommend.databinding.b1 r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        YYTextView r5 = r4.c;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.tvSubTitle");
        com.yy.weight.extensions.k.H(r5);
        com.yy.weight.press.d.d(this.itemView, true);
        this.itemView.setOnClickListener(new g1(this));
    }

    public static /* synthetic */ void w(h1 r0, View r1) {
        x(r0, r1);
    }

    private static final void x(h1 r7, View r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        com.yy.appbase.common.event.b r9 = r7.t();
        if (r9 == null) goto L6;
        com.yy.hiyo.channel.module.recommend.base.bean.w0 r0 = r7.getData();
        Intrinsics.checkNotNullExpressionValue(r0, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r9, new com.yy.hiyo.channel.module.recommend.v2.common.i0(r0, null, r7.getData(), 2, null), null, 2, null);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        y((com.yy.hiyo.channel.module.recommend.base.bean.w0) r1);
    }

    public void y(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.w0 r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.setData(r6);
        int r0 = r6.s();
        if (r0 != 2) goto L5;
        this.d.b.setImageResource(R.drawable.bg_quick_join_pick_me);
        this.d.d.setText(R.string.title_quick_join_pick_me);
        this.d.c.setText(this.itemView.getContext().getString(R.string.tips_online_number, new Object[]{Integer.valueOf(r6.h())}));
        return;
    L5:
        if (r0 == 3) goto L7;
        this.d.b.setImageResource(R.drawable.white_radius);
        this.d.d.setText("");
        this.d.c.setText("");
        return;
    L7:
        this.d.b.setImageResource(R.drawable.bg_quick_join_ktv);
        this.d.d.setText(R.string.title_quick_join_ktv);
        this.d.c.setText(R.string.short_title_quick_join);
    }
}
