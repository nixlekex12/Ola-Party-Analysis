package com.yy.hiyo.game.base;

/* JADX INFO: loaded from: classes8.dex */
public class IMGamePkNotifyBean extends IMPKBaseBean {
    boolean isGoldGame;
    long mFromType;
    String mGameId;
    String mPkId;
    long mSourceUid;

    /* JADX INFO: renamed from: com.yy.hiyo.game.base.IMGamePkNotifyBean$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private long code;
        private boolean isGoldGame;
        private long mFromType;
        private String mGameId;
        private String mPkId;
        private long mSourceUid;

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

        static /* synthetic */ long access$100(Builder r2) {
            return r2.mSourceUid;
        }

        static /* synthetic */ long access$102(Builder r0, long r1) {
            r0.mSourceUid = r1;
            return r1;
        }

        static /* synthetic */ String access$200(Builder r0) {
            return r0.mGameId;
        }

        static /* synthetic */ String access$202(Builder r0, String r1) {
            r0.mGameId = r1;
            return r1;
        }

        static /* synthetic */ String access$300(Builder r0) {
            return r0.mPkId;
        }

        static /* synthetic */ String access$302(Builder r0, String r1) {
            r0.mPkId = r1;
            return r1;
        }

        static /* synthetic */ long access$400(Builder r2) {
            return r2.mFromType;
        }

        static /* synthetic */ long access$402(Builder r0, long r1) {
            r0.mFromType = r1;
            return r1;
        }

        static /* synthetic */ boolean access$500(Builder r0) {
            return r0.isGoldGame;
        }

        static /* synthetic */ boolean access$502(Builder r0, boolean r1) {
            r0.isGoldGame = r1;
            return r1;
        }

        public IMGamePkNotifyBean build() {
            return new IMGamePkNotifyBean(this, null);
        }

        public Builder code(long r1) {
            this.code = r1;
            return this;
        }

        public Builder from_type(long r1) {
            this.mFromType = r1;
            return this;
        }

        public Builder game_id(String r1) {
            this.mGameId = r1;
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

        public Builder source_uid(long r1) {
            this.mSourceUid = r1;
            return this;
        }
    }

    private IMGamePkNotifyBean(Builder r3) {
        this.code = Builder.access$000(r3);
        this.mSourceUid = Builder.access$100(r3);
        this.mGameId = Builder.access$200(r3);
        this.mPkId = Builder.access$300(r3);
        this.mFromType = Builder.access$400(r3);
        this.isGoldGame = Builder.access$500(r3);
    }

    /* synthetic */ IMGamePkNotifyBean(Builder r1, AnonymousClass1 r2) {
        this(r1);
    }

    public static Builder newBuilder() {
        return new Builder(null);
    }

    public static Builder newBuilder(IMGamePkNotifyBean r3) {
        Builder r0 = new Builder(null);
        Builder.access$002(r0, r3.getCode());
        Builder.access$102(r0, r3.getSourceUid());
        Builder.access$202(r0, r3.getGameId());
        Builder.access$302(r0, r3.getPkId());
        Builder.access$402(r0, r3.getFromType());
        Builder.access$502(r0, r3.isGoldGame());
        return r0;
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

    public long getSourceUid() {
        return this.mSourceUid;
    }

    public boolean isGoldGame() {
        return this.isGoldGame;
    }
}
