package com.yy.hiyo.channel.module.recommend.v2.viewholder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class v2 extends BaseVH<com.yy.hiyo.channel.module.recommend.base.bean.e1> {

    @NotNull
    public static final a g = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.m d;

    @NotNull
    private final List<RecycleImageView> f;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v2.viewholder.v2$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1484a extends BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.e1, v2> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1484a(com.yy.appbase.common.event.c r1) {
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
            protected v2 q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.module.recommend.databinding.m r8 = com.yy.hiyo.channel.module.recommend.databinding.m.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                v2 r9 = new v2(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.channel.module.recommend.databinding.m.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.e1, v2> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1484a(r2);
        }
    }

    static {
        g = new a(null);
    }

    public v2(@NotNull com.yy.hiyo.channel.module.recommend.databinding.m r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        this.f = new ArrayList();
        this.itemView.setOnClickListener(new u2(this));
        com.yy.weight.press.d.d(this.itemView, true);
    }

    public static /* synthetic */ void w(v2 r0, View r1) {
        x(r0, r1);
    }

    private static final void x(v2 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L5;
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.hiyo.channel.module.recommend.v2.common.w0(), null, 2, null);
    L5:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "hago_matchcard_click").p("uid", String.valueOf(com.yy.appbase.account.b.n())));
    }

    private final void z(List<String> r9, List<? extends RecycleImageView> r10) {
        Iterator<T> r11 = r10.iterator();
        int r1 = 0;
    L4:
        if (r11.hasNext() == false) goto L20;
        Object r2 = r11.next();
        int r3 = r1 + 1;
        if (r1 >= 0) goto L8;
        kotlin.collections.r.v();
    L8:
        RecycleImageView r4 = (RecycleImageView) r2;
        String r5 = (String) kotlin.collections.r.k0(r9, r1);
        if (r5 != null) goto L11;
    L14:
        boolean r6 = true;
    L15:
        double r7 = Math.random();
        if (r6 == false) goto L18;
        r4.setImageResource(com.yy.appbase.ui.utils.b.a((int) (r7 * ((double) 2))));
    L19:
        r1 = r3;
        goto L4
    L18:
        com.yy.base.imageloader.g.S(r4, r5, 0, com.yy.appbase.ui.utils.b.a((int) (r7 * ((double) 2))));
        goto L19
    L11:
        if (kotlin.text.h.C(r5) == true) goto L14;
        r6 = false;
        goto L15
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        y((com.yy.hiyo.channel.module.recommend.base.bean.e1) r1);
    }

    public void y(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.e1 r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        this.f.clear();
        List<RecycleImageView> r0 = this.f;
        CircleImageView r1 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.civAvatar1");
        r0.add(r1);
        List<RecycleImageView> r2 = this.f;
        CircleImageView r3 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.civAvatar2");
        r2.add(r3);
        List<RecycleImageView> r5 = this.f;
        CircleImageView r6 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.civAvatar3");
        r5.add(r6);
        z(r4.q(), this.f);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "hago_matchcard_show").p("uid", String.valueOf(com.yy.appbase.account.b.n())));
    }
}
