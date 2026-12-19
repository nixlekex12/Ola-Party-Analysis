package com.yy.hiyo.game.base.event;

import com.yy.hiyo.game.base.GameModel;

/* JADX INFO: loaded from: classes8.dex */
public class OnGameWindowShowEvent {
    GameModel gameModel;
    int openSence;

    /* JADX INFO: renamed from: com.yy.hiyo.game.base.event.OnGameWindowShowEvent$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private GameModel gameModel;
        private int openSence;

        private Builder() {
        }

        /* synthetic */ Builder(AnonymousClass1 r1) {
            this();
        }

        static /* synthetic */ GameModel access$000(Builder r0) {
            return r0.gameModel;
        }

        static /* synthetic */ GameModel access$002(Builder r0, GameModel r1) {
            r0.gameModel = r1;
            return r1;
        }

        static /* synthetic */ int access$100(Builder r0) {
            return r0.openSence;
        }

        static /* synthetic */ int access$102(Builder r0, int r1) {
            r0.openSence = r1;
            return r1;
        }

        public OnGameWindowShowEvent build() {
            return new OnGameWindowShowEvent(this, null);
        }

        public Builder gameModel(GameModel r1) {
            this.gameModel = r1;
            return this;
        }

        public Builder openSence(int r1) {
            this.openSence = r1;
            return this;
        }
    }

    public OnGameWindowShowEvent(GameModel r1) {
        this.gameModel = r1;
    }

    private OnGameWindowShowEvent(Builder r2) {
        this.gameModel = Builder.access$000(r2);
        this.openSence = Builder.access$100(r2);
    }

    /* synthetic */ OnGameWindowShowEvent(Builder r1, AnonymousClass1 r2) {
        this(r1);
    }

    public static Builder newBuilder() {
        return new Builder(null);
    }

    public static Builder newBuilder(OnGameWindowShowEvent r2) {
        Builder r0 = new Builder(null);
        Builder.access$002(r0, r2.getGameModel());
        Builder.access$102(r0, r2.getOpenSence());
        return r0;
    }

    public GameModel getGameModel() {
        return this.gameModel;
    }

    public int getOpenSence() {
        return this.openSence;
    }
}
