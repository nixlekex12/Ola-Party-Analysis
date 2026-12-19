package com.yy.hiyo.bbs.bussiness.tag.vh;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.weight.image.RoundImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class o0 extends BaseVH<com.yy.hiyo.bbs.bussiness.tag.bean.z> {

    @NotNull
    public static final a j = null;

    @NotNull
    private final com.yy.hiyo.bbs.databinding.j0 d;

    @NotNull
    private final Function1<TagBean, Unit> f;

    @NotNull
    private final RoundImageView g;

    @NotNull
    private final YYTextView h;

    @NotNull
    private final YYTextView i;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.vh.o0$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1162a extends BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.bean.z, o0> {
            final /* synthetic */ Function1<TagBean, Unit> b;

            /* JADX WARN: Multi-variable type inference failed */
            C1162a(Function1<? super TagBean, Unit> r1) {
                this.b = r1;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ void i(RecyclerView.a0 r1) {
                r((o0) r1);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ void p(BaseItemBinder.ViewHolder r1) {
                r((o0) r1);
            }

            @NotNull
            protected o0 q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.bbs.databinding.j0 r8 = com.yy.hiyo.bbs.databinding.j0.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                return new o0(r8, this.b);
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r9 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
                r8 = com.yy.hiyo.bbs.databinding.j0.c(r9, r6, false);
                goto L7
            }

            protected void r(@NotNull o0 r4) {
                Intrinsics.checkNotNullParameter(r4, "holder");
                super.p(r4);
                com.yy.hiyo.bbs.bussiness.tag.square.g1 r0 = com.yy.hiyo.bbs.bussiness.tag.square.g1.a;
                String r1 = com.yy.base.utils.x0.k(R.string.title_bbs_tag_module);
                Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.title_bbs_tag_module)");
                r0.j(r1, r4.getData().a().getToken(), r4.getData().a().getMId());
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.bean.z, o0> a(@NotNull Function1<? super TagBean, Unit> r2) {
            Intrinsics.checkNotNullParameter(r2, "onTagClick");
            return new C1162a(r2);
        }
    }

    static {
        j = new a(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public o0(@NotNull com.yy.hiyo.bbs.databinding.j0 r3, @NotNull Function1<? super TagBean, Unit> r4) {
        Intrinsics.checkNotNullParameter(r3, "binding");
        Intrinsics.checkNotNullParameter(r4, "onTagClick");
        YYConstraintLayout r0 = r3.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null);
        this.d = r3;
        this.f = r4;
        RoundImageView r5 = r3.b;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.cover");
        this.g = r5;
        YYTextView r6 = r3.d;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.title");
        this.h = r6;
        YYTextView r7 = r3.c;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.numberPost");
        this.i = r7;
    }

    public static /* synthetic */ void w(o0 r0, TagBean r1, View r2) {
        z(r0, r1, r2);
    }

    private final String x(long r2) {
        return com.yy.base.utils.s0.a.c(r2);
    L4:
        e = move-exception;
        com.yy.base.logger.m.e("CardTagVH", e);
        return "";
    }

    private static final void z(o0 r0, TagBean r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$this_apply");
        r0.f.invoke(r1);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        y((com.yy.hiyo.bbs.bussiness.tag.bean.z) r1);
    }

    public void y(@NotNull com.yy.hiyo.bbs.bussiness.tag.bean.z r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        super.setData(r7);
        final TagBean r0 = r7.a();
        RoundImageView r1 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.cover");
        com.yy.weight.extensions.k.t(r1, r0.getMImage() + r7.b(), R.drawable.bba_tag_cover_default);
        this.d.d.setText('#' + r0.getMText());
        this.d.c.setText(CommonExtensionsKt.e(R.string.tips_hot_tag_post_count, new String[]{x(Math.max((long) r0.getUseCount(), r0.getPostCount()))}));
        this.itemView.setOnClickListener(new n0(this, r0));
    }
}
