package com.yy.game.gamemodule.pkgame.tools;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public final class ToolsBoss {

    @NotNull
    private final j avatarLocationMap$delegate;

    @SerializedName("avatar_locations")
    @NotNull
    private List<GidLocation> avatarLocations;

    @SerializedName("is_support_gold_mode")
    private boolean isSupportGoldMode;

    @SerializedName("is_support_pk_event")
    private boolean isSupportPkEvent;

    @SerializedName("support_gids")
    @NotNull
    private List<String> supportGids;

    public ToolsBoss() {
        this(null, null, false, false, 15, null);
    }

    public ToolsBoss(@NotNull List<String> r2, @NotNull List<GidLocation> r3, boolean r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r2, "supportGids");
        Intrinsics.checkNotNullParameter(r3, "avatarLocations");
        this.supportGids = r2;
        this.avatarLocations = r3;
        this.isSupportPkEvent = r4;
        this.isSupportGoldMode = r5;
        this.avatarLocationMap$delegate = k.b(new ToolsBoss$avatarLocationMap$2(this));
    }

    public /* synthetic */ ToolsBoss(List r2, List r3, boolean r4, boolean r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 1) == 0) goto L6;
        r2 = r.m();
    L6:
        if ((r6 & 2) == 0) goto L9;
        r3 = r.m();
    L9:
        if ((r6 & 4) == 0) goto L12;
        r4 = false;
    L12:
        if ((r6 & 8) == 0) goto L14;
        r5 = false;
    L14:
        this(r2, r3, r4, r5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ToolsBoss copy$default(ToolsBoss r0, List r1, List r2, boolean r3, boolean r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = r0.supportGids;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r2 = r0.avatarLocations;
    L9:
        if ((r5 & 4) == 0) goto L12;
        r3 = r0.isSupportPkEvent;
    L12:
        if ((r5 & 8) == 0) goto L15;
        r4 = r0.isSupportGoldMode;
    L15:
        return r0.copy(r1, r2, r3, r4);
    }

    @NotNull
    public final List<String> component1() {
        return this.supportGids;
    }

    @NotNull
    public final List<GidLocation> component2() {
        return this.avatarLocations;
    }

    public final boolean component3() {
        return this.isSupportPkEvent;
    }

    public final boolean component4() {
        return this.isSupportGoldMode;
    }

    @NotNull
    public final ToolsBoss copy(@NotNull List<String> r2, @NotNull List<GidLocation> r3, boolean r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r2, "supportGids");
        Intrinsics.checkNotNullParameter(r3, "avatarLocations");
        return new ToolsBoss(r2, r3, r4, r5);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ToolsBoss) == true) goto L8;
        return false;
    L8:
        ToolsBoss r6 = (ToolsBoss) r5;
        if (Intrinsics.c(this.supportGids, r6.supportGids) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.avatarLocations, r6.avatarLocations) == true) goto L15;
        return false;
    L15:
        if (this.isSupportPkEvent == r6.isSupportPkEvent) goto L18;
        return false;
    L18:
        if (this.isSupportGoldMode == r6.isSupportGoldMode) goto L20;
        return false;
    L20:
        return true;
    }

    @NotNull
    public final Map<String, GidLocation> getAvatarLocationMap() {
        return (Map) this.avatarLocationMap$delegate.getValue();
    }

    @NotNull
    public final List<GidLocation> getAvatarLocations() {
        return this.avatarLocations;
    }

    @NotNull
    public final List<String> getSupportGids() {
        return this.supportGids;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        int r0 = ((this.supportGids.hashCode() * 31) + this.avatarLocations.hashCode()) * 31;
        boolean r1 = this.isSupportPkEvent;
        ?? r2 = 1;
        ?? r3 = r1;
        if (r1 == false) goto L5;
        r3 = 1;
    L5:
        int r4 = (r0 + r3) * 31;
        boolean r5 = this.isSupportGoldMode;
        if (r5 == true) goto L10;
        r2 = r5;
    L10:
        return r4 + r2;
    }

    public final boolean isSupportGoldMode() {
        return this.isSupportGoldMode;
    }

    public final boolean isSupportPkEvent() {
        return this.isSupportPkEvent;
    }

    public final void setAvatarLocations(@NotNull List<GidLocation> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.avatarLocations = r2;
    }

    public final void setSupportGids(@NotNull List<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.supportGids = r2;
    }

    public final void setSupportGoldMode(boolean r1) {
        this.isSupportGoldMode = r1;
    }

    public final void setSupportPkEvent(boolean r1) {
        this.isSupportPkEvent = r1;
    }

    @NotNull
    public String toString() {
        return "ToolsBoss(supportGids=" + this.supportGids + ", avatarLocations=" + this.avatarLocations + ", isSupportPkEvent=" + this.isSupportPkEvent + ", isSupportGoldMode=" + this.isSupportGoldMode + ')';
    }
}
