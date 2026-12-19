package com.yy.hiyo.channel.module.recommend.v2.viewholder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class u extends BaseVH<com.yy.hiyo.channel.module.recommend.base.bean.i> {

    @NotNull
    public static final a h = null;

    @NotNull
    private RoundImageView d;

    @NotNull
    private YYTextView f;

    @NotNull
    private YYTextView g;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v2.viewholder.u$a$a, reason: collision with other inner class name */
        public static final class C1481a extends BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.i, u> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1481a(com.yy.appbase.common.event.c r1) {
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
            protected u q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.item_follow_reminder_layout, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                u r6 = new u(r5);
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
        public final BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.i, u> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1481a(r2);
        }
    }

    static {
        h = new a(null);
    }

    public u(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3, null, 2, null);
        View r0 = r3.findViewById(R.id.iv_header);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.iv_header)");
        this.d = (RoundImageView) r0;
        View r1 = r3.findViewById(R.id.tv_name);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.tv_name)");
        this.f = (YYTextView) r1;
        View r2 = r3.findViewById(R.id.tv_desc);
        Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.tv_desc)");
        this.g = (YYTextView) r2;
        r3.setOnClickListener(new t(this));
    }

    public static /* synthetic */ void w(u r0, View r1) {
        x(r0, r1);
    }

    private static final void x(u r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.hiyo.channel.module.recommend.base.bean.i r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.hiyo.channel.module.recommend.v2.common.i(r5), null, 2, null);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        y((com.yy.hiyo.channel.module.recommend.base.bean.i) r1);
    }

    public void y(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.i r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.setData(r6);
        com.yy.base.imageloader.g.S(this.d, r6.a() + com.yy.base.utils.x1.s(75), R.drawable.icon_avatar_default_female, com.yy.appbase.ui.utils.b.a(0));
        this.f.setText(r6.d());
        YYTextView r0 = this.g;
        if (r6.i() != r6.f()) goto L5;
        int r7 = R.string.title_follow_reminder_owner;
    L6:
        r0.setText(com.yy.base.utils.x0.k(r7));
        return;
    L5:
        r7 = R.string.title_follow_reminder_in_channel;
        goto L6
    }
}
