package com.yy.hiyo.user.profile.leaderboard;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.framework.common.ContainerUtils;
import com.live.party.R;
import com.yy.appbase.data.GameHistoryBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q2;
import com.yy.appbase.unifyconfig.config.r2;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.game.service.i;
import com.yy.weight.image.RoundConerImageView;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class b extends RecyclerView.Adapter<C2410b> {
    private List<GameHistoryBean> i;

    class a implements View.OnClickListener {
        final /* synthetic */ GameHistoryBean a;
        final /* synthetic */ b b;

        a(b r1, GameHistoryBean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r9) {
            GameInfo r10 = ((i) ServiceManagerProxy.getService(i.class)).getGameInfoByGid(this.a.gameId);
            if (r10 != null) goto L5;
        L7:
            StringBuilder r11 = new StringBuilder();
            String r7 = "hago://game/jumpGame?scrollTo=true&gameId=";
        L8:
            r11.append(r7);
            r11.append(this.a.gameId);
            r11.append(ContainerUtils.FIELD_DELIMITER);
            r11.append("first_ent_type");
            r11.append("=9&");
            r11.append("second_ent_type");
            r11.append("=1&");
            r11.append("third_ent_type");
            r11.append("=1");
            String r12 = r11.toString();
            ((i0) ServiceManagerProxy.c().U(i0.class)).nO(r12);
            return;
        L5:
            if (r10.fromSource != GameInfoSource.FLOAT_PLAY) goto L7;
            r11 = new StringBuilder();
            r7 = "hago://float/play?type=1&playId=";
            goto L8
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.user.profile.leaderboard.b$b, reason: collision with other inner class name */
    class C2410b extends RecyclerView.a0 {
        public RoundConerImageView b;
        public YYTextView c;
        public YYTextView d;
        public YYTextView f;
        public YYTextView g;
        final /* synthetic */ b h;

        C2410b(b r1, View r2) {
            this.h = r1;
            super(r2);
            this.b = (RoundConerImageView) r2.findViewById(R.id.rciv_game_cover);
            this.c = (YYTextView) r2.findViewById(R.id.tv_game_name);
            this.d = (YYTextView) r2.findViewById(R.id.tv_game_type);
            this.f = (YYTextView) r2.findViewById(R.id.tv_game_play_count);
            this.g = (YYTextView) r2.findViewById(R.id.tv_game_win_count);
        }
    }

    public b(List<GameHistoryBean> r1) {
        this.i = r1;
    }

    private boolean r() {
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

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<GameHistoryBean> r0 = this.i;
        if (r0 != null) goto L6;
        return 0;
    L6:
        return r0.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.a0 r1, int r2) {
        s((C2410b) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r1, int r2) {
        return t(r1, r2);
    }

    public void s(@NonNull C2410b r8, int r9) {
        GameHistoryBean r10 = this.i.get(r9);
        g.S(r8.b, r10.iconUrl, R.drawable.ico_profile_default_avatar, R.drawable.ico_profile_default_avatar);
        r8.c.setText(r10.gameName);
        r8.f.setText(x0.k(R.string.game_history_play) + " " + r10.totalCount);
        switch(r10.gameMode) {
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
        r8.d.setText(x0.l(R.string.team_game_room_player_count_tips, new Object[]{Integer.valueOf(r10.playerCount)}));
        YYTextView r0 = r8.g;
        StringBuilder r3 = new StringBuilder();
    L23:
        r3.append(x0.k(R.string.profile_best_record));
        r3.append(" ");
        r3.append(r10.historyBestScore);
        String r1 = r3.toString();
    L27:
        r0.setText(r1);
    L29:
        if (r() == false) goto L32;
        r8.itemView.setOnClickListener(new a(this, r10));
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
        r2.append(r10.winCount);
        r1 = r2.toString();
        goto L27
    L6:
        if (TextUtils.isEmpty(r10.tag) == true) goto L8;
        r8.d.setVisibility(0);
        r8.d.setText(r10.tag);
    L9:
        int r4 = r10.subMode;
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
        if (TextUtils.isEmpty(r10.tag) == true) goto L20;
        r8.d.setVisibility(0);
        r8.d.setText(r10.tag);
    L21:
        r0 = r8.g;
        r2 = new StringBuilder();
        goto L26
    L20:
        r8.d.setVisibility(8);
        goto L21
    }

    @NonNull
    public C2410b t(@NonNull ViewGroup r4, int r5) {
        return new C2410b(this, LayoutInflater.from(r4.getContext()).inflate(R.layout.view_leaderboard_item, r4, false));
    }
}
