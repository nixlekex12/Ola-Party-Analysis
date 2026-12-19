package com.yy.hiyo.bbs.bussiness.tag.vh;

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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class q extends BaseVH<com.yy.hiyo.bbs.bussiness.tag.bean.k> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final com.yy.hiyo.bbs.databinding.u d;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.vh.q$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1166a extends BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.bean.k, q> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1166a(com.yy.appbase.common.event.c r1) {
                this.b = r1;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ void i(RecyclerView.a0 r1) {
                r((q) r1);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ void p(BaseItemBinder.ViewHolder r1) {
                r((q) r1);
            }

            @NotNull
            protected q q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.bbs.databinding.u r8 = com.yy.hiyo.bbs.databinding.u.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                q r9 = new q(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.bbs.databinding.u.c(r10, r6, false);
                goto L7
            }

            protected void r(@NotNull q r9) {
                Intrinsics.checkNotNullParameter(r9, "holder");
                super.p(r9);
                com.yy.hiyo.bbs.bussiness.tag.square.g1.a.m(r9.getData().c(), r9.getData().b(), r9.getAdapterPosition() + 1, r9.getData().h(), "1");
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.bean.k, q> a(@NotNull com.yy.appbase.common.event.c r2) {
            Intrinsics.checkNotNullParameter(r2, "eventHandlerProvider");
            return new C1166a(r2);
        }
    }

    static {
        f = new a(null);
    }

    public q(@NotNull com.yy.hiyo.bbs.databinding.u r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        this.itemView.setOnClickListener(new p(this));
    }

    public static /* synthetic */ void w(q r0, View r1) {
        x(r0, r1);
    }

    private static final void x(q r9, View r10) {
        Intrinsics.checkNotNullParameter(r9, "this$0");
        com.yy.appbase.common.event.b r11 = r9.t();
        if (r11 == null) goto L5;
        com.yy.appbase.common.event.b.a.a(r11, new com.yy.hiyo.bbs.bussiness.tag.event.d(r9.getData().h()), null, 2, null);
    L5:
        com.yy.hiyo.bbs.bussiness.tag.square.g1.a.n(r9.getData().c(), r9.getData().b(), r9.getData().h(), "1");
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        y((com.yy.hiyo.bbs.bussiness.tag.bean.k) r1);
    }

    public void y(@NotNull com.yy.hiyo.bbs.bussiness.tag.bean.k r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        com.yy.base.imageloader.g.R(this.d.b, r4.e(), R.drawable.icon_avatar_default_male);
        this.d.d.setText(r4.f());
        if (r4.i() == false) goto L5;
        this.d.c.setText(r4.d());
        return;
    L5:
        this.d.c.setText(com.yy.base.utils.x0.k(R.string.short_tips_detail_user));
    }
}
