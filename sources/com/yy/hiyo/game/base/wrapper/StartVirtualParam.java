package com.yy.hiyo.game.base.wrapper;

import android.net.Uri;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.callback.t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class StartVirtualParam {

    @NotNull
    private String cid;
    private long enterChannelTime;

    @Nullable
    private String enterExtParam;

    @Nullable
    private Uri enterExtUri;

    @NotNull
    private YYFrameLayout gameContainer;

    @Nullable
    private GameInfo gameInfo;

    @NotNull
    private String loadingToast;

    @NotNull
    private e0 panelLayer;

    @Nullable
    private t roomGameBridge;

    @NotNull
    private String sceneId;

    @NotNull
    private String sessionId;
    private int startType;

    public StartVirtualParam(@NotNull e0 r2, @NotNull YYFrameLayout r3) {
        Intrinsics.checkNotNullParameter(r2, "panelLayer");
        Intrinsics.checkNotNullParameter(r3, "gameContainer");
        this.panelLayer = r2;
        this.gameContainer = r3;
        this.sessionId = "";
        this.cid = "";
        this.loadingToast = "";
        this.sceneId = "";
    }

    @NotNull
    public final String getCid() {
        return this.cid;
    }

    public final long getEnterChannelTime() {
        return this.enterChannelTime;
    }

    @Nullable
    public final String getEnterExtParam() {
        return this.enterExtParam;
    }

    @Nullable
    public final Uri getEnterExtUri() {
        return this.enterExtUri;
    }

    @NotNull
    public final YYFrameLayout getGameContainer() {
        return this.gameContainer;
    }

    @Nullable
    public final GameInfo getGameInfo() {
        return this.gameInfo;
    }

    @NotNull
    public final String getLoadingToast() {
        return this.loadingToast;
    }

    @NotNull
    public final e0 getPanelLayer() {
        return this.panelLayer;
    }

    @Nullable
    public final t getRoomGameBridge() {
        return this.roomGameBridge;
    }

    @NotNull
    public final String getSceneId() {
        return this.sceneId;
    }

    @NotNull
    public final String getSessionId() {
        return this.sessionId;
    }

    public final int getStartType() {
        return this.startType;
    }

    public final void setCid(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.cid = r2;
    }

    public final void setEnterChannelTime(long r1) {
        this.enterChannelTime = r1;
    }

    public final void setEnterExtParam(@Nullable String r1) {
        this.enterExtParam = r1;
    }

    public final void setEnterExtUri(@Nullable Uri r1) {
        this.enterExtUri = r1;
    }

    public final void setGameContainer(@NotNull YYFrameLayout r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.gameContainer = r2;
    }

    public final void setGameInfo(@Nullable GameInfo r1) {
        this.gameInfo = r1;
    }

    public final void setLoadingToast(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.loadingToast = r2;
    }

    public final void setPanelLayer(@NotNull e0 r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.panelLayer = r2;
    }

    public final void setRoomGameBridge(@Nullable t r1) {
        this.roomGameBridge = r1;
    }

    public final void setSceneId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.sceneId = r2;
    }

    public final void setSessionId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.sessionId = r2;
    }

    public final void setStartType(int r1) {
        this.startType = r1;
    }
}
