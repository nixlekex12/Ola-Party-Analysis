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
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public class k extends d<com.yy.appbase.recommend.bean.g> {

    @NotNull
    public static final a q = null;

    @NotNull
    private final String f;
    private final CircleImageView g;
    private final YYTextView h;
    private final RecycleImageView i;
    private final YYTextView j;
    private final CircleImageView k;
    private final RecycleImageView l;
    private final YYView m;
    private final YYLinearLayout n;
    private final YYView o;
    private final CircleImageView p;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v2.viewholder.k$a$a, reason: collision with other inner class name */
        public static final class C1467a extends BaseItemBinder<com.yy.appbase.recommend.bean.g, k> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1467a(com.yy.appbase.common.event.c r1) {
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
            protected k q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.channel_list_item_voice_room, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                k r6 = new k(r5);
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
        public final BaseItemBinder<com.yy.appbase.recommend.bean.g, k> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1467a(r2);
        }
    }

    static {
        q = new a(null);
    }

    public k(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "itemView");
        super(r4);
        this.f = "ChannelRoomVH";
        CircleImageView r0 = (CircleImageView) r4.findViewById(R.id.ivAvatarShadow);
        this.g = r0;
        YYTextView r1 = (YYTextView) r4.findViewById(R.id.tvOnlineCount);
        this.h = r1;
        this.i = (RecycleImageView) r4.findViewById(R.id.ivTag);
        this.j = (YYTextView) r4.findViewById(R.id.tvName);
        this.k = (CircleImageView) r4.findViewById(R.id.ivAvatar);
        this.l = (RecycleImageView) r4.findViewById(R.id.ivFlag);
        this.m = (YYView) r4.findViewById(R.id.viewBg);
        this.n = (YYLinearLayout) r4.findViewById(R.id.llOnline);
        this.o = (YYView) r4.findViewById(R.id.viewCard);
        this.p = (CircleImageView) r4.findViewById(R.id.ivGame);
        r4.setOnClickListener(new i(this));
        if (r0 == null) goto L5;
        r0.setOnClickListener(new j(this));
    L5:
        if (r1 == null) goto L8;
        com.yy.weight.extensions.k.H(r1);
        return;
    }

    private static final void A(k r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.appbase.recommend.bean.g r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.appbase.recommend.common.c(r5), null, 2, null);
        return;
    }

    private final void C(com.yy.appbase.recommend.bean.h r4) {
        if (r4 != null) goto L4;
        r4 = com.yy.appbase.recommend.data.a.a.d(0);
    L4:
        Drawable r0 = this.m.getBackground();
        GradientDrawable r2 = null;
        if ((r0 instanceof GradientDrawable) == false) goto L7;
        GradientDrawable r1 = (GradientDrawable) r0;
    L8:
        if (r1 == null) goto L10;
        r1.setColor(-1);
    L10:
        Drawable r3 = this.n.getBackground();
        if ((r3 instanceof GradientDrawable) == false) goto L13;
        GradientDrawable r5 = (GradientDrawable) r3;
    L14:
        if (r5 == null) goto L16;
        r5.setColor(r4.a());
    L16:
        Drawable r6 = this.o.getBackground();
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

    public static /* synthetic */ void x(k r0, View r1) {
        z(r0, r1);
    }

    public static /* synthetic */ void y(k r0, View r1) {
        A(r0, r1);
    }

    private static final void z(k r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.appbase.recommend.bean.g r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.appbase.recommend.common.c(r5), null, 2, null);
        return;
    }

    public void B(@NotNull com.yy.appbase.recommend.bean.g r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.setData(r6);
        this.j.setText(r6.getName());
        this.h.setText(String.valueOf(r6.getPlayerNum()));
        com.yy.base.imageloader.g.S(this.k, r6.getOwnerAvatar() + com.yy.base.utils.x1.s(75), R.drawable.icon_avatar_default_female, com.yy.appbase.ui.utils.b.a(0));
        w();
        this.p.setVisibility(8);
        boolean r3 = true;
        if ((!kotlin.text.h.C(r6.getGid())) == false) goto L5;
        D(r6.getGid());
    L5:
        C(r6.getColor());
        RecycleImageView r0 = this.l;
        Intrinsics.checkNotNullExpressionValue(r0, "ivFlag");
        r0.setVisibility(8);
        GlobalNationManager r1 = GlobalNationManager.a;
        if (r1.m() == false) goto L16;
        String r7 = r1.f(r6.getOwnerCountry());
        if (r7 != null) goto L10;
        return;
    L10:
        if (r7.length() == 0) goto L13;
        r3 = false;
    L13:
        if (r3 == true) goto L18;
        RecycleImageView r2 = this.l;
        Intrinsics.checkNotNullExpressionValue(r2, "ivFlag");
        r2.setVisibility(0);
        com.yy.base.imageloader.g.Q(this.l, r7);
        return;
    L18:
        return;
    }

    public void D(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "gid");
        GameInfo r4 = com.yy.hiyo.channel.module.recommend.v2.data.l.a.a(r3);
        if (r4 == null) goto L6;
        this.p.setVisibility(0);
        com.yy.base.imageloader.g.Q(this.p, r4.getIconUrl() + com.yy.base.utils.x1.s(75));
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        B((com.yy.appbase.recommend.bean.g) r1);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.viewholder.d
    public void w() {
        ChannelLabelBox r0 = ChannelLabelBox.a;
        com.yy.appbase.recommend.bean.g r1 = getData();
        if (r1 == null) goto L5;
        int r2 = r1.getLabel();
    L6:
        String r3 = r0.g(r2);
        String r4 = this.f;
        StringBuilder r5 = new StringBuilder();
        r5.append("loadLabel newLabel: ");
        r5.append(r3);
        r5.append(' ');
        com.yy.appbase.recommend.bean.g r6 = getData();
        if (r6 == null) goto L9;
        String r7 = r6.getName();
    L10:
        r5.append(r7);
        com.yy.base.logger.m.l(r4, r5.toString(), new Object[0]);
        com.yy.base.imageloader.g.R(this.i, r3, -1);
        return;
    L9:
        r7 = null;
        goto L10
    L5:
        r2 = -1;
        goto L6
    }
}
