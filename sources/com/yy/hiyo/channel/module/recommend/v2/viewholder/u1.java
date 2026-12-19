package com.yy.hiyo.channel.module.recommend.v2.viewholder;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.base.ChannelLabelBox;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class u1 extends d<com.yy.hiyo.channel.module.recommend.base.bean.n0> {

    @NotNull
    public static final a g = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.z f;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v2.viewholder.u1$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1483a extends BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.n0, u1> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1483a(com.yy.appbase.common.event.c r1) {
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
            protected u1 q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.module.recommend.databinding.z r8 = com.yy.hiyo.channel.module.recommend.databinding.z.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                u1 r9 = new u1(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.channel.module.recommend.databinding.z.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.n0, u1> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1483a(r2);
        }
    }

    static {
        g = new a(null);
    }

    public u1(@NotNull com.yy.hiyo.channel.module.recommend.databinding.z r3) {
        Intrinsics.checkNotNullParameter(r3, "binding");
        YYConstraintLayout r0 = r3.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0);
        this.f = r3;
        this.itemView.setOnClickListener(new t1(this));
        YYTextView r4 = r3.h;
        if (r4 == null) goto L5;
        com.yy.weight.extensions.k.H(r4);
    L5:
        com.yy.weight.press.d.d(this.itemView, true);
    }

    private final void A(com.yy.appbase.recommend.bean.h r3) {
        if (r3 != null) goto L4;
        r3 = com.yy.appbase.recommend.data.a.a.d(0);
    L4:
        this.f.j.setFillColor(r3.a());
        Drawable r0 = this.f.d.getBackground();
        if ((r0 instanceof GradientDrawable) == false) goto L7;
        GradientDrawable r1 = (GradientDrawable) r0;
    L8:
        if (r1 == null) goto L11;
        r1.setColor(r3.a());
        return;
    L11:
        return;
    L7:
        r1 = null;
        goto L8
    }

    public static /* synthetic */ void x(u1 r0, View r1) {
        y(r0, r1);
    }

    private static final void y(u1 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.hiyo.channel.module.recommend.base.bean.n0 r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.appbase.recommend.common.c(r5), null, 2, null);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        z((com.yy.hiyo.channel.module.recommend.base.bean.n0) r1);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.viewholder.d
    public void w() {
        ChannelLabelBox r0 = ChannelLabelBox.a;
        com.yy.hiyo.channel.module.recommend.base.bean.n0 r1 = getData();
        if (r1 == null) goto L5;
        int r2 = r1.getLabel();
    L6:
        String r3 = r0.g(r2);
        com.yy.base.imageloader.g.R(this.f.c, r3, -1);
        return;
    L5:
        r2 = -1;
        goto L6
    }

    public void z(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.n0 r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        this.f.g.setText(r4.getName());
        this.f.h.setText(String.valueOf(r4.getPlayerNum()));
        com.yy.base.imageloader.g.S(this.f.b, r4.e() + com.yy.base.utils.x1.s(75), R.drawable.ic_official_channel_default_icon, R.drawable.ic_official_channel_default_icon);
        this.f.i.setUrls(kotlin.collections.r.N0(r4.getAvatarList(), 3));
        w();
        A(r4.getColor());
    }
}
