package com.yy.hiyo.channel.module.recommend.v2.viewholder;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.channel.base.ChannelLabelBox;
import com.yy.weight.bubble.BubbleFrameLayout;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class e0 extends d<com.yy.appbase.recommend.bean.d> {

    @NotNull
    public static final a n = null;
    private final YYTextView f;
    private final RecycleImageView g;
    private final YYTextView h;
    private final CircleImageView i;
    private final BubbleFrameLayout j;
    private final YYLinearLayout k;
    private final YYView l;
    private final YYView m;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v2.viewholder.e0$a$a, reason: collision with other inner class name */
        public static final class C1459a extends BaseItemBinder<com.yy.appbase.recommend.bean.d, e0> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1459a(com.yy.appbase.common.event.c r1) {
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
            protected e0 q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.channel_list_group_channel_base, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                e0 r6 = new e0(r5);
                r6.v(this.b);
                return r6;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.appbase.recommend.bean.d, e0> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1459a(r2);
        }
    }

    static {
        n = new a(null);
    }

    public e0(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3);
        YYTextView r0 = (YYTextView) r3.findViewById(R.id.tvOnlineCount);
        this.f = r0;
        this.g = (RecycleImageView) r3.findViewById(R.id.ivTag);
        this.h = (YYTextView) r3.findViewById(R.id.tvName);
        this.i = (CircleImageView) r3.findViewById(R.id.ivAvatar);
        this.j = (BubbleFrameLayout) r3.findViewById(R.id.viewCard);
        this.k = (YYLinearLayout) r3.findViewById(R.id.llOnline);
        this.l = (YYView) r3.findViewById(R.id.viewAvatarShadow1);
        this.m = (YYView) r3.findViewById(R.id.viewAvatarShadow2);
        r3.setOnClickListener(new d0(this));
        if (r0 == null) goto L6;
        com.yy.weight.extensions.k.H(r0);
        return;
    }

    private final void A(com.yy.appbase.recommend.bean.h r4) {
        if (r4 != null) goto L4;
        r4 = com.yy.appbase.recommend.data.a.a.d(0);
    L4:
        this.j.setFillColor(r4.a());
        Drawable r0 = this.l.getBackground();
        GradientDrawable r2 = null;
        if ((r0 instanceof GradientDrawable) == false) goto L7;
        GradientDrawable r1 = (GradientDrawable) r0;
    L8:
        if (r1 == null) goto L10;
        r1.setColor(r4.a());
    L10:
        Drawable r3 = this.m.getBackground();
        if ((r3 instanceof GradientDrawable) == false) goto L13;
        GradientDrawable r5 = (GradientDrawable) r3;
    L14:
        if (r5 == null) goto L16;
        r5.setColor(r4.a());
    L16:
        Drawable r6 = this.k.getBackground();
        if ((r6 instanceof GradientDrawable) == false) goto L19;
        r2 = (GradientDrawable) r6;
    L19:
        if (r2 == null) goto L22;
        r2.setColor(r4.a());
        return;
    L22:
        return;
    L13:
        r5 = null;
        goto L14
    L7:
        r1 = null;
        goto L8
    }

    public static /* synthetic */ void x(e0 r0, View r1) {
        y(r0, r1);
    }

    private static final void y(e0 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.appbase.recommend.bean.d r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.hiyo.channel.module.recommend.v2.common.m(r5), null, 2, null);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        z((com.yy.appbase.recommend.bean.d) r1);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.viewholder.d
    public void w() {
        ChannelLabelBox r0 = ChannelLabelBox.a;
        com.yy.appbase.recommend.bean.d r1 = getData();
        if (r1 == null) goto L5;
        int r2 = r1.getLabel();
    L6:
        String r3 = r0.g(r2);
        com.yy.base.imageloader.g.R(this.g, r3, -1);
        return;
    L5:
        r2 = -1;
        goto L6
    }

    public void z(@NotNull com.yy.appbase.recommend.bean.d r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        this.h.setText(r5.getName());
        this.f.setText(String.valueOf(r5.getPlayerNum()));
        com.yy.base.imageloader.g.S(this.i, r5.getOwnerAvatar() + com.yy.base.utils.x1.s(75), R.drawable.icon_avatar_default_female, com.yy.appbase.ui.utils.b.a(0));
        w();
        A(r5.getColor());
    }
}
