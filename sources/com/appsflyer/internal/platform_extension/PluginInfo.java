package com.appsflyer.internal.platform_extension;

import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.j0;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata
public final class PluginInfo {

    @NotNull
    private final String AFInAppEventType;

    @NotNull
    private final Plugin AFKeystoreWrapper;

    @NotNull
    private final Map<String, String> values;

    @JvmOverloads
    public PluginInfo(@NotNull Plugin r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r8, "");
        Intrinsics.checkNotNullParameter(r9, "");
        this(r8, r9, null, 4, null);
    }

    @JvmOverloads
    public PluginInfo(@NotNull Plugin r2, @NotNull String r3, @NotNull Map<String, String> r4) {
        Intrinsics.checkNotNullParameter(r2, "");
        Intrinsics.checkNotNullParameter(r3, "");
        Intrinsics.checkNotNullParameter(r4, "");
        this.AFKeystoreWrapper = r2;
        this.AFInAppEventType = r3;
        this.values = r4;
    }

    public /* synthetic */ PluginInfo(Plugin r1, String r2, Map r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = j0.h();
    L5:
        this(r1, r2, r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PluginInfo copy$default(PluginInfo r0, Plugin r1, String r2, Map r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = r0.AFKeystoreWrapper;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = r0.AFInAppEventType;
    L9:
        if ((r4 & 4) == 0) goto L12;
        r3 = r0.values;
    L12:
        return r0.copy(r1, r2, r3);
    }

    @NotNull
    public final Plugin component1() {
        return this.AFKeystoreWrapper;
    }

    @NotNull
    public final String component2() {
        return this.AFInAppEventType;
    }

    @NotNull
    public final Map<String, String> component3() {
        return this.values;
    }

    @NotNull
    public final PluginInfo copy(@NotNull Plugin r2, @NotNull String r3, @NotNull Map<String, String> r4) {
        Intrinsics.checkNotNullParameter(r2, "");
        Intrinsics.checkNotNullParameter(r3, "");
        Intrinsics.checkNotNullParameter(r4, "");
        return new PluginInfo(r2, r3, r4);
    }

    public final boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof PluginInfo) == true) goto L8;
        return false;
    L8:
        PluginInfo r6 = (PluginInfo) r5;
        if (this.AFKeystoreWrapper == r6.AFKeystoreWrapper) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.AFInAppEventType, r6.AFInAppEventType) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.values, r6.values) == true) goto L17;
        return false;
    L17:
        return true;
    }

    @JvmName
    @NotNull
    public final Map<String, String> getAdditionalParams() {
        return this.values;
    }

    @JvmName
    @NotNull
    public final Plugin getPlugin() {
        return this.AFKeystoreWrapper;
    }

    @JvmName
    @NotNull
    public final String getVersion() {
        return this.AFInAppEventType;
    }

    public final int hashCode() {
        return (((this.AFKeystoreWrapper.hashCode() * 31) + this.AFInAppEventType.hashCode()) * 31) + this.values.hashCode();
    }

    @NotNull
    public final String toString() {
        StringBuilder r0 = new StringBuilder("PluginInfo(plugin=");
        r0.append(this.AFKeystoreWrapper);
        r0.append(", version=");
        r0.append(this.AFInAppEventType);
        r0.append(", additionalParams=");
        r0.append(this.values);
        r0.append(')');
        return r0.toString();
    }
}
