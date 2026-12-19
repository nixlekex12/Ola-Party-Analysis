package com.yy.hiyo.gamelist.home.adapter.item.rubygame;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.i;
import com.yy.base.utils.x0;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.RoundImageView;
import com.yy.weight.press.d;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends com.yy.hiyo.gamelist.home.adapter.item.b<RubyGameItemData> {

    @NotNull
    private final View f;

    @NotNull
    private final YYTextView g;

    @NotNull
    private final YYTextView h;

    @NotNull
    private final RoundImageView i;

    @NotNull
    private final com.yy.hiyo.gamelist.home.adapter.item.base.b j;

    public a(@NotNull View r8) {
        Intrinsics.checkNotNullParameter(r8, "itemLayout");
        super(r8);
        this.f = r8;
        View r0 = r8.findViewById(R.id.mTvName);
        Intrinsics.checkNotNullExpressionValue(r0, "itemLayout.findViewById(R.id.mTvName)");
        this.g = (YYTextView) r0;
        View r1 = r8.findViewById(R.id.mTvPlayerNum);
        Intrinsics.checkNotNullExpressionValue(r1, "itemLayout.findViewById(R.id.mTvPlayerNum)");
        this.h = (YYTextView) r1;
        View r2 = r8.findViewById(R.id.mIvCover);
        Intrinsics.checkNotNullExpressionValue(r2, "itemLayout.findViewById(R.id.mIvCover)");
        this.i = (RoundImageView) r2;
        d.c(r8);
        View r9 = r8.findViewById(R.id.mDownloadHolderView);
        Intrinsics.checkNotNullExpressionValue(r9, "itemLayout.findViewById(R.id.mDownloadHolderView)");
        this.j = new com.yy.hiyo.gamelist.home.adapter.item.base.b((YYPlaceHolderView) r9, false, false, 6, null);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        I((RubyGameItemData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public void F() {
        super.F();
        this.j.q();
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public void G(int r1) {
        super.G(r1);
        this.j.r();
    }

    protected void I(@NotNull RubyGameItemData r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.A(r6);
        this.j.l(true, true, false, false);
        this.j.k(6);
        this.g.setText(r6.title);
        if (r6.desc.length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        YYTextView r1 = this.h;
        String r2 = r6.desc;
    L9:
        r1.setText(r2);
        this.i.setLoadingColor(i.c(r6.bgColor));
        g.Q(this.i, r6.getCover());
        this.j.p(r6.getLayoutParamInfo().a() - CommonExtensionsKt.d(30).intValue());
        this.j.i(r6);
        this.f.getLayoutParams().width = r6.getLayoutParamInfo().c();
        this.f.getLayoutParams().height = r6.getLayoutParamInfo().b();
        this.i.getLayoutParams().height = r6.getLayoutParamInfo().a();
        return;
    L8:
        r1 = this.h;
        r2 = x0.l(R.string.home_ruby_game_play_num, new Object[]{Integer.valueOf(r6.player)});
        goto L9
    L5:
        r0 = false;
        goto L6
    }
}
