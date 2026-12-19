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
import com.yy.appbase.ui.widget.StarBarView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.weight.image.RoundImageView;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends BaseVH<com.yy.hiyo.bbs.bussiness.tag.bean.a> {

    @NotNull
    public static final a g = null;

    @NotNull
    private final com.yy.hiyo.bbs.databinding.i0 d;

    @NotNull
    private final Function1<com.yy.hiyo.bbs.bussiness.tag.bean.a, Unit> f;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.vh.b$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1148a extends BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.bean.a, b> {
            final /* synthetic */ Function1<com.yy.hiyo.bbs.bussiness.tag.bean.a, Unit> b;

            /* JADX WARN: Multi-variable type inference failed */
            C1148a(Function1<? super com.yy.hiyo.bbs.bussiness.tag.bean.a, Unit> r1) {
                this.b = r1;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ void i(RecyclerView.a0 r1) {
                r((b) r1);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ void p(BaseItemBinder.ViewHolder r1) {
                r((b) r1);
            }

            @NotNull
            protected b q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.bbs.databinding.i0 r8 = com.yy.hiyo.bbs.databinding.i0.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                return new b(r8, this.b);
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r9 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
                r8 = com.yy.hiyo.bbs.databinding.i0.c(r9, r6, false);
                goto L7
            }

            protected void r(@NotNull b r8) {
                Intrinsics.checkNotNullParameter(r8, "holder");
                super.p(r8);
                com.yy.hiyo.bbs.bussiness.tag.square.g1.a.c(r8.getData().c(), r8.getData().b(), r8.getAdapterPosition() + 1, r8.getData().h());
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.bean.a, b> a(@NotNull Function1<? super com.yy.hiyo.bbs.bussiness.tag.bean.a, Unit> r2) {
            Intrinsics.checkNotNullParameter(r2, "onCardClick");
            return new C1148a(r2);
        }
    }

    static {
        g = new a(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(@NotNull com.yy.hiyo.bbs.databinding.i0 r3, @NotNull Function1<? super com.yy.hiyo.bbs.bussiness.tag.bean.a, Unit> r4) {
        Intrinsics.checkNotNullParameter(r3, "binding");
        Intrinsics.checkNotNullParameter(r4, "onCardClick");
        YYConstraintLayout r0 = r3.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null);
        this.d = r3;
        this.f = r4;
    }

    public static /* synthetic */ void w(b r0, com.yy.hiyo.bbs.bussiness.tag.bean.a r1, View r2) {
        y(r0, r1, r2);
    }

    private static final void y(b r0, com.yy.hiyo.bbs.bussiness.tag.bean.a r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$data");
        r0.f.invoke(r1);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        x((com.yy.hiyo.bbs.bussiness.tag.bean.a) r1);
    }

    public void x(@NotNull final com.yy.hiyo.bbs.bussiness.tag.bean.a r9) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.DATA);
        super.setData(r9);
        RoundImageView r0 = this.d.h;
        if (r0 == null) goto L5;
        r0.setImageBitmap(null);
        com.yy.base.imageloader.g.Q(r0, r9.a());
    L5:
        YYConstraintLayout r1 = this.d.c;
        if (r1 == null) goto L8;
        r1.setOnClickListener(new com.yy.hiyo.bbs.bussiness.tag.vh.a(this, r9));
    L8:
        YYTextView r2 = this.d.j;
        if (r2 == null) goto L12;
        r2.setText(r9.d());
    L12:
        YYTextView r3 = this.d.d;
        boolean r4 = true;
        if (r3 == null) goto L16;
        kotlin.jvm.internal.d0 r5 = kotlin.jvm.internal.d0.a;
        String r6 = com.yy.base.utils.x0.k(R.string.desc_challenge_number);
        Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.desc_challenge_number)");
        String r7 = String.format(r6, Arrays.copyOf(new Object[]{com.yy.base.utils.s0.a.c(r9.e())}, 1));
        Intrinsics.checkNotNullExpressionValue(r7, "format(format, *args)");
        r3.setText(r7);
    L16:
        YYTextView r8 = this.d.i;
        if (r8 == null) goto L19;
        r8.setTypeface(FontUtils.b(FontUtils.FontType.HagoNumber));
        r8.setText(com.yy.base.utils.s0.a.c(r9.f()));
    L19:
        int r10 = r9.g();
        if (r10 >= 0) goto L22;
    L24:
        r4 = false;
    L25:
        if (r4 == false) goto L30;
        StarBarView r11 = this.d.f;
        if (r11 == null) goto L35;
        r11.e(r9.g(), r9.g());
        return;
    L35:
        return;
    L30:
        if (r9.g() <= 4) goto L37;
        StarBarView r12 = this.d.f;
        if (r12 == null) goto L38;
        r12.e(4, 4.0f);
        return;
    L38:
        return;
    L37:
        return;
    L22:
        if (r10 >= 5) goto L24;
        goto L24
    }
}
