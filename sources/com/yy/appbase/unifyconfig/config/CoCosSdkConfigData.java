package com.yy.appbase.unifyconfig.config;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public final class CoCosSdkConfigData {

    @SerializedName("defaultConfig")
    @Nullable
    private final xd defaultPrefConfig;
    private final boolean fixFileHashConflict;

    @SerializedName("gameConfigItem")
    @Nullable
    private final List<xd> gamePrefConfigItems;

    public CoCosSdkConfigData() {
        this(false, null, null, 7, null);
    }

    public CoCosSdkConfigData(boolean r1, @Nullable xd r2, @Nullable List<xd> r3) {
        this.fixFileHashConflict = r1;
        this.defaultPrefConfig = r2;
        this.gamePrefConfigItems = r3;
    }

    public /* synthetic */ CoCosSdkConfigData(boolean r2, xd r3, List r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 1) == 0) goto L6;
        r2 = true;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r3 = null;
    L9:
        if ((r5 & 4) == 0) goto L11;
        r4 = null;
    L11:
        this(r2, r3, r4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CoCosSdkConfigData copy$default(CoCosSdkConfigData r0, boolean r1, xd r2, List r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = r0.fixFileHashConflict;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = r0.defaultPrefConfig;
    L9:
        if ((r4 & 4) == 0) goto L12;
        r3 = r0.gamePrefConfigItems;
    L12:
        return r0.copy(r1, r2, r3);
    }

    public final boolean component1() {
        return this.fixFileHashConflict;
    }

    @Nullable
    public final xd component2() {
        return this.defaultPrefConfig;
    }

    @Nullable
    public final List<xd> component3() {
        return this.gamePrefConfigItems;
    }

    @NotNull
    public final CoCosSdkConfigData copy(boolean r2, @Nullable xd r3, @Nullable List<xd> r4) {
        return new CoCosSdkConfigData(r2, r3, r4);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof CoCosSdkConfigData) == true) goto L8;
        return false;
    L8:
        CoCosSdkConfigData r6 = (CoCosSdkConfigData) r5;
        if (this.fixFileHashConflict == r6.fixFileHashConflict) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.defaultPrefConfig, r6.defaultPrefConfig) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.gamePrefConfigItems, r6.gamePrefConfigItems) == true) goto L17;
        return false;
    L17:
        return true;
    }

    @Nullable
    public final xd getDefaultPrefConfig() {
        return this.defaultPrefConfig;
    }

    public final boolean getFixFileHashConflict() {
        return this.fixFileHashConflict;
    }

    @Nullable
    public final List<xd> getGamePrefConfigItems() {
        return this.gamePrefConfigItems;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public int hashCode() {
        boolean r0 = this.fixFileHashConflict;
        ?? r1 = r0;
        if (r0 == false) goto L5;
        r1 = 1;
    L5:
        int r2 = r1 * 31;
        xd r3 = this.defaultPrefConfig;
        int r4 = 0;
        if (r3 != null) goto L8;
        int r5 = 0;
    L9:
        int r6 = (r2 + r5) * 31;
        List<xd> r7 = this.gamePrefConfigItems;
        if (r7 == null) goto L14;
        r4 = r7.hashCode();
    L14:
        return r6 + r4;
    L8:
        r5 = r3.hashCode();
        goto L9
    }

    @NotNull
    public String toString() {
        return "CoCosSdkConfigData(fixFileHashConflict=" + this.fixFileHashConflict + ", defaultPrefConfig=" + this.defaultPrefConfig + ", gamePrefConfigItems=" + this.gamePrefConfigItems + ')';
    }
}
