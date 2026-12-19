package com.yy.hiyo.channel.module.recommend.v2.viewholder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.nation.GlobalNationManager;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class n1 extends BaseVH<com.yy.hiyo.channel.module.recommend.base.bean.y0> {

    @NotNull
    public static final a h = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.h0 d;
    private final int f;

    @Nullable
    private String g;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v2.viewholder.n1$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1472a extends BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.y0, n1> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1472a(com.yy.appbase.common.event.c r1) {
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
            protected n1 q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.module.recommend.databinding.h0 r8 = com.yy.hiyo.channel.module.recommend.databinding.h0.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                n1 r9 = new n1(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.channel.module.recommend.databinding.h0.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.y0, n1> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1472a(r2);
        }
    }

    static {
        h = new a(null);
    }

    public n1(@NotNull com.yy.hiyo.channel.module.recommend.databinding.h0 r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        int r1 = (com.yy.base.utils.w0.j(this.itemView.getContext()) - com.yy.base.utils.w0.d(40.0f)) / 2;
        this.f = r1;
        r4.b.getLayoutParams().width = r1;
        this.itemView.setOnClickListener(new m1(this));
        YYTextView r5 = r4.h;
        if (r5 == null) goto L5;
        com.yy.weight.extensions.k.H(r5);
    L5:
        com.yy.weight.press.d.d(this.itemView, true);
    }

    public static /* synthetic */ void w(n1 r0, View r1) {
        x(r0, r1);
    }

    private static final void x(n1 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (com.yy.base.utils.r.e(r2.g) == true) goto L5;
        LinkedHashMap r4 = new LinkedHashMap();
        String r0 = r2.g;
        Intrinsics.e(r0);
        r4.put("live_cover_url", r0);
    L5:
        com.yy.appbase.common.event.b r5 = r2.t();
        if (r5 == null) goto L9;
        com.yy.hiyo.channel.module.recommend.base.bean.y0 r6 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r6, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r5, new com.yy.appbase.recommend.common.c(r6), null, 2, null);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        y((com.yy.hiyo.channel.module.recommend.base.bean.y0) r1);
    }

    public void y(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.y0 r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.setData(r6);
        StringBuilder r0 = new StringBuilder();
        r0.append(r6.f());
        int r1 = this.f;
        r0.append(com.yy.base.utils.x1.v(r1, r1, true));
        String r2 = r0.toString();
        this.g = r2;
        com.yy.base.imageloader.g.S(this.d.b, r2, R.drawable.ic_default_live_cover, R.drawable.ic_default_live_cover);
        if (kotlin.text.h.C(r6.getSong()) == false) goto L5;
        this.d.i.setVisibility(8);
        this.d.d.setVisibility(8);
        this.d.g.setText(r6.getName());
        this.d.g.setVisibility(0);
    L6:
        this.d.h.setText(String.valueOf(r6.getPlayerNum()));
        String r7 = r6.getOwnerCountry();
        if (r7 == null) goto L9;
        String r8 = GlobalNationManager.a.f(r7);
    L11:
        if (CommonExtensionsKt.k(r8) == false) goto L13;
        this.d.c.setVisibility(0);
        com.yy.base.imageloader.g.Q(this.d.c, r8 + com.yy.base.utils.x1.s(20));
        return;
    L13:
        this.d.c.setVisibility(8);
        return;
    L9:
        r8 = null;
        goto L11
    L5:
        this.d.i.setText(r6.getSong());
        this.d.i.setVisibility(0);
        this.d.d.setVisibility(0);
        this.d.g.setVisibility(8);
        goto L6
    }
}
