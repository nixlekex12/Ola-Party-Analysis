package com.yy.hiyo.game.base;

import com.yy.hiyo.game.base.bean.GameInfo;

/* JADX INFO: loaded from: classes8.dex */
public class GameInitErrorBean {
    int errorCode;
    GameInfo gameInfo;
    String roomId;

    /* JADX INFO: renamed from: com.yy.hiyo.game.base.GameInitErrorBean$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private int errorCode;
        private GameInfo gameInfo;
        private String roomId;

        private Builder() {
        }

        /* synthetic */ Builder(AnonymousClass1 r1) {
            this();
        }

        static /* synthetic */ GameInfo access$000(Builder r0) {
            return r0.gameInfo;
        }

        static /* synthetic */ GameInfo access$002(Builder r0, GameInfo r1) {
            r0.gameInfo = r1;
            return r1;
        }

        static /* synthetic */ String access$100(Builder r0) {
            return r0.roomId;
        }

        static /* synthetic */ String access$102(Builder r0, String r1) {
            r0.roomId = r1;
            return r1;
        }

        static /* synthetic */ int access$200(Builder r0) {
            return r0.errorCode;
        }

        static /* synthetic */ int access$202(Builder r0, int r1) {
            r0.errorCode = r1;
            return r1;
        }

        public GameInitErrorBean build() {
            return new GameInitErrorBean(this, null);
        }

        public Builder errorCode(int r1) {
            this.errorCode = r1;
            return this;
        }

        public Builder gameInfo(GameInfo r1) {
            this.gameInfo = r1;
            return this;
        }

        public Builder roomId(String r1) {
            this.roomId = r1;
            return this;
        }
    }

    private GameInitErrorBean(Builder r2) {
        this.gameInfo = Builder.access$000(r2);
        this.roomId = Builder.access$100(r2);
        this.errorCode = Builder.access$200(r2);
    }

    /* synthetic */ GameInitErrorBean(Builder r1, AnonymousClass1 r2) {
        this(r1);
    }

    public static Builder newBuilder() {
        return new Builder(null);
    }

    public static Builder newBuilder(GameInitErrorBean r2) {
        Builder r0 = new Builder(null);
        Builder.access$002(r0, r2.getGameInfo());
        Builder.access$102(r0, r2.getRoomId());
        Builder.access$202(r0, r2.getErrorCode());
        return r0;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public GameInfo getGameInfo() {
        return this.gameInfo;
    }

    public String getRoomId() {
        return this.roomId;
    }
}
