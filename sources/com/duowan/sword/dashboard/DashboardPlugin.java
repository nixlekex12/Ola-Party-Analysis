package com.duowan.sword.dashboard;

import com.duowan.sword.plugin.Plugin;
import com.duowan.sword.plugin.PluginConfig;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class DashboardPlugin extends Plugin<DashboardConfig> {
    public DashboardPlugin() {
    }

    public static /* synthetic */ void reportIssueForWarning$default(DashboardPlugin r7, String r8, String r9, String r10, boolean r11, boolean r12, String r13, int r14, Object r15) {
        if ((r14 & 8) == 0) goto L5;
        boolean r4 = true;
    L7:
        if ((r14 & 16) == 0) goto L9;
        boolean r5 = false;
    L11:
        if ((r14 & 32) == 0) goto L13;
        r13 = null;
    L13:
        r7.reportIssueForWarning(r8, r9, r10, r4, r5, r13);
        return;
    L9:
        r5 = r12;
        goto L11
    L5:
        r4 = r11;
        goto L7
    }

    public final void addBigImageStackWhiteList(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "stack");
    }

    public final void addBigImageViewIdWhiteList(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "viewId");
    }

    public final void addBlockStackWhiteList(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "stack");
    }

    @Override // com.duowan.sword.plugin.Plugin
    @NotNull
    protected DashboardConfig fetchConfig() {
        return new DashboardConfig();
    }

    @Override // com.duowan.sword.plugin.Plugin
    public /* bridge */ /* synthetic */ PluginConfig fetchConfig() {
        return fetchConfig();
    }

    @Override // com.duowan.sword.plugin.Plugin
    @NotNull
    public String getName() {
        return "dashboard";
    }

    public final void hideFloatingIcon() {
    }

    public final void hideToolPanel() {
    }

    @Override // com.duowan.sword.plugin.Plugin
    protected void onCreate() {
    }

    @Override // com.duowan.sword.plugin.Plugin
    protected void onDestroy() {
    }

    public final void reportIssueForWarning(@NotNull String r1, @NotNull String r2, @NotNull String r3, boolean r4, boolean r5, @Nullable String r6) {
        Intrinsics.checkNotNullParameter(r1, "type");
        Intrinsics.checkNotNullParameter(r2, "desc");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CONTENT);
    }

    @Override // com.duowan.sword.plugin.Plugin
    public int sampleLevel() {
        return 0;
    }

    public final void showFloatingIcon() {
    }

    public final void showToolPanel() {
    }
}
