package com.yy.appbase.unifyconfig.config;

import com.yy.base.utils.DontProguardClass;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class GroupToolsPlugInConfigData {

    @Nullable
    private final List<GroupToolsPlugIn> groupToolsPlugins;

    public GroupToolsPlugInConfigData(@Nullable List<GroupToolsPlugIn> r1) {
        this.groupToolsPlugins = r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GroupToolsPlugInConfigData copy$default(GroupToolsPlugInConfigData r0, List r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = r0.groupToolsPlugins;
    L6:
        return r0.copy(r1);
    }

    @Nullable
    public final List<GroupToolsPlugIn> component1() {
        return this.groupToolsPlugins;
    }

    @NotNull
    public final GroupToolsPlugInConfigData copy(@Nullable List<GroupToolsPlugIn> r2) {
        return new GroupToolsPlugInConfigData(r2);
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof GroupToolsPlugInConfigData) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.groupToolsPlugins, ((GroupToolsPlugInConfigData) r4).groupToolsPlugins) == true) goto L11;
        return false;
    L11:
        return true;
    }

    @Nullable
    public final List<GroupToolsPlugIn> getGroupToolsPlugins() {
        return this.groupToolsPlugins;
    }

    public int hashCode() {
        List<GroupToolsPlugIn> r0 = this.groupToolsPlugins;
        if (r0 != null) goto L6;
        return 0;
    L6:
        return r0.hashCode();
    }

    @NotNull
    public String toString() {
        return "GroupToolsPlugInConfigData(groupToolsPlugins=" + this.groupToolsPlugins + ')';
    }
}
