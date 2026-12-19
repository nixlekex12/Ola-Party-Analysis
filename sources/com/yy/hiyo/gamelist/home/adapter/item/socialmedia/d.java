package com.yy.hiyo.gamelist.home.adapter.item.socialmedia;

import android.view.View;
import android.widget.TextView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.d0;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class d extends com.yy.hiyo.gamelist.home.adapter.item.b<SocialMediaItemData> {

    @NotNull
    private final RecycleImageView f;

    @NotNull
    private final RecycleImageView g;

    @NotNull
    private final TextView h;

    public d(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3);
        View r0 = r3.findViewById(R.id.mediaBg);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.mediaBg)");
        this.f = (RecycleImageView) r0;
        View r1 = r3.findViewById(R.id.btnClose);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.btnClose)");
        RecycleImageView r2 = (RecycleImageView) r1;
        this.g = r2;
        View r4 = r3.findViewById(R.id.textMsg);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.textMsg)");
        this.h = (TextView) r4;
        r2.setOnClickListener(new c(this));
    }

    public static /* synthetic */ void I(d r0, View r1) {
        K(r0, r1);
    }

    public static /* synthetic */ void J(d r0) {
        O(r0);
    }

    private static final void K(d r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.L();
        c0 r2 = ServiceManagerProxy.d();
        if (r2 == null) goto L8;
        d0 r3 = (d0) r2.U(d0.class);
        if (r3 == null) goto L9;
        r3.WE();
        return;
    L9:
        return;
    }

    private final void L() {
        View r0 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(r0, "itemView");
        if (r0.getVisibility() == 8) goto L5;
        r0.setVisibility(8);
    L5:
        SocialMediaItemData r1 = w();
        if (r1 == null) goto L9;
        r1.setCanShow(false);
    L9:
        SocialMediaItemData r2 = w();
        if (r2 == null) goto L13;
        r2.notifyDataSetChange();
        return;
    }

    private static final void O(d r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.L();
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        M((SocialMediaItemData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void C(AItemData r1) {
        N((SocialMediaItemData) r1);
    }

    protected void M(@NotNull SocialMediaItemData r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.A(r3);
        if (r3.getCanShow() == false) goto L8;
        View r0 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(r0, "itemView");
        if (r0.getVisibility() == 0) goto L7;
        r0.setVisibility(0);
    L7:
        g.Q(this.f, r3.getInfo().d());
        this.h.setText(r3.getInfo().h());
        return;
    L8:
        View r4 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(r4, "itemView");
        if (r4.getVisibility() == 8) goto L13;
        r4.setVisibility(8);
        return;
    }

    protected void N(@NotNull SocialMediaItemData r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.C(r3);
        u.X(new b(this), 500);
    }
}
