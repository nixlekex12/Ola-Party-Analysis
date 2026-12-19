package com.duowan.sword.plugin;

import android.app.Application;
import com.duowan.sword.plugin.PluginConfig;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.Closeable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public abstract class Plugin<C extends PluginConfig> implements Closeable {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final kotlin.j TAG$delegate;
    public C config;
    public Application context;

    @NotNull
    private final kotlin.j foregroundListener$delegate;
    private boolean isInBackGround;
    private int status;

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

    public Plugin() {
        this.TAG$delegate = kotlin.k.b(new Plugin$TAG$2(this));
        this.foregroundListener$delegate = kotlin.k.b(new Plugin$foregroundListener$2(this));
    }

    public static /* synthetic */ void a(String r0, Plugin r1) {
        m6publishStatSampleIssue$lambda1(r0, r1);
    }

    private final h getForegroundListener() {
        return (h) this.foregroundListener$delegate.getValue();
    }

    /* JADX INFO: renamed from: publishStatSampleIssue$lambda-1, reason: not valid java name */
    private static final void m6publishStatSampleIssue$lambda1(String r3, Plugin r4) {
        Intrinsics.checkNotNullParameter(r3, "$tag");
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Issue r0 = new Issue("sample");     // Catch: Exception -> L5
        JSONObject r1 = new JSONObject();     // Catch: Exception -> L5
        r1.put(RemoteMessageConst.Notification.TAG, r3);     // Catch: Exception -> L5
        r0.setContent(r1);     // Catch: Exception -> L5
        r4.publishIssue(r0);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        if (r4.isDebug() == true) goto L10;
        s.b(r4.getTAG(), "publishStatSampleIssue  error ", new Object[]{e});
        return;
    L10:
        throw e;
    }

    public static /* synthetic */ void throwIfNotInvalid$default(Plugin r0, Function0 r1, Function0 r2, int r3, Object r4) {
        if (r4 != null) goto L15;
        if ((r3 & 1) == 0) goto L6;
        r1 = AnonymousClass1.INSTANCE;
    L6:
        Intrinsics.checkNotNullParameter(r1, "onDebug");
        Intrinsics.checkNotNullParameter(r2, "onRelease");
        if (r0.isPluginInvalid() == true) goto L10;
        return;
    L10:
        if (r0.isDebug() == false) goto L12;
        r1.invoke();
        return;
    L12:
        r2.invoke();
        return;
    L15:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: throwIfNotInvalid");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (isPluginInvalid() == false) goto L6;
        return;
    L6:
        if (isPluginInvalid() == false) goto L24;
        if (isDebug() == true) goto L11;
        return;
    L11:
        throw new RuntimeException("plugin destroy, but plugin has been already destroyed");
    L24:
        this.status = 2;     // Catch: Exception -> L18
        d r0 = t.f;     // Catch: Exception -> L18
        if (r0 == null) goto L16;
        r0.b(getForegroundListener());     // Catch: Exception -> L18
    L16:
        onDestroy();     // Catch: Exception -> L18
        return;
    L18:
        e = move-exception;
        if (isDebug() == true) goto L23;
        s.b(getTAG(), "[" + getName() + "] plugin destroy error", new Object[]{e});
        return;
    L23:
        throw e;
    }

    public final void create(@NotNull Application r7) {
        Intrinsics.checkNotNullParameter(r7, "context");
        setContext(r7);     // Catch: Exception -> L8
        this.status = 1;     // Catch: Exception -> L8
        d r8 = t.f;     // Catch: Exception -> L8
        if (r8 == null) goto L6;
        r8.c(getForegroundListener());     // Catch: Exception -> L8
    L6:
        setConfig(fetchConfig());     // Catch: Exception -> L8
        onCreate();     // Catch: Exception -> L8
        s.f(getTAG(), "[" + getName() + "] plugin created", new Object[0]);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        if (isDebug() == true) goto L13;
        s.b(getTAG(), "[" + getName() + "] plugin create error", new Object[]{e});
        return;
    L13:
        throw e;
    }

    @NotNull
    protected abstract C fetchConfig();

    @NotNull
    public final C getConfig() {
        C r0 = this.config;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("config");
        return null;
    }

    @NotNull
    public final Application getContext() {
        Application r0 = this.context;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("context");
        return null;
    }

    @NotNull
    public abstract String getName();

    @NotNull
    public final String getTAG() {
        return (String) this.TAG$delegate.getValue();
    }

    public final boolean isDebug() {
        if (t.a.d() > 0) goto L5;
    L7:
        return false;
    L5:
        if (getConfig().isDebug() == false) goto L7;
        return true;
    }

    public boolean isEnable() {
        com.duowan.sword.plugin.a r0 = t.g;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.b(this);
    }

    public final boolean isInBackGround() {
        return this.isInBackGround;
    }

    public boolean isPluginInvalid() {
        int r0 = this.status;
        if (r0 == 2) goto L7;
        if (r0 == 0) goto L7;
        return false;
    L7:
        return true;
    }

    protected abstract void onCreate();

    protected abstract void onDestroy();

    protected void onForeground(boolean r1) {
        this.isInBackGround = !r1;
    }

    public final void publishIssue(@Nullable Issue r5) {
        if (r5 != null) goto L13;
        return;
    L13:
        r5.getContent().put(CrashHianalyticsData.TIME, System.currentTimeMillis());     // Catch: Exception -> L7
        f r0 = t.h;     // Catch: Exception -> L7
        if (r0 == null) goto L15;
        r0.b(r5);     // Catch: Exception -> L7
        Unit r6 = Unit.a;     // Catch: Exception -> L7
        return;
    L15:
        return;
    L7:
        e = move-exception;
        if (isDebug() == true) goto L11;
        s.b(getTAG(), "publishIssue error", new Object[]{e});
        Unit r7 = Unit.a;
        return;
    L11:
        throw e;
    }

    public final void publishIssueAndMark(@Nullable Issue r4) {
        publishIssue(r4);     // Catch: Exception -> L9
        f r0 = t.h;     // Catch: Exception -> L9
        if (r0 == null) goto L17;
        if (r4 == null) goto L6;
        String r5 = r4.getKey();     // Catch: Exception -> L9
    L7:
        r0.a(r5);     // Catch: Exception -> L9
        return;
    L6:
        r5 = null;
        goto L7
    L17:
        return;
    L9:
        e = move-exception;
        if (isDebug() == true) goto L14;
        s.b(getTAG(), "publishIssue error", new Object[]{e});
        return;
    L14:
        throw e;
    }

    public final void publishStatSampleIssue(@NotNull final String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.TAG);
        SwordExecutor.a.execute(new j(r3, this));
    }

    public int sampleLevel() {
        return 1;
    }

    public final void setConfig(@NotNull C r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.config = r2;
    }

    public final void setContext(@NotNull Application r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.context = r2;
    }

    public final void setInBackGround(boolean r1) {
        this.isInBackGround = r1;
    }

    protected final void throwIfNotInvalid(@NotNull Function0<Unit> r2, @NotNull Function0<Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, "onDebug");
        Intrinsics.checkNotNullParameter(r3, "onRelease");
        if (isPluginInvalid() == true) goto L6;
        return;
    L6:
        if (isDebug() == false) goto L8;
        r2.invoke();
        return;
    L8:
        r3.invoke();
    }
}
