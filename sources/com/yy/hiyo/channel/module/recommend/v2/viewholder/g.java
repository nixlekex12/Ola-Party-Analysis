package com.yy.hiyo.channel.module.recommend.v2.viewholder;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.nation.GlobalNationManager;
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
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public class g extends d<com.yy.appbase.recommend.bean.d> {

    @NotNull
    public static final a s = null;
    private final CircleImageView f;
    private final YYTextView g;
    private final RecycleImageView h;
    private final YYTextView i;
    private final CircleImageView j;
    private final RecycleImageView k;
    private final YYView l;
    private final YYLinearLayout m;
    private final BubbleFrameLayout n;
    private final YYView o;
    private final YYView p;
    private final YYView q;
    private final YYView r;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v2.viewholder.g$a$a, reason: collision with other inner class name */
        public static final class C1461a extends BaseItemBinder<com.yy.appbase.recommend.bean.d, g> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1461a(com.yy.appbase.common.event.c r1) {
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
            protected g q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.channel_list_item_channel, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                g r6 = new g(r5);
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
        public final BaseItemBinder<com.yy.appbase.recommend.bean.d, g> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1461a(r2);
        }
    }

    static {
        s = new a(null);
    }

    public g(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "itemView");
        super(r4);
        CircleImageView r0 = (CircleImageView) r4.findViewById(R.id.ivAvatarShadow);
        this.f = r0;
        YYTextView r1 = (YYTextView) r4.findViewById(R.id.tvOnlineCount);
        this.g = r1;
        this.h = (RecycleImageView) r4.findViewById(R.id.ivTag);
        this.i = (YYTextView) r4.findViewById(R.id.tvName);
        this.j = (CircleImageView) r4.findViewById(R.id.ivAvatar);
        this.k = (RecycleImageView) r4.findViewById(R.id.ivFlag);
        this.l = (YYView) r4.findViewById(R.id.viewBg);
        this.m = (YYLinearLayout) r4.findViewById(R.id.llOnline);
        this.n = (BubbleFrameLayout) r4.findViewById(R.id.viewCard);
        this.o = (YYView) r4.findViewById(R.id.viewBg1);
        this.p = (YYView) r4.findViewById(R.id.viewBg2);
        this.q = (YYView) r4.findViewById(R.id.viewAvatarShadow1);
        this.r = (YYView) r4.findViewById(R.id.viewAvatarShadow2);
        r4.setOnClickListener(new e(this));
        if (r0 == null) goto L5;
        r0.setOnClickListener(new f(this));
    L5:
        Intrinsics.checkNotNullExpressionValue(r1, "tvOnlineCount");
        com.yy.weight.extensions.k.H(r1);
    }

    private static final void A(g r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.appbase.recommend.bean.d r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.appbase.recommend.common.c(r5), null, 2, null);
        return;
    }

    private final void C(com.yy.appbase.recommend.bean.h r4) {
        if (r4 != null) goto L4;
        r4 = com.yy.appbase.recommend.data.a.a.d(0);
    L4:
        Drawable r0 = this.l.getBackground();
        GradientDrawable r2 = null;
        if ((r0 instanceof GradientDrawable) == false) goto L7;
        GradientDrawable r1 = (GradientDrawable) r0;
    L8:
        if (r1 == null) goto L10;
        r1.setColor(-1);
    L10:
        Drawable r3 = this.m.getBackground();
        if ((r3 instanceof GradientDrawable) == false) goto L13;
        GradientDrawable r5 = (GradientDrawable) r3;
    L14:
        if (r5 == null) goto L16;
        r5.setColor(r4.a());
    L16:
        this.n.setFillColor(r4.a());
        Drawable r6 = this.o.getBackground();
        if ((r6 instanceof GradientDrawable) == false) goto L19;
        GradientDrawable r7 = (GradientDrawable) r6;
    L20:
        if (r7 == null) goto L22;
        r7.setColor(r4.b());
    L22:
        Drawable r8 = this.p.getBackground();
        if ((r8 instanceof GradientDrawable) == false) goto L25;
        GradientDrawable r9 = (GradientDrawable) r8;
    L26:
        if (r9 == null) goto L28;
        r9.setColor(r4.c());
    L28:
        Drawable r10 = this.q.getBackground();
        if ((r10 instanceof GradientDrawable) == false) goto L31;
        GradientDrawable r11 = (GradientDrawable) r10;
    L33:
        if (r11 == null) goto L35;
        r11.setColor(com.yy.base.utils.i.e("#d8d8d8"));
    L35:
        Drawable r12 = this.r.getBackground();
        if ((r12 instanceof GradientDrawable) == false) goto L38;
        r2 = (GradientDrawable) r12;
    L38:
        if (r2 == null) goto L41;
        r2.setColor(com.yy.base.utils.i.e("#d8d8d8"));
        return;
    L41:
        return;
    L31:
        r11 = null;
        goto L33
    L25:
        r9 = null;
        goto L26
    L19:
        r7 = null;
        goto L20
    L13:
        r5 = null;
        goto L14
    L7:
        r1 = null;
        goto L8
    }

    public static /* synthetic */ void x(g r0, View r1) {
        A(r0, r1);
    }

    public static /* synthetic */ void y(g r0, View r1) {
        z(r0, r1);
    }

    private static final void z(g r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.appbase.recommend.bean.d r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.appbase.recommend.common.c(r5), null, 2, null);
        return;
    }

    public void B(@NotNull com.yy.appbase.recommend.bean.d r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.setData(r6);
        this.i.setText(r6.getName());
        this.g.setText(String.valueOf(r6.getPlayerNum()));
        com.yy.base.imageloader.g.S(this.j, r6.getOwnerAvatar() + com.yy.base.utils.x1.s(75), R.drawable.icon_avatar_default_female, com.yy.appbase.ui.utils.b.a(0));
        w();
        C(r6.getColor());
        RecycleImageView r0 = this.k;
        Intrinsics.checkNotNullExpressionValue(r0, "ivFlag");
        r0.setVisibility(8);
        GlobalNationManager r1 = GlobalNationManager.a;
        if (r1.m() == false) goto L13;
        String r7 = r1.f(r6.getOwnerCountry());
        if (r7 != null) goto L7;
        return;
    L7:
        if (r7.length() != 0) goto L9;
        boolean r2 = true;
    L10:
        if (r2 == true) goto L15;
        RecycleImageView r3 = this.k;
        Intrinsics.checkNotNullExpressionValue(r3, "ivFlag");
        r3.setVisibility(0);
        com.yy.base.imageloader.g.Q(this.k, r7);
        return;
    L15:
        return;
    L9:
        r2 = false;
        goto L10
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        B((com.yy.appbase.recommend.bean.d) r1);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.viewholder.d
    public void w() {
        ChannelLabelBox r0 = ChannelLabelBox.a;
        com.yy.appbase.recommend.bean.d r1 = getData();
        if (r1 == null) goto L5;
        int r2 = r1.getLabel();
    L6:
        String r3 = r0.g(r2);
        com.yy.base.imageloader.g.R(this.h, r3, -1);
        return;
    L5:
        r2 = -1;
        goto L6
    }
}
