package com.yy.hiyo.channel.module.recommend.v2.viewholder;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.hiyo.hgimage.HgImageLoader;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import net.ihago.channel.srv.themeroom.TagType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class q extends BaseVH<com.yy.appbase.recommend.bean.g> {

    @NotNull
    public static final a q = null;

    @NotNull
    private final RoundImageView d;

    @NotNull
    private final YYTextView f;

    @NotNull
    private final CircleImageView g;

    @NotNull
    private final CircleImageView h;

    @NotNull
    private final CircleImageView i;

    @NotNull
    private final CircleImageView j;

    @NotNull
    private final YYTextView k;

    @NotNull
    private final Group l;

    @NotNull
    private final YYTextView m;

    @NotNull
    private final RecycleImageView n;

    @NotNull
    private final RoundImageView o;
    private final int p;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v2.viewholder.q$a$a, reason: collision with other inner class name */
        public static final class C1477a extends BaseItemBinder<com.yy.appbase.recommend.bean.g, q> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1477a(com.yy.appbase.common.event.c r1) {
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
            protected q q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.channel_list_item_chat_theme_room, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                q r6 = new q(r5);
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
        public final BaseItemBinder<com.yy.appbase.recommend.bean.g, q> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1477a(r2);
        }
    }

    static {
        q = new a(null);
    }

    public q(@NotNull View r6) {
        Intrinsics.checkNotNullParameter(r6, "itemView");
        super(r6, null, 2, null);
        View r0 = r6.findViewById(R.id.ivCover);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.ivCover)");
        this.d = (RoundImageView) r0;
        View r1 = r6.findViewById(R.id.tvName);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.tvName)");
        this.f = (YYTextView) r1;
        View r2 = r6.findViewById(R.id.ivAvatar);
        Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.ivAvatar)");
        this.g = (CircleImageView) r2;
        View r3 = r6.findViewById(R.id.ivAvatarSeat1);
        Intrinsics.checkNotNullExpressionValue(r3, "itemView.findViewById(R.id.ivAvatarSeat1)");
        this.h = (CircleImageView) r3;
        View r4 = r6.findViewById(R.id.ivAvatarSeat2);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.ivAvatarSeat2)");
        this.i = (CircleImageView) r4;
        View r5 = r6.findViewById(R.id.ivAvatarSeat3);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.ivAvatarSeat3)");
        this.j = (CircleImageView) r5;
        View r7 = r6.findViewById(R.id.tvOnlineCount);
        Intrinsics.checkNotNullExpressionValue(r7, "itemView.findViewById(R.id.tvOnlineCount)");
        YYTextView r8 = (YYTextView) r7;
        this.k = r8;
        View r9 = r6.findViewById(R.id.groupLabel);
        Intrinsics.checkNotNullExpressionValue(r9, "itemView.findViewById(R.id.groupLabel)");
        this.l = (Group) r9;
        View r10 = r6.findViewById(R.id.tvLabel);
        Intrinsics.checkNotNullExpressionValue(r10, "itemView.findViewById(R.id.tvLabel)");
        YYTextView r11 = (YYTextView) r10;
        this.m = r11;
        View r12 = r6.findViewById(R.id.rivLabel);
        Intrinsics.checkNotNullExpressionValue(r12, "itemView.findViewById(R.id.rivLabel)");
        this.n = (RecycleImageView) r12;
        View r13 = r6.findViewById(R.id.ivFlag);
        Intrinsics.checkNotNullExpressionValue(r13, "itemView.findViewById(R.id.ivFlag)");
        this.o = (RoundImageView) r13;
        this.p = (com.yy.base.utils.a1.f().m() - CommonExtensionsKt.d(40).intValue()) / 2;
        r6.setOnClickListener(new p(this));
        com.yy.weight.extensions.k.H(r8);
        com.yy.weight.extensions.k.H(r11);
    }

    public static /* synthetic */ void w(q r0, View r1) {
        x(r0, r1);
    }

    private static final void x(q r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.appbase.recommend.bean.g r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.appbase.recommend.common.c(r5), null, 2, null);
        return;
    }

    private final List<com.yy.appbase.recommend.bean.s> y(List<com.yy.appbase.recommend.bean.s> r5) {
        if (r5.size() > 3) goto L5;
        return r5;
    L5:
        ArrayList r0 = new ArrayList();
        int r1 = Random.Default.nextInt(r5.size() - 3);
        if (r1 >= 0) goto L8;
        r1 = 0;
    L8:
        r0.add(r5.get(r1));
        int r2 = r1 + 1;
        r0.add(r5.get(r2));
        r0.add(r5.get(r2 + 1));
        return r0;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        z((com.yy.appbase.recommend.bean.g) r1);
    }

    public void z(@NotNull com.yy.appbase.recommend.bean.g r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        super.setData(r8);
        this.f.setText(r8.getName());
        if (TextUtils.isEmpty(r8.getGroupBgUrl()) == true) goto L5;
        com.yy.base.imageloader.g.D(this.d, r8.getGroupBgUrl(), this.p, CrashConfig.DEFAULT_MAX_NO_OF_LINES, R.drawable.bg_chat_theme_vh1);
    L6:
        CircleImageView r0 = this.g;
        String r1 = r8.getOwnerAvatar();
        float r2 = 94;
        HgImageLoader.t(r0).l(r1).y(com.yy.base.utils.w0.d(r2), com.yy.base.utils.w0.d(r2)).m();
        this.k.setText(String.valueOf(r8.getPlayerNum()));
        long r3 = r8.getPlayerNum();
        YYTextView r4 = this.k;
        if (r3 < 100) goto L9;
        float r5 = 10.0f;
    L10:
        r4.setTextSize(r5);
        List<com.yy.appbase.recommend.bean.s> r6 = r8.getUserOnSeats();
        if (r6 != null) goto L13;
    L16:
        boolean r7 = true;
    L17:
        if (r7 == true) goto L25;
        List<com.yy.appbase.recommend.bean.s> r9 = y(r8.getUserOnSeats());
        CircleImageView r10 = this.h;
        String r11 = r9.get(0).a();
        float r12 = 24;
        HgImageLoader.t(r10).l(r11).y(com.yy.base.utils.w0.d(r12), com.yy.base.utils.w0.d(r12)).m();
        if (r9.size() <= 1) goto L21;
        com.yy.weight.extensions.k.Y(this.i);
        CircleImageView r13 = this.i;
        String r14 = r9.get(1).a();
        HgImageLoader.t(r13).l(r14).y(com.yy.base.utils.w0.d(r12), com.yy.base.utils.w0.d(r12)).m();
    L23:
        if (r9.size() <= 2) goto L26;
        com.yy.weight.extensions.k.Y(this.j);
        CircleImageView r15 = this.j;
        String r16 = r9.get(2).a();
        HgImageLoader.t(r15).l(r16).y(com.yy.base.utils.w0.d(r12), com.yy.base.utils.w0.d(r12)).m();
    L44:
        if (TextUtils.isEmpty(r8.getTagId()) == false) goto L30;
    L32:
        com.yy.weight.extensions.k.E(this.o);     // Catch: Exception -> L34
        goto L36
    L30:
        if (Integer.parseInt(r8.getTagId()) != TagType.TAG_TYPE_HOT.getValue()) goto L32;
        com.yy.weight.extensions.k.Y(this.o);     // Catch: Exception -> L34
        this.o.setImageResource(R.drawable.icon_theme_hot_tag);     // Catch: Exception -> L34
    L36:
        if (r8.getFreeSeatNum() <= 0) goto L42;
        com.yy.weight.extensions.k.Y(this.l);
        com.yy.weight.extensions.k.Y(this.n);
        com.yy.weight.extensions.k.Y(this.m);
        if (r8.getFreeSeatNum() <= 1) goto L40;
        YYTextView r17 = this.m;
        StringBuilder r18 = new StringBuilder();
        r18.append(r8.getFreeSeatNum());
        String r19 = " SEATS";
    L41:
        r18.append(r19);
        r17.setText(r18.toString());
        return;
    L40:
        r17 = this.m;
        r18 = new StringBuilder();
        r18.append(r8.getFreeSeatNum());
        r19 = " SEAT";
        goto L41
    L42:
        com.yy.weight.extensions.k.E(this.l);
        com.yy.weight.extensions.k.E(this.n);
        com.yy.weight.extensions.k.E(this.m);
        return;
    L26:
        com.yy.weight.extensions.k.E(this.j);
        goto L44
    L21:
        com.yy.weight.extensions.k.E(this.i);
        goto L23
    L25:
        com.yy.base.imageloader.g.P(this.h, R.drawable.icon_avatar_default_male);
        com.yy.weight.extensions.k.E(this.i);
        goto L26
    L13:
        if (r6.isEmpty() == true) goto L16;
        r7 = false;
        goto L17
    L9:
        r5 = 14.0f;
        goto L10
    L5:
        com.yy.base.imageloader.g.P(this.d, R.drawable.bg_chat_theme_vh1);
        goto L6
    }
}
