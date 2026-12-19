package com.yy.appbase.unifyconfig.config;

import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class GameTopVideoConfigData {
    private boolean popWhenGameTabFirstShow;
    private boolean showCountResetWhenClick;
    private int tipsShowMax;
    private int videoShowMax;

    public GameTopVideoConfigData() {
        this(0, 0, false, false, 15, null);
    }

    public GameTopVideoConfigData(int r1, int r2, boolean r3, boolean r4) {
        this.videoShowMax = r1;
        this.tipsShowMax = r2;
        this.showCountResetWhenClick = r3;
        this.popWhenGameTabFirstShow = r4;
    }

    public /* synthetic */ GameTopVideoConfigData(int r2, int r3, boolean r4, boolean r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 1) == 0) goto L6;
        r2 = 5;
    L6:
        if ((r6 & 2) == 0) goto L9;
        r3 = 5;
    L9:
        if ((r6 & 4) == 0) goto L12;
        r4 = false;
    L12:
        if ((r6 & 8) == 0) goto L14;
        r5 = false;
    L14:
        this(r2, r3, r4, r5);
    }

    public static /* synthetic */ GameTopVideoConfigData copy$default(GameTopVideoConfigData r0, int r1, int r2, boolean r3, boolean r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = r0.videoShowMax;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r2 = r0.tipsShowMax;
    L9:
        if ((r5 & 4) == 0) goto L12;
        r3 = r0.showCountResetWhenClick;
    L12:
        if ((r5 & 8) == 0) goto L15;
        r4 = r0.popWhenGameTabFirstShow;
    L15:
        return r0.copy(r1, r2, r3, r4);
    }

    public final int component1() {
        return this.videoShowMax;
    }

    public final int component2() {
        return this.tipsShowMax;
    }

    public final boolean component3() {
        return this.showCountResetWhenClick;
    }

    public final boolean component4() {
        return this.popWhenGameTabFirstShow;
    }

    @NotNull
    public final GameTopVideoConfigData copy(int r2, int r3, boolean r4, boolean r5) {
        return new GameTopVideoConfigData(r2, r3, r4, r5);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameTopVideoConfigData) == true) goto L8;
        return false;
    L8:
        GameTopVideoConfigData r6 = (GameTopVideoConfigData) r5;
        if (this.videoShowMax == r6.videoShowMax) goto L12;
        return false;
    L12:
        if (this.tipsShowMax == r6.tipsShowMax) goto L15;
        return false;
    L15:
        if (this.showCountResetWhenClick == r6.showCountResetWhenClick) goto L18;
        return false;
    L18:
        if (this.popWhenGameTabFirstShow == r6.popWhenGameTabFirstShow) goto L20;
        return false;
    L20:
        return true;
    }

    public final boolean getPopWhenGameTabFirstShow() {
        return this.popWhenGameTabFirstShow;
    }

    public final boolean getShowCountResetWhenClick() {
        return this.showCountResetWhenClick;
    }

    public final int getTipsShowMax() {
        return this.tipsShowMax;
    }

    public final int getVideoShowMax() {
        return this.videoShowMax;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        int r0 = ((this.videoShowMax * 31) + this.tipsShowMax) * 31;
        boolean r1 = this.showCountResetWhenClick;
        ?? r2 = 1;
        ?? r3 = r1;
        if (r1 == false) goto L5;
        r3 = 1;
    L5:
        int r4 = (r0 + r3) * 31;
        boolean r5 = this.popWhenGameTabFirstShow;
        if (r5 == true) goto L10;
        r2 = r5;
    L10:
        return r4 + r2;
    }

    public final void setPopWhenGameTabFirstShow(boolean r1) {
        this.popWhenGameTabFirstShow = r1;
    }

    public final void setShowCountResetWhenClick(boolean r1) {
        this.showCountResetWhenClick = r1;
    }

    public final void setTipsShowMax(int r1) {
        this.tipsShowMax = r1;
    }

    public final void setVideoShowMax(int r1) {
        this.videoShowMax = r1;
    }

    @NotNull
    public String toString() {
        return "GameTopVideoConfigData(videoShowMax=" + this.videoShowMax + ", tipsShowMax=" + this.tipsShowMax + ", showCountResetWhenClick=" + this.showCountResetWhenClick + ", popWhenGameTabFirstShow=" + this.popWhenGameTabFirstShow + ')';
    }
}
