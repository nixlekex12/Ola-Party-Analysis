package androidx.startup;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.live.party.R;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    private static volatile a d;
    private static final Object e = null;

    @NonNull
    final Map<Class<?>, Object> a;

    @NonNull
    final Set<Class<? extends b<?>>> b;

    @NonNull
    final Context c;

    static {
        e = new Object();
    }

    a(@NonNull Context r1) {
        this.c = r1.getApplicationContext();
        this.b = new HashSet();
        this.a = new HashMap();
    }

    @NonNull
    public static a c(@NonNull Context r2) {
        if (d != null) goto L15;
        Object r0 = e;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (d != null) goto L9;
        d = new a(r2);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    void a() {
        androidx.tracing.b.a("Startup");     // Catch: Throwable -> L15 Throwable -> L17 PackageManager.NameNotFoundException -> L19
        ComponentName r0 = new ComponentName(this.c.getPackageName(), InitializationProvider.class.getName());     // Catch: Throwable -> L15 Throwable -> L17 PackageManager.NameNotFoundException -> L19
        Bundle r1 = this.c.getPackageManager().getProviderInfo(r0, TJ.FLAG_FORCESSE3).metaData;     // Catch: Throwable -> L15 Throwable -> L17 PackageManager.NameNotFoundException -> L19
        String r2 = this.c.getString(R.string.androidx_startup);     // Catch: Throwable -> L15 Throwable -> L17 PackageManager.NameNotFoundException -> L19
        if (r1 == null) goto L13;
        HashSet r3 = new HashSet();     // Catch: Throwable -> L15 Throwable -> L17 PackageManager.NameNotFoundException -> L19
        Iterator<String> r4 = r1.keySet().iterator();     // Catch: Throwable -> L15 Throwable -> L17 PackageManager.NameNotFoundException -> L19
    L6:
        if (r4.hasNext() == false) goto L13;
        String r5 = r4.next();     // Catch: Throwable -> L15 Throwable -> L17 PackageManager.NameNotFoundException -> L19
        if (r2.equals(r1.getString(r5, null)) == false) goto L6;
        Class<?> r6 = Class.forName(r5);     // Catch: Throwable -> L15 Throwable -> L17 PackageManager.NameNotFoundException -> L19
        if (b.class.isAssignableFrom(r6) == false) goto L6;
        this.b.add((Class<? extends b<?>>) r6);     // Catch: Throwable -> L15 Throwable -> L17 PackageManager.NameNotFoundException -> L19
        b(r6, r3);     // Catch: Throwable -> L15 Throwable -> L17 PackageManager.NameNotFoundException -> L19
    L13:
        androidx.tracing.b.b();
        return;
    L15:
        th = move-exception;
        androidx.tracing.b.b();
        throw th;
    L17:
        e = move-exception;
        throw new StartupException(e);     // Catch: Throwable -> L15
    }

    @NonNull
    <T> T b(@NonNull Class<? extends b<?>> r6, @NonNull Set<Class<?>> r7) {
        Object r0 = e;
        monitor-enter(r0);
    L34:
        th = move-exception;
        throw th;
    L5:
        if (androidx.tracing.b.d() == false) goto L8;
        androidx.tracing.b.a(r6.getSimpleName());     // Catch: Throwable -> L31
    L31:
        th = move-exception;
        androidx.tracing.b.b();     // Catch: Throwable -> L34
        throw th;     // Catch: Throwable -> L34
    L8:
        if (r7.contains(r6) == true) goto L30;
        if (this.a.containsKey(r6) == true) goto L25;
        r7.add(r6);     // Catch: Throwable -> L31
        b<?> r1 = r6.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);     // Catch: Throwable -> L22
        List<Class<? extends b<?>>> r2 = r1.dependencies();     // Catch: Throwable -> L22
        if (r2.isEmpty() == true) goto L20;
        Iterator<Class<? extends b<?>>> r3 = r2.iterator();     // Catch: Throwable -> L22
    L16:
        if (r3.hasNext() == false) goto L20;
        Class<? extends b<?>> r4 = r3.next();     // Catch: Throwable -> L22
        if (this.a.containsKey(r4) == true) goto L16;
        b(r4, r7);     // Catch: Throwable -> L22
    L20:
        T r5 = (T) r1.create(this.c);
        r7.remove(r6);     // Catch: Throwable -> L22
        this.a.put(r6, r5);     // Catch: Throwable -> L22
    L26:
        androidx.tracing.b.b();     // Catch: Throwable -> L34
        monitor-exit(r0);     // Catch: Throwable -> L34
        return r5;
    L22:
        th = move-exception;
        throw new StartupException(th);     // Catch: Throwable -> L31
    L25:
        r5 = (T) this.a.get(r6);
        goto L26
    L30:
        throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", new Object[]{r6.getName()}));     // Catch: Throwable -> L31
    }

    @NonNull
    public <T> T d(@NonNull Class<? extends b<T>> r2) {
        return (T) b(r2, new HashSet());
    }
}
