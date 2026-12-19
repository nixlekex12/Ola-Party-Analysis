package com.yy.hiyo.game.base;

/* JADX INFO: loaded from: classes8.dex */
public class GameWinDBQueryResult {
    GameResultBean gameResultBean;
    private final int mGameCount;

    /* JADX INFO: renamed from: com.yy.hiyo.game.base.GameWinDBQueryResult$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private GameResultBean gameResultBean;
        private int mGameCount;

        private Builder() {
        }

        /* synthetic */ Builder(AnonymousClass1 r1) {
            this();
        }

        static /* synthetic */ GameResultBean access$000(Builder r0) {
            return r0.gameResultBean;
        }

        static /* synthetic */ int access$100(Builder r0) {
            return r0.mGameCount;
        }

        static /* synthetic */ int access$102(Builder r0, int r1) {
            r0.mGameCount = r1;
            return r1;
        }

        public GameWinDBQueryResult build() {
            return new GameWinDBQueryResult(this, null);
        }

        public Builder gameResultBean(GameResultBean r1) {
            this.gameResultBean = r1;
            return this;
        }

        public Builder gameWinnerCount(int r1) {
            this.mGameCount = r1;
            return this;
        }
    }

    private GameWinDBQueryResult(Builder r2) {
        this.gameResultBean = Builder.access$000(r2);
        this.mGameCount = Builder.access$100(r2);
    }

    /* synthetic */ GameWinDBQueryResult(Builder r1, AnonymousClass1 r2) {
        this(r1);
    }

    public static Builder newBuilder() {
        return new Builder(null);
    }

    public static Builder newBuilder(GameWinDBQueryResult r2) {
        Builder r0 = new Builder(null);
        Builder.access$102(r0, r2.getGameCount());
        return r0;
    }

    public int getGameCount() {
        return this.mGameCount;
    }

    public GameResultBean getGameResultBean() {
        return this.gameResultBean;
    }
}
