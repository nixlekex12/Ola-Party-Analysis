package com.yy.hiyo.game.base.event;

import com.yy.hiyo.game.base.bean.GameInfo;

/* JADX INFO: loaded from: classes8.dex */
public class OnGameDestoryEvent {
    GameInfo gameInfo;
    String result;
    String roomId;

    /* JADX INFO: renamed from: com.yy.hiyo.game.base.event.OnGameDestoryEvent$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private GameInfo gameInfo;
        private String result;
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
            return r0.result;
        }

        static /* synthetic */ String access$102(Builder r0, String r1) {
            r0.result = r1;
            return r1;
        }

        static /* synthetic */ String access$200(Builder r0) {
            return r0.roomId;
        }

        static /* synthetic */ String access$202(Builder r0, String r1) {
            r0.roomId = r1;
            return r1;
        }

        public OnGameDestoryEvent build() {
            return new OnGameDestoryEvent(this, null);
        }

        public Builder gameInfo(GameInfo r1) {
            this.gameInfo = r1;
            return this;
        }

        public Builder result(String r1) {
            this.result = r1;
            return this;
        }

        public Builder roomId(String r1) {
            this.roomId = r1;
            return this;
        }
    }

    private OnGameDestoryEvent(Builder r2) {
        setGameInfo(Builder.access$000(r2));
        setResult(Builder.access$100(r2));
        setRoomId(Builder.access$200(r2));
    }

    /* synthetic */ OnGameDestoryEvent(Builder r1, AnonymousClass1 r2) {
        this(r1);
    }

    public static Builder newBuilder() {
        return new Builder(null);
    }

    public static Builder newBuilder(OnGameDestoryEvent r2) {
        Builder r0 = new Builder(null);
        Builder.access$002(r0, r2.getGameInfo());
        Builder.access$102(r0, r2.getResult());
        Builder.access$202(r0, r2.getRoomId());
        return r0;
    }

    public GameInfo getGameInfo() {
        return this.gameInfo;
    }

    public String getResult() {
        return this.result;
    }

    public String getRoomId() {
        return this.roomId;
    }

    public void setGameInfo(GameInfo r1) {
        this.gameInfo = r1;
    }

    public void setResult(String r1) {
        this.result = r1;
    }

    public void setRoomId(String r1) {
        this.roomId = r1;
    }
}
