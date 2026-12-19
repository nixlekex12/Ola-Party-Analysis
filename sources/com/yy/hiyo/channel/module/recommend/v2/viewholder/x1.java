package com.yy.hiyo.channel.module.recommend.v2.viewholder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.hiyo.channel.base.ChannelLabelBox;
import com.yy.hiyo.channel.module.recommend.v2.widget.AbstractCardView;
import com.yy.hiyo.channel.module.recommend.v2.widget.BigCardView;
import com.yy.hiyo.channel.module.recommend.v6.viewholder.BaseAnimatableVH;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class x1 extends BaseAnimatableVH<com.yy.hiyo.channel.module.recommend.base.bean.o0> implements b1 {

    @NotNull
    public static final a m = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.a0 h;
    private final int i;
    private final int j;
    private final float k;
    private final float l;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v2.viewholder.x1$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1485a extends BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.o0, x1> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1485a(com.yy.appbase.common.event.c r1) {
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
            protected x1 q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.module.recommend.databinding.a0 r8 = com.yy.hiyo.channel.module.recommend.databinding.a0.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …                        )");
                x1 r9 = new x1(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.channel.module.recommend.databinding.a0.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.o0, x1> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1485a(r2);
        }
    }

    static {
        m = new a(null);
    }

    public x1(@NotNull com.yy.hiyo.channel.module.recommend.databinding.a0 r7) {
        Intrinsics.checkNotNullParameter(r7, "binding");
        YYConstraintLayout r0 = r7.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0);
        this.h = r7;
        int r1 = com.yy.base.utils.w0.d(15.0f);
        this.i = r1;
        int r2 = com.yy.base.utils.w0.d(3.0f);
        this.j = r2;
        this.k = 0.58358663f;
        this.l = 0.41641337f;
        View r4 = this.itemView;
        float r3 = (com.yy.base.utils.w0.j(r4.getContext()) - (r1 * 2)) - r2;
        int r5 = (int) (0.58358663f * r3);
        int r6 = (int) (r3 * 0.41641337f);
        r7.b.getLayoutParams().width = r5;
        r7.c.getLayoutParams().width = r6;
        r7.d.getLayoutParams().width = r6;
        r4.setOnClickListener(new w1());
    }

    public static /* synthetic */ void G(x1 r0, com.yy.appbase.recommend.bean.c r1, com.yy.hiyo.channel.module.recommend.base.bean.o0 r2, View r3) {
        K(r0, r1, r2, r3);
    }

    public static /* synthetic */ void H(View r0) {
        I(r0);
    }

    private static final void I(View r0) {
    }

    private final void J(AbstractCardView r2, final com.yy.appbase.recommend.bean.c r3, final com.yy.hiyo.channel.module.recommend.base.bean.o0 r4) {
        com.yy.weight.extensions.k.Y(r2);
        if ((r3 instanceof com.yy.appbase.recommend.bean.f) == false) goto L5;
        r2.r3((com.yy.appbase.recommend.bean.f) r3);
    L5:
        r2.setOnClickListener(new v1(this, r3, r4));
    }

    private static final void K(x1 r0, com.yy.appbase.recommend.bean.c r1, com.yy.hiyo.channel.module.recommend.base.bean.o0 r2, View r3) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$data");
        Intrinsics.checkNotNullParameter(r2, "$group");
        com.yy.appbase.common.event.b r4 = r0.t();
        if (r4 == null) goto L6;
        com.yy.hiyo.channel.module.recommend.v2.common.m r5 = new com.yy.hiyo.channel.module.recommend.v2.common.m(r1);
        r5.c(r2);
        com.yy.appbase.common.event.b.a.a(r4, r5, null, 2, null);
        return;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v6.viewholder.BaseAnimatableVH
    public void A() {
        BigCardView r0 = this.h.b;
        if (r0 == null) goto L6;
        r0.B3();
        return;
    }

    public void L(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.o0 r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.setData(r6);
        Iterator<T> r0 = r6.a().iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L20;
        Object r2 = r0.next();
        int r3 = r1 + 1;
        if (r1 >= 0) goto L8;
        kotlin.collections.r.v();
    L8:
        com.yy.appbase.recommend.bean.c r4 = (com.yy.appbase.recommend.bean.c) r2;
        if (r1 != 0) goto L11;
        AbstractCardView r5 = this.h.b;
        String r7 = "binding.bigCardView";
    L18:
        Intrinsics.checkNotNullExpressionValue(r5, r7);
        J(r5, r4, r6);
    L19:
        r1 = r3;
        goto L4
    L11:
        if (r1 != 1) goto L13;
        this.h.c.u3(R.drawable.bg_official_recommend_small_card_cover_yellow);
        this.h.c.t3(R.drawable.bg_official_recommend_small_card_avatar_yellow);
        r5 = this.h.c;
        r7 = "binding.smallCardView1";
        goto L18
    L13:
        if (r1 != 2) goto L19;
        this.h.d.u3(R.drawable.bg_official_recommend_small_card_cover_green);
        this.h.d.t3(R.drawable.bg_official_recommend_small_card_avatar_green);
        r5 = this.h.d;
        r7 = "binding.smallCardView2";
        goto L18
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.viewholder.b1
    public int getItemCount() {
        return 3;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.viewholder.b1
    @Nullable
    public View k(int r2) {
        if (r2 == 0) goto L11;
        if (r2 == 1) goto L14;
        if (r2 == 2) goto L13;
        return null;
    L13:
        return this.h.d;
    L14:
        return this.h.c;
    L11:
        return this.h.b;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        L((com.yy.hiyo.channel.module.recommend.base.bean.o0) r1);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.viewholder.d
    public void w() {
        com.yy.hiyo.channel.module.recommend.base.bean.o0 r0 = getData();
        String r1 = null;
        if (r0 == null) goto L7;
        List<com.yy.appbase.recommend.bean.c> r2 = r0.a();
        if (r2 == null) goto L7;
        com.yy.appbase.recommend.bean.c r3 = (com.yy.appbase.recommend.bean.c) kotlin.collections.r.j0(r2);
    L9:
        if ((r3 instanceof com.yy.appbase.recommend.bean.f) == false) goto L11;
        com.yy.appbase.recommend.bean.f r4 = (com.yy.appbase.recommend.bean.f) r3;
    L12:
        ChannelLabelBox r5 = ChannelLabelBox.a;
        if (r4 == null) goto L15;
        int r6 = r4.b();
    L16:
        String r7 = r5.g(r6);
        BigCardView r8 = this.h.b;
        if (r4 == null) goto L19;
        r1 = r4.a();
    L19:
        r8.z3(r7, r1);
        return;
    L15:
        r6 = -1;
        goto L16
    L11:
        r4 = null;
    L7:
        r3 = null;
        goto L9
    }

    @Override // com.yy.hiyo.channel.module.recommend.v6.viewholder.BaseAnimatableVH
    public void z() {
        BigCardView r0 = this.h.b;
        if (r0 == null) goto L6;
        r0.w3();
        return;
    }
}
