package com.yy.hiyo.game.base;

import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class GameResultBean {
    boolean draw;
    String exitReason;
    String gameID;
    boolean isExitFromGame;
    List<String> losers;
    Long resultTime;
    List<String> score;
    String sessionId;
    List<String> users;
    List<String> winners;

    /* JADX INFO: renamed from: com.yy.hiyo.game.base.GameResultBean$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private boolean draw;
        private String exitReason;
        private String gameID;
        private boolean isExitFromGame;
        private List<String> losers;
        private Long resultTime;
        private List<String> score;
        private String sessionId;
        private List<String> users;
        private List<String> winners;

        private Builder() {
        }

        /* synthetic */ Builder(AnonymousClass1 r1) {
            this();
        }

        static /* synthetic */ String access$000(Builder r0) {
            return r0.gameID;
        }

        static /* synthetic */ String access$002(Builder r0, String r1) {
            r0.gameID = r1;
            return r1;
        }

        static /* synthetic */ List access$100(Builder r0) {
            return r0.users;
        }

        static /* synthetic */ List access$102(Builder r0, List r1) {
            r0.users = r1;
            return r1;
        }

        static /* synthetic */ List access$200(Builder r0) {
            return r0.winners;
        }

        static /* synthetic */ List access$202(Builder r0, List r1) {
            r0.winners = r1;
            return r1;
        }

        static /* synthetic */ List access$300(Builder r0) {
            return r0.losers;
        }

        static /* synthetic */ List access$302(Builder r0, List r1) {
            r0.losers = r1;
            return r1;
        }

        static /* synthetic */ Long access$400(Builder r0) {
            return r0.resultTime;
        }

        static /* synthetic */ Long access$402(Builder r0, Long r1) {
            r0.resultTime = r1;
            return r1;
        }

        static /* synthetic */ List access$500(Builder r0) {
            return r0.score;
        }

        static /* synthetic */ List access$502(Builder r0, List r1) {
            r0.score = r1;
            return r1;
        }

        static /* synthetic */ boolean access$600(Builder r0) {
            return r0.draw;
        }

        static /* synthetic */ boolean access$602(Builder r0, boolean r1) {
            r0.draw = r1;
            return r1;
        }

        static /* synthetic */ boolean access$700(Builder r0) {
            return r0.isExitFromGame;
        }

        static /* synthetic */ boolean access$702(Builder r0, boolean r1) {
            r0.isExitFromGame = r1;
            return r1;
        }

        static /* synthetic */ String access$800(Builder r0) {
            return r0.exitReason;
        }

        static /* synthetic */ String access$802(Builder r0, String r1) {
            r0.exitReason = r1;
            return r1;
        }

        static /* synthetic */ String access$900(Builder r0) {
            return r0.sessionId;
        }

        static /* synthetic */ String access$902(Builder r0, String r1) {
            r0.sessionId = r1;
            return r1;
        }

        public GameResultBean build() {
            return new GameResultBean(this, null);
        }

        public Builder draw(boolean r1) {
            this.draw = r1;
            return this;
        }

        public Builder exitReason(String r1) {
            this.exitReason = r1;
            return this;
        }

        public Builder gameID(String r1) {
            this.gameID = r1;
            return this;
        }

        public Builder isExitFromGame(boolean r1) {
            this.isExitFromGame = r1;
            return this;
        }

        public Builder losers(List<String> r1) {
            this.losers = r1;
            return this;
        }

        public Builder resultTime(Long r1) {
            this.resultTime = r1;
            return this;
        }

        public Builder score(List<String> r1) {
            this.score = r1;
            return this;
        }

        public Builder sessionId(String r1) {
            this.sessionId = r1;
            return this;
        }

        public Builder users(List<String> r1) {
            this.users = r1;
            return this;
        }

        public Builder winners(List<String> r1) {
            this.winners = r1;
            return this;
        }
    }

    private GameResultBean(Builder r2) {
        setGameID(Builder.access$000(r2));
        setUsers(Builder.access$100(r2));
        setWinners(Builder.access$200(r2));
        setLosers(Builder.access$300(r2));
        setResultTime(Builder.access$400(r2));
        setScore(Builder.access$500(r2));
        setDraw(Builder.access$600(r2));
        setExitFromGame(Builder.access$700(r2));
        setExitReason(Builder.access$800(r2));
        setSessionId(Builder.access$900(r2));
    }

    /* synthetic */ GameResultBean(Builder r1, AnonymousClass1 r2) {
        this(r1);
    }

    public static Builder newBuilder() {
        return new Builder(null);
    }

    public static Builder newBuilder(GameResultBean r2) {
        Builder r0 = new Builder(null);
        Builder.access$002(r0, r2.getGameID());
        Builder.access$102(r0, r2.getUsers());
        Builder.access$202(r0, r2.getWinners());
        Builder.access$302(r0, r2.getLosers());
        Builder.access$402(r0, r2.getResultTime());
        Builder.access$502(r0, r2.getScore());
        Builder.access$602(r0, r2.isDraw());
        Builder.access$702(r0, r2.isExitFromGame());
        Builder.access$802(r0, r2.getExitReason());
        Builder.access$902(r0, r2.getSessionId());
        return r0;
    }

    public String getExitReason() {
        return this.exitReason;
    }

    public String getGameID() {
        return this.gameID;
    }

    public List<String> getLosers() {
        return this.losers;
    }

    public Long getResultTime() {
        return this.resultTime;
    }

    public List<String> getScore() {
        return this.score;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public List<String> getUsers() {
        return this.users;
    }

    public List<String> getWinners() {
        return this.winners;
    }

    public boolean isDraw() {
        return this.draw;
    }

    public boolean isExitFromGame() {
        return this.isExitFromGame;
    }

    public void setDraw(boolean r1) {
        this.draw = r1;
    }

    public void setExitFromGame(boolean r1) {
        this.isExitFromGame = r1;
    }

    public void setExitReason(String r1) {
        this.exitReason = r1;
    }

    public void setGameID(String r1) {
        this.gameID = r1;
    }

    public void setLosers(List<String> r1) {
        this.losers = r1;
    }

    public void setResultTime(Long r1) {
        this.resultTime = r1;
    }

    public void setScore(List<String> r1) {
        this.score = r1;
    }

    public void setSessionId(String r1) {
        this.sessionId = r1;
    }

    public void setUsers(List<String> r1) {
        this.users = r1;
    }

    public void setWinners(List<String> r1) {
        this.winners = r1;
    }
}
