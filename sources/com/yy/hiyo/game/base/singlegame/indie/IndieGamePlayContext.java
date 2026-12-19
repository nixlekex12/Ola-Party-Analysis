package com.yy.hiyo.game.base.singlegame.indie;

import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import com.yy.hiyo.game.service.bean.j;

/* JADX INFO: loaded from: classes8.dex */
public final class IndieGamePlayContext extends j {
    private GameAction gameAction;
    private String payload;

    /* JADX INFO: renamed from: com.yy.hiyo.game.base.singlegame.indie.IndieGamePlayContext$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static class Builder {
        private GameAction gameAction;
        private final GameContextDef$JoinFrom joinFrom;
        private String payload;
        private String roomId;

        public Builder(GameContextDef$JoinFrom r1) {
            this.joinFrom = r1;
            this.gameAction = GameAction.getDEFAULT();
        }

        static /* synthetic */ GameContextDef$JoinFrom access$000(Builder r0) {
            return r0.joinFrom;
        }

        static /* synthetic */ String access$100(Builder r0) {
            return r0.payload;
        }

        static /* synthetic */ String access$200(Builder r0) {
            return r0.roomId;
        }

        static /* synthetic */ GameAction access$300(Builder r0) {
            return r0.gameAction;
        }

        public IndieGamePlayContext build() {
            return new IndieGamePlayContext(this, null);
        }

        public Builder gameAction(GameAction r1) {
            this.gameAction = r1;
            return this;
        }

        public Builder payload(String r1) {
            this.payload = r1;
            return this;
        }

        public Builder roomId(String r1) {
            this.roomId = r1;
            return this;
        }
    }

    private IndieGamePlayContext(Builder r2) {
        super(Builder.access$000(r2));
        this.mFrom = Builder.access$000(r2);
        this.payload = Builder.access$100(r2);
        this.playerSessionId = Builder.access$200(r2);
        this.gameAction = Builder.access$300(r2);
    }

    /* synthetic */ IndieGamePlayContext(Builder r1, AnonymousClass1 r2) {
        this(r1);
    }

    public GameAction getGameAction() {
        return this.gameAction;
    }

    public String getPayload() {
        return this.payload;
    }
}
