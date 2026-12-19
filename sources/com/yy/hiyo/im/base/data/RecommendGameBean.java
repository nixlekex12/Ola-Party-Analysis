package com.yy.hiyo.im.base.data;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public class RecommendGameBean {

    @SerializedName("user_games")
    public List<GameReasonListBean> mUserGames;
    public String token;

    @DontProguardClass
    public static class GameReason {
        public String gameid;
        public String reason;
        public String reatype;

        public GameReason() {
        }
    }

    @DontProguardClass
    public static class GameReasonListBean {
        public List<GameReason> games;
        public long uid;

        public GameReasonListBean() {
        }
    }

    public RecommendGameBean() {
    }
}
