package com.yy.hiyo.channel.module.recommend.v2.viewholder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundImageView;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class i1 extends BaseVH<com.yy.hiyo.channel.module.recommend.base.bean.d0.a> {

    @NotNull
    public static final a h = null;

    @NotNull
    private final RoundImageView d;

    @NotNull
    private final YYTextView f;

    @NotNull
    private final YYTextView g;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v2.viewholder.i1$a$a, reason: collision with other inner class name */
        public static final class C1466a extends BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.d0.a, i1> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1466a(com.yy.appbase.common.event.c r1) {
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
            protected i1 q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.item_lottery_group_lottery, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                i1 r6 = new i1(r5);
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
        public final BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.d0.a, i1> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1466a(r2);
        }
    }

    static {
        h = new a(null);
    }

    public i1(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3, null, 2, null);
        View r0 = r3.findViewById(R.id.riv_cover);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.riv_cover)");
        this.d = (RoundImageView) r0;
        View r1 = r3.findViewById(R.id.tv_name);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.tv_name)");
        this.f = (YYTextView) r1;
        View r2 = r3.findViewById(R.id.tv_number);
        Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.tv_number)");
        this.g = (YYTextView) r2;
        r3.setOnClickListener(new h1(this));
    }

    public static /* synthetic */ void w(i1 r0, View r1) {
        x(r0, r1);
    }

    private static final void x(i1 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.hiyo.channel.module.recommend.v2.common.w r0 = new com.yy.hiyo.channel.module.recommend.v2.common.w(r2.getData().c());
        r0.e(r2.getData().a());
        com.yy.appbase.common.event.b.a.a(r4, r0, null, 2, null);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        y((com.yy.hiyo.channel.module.recommend.base.bean.d0.a) r1);
    }

    public void y(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.d0.a r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        super.setData(r8);
        RoundImageView r0 = this.d;
        String r1 = r8.b();
        if (r1 == null) goto L5;
        String r2 = CommonExtensionsKt.C(r1, 80, 0, false, 6, null);
    L6:
        com.yy.base.imageloader.g.R(r0, r2, R.drawable.icon_default_photo);
        this.f.setText(r8.d());
        YYTextView r3 = this.g;
        kotlin.jvm.internal.d0 r4 = kotlin.jvm.internal.d0.a;
        String r5 = com.yy.base.utils.x0.k(R.string.lottery_player_number);
        Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.lottery_player_number)");
        String r9 = String.format(r5, Arrays.copyOf(new Object[]{Long.valueOf(r8.e())}, 1));
        Intrinsics.checkNotNullExpressionValue(r9, "format(format, *args)");
        r3.setText(r9);
        return;
    L5:
        r2 = null;
        goto L6
    }
}
