package com.yy.hiyo.gamelist.home.adapter.item.bbspost;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.weight.extensions.k;
import com.yy.weight.image.RoundImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends a {
    private final RoundImageView i;
    private final RecycleImageView j;
    private final YYTextView k;
    private final YYLinearLayout l;

    public e(@NotNull View r2, @NotNull Function1<? super BbsPostItemData, Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        Intrinsics.checkNotNullParameter(r3, "onClickAction");
        super(r2, r3);
        this.i = (RoundImageView) r2.findViewById(R.id.cover_iv);
        this.j = (RecycleImageView) r2.findViewById(R.id.video_play_iv);
        this.k = (YYTextView) r2.findViewById(R.id.content_tv);
        this.l = (YYLinearLayout) r2.findViewById(R.id.bottom_shadow_view);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        K((BbsPostItemData) r1);
    }

    protected void K(@NotNull BbsPostItemData r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        super.A(r8);
        this.l.setBackground(p.a(R.drawable.shadow_bbs_post_bottom));
        com.yy.base.imageloader.g.Q(this.i, CommonExtensionsKt.C(r8.getPostCover(), 130, 162, false, 4, null));
        if (r8.getVideoPost() == false) goto L5;
        RecycleImageView r0 = this.j;
        Intrinsics.checkNotNullExpressionValue(r0, "videoPlayIv");
        k.Y(r0);
    L7:
        if (kotlin.text.h.C(r8.getPostText()) == false) goto L9;
        YYTextView r9 = this.k;
        Intrinsics.checkNotNullExpressionValue(r9, "contentTv");
        k.E(r9);
        return;
    L9:
        YYTextView r1 = this.k;
        Intrinsics.checkNotNullExpressionValue(r1, "contentTv");
        k.Y(r1);
        this.k.setText(r8.getPostText());
        return;
    L5:
        RecycleImageView r2 = this.j;
        Intrinsics.checkNotNullExpressionValue(r2, "videoPlayIv");
        k.E(r2);
        goto L7
    }
}
