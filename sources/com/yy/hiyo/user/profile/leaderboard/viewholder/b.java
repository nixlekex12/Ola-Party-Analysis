package com.yy.hiyo.user.profile.leaderboard.viewholder;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes9.dex */
public class b extends RecyclerView.a0 {
    public YYTextView b;

    public b(@NonNull View r2) {
        super(r2);
        this.b = (YYTextView) r2.findViewById(R.id.tv_history_tips);
    }
}
