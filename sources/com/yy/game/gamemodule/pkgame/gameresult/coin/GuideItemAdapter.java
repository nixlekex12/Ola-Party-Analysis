package com.yy.game.gamemodule.pkgame.gameresult.coin;

import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.hiyo.coins.base.CoinActivityInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class GuideItemAdapter extends BaseQuickAdapter<CoinActivityInfo, BaseViewHolder> {

    @NotNull
    private List<CoinActivityInfo> i;

    public GuideItemAdapter(@NotNull List<CoinActivityInfo> r2) {
        Intrinsics.checkNotNullParameter(r2, "datas");
        super(R.layout.layout_dialog_gold_game_guide_item, r2);
        this.i = r2;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public /* bridge */ /* synthetic */ void convert(BaseViewHolder r1, CoinActivityInfo r2) {
        r(r1, r2);
    }

    protected void r(@NotNull BaseViewHolder r3, @Nullable CoinActivityInfo r4) {
        Intrinsics.checkNotNullParameter(r3, "helper");
        if (r4 == null) goto L6;
        RecycleImageView r0 = (RecycleImageView) r3.getView(R.id.iv_cover);
        TextView r5 = (TextView) r3.getView(R.id.tv_desc);
        g.Q(r0, r4.getCoverUrl());
        r5.setText(r4.getActivityName());
        return;
    }
}
