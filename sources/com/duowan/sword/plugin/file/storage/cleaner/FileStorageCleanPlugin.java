package com.duowan.sword.plugin.file.storage.cleaner;

import com.duowan.sword.plugin.Plugin;
import com.duowan.sword.plugin.PluginConfig;
import com.duowan.sword.plugin.s;
import com.duowan.sword.plugin.t;
import com.duowan.sword.utils.m;
import com.google.auto.service.AutoService;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@AutoService
public final class FileStorageCleanPlugin extends Plugin<CleanConfig> {

    @NotNull
    public static final a Companion = null;

    @Nullable
    private d cleanWorker;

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

    public FileStorageCleanPlugin() {
    }

    public final void extendLife(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "filePath");
        if (isPluginInvalid() == false) goto L5;
        return;
    L5:
        d r0 = this.cleanWorker;
        if (r0 == null) goto L9;
        r0.h(r2);
        return;
    }

    @Override // com.duowan.sword.plugin.Plugin
    public /* bridge */ /* synthetic */ PluginConfig fetchConfig() {
        return fetchConfig();
    }

    @Override // com.duowan.sword.plugin.Plugin
    @NotNull
    protected CleanConfig fetchConfig() {
        com.duowan.sword.plugin.a r0 = t.g;
        CleanConfig r1 = null;
        if (r0 == null) goto L5;
        String r2 = r0.c(this);
    L7:
        if (m.a.a(r2) == true) goto L9;
        s.a(getTAG(), "FileStorageCleanPlugin init,  Config  from cloud:" + r2, new Object[0]);
        r1 = (CleanConfig) com.duowan.sword.utils.c.a(r2, CleanConfig.class);
    L9:
        if (r1 == null) goto L11;
        return r1;
    L11:
        return new CleanConfig();
    L5:
        r2 = null;
        goto L7
    }

    @Override // com.duowan.sword.plugin.Plugin
    @NotNull
    public String getName() {
        return "file-storage-clean";
    }

    @Override // com.duowan.sword.plugin.Plugin
    protected void onCreate() {
        if (getConfig().getEnable() == false) goto L6;
        d r0 = new d(this);
        this.cleanWorker = r0;
        r0.r();
        return;
    }

    @Override // com.duowan.sword.plugin.Plugin
    protected void onDestroy() {
        d r0 = this.cleanWorker;
        if (r0 == null) goto L6;
        r0.q();
        return;
    }

    public final void registerCleanDir(@NotNull String r2, @NotNull com.duowan.sword.plugin.file.storage.cleaner.a r3) {
        Intrinsics.checkNotNullParameter(r2, "dir");
        Intrinsics.checkNotNullParameter(r3, "config");
        if (isPluginInvalid() == false) goto L5;
        return;
    L5:
        d r0 = this.cleanWorker;
        if (r0 == null) goto L9;
        r0.l(r2, r3);
        return;
    }

    @Override // com.duowan.sword.plugin.Plugin
    public int sampleLevel() {
        return 1;
    }

    public final void setDirRegister(@Nullable e r2) {
        if (isPluginInvalid() == false) goto L5;
        return;
    L5:
        d r0 = this.cleanWorker;
        if (r0 == null) goto L13;
        if (r2 == null) goto L10;
        Map<String, com.duowan.sword.plugin.file.storage.cleaner.a> r3 = r2.a();
    L11:
        r0.p(r3);
        return;
    L10:
        r3 = null;
        goto L11
    }
}
