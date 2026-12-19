package com.duowan.hago.virtualscenelist.base.bean;

import com.yy.base.event.kvo.e;
import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.game.base.bean.GameInfo;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.theme3d.ThemeType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@DontProguardClass
public final class VirtualSceneListItemInfo extends e {
    private boolean exposed;

    @NotNull
    private final GameInfo gameInfo;
    private long lastUsedTime;

    @NotNull
    private final ThemeInfo themeInfo;

    public VirtualSceneListItemInfo(@NotNull GameInfo r2, @NotNull ThemeInfo r3) {
        Intrinsics.checkNotNullParameter(r2, "gameInfo");
        Intrinsics.checkNotNullParameter(r3, "themeInfo");
        this.gameInfo = r2;
        this.themeInfo = r3;
    }

    public final boolean getExposed() {
        return this.exposed;
    }

    @NotNull
    public final GameInfo getGameInfo() {
        return this.gameInfo;
    }

    public final long getLastUsedTime() {
        return this.lastUsedTime;
    }

    @NotNull
    public final ThemeInfo getThemeInfo() {
        return this.themeInfo;
    }

    public final boolean isActivity() {
        if (this.themeInfo.getTheme_type() != ThemeType.THEME_ACTIVITY.getValue()) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean isAvailable() {
        if (isManager() == false) goto L11;
        if (this.themeInfo.getThresholdLevel() != 0) goto L7;
    L8:
        return true;
    L7:
        if (this.themeInfo.getAcquireTime() > 0) goto L8;
        return false;
    L11:
        if (isActivity() == true) goto L13;
        return false;
    L13:
        return this.themeInfo.getValid();
    }

    public final boolean isManager() {
        if (this.themeInfo.getTheme_type() != ThemeType.THEME_MANAGE.getValue()) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean isNewScene() {
        boolean r0 = isAvailable();
        if (r0 == true) goto L5;
    L6:
        if (r0 == false) goto L8;
    L10:
        return false;
    L8:
        if (this.exposed == true) goto L10;
    L9:
        return true;
    L5:
        if (this.lastUsedTime == 0) goto L9;
        goto L6
    }

    public final void setExposed(boolean r1) {
        this.exposed = r1;
    }

    public final void setLastUsedTime(long r1) {
        this.lastUsedTime = r1;
    }
}
