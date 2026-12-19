package com.yy.hiyo.channel.base.viewholder;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.service.certification.CertificationItem;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.api.relationchainrrec.ERecommendType;
import net.ihago.room.api.rrec.ELabel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class g extends BaseVH<com.yy.appbase.recommend.bean.d> {

    @NotNull
    public static final a g = null;

    @NotNull
    private final com.yy.hiyo.channel.base.databinding.m d;

    @NotNull
    private final Drawable f;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.base.viewholder.g$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1226a extends BaseItemBinder<com.yy.appbase.recommend.bean.d, g> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1226a(com.yy.appbase.common.event.c r1) {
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
                com.yy.hiyo.channel.base.databinding.m r8 = com.yy.hiyo.channel.base.databinding.m.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                g r9 = new g(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.channel.base.databinding.m.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.appbase.recommend.bean.d, g> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1226a(r2);
        }
    }

    public static final class b implements com.yy.appbase.callback.b<CertificationItem> {
        final /* synthetic */ g a;

        b(g r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(CertificationItem r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            RecycleImageView r4 = this.a.y().n;
            Intrinsics.checkNotNullExpressionValue(r4, "binding.tagIv");
            com.yy.weight.extensions.k.E(r4);
        }

        public void a(@NotNull CertificationItem r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r3, "ext");
            RecycleImageView r4 = this.a.y().n;
            Intrinsics.checkNotNullExpressionValue(r4, "binding.tagIv");
            com.yy.weight.extensions.k.Y(r4);
            com.yy.base.imageloader.g.C(this.a.y().n, r2.getTagIcon(), 20, 20);
        }
    }

    static {
        g = new a(null);
    }

    public g(@NotNull com.yy.hiyo.channel.base.databinding.m r5) {
        Intrinsics.checkNotNullParameter(r5, "binding");
        YYConstraintLayout r0 = r5.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r5;
        Drawable r1 = androidx.core.graphics.drawable.a.r(x0.e(R.drawable.bg_ffc102_corner_no_alpha)).mutate();
        Intrinsics.checkNotNullExpressionValue(r1, "wrap(\n        ResourceUt…_no_alpha)\n    ).mutate()");
        this.f = r1;
        Drawable r2 = androidx.core.graphics.drawable.a.r(x0.e(R.drawable.icon_group_total_people)).mutate();
        Intrinsics.checkNotNullExpressionValue(r2, "wrap(ResourceUtils.getDr…e))\n            .mutate()");
        androidx.core.graphics.drawable.a.n(r2, com.yy.base.utils.i.e("#FFC102"));
        r2.setBounds(0, 0, CommonExtensionsKt.d(10).intValue(), CommonExtensionsKt.d(10).intValue());
        r5.p.setImageDrawable(r2);
        YYTextView r3 = r5.q;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.totalPeopleTv");
        com.yy.weight.extensions.k.H(r3);
        YYTextView r4 = r5.f;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.distanceTv");
        com.yy.weight.extensions.k.H(r4);
        YYTextView r6 = r5.b;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.categoryTv");
        com.yy.weight.extensions.k.H(r6);
        YYTextView r7 = r5.h;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.followTis");
        com.yy.weight.extensions.k.R(r7);
        this.itemView.setOnClickListener(new f(this));
        com.yy.weight.press.d.d(this.itemView, true);
        YYTextView r8 = r5.l;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.hotActiveTv");
        com.yy.weight.extensions.k.D(r8, FontUtils.FontType.HagoNumber);
    }

    private final void B(com.yy.appbase.recommend.bean.d r4) {
        GroupChatClassificationData r5 = r4.getClassificationData();
        if (r5 == null) goto L5;
        YYTextView r0 = this.d.b;
        androidx.core.graphics.drawable.a.n(this.f, com.yy.base.utils.i.e(r5.getBgColor()));
        r0.setBackground(this.f);
        r0.setTextColor(com.yy.base.utils.i.e(r5.getTextColor()));
        r0.setText(r5.getName());
        r0.setVisibility(0);
        return;
    L5:
        this.d.b.setVisibility(8);
    }

    private final void C(com.yy.appbase.recommend.bean.d r2) {
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r0 == null) goto L10;
        com.yy.hiyo.channel.base.service.j r3 = r0.tm(r2.getId());
        if (r3 == null) goto L11;
        com.yy.hiyo.channel.base.service.certification.a r4 = r3.m3();
        if (r4 == null) goto L12;
        r4.R2(new b(this));
        return;
    L12:
        return;
    L11:
        return;
    }

    public static /* synthetic */ void w(g r0, View r1) {
        x(r0, r1);
    }

    private static final void x(g r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.appbase.recommend.bean.d r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.appbase.recommend.common.c(r5), null, 2, null);
        return;
    }

    public void A(@NotNull com.yy.appbase.recommend.bean.d r15) {
        Intrinsics.checkNotNullParameter(r15, RemoteMessageConst.DATA);
        super.setData(r15);
        com.yy.hiyo.channel.base.utils.a.a.c(r15.getChannelVersion(), r15.getChannelAvatar(), r15.getOwnerAvatar(), this.d.c);
        this.d.d.setText(r15.getName());
        long r0 = r15.getDistance();
        YYTextView r1 = this.d.f;
        if (r0 <= 0) goto L5;
        r1.setVisibility(0);
        this.d.f.setText(com.yy.appbase.util.e.a(r15.getDistance()));
    L6:
        ViewGroup.LayoutParams r2 = this.d.c.getLayoutParams();
        Intrinsics.f(r2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r3 = (ConstraintLayout.LayoutParams) r2;
        ViewGroup.LayoutParams r6 = this.d.g.getLayoutParams();
        Intrinsics.f(r6, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r7 = (ConstraintLayout.LayoutParams) r6;
        ViewGroup.LayoutParams r8 = this.d.d.getLayoutParams();
        Intrinsics.f(r8, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r9 = (ConstraintLayout.LayoutParams) r8;
        if (r15.b() != ERecommendType.ERT_RELATION.getValue()) goto L16;
        this.d.i.setVisibility(0);
        this.d.j.setVisibility(0);
        String r10 = CommonExtensionsKt.h(r15.getFriendAvatar());
        if (r10 == null) goto L11;
        com.yy.base.imageloader.g.R(this.d.j, CommonExtensionsKt.C(r10, 14, 14, false, 4, null), R.drawable.icon_avatar_default_female);
    L11:
        YYTextView r4 = this.d.h;
        Object[] r11 = new Object[1];
        if (r15.a().length() <= 20) goto L14;
        StringBuilder r12 = new StringBuilder();
        String r13 = r15.a().substring(0, 20);
        Intrinsics.checkNotNullExpressionValue(r13, "this as java.lang.String…ing(startIndex, endIndex)");
        r12.append(r13);
        r12.append("...");
        String r14 = r12.toString();
    L15:
        r11[0] = r14;
        r4.setText(x0.l(R.string.channel_follow_tips, r11));
        r3.k = -1;
        r3.h = R.id.channelNameTv;
        ((ViewGroup.MarginLayoutParams) r9).topMargin = CommonExtensionsKt.d(Double.valueOf(14.0d)).intValue();
        double r5 = 11.0d;
    L17:
        ((ViewGroup.MarginLayoutParams) r7).bottomMargin = CommonExtensionsKt.d(Double.valueOf(r5)).intValue();
        int r16 = r15.getTextLabel();
        if (r16 != ELabel.ETextLabel_Active.getValue()) goto L23;
        this.d.l.setVisibility(0);
    L20:
        YYTextView r17 = this.d.m;
    L21:
        r17.setVisibility(8);
        this.d.k.setVisibility(8);
    L29:
        long r18 = r15.getCmemberJoined();
        com.yy.hiyo.channel.base.databinding.m r19 = this.d;
        if (r18 <= 0) goto L32;
        r19.q.setText(String.valueOf(r15.getCmemberJoined()));
        YYLinearLayout r20 = this.d.o;
        Intrinsics.checkNotNullExpressionValue(r20, "binding.totalPeople");
        com.yy.weight.extensions.k.Y(r20);
    L33:
        B(r15);
        C(r15);
        com.yy.appbase.common.event.b r21 = t();
        if (r21 == null) goto L37;
        com.yy.appbase.common.event.b.a.a(r21, new com.yy.appbase.recommend.common.d(r15), null, 2, null);
        return;
    L37:
        return;
    L32:
        YYLinearLayout r22 = r19.o;
        Intrinsics.checkNotNullExpressionValue(r22, "binding.totalPeople");
        com.yy.weight.extensions.k.E(r22);
        goto L33
    L23:
        if (r16 != ELabel.ETextLabel_New.getValue()) goto L26;
        this.d.m.setVisibility(0);
        r17 = this.d.l;
        goto L21
    L26:
        if (r16 != ELabel.ETextLabel_Theme.getValue()) goto L28;
        this.d.m.setVisibility(8);
        this.d.l.setVisibility(8);
        this.d.k.setVisibility(0);
        goto L29
    L28:
        this.d.l.setVisibility(8);
        goto L20
    L14:
        r14 = r15.a();
        goto L15
    L16:
        this.d.i.setVisibility(8);
        this.d.j.setVisibility(8);
        r3.k = 0;
        r3.h = 0;
        ((ViewGroup.MarginLayoutParams) r9).topMargin = CommonExtensionsKt.d(Double.valueOf(23.0d)).intValue();
        r5 = 20.0d;
        goto L17
    L5:
        r1.setVisibility(8);
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void onPartialUpdate(Object r1, List r2) {
        z((com.yy.appbase.recommend.bean.d) r1, r2);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        A((com.yy.appbase.recommend.bean.d) r1);
    }

    @NotNull
    public final com.yy.hiyo.channel.base.databinding.m y() {
        return this.d;
    }

    public void z(@Nullable com.yy.appbase.recommend.bean.d r1, @Nullable List<Object> r2) {
        super.onPartialUpdate(r1, r2);
        if (r2 == null) goto L6;
        r2.isEmpty();
        return;
    }
}
