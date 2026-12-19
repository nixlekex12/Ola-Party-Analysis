package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
final class ImSocialRoomRecommend {

    @SerializedName("enable_gangup")
    private boolean enableGangup;

    @SerializedName("enable_party3d")
    private boolean enableParty3d;

    @SerializedName("game_icon")
    @NotNull
    private List<IMSocialRoomRecommendGangUpIcon> gameIcon;

    public ImSocialRoomRecommend() {
        this(false, false, null, 7, null);
    }

    public ImSocialRoomRecommend(boolean r2, boolean r3, @NotNull List<IMSocialRoomRecommendGangUpIcon> r4) {
        Intrinsics.checkNotNullParameter(r4, "gameIcon");
        this.enableGangup = r2;
        this.enableParty3d = r3;
        this.gameIcon = r4;
    }

    public /* synthetic */ ImSocialRoomRecommend(boolean r2, boolean r3, List r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 1) == 0) goto L6;
        r2 = false;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r3 = false;
    L9:
        if ((r5 & 4) == 0) goto L11;
        r4 = kotlin.collections.r.m();
    L11:
        this(r2, r3, r4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ImSocialRoomRecommend copy$default(ImSocialRoomRecommend r0, boolean r1, boolean r2, List r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = r0.enableGangup;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = r0.enableParty3d;
    L9:
        if ((r4 & 4) == 0) goto L12;
        r3 = r0.gameIcon;
    L12:
        return r0.copy(r1, r2, r3);
    }

    public final boolean component1() {
        return this.enableGangup;
    }

    public final boolean component2() {
        return this.enableParty3d;
    }

    @NotNull
    public final List<IMSocialRoomRecommendGangUpIcon> component3() {
        return this.gameIcon;
    }

    @NotNull
    public final ImSocialRoomRecommend copy(boolean r2, boolean r3, @NotNull List<IMSocialRoomRecommendGangUpIcon> r4) {
        Intrinsics.checkNotNullParameter(r4, "gameIcon");
        return new ImSocialRoomRecommend(r2, r3, r4);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ImSocialRoomRecommend) == true) goto L8;
        return false;
    L8:
        ImSocialRoomRecommend r6 = (ImSocialRoomRecommend) r5;
        if (this.enableGangup == r6.enableGangup) goto L12;
        return false;
    L12:
        if (this.enableParty3d == r6.enableParty3d) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.gameIcon, r6.gameIcon) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public final boolean getEnableGangup() {
        return this.enableGangup;
    }

    public final boolean getEnableParty3d() {
        return this.enableParty3d;
    }

    @NotNull
    public final List<IMSocialRoomRecommendGangUpIcon> getGameIcon() {
        return this.gameIcon;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    public int hashCode() {
        boolean r0 = this.enableGangup;
        ?? r1 = 1;
        ?? r2 = r0;
        if (r0 == false) goto L5;
        r2 = 1;
    L5:
        int r3 = r2 * 31;
        boolean r4 = this.enableParty3d;
        if (r4 == true) goto L10;
        r1 = r4;
    L10:
        return ((r3 + r1) * 31) + this.gameIcon.hashCode();
    }

    public final void setEnableGangup(boolean r1) {
        this.enableGangup = r1;
    }

    public final void setEnableParty3d(boolean r1) {
        this.enableParty3d = r1;
    }

    public final void setGameIcon(@NotNull List<IMSocialRoomRecommendGangUpIcon> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.gameIcon = r2;
    }

    @NotNull
    public String toString() {
        return "ImSocialRoomRecommend(enableGangup=" + this.enableGangup + ", enableParty3d=" + this.enableParty3d + ", gameIcon=" + this.gameIcon + ')';
    }
}
