package com.yy.hiyo.gamelist.home.data.parse;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x1;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.rec.srv.home.ClientEntType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class u0 extends com.yy.hiyo.gamelist.home.adapter.item.b<TopEntryItemData> {

    @NotNull
    private static final a i = null;

    @NotNull
    private static final String j = null;
    private final RecycleImageView f;
    private final YYTextView g;
    private final YYImageView h;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        i = new a(null);
        String r0 = x1.v(CommonExtensionsKt.d(46).intValue(), CommonExtensionsKt.d(42).intValue(), true);
        Intrinsics.checkNotNullExpressionValue(r0, "getThumbnailPostfixPx(46…p2Px(), 42.dp2Px(), true)");
        j = r0;
    }

    public u0(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
        this.f = (RecycleImageView) r2.findViewById(R.id.icon);
        this.g = (YYTextView) r2.findViewById(R.id.title);
        this.h = (YYImageView) r2.findViewById(R.id.ivRedPoint);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        I((TopEntryItemData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void C(AItemData r1) {
        J((TopEntryItemData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void D(AItemData r1) {
        K((TopEntryItemData) r1);
    }

    protected void I(@NotNull TopEntryItemData r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.A(r4);
        RecycleImageView r0 = this.f;
        Intrinsics.checkNotNullExpressionValue(r0, RemoteMessageConst.Notification.ICON);
        com.yy.weight.extensions.k.t(r0, r4.bgImgUrl + j, R.mipmap.ic_launcher);
        this.g.setText(r4.title);
        int r1 = r4.entType;
        if (r1 != ClientEntType.ClientClassifyEntTypeCategories.getValue()) goto L8;
        if (r4.gameClassifyPoint == false) goto L12;
    L6:
        YYImageView r5 = this.h;
        Intrinsics.checkNotNullExpressionValue(r5, "ivRedPoint");
        com.yy.weight.extensions.k.Y(r5);
        return;
    L12:
        YYImageView r6 = this.h;
        Intrinsics.checkNotNullExpressionValue(r6, "ivRedPoint");
        com.yy.weight.extensions.k.E(r6);
        return;
    L8:
        if (r1 != ClientEntType.ClientClassifyEntTypeGameRank.getValue()) goto L12;
        if (r4.gameRankPoint == false) goto L12;
        goto L12
    }

    protected void J(@NotNull TopEntryItemData r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.C(r3);
        com.yy.appbase.service.i0 r0 = (com.yy.appbase.service.i0) ServiceManagerProxy.getService(com.yy.appbase.service.i0.class);
        String r4 = r3.jumpUri;
        if (r4 != null) goto L5;
        r4 = "";
    L5:
        r0.oe(r4, 3);
    }

    protected void K(@NotNull TopEntryItemData r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.D(r2);
        I(r2);
    }
}
