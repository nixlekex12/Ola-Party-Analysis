package com.yy.hiyo.channel.plugins.teamup.profile.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.hiyo.channel.base.bean.TeamUpGameInfoBean;
import com.yy.hiyo.channel.base.service.ITeamUpGameProfileService;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class a extends RecyclerView.Adapter<h> {
    private final List<TeamUpGameInfoBean> i;
    private d.b j;
    private ITeamUpGameProfileService.OpenTeamUpSource k;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.teamup.profile.view.a$a, reason: collision with other inner class name */
    class RunnableC1654a implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ a b;

        RunnableC1654a(a r1, List r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.r(this.b, this.a);
        }
    }

    public a(ITeamUpGameProfileService.OpenTeamUpSource r2) {
        this.i = new ArrayList();
        this.k = r2;
    }

    static /* synthetic */ void r(a r0, List r1) {
        r0.u(r1);
    }

    private void u(List<TeamUpGameInfoBean> r2) {
        this.i.clear();
        this.i.addAll(r2);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.a0 r1, int r2) {
        s((h) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r1, int r2) {
        return t(r1, r2);
    }

    public void s(@NonNull h r2, int r3) {
        if (r3 >= this.i.size()) goto L6;
        r2.w(this.i.get(r3));
        return;
    }

    public void setData(List<TeamUpGameInfoBean> r2) {
        com.yy.base.taskexecutor.u.W(new RunnableC1654a(this, r2));
    }

    @NonNull
    public h t(@NonNull ViewGroup r3, int r4) {
        View r5 = LayoutInflater.from(r3.getContext()).inflate(R.layout.item_team_up_game_card, r3, false);
        h r6 = new h(r5);
        ITeamUpGameProfileService.OpenTeamUpSource r0 = this.k;
        if (r0 != ITeamUpGameProfileService.OpenTeamUpSource.TEAM_UP_LIST) goto L5;
    L8:
        r5.findViewById(R.id.tv_send).setVisibility(8);
    L9:
        r6.A(this.j);
        return r6;
    L5:
        if (r0 == ITeamUpGameProfileService.OpenTeamUpSource.TEAM_UP_MASTER_LIST_EDIT_PROFILE) goto L8;
        if (r0 != ITeamUpGameProfileService.OpenTeamUpSource.TEAM_UP_CHANNEL_EDIT_GAME_PROFILE_GUIDE) goto L9;
        goto L8
    }

    public void v(d.b r1) {
        this.j = r1;
    }
}
