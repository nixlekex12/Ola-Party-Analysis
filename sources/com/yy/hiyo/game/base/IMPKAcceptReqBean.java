package com.yy.hiyo.game.base;

import com.yy.base.utils.p1;

/* JADX INFO: loaded from: classes8.dex */
public class IMPKAcceptReqBean {
    boolean accept;
    int coinGradeType;
    String gameVersion;
    boolean isGoldGame;
    String mMyNick;
    String mMyPicUrl;
    int mMySex;
    String mPkId;
    long mRefuseType;

    /* JADX INFO: renamed from: com.yy.hiyo.game.base.IMPKAcceptReqBean$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private int coinGradeType;
        String gameVersion;
        private boolean isGoldGame;
        private boolean mAccept;
        private String mMyNick;
        private String mMyPicUrl;
        private int mMySex;
        private String mPkId;
        long mRefuseType;

        private Builder() {
        }

        /* synthetic */ Builder(AnonymousClass1 r1) {
            this();
        }

        static /* synthetic */ String access$000(Builder r0) {
            return r0.mPkId;
        }

        static /* synthetic */ String access$002(Builder r0, String r1) {
            r0.mPkId = r1;
            return r1;
        }

        static /* synthetic */ boolean access$100(Builder r0) {
            return r0.mAccept;
        }

        static /* synthetic */ boolean access$102(Builder r0, boolean r1) {
            r0.mAccept = r1;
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

        static /* synthetic */ boolean access$500(Builder r0) {
            return r0.isGoldGame;
        }

        static /* synthetic */ boolean access$502(Builder r0, boolean r1) {
            r0.isGoldGame = r1;
            return r1;
        }

        static /* synthetic */ int access$600(Builder r0) {
            return r0.coinGradeType;
        }

        static /* synthetic */ int access$602(Builder r0, int r1) {
            r0.coinGradeType = r1;
            return r1;
        }

        public Builder accept(boolean r1) {
            this.mAccept = r1;
            return this;
        }

        public IMPKAcceptReqBean build() {
            return new IMPKAcceptReqBean(this, null);
        }

        public Builder coinGradeType(int r1) {
            this.coinGradeType = r1;
            return this;
        }

        public Builder gameVersion(String r1) {
            this.gameVersion = r1;
            return this;
        }

        public Builder isGoldGame(boolean r1) {
            this.isGoldGame = r1;
            return this;
        }

        public Builder my_nick(String r1) {
            this.mMyNick = r1;
            return this;
        }

        public Builder my_pic_url(String r1) {
            this.mMyPicUrl = r1;
            return this;
        }

        public Builder my_sex(int r1) {
            this.mMySex = r1;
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
    }

    private IMPKAcceptReqBean(Builder r3) {
        this.mPkId = Builder.access$000(r3);
        this.accept = Builder.access$100(r3);
        this.mMyNick = Builder.access$200(r3);
        this.mMyPicUrl = Builder.access$300(r3);
        this.mMySex = Builder.access$400(r3);
        this.mRefuseType = r3.mRefuseType;
        this.gameVersion = r3.gameVersion;
        this.isGoldGame = Builder.access$500(r3);
        this.coinGradeType = Builder.access$600(r3);
    }

    /* synthetic */ IMPKAcceptReqBean(Builder r1, AnonymousClass1 r2) {
        this(r1);
    }

    public static boolean checkBean(IMPKAcceptReqBean r0) {
        if (p1.E(r0.getPkId()) == false) goto L6;
        return false;
    L6:
        return true;
    }

    public static Builder newBuilder() {
        return new Builder(null);
    }

    public static Builder newBuilder(IMPKAcceptReqBean r3) {
        Builder r0 = new Builder(null);
        Builder.access$002(r0, r3.getPkId());
        Builder.access$102(r0, r3.isAccept());
        Builder.access$202(r0, r3.getMyNick());
        Builder.access$302(r0, r3.getMyPicUrl());
        Builder.access$402(r0, r3.getMySex());
        r0.mRefuseType = 0;
        r0.gameVersion = r3.getGameVersion();
        Builder.access$502(r0, r3.isGoldGame());
        Builder.access$602(r0, r3.getCoinGradeType());
        return r0;
    }

    public int getCoinGradeType() {
        return this.coinGradeType;
    }

    public String getGameVersion() {
        return this.gameVersion;
    }

    public String getMyNick() {
        return this.mMyNick;
    }

    public String getMyPicUrl() {
        String r0 = this.mMyPicUrl;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    public int getMySex() {
        return this.mMySex;
    }

    public String getPkId() {
        return this.mPkId;
    }

    public boolean isAccept() {
        return this.accept;
    }

    public boolean isGoldGame() {
        return this.isGoldGame;
    }
}
