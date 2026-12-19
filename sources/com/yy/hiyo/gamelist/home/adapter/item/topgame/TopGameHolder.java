package com.yy.hiyo.gamelist.home.adapter.item.topgame;

import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder;
import com.yy.hiyo.gamelist.home.ui.k;
import com.yy.weight.image.RoundImageView;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.d;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class TopGameHolder extends BaseGameHolder<TopGameData> {
    private final int q;

    @NotNull
    private final String r;

    @Nullable
    private RoundImageView s;

    @Nullable
    private YYTextView t;

    @Nullable
    private YYTextView u;

    @Nullable
    private RoundImageView v;

    public TopGameHolder(@NotNull View r6) {
        Intrinsics.checkNotNullParameter(r6, "itemView");
        super(r6, 0, 2, null);
        int r1 = w0.d(105.0f);
        this.q = r1;
        String r2 = x1.v(r1, r1, true);
        Intrinsics.checkNotNullExpressionValue(r2, "getThumbnailPostfixPx(IT…_WIDTH, ITEM_WIDTH, true)");
        this.r = r2;
        RoundImageView r3 = (RoundImageView) r6.findViewById(R.id.icon_card_bg);
        this.s = r3;
        if (r3 == null) goto L9;
        ViewGroup.LayoutParams r4 = r3.getLayoutParams();
        if (r4 == null) goto L8;
        r4.width = k.a();
        r3.setLayoutParams(r4);
        goto L9
    L8:
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    L9:
        this.t = (YYTextView) r6.findViewById(R.id.tv_name);
        this.u = (YYTextView) r6.findViewById(R.id.tv_desc);
        this.v = (RoundImageView) r6.findViewById(R.id.bottom_card_bg);
        S(true, false, true, false);
    }

    public static final /* synthetic */ YYTextView X(TopGameHolder r0) {
        return r0.u;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder, com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        Z((TopGameData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder
    public /* bridge */ /* synthetic */ void P(RoundImageView r1, AGameItemData r2) {
        Y(r1, (TopGameData) r2);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder
    public /* bridge */ /* synthetic */ void Q(AGameItemData r1) {
        Z((TopGameData) r1);
    }

    protected void Y(@NotNull RoundImageView r2, @NotNull TopGameData r3) {
        Intrinsics.checkNotNullParameter(r2, "bgImageView");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        com.yy.weight.extensions.k.s(r2, r3.squareCover + this.r);
    }

    protected void Z(@NotNull TopGameData r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.Q(r4);
        YYTextView r0 = this.t;
        if (r0 == null) goto L6;
        r0.setText(r4.title);
    L6:
        ChainSpan.b.c(ChainSpan.h, null, 1, null).append(r4.desc).d().o(R.drawable.top_game_icon_enter, d.a(w0.d(12.0f), w0.d(10.0f))).a(new TopGameHolder$onBindView$1(this)).build();
    }
}
