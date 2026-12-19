package com.yy.hiyo.gamelist.home.data.parse;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x1;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.ui.widget.flipper.FixedViewFlipper;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class j extends d {

    @NotNull
    private final com.yy.hiyo.gamelist.databinding.i g;

    @NotNull
    private final String h;

    public j(@NotNull com.yy.hiyo.gamelist.databinding.i r4, @NotNull Function2<? super BbsTagItemData, ? super Integer, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        Intrinsics.checkNotNullParameter(r5, "onClickAction");
        YYRelativeLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, r5);
        this.g = r4;
        String r6 = x1.v(CommonExtensionsKt.d(150).intValue(), CommonExtensionsKt.d(160).intValue(), true);
        Intrinsics.checkNotNullExpressionValue(r6, "getThumbnailPostfixPx(15…2Px(), 160.dp2Px(), true)");
        this.h = r6;
        com.yy.weight.press.d.c(this.itemView);
        View r7 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(r7, "itemView");
        com.yy.weight.extensions.k.z(r7, 0.4f, CommonExtensionsKt.d(4).floatValue(), CommonExtensionsKt.d(10).floatValue());
        FixedViewFlipper r8 = r4.c;
        r8.setInAnimation(this.itemView.getContext(), R.anim.loop_view_flip_in);
        r8.getInAnimation().setDuration(600);
        r8.setOutAnimation(this.itemView.getContext(), R.anim.loop_view_flip_out);
        r8.getOutAnimation().setDuration(600);
    }

    private final String K(long r2) {
        return com.yy.base.utils.s0.a.c(r2);
    L4:
        e = move-exception;
        com.yy.base.logger.m.e("HomeUiParse_BbsTag", e);
        return "";
    }

    private final void L(BbsTagItemData r8) {
        this.g.c.removeAllViews();
        YYTextView r0 = new YYTextView(this.itemView.getContext());
        r0.setTextSize(11.0f);
        r0.setTextColor(com.yy.base.utils.i.e("#99FFFFFF"));
        r0.setText(CommonExtensionsKt.e(R.string.short_tips_home_bbs_post_number, new String[]{K(r8.getTagBean().getUseCount())}));
        YYTextView r4 = new YYTextView(this.itemView.getContext());
        r4.setTextSize(11.0f);
        r4.setTextColor(com.yy.base.utils.i.e("#99FFFFFF"));
        r4.setText(CommonExtensionsKt.e(R.string.short_tips_home_bbs_people_number, new String[]{K(r8.getTagBean().getMFansNum())}));
        this.g.c.addView(r0);
        this.g.c.addView(r4);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        I((BbsTagItemData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public void F() {
        super.F();
        this.g.c.startFlipping();
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public void G(int r1) {
        super.G(r1);
        this.g.c.stopFlipping();
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.d
    protected void I(@NotNull BbsTagItemData r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.I(r6);
        com.yy.base.logger.m.l("HomeUiParse_BbsTag", "onBindView " + r6.getTagBean(), new Object[0]);
        TagBean r0 = r6.getTagBean();
        com.yy.base.imageloader.g.s0(this.g.b, r0.getMImage() + this.h).x(5).p(R.drawable.tag_detail_default_bg).w(false).y(CommonExtensionsKt.d(150).intValue(), CommonExtensionsKt.d(160).intValue()).m();
        this.g.d.setText(r0.getMText());
        L(r6);
    }
}
