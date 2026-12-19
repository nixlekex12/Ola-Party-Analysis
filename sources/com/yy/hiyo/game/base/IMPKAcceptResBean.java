package com.yy.hiyo.game.base;

/* JADX INFO: loaded from: classes8.dex */
public class IMPKAcceptResBean extends IMPKBaseBean {
    boolean accept;
    int coinGradeType;
    long fromType;
    String gameId;
    long inviteUid;
    boolean isGoldGame;
    String pkId;
    PkGameResource resource;

    /* JADX INFO: renamed from: com.yy.hiyo.game.base.IMPKAcceptResBean$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private boolean accept;
        private long code;
        private int coinGradeType;
        private long fromType;
        private String gameId;
        private long inviteUid;
        private boolean isGoldGame;
        private String pkId;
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
            return r0.pkId;
        }

        static /* synthetic */ String access$102(Builder r0, String r1) {
            r0.pkId = r1;
            return r1;
        }

        static /* synthetic */ boolean access$200(Builder r0) {
            return r0.accept;
        }

        static /* synthetic */ boolean access$202(Builder r0, boolean r1) {
            r0.accept = r1;
            return r1;
        }

        static /* synthetic */ PkGameResource access$300(Builder r0) {
            return r0.resource;
        }

        static /* synthetic */ PkGameResource access$302(Builder r0, PkGameResource r1) {
            r0.resource = r1;
            return r1;
        }

        static /* synthetic */ String access$400(Builder r0) {
            return r0.gameId;
        }

        static /* synthetic */ String access$402(Builder r0, String r1) {
            r0.gameId = r1;
            return r1;
        }

        static /* synthetic */ long access$500(Builder r2) {
            return r2.fromType;
        }

        static /* synthetic */ long access$502(Builder r0, long r1) {
            r0.fromType = r1;
            return r1;
        }

        static /* synthetic */ long access$600(Builder r2) {
            return r2.inviteUid;
        }

        static /* synthetic */ long access$602(Builder r0, long r1) {
            r0.inviteUid = r1;
            return r1;
        }

        static /* synthetic */ boolean access$700(Builder r0) {
            return r0.isGoldGame;
        }

        static /* synthetic */ int access$800(Builder r0) {
            return r0.coinGradeType;
        }

        static /* synthetic */ int access$802(Builder r0, int r1) {
            r0.coinGradeType = r1;
            return r1;
        }

        public Builder accept(boolean r1) {
            this.accept = r1;
            return this;
        }

        public IMPKAcceptResBean build() {
            return new IMPKAcceptResBean(this, null);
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
            this.fromType = r1;
            return this;
        }

        public Builder gameId(String r1) {
            this.gameId = r1;
            return this;
        }

        public Builder inviteUid(long r1) {
            this.inviteUid = r1;
            return this;
        }

        public Builder isGoldGame(boolean r1) {
            this.isGoldGame = r1;
            return this;
        }

        public Builder pkId(String r1) {
            this.pkId = r1;
            return this;
        }

        public Builder resource(PkGameResource r1) {
            this.resource = r1;
            return this;
        }
    }

    private IMPKAcceptResBean(Builder r3) {
        this.code = Builder.access$000(r3);
        this.pkId = Builder.access$100(r3);
        this.accept = Builder.access$200(r3);
        this.resource = Builder.access$300(r3);
        this.gameId = Builder.access$400(r3);
        this.fromType = Builder.access$500(r3);
        this.inviteUid = Builder.access$600(r3);
        this.isGoldGame = Builder.access$700(r3);
        this.coinGradeType = Builder.access$800(r3);
    }

    /* synthetic */ IMPKAcceptResBean(Builder r1, AnonymousClass1 r2) {
        this(r1);
    }

    public static Builder newBuilder() {
        return new Builder(null);
    }

    public static Builder newBuilder(IMPKAcceptResBean r3) {
        Builder r0 = new Builder(null);
        Builder.access$002(r0, r3.getCode());
        Builder.access$102(r0, r3.getPkId());
        Builder.access$202(r0, r3.isAccept());
        Builder.access$302(r0, r3.getResource());
        Builder.access$402(r0, r3.getGameId());
        Builder.access$502(r0, r3.getFromType());
        Builder.access$602(r0, r3.getInviteUid());
        Builder.access$802(r0, r3.getCoinGradeType());
        return r0;
    }

    public int getCoinGradeType() {
        return this.coinGradeType;
    }

    public long getFromType() {
        return this.fromType;
    }

    public String getGameId() {
        return this.gameId;
    }

    public long getInviteUid() {
        return this.inviteUid;
    }

    public String getPkId() {
        return this.pkId;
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

    public String toString() {
        return "IMPKAcceptResBean{pkId='" + this.pkId + "', accept=" + this.accept + ", resource=" + this.resource + ", gameId='" + this.gameId + "', fromType=" + this.fromType + ", inviteUid=" + this.inviteUid + ", isGoldGame=" + this.isGoldGame + '}';
    }
}
