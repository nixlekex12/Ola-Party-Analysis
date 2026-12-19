package com.yy.hiyo.channel.module.recommend.friendbroadcast;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import biz.PluginType;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.base.utils.y1;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.module.recommend.databinding.t1;
import com.yy.hiyo.dyres.api.DyResLoader;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.friendbcst.PublishedItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class g extends BaseVH<PublishedItem> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final t1 d;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.friendbroadcast.g$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1437a extends BaseItemBinder<PublishedItem, g> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1437a(com.yy.appbase.common.event.c r1) {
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
            protected g q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                t1 r8 = t1.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                YYTextView r9 = r8.l;
                Intrinsics.checkNotNullExpressionValue(r9, "binding.tvName");
                com.yy.weight.extensions.k.Q(r9);
                YYTextView r10 = r8.b;
                Intrinsics.checkNotNullExpressionValue(r10, "binding.btnJoin");
                com.yy.weight.extensions.k.Q(r10);
                YYTextView r11 = r8.j;
                Intrinsics.checkNotNullExpressionValue(r11, "binding.tvAgeZodiac");
                com.yy.weight.extensions.k.R(r11);
                YYTextView r12 = r8.k;
                Intrinsics.checkNotNullExpressionValue(r12, "binding.tvContent");
                com.yy.weight.extensions.k.Q(r12);
                g r13 = new g(r8);
                r13.v(this.b);
                return r13;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r14 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r14, "from(context)");
                r8 = t1.c(r14, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<PublishedItem, g> a(@NotNull com.yy.appbase.common.event.c r2) {
            Intrinsics.checkNotNullParameter(r2, "eventHandlerProvider");
            return new C1437a(r2);
        }
    }

    public static final class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ g a;

        b(g r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable com.opensource.svgaplayer.z r1) {
            if (com.yy.appbase.util.u.j(this.a.itemView) == false) goto L5;
            return;
        L5:
            t1 r2 = this.a.A();
            if (r2 == null) goto L11;
            YYSvgaImageView r3 = r2.g;
            if (r3 == null) goto L12;
            r3.A();
            return;
        L12:
            return;
        }
    }

    static {
        f = new a(null);
    }

    public g(@NotNull t1 r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        CardView r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        this.itemView.setOnClickListener(new e(this));
        this.itemView.setOnLongClickListener(new f(this));
    }

    public static /* synthetic */ boolean w(g r0, View r1) {
        return z(r0, r1);
    }

    public static /* synthetic */ void x(g r0, View r1) {
        y(r0, r1);
    }

    private static final void y(g r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        PublishedItem r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.hiyo.channel.module.recommend.v2.common.o(r5), null, 2, null);
        return;
    }

    private static final boolean z(g r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L7;
        PublishedItem r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.hiyo.channel.module.recommend.v2.common.p(r5), null, 2, null);
        return true;
    L7:
        return true;
    }

    @NotNull
    public final t1 A() {
        return this.d;
    }

    public void B(@NotNull PublishedItem r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        super.setData(r7);
        com.yy.base.imageloader.g.K(this.d.c, r7.uinfo.avatar + x1.s(75), R.drawable.icon_default_photo);
        int r0 = com.yy.base.utils.m.e(r7.uinfo.birthday);
        if (r0 <= 0) goto L5;
        String r1 = String.valueOf(r0);
    L6:
        String r2 = x0.k(y1.b(r7.uinfo.birthday));
        this.d.j.setText(r1 + " , " + r2);
        RecycleImageView r3 = this.d.d;
        Long r4 = r7.uinfo.sex;
        if (r4 != null) goto L10;
    L12:
        int r5 = R.drawable.icon_female_full;
    L13:
        r3.setImageResource(r5);
        this.d.l.setText(r7.uinfo.nick);
        this.d.k.setText('\"' + r7.content + '\"');
        Integer r6 = r7.plugin_info.type;
        Intrinsics.checkNotNullExpressionValue(r6, "plugin_info.type");
        if (ChannelDefine.f(r6.intValue()) == false) goto L17;
        this.d.i.setBackgroundResource(R.drawable.bg_friend_broadcast_gradient_game_stroke);
        RecycleImageView r8 = this.d.f;
        int r9 = R.drawable.icon_friend_broadcast_game;
    L16:
        r8.setImageResource(r9);
        return;
    L17:
        Integer r10 = r7.plugin_info.type;
        int r11 = PluginType.PT_KTV.getValue();
        if (r10 != null) goto L21;
    L23:
        int r12 = PluginType.PT_MAKEFRIENDS.getValue();
        if (r10 != null) goto L27;
    L29:
        this.d.i.setBackgroundResource(R.drawable.bg_friend_broadcast_gradient_chat_stroke);
        r8 = this.d.f;
        r9 = R.drawable.icon_friend_broadcast_chat;
        goto L16
    L27:
        if (r10.intValue() != r12) goto L29;
        this.d.i.setBackgroundResource(R.drawable.bg_friend_broadcast_gradient_date_stroke);
        r8 = this.d.f;
        r9 = R.drawable.icon_friend_broadcast_date;
        goto L16
    L21:
        if (r10.intValue() != r11) goto L23;
        this.d.i.setBackgroundResource(R.drawable.bg_friend_broadcast_gradient_ktv_stroke);
        r8 = this.d.f;
        r9 = R.drawable.icon_friend_broadcast_ktv;
        goto L16
    L10:
        if (r4.longValue() != 1) goto L12;
        r5 = R.drawable.icon_male_full;
        goto L13
    L5:
        r1 = "";
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        super.onViewAttach();
        DyResLoader r0 = DyResLoader.a;
        YYSvgaImageView r1 = this.d.g;
        com.yy.hiyo.dyres.inner.d r2 = com.yy.hiyo.channel.module.recommend.v.h;
        Intrinsics.checkNotNullExpressionValue(r2, "broad_cast_live");
        r0.k(r1, r2, new b(this));
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        B((PublishedItem) r1);
    }
}
