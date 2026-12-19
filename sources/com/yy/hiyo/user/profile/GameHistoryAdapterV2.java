package com.yy.hiyo.user.profile;

import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.live.party.R;
import com.yy.appbase.data.GameHistoryBean;

/* JADX INFO: loaded from: classes9.dex */
public class GameHistoryAdapterV2 extends BaseQuickAdapter<GameHistoryBean, BaseViewHolder> {
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    protected /* bridge */ /* synthetic */ void convert(BaseViewHolder r1, GameHistoryBean r2) {
        r(r1, r2);
    }

    protected void r(BaseViewHolder r4, GameHistoryBean r5) {
        if (r5 == null) goto L5;
        com.yy.base.imageloader.g.S((ImageView) r4.getView(R.id.rciv_game_cover), r5.iconUrl + com.yy.base.utils.x1.r(), R.drawable.ico_profile_default_avatar, R.drawable.ico_profile_default_avatar);
        r4.setText(R.id.tv_game_name, r5.gameName);
        r4.setText(R.id.tv_win_count, com.yy.base.utils.x0.k(R.string.profile_person_win) + " " + r5.winCount);
        return;
    }
}
