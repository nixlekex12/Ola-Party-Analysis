package com.yy.hiyo.channel.module.recommend.v6.viewholder;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.ChannelLabelBox;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class a0 extends com.yy.hiyo.channel.module.recommend.v2.viewholder.d<com.yy.appbase.recommend.bean.g> {

    @NotNull
    public static final a j = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.j1 f;

    @NotNull
    private final String g;

    @NotNull
    private final ArrayList<RecycleImageView> h;

    @NotNull
    private final ArrayList<String> i;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v6.viewholder.a0$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1510a extends BaseItemBinder<com.yy.appbase.recommend.bean.g, a0> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1510a(com.yy.appbase.common.event.c r1) {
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
            protected a0 q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.module.recommend.databinding.j1 r8 = com.yy.hiyo.channel.module.recommend.databinding.j1.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                a0 r9 = new a0(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.channel.module.recommend.databinding.j1.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.appbase.recommend.bean.g, a0> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1510a(r2);
        }
    }

    static {
        j = new a(null);
    }

    public a0(@NotNull com.yy.hiyo.channel.module.recommend.databinding.j1 r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYRelativeLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0);
        this.f = r4;
        this.g = "ChannelTopChatVH";
        ArrayList<RecycleImageView> r1 = new ArrayList(5);
        this.h = r1;
        this.i = new ArrayList(5);
        this.itemView.setOnClickListener(new z(this));
        YYTextView r2 = r4.n;
        if (r2 == null) goto L5;
        com.yy.weight.extensions.k.H(r2);
    L5:
        r1.add(r4.b);
        r1.add(r4.c);
        r1.add(r4.d);
        r1.add(r4.f);
        r1.add(r4.g);
        YYTextView r5 = r4.m;
        if (r5 == null) goto L9;
        com.yy.weight.extensions.k.H(r5);
        return;
    }

    private final void A(com.yy.appbase.recommend.bean.g r8) {
        if (r8.getCardLabelId() != 0) goto L5;
    L7:
        this.f.m.setVisibility(8);
        this.f.k.setVisibility(8);
        return;
    L5:
        if (TextUtils.isEmpty(r8.getCardLabelMsg()) == true) goto L7;
        this.f.m.setVisibility(0);
        this.f.m.setText(r8.getCardLabelMsg());
        this.f.k.setVisibility(0);
        String r1 = ChannelLabelBox.a.g(r8.getCardLabelId());
        com.yy.base.imageloader.g.Q(this.f.k, CommonExtensionsKt.C(r1, 10, 0, false, 6, null));
    }

    public static /* synthetic */ void x(a0 r0, View r1) {
        y(r0, r1);
    }

    private static final void y(a0 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.appbase.recommend.bean.g r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.appbase.recommend.common.c(r5), null, 2, null);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        z((com.yy.appbase.recommend.bean.g) r1);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.viewholder.d
    public void w() {
        String r2 = ChannelLabelBox.a.g(getData().getLabel());
        com.yy.base.logger.m.l(this.g, "loadLabel newLabel: " + r2 + ' ' + getData().getName(), new Object[0]);
        com.yy.base.imageloader.g.R(this.f.i, CommonExtensionsKt.C(r2, 35, 0, false, 6, null), -1);
    }

    public void z(@NotNull com.yy.appbase.recommend.bean.g r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        super.setData(r8);
        this.i.clear();
        this.i.addAll(r8.getGirlsOnSeatAvatar());
        this.i.addAll(r8.getBoysOnSeatAvatar());
        if (this.i.isEmpty() == false) goto L5;
        this.i.add(r8.getOwnerAvatar());
    L5:
        Iterator<T> r0 = this.h.iterator();
        int r2 = 0;
    L7:
        if (r0.hasNext() == false) goto L16;
        Object r3 = r0.next();
        int r4 = r2 + 1;
        if (r2 >= 0) goto L11;
        kotlin.collections.r.v();
    L11:
        RecycleImageView r5 = (RecycleImageView) r3;
        String r6 = (String) kotlin.collections.r.k0(this.i, r2);
        if (p1.G(r6) == false) goto L14;
        r5.setVisibility(0);
        com.yy.base.imageloader.g.S(r5, r6 + x1.s(75), R.drawable.icon_avatar_default_female, com.yy.appbase.ui.utils.b.a(0));
    L15:
        r2 = r4;
        goto L7
    L14:
        r5.setVisibility(8);
        goto L15
    L16:
        this.f.l.setText(r8.getName());
        this.f.n.setText(String.valueOf(r8.getPlayerNum()));
        A(r8);
    }
}
