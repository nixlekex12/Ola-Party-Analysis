package com.yy.hiyo.user.profile.leaderboard.bean;

import com.yy.appbase.data.GameHistoryBean;
import com.yy.hiyo.channel.base.bean.TeamUpGameInfoBean;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class NewGameHistoryBean implements Serializable {
    public long fromUid;
    public List<GameHistoryBean> likeGame;
    public List<GameHistoryBean> otherGame;
    public List<TeamUpGameInfoBean> teamUpGame;

    public NewGameHistoryBean() {
        this.likeGame = new ArrayList();
        this.otherGame = new ArrayList();
        this.teamUpGame = new ArrayList();
        this.fromUid = -1;
    }
}
