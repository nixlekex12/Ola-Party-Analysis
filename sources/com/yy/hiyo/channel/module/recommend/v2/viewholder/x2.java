package com.yy.hiyo.channel.module.recommend.v2.viewholder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.hiyo.hgimage.HgImageLoader;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;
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
public final class x2 extends BaseVH<com.yy.appbase.recommend.bean.c> {

    @NotNull
    public static final a n = null;

    @NotNull
    private final RoundImageView d;

    @NotNull
    private final YYTextView f;

    @NotNull
    private final YYTextView g;

    @NotNull
    private final CircleImageView h;

    @NotNull
    private final CircleImageView i;

    @NotNull
    private final CircleImageView j;

    @NotNull
    private final CircleImageView k;

    @NotNull
    private final YYTextView l;

    @NotNull
    private final List<CircleImageView> m;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v2.viewholder.x2$a$a, reason: collision with other inner class name */
        public static final class C1486a extends BaseItemBinder<com.yy.appbase.recommend.bean.c, x2> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1486a(com.yy.appbase.common.event.c r1) {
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
            protected x2 q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.channel_team_up_hall, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                x2 r6 = new x2(r5);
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
        public final BaseItemBinder<com.yy.appbase.recommend.bean.c, x2> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1486a(r2);
        }
    }

    static {
        n = new a(null);
    }

    public x2(@NotNull View r9) {
        Intrinsics.checkNotNullParameter(r9, "itemView");
        super(r9, null, 2, null);
        View r0 = r9.findViewById(R.id.ivCover);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.ivCover)");
        this.d = (RoundImageView) r0;
        View r1 = r9.findViewById(R.id.tvName);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.tvName)");
        this.f = (YYTextView) r1;
        View r2 = r9.findViewById(R.id.tvTag);
        Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.tvTag)");
        YYTextView r3 = (YYTextView) r2;
        this.g = r3;
        View r4 = r9.findViewById(R.id.ivAvatar);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.ivAvatar)");
        this.h = (CircleImageView) r4;
        View r5 = r9.findViewById(R.id.ivAvatarSeat1);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.ivAvatarSeat1)");
        CircleImageView r6 = (CircleImageView) r5;
        this.i = r6;
        View r7 = r9.findViewById(R.id.ivAvatarSeat2);
        Intrinsics.checkNotNullExpressionValue(r7, "itemView.findViewById(R.id.ivAvatarSeat2)");
        CircleImageView r8 = (CircleImageView) r7;
        this.j = r8;
        View r10 = r9.findViewById(R.id.ivAvatarSeat3);
        Intrinsics.checkNotNullExpressionValue(r10, "itemView.findViewById(R.id.ivAvatarSeat3)");
        CircleImageView r11 = (CircleImageView) r10;
        this.k = r11;
        View r12 = r9.findViewById(R.id.tvOnlineCount);
        Intrinsics.checkNotNullExpressionValue(r12, "itemView.findViewById(R.id.tvOnlineCount)");
        YYTextView r13 = (YYTextView) r12;
        this.l = r13;
        this.m = kotlin.collections.r.p(new CircleImageView[]{r6, r8, r11});
        com.yy.weight.extensions.k.H(r3);
        com.yy.weight.extensions.k.H(r13);
        r9.setOnClickListener(new w2(this));
    }

    public static /* synthetic */ void w(x2 r0, View r1) {
        x(r0, r1);
    }

    private static final void x(x2 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.appbase.recommend.bean.c r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.appbase.recommend.common.c(r5), null, 2, null);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        y((com.yy.appbase.recommend.bean.c) r1);
    }

    public void y(@NotNull com.yy.appbase.recommend.bean.c r10) {
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.DATA);
        super.setData(r10);
        this.f.setText(r10.getName());
        this.l.setText(String.valueOf(r10.getCmemberJoined()));
        GroupChatClassificationData r0 = r10.getClassificationData();
        Integer r1 = null;
        if (r0 == null) goto L5;
        String r2 = r0.getName();
    L6:
        int r3 = 0;
        if (r2 != null) goto L9;
    L12:
        boolean r4 = true;
    L13:
        if (r4 == false) goto L15;
        com.yy.weight.extensions.k.E(this.g);
    L22:
        CircleImageView r5 = this.h;
        String r6 = r10.getOwnerAvatar();
        float r7 = 57;
        HgImageLoader.t(r5).l(r6).y(com.yy.base.utils.w0.d(r7), com.yy.base.utils.w0.d(r7)).m();
        Iterator<T> r8 = this.m.iterator();
    L24:
        if (r8.hasNext() == false) goto L35;
        Object r9 = r8.next();
        int r11 = r3 + 1;
        if (r3 >= 0) goto L28;
        kotlin.collections.r.v();
    L28:
        CircleImageView r12 = (CircleImageView) r9;
        String r13 = (String) kotlin.collections.r.k0(r10.getCmemberAvatars(), r3);
        if (r13 == null) goto L31;
        float r14 = 25;
        HgImageLoader.t(r12).l(r13).y(com.yy.base.utils.w0.d(r14), com.yy.base.utils.w0.d(r14)).m();
        com.yy.weight.extensions.k.Y(r12);
        Unit r15 = Unit.a;
    L32:
        if (r15 != null) goto L34;
        com.yy.weight.extensions.k.E(r12);
    L34:
        r3 = r11;
        goto L24
    L31:
        r15 = null;
        goto L32
    L35:
        GroupChatClassificationData r16 = r10.getClassificationData();
        if (r16 == null) goto L39;
        r1 = Integer.valueOf(r16.getId());
    L39:
        if (r1 == null) goto L45;
        if (r1.intValue() != 1) goto L45;
    L43:
        this.g.setBackgroundResource(R.drawable.bg_gradient_e077f0_bc6af8);
        this.d.setBackgroundResource(R.drawable.bg_gradient_ffffff_faeaff);
        this.d.setImageResource(R.drawable.bg_team_up_hall_make_friends);
        this.l.setTextColor(com.yy.base.utils.x0.b(R.color.color_6337e9));
        return;
    L45:
        if (r1 == null) goto L52;
        if (r1.intValue() != 3) goto L52;
        this.g.setBackgroundResource(R.drawable.bg_gradient_ffc717_ff9e17);
        this.d.setBackgroundResource(R.drawable.bg_gradient_ffffff_fcf2e2);
        this.d.setImageResource(R.drawable.bg_team_up_hall_game);
        YYTextView r17 = this.l;
        int r18 = R.color.color_ff8617;
    L50:
        r17.setTextColor(com.yy.base.utils.x0.b(r18));
        return;
    L52:
        if (r1 == null) goto L43;
        if (r1.intValue() != 4) goto L43;
        this.g.setBackgroundResource(R.drawable.bg_gradient_78dcb9_43cddb);
        this.d.setBackgroundResource(R.drawable.bg_gradient_ffffff_d6f9fc);
        this.d.setImageResource(R.drawable.bg_team_up_hall_hobbies);
        r17 = this.l;
        r18 = R.color.color_25c3b7;
        goto L50
    L15:
        YYTextView r19 = this.g;
        GroupChatClassificationData r20 = r10.getClassificationData();
        if (r20 == null) goto L20;
        String r21 = r20.getName();
        if (r21 == null) goto L20;
    L21:
        r19.setText(r21);
        com.yy.weight.extensions.k.Y(this.g);
    L20:
        r21 = "";
        goto L21
    L9:
        if (r2.length() == 0) goto L12;
        r4 = false;
        goto L13
    L5:
        r2 = null;
        goto L6
    }
}
