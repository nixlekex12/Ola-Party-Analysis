package com.yy.hiyo.game.base.gamemode;

import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class GameModeSelectArg {
    private int from;
    private GameInfo gameInfo;
    private boolean isNewUser;
    private boolean isShowGuide;
    private List<GameModeInfo> modeInfoList;
    private IModeSelectCallback modeSelectCallback;
    private GameModeInfo selectedMode;
    private String windowBgUrl;

    /* JADX INFO: renamed from: com.yy.hiyo.game.base.gamemode.GameModeSelectArg$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static class Builder {
        private GameModeSelectArg gameModeSelectArg;

        private Builder() {
            this.gameModeSelectArg = new GameModeSelectArg(null);
        }

        /* synthetic */ Builder(AnonymousClass1 r1) {
            this();
        }

        public GameModeSelectArg build() {
            return this.gameModeSelectArg;
        }

        public Builder callback(IModeSelectCallback r2) {
            GameModeSelectArg.access$702(this.gameModeSelectArg, r2);
            return this;
        }

        public Builder from(int r2) {
            GameModeSelectArg.access$802(this.gameModeSelectArg, r2);
            return this;
        }

        public Builder game(GameInfo r2) {
            GameModeSelectArg.access$902(this.gameModeSelectArg, r2);
            return this;
        }

        public Builder isNewUser(boolean r2) {
            GameModeSelectArg.access$302(this.gameModeSelectArg, r2);
            return this;
        }

        public Builder isShowGuide(boolean r2) {
            GameModeSelectArg.access$202(this.gameModeSelectArg, r2);
            return this;
        }

        public Builder modeList(List<GameModeInfo> r2) {
            GameModeSelectArg.access$502(this.gameModeSelectArg, r2);
            return this;
        }

        public Builder selectedMode(GameModeInfo r2) {
            GameModeSelectArg.access$602(this.gameModeSelectArg, r2);
            return this;
        }

        public Builder windowBgUrl(String r2) {
            GameModeSelectArg.access$402(this.gameModeSelectArg, r2);
            return this;
        }
    }

    private GameModeSelectArg() {
    }

    /* synthetic */ GameModeSelectArg(AnonymousClass1 r1) {
        this();
    }

    static /* synthetic */ boolean access$202(GameModeSelectArg r0, boolean r1) {
        r0.isShowGuide = r1;
        return r1;
    }

    static /* synthetic */ boolean access$302(GameModeSelectArg r0, boolean r1) {
        r0.isNewUser = r1;
        return r1;
    }

    static /* synthetic */ String access$402(GameModeSelectArg r0, String r1) {
        r0.windowBgUrl = r1;
        return r1;
    }

    static /* synthetic */ List access$502(GameModeSelectArg r0, List r1) {
        r0.modeInfoList = r1;
        return r1;
    }

    static /* synthetic */ GameModeInfo access$602(GameModeSelectArg r0, GameModeInfo r1) {
        r0.selectedMode = r1;
        return r1;
    }

    static /* synthetic */ IModeSelectCallback access$702(GameModeSelectArg r0, IModeSelectCallback r1) {
        r0.modeSelectCallback = r1;
        return r1;
    }

    static /* synthetic */ int access$802(GameModeSelectArg r0, int r1) {
        r0.from = r1;
        return r1;
    }

    static /* synthetic */ GameInfo access$902(GameModeSelectArg r0, GameInfo r1) {
        r0.gameInfo = r1;
        return r1;
    }

    public static Builder builder() {
        return new Builder(null);
    }

    public int getFrom() {
        return this.from;
    }

    public GameInfo getGameInfo() {
        return this.gameInfo;
    }

    public List<GameModeInfo> getModeInfoList() {
        return this.modeInfoList;
    }

    public IModeSelectCallback getModeSelectCallback() {
        return this.modeSelectCallback;
    }

    public GameModeInfo getSelectedMode() {
        return this.selectedMode;
    }

    public String getWindowBgUrl() {
        return this.windowBgUrl;
    }

    public boolean isNewUser() {
        return this.isNewUser;
    }

    public boolean isShowGuide() {
        return this.isShowGuide;
    }
}
