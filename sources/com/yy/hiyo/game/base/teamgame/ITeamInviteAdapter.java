package com.yy.hiyo.game.base.teamgame;

import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public interface ITeamInviteAdapter {
    RecyclerView.Adapter getAdapter();

    void setCallback(IInviteCallback r1);

    void setDatas(List<InviteItem> r1);
}
