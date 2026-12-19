package com.yy.hiyo.user.profile;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.live.party.R;
import com.yy.appbase.data.GameHistoryBean;
import com.yy.weight.image.RoundConerImageView;

/* JADX INFO: loaded from: classes9.dex */
public class GameHistoryAdapter extends BaseQuickAdapter<GameHistoryBean, BaseViewHolder> {
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    protected /* bridge */ /* synthetic */ void convert(BaseViewHolder r1, GameHistoryBean r2) {
        r(r1, r2);
    }

    protected void r(BaseViewHolder r5, GameHistoryBean r6) {
        if (r6 == null) goto L5;
        com.yy.base.imageloader.g.S((RoundConerImageView) r5.getView(R.id.rciv_game_cover), r6.iconUrl, R.drawable.ico_profile_default_avatar, R.drawable.ico_profile_default_avatar);
        r5.setText(R.id.tv_game_name, r6.gameName);
        String r0 = com.yy.base.utils.x0.k(R.string.play);
        SpannableString r1 = new SpannableString(r0 + " " + r6.totalCount);
        r1.setSpan(new ForegroundColorSpan(-1), 0, r0.length(), 33);
        r5.setText(R.id.tv_win_count, r1);
        return;
    }
}
