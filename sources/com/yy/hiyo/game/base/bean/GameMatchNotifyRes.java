package com.yy.hiyo.game.base.bean;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.game.base.PkGameResource;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public class GameMatchNotifyRes {
    boolean ai;

    @SerializedName("avatar_url")
    String avatarUrl;
    int coinGrade;

    @SerializedName("game_id")
    String gameId;
    boolean isGoldGame;
    long matchRule;
    String matchTips;
    String nick;
    int pkEventLevel;
    PkGameResource resource;
    long sex;
    String tips;
    long type;
    long uid;

    /* JADX INFO: renamed from: com.yy.hiyo.game.base.bean.GameMatchNotifyRes$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private boolean ai;
        private String avatarUrl;
        private int coinGrade;
        private String gameId;
        private boolean isGoldGame;
        private long matchRule;
        private String matchTips;
        private String nick;
        int pkEventLevel;
        private PkGameResource resource;
        private long sex;
        private String tips;
        private long type;
        private long uid;

        private Builder() {
        }

        /* synthetic */ Builder(AnonymousClass1 r1) {
            this();
        }

        static /* synthetic */ long access$000(Builder r2) {
            return r2.uid;
        }

        static /* synthetic */ long access$002(Builder r0, long r1) {
            r0.uid = r1;
            return r1;
        }

        static /* synthetic */ long access$100(Builder r2) {
            return r2.sex;
        }

        static /* synthetic */ long access$1000(Builder r2) {
            return r2.matchRule;
        }

        static /* synthetic */ long access$1002(Builder r0, long r1) {
            r0.matchRule = r1;
            return r1;
        }

        static /* synthetic */ long access$102(Builder r0, long r1) {
            r0.sex = r1;
            return r1;
        }

        static /* synthetic */ boolean access$1100(Builder r0) {
            return r0.isGoldGame;
        }

        static /* synthetic */ boolean access$1102(Builder r0, boolean r1) {
            r0.isGoldGame = r1;
            return r1;
        }

        static /* synthetic */ int access$1200(Builder r0) {
            return r0.coinGrade;
        }

        static /* synthetic */ int access$1202(Builder r0, int r1) {
            r0.coinGrade = r1;
            return r1;
        }

        static /* synthetic */ String access$200(Builder r0) {
            return r0.gameId;
        }

        static /* synthetic */ String access$202(Builder r0, String r1) {
            r0.gameId = r1;
            return r1;
        }

        static /* synthetic */ String access$300(Builder r0) {
            return r0.tips;
        }

        static /* synthetic */ String access$302(Builder r0, String r1) {
            r0.tips = r1;
            return r1;
        }

        static /* synthetic */ PkGameResource access$400(Builder r0) {
            return r0.resource;
        }

        static /* synthetic */ PkGameResource access$402(Builder r0, PkGameResource r1) {
            r0.resource = r1;
            return r1;
        }

        static /* synthetic */ long access$500(Builder r2) {
            return r2.type;
        }

        static /* synthetic */ long access$502(Builder r0, long r1) {
            r0.type = r1;
            return r1;
        }

        static /* synthetic */ String access$600(Builder r0) {
            return r0.avatarUrl;
        }

        static /* synthetic */ String access$602(Builder r0, String r1) {
            r0.avatarUrl = r1;
            return r1;
        }

        static /* synthetic */ String access$700(Builder r0) {
            return r0.nick;
        }

        static /* synthetic */ String access$702(Builder r0, String r1) {
            r0.nick = r1;
            return r1;
        }

        static /* synthetic */ boolean access$800(Builder r0) {
            return r0.ai;
        }

        static /* synthetic */ boolean access$802(Builder r0, boolean r1) {
            r0.ai = r1;
            return r1;
        }

        static /* synthetic */ String access$900(Builder r0) {
            return r0.matchTips;
        }

        static /* synthetic */ String access$902(Builder r0, String r1) {
            r0.matchTips = r1;
            return r1;
        }

        public Builder ai(boolean r1) {
            this.ai = r1;
            return this;
        }

        public Builder avatar_url(String r1) {
            this.avatarUrl = r1;
            return this;
        }

        public GameMatchNotifyRes build() {
            return new GameMatchNotifyRes(this);
        }

        public Builder coinGrade(int r1) {
            this.coinGrade = r1;
            return this;
        }

        public Builder game_id(String r1) {
            this.gameId = r1;
            return this;
        }

        public Builder isGoldGame(boolean r1) {
            this.isGoldGame = r1;
            return this;
        }

        public Builder matchRule(long r1) {
            this.matchRule = r1;
            return this;
        }

        public Builder matchTips(String r1) {
            this.matchTips = r1;
            return this;
        }

        public Builder nick(String r1) {
            this.nick = r1;
            return this;
        }

        public Builder pkEventLevel(int r1) {
            this.pkEventLevel = r1;
            return this;
        }

        public Builder resource(PkGameResource r1) {
            this.resource = r1;
            return this;
        }

        public Builder sex(long r1) {
            this.sex = r1;
            return this;
        }

        public Builder tips(String r1) {
            this.tips = r1;
            return this;
        }

        public Builder type(long r1) {
            this.type = r1;
            return this;
        }

        public Builder uid(long r1) {
            this.uid = r1;
            return this;
        }
    }

    protected GameMatchNotifyRes(Builder r3) {
        this.uid = Builder.access$000(r3);
        this.sex = Builder.access$100(r3);
        this.gameId = Builder.access$200(r3);
        this.tips = Builder.access$300(r3);
        this.resource = Builder.access$400(r3);
        this.type = Builder.access$500(r3);
        this.avatarUrl = Builder.access$600(r3);
        this.nick = Builder.access$700(r3);
        this.ai = Builder.access$800(r3);
        setMatchTips(Builder.access$900(r3));
        this.matchRule = Builder.access$1000(r3);
        this.isGoldGame = Builder.access$1100(r3);
        this.coinGrade = Builder.access$1200(r3);
        this.pkEventLevel = r3.pkEventLevel;
    }

    public static Builder newBuilder() {
        return new Builder(null);
    }

    public static Builder newBuilder(GameMatchNotifyRes r3) {
        Builder r0 = new Builder(null);
        Builder.access$002(r0, r3.getUid());
        Builder.access$102(r0, r3.getSex());
        Builder.access$202(r0, r3.getGameId());
        Builder.access$302(r0, r3.getTips());
        Builder.access$402(r0, r3.getResource());
        Builder.access$502(r0, r3.getType());
        Builder.access$602(r0, r3.getAvatarUrl());
        Builder.access$702(r0, r3.getNick());
        Builder.access$802(r0, r3.isAi());
        Builder.access$902(r0, r3.getMatchTips());
        Builder.access$1002(r0, r3.getMatchRule());
        Builder.access$1102(r0, r3.isGoldGame());
        Builder.access$1202(r0, r3.getCoinGrade());
        r0.pkEventLevel = r3.pkEventLevel;
        return r0;
    }

    public String getAvatarUrl() {
        return this.avatarUrl;
    }

    public int getCoinGrade() {
        return this.coinGrade;
    }

    public String getGameId() {
        return this.gameId;
    }

    public long getMatchRule() {
        return this.matchRule;
    }

    public String getMatchTips() {
        return this.matchTips;
    }

    public String getNick() {
        return this.nick;
    }

    public int getPkEventLevel() {
        return this.pkEventLevel;
    }

    public PkGameResource getResource() {
        return this.resource;
    }

    public long getSex() {
        return this.sex;
    }

    public String getTips() {
        return this.tips;
    }

    public long getType() {
        return this.type;
    }

    public long getUid() {
        return this.uid;
    }

    public boolean isAi() {
        return this.ai;
    }

    public boolean isGoldGame() {
        return this.isGoldGame;
    }

    public void setMatchTips(String r1) {
        this.matchTips = r1;
    }

    public String toString() {
        return "GameMatchNotifyRes{uid=" + this.uid + ", sex=" + this.sex + ", mGameId='" + this.gameId + "', tips='" + this.tips + "', resource=" + this.resource + ", type=" + this.type + ", avatarUrl='" + this.avatarUrl + "', nick='" + this.nick + "', ai=" + this.ai + ", matchTips='" + this.matchTips + "', matchRule=" + this.matchRule + ", isGoldGame" + this.isGoldGame + ", coinGrade" + this.coinGrade + ", pkEventLevel" + this.pkEventLevel + '}';
    }
}
