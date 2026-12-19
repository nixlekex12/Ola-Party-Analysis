package com.duowan.sword.core;

import com.duowan.sword.plugin.Plugin;
import com.duowan.sword.plugin.s;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class k implements com.duowan.sword.plugin.l {

    @NotNull
    private final l a;

    @Nullable
    private Set<? extends Plugin<?>> b;

    @NotNull
    private final Map<String, Plugin<?>> c;

    @NotNull
    private final a d;

    @Nullable
    private Set<? extends Plugin<?>> e;

    @Metadata
    private final class a {
        final /* synthetic */ k a;

        public a(k r1) {
            this.a = r1;
        }

        @NotNull
        public synchronized Set<Plugin<?>> a() {
            monitor-enter(this);
        L18:
            th = move-exception;
            throw th;
        L4:
            if (k.d(this.a) != null) goto L6;
            k r0 = this.a;     // Catch: Throwable -> L18
            k.g(r0, k.f(r0).a());     // Catch: Throwable -> L18
        L6:
            HashSet r1 = new HashSet();     // Catch: Throwable -> L18
            Set r2 = k.d(this.a);     // Catch: Throwable -> L18
            if (r2 == null) goto L16;
            k r3 = this.a;     // Catch: Throwable -> L18
            Iterator r4 = r2.iterator();     // Catch: Throwable -> L18
        L9:
            if (r4.hasNext() == false) goto L16;
            Plugin r5 = (Plugin) r4.next();     // Catch: Throwable -> L18
            s.f("PluginRepository", "plugin: %s", new Object[]{r5.getName()});     // Catch: Throwable -> L18
            if (r5.isEnable() == true) goto L13;
            s.f("PluginRepository", "plugin not enable: %s", new Object[]{r5.getName()});     // Catch: Throwable -> L18
            r5.close();     // Catch: Throwable -> L18
            goto L9
        L13:
            r1.add(r5);     // Catch: Throwable -> L18
            k.e(r3).put(r5.getName(), r5);     // Catch: Throwable -> L18
            s.f("PluginRepository", "add plugin: %s", new Object[]{r5.getName()});     // Catch: Throwable -> L18
        L16:
            monitor-exit(this);
            return r1;
        }
    }

    public k(@NotNull l r2) {
        Intrinsics.checkNotNullParameter(r2, "pluginSource");
        this.a = r2;
        this.c = new LinkedHashMap();
        this.d = new a(this);
    }

    public static final /* synthetic */ Set d(k r0) {
        return r0.e;
    }

    public static final /* synthetic */ Map e(k r0) {
        return r0.c;
    }

    public static final /* synthetic */ l f(k r0) {
        return r0.a;
    }

    public static final /* synthetic */ void g(k r0, Set r1) {
        r0.e = r1;
    }

    @Override // com.duowan.sword.plugin.l
    public boolean a(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "name");
        Plugin<?> r5 = this.c.get(r4);     // Catch: Exception -> L7
        if (r5 == null) goto L9;
        return r5.isEnable();
    L9:
        return false;
    L7:
        e = move-exception;
        s.b("PluginRepository", "isPluginEnable error: %s", new Object[]{e.getMessage()});
        goto L9
    }

    @Override // com.duowan.sword.plugin.l
    @Nullable
    public <T extends Plugin<?>> T b(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "name");
        Plugin<?> r4 = this.c.get(r3);     // Catch: Exception -> L9
        if (r4 == null) goto L8;
        return (T) r4;
    L8:
        throw new NullPointerException("null cannot be cast to non-null type T of com.duowan.sword.core.PluginRepository.getPluginByName");     // Catch: Exception -> L9
    L9:
        e = move-exception;
        s.b("PluginRepository", "getPluginByName error: %s", new Object[]{e.getMessage()});
        return null;
    }

    @Override // com.duowan.sword.plugin.l
    @Nullable
    public <T extends Plugin<?>> T c(@NotNull Class<T> r5) {
        Intrinsics.checkNotNullParameter(r5, "clz");
        Set<Plugin<?>> r0 = h();     // Catch: Exception -> L11
        if (r0 == null) goto L20;
        Iterator<T> r1 = r0.iterator();     // Catch: Exception -> L11
    L7:
        if (r1.hasNext() == false) goto L21;
        T r2 = (T) r1.next();     // Catch: Exception -> L11
        if (Intrinsics.c(r2.getClass().getName(), r5.getName()) == false) goto L7;
        return r2;
    L21:
        return null;
    L20:
        return null;
    L11:
        e = move-exception;
        s.b("PluginRepository", "getPlugin error: %s", new Object[]{e.getMessage()});
        return null;
    }

    @Nullable
    public Set<Plugin<?>> h() {
        if (this.b != null) goto L6;
        this.b = this.d.a();
    L6:
        return this.b;
    }

    @Nullable
    public Set<Plugin<?>> i() {
        j(this.d.a());
        return h();
    }

    public void j(@Nullable Set<? extends Plugin<?>> r1) {
        this.b = r1;
    }
}
