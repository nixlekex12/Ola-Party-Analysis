package com.duowan.sword.plugin.file.storage.monitor;

import com.duowan.sword.plugin.Plugin;
import com.duowan.sword.plugin.PluginConfig;
import com.duowan.sword.plugin.SwordExecutor;
import com.duowan.sword.plugin.s;
import com.duowan.sword.plugin.t;
import com.duowan.sword.utils.m;
import com.google.auto.service.AutoService;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@AutoService
public final class FileStorageMonitorPlugin extends Plugin<MonitorConfig> {

    @NotNull
    public static final a Companion = null;

    @Nullable
    private c monitorWorker;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public FileStorageMonitorPlugin() {
    }

    public static /* synthetic */ void b(FileStorageMonitorPlugin r0) {
        m8onCreate$lambda0(r0);
    }

    /* JADX INFO: renamed from: onCreate$lambda-0, reason: not valid java name */
    private static final void m8onCreate$lambda0(FileStorageMonitorPlugin r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        c r2 = r1.monitorWorker;
        if (r2 == null) goto L6;
        r2.g();
        return;
    }

    @Override // com.duowan.sword.plugin.Plugin
    public /* bridge */ /* synthetic */ PluginConfig fetchConfig() {
        return fetchConfig();
    }

    @Override // com.duowan.sword.plugin.Plugin
    @NotNull
    protected MonitorConfig fetchConfig() {
        com.duowan.sword.plugin.a r0 = t.g;
        MonitorConfig r1 = null;
        if (r0 == null) goto L5;
        String r2 = r0.c(this);
    L7:
        if (m.a.a(r2) == true) goto L9;
        s.a(getTAG(), "FileStorageMonitorPlugin init,  Config  from cloud:" + r2, new Object[0]);
        r1 = (MonitorConfig) com.duowan.sword.utils.c.a(r2, MonitorConfig.class);
    L9:
        if (r1 == null) goto L11;
        return r1;
    L11:
        return new MonitorConfig();
    L5:
        r2 = null;
        goto L7
    }

    @Override // com.duowan.sword.plugin.Plugin
    @NotNull
    public String getName() {
        return "file-storage-monitor";
    }

    @Override // com.duowan.sword.plugin.Plugin
    protected void onCreate() {
        if (getConfig().getEnable() == true) goto L5;
        return;
    L5:
        if (getConfig().getEnableInLowPhone() == false) goto L7;
    L9:
        this.monitorWorker = new c(this);
        SwordExecutor.a.execute(new d(this), 20000);
        return;
    L7:
        if (t.s > 1) goto L9;
    }

    @Override // com.duowan.sword.plugin.Plugin
    protected void onDestroy() {
        c r0 = this.monitorWorker;
        if (r0 == null) goto L6;
        r0.f();
        return;
    }

    @Override // com.duowan.sword.plugin.Plugin
    public int sampleLevel() {
        return 2;
    }
}
