package com.yy.hiyo.game.base;

/* JADX INFO: loaded from: classes8.dex */
public class IMGamePkAcceptNotifyBean extends IMPKBaseBean {
    boolean accept;
    long acceptUid;
    int coinGradeType;
    String gameId;
    boolean isGoldGame;
    long mFromType;
    long mRefuseType;
    String pkId;
    PkGameResource resource;

    /* JADX INFO: renamed from: com.yy.hiyo.game.base.IMGamePkAcceptNotifyBean$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private boolean accept;
        private long code;
        private int coinGradeType;
        private String gameid;
        private boolean isGoldGame;
        private long mAcceptUid;
        private long mFromType;
        private String mPkId;
        private long mRefuseType;
        private PkGameResource resource;

        private Builder() {
        }

        /* synthetic */ Builder(AnonymousClass1 r1) {
            this();
        }

        static /* synthetic */ long access$000(Builder r2) {
            return r2.code;
        }

        static /* synthetic */ long access$002(Builder r0, long r1) {
            r0.code = r1;
            return r1;
        }

        static /* synthetic */ String access$100(Builder r0) {
            return r0.mPkId;
        }

        static /* synthetic */ String access$102(Builder r0, String r1) {
            r0.mPkId = r1;
            return r1;
        }

        static /* synthetic */ PkGameResource access$200(Builder r0) {
            return r0.resource;
        }

        static /* synthetic */ PkGameResource access$202(Builder r0, PkGameResource r1) {
            r0.resource = r1;
            return r1;
        }

        static /* synthetic */ boolean access$300(Builder r0) {
            return r0.accept;
        }

        static /* synthetic */ boolean access$302(Builder r0, boolean r1) {
            r0.accept = r1;
            return r1;
        }

        static /* synthetic */ long access$400(Builder r2) {
            return r2.mAcceptUid;
        }

        static /* synthetic */ long access$402(Builder r0, long r1) {
            r0.mAcceptUid = r1;
            return r1;
        }

        static /* synthetic */ String access$500(Builder r0) {
            return r0.gameid;
        }

        static /* synthetic */ String access$502(Builder r0, String r1) {
            r0.gameid = r1;
            return r1;
        }

        static /* synthetic */ long access$600(Builder r2) {
            return r2.mFromType;
        }

        static /* synthetic */ long access$602(Builder r0, long r1) {
            r0.mFromType = r1;
            return r1;
        }

        static /* synthetic */ long access$700(Builder r2) {
            return r2.mRefuseType;
        }

        static /* synthetic */ long access$702(Builder r0, long r1) {
            r0.mRefuseType = r1;
            return r1;
        }

        static /* synthetic */ boolean access$800(Builder r0) {
            return r0.isGoldGame;
        }

        static /* synthetic */ boolean access$802(Builder r0, boolean r1) {
            r0.isGoldGame = r1;
            return r1;
        }

        static /* synthetic */ int access$900(Builder r0) {
            return r0.coinGradeType;
        }

        static /* synthetic */ int access$902(Builder r0, int r1) {
            r0.coinGradeType = r1;
            return r1;
        }

        public Builder accept(boolean r1) {
            this.accept = r1;
            return this;
        }

        public Builder accept_uid(long r1) {
            this.mAcceptUid = r1;
            return this;
        }

        public IMGamePkAcceptNotifyBean build() {
            return new IMGamePkAcceptNotifyBean(this, null);
        }

        public Builder code(long r1) {
            this.code = r1;
            return this;
        }

        public Builder coinGradeType(int r1) {
            this.coinGradeType = r1;
            return this;
        }

        public Builder from_type(long r1) {
            this.mFromType = r1;
            return this;
        }

        public Builder gameid(String r1) {
            this.gameid = r1;
            return this;
        }

        public Builder isGoldGame(boolean r1) {
            this.isGoldGame = r1;
            return this;
        }

        public Builder pk_id(String r1) {
            this.mPkId = r1;
            return this;
        }

        public Builder refuse_type(long r1) {
            this.mRefuseType = r1;
            return this;
        }

        public Builder resource(PkGameResource r1) {
            this.resource = r1;
            return this;
        }
    }

    private IMGamePkAcceptNotifyBean(Builder r3) {
        this.code = Builder.access$000(r3);
        this.pkId = Builder.access$100(r3);
        this.resource = Builder.access$200(r3);
        this.accept = Builder.access$300(r3);
        this.acceptUid = Builder.access$400(r3);
        this.gameId = Builder.access$500(r3);
        this.mFromType = Builder.access$600(r3);
        this.mRefuseType = Builder.access$700(r3);
        this.isGoldGame = Builder.access$800(r3);
        this.coinGradeType = Builder.access$900(r3);
    }

    /* synthetic */ IMGamePkAcceptNotifyBean(Builder r1, AnonymousClass1 r2) {
        this(r1);
    }

    public static Builder newBuilder() {
        return new Builder(null);
    }

    public static Builder newBuilder(IMGamePkAcceptNotifyBean r3) {
        Builder r0 = new Builder(null);
        Builder.access$002(r0, r3.getCode());
        Builder.access$102(r0, r3.getPkId());
        Builder.access$202(r0, r3.getResource());
        Builder.access$302(r0, r3.isAccept());
        Builder.access$402(r0, r3.getAcceptUid());
        Builder.access$502(r0, r3.getGameId());
        Builder.access$602(r0, r3.getFromType());
        Builder.access$702(r0, r3.getRefuseType());
        Builder.access$802(r0, r3.isGoldGame());
        Builder.access$902(r0, r3.getCoinGradeType());
        return r0;
    }

    public long getAcceptUid() {
        return this.acceptUid;
    }

    public int getCoinGradeType() {
        return this.coinGradeType;
    }

    public long getFromType() {
        return this.mFromType;
    }

    public String getGameId() {
        return this.gameId;
    }

    public String getPkId() {
        return this.pkId;
    }

    public long getRefuseType() {
        return this.mRefuseType;
    }

    public PkGameResource getResource() {
        return this.resource;
    }

    public boolean isAccept() {
        return this.accept;
    }

    public boolean isGoldGame() {
        return this.isGoldGame;
    }
}
