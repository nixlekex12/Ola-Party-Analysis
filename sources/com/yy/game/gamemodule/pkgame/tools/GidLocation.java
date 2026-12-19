package com.yy.game.gamemodule.pkgame.tools;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public final class GidLocation {

    @SerializedName("center_anim_offset")
    @NotNull
    private Offset centerAnimOffset;

    @SerializedName("gid")
    @NotNull
    private String gid;

    @SerializedName("my_avatar")
    @NotNull
    private Location myAvatar;

    @SerializedName("other_avatar")
    @NotNull
    private Location otherAvatar;

    public GidLocation() {
        this(null, null, null, null, 15, null);
    }

    public GidLocation(@NotNull String r2, @NotNull Location r3, @NotNull Location r4, @NotNull Offset r5) {
        Intrinsics.checkNotNullParameter(r2, "gid");
        Intrinsics.checkNotNullParameter(r3, "myAvatar");
        Intrinsics.checkNotNullParameter(r4, "otherAvatar");
        Intrinsics.checkNotNullParameter(r5, "centerAnimOffset");
        this.gid = r2;
        this.myAvatar = r3;
        this.otherAvatar = r4;
        this.centerAnimOffset = r5;
    }

    public /* synthetic */ GidLocation(String r18, Location r19, Location r20, Offset r21, int r22, DefaultConstructorMarker r23) {
        if ((r22 & 1) == 0) goto L5;
        String r0 = "";
    L7:
        if ((r22 & 2) == 0) goto L9;
        Location r1 = new Location(0, 0, 0, 0, 0.0f, null, 0, null, 0, 0.0f, false, 2047, null);
    L11:
        if ((r22 & 4) == 0) goto L13;
        Location r2 = new Location(0, 0, 0, 0, 0.0f, null, 0, null, 0, 0.0f, false, 2047, null);
    L15:
        if ((r22 & 8) == 0) goto L17;
        Offset r3 = new Offset(0, 0);
    L18:
        this(r0, r1, r2, r3);
        return;
    L17:
        r3 = r21;
        goto L18
    L13:
        r2 = r20;
        goto L15
    L9:
        r1 = r19;
        goto L11
    L5:
        r0 = r18;
        goto L7
    }

    public static /* synthetic */ GidLocation copy$default(GidLocation r0, String r1, Location r2, Location r3, Offset r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = r0.gid;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r2 = r0.myAvatar;
    L9:
        if ((r5 & 4) == 0) goto L12;
        r3 = r0.otherAvatar;
    L12:
        if ((r5 & 8) == 0) goto L15;
        r4 = r0.centerAnimOffset;
    L15:
        return r0.copy(r1, r2, r3, r4);
    }

    @NotNull
    public final String component1() {
        return this.gid;
    }

    @NotNull
    public final Location component2() {
        return this.myAvatar;
    }

    @NotNull
    public final Location component3() {
        return this.otherAvatar;
    }

    @NotNull
    public final Offset component4() {
        return this.centerAnimOffset;
    }

    @NotNull
    public final GidLocation copy(@NotNull String r2, @NotNull Location r3, @NotNull Location r4, @NotNull Offset r5) {
        Intrinsics.checkNotNullParameter(r2, "gid");
        Intrinsics.checkNotNullParameter(r3, "myAvatar");
        Intrinsics.checkNotNullParameter(r4, "otherAvatar");
        Intrinsics.checkNotNullParameter(r5, "centerAnimOffset");
        return new GidLocation(r2, r3, r4, r5);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof GidLocation) == true) goto L8;
        return false;
    L8:
        GidLocation r6 = (GidLocation) r5;
        if (Intrinsics.c(this.gid, r6.gid) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.myAvatar, r6.myAvatar) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.otherAvatar, r6.otherAvatar) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.centerAnimOffset, r6.centerAnimOffset) == true) goto L20;
        return false;
    L20:
        return true;
    }

    @NotNull
    public final Offset getCenterAnimOffset() {
        return this.centerAnimOffset;
    }

    @NotNull
    public final String getGid() {
        return this.gid;
    }

    @NotNull
    public final Location getMyAvatar() {
        return this.myAvatar;
    }

    @NotNull
    public final Location getOtherAvatar() {
        return this.otherAvatar;
    }

    public int hashCode() {
        return (((((this.gid.hashCode() * 31) + this.myAvatar.hashCode()) * 31) + this.otherAvatar.hashCode()) * 31) + this.centerAnimOffset.hashCode();
    }

    public final void setCenterAnimOffset(@NotNull Offset r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.centerAnimOffset = r2;
    }

    public final void setGid(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.gid = r2;
    }

    public final void setMyAvatar(@NotNull Location r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.myAvatar = r2;
    }

    public final void setOtherAvatar(@NotNull Location r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.otherAvatar = r2;
    }

    @NotNull
    public String toString() {
        return "GidLocation(gid=" + this.gid + ", myAvatar=" + this.myAvatar + ", otherAvatar=" + this.otherAvatar + ", centerAnimOffset=" + this.centerAnimOffset + ')';
    }
}
