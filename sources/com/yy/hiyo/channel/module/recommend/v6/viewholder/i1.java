package com.yy.hiyo.channel.module.recommend.v6.viewholder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.x1;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class i1 extends e1 {

    @NotNull
    public static final a E = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.f1 D;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v6.viewholder.i1$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1519a extends BaseItemBinder<com.yy.appbase.recommend.bean.g, i1> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1519a(com.yy.appbase.common.event.c r1) {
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
            protected i1 q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.module.recommend.databinding.f1 r8 = com.yy.hiyo.channel.module.recommend.databinding.f1.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …inflate\n                )");
                i1 r9 = new i1(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.channel.module.recommend.databinding.f1.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.appbase.recommend.bean.g, i1> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1519a(r2);
        }
    }

    public static final class b extends com.yy.appbase.callback.g {
        final /* synthetic */ i1 a;
        final /* synthetic */ com.yy.appbase.recommend.bean.g b;

        b(i1 r1, com.yy.appbase.recommend.bean.g r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
        public void onFinished() {
            if (this.a.x() == true) goto L6;
            this.a.N(this.b);
            return;
        }
    }

    static {
        E = new a(null);
    }

    public i1(@NotNull com.yy.hiyo.channel.module.recommend.databinding.f1 r3) {
        Intrinsics.checkNotNullParameter(r3, "binding");
        YYConstraintLayout r0 = r3.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0);
        this.D = r3;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v6.viewholder.e1
    protected void K() {
        RecycleImageView r0 = this.D.m;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.ivBackgroundStatic");
        com.yy.weight.extensions.k.E(r0);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v6.viewholder.e1
    public void L(@NotNull com.yy.appbase.recommend.bean.g r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.L(r3);
        this.D.i.setCallback(new b(this, r3));
        if (r3.getPluginType() != 16) goto L5;
        CircleImageView r4 = this.D.p;
        int r0 = R.drawable.icon_channel_list_room_pk_tag;
    L6:
        r4.setImageResource(r0);
        return;
    L5:
        r4 = this.D.p;
        r0 = R.drawable.icon_channel_list_inner_room_pk_tag;
        goto L6
    }

    @Override // com.yy.hiyo.channel.module.recommend.v6.viewholder.e1
    protected void N(@NotNull com.yy.appbase.recommend.bean.g r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        RecycleImageView r3 = this.D.m;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.ivBackgroundStatic");
        com.yy.weight.extensions.k.Y(r3);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v6.viewholder.e1
    protected void O(@NotNull com.yy.appbase.recommend.bean.g r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        int r1 = (int) r4.getOwnerGender();
        StringBuilder r0 = new StringBuilder();
        if (r4.getAnchorAvatar().length() != 0) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == false) goto L8;
    L11:
        String r5 = r4.getOwnerAvatar();
    L12:
        r0.append(r5);
        r0.append(x1.s(75));
        String r6 = r0.toString();
        int r3 = com.yy.appbase.ui.utils.b.a(r1);
        com.yy.base.imageloader.g.S(this.D.j, r6, r3, r3);
        return;
    L8:
        if (r4.getPking() == true) goto L11;
        r5 = r4.getAnchorAvatar();
        goto L12
    L5:
        r2 = false;
        goto L6
    }

    @Override // com.yy.hiyo.channel.module.recommend.v6.viewholder.e1
    protected void P(int r1) {
    }

    @Override // com.yy.hiyo.channel.module.recommend.v6.viewholder.e1, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        L((com.yy.appbase.recommend.bean.g) r1);
    }
}
