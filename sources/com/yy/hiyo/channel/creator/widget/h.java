package com.yy.hiyo.channel.creator.widget;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.service.x;
import com.yy.weight.image.RoundImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class h extends BaseItemBinder.ViewHolder<MyJoinChannelItem> {

    @NotNull
    public static final a h = null;

    @NotNull
    private final x b;
    private final RoundImageView c;
    private final YYTextView d;
    private final YYTextView f;
    private final RecycleImageView g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        h = new a(null);
    }

    public h(@NotNull View r3, @NotNull final Function1<? super MyJoinChannelItem, Unit> r4) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        Intrinsics.checkNotNullParameter(r4, "onClickListener");
        super(r3);
        com.hgrouter.service.b r0 = ServiceManagerProxy.getService(x.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getService(ICreatedChannelService::class.java)");
        this.b = (x) r0;
        this.c = (RoundImageView) r3.findViewById(R.id.ivChannelAvatar);
        this.d = (YYTextView) r3.findViewById(R.id.ivChannelName);
        this.f = (YYTextView) r3.findViewById(R.id.memberCount);
        this.g = (RecycleImageView) r3.findViewById(R.id.selectChannel);
        r3.setOnClickListener(new g(this, r4));
    }

    public static /* synthetic */ void s(h r0, Function1 r1, View r2) {
        t(r0, r1, r2);
    }

    private static final void t(h r2, Function1 r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$onClickListener");
        if (r2.getData() != null) goto L5;
        return;
    L5:
        x r5 = r2.b;
        String r0 = r2.getData().cid;
        Intrinsics.checkNotNullExpressionValue(r0, "data.cid");
        r5.Au(r0);
        MyJoinChannelItem r6 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r6, RemoteMessageConst.DATA);
        r3.invoke(r6);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(MyJoinChannelItem r1) {
        u(r1);
    }

    public void u(@NotNull MyJoinChannelItem r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        this.d.setText(r5.name);
        com.yy.base.imageloader.g.C(this.c, r5.channelAvatar, 45, 45);
        int r3 = 0;
        this.f.setText(x0.l(R.string.my_channel_member_count_tip, new Object[]{Long.valueOf(r5.roleCount)}));
        RecycleImageView r0 = this.g;
        if (Intrinsics.c(this.b.Qh(), r5.cid) == true) goto L6;
        r3 = 4;
    L6:
        r0.setVisibility(r3);
    }
}
