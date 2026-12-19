package com.yy.hiyo.channel.module.recommend.v6.viewholder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.Group;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.module.recommend.v6.data.ChannelGuideTextProvider;
import com.yy.hiyo.channel.module.recommend.v6.widget.PartialCircleImageView;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.NiceImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ChannelGuidanceVH extends BaseVH<com.yy.appbase.recommend.bean.e> {

    @NotNull
    public static final a h = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.n0 d;

    @NotNull
    private final kotlin.j f;

    @NotNull
    private final List<RecycleImageView> g;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v6.viewholder.ChannelGuidanceVH$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1500a extends BaseItemBinder<com.yy.appbase.recommend.bean.e, ChannelGuidanceVH> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1500a(com.yy.appbase.common.event.c r1) {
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
            protected ChannelGuidanceVH q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.module.recommend.databinding.n0 r8 = com.yy.hiyo.channel.module.recommend.databinding.n0.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                ChannelGuidanceVH r9 = new ChannelGuidanceVH(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.channel.module.recommend.databinding.n0.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.appbase.recommend.bean.e, ChannelGuidanceVH> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1500a(r2);
        }
    }

    static {
        h = new a(null);
    }

    public ChannelGuidanceVH(@NotNull com.yy.hiyo.channel.module.recommend.databinding.n0 r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        YYTextView r5 = r4.B;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.tvTitle");
        com.yy.weight.extensions.k.I(r5);
        View r6 = this.itemView;
        com.yy.weight.press.d.b r1 = new com.yy.weight.press.d.b();
        r1.a = com.yy.hiyo.channel.module.recommend.base.a.a.a();
        Unit r2 = Unit.a;
        com.yy.weight.press.d.e(r6, true, r1);
        this.itemView.setOnClickListener(new n(this));
        this.f = kotlin.k.b(new ChannelGuidanceVH$avatars$2(this));
        this.g = new ArrayList();
    }

    private final List<String> A() {
        return (List) this.f.getValue();
    }

    private final void C(List<? extends RecycleImageView> r9) {
        Iterator<T> r10 = r9.iterator();
        int r1 = 0;
    L4:
        if (r10.hasNext() == false) goto L20;
        Object r2 = r10.next();
        int r3 = r1 + 1;
        if (r1 >= 0) goto L8;
        kotlin.collections.r.v();
    L8:
        RecycleImageView r4 = (RecycleImageView) r2;
        String r5 = (String) kotlin.collections.r.k0(A(), r1);
        if (r5 != null) goto L11;
    L14:
        boolean r6 = true;
    L16:
        if (r6 == false) goto L18;
        r4.setImageResource(com.yy.appbase.ui.utils.b.a((int) (Math.random() * ((double) 2))));
    L19:
        r1 = r3;
        goto L4
    L18:
        com.yy.base.imageloader.g.S(r4, r5 + x1.s(75), 0, com.yy.appbase.ui.utils.b.a((int) (Math.random() * ((double) 2))));
        goto L19
    L11:
        if (kotlin.text.h.C(r5) == true) goto L14;
        r6 = false;
        goto L16
    }

    private final void D(com.yy.appbase.recommend.bean.e r6) {
        this.g.clear();
        int r7 = r6.a();
        if (r7 != 2) goto L5;
        Group r8 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.groupCircleAvatar");
        com.yy.weight.extensions.k.E(r8);
        Group r9 = this.d.j;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.groupRoundAvatar");
        com.yy.weight.extensions.k.Y(r9);
        Group r10 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.groupChatAvatar");
        com.yy.weight.extensions.k.E(r10);
        Group r11 = this.d.i;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.groupMultiVideo");
        com.yy.weight.extensions.k.E(r11);
        DyResLoader r12 = DyResLoader.a;
        NiceImageView r0 = this.d.s;
        com.yy.hiyo.dyres.inner.d r1 = com.yy.hiyo.channel.module.recommend.v.l;
        Intrinsics.checkNotNullExpressionValue(r1, "cover_draw_and_guess");
        r12.f(r0, r1);
        NiceImageView r2 = this.d.t;
        com.yy.hiyo.dyres.inner.d r3 = com.yy.hiyo.channel.module.recommend.v.m;
        Intrinsics.checkNotNullExpressionValue(r3, "cover_undercover");
        r12.f(r2, r3);
        NiceImageView r4 = this.d.u;
        com.yy.hiyo.dyres.inner.d r5 = com.yy.hiyo.channel.module.recommend.v.k;
        Intrinsics.checkNotNullExpressionValue(r5, "cover_bocai");
        r12.f(r4, r5);
        return;
    L5:
        if (r7 != 5) goto L7;
        Group r13 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.groupCircleAvatar");
        com.yy.weight.extensions.k.E(r13);
        Group r14 = this.d.j;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.groupRoundAvatar");
        com.yy.weight.extensions.k.Y(r14);
        Group r15 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.groupChatAvatar");
        com.yy.weight.extensions.k.E(r15);
        Group r16 = this.d.i;
        Intrinsics.checkNotNullExpressionValue(r16, "binding.groupMultiVideo");
        com.yy.weight.extensions.k.E(r16);
        List<RecycleImageView> r17 = this.g;
        NiceImageView r18 = this.d.s;
        Intrinsics.checkNotNullExpressionValue(r18, "binding.nivAvatar1");
        r17.add(r18);
        List<RecycleImageView> r19 = this.g;
        NiceImageView r20 = this.d.t;
        Intrinsics.checkNotNullExpressionValue(r20, "binding.nivAvatar2");
        r19.add(r20);
        List<RecycleImageView> r21 = this.g;
        RecycleImageView r22 = this.d.u;
        String r23 = "binding.nivAvatar3";
    L16:
        Intrinsics.checkNotNullExpressionValue(r22, r23);
        r21.add(r22);
        C(this.g);
        return;
    L7:
        if (r7 != 12) goto L9;
        Group r24 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r24, "binding.groupCircleAvatar");
        com.yy.weight.extensions.k.E(r24);
        Group r25 = this.d.j;
        Intrinsics.checkNotNullExpressionValue(r25, "binding.groupRoundAvatar");
        com.yy.weight.extensions.k.E(r25);
        Group r26 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r26, "binding.groupChatAvatar");
        com.yy.weight.extensions.k.E(r26);
        Group r27 = this.d.i;
        Intrinsics.checkNotNullExpressionValue(r27, "binding.groupMultiVideo");
        com.yy.weight.extensions.k.Y(r27);
        List<RecycleImageView> r28 = this.g;
        NiceImageView r29 = this.d.n;
        Intrinsics.checkNotNullExpressionValue(r29, "binding.ivAvatar1");
        r28.add(r29);
        List<RecycleImageView> r30 = this.g;
        NiceImageView r31 = this.d.o;
        Intrinsics.checkNotNullExpressionValue(r31, "binding.ivAvatar2");
        r30.add(r31);
        r21 = this.g;
        r22 = this.d.p;
        r23 = "binding.ivAvatar3";
        goto L16
    L9:
        if (r7 != 9) goto L11;
    L13:
        Group r32 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r32, "binding.groupCircleAvatar");
        com.yy.weight.extensions.k.Y(r32);
        Group r33 = this.d.j;
        Intrinsics.checkNotNullExpressionValue(r33, "binding.groupRoundAvatar");
        com.yy.weight.extensions.k.E(r33);
        Group r34 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r34, "binding.groupChatAvatar");
        com.yy.weight.extensions.k.E(r34);
        Group r35 = this.d.i;
        Intrinsics.checkNotNullExpressionValue(r35, "binding.groupMultiVideo");
        com.yy.weight.extensions.k.E(r35);
        List<RecycleImageView> r36 = this.g;
        CircleImageView r37 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r37, "binding.civAvatar1");
        r36.add(r37);
        List<RecycleImageView> r38 = this.g;
        CircleImageView r39 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r39, "binding.civAvatar2");
        r38.add(r39);
        r21 = this.g;
        r22 = this.d.f;
        r23 = "binding.civAvatar3";
        goto L16
    L11:
        if (r7 == 10) goto L13;
        Group r40 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r40, "binding.groupCircleAvatar");
        com.yy.weight.extensions.k.E(r40);
        Group r41 = this.d.j;
        Intrinsics.checkNotNullExpressionValue(r41, "binding.groupRoundAvatar");
        com.yy.weight.extensions.k.E(r41);
        Group r42 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r42, "binding.groupChatAvatar");
        com.yy.weight.extensions.k.Y(r42);
        Group r43 = this.d.i;
        Intrinsics.checkNotNullExpressionValue(r43, "binding.groupMultiVideo");
        com.yy.weight.extensions.k.E(r43);
        List<RecycleImageView> r44 = this.g;
        PartialCircleImageView r45 = this.d.v;
        Intrinsics.checkNotNullExpressionValue(r45, "binding.pivAvatar1");
        r44.add(r45);
        List<RecycleImageView> r46 = this.g;
        PartialCircleImageView r47 = this.d.w;
        Intrinsics.checkNotNullExpressionValue(r47, "binding.pivAvatar2");
        r46.add(r47);
        r21 = this.g;
        r22 = this.d.x;
        r23 = "binding.pivAvatar3";
        goto L16
    }

    public static /* synthetic */ void w(ChannelGuidanceVH r0, View r1) {
        x(r0, r1);
    }

    private static final void x(ChannelGuidanceVH r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.appbase.recommend.bean.e r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.hiyo.channel.module.recommend.v2.common.e(r5), null, 2, null);
        return;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.common.b y(ChannelGuidanceVH r0) {
        return r0.z();
    }

    private final com.yy.hiyo.channel.common.b z() {
        return (com.yy.hiyo.channel.common.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.common.b.class);
    }

    public void B(@NotNull com.yy.appbase.recommend.bean.e r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        int r0 = r5.a();
        int r2 = R.drawable.bg_recommend_multivideo_gradient;
        int r3 = R.color.color_9586ff;
        if (r0 != 2) goto L5;
        int r1 = R.string.title_party_card_game;
        r3 = R.color.color_fbb949;
        r2 = R.drawable.bg_recommend_game_gradient;
    L18:
        this.d.q.setBackgroundResource(r2);
        this.d.B.setText(r1);
        this.d.A.setText(ChannelGuideTextProvider.a.a(r5.a()));
        this.d.B.setTextColor(ContextCompat.getColor(this.itemView.getContext(), r3));
        this.d.A.setTextColor(ContextCompat.getColor(this.itemView.getContext(), r3));
        D(r5);
        return;
    L5:
        if (r0 != 5) goto L7;
        r1 = R.string.title_party_card_radio;
        goto L18
    L7:
        if (r0 != 12) goto L9;
        r1 = R.string.party_card_multi_video_name;
        goto L18
    L9:
        if (r0 != 9) goto L11;
        r1 = R.string.title_party_card_date;
        r3 = R.color.color_ff85a5;
        r2 = R.drawable.bg_recommend_date_gradient;
        goto L18
    L11:
        if (r0 == 10) goto L13;
        r1 = R.string.title_party_card_chat;
        r3 = R.color.color_38d08d;
        r2 = R.drawable.bg_recommend_chat_gradient;
        goto L18
    L13:
        r1 = R.string.title_party_card_ktv;
        r3 = R.color.color_4d95ff;
        r2 = R.drawable.bg_recommend_ktv_gradient;
        goto L18
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        B((com.yy.appbase.recommend.bean.e) r1);
    }
}
