package com.yy.appbase.unifyconfig.config;

import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class GroupToolsPlugIn {

    @Nullable
    private final String iconUrl;

    @Nullable
    private final String name;

    @Nullable
    private final Integer pluginType;

    public GroupToolsPlugIn(@Nullable String r1, @Nullable String r2, @Nullable Integer r3) {
        this.name = r1;
        this.iconUrl = r2;
        this.pluginType = r3;
    }

    public static /* synthetic */ GroupToolsPlugIn copy$default(GroupToolsPlugIn r0, String r1, String r2, Integer r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = r0.name;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = r0.iconUrl;
    L9:
        if ((r4 & 4) == 0) goto L12;
        r3 = r0.pluginType;
    L12:
        return r0.copy(r1, r2, r3);
    }

    @Nullable
    public final String component1() {
        return this.name;
    }

    @Nullable
    public final String component2() {
        return this.iconUrl;
    }

    @Nullable
    public final Integer component3() {
        return this.pluginType;
    }

    @NotNull
    public final GroupToolsPlugIn copy(@Nullable String r2, @Nullable String r3, @Nullable Integer r4) {
        return new GroupToolsPlugIn(r2, r3, r4);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof GroupToolsPlugIn) == true) goto L8;
        return false;
    L8:
        GroupToolsPlugIn r6 = (GroupToolsPlugIn) r5;
        if (Intrinsics.c(this.name, r6.name) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.iconUrl, r6.iconUrl) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.pluginType, r6.pluginType) == true) goto L17;
        return false;
    L17:
        return true;
    }

    @Nullable
    public final String getIconUrl() {
        return this.iconUrl;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final Integer getPluginType() {
        return this.pluginType;
    }

    public int hashCode() {
        String r0 = this.name;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        int r3 = r2 * 31;
        String r4 = this.iconUrl;
        if (r4 != null) goto L9;
        int r5 = 0;
    L10:
        int r6 = (r3 + r5) * 31;
        Integer r7 = this.pluginType;
        if (r7 == null) goto L15;
        r1 = r7.hashCode();
    L15:
        return r6 + r1;
    L9:
        r5 = r4.hashCode();
        goto L10
    L5:
        r2 = r0.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "GroupToolsPlugIn(name=" + this.name + ", iconUrl=" + this.iconUrl + ", pluginType=" + this.pluginType + ')';
    }
}
