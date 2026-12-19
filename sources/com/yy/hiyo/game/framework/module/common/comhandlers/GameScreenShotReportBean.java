package com.yy.hiyo.game.framework.module.common.comhandlers;

import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class GameScreenShotReportBean {

    @NotNull
    private final String gameId;

    @NotNull
    private final String imagePath;

    @NotNull
    private final String memo;

    @NotNull
    private final String reportText;
    private final long targetUid;

    public GameScreenShotReportBean(@NotNull String r2, @NotNull String r3, long r4, @NotNull String r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r2, "imagePath");
        Intrinsics.checkNotNullParameter(r3, "reportText");
        Intrinsics.checkNotNullParameter(r6, "gameId");
        Intrinsics.checkNotNullParameter(r7, "memo");
        this.imagePath = r2;
        this.reportText = r3;
        this.targetUid = r4;
        this.gameId = r6;
        this.memo = r7;
    }

    public static /* synthetic */ GameScreenShotReportBean copy$default(GameScreenShotReportBean r4, String r5, String r6, long r7, String r9, String r10, int r11, Object r12) {
        if ((r11 & 1) == 0) goto L6;
        r5 = r4.imagePath;
    L6:
        if ((r11 & 2) == 0) goto L8;
        r6 = r4.reportText;
    L8:
        String r13 = r6;
        if ((r11 & 4) == 0) goto L11;
        r7 = r4.targetUid;
    L11:
        long r0 = r7;
        if ((r11 & 8) == 0) goto L14;
        r9 = r4.gameId;
    L14:
        String r2 = r9;
        if ((r11 & 16) == 0) goto L17;
        r10 = r4.memo;
    L17:
        String r8 = r5;
        return r4.copy(r8, r13, r0, r2, r10);
    }

    @NotNull
    public final String component1() {
        return this.imagePath;
    }

    @NotNull
    public final String component2() {
        return this.reportText;
    }

    public final long component3() {
        return this.targetUid;
    }

    @NotNull
    public final String component4() {
        return this.gameId;
    }

    @NotNull
    public final String component5() {
        return this.memo;
    }

    @NotNull
    public final GameScreenShotReportBean copy(@NotNull String r9, @NotNull String r10, long r11, @NotNull String r13, @NotNull String r14) {
        Intrinsics.checkNotNullParameter(r9, "imagePath");
        Intrinsics.checkNotNullParameter(r10, "reportText");
        Intrinsics.checkNotNullParameter(r13, "gameId");
        Intrinsics.checkNotNullParameter(r14, "memo");
        return new GameScreenShotReportBean(r9, r10, r11, r13, r14);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof GameScreenShotReportBean) == true) goto L8;
        return false;
    L8:
        GameScreenShotReportBean r9 = (GameScreenShotReportBean) r8;
        if (Intrinsics.c(this.imagePath, r9.imagePath) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.reportText, r9.reportText) == true) goto L15;
        return false;
    L15:
        if (this.targetUid == r9.targetUid) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.gameId, r9.gameId) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.memo, r9.memo) == true) goto L23;
        return false;
    L23:
        return true;
    }

    @NotNull
    public final String getGameId() {
        return this.gameId;
    }

    @NotNull
    public final String getImagePath() {
        return this.imagePath;
    }

    @NotNull
    public final String getMemo() {
        return this.memo;
    }

    @NotNull
    public final String getReportText() {
        return this.reportText;
    }

    public final long getTargetUid() {
        return this.targetUid;
    }

    public int hashCode() {
        return (((((((this.imagePath.hashCode() * 31) + this.reportText.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.targetUid)) * 31) + this.gameId.hashCode()) * 31) + this.memo.hashCode();
    }

    @NotNull
    public String toString() {
        return "GameScreenShotReportBean(imagePath=" + this.imagePath + ", reportText=" + this.reportText + ", targetUid=" + this.targetUid + ", gameId=" + this.gameId + ", memo=" + this.memo + ')';
    }
}
