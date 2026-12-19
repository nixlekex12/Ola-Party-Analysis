package com.yy.hiyo.game.base.config;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class GameCommonConfigData {

    @SerializedName("base_room_game_trans_bg_game")
    @NotNull
    private List<String> baseRoomTransBgGame;

    @SerializedName("crash_app_ids")
    @NotNull
    private Map<String, String> crashAppIds;

    @SerializedName("game_result_page_with_gallery")
    private boolean gameResultPageWithGallery;

    @SerializedName("unity_poker_game_list")
    @Nullable
    private List<String> pokerGameList;

    public GameCommonConfigData() {
        this.baseRoomTransBgGame = new ArrayList();
        this.crashAppIds = new LinkedHashMap();
    }

    @NotNull
    public final List<String> getBaseRoomTransBgGame() {
        return this.baseRoomTransBgGame;
    }

    @NotNull
    public final Map<String, String> getCrashAppIds() {
        return this.crashAppIds;
    }

    public final boolean getGameResultPageWithGallery() {
        return this.gameResultPageWithGallery;
    }

    @Nullable
    public final List<String> getPokerGameList() {
        return this.pokerGameList;
    }

    public final void setBaseRoomTransBgGame(@NotNull List<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.baseRoomTransBgGame = r2;
    }

    public final void setCrashAppIds(@NotNull Map<String, String> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.crashAppIds = r2;
    }

    public final void setGameResultPageWithGallery(boolean r1) {
        this.gameResultPageWithGallery = r1;
    }

    public final void setPokerGameList(@Nullable List<String> r1) {
        this.pokerGameList = r1;
    }
}
