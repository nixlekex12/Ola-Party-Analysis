package com.yy.hiyo.channel.module.recommend.v2.viewholder;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.hiyo.hgimage.HgImageLoader;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class o extends BaseVH<com.yy.appbase.recommend.bean.g> {

    @NotNull
    public static final a k = null;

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
    private final YYTextView j;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v2.viewholder.o$a$a, reason: collision with other inner class name */
        public static final class C1474a extends BaseItemBinder<com.yy.appbase.recommend.bean.g, o> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1474a(com.yy.appbase.common.event.c r1) {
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
            protected o q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.channel_list_group_chat_theme_room_item, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(R.layou…room_item, parent, false)");
                o r0 = new o(r6);
                r0.v(this.b);
                return r0;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.appbase.recommend.bean.g, o> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1474a(r2);
        }
    }

    static {
        k = new a(null);
    }

    public o(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3, null, 2, null);
        View r0 = r3.findViewById(R.id.ivCover);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.ivCover)");
        this.d = (RoundImageView) r0;
        View r1 = r3.findViewById(R.id.tvName);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.tvName)");
        this.f = (YYTextView) r1;
        View r2 = r3.findViewById(R.id.ivAvatar);
        Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.ivAvatar)");
        this.g = (CircleImageView) r2;
        View r4 = r3.findViewById(R.id.ivAvatarSeat1);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.ivAvatarSeat1)");
        this.h = (CircleImageView) r4;
        View r5 = r3.findViewById(R.id.ivAvatarSeat2);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.ivAvatarSeat2)");
        this.i = (CircleImageView) r5;
        View r6 = r3.findViewById(R.id.tvOnlineCount);
        Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.tvOnlineCount)");
        YYTextView r7 = (YYTextView) r6;
        this.j = r7;
        com.yy.weight.extensions.k.H(r7);
        r3.setOnClickListener(new n(this));
        com.yy.weight.press.d.d(r3, true);
    }

    public static /* synthetic */ void w(o r0, View r1) {
        x(r0, r1);
    }

    private static final void x(o r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.appbase.recommend.bean.g r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.hiyo.channel.module.recommend.v2.common.m(r5), null, 2, null);
        return;
    }

    private final List<com.yy.appbase.recommend.bean.s> y(List<com.yy.appbase.recommend.bean.s> r5) {
        if (r5.size() > 2) goto L5;
        return r5;
    L5:
        ArrayList r0 = new ArrayList();
        int r1 = Random.Default.nextInt(r5.size() - 2);
        if (r1 >= 0) goto L8;
        r1 = 0;
    L8:
        r0.add(r5.get(r1));
        r0.add(r5.get(r1 + 1));
        return r0;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        z((com.yy.appbase.recommend.bean.g) r1);
    }

    public void z(@NotNull com.yy.appbase.recommend.bean.g r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        super.setData(r7);
        if (TextUtils.isEmpty(r7.getGroupBgUrl()) == true) goto L5;
        com.yy.base.imageloader.g.D(this.d, r7.getGroupBgUrl(), 140, 140, R.drawable.bg_chat_theme_vh1);
    L6:
        CircleImageView r0 = this.g;
        String r1 = r7.getOwnerAvatar();
        float r2 = 57;
        HgImageLoader.t(r0).l(r1).y(com.yy.base.utils.w0.d(r2), com.yy.base.utils.w0.d(r2)).m();
        this.f.setText(r7.getName());
        this.j.setText(String.valueOf(r7.getPlayerNum()));
        long r3 = r7.getPlayerNum();
        YYTextView r4 = this.j;
        if (r3 < 100) goto L9;
        float r5 = 10.0f;
    L10:
        r4.setTextSize(r5);
        List<com.yy.appbase.recommend.bean.s> r6 = r7.getUserOnSeats();
        if (r6 != null) goto L13;
    L16:
        boolean r8 = true;
    L17:
        if (r8 == true) goto L21;
        List<com.yy.appbase.recommend.bean.s> r9 = y(r7.getUserOnSeats());
        CircleImageView r10 = this.h;
        String r11 = r9.get(0).a();
        float r12 = 25;
        HgImageLoader.t(r10).l(r11).y(com.yy.base.utils.w0.d(r12), com.yy.base.utils.w0.d(r12)).m();
        if (r9.size() <= 1) goto L22;
        com.yy.weight.extensions.k.Y(this.i);
        CircleImageView r13 = this.i;
        String r14 = r9.get(1).a();
        HgImageLoader.t(r13).l(r14).y(com.yy.base.utils.w0.d(r12), com.yy.base.utils.w0.d(r12)).m();
        return;
    L22:
        com.yy.weight.extensions.k.E(this.i);
        return;
    L21:
        com.yy.base.imageloader.g.P(this.h, R.drawable.icon_avatar_default_male);
        goto L22
    L13:
        if (r6.isEmpty() == true) goto L16;
        r8 = false;
        goto L17
    L9:
        r5 = 14.0f;
        goto L10
    L5:
        com.yy.base.imageloader.g.P(this.d, R.drawable.bg_chat_theme_vh1);
        goto L6
    }
}
