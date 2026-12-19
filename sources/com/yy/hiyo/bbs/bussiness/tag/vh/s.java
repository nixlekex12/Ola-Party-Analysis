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
import com.yy.appbase.ui.widget.RoundedImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class s extends BaseVH<com.yy.hiyo.bbs.bussiness.tag.bean.k> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final com.yy.hiyo.bbs.databinding.v d;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.vh.s$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1167a extends BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.bean.k, s> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1167a(com.yy.appbase.common.event.c r1) {
                this.b = r1;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ void i(RecyclerView.a0 r1) {
                r((s) r1);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ void p(BaseItemBinder.ViewHolder r1) {
                r((s) r1);
            }

            @NotNull
            protected s q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.bbs.databinding.v r8 = com.yy.hiyo.bbs.databinding.v.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                s r9 = new s(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.bbs.databinding.v.c(r10, r6, false);
                goto L7
            }

            protected void r(@NotNull s r9) {
                Intrinsics.checkNotNullParameter(r9, "holder");
                super.p(r9);
                com.yy.hiyo.bbs.bussiness.tag.square.g1.a.m(r9.getData().c(), r9.getData().b(), r9.getAdapterPosition() + 1, r9.getData().h(), "2");
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.bean.k, s> a(@NotNull com.yy.appbase.common.event.c r2) {
            Intrinsics.checkNotNullParameter(r2, "eventHandlerProvider");
            return new C1167a(r2);
        }
    }

    static {
        f = new a(null);
    }

    public s(@NotNull com.yy.hiyo.bbs.databinding.v r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        this.itemView.setOnClickListener(new r(this));
    }

    public static /* synthetic */ void w(s r0, View r1) {
        x(r0, r1);
    }

    private static final void x(s r9, View r10) {
        Intrinsics.checkNotNullParameter(r9, "this$0");
        com.yy.appbase.common.event.b r11 = r9.t();
        if (r11 == null) goto L5;
        com.yy.appbase.common.event.b.a.a(r11, new com.yy.hiyo.bbs.bussiness.tag.event.d(r9.getData().h()), null, 2, null);
    L5:
        com.yy.hiyo.bbs.bussiness.tag.square.g1.a.n(r9.getData().c(), r9.getData().b(), r9.getData().h(), "2");
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        y((com.yy.hiyo.bbs.bussiness.tag.bean.k) r1);
    }

    public void y(@NotNull com.yy.hiyo.bbs.bussiness.tag.bean.k r11) {
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.DATA);
        super.setData(r11);
        com.yy.base.imageloader.g.R(this.d.c, r11.e(), R.drawable.icon_avatar_default_male);
        this.d.i.setText(r11.f());
        if (r11.i() == false) goto L5;
        YYTextView r0 = this.d.h;
        String r1 = r11.d();
    L6:
        r0.setText(r1);
        if (r11.a() != null) goto L9;
    L21:
        this.d.b.setVisibility(8);
        return;
    L9:
        if (r11.a().size() == 0) goto L21;
        this.d.b.setVisibility(0);
        if (r11.a().size() != 1) goto L16;
        this.d.d.setVisibility(0);
        this.d.d.o(com.yy.base.utils.w0.d(3.0f), com.yy.base.utils.w0.d(3.0f), com.yy.base.utils.w0.d(3.0f), com.yy.base.utils.w0.d(3.0f));
        this.d.f.setVisibility(8);
        this.d.g.setVisibility(8);
        RoundedImageView r2 = this.d.d;
        StringBuilder r3 = new StringBuilder();
        String r12 = r11.a().get(0);
    L14:
        r3.append(r12);
        r3.append(com.yy.base.utils.x1.s(75));
        com.yy.base.imageloader.g.R(r2, r3.toString(), R.drawable.tag_location_default);
        return;
    L16:
        if (r11.a().size() != 2) goto L19;
        this.d.d.setVisibility(0);
        this.d.d.o(com.yy.base.utils.w0.d(3.0f), 0.0f, 0.0f, com.yy.base.utils.w0.d(3.0f));
        this.d.f.setVisibility(0);
        this.d.f.o(0.0f, com.yy.base.utils.w0.d(3.0f), com.yy.base.utils.w0.d(3.0f), 0.0f);
        this.d.g.setVisibility(8);
        com.yy.base.imageloader.g.R(this.d.d, r11.a().get(0) + com.yy.base.utils.x1.s(75), R.drawable.tag_location_default);
        r2 = this.d.f;
        r3 = new StringBuilder();
        r12 = r11.a().get(1);
        goto L14
    L19:
        if (r11.a().size() < 3) goto L24;
        this.d.d.setVisibility(0);
        this.d.f.setVisibility(0);
        this.d.g.setVisibility(0);
        this.d.d.o(com.yy.base.utils.w0.d(3.0f), 0.0f, 0.0f, com.yy.base.utils.w0.d(3.0f));
        this.d.f.o(0.0f, 0.0f, 0.0f, 0.0f);
        this.d.g.o(0.0f, com.yy.base.utils.w0.d(3.0f), com.yy.base.utils.w0.d(3.0f), 0.0f);
        com.yy.base.imageloader.g.R(this.d.d, r11.a().get(0) + com.yy.base.utils.x1.s(75), R.drawable.tag_location_default);
        com.yy.base.imageloader.g.R(this.d.f, r11.a().get(1) + com.yy.base.utils.x1.s(75), R.drawable.tag_location_default);
        r2 = this.d.g;
        r3 = new StringBuilder();
        r12 = r11.a().get(2);
        goto L14
    L24:
        return;
    L5:
        r0 = this.d.h;
        r1 = com.yy.base.utils.x0.k(R.string.short_tips_detail_user);
        goto L6
    }
}
