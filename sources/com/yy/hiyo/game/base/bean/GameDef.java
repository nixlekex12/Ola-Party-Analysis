package com.yy.hiyo.game.base.bean;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes8.dex */
public class GameDef extends BaseGameDef {

    @Retention(RetentionPolicy.CLASS)
    public @interface EngineConnectState {
    }

    @Retention(RetentionPolicy.CLASS)
    public @interface GameLifeCode {
    }

    @Retention(RetentionPolicy.CLASS)
    public @interface GameMode {
    }

    public static final enum GameResult extends Enum<GameResult> {
        private static final /* synthetic */ GameResult[] $VALUES = null;
        public static final GameResult GAME_DRAW = null;
        public static final GameResult GAME_LOSE = null;
        public static final GameResult GAME_WIN = null;

        static {
            GameResult r0 = new GameResult("GAME_WIN", 0);
            GAME_WIN = r0;
            GameResult r1 = new GameResult("GAME_DRAW", 1);
            GAME_DRAW = r1;
            GameResult r3 = new GameResult("GAME_LOSE", 2);
            GAME_LOSE = r3;
            $VALUES = new GameResult[]{r0, r1, r3};
        }

        private GameResult(String r1, int r2) {
            super(r1, r2);
        }

        public static GameResult valueOf(String r1) {
            return (GameResult) Enum.valueOf(GameResult.class, r1);
        }

        public static GameResult[] values() {
            return (GameResult[]) $VALUES.clone();
        }
    }

    @Retention(RetentionPolicy.CLASS)
    public @interface GameState {
    }

    @Retention(RetentionPolicy.CLASS)
    public @interface LuaInitErrorCode {
    }

    public static final enum MatchStatus extends Enum<MatchStatus> {
        private static final /* synthetic */ MatchStatus[] $VALUES = null;
        public static final MatchStatus MATCHING = null;
        public static final MatchStatus MATCHING_SUCCESS = null;

        static {
            MatchStatus r0 = new MatchStatus("MATCHING", 0);
            MATCHING = r0;
            MatchStatus r1 = new MatchStatus("MATCHING_SUCCESS", 1);
            MATCHING_SUCCESS = r1;
            $VALUES = new MatchStatus[]{r0, r1};
        }

        private MatchStatus(String r1, int r2) {
            super(r1, r2);
        }

        public static MatchStatus valueOf(String r1) {
            return (MatchStatus) Enum.valueOf(MatchStatus.class, r1);
        }

        public static MatchStatus[] values() {
            return (MatchStatus[]) $VALUES.clone();
        }
    }

    public static final enum PKGameInviteStatus extends Enum<PKGameInviteStatus> {
        private static final /* synthetic */ PKGameInviteStatus[] $VALUES = null;
        public static final PKGameInviteStatus JOIN_GAME = null;
        public static final PKGameInviteStatus JOIN_OTHER_GAME = null;
        public static final PKGameInviteStatus PLAY_AGAIN = null;
        public static final PKGameInviteStatus WAIT_OPPOENT = null;

        static {
            PKGameInviteStatus r0 = new PKGameInviteStatus("PLAY_AGAIN", 0);
            PLAY_AGAIN = r0;
            PKGameInviteStatus r1 = new PKGameInviteStatus("JOIN_GAME", 1);
            JOIN_GAME = r1;
            PKGameInviteStatus r3 = new PKGameInviteStatus("JOIN_OTHER_GAME", 2);
            JOIN_OTHER_GAME = r3;
            PKGameInviteStatus r5 = new PKGameInviteStatus("WAIT_OPPOENT", 3);
            WAIT_OPPOENT = r5;
            $VALUES = new PKGameInviteStatus[]{r0, r1, r3, r5};
        }

        private PKGameInviteStatus(String r1, int r2) {
            super(r1, r2);
        }

        public static PKGameInviteStatus valueOf(String r1) {
            return (PKGameInviteStatus) Enum.valueOf(PKGameInviteStatus.class, r1);
        }

        public static PKGameInviteStatus[] values() {
            return (PKGameInviteStatus[]) $VALUES.clone();
        }
    }

    @Retention(RetentionPolicy.CLASS)
    public @interface SendToGameType {
    }

    @Retention(RetentionPolicy.CLASS)
    public @interface Trigger {
    }

    @Retention(RetentionPolicy.CLASS)
    public @interface VoiceType {
    }

    public GameDef() {
    }
}
