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
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class u extends BaseVH<com.yy.hiyo.bbs.bussiness.tag.bean.k> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final com.yy.hiyo.bbs.databinding.w d;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.vh.u$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1168a extends BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.bean.k, u> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1168a(com.yy.appbase.common.event.c r1) {
                this.b = r1;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ void i(RecyclerView.a0 r1) {
                r((u) r1);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ void p(BaseItemBinder.ViewHolder r1) {
                r((u) r1);
            }

            @NotNull
            protected u q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.bbs.databinding.w r8 = com.yy.hiyo.bbs.databinding.w.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                u r9 = new u(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.bbs.databinding.w.c(r10, r6, false);
                goto L7
            }

            protected void r(@NotNull u r9) {
                Intrinsics.checkNotNullParameter(r9, "holder");
                super.p(r9);
                com.yy.hiyo.bbs.bussiness.tag.square.g1.a.m(r9.getData().c(), r9.getData().b(), r9.getAdapterPosition() + 1, r9.getData().h(), "3");
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.bean.k, u> a(@NotNull com.yy.appbase.common.event.c r2) {
            Intrinsics.checkNotNullParameter(r2, "eventHandlerProvider");
            return new C1168a(r2);
        }
    }

    static {
        f = new a(null);
    }

    public u(@NotNull com.yy.hiyo.bbs.databinding.w r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        this.itemView.setOnClickListener(new t(this));
    }

    public static /* synthetic */ void w(u r0, View r1) {
        x(r0, r1);
    }

    private static final void x(u r9, View r10) {
        Intrinsics.checkNotNullParameter(r9, "this$0");
        com.yy.appbase.common.event.b r11 = r9.t();
        if (r11 == null) goto L5;
        com.yy.appbase.common.event.b.a.a(r11, new com.yy.hiyo.bbs.bussiness.tag.event.d(r9.getData().h()), null, 2, null);
    L5:
        com.yy.hiyo.bbs.bussiness.tag.square.g1.a.n(r9.getData().c(), r9.getData().b(), r9.getData().h(), "3");
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        y((com.yy.hiyo.bbs.bussiness.tag.bean.k) r1);
    }

    public void y(@NotNull com.yy.hiyo.bbs.bussiness.tag.bean.k r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        com.yy.base.imageloader.g.R(this.d.c, r5.e(), R.drawable.icon_avatar_default_male);
        this.d.f.setText(r5.f());
        if (r5.i() == false) goto L5;
        YYTextView r0 = this.d.d;
        String r1 = r5.d();
    L6:
        r0.setText(r1);
        if (r5.a() != null) goto L9;
    L12:
        com.yy.base.imageloader.g.P(this.d.b, R.drawable.tag_location_default);
        return;
    L9:
        if (r5.a().size() == 0) goto L12;
        com.yy.base.imageloader.g.R(this.d.b, r5.a().get(0) + com.yy.base.utils.x1.s(75), R.drawable.tag_location_default);
        return;
    L5:
        r0 = this.d.d;
        r1 = com.yy.base.utils.x0.k(R.string.short_tips_detail_user);
        goto L6
    }
}
