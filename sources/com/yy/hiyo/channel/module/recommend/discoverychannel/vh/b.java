package com.yy.hiyo.channel.module.recommend.discoverychannel.vh;

import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.module.recommend.base.bean.b1;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends BaseVH<b1> {

    @NotNull
    public static final a g = null;

    @NotNull
    private RoundImageView d;

    @NotNull
    private YYTextView f;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.discoverychannel.vh.b$a$a, reason: collision with other inner class name */
        public static final class C1432a extends BaseItemBinder<b1, b> {
            C1432a() {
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
            protected b q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.item_discovery_head_channel, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new b(r5);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<b1, b> a() {
            return new C1432a();
        }
    }

    static {
        g = new a(null);
    }

    public b(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3, null, 2, null);
        View r0 = r3.findViewById(R.id.iconIv);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.iconIv)");
        this.d = (RoundImageView) r0;
        View r1 = r3.findViewById(R.id.iconTv);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.iconTv)");
        this.f = (YYTextView) r1;
        r3.setOnClickListener(new com.yy.hiyo.channel.module.recommend.discoverychannel.vh.a(this));
    }

    public static /* synthetic */ void w(b r0, View r1) {
        x(r0, r1);
    }

    private static final void x(b r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.y();
    }

    private final void y() {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.b1;
        r0.arg1 = (int) getData().b();
        v.r().v(r0);
        if (getData().d() == false) goto L5;
        com.yy.hiyo.channel.module.recommend.discoverychannel.c r1 = com.yy.hiyo.channel.module.recommend.discoverychannel.c.a;
        String r2 = "100";
    L6:
        r1.e(r2);
        return;
    L5:
        r1 = com.yy.hiyo.channel.module.recommend.discoverychannel.c.a;
        r2 = String.valueOf(getData().b());
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        z((b1) r1);
    }

    public void z(@NotNull b1 r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        if (r4.d() == false) goto L5;
        com.yy.base.imageloader.g.P(this.d, R.drawable.icon_recommend_head_more);
        YYTextView r0 = this.f;
        String r1 = x0.k(R.string.short_tips_more_fun);
    L6:
        r0.setText(r1);
        if (r4.d() == false) goto L9;
        com.yy.hiyo.channel.module.recommend.discoverychannel.c.a.f("100");
        return;
    L9:
        com.yy.hiyo.channel.module.recommend.discoverychannel.c.a.f(String.valueOf(r4.b()));
        return;
    L5:
        com.yy.base.imageloader.g.C(this.d, r4.a(), 45, 45);
        r0 = this.f;
        r1 = r4.c();
        goto L6
    }
}
