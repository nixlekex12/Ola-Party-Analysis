package com.yy.hiyo.gamelist.home.adapter.item.bbspost;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x1;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends a {

    @NotNull
    private final com.yy.hiyo.gamelist.databinding.h i;
    private final String j;
    private final String k;

    public d(@NotNull com.yy.hiyo.gamelist.databinding.h r3, @NotNull Function1<? super BbsPostItemData, Unit> r4) {
        Intrinsics.checkNotNullParameter(r3, "binding");
        Intrinsics.checkNotNullParameter(r4, "onClickAction");
        YYRelativeLayout r0 = r3.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, r4);
        this.i = r3;
        this.j = x1.s(120);
        this.k = x1.s(34);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        K((BbsPostItemData) r1);
    }

    protected void K(@NotNull BbsPostItemData r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.A(r4);
        RoundImageView r0 = this.i.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.coverV2");
        k.s(r0, r4.getPostCover() + this.j);
        CircleImageView r1 = this.i.b;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.avatarV2");
        k.t(r1, r4.getAvatar() + this.k, R.drawable.icon_avatar_default_male);
        YYTextView r2 = this.i.d;
        String r3 = r4.getPost().getTitle();
        if (r3 != null) goto L5;
    L8:
        boolean r5 = true;
    L9:
        if (r5 == false) goto L11;
        String r6 = r4.getName();
    L12:
        r2.setText(r6);
        return;
    L11:
        r6 = r4.getPost().getTitle();
        goto L12
    L5:
        if (r3.length() == 0) goto L8;
        r5 = false;
        goto L9
    }
}
