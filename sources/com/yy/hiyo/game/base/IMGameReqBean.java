package com.yy.hiyo.game.base;

/* JADX INFO: loaded from: classes8.dex */
public class IMGameReqBean extends BaseGameReqBean {
    int coinGradeType;
    String gameVersion;
    final boolean isExperiment;
    boolean isGoldGame;
    long mFromType;
    String mGameId;
    String mMyNick;
    String mMyPicUrl;
    int mMySex;
    long mTargetUid;

    /* JADX INFO: renamed from: com.yy.hiyo.game.base.IMGameReqBean$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private int coinGradeType;
        private String gameVersion;
        private boolean isExperiment;
        private boolean isGoldGame;
        private long mFromType;
        private String mGameId;
        private String mMyNick;
        private String mMyPicUrl;
        private int mMySex;
        private long mTargetUid;

        private Builder() {
            this.mFromType = GameProDef.IM_PK_REQ;
        }

        /* synthetic */ Builder(AnonymousClass1 r1) {
            this();
        }

        static /* synthetic */ long access$000(Builder r2) {
            return r2.mTargetUid;
        }

        static /* synthetic */ long access$002(Builder r0, long r1) {
            r0.mTargetUid = r1;
            return r1;
        }

        static /* synthetic */ String access$100(Builder r0) {
            return r0.mGameId;
        }

        static /* synthetic */ String access$102(Builder r0, String r1) {
            r0.mGameId = r1;
            return r1;
        }

        static /* synthetic */ String access$200(Builder r0) {
            return r0.mMyNick;
        }

        static /* synthetic */ String access$202(Builder r0, String r1) {
            r0.mMyNick = r1;
            return r1;
        }

        static /* synthetic */ String access$300(Builder r0) {
            return r0.mMyPicUrl;
        }

        static /* synthetic */ String access$302(Builder r0, String r1) {
            r0.mMyPicUrl = r1;
            return r1;
        }

        static /* synthetic */ int access$400(Builder r0) {
            return r0.mMySex;
        }

        static /* synthetic */ int access$402(Builder r0, int r1) {
            r0.mMySex = r1;
            return r1;
        }

        static /* synthetic */ long access$500(Builder r2) {
            return r2.mFromType;
        }

        static /* synthetic */ long access$502(Builder r0, long r1) {
            r0.mFromType = r1;
            return r1;
        }

        static /* synthetic */ String access$600(Builder r0) {
            return r0.gameVersion;
        }

        static /* synthetic */ String access$602(Builder r0, String r1) {
            r0.gameVersion = r1;
            return r1;
        }

        static /* synthetic */ boolean access$700(Builder r0) {
            return r0.isGoldGame;
        }

        static /* synthetic */ boolean access$702(Builder r0, boolean r1) {
            r0.isGoldGame = r1;
            return r1;
        }

        static /* synthetic */ boolean access$800(Builder r0) {
            return r0.isExperiment;
        }

        static /* synthetic */ boolean access$802(Builder r0, boolean r1) {
            r0.isExperiment = r1;
            return r1;
        }

        static /* synthetic */ int access$900(Builder r0) {
            return r0.coinGradeType;
        }

        static /* synthetic */ int access$902(Builder r0, int r1) {
            r0.coinGradeType = r1;
            return r1;
        }

        public IMGameReqBean build() {
            return new IMGameReqBean(this, null);
        }

        public Builder coinGradeType(int r1) {
            this.coinGradeType = r1;
            return this;
        }

        public Builder fromType(long r1) {
            this.mFromType = r1;
            return this;
        }

        public Builder gameId(String r1) {
            this.mGameId = r1;
            return this;
        }

        public Builder gameVerion(String r1) {
            this.gameVersion = r1;
            return this;
        }

        public Builder isExperiment(boolean r1) {
            this.isExperiment = r1;
            return this;
        }

        public Builder isGoldGame(boolean r1) {
            this.isGoldGame = r1;
            return this;
        }

        public Builder myNick(String r1) {
            this.mMyNick = r1;
            return this;
        }

        public Builder myPicUrl(String r1) {
            this.mMyPicUrl = r1;
            return this;
        }

        public Builder mySex(int r1) {
            this.mMySex = r1;
            return this;
        }

        public Builder targetUid(long r1) {
            this.mTargetUid = r1;
            return this;
        }
    }

    private IMGameReqBean(Builder r3) {
        this.mFromType = GameProDef.IM_PK_REQ;
        this.mTargetUid = Builder.access$000(r3);
        this.mGameId = Builder.access$100(r3);
        this.mMyNick = Builder.access$200(r3);
        this.mMyPicUrl = Builder.access$300(r3);
        this.mMySex = Builder.access$400(r3);
        this.mFromType = Builder.access$500(r3);
        this.gameVersion = Builder.access$600(r3);
        this.isGoldGame = Builder.access$700(r3);
        this.isExperiment = Builder.access$800(r3);
        this.coinGradeType = Builder.access$900(r3);
    }

    /* synthetic */ IMGameReqBean(Builder r1, AnonymousClass1 r2) {
        this(r1);
    }

    public static Builder newBuilder() {
        return new Builder(null);
    }

    public static Builder newBuilder(IMGameReqBean r3) {
        Builder r0 = new Builder(null);
        Builder.access$002(r0, r3.getTargetUid());
        Builder.access$102(r0, r3.getGameId());
        Builder.access$202(r0, r3.getMyNick());
        Builder.access$302(r0, r3.getMyPicUrl());
        Builder.access$402(r0, r3.getMySex());
        Builder.access$502(r0, r3.getFromType());
        Builder.access$602(r0, r3.getGameVersion());
        Builder.access$702(r0, r3.isGoldGame());
        Builder.access$802(r0, r3.isExperiment);
        Builder.access$902(r0, r3.getCoinGradeType());
        return r0;
    }

    public int getCoinGradeType() {
        return this.coinGradeType;
    }

    public long getFromType() {
        return this.mFromType;
    }

    public String getGameId() {
        return this.mGameId;
    }

    public String getGameVersion() {
        return this.gameVersion;
    }

    public String getMyNick() {
        return this.mMyNick;
    }

    public String getMyPicUrl() {
        return this.mMyPicUrl;
    }

    public int getMySex() {
        return this.mMySex;
    }

    public long getTargetUid() {
        return this.mTargetUid;
    }

    public boolean isExperiment() {
        return this.isExperiment;
    }

    public boolean isGoldGame() {
        return this.isGoldGame;
    }
}
