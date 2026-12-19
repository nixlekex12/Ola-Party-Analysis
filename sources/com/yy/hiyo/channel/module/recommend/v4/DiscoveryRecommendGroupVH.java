package com.yy.hiyo.channel.module.recommend.v4;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.extensions.ViewExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.bean.ChannelJoinStatus;
import com.yy.hiyo.channel.base.service.certification.CertificationItem;
import com.yy.hiyo.channel.module.recommend.databinding.n1;
import com.yy.weight.image.RoundImageView;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class DiscoveryRecommendGroupVH extends BaseVH<com.yy.appbase.recommend.bean.c> {

    @NotNull
    public static final a g = null;

    @NotNull
    private final n1 d;

    @NotNull
    private final kotlin.j f;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v4.DiscoveryRecommendGroupVH$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1497a extends BaseItemBinder<com.yy.appbase.recommend.bean.c, DiscoveryRecommendGroupVH> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1497a(com.yy.appbase.common.event.c r1) {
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
            protected DiscoveryRecommendGroupVH q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                n1 r8 = n1.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                DiscoveryRecommendGroupVH r9 = new DiscoveryRecommendGroupVH(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = n1.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.appbase.recommend.bean.c, DiscoveryRecommendGroupVH> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1497a(r2);
        }
    }

    public static abstract class b {

        public static final class a extends b {

            @NotNull
            public static final a a = null;

            static {
                a = new a();
            }

            private a() {
                super(null);
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class c implements com.yy.appbase.callback.b<CertificationItem> {
        final /* synthetic */ DiscoveryRecommendGroupVH a;

        c(DiscoveryRecommendGroupVH r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(CertificationItem r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            RecycleImageView r4 = this.a.z().h;
            Intrinsics.checkNotNullExpressionValue(r4, "binding.ivTag");
            ViewExtensionsKt.q(r4);
        }

        public void a(@NotNull CertificationItem r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r3, "ext");
            RecycleImageView r4 = this.a.z().h;
            Intrinsics.checkNotNullExpressionValue(r4, "binding.ivTag");
            ViewExtensionsKt.t(r4);
            com.yy.base.imageloader.g.C(this.a.z().h, r2.getTagIcon(), 20, 20);
        }
    }

    static {
        g = new a(null);
    }

    public DiscoveryRecommendGroupVH(@NotNull n1 r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        CardView r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        this.f = kotlin.k.a(LazyThreadSafetyMode.NONE, DiscoveryRecommendGroupVH$joinStatusService$2.INSTANCE);
        View r1 = this.itemView;
        com.yy.weight.press.d.b r2 = new com.yy.weight.press.d.b();
        r2.a = com.yy.hiyo.channel.module.recommend.base.a.a.a();
        Unit r3 = Unit.a;
        com.yy.weight.press.d.e(r1, true, r2);
        this.itemView.setOnClickListener(new i0(this));
        YYTextView r5 = r4.m;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.tvMemberCount");
        ViewExtensionsKt.r(r5);
    }

    private final com.yy.hiyo.channel.base.service.m A() {
        return (com.yy.hiyo.channel.base.service.m) this.f.getValue();
    }

    private static final void D(com.yy.appbase.recommend.bean.c r1, DiscoveryRecommendGroupVH r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "$data");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r1.isJoined() == true) goto L8;
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L9;
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.appbase.recommend.common.e(r1, true), null, 2, null);
        return;
    L9:
        return;
    }

    private final void E(com.yy.appbase.recommend.bean.c r4) {
        YYTextView r0 = this.d.c;
        if (r4.isJoined() == false) goto L6;
        this.d.c.setSelected(true);
        int r5 = R.string.channel_more_list_page_joined;
    L9:
        r0.setText(r5);
        return;
    L6:
        if (A().fg(r4.getId()) != ChannelJoinStatus.VERIFYING) goto L8;
        this.d.c.setSelected(true);
        r5 = R.string.channel_more_list_page_verifying;
        goto L9
    L8:
        this.d.c.setSelected(false);
        r5 = R.string.channel_more_list_page_join;
        goto L9
    }

    private final void F(com.yy.appbase.recommend.bean.c r2) {
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r0 == null) goto L10;
        com.yy.hiyo.channel.base.service.j r3 = r0.tm(r2.getId());
        if (r3 == null) goto L11;
        com.yy.hiyo.channel.base.service.certification.a r4 = r3.m3();
        if (r4 == null) goto L12;
        r4.R2(new c(this));
        return;
    L12:
        return;
    L11:
        return;
    }

    public static /* synthetic */ void w(DiscoveryRecommendGroupVH r0, View r1) {
        y(r0, r1);
    }

    public static /* synthetic */ void x(com.yy.appbase.recommend.bean.c r0, DiscoveryRecommendGroupVH r1, View r2) {
        D(r0, r1, r2);
    }

    private static final void y(DiscoveryRecommendGroupVH r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        com.yy.appbase.common.event.b r6 = r4.t();
        if (r6 == null) goto L6;
        com.yy.appbase.recommend.bean.c r7 = r4.getData();
        Intrinsics.checkNotNullExpressionValue(r7, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r6, new com.yy.appbase.recommend.common.e(r7, false, 2, null), null, 2, null);
        return;
    }

    public void B(@Nullable com.yy.appbase.recommend.bean.c r3, @Nullable List<Object> r4) {
        super.onPartialUpdate(r3, r4);
        super.onPartialUpdate(r3, r4);
        if (r4 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == true) goto L16;
        if (r3 != null) goto L13;
        return;
    L13:
        if (Intrinsics.c(r4.get(0), b.a.a) == false) goto L17;
        E(r3);
        return;
    L17:
        return;
    L16:
        return;
    L5:
        if (r4.isEmpty() == true) goto L8;
        r1 = false;
        goto L9
    }

    public void C(@NotNull final com.yy.appbase.recommend.bean.c r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        super.setData(r7);
        this.d.n.setText(r7.getName());
        this.d.m.setText(String.valueOf(r7.getCmemberJoined()));
        this.d.c.setOnClickListener(new j0(r7, this));
        com.yy.hiyo.channel.base.utils.a.a.c(r7.getChannelVersion(), r7.getChannelAvatar(), r7.getOwnerAvatar(), this.d.d);
        com.yy.base.imageloader.g.K(this.d.f, r7.getGroupBgUrl() + x1.v(CommonExtensionsKt.d(265).intValue(), CommonExtensionsKt.d(114).intValue(), true), 0);
        this.d.j.setText(r7.getBrief());
        YYTextView r0 = this.d.k;
        GroupChatClassificationData r1 = r7.getClassificationData();
        if (r1 == null) goto L7;
        String r2 = r1.getName();
        if (r2 == null) goto L7;
    L8:
        r0.setText(r2);
        RoundImageView r3 = this.d.g;
        GroupChatClassificationData r4 = r7.getClassificationData();
        if (r4 == null) goto L11;
        Integer r5 = Integer.valueOf(r4.getId());
    L12:
        int r6 = R.drawable.bg_discovery_group_gradient_game;
        if (r5 == null) goto L19;
        if (r5.intValue() != 3) goto L19;
    L35:
        r3.setImageResource(r6);
        E(r7);
        F(r7);
        return;
    L19:
        if (r5 != null) goto L22;
    L24:
        if (r5 == null) goto L30;
        if (r5.intValue() != 1) goto L30;
        r6 = R.drawable.bg_discovery_group_gradient_make_friend;
    L30:
        if (r5 == null) goto L35;
        if (r5.intValue() != 44) goto L35;
        r6 = R.drawable.bg_discovery_group_gradient_emotion;
        goto L35
    L22:
        if (r5.intValue() != 31) goto L24;
        r6 = R.drawable.bg_discovery_group_gradient_gang_up;
        goto L35
    L11:
        r5 = null;
    L7:
        r2 = "";
        goto L8
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void onPartialUpdate(Object r1, List r2) {
        B((com.yy.appbase.recommend.bean.c) r1, r2);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        C((com.yy.appbase.recommend.bean.c) r1);
    }

    @NotNull
    public final n1 z() {
        return this.d;
    }
}
