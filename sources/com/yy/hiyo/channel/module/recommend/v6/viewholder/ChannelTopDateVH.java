package com.yy.hiyo.channel.module.recommend.v6.viewholder;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.ChannelLabelBox;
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
public final class ChannelTopDateVH extends BaseAnimatableVH<com.yy.appbase.recommend.bean.g> {

    @NotNull
    public static final a m = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.k1 h;

    @NotNull
    private final String i;

    @NotNull
    private final ArrayList<RecycleImageView> j;

    @NotNull
    private final ArrayList<RecycleImageView> k;

    @NotNull
    private final kotlin.j l;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v6.viewholder.ChannelTopDateVH$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1506a extends BaseItemBinder<com.yy.appbase.recommend.bean.g, ChannelTopDateVH> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1506a(com.yy.appbase.common.event.c r1) {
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
            protected ChannelTopDateVH q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.module.recommend.databinding.k1 r8 = com.yy.hiyo.channel.module.recommend.databinding.k1.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                ChannelTopDateVH r9 = new ChannelTopDateVH(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.channel.module.recommend.databinding.k1.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.appbase.recommend.bean.g, ChannelTopDateVH> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1506a(r2);
        }
    }

    static {
        m = new a(null);
    }

    public ChannelTopDateVH(@NotNull com.yy.hiyo.channel.module.recommend.databinding.k1 r5) {
        Intrinsics.checkNotNullParameter(r5, "binding");
        YYConstraintLayout r0 = r5.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0);
        this.h = r5;
        this.i = "ChannelRoomDateVH";
        ArrayList<RecycleImageView> r1 = new ArrayList(4);
        this.j = r1;
        ArrayList<RecycleImageView> r2 = new ArrayList(4);
        this.k = r2;
        this.l = kotlin.k.b(new ChannelTopDateVH$animator$2(this));
        this.itemView.setOnClickListener(new b0(this));
        YYTextView r3 = r5.z;
        if (r3 == null) goto L5;
        com.yy.weight.extensions.k.H(r3);
    L5:
        r1.add(r5.c);
        r1.add(r5.d);
        r1.add(r5.f);
        r1.add(r5.g);
        r1.add(r5.h);
        r1.add(r5.i);
        r1.add(r5.j);
        r1.add(r5.k);
        r2.add(r5.l);
        r2.add(r5.m);
        r2.add(r5.n);
        r2.add(r5.o);
        r2.add(r5.p);
        r2.add(r5.q);
        r2.add(r5.r);
        r2.add(r5.s);
        YYTextView r6 = r5.y;
        if (r6 == null) goto L9;
        com.yy.weight.extensions.k.H(r6);
        return;
    }

    public static /* synthetic */ void G(ChannelTopDateVH r0, View r1) {
        H(r0, r1);
    }

    private static final void H(ChannelTopDateVH r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.appbase.recommend.bean.g r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.appbase.recommend.common.c(r5), null, 2, null);
        return;
    }

    public static final /* synthetic */ ValueAnimator I(ChannelTopDateVH r0) {
        return r0.J();
    }

    private final ValueAnimator J() {
        Object r0 = this.l.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-animator>(...)");
        return (ValueAnimator) r0;
    }

    private final void M(com.yy.appbase.recommend.bean.g r4) {
        if (r4.getCardLabelId() != 0) goto L5;
    L7:
        this.h.y.setVisibility(8);
        this.h.w.setVisibility(8);
        return;
    L5:
        if (TextUtils.isEmpty(r4.getCardLabelMsg()) == true) goto L7;
        this.h.y.setVisibility(0);
        this.h.y.setText(r4.getCardLabelMsg());
        this.h.w.setVisibility(0);
        String r5 = ChannelLabelBox.a.g(r4.getCardLabelId());
        com.yy.base.imageloader.g.Q(this.h.w, r5);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v6.viewholder.BaseAnimatableVH
    public void A() {
        J().cancel();
        RecycleImageView r0 = this.h.t;
        if (r0 == null) goto L6;
        r0.setScaleX(1.0f);
    L6:
        RecycleImageView r1 = this.h.t;
        if (r1 == null) goto L11;
        r1.setScaleY(1.0f);
        return;
    }

    @NotNull
    public final com.yy.hiyo.channel.module.recommend.databinding.k1 K() {
        return this.h;
    }

    public void L(@NotNull com.yy.appbase.recommend.bean.g r10) {
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.DATA);
        super.setData(r10);
        if (r10.getGirlsOnSeatAvatar().isEmpty() == true) goto L5;
    L11:
        Iterator<T> r0 = this.j.iterator();
        int r2 = 0;
        int r3 = 0;
    L13:
        if (r0.hasNext() == false) goto L23;
        Object r4 = r0.next();
        int r7 = r2 + 1;
        if (r2 >= 0) goto L17;
        kotlin.collections.r.v();
    L17:
        RecycleImageView r5 = (RecycleImageView) r4;
        String r6 = (String) kotlin.collections.r.k0(r10.getGirlsOnSeatAvatar(), r2);
        if (p1.G(r6) == false) goto L21;
        if (r3 >= 8) goto L21;
        r3 = r3 + 1;
        r5.setVisibility(0);
        com.yy.base.imageloader.g.S(r5, r6 + x1.s(75), R.drawable.icon_avatar_default_female, R.drawable.icon_avatar_default_female);
    L22:
        r2 = r7;
    L21:
        r5.setVisibility(8);
        goto L22
    L23:
        Iterator<T> r1 = this.k.iterator();
        int r8 = 0;
    L25:
        if (r1.hasNext() == false) goto L36;
        Object r9 = r1.next();
        int r11 = r8 + 1;
        if (r8 >= 0) goto L29;
        kotlin.collections.r.v();
    L29:
        RecycleImageView r12 = (RecycleImageView) r9;
        String r13 = (String) kotlin.collections.r.k0(r10.getBoysOnSeatAvatar(), r8);
        if (p1.G(r13) == false) goto L33;
        if (r3 >= 8) goto L33;
        r3 = r3 + 1;
        r12.setVisibility(0);
        com.yy.base.imageloader.g.S(r12, r13 + x1.s(75), R.drawable.icon_avatar_default_male, R.drawable.icon_avatar_default_male);
    L34:
        r8 = r11;
    L33:
        r12.setVisibility(8);
        goto L34
    L36:
        if (r10.getBoysOnSeatAvatar().isEmpty() == false) goto L38;
    L41:
        RecycleImageView r14 = this.h.t;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.ivDateHeart");
        com.yy.weight.extensions.k.E(r14);
    L42:
        this.h.x.setText(r10.getName());
        this.h.z.setText(String.valueOf(r10.getPlayerNum()));
        M(r10);
        return;
    L38:
        if (r10.getGirlsOnSeatAvatar().isEmpty() == true) goto L41;
        RecycleImageView r15 = this.h.t;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.ivDateHeart");
        com.yy.weight.extensions.k.Y(r15);
        goto L42
    L5:
        if (r10.getBoysOnSeatAvatar().isEmpty() == false) goto L11;
        if (r10.getOwnerGender() != 1) goto L9;
        List<String> r16 = r10.getBoysOnSeatAvatar();
    L10:
        r16.add(r10.getOwnerAvatar());
        goto L11
    L9:
        r16 = r10.getGirlsOnSeatAvatar();
        goto L10
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        L((com.yy.appbase.recommend.bean.g) r1);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.viewholder.d
    public void w() {
        String r0 = ChannelLabelBox.a.g(getData().getLabel());
        com.yy.base.logger.m.l(this.i, "loadLabel newLabel: " + r0 + ' ' + getData().getName(), new Object[0]);
        com.yy.base.imageloader.g.R(this.h.v, r0, -1);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v6.viewholder.BaseAnimatableVH
    public void z() {
        J().start();
    }
}
