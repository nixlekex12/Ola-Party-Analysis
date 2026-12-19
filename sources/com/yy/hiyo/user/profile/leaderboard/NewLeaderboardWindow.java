package com.yy.hiyo.user.profile.leaderboard;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.framework.common.ContainerUtils;
import com.live.party.R;
import com.yy.appbase.data.GameHistoryBean;
import com.yy.appbase.deeplink.InnerDLSource;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q2;
import com.yy.appbase.unifyconfig.config.r2;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.base.bean.TeamUpGameInfoBean;
import com.yy.hiyo.channel.base.service.m1;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.user.profile.leaderboard.bean.NewGameHistoryBean;
import java.util.ArrayList;
import java.util.List;
import me.drakeet.multitype.f;

/* JADX INFO: loaded from: classes9.dex */
public class NewLeaderboardWindow extends DefaultWindow {
    private Context a;
    private com.yy.hiyo.user.profile.leaderboard.a b;
    private SimpleTitleBar c;
    private View d;
    private RecyclerView f;
    private List<Object> g;
    private f h;

    class a extends me.drakeet.multitype.d<GameHistoryBean, com.yy.hiyo.user.profile.leaderboard.viewholder.e> {
        final /* synthetic */ NewLeaderboardWindow b;

        /* JADX INFO: renamed from: com.yy.hiyo.user.profile.leaderboard.NewLeaderboardWindow$a$a, reason: collision with other inner class name */
        class ViewOnClickListenerC2409a implements View.OnClickListener {
            final /* synthetic */ GameHistoryBean a;
            final /* synthetic */ a b;

            ViewOnClickListenerC2409a(a r1, GameHistoryBean r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View r8) {
                GameInfo r9 = ((i) ServiceManagerProxy.getService(i.class)).getGameInfoByGid(this.a.gameId);
                if (r9 != null) goto L5;
            L7:
                StringBuilder r10 = new StringBuilder();
                r10.append("hago://game/jumpGame?scrollTo=true&gameId=");
                r10.append(this.a.gameId);
                r10.append("&in_ddl_source=");
                r10.append(InnerDLSource.PROFILE);
                String r6 = "&dl_param_1=5&";
            L8:
                r10.append(r6);
                r10.append("first_ent_type");
                r10.append("=9&");
                r10.append("second_ent_type");
                r10.append("=1&");
                r10.append("third_ent_type");
                r10.append("=2");
                String r11 = r10.toString();
                ((i0) ServiceManagerProxy.c().U(i0.class)).nO(r11);
                return;
            L5:
                if (r9.fromSource != GameInfoSource.FLOAT_PLAY) goto L7;
                r10 = new StringBuilder();
                r10.append("hago://float/play?type=1&playId=");
                r10.append(this.a.gameId);
                r6 = ContainerUtils.FIELD_DELIMITER;
                goto L8
            }
        }

        a(NewLeaderboardWindow r1) {
            this.b = r1;
        }

        @Override // me.drakeet.multitype.d
        protected /* bridge */ /* synthetic */ void d(@NonNull RecyclerView.a0 r1, @NonNull GameHistoryBean r2) {
            k((com.yy.hiyo.user.profile.leaderboard.viewholder.e) r1, r2);
        }

        @Override // me.drakeet.multitype.d
        @NonNull
        protected /* bridge */ /* synthetic */ RecyclerView.a0 f(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return l(r1, r2);
        }

        protected void k(@NonNull com.yy.hiyo.user.profile.leaderboard.viewholder.e r8, @NonNull GameHistoryBean r9) {
            g.S(r8.b, r9.iconUrl, R.drawable.ico_profile_default_avatar, R.drawable.ico_profile_default_avatar);
            r8.c.setText(r9.gameName);
            r8.f.setText(x0.k(R.string.game_history_play) + " " + r9.totalCount);
            switch(r9.gameMode) {
                case 1: goto L25;
                case 2: goto L24;
                case 3: goto L22;
                case 4: goto L18;
                case 5: goto L16;
                case 6: goto L6;
                default: goto L24;
            };
        L16:
            r8.d.setVisibility(0);
            r8.d.setText(x0.l(R.string.team_game_room_player_count_tips, new Object[]{Integer.valueOf(r9.playerCount)}));
            YYTextView r0 = r8.g;
            StringBuilder r3 = new StringBuilder();
        L23:
            r3.append(x0.k(R.string.profile_best_record));
            r3.append(" ");
            r3.append(r9.historyBestScore);
            String r1 = r3.toString();
        L27:
            r0.setText(r1);
        L29:
            if (NewLeaderboardWindow.uc(this.b) == false) goto L32;
            r8.itemView.setOnClickListener(new ViewOnClickListenerC2409a(this, r9));
            return;
        L32:
            return;
        L22:
            r8.d.setVisibility(0);
            r8.d.setText(x0.k(R.string.game_mode_stand_alone));
            r0 = r8.g;
            r3 = new StringBuilder();
            goto L23
        L24:
            r8.d.setVisibility(8);
            goto L29
        L25:
            r8.d.setVisibility(8);
            r0 = r8.g;
            StringBuilder r2 = new StringBuilder();
        L26:
            r2.append(x0.k(R.string.profile_game_win));
            r2.append(" ");
            r2.append(r9.winCount);
            r1 = r2.toString();
            goto L27
        L6:
            if (TextUtils.isEmpty(r9.tag) == true) goto L8;
            r8.d.setVisibility(0);
            r8.d.setText(r9.tag);
        L9:
            int r4 = r9.subMode;
            if (r4 != 1000) goto L13;
            r0 = r8.g;
            r3 = new StringBuilder();
            goto L23
        L13:
            if (r4 != 1001) goto L15;
            r0 = r8.g;
            r2 = new StringBuilder();
            goto L26
        L15:
            r0 = r8.g;
            r1 = "";
            goto L27
        L8:
            r8.d.setVisibility(8);
            goto L9
        L18:
            if (TextUtils.isEmpty(r9.tag) == true) goto L20;
            r8.d.setVisibility(0);
            r8.d.setText(r9.tag);
        L21:
            r0 = r8.g;
            r2 = new StringBuilder();
            goto L26
        L20:
            r8.d.setVisibility(8);
            goto L21
        }

        @NonNull
        protected com.yy.hiyo.user.profile.leaderboard.viewholder.e l(@NonNull LayoutInflater r3, @NonNull ViewGroup r4) {
            return new com.yy.hiyo.user.profile.leaderboard.viewholder.e(r3.inflate(R.layout.view_leaderboard_item, r4, false));
        }
    }

    class b extends me.drakeet.multitype.d<com.yy.hiyo.user.profile.leaderboard.bean.a, com.yy.hiyo.user.profile.leaderboard.viewholder.a> {
        final /* synthetic */ NewLeaderboardWindow b;

        b(NewLeaderboardWindow r1) {
            this.b = r1;
        }

        @Override // me.drakeet.multitype.d
        protected /* bridge */ /* synthetic */ void d(@NonNull RecyclerView.a0 r1, @NonNull com.yy.hiyo.user.profile.leaderboard.bean.a r2) {
            k((com.yy.hiyo.user.profile.leaderboard.viewholder.a) r1, r2);
        }

        @Override // me.drakeet.multitype.d
        @NonNull
        protected /* bridge */ /* synthetic */ RecyclerView.a0 f(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return l(r1, r2);
        }

        protected void k(@NonNull com.yy.hiyo.user.profile.leaderboard.viewholder.a r2, @NonNull com.yy.hiyo.user.profile.leaderboard.bean.a r3) {
            r2.b.setText(r3.a + " games you both like");
        }

        @NonNull
        protected com.yy.hiyo.user.profile.leaderboard.viewholder.a l(@NonNull LayoutInflater r3, @NonNull ViewGroup r4) {
            return new com.yy.hiyo.user.profile.leaderboard.viewholder.a(r3.inflate(R.layout.litem_game_new_history, r4, false));
        }
    }

    class c extends me.drakeet.multitype.d<com.yy.hiyo.user.profile.leaderboard.bean.b, com.yy.hiyo.user.profile.leaderboard.viewholder.b> {
        final /* synthetic */ NewLeaderboardWindow b;

        c(NewLeaderboardWindow r1) {
            this.b = r1;
        }

        @Override // me.drakeet.multitype.d
        protected /* bridge */ /* synthetic */ void d(@NonNull RecyclerView.a0 r1, @NonNull com.yy.hiyo.user.profile.leaderboard.bean.b r2) {
            k((com.yy.hiyo.user.profile.leaderboard.viewholder.b) r1, r2);
        }

        @Override // me.drakeet.multitype.d
        @NonNull
        protected /* bridge */ /* synthetic */ RecyclerView.a0 f(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return l(r1, r2);
        }

        protected void k(@NonNull com.yy.hiyo.user.profile.leaderboard.viewholder.b r1, @NonNull com.yy.hiyo.user.profile.leaderboard.bean.b r2) {
            r1.b.setText("Other Game");
        }

        @NonNull
        protected com.yy.hiyo.user.profile.leaderboard.viewholder.b l(@NonNull LayoutInflater r3, @NonNull ViewGroup r4) {
            return new com.yy.hiyo.user.profile.leaderboard.viewholder.b(r3.inflate(R.layout.litem_game_new_history, r4, false));
        }
    }

    class d implements View.OnClickListener {
        final /* synthetic */ NewLeaderboardWindow a;

        d(NewLeaderboardWindow r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            ((m1) ServiceManagerProxy.getService(m1.class)).iH(this.a.getContext());
        }
    }

    class e implements View.OnClickListener {
        final /* synthetic */ NewLeaderboardWindow a;

        e(NewLeaderboardWindow r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            NewLeaderboardWindow.wc(this.a).onBack();
        }
    }

    public NewLeaderboardWindow(Context r3, com.yy.hiyo.user.profile.leaderboard.a r4) {
        super(r3, r4, "NewLeaderboard");
        ArrayList r0 = new ArrayList();
        this.g = r0;
        this.h = new f(r0);
        this.a = r3;
        this.b = r4;
        xc();
    }

    private void Ac() {
        this.c.setLeftTitle(x0.k(R.string.profile_games));
        this.c.C3(R.drawable.icon_nav_back, new e(this));
    }

    private boolean Bc() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.COMMON_CONFIG);
        if ((r0 instanceof q2) == false) goto L8;
        r2 r1 = ((q2) r0).a();
        if (r1 != null) goto L7;
        return true;
    L7:
        return r1.f0;
    L8:
        return true;
    }

    static /* synthetic */ boolean uc(NewLeaderboardWindow r0) {
        return r0.Bc();
    }

    static /* synthetic */ com.yy.hiyo.user.profile.leaderboard.a wc(NewLeaderboardWindow r0) {
        return r0.b;
    }

    private void xc() {
        View r0 = LayoutInflater.from(this.a).inflate(R.layout.window_profile_leaderboard, null);
        this.c = (SimpleTitleBar) r0.findViewById(R.id.stb_title);
        this.f = (RecyclerView) r0.findViewById(R.id.recycler_view_game);
        Ac();
        this.h.w(TeamUpGameInfoBean.class, com.yy.hiyo.user.profile.leaderboard.viewholder.d.j.a());
        this.h.w(GameHistoryBean.class, new a(this));
        this.h.w(com.yy.hiyo.user.profile.leaderboard.bean.a.class, new b(this));
        this.h.w(com.yy.hiyo.user.profile.leaderboard.bean.b.class, new c(this));
        LinearLayoutManager r1 = new LinearLayoutManager(this.a);
        this.f.setLayoutManager(r1);
        this.d = r0.findViewById(R.id.add_layout);
        r0.findViewById(R.id.btnAdd).setOnClickListener(new d(this));
        getBaseLayer().addView(r0);
    }

    public void setWindowAdapter(NewGameHistoryBean r7) {
        View r0 = this.d;
        if (r7.fromUid != com.yy.appbase.account.b.n()) goto L5;
        int r1 = 0;
    L6:
        r0.setVisibility(r1);
        this.g.clear();
        this.g.addAll(r7.teamUpGame);
        List<GameHistoryBean> r2 = r7.likeGame;
        if (r2 != null) goto L9;
    L11:
        this.g.addAll(r7.otherGame);
        this.f.setAdapter(this.h);
        return;
    L9:
        if (r2.size() <= 0) goto L11;
        com.yy.hiyo.user.profile.leaderboard.bean.a r3 = new com.yy.hiyo.user.profile.leaderboard.bean.a();
        r3.a = r7.likeGame.size();
        this.g.add(r3);
        this.g.addAll(r7.likeGame);
        this.g.add(new com.yy.hiyo.user.profile.leaderboard.bean.b());
        goto L11
    L5:
        r1 = 8;
        goto L6
    }
}
