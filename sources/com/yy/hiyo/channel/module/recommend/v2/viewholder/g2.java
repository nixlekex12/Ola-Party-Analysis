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
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.nation.GlobalNationManager;
import com.yy.appbase.service.ServiceManagerProxy;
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
public final class g2 extends BaseVH<com.yy.hiyo.channel.module.recommend.base.bean.y0> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.t d;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v2.viewholder.g2$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1463a extends BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.y0, g2> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1463a(com.yy.appbase.common.event.c r1) {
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
            protected g2 q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.module.recommend.databinding.t r8 = com.yy.hiyo.channel.module.recommend.databinding.t.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                g2 r9 = new g2(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.channel.module.recommend.databinding.t.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.y0, g2> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1463a(r2);
        }
    }

    static {
        f = new a(null);
    }

    public g2(@NotNull com.yy.hiyo.channel.module.recommend.databinding.t r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        this.itemView.setOnClickListener(new f2(this));
        YYTextView r5 = r4.g;
        if (r5 == null) goto L5;
        com.yy.weight.extensions.k.H(r5);
    L5:
        com.yy.weight.press.d.d(this.itemView, true);
    }

    public static /* synthetic */ void w(g2 r0, View r1) {
        x(r0, r1);
    }

    private static final void x(g2 r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (com.yy.base.utils.r.e(r3.getData().f()) == true) goto L5;
        LinkedHashMap r5 = new LinkedHashMap();
        r5.put("live_cover_url", r3.getData().f());
    L6:
        com.yy.appbase.common.event.b r0 = r3.t();
        if (r0 == null) goto L10;
        com.yy.hiyo.channel.module.recommend.base.bean.y0 r6 = r3.getData();
        Intrinsics.checkNotNullExpressionValue(r6, RemoteMessageConst.DATA);
        r0.ne(new com.yy.appbase.recommend.common.c(r6), r5);
        return;
    L10:
        return;
    L5:
        r5 = null;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        y((com.yy.hiyo.channel.module.recommend.base.bean.y0) r1);
    }

    public void y(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.y0 r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.setData(r6);
        this.d.f.setText(r6.getName());
        this.d.g.setText(String.valueOf(r6.getPlayerNum()));
        StringBuilder r0 = new StringBuilder();
        r0.append(r6.f());
        int r1 = com.yy.appbase.f.k;
        r0.append(com.yy.base.utils.x1.v(r1, r1, true));
        com.yy.base.imageloader.g.S(this.d.c, r0.toString(), R.drawable.ic_default_live_cover, R.drawable.ic_default_live_cover);
        UserInfoKS r2 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n());
        String r3 = null;
        if (r2 == null) goto L5;
        String r4 = r2.country;
    L6:
        if (r4 != null) goto L8;
        r4 = "";
    L8:
        GlobalNationManager r5 = GlobalNationManager.a;
        if (r5.k() == true) goto L11;
    L18:
        this.d.b.setVisibility(8);
        return;
    L11:
        if (com.yy.appbase.util.r.a(r4, r6.getOwnerCountry()) == false) goto L18;
        String r7 = r6.getOwnerCountry();
        if (r7 == null) goto L16;
        r3 = r5.f(r7);
    L16:
        if (CommonExtensionsKt.k(r3) == false) goto L18;
        this.d.b.setVisibility(0);
        com.yy.base.imageloader.g.Q(this.d.b, r3 + com.yy.base.utils.x1.s(20));
        return;
    L5:
        r4 = null;
        goto L6
    }
}
