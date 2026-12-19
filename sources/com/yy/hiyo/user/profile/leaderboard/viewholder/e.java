package com.yy.hiyo.user.profile.leaderboard.viewholder;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundConerImageView;

/* JADX INFO: loaded from: classes9.dex */
public class e extends RecyclerView.a0 {
    public RoundConerImageView b;
    public YYTextView c;
    public YYTextView d;
    public YYTextView f;
    public YYTextView g;

    public e(View r2) {
        super(r2);
        this.b = (RoundConerImageView) r2.findViewById(R.id.rciv_game_cover);
        this.c = (YYTextView) r2.findViewById(R.id.tv_game_name);
        this.d = (YYTextView) r2.findViewById(R.id.tv_game_type);
        this.f = (YYTextView) r2.findViewById(R.id.tv_game_play_count);
        this.g = (YYTextView) r2.findViewById(R.id.tv_game_win_count);
    }
}
