package com.duowan.sword.core;

import android.app.Application;
import androidx.annotation.MainThread;
import com.duowan.sword.plugin.Plugin;
import com.duowan.sword.plugin.SwordExecutor;
import com.duowan.sword.plugin.s;
import com.duowan.sword.plugin.t;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class j {

    @NotNull
    public static final a d = null;

    @NotNull
    private final k a;

    @NotNull
    private final Application b;
    private volatile boolean c;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new a(null);
    }

    public j(@NotNull k r2, @NotNull Application r3) {
        Intrinsics.checkNotNullParameter(r2, "pluginRepository");
        Intrinsics.checkNotNullParameter(r3, "application");
        this.a = r2;
        this.b = r3;
    }

    public static /* synthetic */ void a(boolean r0, j r1, Function1 r2) {
        d(r0, r1, r2);
    }

    private static final void d(boolean r8, j r9, Function1 r10) {
        Intrinsics.checkNotNullParameter(r9, "this$0");
        Intrinsics.checkNotNullParameter(r10, "$finished");
        s.f("PluginInstaller", "install plugins real...", new Object[0]);     // Catch: Exception -> L27
        if (r8 == false) goto L6;
        Set<Plugin<?>> r11 = r9.a.i();     // Catch: Exception -> L27
    L7:
        if (r11 == null) goto L25;
        Iterator<T> r12 = r11.iterator();     // Catch: Exception -> L27
    L10:
        if (r12.hasNext() == false) goto L25;
        Plugin r2 = (Plugin) r12.next();     // Catch: Exception -> L27
        s.f("PluginInstaller", "plugin: " + r2.getName() + " isPluginInvalid: " + r2.isPluginInvalid(), new Object[0]);     // Catch: Exception -> L27
        if (r2.isPluginInvalid() == false) goto L10;
        if (t.f() == true) goto L16;
    L21:
        int r3 = com.duowan.sword.utils.i.f("sampling_level_" + r2.getName(), r2.sampleLevel());     // Catch: Exception -> L27
        if (com.duowan.sword.core.util.a.a.e(r2.getName(), r3) == true) goto L23;
        s.f("PluginInstaller", "plugin: [%s] forceStop", new Object[]{r2.getName()});     // Catch: Exception -> L27
        r2.close();     // Catch: Exception -> L27
        goto L10
    L23:
        s.f("PluginInstaller", "plugin: [%s] install, sample level = %s", new Object[]{r2.getName(), Integer.valueOf(r3)});     // Catch: Exception -> L27
        Application r4 = r9.b;     // Catch: Exception -> L27
    L20:
        r2.create(r4);     // Catch: Exception -> L27
        goto L10
    L16:
        if (Intrinsics.c(r2.getName(), "dashboard") == true) goto L19;
        if (Intrinsics.c(r2.getName(), "java-leak") == false) goto L21;
    L19:
        s.f("PluginInstaller", "plugin: [%s] install", new Object[]{r2.getName()});     // Catch: Exception -> L27
        r4 = r9.b;     // Catch: Exception -> L27
    L25:
        r10.invoke(Boolean.TRUE);     // Catch: Exception -> L27
        return;
    L6:
        r11 = r9.a.h();     // Catch: Exception -> L27
    L27:
        e = move-exception;
        if (t.f() == true) goto L32;
        s.b("PluginInstaller", "install plugins error:" + e.getMessage(), new Object[0]);
        r10.invoke(Boolean.FALSE);
        return;
    L32:
        throw e;
    }

    public final boolean b() {
        return this.c;
    }

    @MainThread
    public final void c(final boolean r4, @NotNull final Function1<? super Boolean, Unit> r5) {
        Intrinsics.checkNotNullParameter(r5, "finished");
        s.f("PluginInstaller", "try to install plugins... forceInstall: " + r4 + ", pluginInstalled: " + this.c, new Object[0]);
        if (this.c == false) goto L5;
        if (r4 == true) goto L5;
        return;
    L5:
        SwordExecutor.a.execute(new i(r4, this, r5));
        this.c = true;
    }
}
