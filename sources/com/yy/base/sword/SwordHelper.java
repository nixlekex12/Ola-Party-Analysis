package com.yy.base.sword;

import android.app.Application;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.view.ViewGroup;
import com.duowan.sword.Sword;
import com.duowan.sword.dashboard.DashboardPlugin;
import com.duowan.sword.plugin.file.storage.cleaner.FileStorageCleanPlugin;
import com.duowan.sword.plugin.javaoom.JavaLeakPlugin;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.VersionUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.a0;
import com.yy.framework.core.ui.z;
import com.yy.hiidostatis.api.StatisContent;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Deprecated;
import kotlin.collections.r;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
@SourceDebugExtension
public final class SwordHelper {

    @NotNull
    public static final SwordHelper INSTANCE = null;

    @JvmField
    @NotNull
    public static final List<String> NON_SINGLE_PAGE_WINDOW_LST = null;

    @NotNull
    private static String appVer;

    @JvmField
    public static boolean isLocalDebug;

    @NotNull
    private static final List<String> leakWhiteList = null;

    public static final class a implements com.duowan.sword.plugin.g {
        a() {
        }

        @Override // com.duowan.sword.plugin.g
        public void a(@Nullable String r3, @Nullable String r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "params");
            m.d("SwordHelper" + r3, r4, Arrays.copyOf(r5, r5.length));
        }

        @Override // com.duowan.sword.plugin.g
        public void b(@Nullable String r3, @Nullable Throwable r4, @Nullable String r5, @NotNull Object... r6) {
            Intrinsics.checkNotNullParameter(r6, "params");
            m.c("SwordHelper" + r3, r5, r4, Arrays.copyOf(r6, r6.length));
        }

        @Override // com.duowan.sword.plugin.g
        public void d(@Nullable String r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "params");
            boolean r4 = com.yy.base.env.m.a;
        }

        @Override // com.duowan.sword.plugin.g
        public void i(@Nullable String r3, @Nullable String r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "params");
            m.l("SwordHelper" + r3, r4, Arrays.copyOf(r5, r5.length));
        }

        @Override // com.duowan.sword.plugin.g
        public void v(@Nullable String r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "params");
            SwordHelper r4 = SwordHelper.INSTANCE;
        }

        @Override // com.duowan.sword.plugin.g
        public void w(@Nullable String r3, @Nullable String r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "params");
            m.w("SwordHelper" + r3, r4, Arrays.copyOf(r5, r5.length));
        }
    }

    public static final class b implements a0 {
        b() {
        }

        public static /* synthetic */ void a(AbstractWindow r0) {
            g(r0);
        }

        private static final void g(AbstractWindow r0) {
            SwordHelper.enterWindow(r0);
        }

        @Override // com.yy.framework.core.ui.a0
        public void b(@Nullable AbstractWindow r1) {
            z.b(this, r1);
            SwordHelper.exitWindow(r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void c(AbstractWindow r1) {
            z.a(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void d(boolean r1, int r2, int r3, int r4, int r5) {
            z.d(this, r1, r2, r3, r4, r5);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void h(AbstractWindow r1) {
            z.c(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public void i(@Nullable final AbstractWindow r2) {
            z.e(this, r2);
            u.W(new g(r2));
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void q(AbstractWindow r1) {
            z.f(this, r1);
        }
    }

    public static final class c implements com.opensource.svgaplayer.d.a {
        c() {
        }

        @Override // com.opensource.svgaplayer.d.a
        public void a(@NotNull String r3, @Nullable Bitmap r4, long r5, int r7) {
            Intrinsics.checkNotNullParameter(r3, "uri");
            if (r5 < 10485760) goto L6;
            m.w("SwordHelper", "发现大内存SVGA，  uri:" + r3 + ", totalSize:" + r5 + ", bitmap count:" + r7, new Object[0]);
            return;
        }
    }

    static {
        INSTANCE = new SwordHelper();
        appVer = "";
        NON_SINGLE_PAGE_WINDOW_LST = r.p(new String[]{"Splash", "HomePageNew", "ChannelWindow"});
        if (com.yy.base.g.f == true) goto L5;
    L7:
        boolean r0 = false;
    L8:
        isLocalDebug = r0;
        leakWhiteList = new ArrayList();
        return;
    L5:
        if (l.F() == false) goto L7;
        r0 = true;
        goto L8
    }

    private SwordHelper() {
    }

    public static /* synthetic */ void a() {
        init$lambda$0();
    }

    @JvmStatic
    public static final void addToLeakWhiteList(@NotNull Object r2) {
        Intrinsics.checkNotNullParameter(r2, "obj");
        List<String> r0 = leakWhiteList;
        String r3 = r2.getClass().getName();
        Intrinsics.checkNotNullExpressionValue(r3, "obj.javaClass.name");
        r0.add(r3);
    }

    public static /* synthetic */ void b(Bitmap r0, String r1) {
        init$lambda$1(r0, r1);
    }

    public static /* synthetic */ void c(StatisContent r0) {
        getConfig$lambda$2(r0);
    }

    @JvmStatic
    public static final void checkViewLevelAndOverDraw(@Nullable ViewGroup r7, @Nullable String r8) {
        if (com.yy.base.g.f == true) goto L11;
        return;
    L11:
        Class.forName("com.yy.perfcat.view.ViewCanary").getMethod("inspectView", new Class[]{ViewGroup.class, String.class}).invoke(null, new Object[]{r7, r8});     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        m.d("SwordHelper", e.getMessage(), new Object[0]);
    }

    public static /* synthetic */ void d() {
        notifyWhiteList$lambda$5();
    }

    @JvmStatic
    public static final void destroy() {
        Sword.INSTANCE.close();     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        m.c("SwordHelper", "destroy error", th, new Object[0]);
    }

    @JvmStatic
    public static final void detachViewLevelAndOverDraw(@Nullable ViewGroup r6) {
        if (com.yy.base.g.f == true) goto L11;
        return;
    L11:
        Class.forName("com.yy.perfcat.view.ViewCanary").getMethod("detachView", new Class[]{ViewGroup.class}).invoke(null, new Object[]{r6});     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        m.d("SwordHelper", e.getMessage(), new Object[0]);
    }

    public static /* synthetic */ void e() {
        setCloudConfig$lambda$4();
    }

    @JvmStatic
    public static final void enterWindow(@Nullable AbstractWindow r2) {
        if (r2 == null) goto L10;
        Sword.INSTANCE.enterScene(r2.getName());     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        m.d("SwordHelper", e.getMessage(), new Object[0]);
        return;
    }

    @JvmStatic
    public static final void exitWindow(@Nullable AbstractWindow r2) {
        if (r2 == null) goto L10;
        Sword.INSTANCE.exitScene(r2.getName());     // Catch: Exception -> L5
        leakWatch(r2);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        m.d("SwordHelper", e.getMessage(), new Object[0]);
        return;
    }

    private final String getCloudFileContent(Context r6) {
        if (isLocalDebug == false) goto L5;
    L7:
        String r0 = null;
    L8:
        if (r0 != null) goto L11;
        m.l("SwordHelper", "get config from asset !", new Object[0]);
        return getConfigFromAsset(r6);
    L11:
        return r0;
    L5:
        if (d1.g("SwordConfigValid", false) == false) goto L7;
        m.l("SwordHelper", "get config from inner file!", new Object[0]);
        r0 = com.yy.base.utils.filestorage.b.l().t(true, "sword_apm_config.json");
        goto L8
    }

    private final com.duowan.sword.e getConfig(com.duowan.sword.plugin.c r5) {
        if (com.yy.base.g.c != null) goto L5;
        String r0 = "com.hago.entry.activity.MainActivity";
    L6:
        com.duowan.sword.e.a r1 = new com.duowan.sword.e.a();
        Context r2 = com.yy.base.g.b;
        Intrinsics.f(r2, "null cannot be cast to non-null type android.app.Application");
        com.duowan.sword.e.a r3 = r1.c((Application) r2);
        Intrinsics.checkNotNullExpressionValue(r0, "singleActivityFullName");
        com.duowan.sword.e.a r4 = r3.m(r0).b("2d48c594e0244dc0a8e06483a9fc3d47").a(VersionUtils.a.f());
        if (com.yy.base.g.f == true) goto L9;
    L11:
        boolean r6 = false;
    L12:
        com.duowan.sword.e.a r7 = r4.g(r6).f(com.yy.base.utils.g.c());
        String r8 = com.yy.base.utils.g.b();
        Intrinsics.checkNotNullExpressionValue(r8, "getBranchName()");
        com.duowan.sword.e.a r9 = r7.e(r8);
        ExecutorService r10 = u.Q();
        Intrinsics.checkNotNullExpressionValue(r10, "newSwordExecutorDelegate()");
        return r9.h(r10).k(com.yy.base.g.e).j(l.F()).n(new e()).i(r5).l(new a()).d();
    L9:
        if (com.yy.base.env.m.e == true) goto L11;
        r6 = true;
        goto L12
    L5:
        r0 = com.yy.base.g.c.getClass().getName();
        goto L6
    }

    private static final void getConfig$lambda$2(StatisContent r1) {
        Intrinsics.checkNotNullParameter(r1, "stat");
        com.yy.yylite.commonbase.hiido.i.M(r1);
    }

    private final String getConfigFromAsset(Context r5) {
        StringBuilder r0 = new StringBuilder();
        AssetManager r6 = r5.getAssets();     // Catch: Throwable -> L13
        if (isLocalDebug == false) goto L6;
        BufferedReader r1 = new BufferedReader(new InputStreamReader(r6.open("sword_apm_config_for_debug.json")));     // Catch: Throwable -> L13
    L7:
        String r7 = r1.readLine();     // Catch: Throwable -> L13
        if (r7 == null) goto L11;
        r0.append(r7);     // Catch: Throwable -> L13
        goto L7
    L6:
        r1 = new BufferedReader(new InputStreamReader(r6.open("sword_apm_config.json")));     // Catch: Throwable -> L13
    L11:
        String r8 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r8, "stringBuilder.toString()");
        m.l("SwordHelper", "sword asset config:" + r8, new Object[0]);
        return r8;
    }

    @JvmStatic
    public static final void hideDashboard() {
        Sword.INSTANCE.getPluginAsyc(DashboardPlugin.class, AnonymousClass1.INSTANCE);
    }

    @JvmStatic
    public static final void init(@NotNull com.duowan.sword.plugin.c r2) {
        Intrinsics.checkNotNullParameter(r2, "fileUploader");
        com.yy.framework.core.ui.r.addGlobalMonitor(new b());
        Sword r0 = Sword.INSTANCE;
        SwordHelper r1 = INSTANCE;
        r0.init(r1.getConfig(r2));
        r1.setCloudConfig();
        r1.registerHookClassListener();
        u.X(new com.yy.base.sword.b(), 10000);
        if (com.yy.base.g.f == true) goto L5;
        return;
    L5:
        if (com.yy.base.env.m.e == true) goto L9;
        com.yy.base.memoryrecycle.b.p(new com.yy.base.sword.c());
        com.opensource.svgaplayer.d.a.r(new c());
        return;
    }

    private static final void init$lambda$0() {
        FileStorageCleanPlugin r0 = (FileStorageCleanPlugin) Sword.INSTANCE.getPluginByName("file-storage-clean");
        if (r0 == null) goto L11;
        r0.setDirRegister(new com.yy.base.sword.a());     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        m.d("SwordHelper", th.getMessage(), new Object[0]);
        return;
    }

    private static final void init$lambda$1(Bitmap r1, String r2) {
        com.duowan.sword.instrument.image.aop.a.a(r1, r2, l.F());
    }

    @JvmStatic
    public static final void leakWatch(@NotNull Object r4) {
        Intrinsics.checkNotNullParameter(r4, "obj");
        if (leakWhiteList.contains(r4.getClass().getName()) == false) goto L13;
        m.w("SwordHelper", r4.getClass().getName() + " in leakWatch white list, not watch!", new Object[0]);
        return;
    L13:
        JavaLeakPlugin r0 = (JavaLeakPlugin) Sword.INSTANCE.getPluginByName("java-leak");     // Catch: Throwable -> L10
        if (r0 == null) goto L15;
        r0.watch(r4);     // Catch: Throwable -> L10
        return;
    L15:
        return;
    L10:
        th = move-exception;
        m.c("SwordHelper", "leakWatch error", th, new Object[0]);
    }

    private final void notifyWhiteList() {
        if (isLocalDebug == false) goto L6;
        u.V(3000, new f());
        return;
    }

    private static final void notifyWhiteList$lambda$5() {
        Sword.INSTANCE.getPluginAsyc(DashboardPlugin.class, SwordHelper$notifyWhiteList$1$1.INSTANCE);
    }

    private final void registerHookClassListener() {
        if (com.yy.base.utils.g.e() == true) goto L5;
        return;
    L5:
        new SwordHookConfig();
    }

    @JvmStatic
    public static final void reportIssueToWaring(@NotNull final String r10, @NotNull final String r11, @NotNull final String r12, final boolean r13, final boolean r14, @Nullable final String r15) {
        Intrinsics.checkNotNullParameter(r10, "type");
        Intrinsics.checkNotNullParameter(r11, "desc");
        Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.Notification.CONTENT);
        if (com.yy.base.utils.g.e() == true) goto L6;
        m.w("SwordHelper", "reportIssueToIM is disabled", new Object[0]);
        return;
    L6:
        m.d("SwordHelper", "reportIssue:: type:" + r10 + ", desc:" + r11 + ", content:" + r12, new Object[0]);
        Sword.INSTANCE.getPluginAsyc(DashboardPlugin.class, new C40141(r10, r11, r12, r13, r14, r15));
    }

    public static /* synthetic */ void reportIssueToWaring$default(String r7, String r8, String r9, boolean r10, boolean r11, String r12, int r13, Object r14) {
        if ((r13 & 8) == 0) goto L5;
        boolean r4 = false;
    L7:
        if ((r13 & 16) == 0) goto L9;
        boolean r5 = false;
    L11:
        if ((r13 & 32) == 0) goto L13;
        r12 = null;
    L13:
        reportIssueToWaring(r7, r8, r9, r4, r5, r12);
        return;
    L9:
        r5 = r11;
        goto L11
    L5:
        r4 = r10;
        goto L7
    }

    private final void setCloudConfig() {
        u.q(new d());
    }

    private static final void setCloudConfig$lambda$4() {
        SwordHelper r0 = INSTANCE;
        Context r1 = com.yy.base.g.b;
        Intrinsics.checkNotNullExpressionValue(r1, "sApplicationContext");
        String r2 = r0.getCloudFileContent(r1);
        if (p1.E(r2) == true) goto L6;
        Sword.INSTANCE.updateCloudConfig(r2);
        return;
    }

    @JvmStatic
    public static final void showDashboard() {
        Sword.INSTANCE.getPluginAsyc(DashboardPlugin.class, C40151.INSTANCE);
    }

    @JvmStatic
    public static final void start() {
        m.l("SwordHelper", "sword start", new Object[0]);
        Sword.INSTANCE.start();
        INSTANCE.notifyWhiteList();
    }

    @Deprecated
    @JvmStatic
    public static final void updateVisibleWindow(@Nullable String r0) {
    }

    public final void extendLife(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "filePath");
        FileStorageCleanPlugin r0 = (FileStorageCleanPlugin) Sword.INSTANCE.getPluginByName("file-storage-clean");     // Catch: Throwable -> L7
        if (r0 == null) goto L12;
        r0.extendLife(r3);     // Catch: Throwable -> L7
        return;
    L12:
        return;
    L7:
        th = move-exception;
        m.d("SwordHelper", th.getMessage(), new Object[0]);
    }

    public final void flushHookLogToFile() {
        SwordHookConfig.c.c();
    }

    public final void hideFloatingIcon() {
        Sword.INSTANCE.getPluginAsyc(DashboardPlugin.class, C40131.INSTANCE);
    }

    public final void registerCleanDir(@NotNull String r3, @NotNull com.duowan.sword.plugin.file.storage.cleaner.a r4) {
        Intrinsics.checkNotNullParameter(r3, "dir");
        Intrinsics.checkNotNullParameter(r4, "config");
        FileStorageCleanPlugin r0 = (FileStorageCleanPlugin) Sword.INSTANCE.getPluginByName("file-storage-clean");     // Catch: Throwable -> L7
        if (r0 == null) goto L12;
        r0.registerCleanDir(r3, r4);     // Catch: Throwable -> L7
        return;
    L12:
        return;
    L7:
        th = move-exception;
        m.d("SwordHelper", th.getMessage(), new Object[0]);
    }

    public final void showFloatingIcon() {
        Sword.INSTANCE.getPluginAsyc(DashboardPlugin.class, C40161.INSTANCE);
    }
}
