package com.yy.hiyo.game.base;

/* JADX INFO: loaded from: classes8.dex */
public class IMGameResBean extends IMPKBaseBean {
    int coinGradeType;
    long mFromType;
    String mGameId;
    boolean mIsGoldGame;
    String mPkId;
    long mReqTime;
    long mTargetUid;
    long timeout;

    /* JADX INFO: renamed from: com.yy.hiyo.game.base.IMGameResBean$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private long code;
        private int coinGradeType;
        private long mFromType;
        private String mGameId;
        private boolean mIsGoldGame;
        private String mPkId;
        private long mReqTime;
        private long mTargetUid;
        private long timeout;

        private Builder() {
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
            return r0.mPkId;
        }

        static /* synthetic */ String access$202(Builder r0, String r1) {
            r0.mPkId = r1;
            return r1;
        }

        static /* synthetic */ long access$300(Builder r2) {
            return r2.mReqTime;
        }

        static /* synthetic */ long access$302(Builder r0, long r1) {
            r0.mReqTime = r1;
            return r1;
        }

        static /* synthetic */ long access$400(Builder r2) {
            return r2.timeout;
        }

        static /* synthetic */ long access$402(Builder r0, long r1) {
            r0.timeout = r1;
            return r1;
        }

        static /* synthetic */ long access$500(Builder r2) {
            return r2.mFromType;
        }

        static /* synthetic */ long access$502(Builder r0, long r1) {
            r0.mFromType = r1;
            return r1;
        }

        static /* synthetic */ long access$600(Builder r2) {
            return r2.code;
        }

        static /* synthetic */ long access$602(Builder r0, long r1) {
            r0.code = r1;
            return r1;
        }

        static /* synthetic */ boolean access$700(Builder r0) {
            return r0.mIsGoldGame;
        }

        static /* synthetic */ boolean access$702(Builder r0, boolean r1) {
            r0.mIsGoldGame = r1;
            return r1;
        }

        static /* synthetic */ int access$800(Builder r0) {
            return r0.coinGradeType;
        }

        static /* synthetic */ int access$802(Builder r0, int r1) {
            r0.coinGradeType = r1;
            return r1;
        }

        public IMGameResBean build() {
            return new IMGameResBean(this, null);
        }

        public Builder code(long r1) {
            this.code = r1;
            return this;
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

        public Builder isGoldGame(boolean r1) {
            this.mIsGoldGame = r1;
            return this;
        }

        public Builder pk_id(String r1) {
            this.mPkId = r1;
            return this;
        }

        public Builder reqTime(long r1) {
            this.mReqTime = r1;
            return this;
        }

        public Builder targetUid(long r1) {
            this.mTargetUid = r1;
            return this;
        }

        public Builder timeout(long r1) {
            this.timeout = r1;
            return this;
        }
    }

    private IMGameResBean(Builder r3) {
        this.mTargetUid = Builder.access$000(r3);
        this.mGameId = Builder.access$100(r3);
        this.mPkId = Builder.access$200(r3);
        this.mReqTime = Builder.access$300(r3);
        this.timeout = Builder.access$400(r3);
        this.mFromType = Builder.access$500(r3);
        this.code = Builder.access$600(r3);
        this.mIsGoldGame = Builder.access$700(r3);
        this.coinGradeType = Builder.access$800(r3);
    }

    /* synthetic */ IMGameResBean(Builder r1, AnonymousClass1 r2) {
        this(r1);
    }

    public static Builder newBuilder() {
        return new Builder(null);
    }

    public static Builder newBuilder(IMGameResBean r3) {
        Builder r0 = new Builder(null);
        Builder.access$002(r0, r3.getTargetUid());
        Builder.access$102(r0, r3.getGameId());
        Builder.access$202(r0, r3.getPkId());
        Builder.access$302(r0, r3.getReqTime());
        Builder.access$402(r0, r3.getTimeout());
        Builder.access$502(r0, r3.getFromType());
        Builder.access$602(r0, r3.getCode());
        Builder.access$702(r0, r3.isGoldGame());
        Builder.access$802(r0, r3.getCoinGradeType());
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

    public String getPkId() {
        return this.mPkId;
    }

    public long getReqTime() {
        return this.mReqTime;
    }

    public long getTargetUid() {
        return this.mTargetUid;
    }

    public long getTimeout() {
        return this.timeout;
    }

    public boolean isGoldGame() {
        return this.mIsGoldGame;
    }

    public String toString() {
        return "IMGameResBean{mTargetUid=" + this.mTargetUid + ", mGameId='" + this.mGameId + "', mPkId='" + this.mPkId + "', mReqTime=" + this.mReqTime + ", timeout=" + this.timeout + ", mFromType=" + this.mFromType + ", mIsGoldGame=" + this.mIsGoldGame + '}';
    }
}
