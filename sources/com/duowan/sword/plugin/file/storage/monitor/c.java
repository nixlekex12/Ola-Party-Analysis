package com.duowan.sword.plugin.file.storage.monitor;

import android.app.Application;
import com.duowan.sword.plugin.s;
import com.duowan.sword.plugin.t;
import com.duowan.sword.plugin.u;
import com.yy.pushsvc.BuildConfig;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class c extends u<FileStorageMonitorPlugin> {

    @NotNull
    public static final a d = null;
    private static long f;
    private MonitorConfig.FullReportConfig b;
    private MonitorConfig.InspectConfig c;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final long a() {
            return c.c();
        }
    }

    @Metadata
    public static final class b implements com.duowan.sword.plugin.file.storage.monitor.a.InterfaceC0301a {
        b() {
        }

        @Override // com.duowan.sword.plugin.file.storage.monitor.a.InterfaceC0301a
        public void onError(int r1) {
        }
    }

    static {
        d = new a(null);
    }

    public c(@NotNull FileStorageMonitorPlugin r2) {
        Intrinsics.checkNotNullParameter(r2, "plugin");
        super(r2);
    }

    public static final /* synthetic */ long c() {
        return f;
    }

    private final void d(File r5, int r6, boolean r7) {
        MonitorConfig.FullReportConfig r1 = this.b;
        MonitorConfig.InspectConfig r2 = null;
        if (r1 != null) goto L5;
        Intrinsics.x("fullReportConfig");
        r1 = null;
    L5:
        MonitorConfig.InspectConfig r3 = this.c;
        if (r3 != null) goto L8;
        Intrinsics.x("inspectConfig");
    L9:
        new com.duowan.sword.plugin.file.storage.monitor.b(r1, r2).a(r5, r6, r7);
        return;
    L8:
        r2 = r3;
        goto L9
    }

    private final void e(boolean r4) {
        s.f("FileStorageMonitor", "scanRootDir start...", new Object[0]);
        Application r0 = t.b;
        File r1 = null;
        if (r0 == null) goto L5;
        File r2 = r0.getCacheDir();
    L6:
        if (r2 == null) goto L8;
        d(r2, com.duowan.sword.plugin.file.storage.d.a.a(), r4);
    L8:
        Application r3 = t.b;
        if (r3 == null) goto L11;
        File r5 = r3.getFilesDir();
    L12:
        if (r5 == null) goto L14;
        d(r5, com.duowan.sword.plugin.file.storage.d.a.b(), r4);
    L14:
        Application r6 = t.b;
        if (r6 == null) goto L17;
        File r7 = r6.getExternalCacheDir();
    L18:
        if (r7 == null) goto L20;
        d(r7, com.duowan.sword.plugin.file.storage.d.a.c(), r4);
    L20:
        Application r8 = t.b;
        if (r8 == null) goto L23;
        r1 = r8.getExternalFilesDir(null);
    L23:
        if (r1 == null) goto L26;
        d(r1, com.duowan.sword.plugin.file.storage.d.a.d(), r4);
        return;
    L26:
        return;
    L17:
        r7 = null;
        goto L18
    L11:
        r5 = null;
        goto L12
    L5:
        r2 = null;
        goto L6
    }

    public void f() {
    }

    public void g() {
        this.b = b().getConfig().getFullReportConfig();
        this.c = b().getConfig().getInspectConfig();
        MonitorConfig.FullReportConfig r0 = this.b;
        MonitorConfig.FullReportConfig r2 = null;
        if (r0 != null) goto L6;
        Intrinsics.x("fullReportConfig");
        r0 = null;
    L6:
        if (r0.getEnable() == true) goto L14;
        MonitorConfig.InspectConfig r1 = this.c;
        if (r1 != null) goto L11;
        Intrinsics.x("inspectConfig");
        r1 = null;
    L11:
        if (r1.getEnable() == true) goto L14;
        s.f("FileStorageMonitor", "inspect fail by not enable", new Object[0]);
        f = 0;
        return;
    L14:
        f = (System.currentTimeMillis() / ((long) 1000)) / ((long) BuildConfig.VERSION_CODE);
        MonitorConfig.InspectConfig r3 = this.c;
        if (r3 != null) goto L18;
        Intrinsics.x("inspectConfig");
        r3 = null;
    L18:
        if (r3.getEnable() == false) goto L23;
        s.f("FileStorageMonitor", "inspect summary", new Object[0]);
        MonitorConfig.InspectConfig r6 = this.c;
        if (r6 != null) goto L22;
        Intrinsics.x("inspectConfig");
        r6 = null;
    L22:
        new com.duowan.sword.plugin.file.storage.monitor.a(r6, b().getConfig().getWhitelist(), new b()).d();
    L23:
        MonitorConfig.FullReportConfig r4 = this.b;
        if (r4 != null) goto L26;
        Intrinsics.x("fullReportConfig");
    L28:
        if (r2.getEnable() == false) goto L31;
        s.f("FileStorageMonitor", "reportFull task start", new Object[0]);
        e(true);
        return;
    L31:
        return;
    L26:
        r2 = r4;
        goto L28
    }
}
