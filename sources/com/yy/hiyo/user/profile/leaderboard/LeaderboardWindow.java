package com.yy.hiyo.user.profile.leaderboard;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.data.GameHistoryBean;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class LeaderboardWindow extends DefaultWindow {
    private Context a;
    private com.yy.hiyo.user.profile.leaderboard.a b;
    private SimpleTitleBar c;
    private RecyclerView d;

    class a implements View.OnClickListener {
        final /* synthetic */ LeaderboardWindow a;

        a(LeaderboardWindow r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            LeaderboardWindow.uc(this.a).onBack();
        }
    }

    public LeaderboardWindow(Context r2, com.yy.hiyo.user.profile.leaderboard.a r3) {
        super(r2, r3, "ProfileLeaderboard");
        this.a = r2;
        this.b = r3;
        wc();
    }

    static /* synthetic */ com.yy.hiyo.user.profile.leaderboard.a uc(LeaderboardWindow r0) {
        return r0.b;
    }

    private void wc() {
        View r0 = LayoutInflater.from(this.a).inflate(R.layout.window_profile_leaderboard, null);
        this.c = (SimpleTitleBar) r0.findViewById(R.id.stb_title);
        this.d = (RecyclerView) r0.findViewById(R.id.recycler_view_game);
        xc();
        LinearLayoutManager r1 = new LinearLayoutManager(this.a);
        this.d.setLayoutManager(r1);
        getBaseLayer().addView(r0);
    }

    private void xc() {
        this.c.setLeftTitle(x0.k(R.string.profile_games));
        this.c.C3(R.drawable.icon_nav_back, new a(this));
    }

    public void setWindowAdapter(List<GameHistoryBean> r3) {
        this.d.setAdapter(new b(r3));
    }
}
