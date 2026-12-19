package com.yy.hiyo.gamelist.home.adapter.item.bbspost;

import android.graphics.drawable.Drawable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.utils.x0;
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
public final class c extends a {

    @NotNull
    private final com.yy.hiyo.gamelist.databinding.g i;
    private final String j;
    private final String k;

    public c(@NotNull com.yy.hiyo.gamelist.databinding.g r3, @NotNull Function1<? super BbsPostItemData, Unit> r4) {
        Intrinsics.checkNotNullParameter(r3, "binding");
        Intrinsics.checkNotNullParameter(r4, "onClickAction");
        YYRelativeLayout r0 = r3.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, r4);
        this.i = r3;
        this.j = x1.s(140);
        this.k = x1.s(40);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        K((BbsPostItemData) r1);
    }

    protected void K(@NotNull BbsPostItemData r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.A(r5);
        RoundImageView r0 = this.i.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.cover");
        k.s(r0, r5.getPostCover() + this.j);
        CircleImageView r1 = this.i.b;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.avatar");
        k.t(r1, r5.getAvatar() + this.k, R.drawable.icon_avatar_default_male);
        this.i.d.setText(r5.getName());
        this.i.f.setText(r5.getTvName());
        Drawable r2 = x0.e(R.drawable.bg_44d7b6_circle_6);
        r2.setBounds(0, 0, r2.getIntrinsicWidth(), r2.getIntrinsicHeight());
        this.i.f.setCompoundDrawables(r2, null, null, null);
        J(r5, getLayoutPosition());
    }
}
