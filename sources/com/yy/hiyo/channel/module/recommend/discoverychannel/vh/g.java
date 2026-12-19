package com.yy.hiyo.channel.module.recommend.discoverychannel.vh;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.i;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.module.recommend.base.bean.BaseClassifyChannelTab;
import com.yy.hiyo.channel.module.recommend.base.n;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g extends BaseVH<BaseClassifyChannelTab> {

    @NotNull
    public static final a h = null;

    @NotNull
    private YYTextView d;

    @NotNull
    private RecycleImageView f;

    @NotNull
    private final n g;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.discoverychannel.vh.g$a$a, reason: collision with other inner class name */
        public static final class C1434a extends BaseItemBinder<BaseClassifyChannelTab, g> {
            C1434a() {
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
                View r5 = r3.inflate(R.layout.item_left_sliding_head_channel, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new g(r5);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<BaseClassifyChannelTab, g> a() {
            return new C1434a();
        }
    }

    static {
        h = new a(null);
    }

    public g(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3, null, 2, null);
        View r0 = r3.findViewById(R.id.iconTv);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.iconTv)");
        this.d = (YYTextView) r0;
        View r1 = r3.findViewById(R.id.leftIcon);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.leftIcon)");
        this.f = (RecycleImageView) r1;
        com.hgrouter.service.b r2 = ServiceManagerProxy.getService(n.class);
        Intrinsics.checkNotNullExpressionValue(r2, "getService(IDiscoverChannelService::class.java)");
        this.g = (n) r2;
        r3.setOnClickListener(new f(this));
    }

    public static /* synthetic */ void w(g r0, View r1) {
        x(r0, r1);
    }

    private static final void x(g r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.g.o5(r2.getData());
        com.yy.hiyo.channel.module.recommend.discoverychannel.c.a.g(String.valueOf(r2.getData().getTabId()));
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        y((BaseClassifyChannelTab) r1);
    }

    public void y(@NotNull BaseClassifyChannelTab r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        this.d.setText(r3.getName());
        YYTextView r0 = this.d;
        if (r3.isSelect() == false) goto L5;
        String r1 = "#333333";
    L6:
        r0.setTextColor(i.e(r1));
        RecycleImageView r2 = this.f;
        if (r3.isSelect() == false) goto L9;
        int r4 = 0;
    L10:
        r2.setVisibility(r4);
        View r5 = this.itemView;
        if (r3.isSelect() == false) goto L13;
        int r6 = R.color.white;
    L14:
        r5.setBackground(x0.e(r6));
        return;
    L13:
        r6 = R.color.color_f1f4f8;
        goto L14
    L9:
        r4 = 8;
        goto L10
    L5:
        r1 = "#999999";
        goto L6
    }
}
