package com.duowan.sword;

import android.app.Application;
import androidx.annotation.MainThread;
import com.duowan.sword.core.n;
import com.duowan.sword.plugin.Issue;
import com.duowan.sword.plugin.Plugin;
import com.duowan.sword.plugin.SwordExecutor;
import com.duowan.sword.plugin.f;
import com.duowan.sword.plugin.g;
import com.duowan.sword.plugin.l;
import com.duowan.sword.plugin.s;
import com.duowan.sword.plugin.t;
import com.duowan.sword.utils.i;
import com.duowan.sword.utils.j;
import com.yy.hiidostatis.api.StatisContent;
import java.util.List;
import java.util.Stack;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class Sword {

    @NotNull
    public static final Sword INSTANCE = null;

    @Nullable
    private static n client;
    private static boolean isInited;
    private static boolean isStarted;

    @Nullable
    private static List<? extends com.duowan.sword.plugin.e<?>> mHookClassList;
    private static int sceneCounter;

    @NotNull
    private static final Stack<String> sceneStack = null;

    static {
        INSTANCE = new Sword();
        sceneStack = new Stack();
    }

    private Sword() {
    }

    public static /* synthetic */ void a(e r0, Issue r1) {
        m5init$lambda1(r0, r1);
    }

    public static final /* synthetic */ void access$setStarted$p(boolean r0) {
        isStarted = r0;
    }

    public static final /* synthetic */ void access$startInner(Sword r0, boolean r1) {
        r0.startInner(r1);
    }

    public static /* synthetic */ void b(String r0, Function1 r1) {
        m4getPluginByNameAsyc$lambda4(r0, r1);
    }

    public static /* synthetic */ void c(Class r0, Function1 r1) {
        m3getPluginAsyc$lambda5(r0, r1);
    }

    /* JADX INFO: renamed from: getPluginAsyc$lambda-5, reason: not valid java name */
    private static final void m3getPluginAsyc$lambda5(Class r1, Function1 r2) {
        Intrinsics.checkNotNullParameter(r1, "$clz");
        Intrinsics.checkNotNullParameter(r2, "$callback");
        l r0 = t.i;
        if (r0 == null) goto L5;
        Plugin r3 = r0.c(r1);
    L6:
        r2.invoke(r3);
        return;
    L5:
        r3 = null;
        goto L6
    }

    /* JADX INFO: renamed from: getPluginByNameAsyc$lambda-4, reason: not valid java name */
    private static final void m4getPluginByNameAsyc$lambda4(String r1, Function1 r2) {
        Intrinsics.checkNotNullParameter(r1, "$name");
        Intrinsics.checkNotNullParameter(r2, "$callback");
        l r0 = t.i;
        if (r0 == null) goto L5;
        Plugin r3 = r0.b(r1);
    L6:
        r2.invoke(r3);
        return;
    L5:
        r3 = null;
        goto L6
    }

    /* JADX INFO: renamed from: init$lambda-1, reason: not valid java name */
    private static final void m5init$lambda1(e r3, Issue r4) {
        Intrinsics.checkNotNullParameter(r3, "$config");
        Intrinsics.checkNotNullParameter(r4, "issue");
        if (r4.isUploadStat() == true) goto L5;
        return;
    L5:
        if (r3.m() == true) goto L11;
        StatisContent r0 = com.duowan.sword.core.util.b.a.a(r4);
        if (r0 == null) goto L12;
        s.f("Init", "upload stat: " + r4.getType(), new Object[0]);
        r3.l().a(r0);
        return;
    L12:
        return;
    }

    private final void initInner(Application r6) {
        s.f("Init", "initInner...", new Object[0]);     // Catch: Throwable -> L13
        isInited = true;     // Catch: Throwable -> L13
        if (t.f() == true) goto L10;
        if (i.a("global_enable", false) == true) goto L10;
        s.f("Init", "init abort FLAG_GLOBAL_ENABLE false...", new Object[0]);     // Catch: Throwable -> L13
        return;
    L10:
        if (client != null) goto L17;
        n r3 = new n();     // Catch: Throwable -> L13
        client = r3;     // Catch: Throwable -> L13
        r3.b(r6);     // Catch: Throwable -> L13
        s.f("Init", "initInner success...", new Object[0]);     // Catch: Throwable -> L13
        return;
    L17:
        return;
    L13:
        th = move-exception;
        s.b("Init", "init failed: %s", new Object[]{th.getMessage()});
    }

    private final void initRuntime(e r6) {
        if (r6.c() == null) goto L42;
        int r1 = 1;
        int r2 = 0;
        if (r6.b().length() != 0) goto L7;
        boolean r0 = true;
    L8:
        if (r0 == true) goto L40;
        if (r6.l() == null) goto L38;
        if (r6.h() == null) goto L36;
        i.v(j.c(r6.c(), "sword_sp"));
        g r3 = r6.i();
        if (r3 == null) goto L16;
        s.g(r3);
    L16:
        s.f("Init", "initRuntime:: " + r6, new Object[0]);
        t.g = new com.duowan.sword.core.c();
        t.b = r6.c();
        String r4 = r6.c().getPackageName();
        Intrinsics.checkNotNullExpressionValue(r4, "config.application.packageName");
        t.d = r4;
        t.e = r6.b();
        t.p = r6.m();
        t.s = r6.j();
        SwordExecutor.a.q(r6.g());
        t.j = r6.h();
        String r5 = r6.d();
        String r7 = "";
        if (r5 != null) goto L19;
        r5 = "";
    L19:
        t.o = r5;
        String r8 = r6.a();
        if (r8 == null) goto L23;
        r7 = r8;
    L23:
        t.l = r7;
        t r9 = t.a;
        if (r6.f() == true) goto L27;
        r1 = 0;
    L30:
        r9.k(r1);
        Integer r10 = r6.e();
        if (r10 == null) goto L33;
        r2 = r10.intValue();
    L33:
        t.q = r2;
        t.n = r6.k();
        return;
    L27:
        if (r6.m() == true) goto L30;
        r1 = 2;
        goto L30
    L36:
        throw new IllegalArgumentException("fileUploader is null");
    L38:
        throw new IllegalArgumentException("statReporter is null");
    L40:
        throw new IllegalArgumentException("appkey is empty");
    L7:
        r0 = false;
        goto L8
    L42:
        throw new IllegalArgumentException("application is null");
    }

    private final boolean requireInstalled() {
        n r0 = client;
        if (r0 == null) goto L9;
        Intrinsics.e(r0);
        if (r0.c() == false) goto L9;
        return true;
    L9:
        s.i("Init", "SwordApp has not been set or plugin not install finish.", new Object[0]);
        return false;
    }

    private final boolean requireSwordApp() {
        if (client != null) goto L6;
        s.i("Init", "SwordApp has not been set or plugin not install finish.", new Object[0]);
        return false;
    L6:
        return true;
    }

    private final void startInner(boolean r5) {
        if (isInited == true) goto L7;
        s.i("Init", "Instance has not been initialized. call start directly.", new Object[0]);
        return;
    L7:
        if (t.f() == false) goto L9;
    L28:
    L25:
        th = move-exception;
        s.b("Init", "Instance start error: %s", new Object[]{th.getMessage()});
        return;
    L13:
        if (client != null) goto L20;
        client = new n();     // Catch: Throwable -> L25
        Application r0 = t.b;     // Catch: Throwable -> L25
        if (r0 == null) goto L19;
        n r3 = client;     // Catch: Throwable -> L25
        if (r3 == null) goto L19;
        r3.b(r0);     // Catch: Throwable -> L25
    L19:
        s.f("Init", "init client success...", new Object[0]);     // Catch: Throwable -> L25
    L20:
        n r1 = client;     // Catch: Throwable -> L25
        if (r1 == null) goto L23;
        r1.d(r5, AnonymousClass2.INSTANCE);     // Catch: Throwable -> L25
    L23:
        s.f("Init", "Instance is started.", new Object[0]);     // Catch: Throwable -> L25
        return;
    L9:
        if (i.a("global_enable", false) == true) goto L28;
        s.f("Init", "start abort FLAG_GLOBAL_ENABLE false...", new Object[0]);
    }

    static /* synthetic */ void startInner$default(Sword r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = false;
    L5:
        r0.startInner(r1);
    }

    public final void close() {
    L12:
        th = move-exception;
        s.b("Init", "Instance closed error: %s ", new Object[]{th.getMessage()});
        return;
    L4:
        if (isInited == true) goto L7;
        s.i("Init", "Instance has not been initialized. call close directly.", new Object[0]);     // Catch: Throwable -> L12
        return;
    L7:
        n r2 = client;     // Catch: Throwable -> L12
        if (r2 == null) goto L10;
        r2.a();     // Catch: Throwable -> L12
    L10:
        client = null;     // Catch: Throwable -> L12
        t.a.b();     // Catch: Throwable -> L12
        isInited = false;     // Catch: Throwable -> L12
        s.i("Init", "Instance is closed.", new Object[0]);     // Catch: Throwable -> L12
    }

    public final void enterScene(@Nullable String r8) {
        if (r8 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L11;
        return;
    L11:
        t r3 = t.a;
        if (Intrinsics.c(r3.c(), r8) == false) goto L15;
        s.i("Init", "enterScene: scene: " + r8 + " already entered", new Object[0]);
        return;
    L15:
        Stack<String> r4 = sceneStack;
        if (r4.size() < 200) goto L19;
        s.i("Init", "enterScene: scene stack size exceeded the maximum limit", new Object[0]);
        r3.j("");
        return;
    L19:
        r4.push(r8);
        r3.j(r8);
        sceneCounter++;
        s.f("Init", "enterScene: " + r8, new Object[0]);
        return;
    L5:
        if (r8.length() == 0) goto L8;
        r2 = false;
        goto L9
    }

    public final void exitScene(@Nullable String r7) {
        if (r7 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        return;
    L12:
        if (sceneCounter > 0) goto L15;
        s.i("Init", "exitScene: no scene to exit", new Object[0]);
        return;
    L15:
        Stack<String> r2 = sceneStack;
        if (r2.isEmpty() == false) goto L19;
        s.i("Init", "exitScene: scene stack is empty", new Object[0]);
        t.a.j("");
        return;
    L19:
        String r3 = r2.peek();
        if (Intrinsics.c(r3, r7) == false) goto L22;
        r2.pop();
        t r4 = t.a;
        String r5 = r2.peek();
        Intrinsics.checkNotNullExpressionValue(r5, "sceneStack.peek()");
        r4.j(r5);
        sceneCounter--;
        s.f("Init", "exitScene: " + r7, new Object[0]);
        return;
    L22:
        t.a.j("");
        s.i("Init", "exitScene: scene: " + r7 + " not match last scene: " + r3, new Object[0]);
        return;
    L5:
        if (r7.length() == 0) goto L8;
        r1 = false;
        goto L9
    }

    @Nullable
    public final List<com.duowan.sword.plugin.e<?>> getMHookClassList() {
        return mHookClassList;
    }

    @Nullable
    public final <T extends Plugin<?>> T getPlugin(@NotNull Class<T> r4) {
        Intrinsics.checkNotNullParameter(r4, "clz");
    L9:
        e = move-exception;
        s.b("Init", e.getMessage(), new Object[0]);
        return null;
    L4:
        if (requireInstalled() == false) goto L14;
        l r1 = t.i;     // Catch: Exception -> L9
        if (r1 == null) goto L15;
        return (T) r1.c(r4);
    L15:
        return null;
    L14:
        return null;
    }

    public final <T extends Plugin<?>> void getPluginAsyc(@NotNull final Class<T> r3, @NotNull final Function1<? super T, Unit> r4) {
        Intrinsics.checkNotNullParameter(r3, "clz");
        Intrinsics.checkNotNullParameter(r4, "callback");
    L7:
        e = move-exception;
        s.b("Init", e.getMessage(), new Object[0]);
        return;
    L4:
        if (requireInstalled() == false) goto L12;
        SwordExecutor.a.execute(new d(r3, r4));     // Catch: Exception -> L7
        return;
    }

    @Nullable
    public final <T extends Plugin<?>> T getPluginByName(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "name");
    L9:
        e = move-exception;
        s.b("Init", e.getMessage(), new Object[0]);
        return null;
    L4:
        if (requireInstalled() == false) goto L14;
        l r1 = t.i;     // Catch: Exception -> L9
        if (r1 == null) goto L15;
        return (T) r1.b(r4);
    L15:
        return null;
    L14:
        return null;
    }

    public final <T extends Plugin<?>> void getPluginByNameAsyc(@NotNull final String r3, @NotNull final Function1<? super T, Unit> r4) {
        Intrinsics.checkNotNullParameter(r3, "name");
        Intrinsics.checkNotNullParameter(r4, "callback");
    L7:
        e = move-exception;
        s.b("Init", e.getMessage(), new Object[0]);
        return;
    L4:
        if (requireInstalled() == false) goto L12;
        SwordExecutor.a.execute(new b(r3, r4));     // Catch: Exception -> L7
        return;
    }

    @MainThread
    public final void init(@NotNull final e r3) {
        Intrinsics.checkNotNullParameter(r3, "config");
        if (isInited == false) goto L5;
        return;
    L5:
        initRuntime(r3);
        initInner(r3.c());
        com.duowan.sword.downgrade.d.a.d(r3.c());
        subscribeIssue(new c(r3));
    }

    public final boolean isPluginEnable(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "name");
    L9:
        e = move-exception;
        s.b("Init", e.getMessage(), new Object[0]);
        return false;
    L4:
        if (requireInstalled() == false) goto L14;
        l r1 = t.i;     // Catch: Exception -> L9
        if (r1 == null) goto L15;
        return r1.a(r4);
    L15:
        return false;
    L14:
        return false;
    }

    public final void registerHookClass(@NotNull List<? extends com.duowan.sword.plugin.e<?>> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        mHookClassList = r2;
    }

    public final void setMHookClassList(@Nullable List<? extends com.duowan.sword.plugin.e<?>> r1) {
        mHookClassList = r1;
    }

    public final void start() {
        startInner(false);
    }

    public final void subscribeIssue(@NotNull com.duowan.sword.plugin.b<Issue> r2) {
        Intrinsics.checkNotNullParameter(r2, "issueConsumer");
        if (requireSwordApp() == false) goto L8;
        f r0 = t.h;
        if (r0 == null) goto L9;
        r0.d(r2);
        return;
    L9:
        return;
    }

    public final void updateCloudConfig(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "jsonConfig");
        com.duowan.sword.plugin.a r0 = t.g;
        if (r0 == null) goto L6;
        r0.a(r3, AnonymousClass1.INSTANCE);
        return;
    }
}
