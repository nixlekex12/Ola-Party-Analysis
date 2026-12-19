package com.bumptech.glide;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import android.view.View;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.manager.q;
import com.bumptech.glide.request.target.k;
import com.bumptech.glide.util.l;
import com.bumptech.glide.util.m;
import com.hiyo.hgimage.glide.RuntimeContextKt;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class c implements ComponentCallbacks2 {

    @GuardedBy
    private static volatile c l;
    private static volatile boolean m;
    private final com.bumptech.glide.load.engine.i a;
    private final com.bumptech.glide.load.engine.bitmap_recycle.d b;
    private final com.bumptech.glide.load.engine.cache.i c;
    private final e d;
    private final com.bumptech.glide.load.engine.bitmap_recycle.b f;
    private final q g;
    private final com.bumptech.glide.manager.d h;

    @GuardedBy
    private final List<i> i;
    private final a j;
    private MemoryCategory k;

    public interface a {
        @NonNull
        com.bumptech.glide.request.i build();
    }

    c(@NonNull Context r15, @NonNull com.bumptech.glide.load.engine.i r16, @NonNull com.bumptech.glide.load.engine.cache.i r17, @NonNull com.bumptech.glide.load.engine.bitmap_recycle.d r18, @NonNull com.bumptech.glide.load.engine.bitmap_recycle.b r19, @NonNull q r20, @NonNull com.bumptech.glide.manager.d r21, int r22, @NonNull a r23, @NonNull Map<Class<?>, j<?, ?>> r24, @NonNull List<com.bumptech.glide.request.h<Object>> r25, @NonNull List<com.bumptech.glide.module.b> r26, @Nullable com.bumptech.glide.module.a r27, @NonNull f r28) {
        this.i = new ArrayList();
        this.k = MemoryCategory.NORMAL;
        this.a = r16;
        this.b = r18;
        this.f = r19;
        this.c = r17;
        this.g = r20;
        this.h = r21;
        this.j = r23;
        this.d = new e(r15, r19, g.d(this, r26, r27), new com.bumptech.glide.request.target.g(), r23, r24, r25, r16, r28, r22);
    }

    @GuardedBy
    private static void a(@NonNull Context r1, @Nullable GeneratedAppGlideModule r2) {
        if (m == true) goto L7;
        m = true;
        p(r1, r2);
        m = false;
        return;
    L7:
        throw new IllegalStateException("You cannot call Glide.get() in registerComponents(), use the provided Glide instance instead");
    }

    @NonNull
    public static c d(@NonNull Context r3) {
        if (l != null) goto L15;
        GeneratedAppGlideModule r0 = e(r3.getApplicationContext());
        monitor-enter(c.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (l != null) goto L9;
        a(r3, r0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(c.class);     // Catch: Throwable -> L11
    L15:
        return l;
    }

    @Nullable
    private static GeneratedAppGlideModule e(Context r5) {
        goto L13
    L19:
        return (GeneratedAppGlideModule) GeneratedAppGlideModuleImpl.class.getDeclaredConstructor(new Class[]{Context.class}).newInstance(new Object[]{r5.getApplicationContext()});
    L8:
        e = e;
    L11:
        t(e);
    L15:
        return null;
    L10:
        e = e;
    L6:
        e = e;
    L4:
        e = e;
    L13:
        if (m.u("Glide", 5) == false) goto L15;
        Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
        goto L15
    }

    @Nullable
    public static File k(@NonNull Context r1) {
        return l(r1, "image_manager_disk_cache");
    }

    @Nullable
    public static File l(@NonNull Context r2, @NonNull String r3) {
        File r4 = r2.getCacheDir();
        if (r4 == null) goto L12;
        File r1 = new File(r4, r3);
        if (r1.isDirectory() == false) goto L7;
    L10:
        return r1;
    L7:
        if (r1.mkdirs() == true) goto L10;
        return null;
    L12:
        if (m.u("Glide", 6) == false) goto L14;
        Log.e("Glide", "default disk cache dir is null");
    L14:
        return null;
    }

    @NonNull
    private static q o(@Nullable Context r1) {
        l.e(r1, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return d(r1).n();
    }

    @GuardedBy
    private static void p(@NonNull Context r1, @Nullable GeneratedAppGlideModule r2) {
        q(r1, new d(), r2);
    }

    @GuardedBy
    private static void q(@NonNull Context r6, @NonNull d r7, @Nullable GeneratedAppGlideModule r8) {
        Context r9 = r6.getApplicationContext();
        List<com.bumptech.glide.module.b> r0 = Collections.emptyList();
        if (r8 != null) goto L5;
    L6:
        r0 = new com.bumptech.glide.module.d(r9).a();
    L8:
        if (r8 == null) goto L19;
        if (r8.c().isEmpty() == true) goto L19;
        Set<Class<?>> r3 = r8.c();
        Iterator<com.bumptech.glide.module.b> r4 = r0.iterator();
    L13:
        if (r4.hasNext() == false) goto L19;
        if (r3.contains(r4.next().getClass()) == false) goto L13;
        m.u("Glide", 3);
        r4.remove();
    L19:
        if (m.u("Glide", 3) == false) goto L24;
        Iterator<com.bumptech.glide.module.b> r1 = r0.iterator();
    L22:
        if (r1.hasNext() == false) goto L24;
        com.bumptech.glide.module.b r2 = r1.next();
    L24:
        if (r8 == null) goto L26;
        q.b r5 = r8.d();
    L27:
        r7.g(r5);
        Iterator<com.bumptech.glide.module.b> r10 = r0.iterator();
    L29:
        if (r10.hasNext() == false) goto L31;
        r10.next().a(r9, r7);
        goto L29
    L31:
        if (r8 == null) goto L34;
        r8.a(r9, r7);
    L35:
        c r11 = r7.a(r9, r0, r8);
        r9.registerComponentCallbacks(r11);
        l = r11;
        return;
    L34:
        if (RuntimeContextKt.f() == false) goto L35;
        throw new RuntimeException("GlideAppModule not register");
    L26:
        r5 = null;
        goto L27
    L5:
        if (r8.b() == false) goto L8;
        goto L6
    }

    private static void t(Exception r2) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", r2);
    }

    @NonNull
    public static i w(@NonNull Activity r1) {
        return o(r1).j(r1);
    }

    @NonNull
    public static i x(@NonNull Context r1) {
        return o(r1).l(r1);
    }

    @NonNull
    public static i y(@NonNull View r1) {
        return o(r1.getContext()).m(r1);
    }

    @NonNull
    public static i z(@NonNull FragmentActivity r1) {
        return o(r1).o(r1);
    }

    public void b() {
        m.a();
        this.a.f();
    }

    public void c() {
        m.b();
        this.c.a();
        this.b.a();
        this.f.a();
    }

    @NonNull
    public com.bumptech.glide.load.engine.bitmap_recycle.b f() {
        return this.f;
    }

    @NonNull
    public com.bumptech.glide.load.engine.bitmap_recycle.d g() {
        return this.b;
    }

    com.bumptech.glide.manager.d h() {
        return this.h;
    }

    @NonNull
    public Context i() {
        return this.d.getBaseContext();
    }

    @NonNull
    e j() {
        return this.d;
    }

    @NonNull
    public Registry m() {
        return this.d.i();
    }

    @NonNull
    public q n() {
        return this.g;
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration r1) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        c();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int r1) {
        u(r1);
    }

    void r(i r3) {
        List<i> r0 = this.i;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (this.i.contains(r3) == true) goto L10;
        this.i.add(r3);     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L10:
        throw new IllegalStateException("Cannot register already registered manager");     // Catch: Throwable -> L11
    }

    boolean s(@NonNull k<?> r4) {
        List<i> r0 = this.i;
        monitor-enter(r0);
        Iterator<i> r1 = this.i.iterator();     // Catch: Throwable -> L15
    L6:
        if (r1.hasNext() == false) goto L12;
        if (r1.next().F(r4) == false) goto L6;
        monitor-exit(r0);     // Catch: Throwable -> L15
        return true;
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L15
        return false;
    L15:
        th = move-exception;
        throw th;
    }

    public void u(int r4) {
        m.b();
        List<i> r0 = this.i;
        monitor-enter(r0);
        Iterator<i> r1 = this.i.iterator();     // Catch: Throwable -> L11
    L6:
        if (r1.hasNext() == false) goto L8;
        r1.next().onTrimMemory(r4);     // Catch: Throwable -> L11
        goto L6
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L11
        this.c.c(r4);
        this.b.c(r4);
        this.f.c(r4);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    void v(i r3) {
        List<i> r0 = this.i;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (this.i.contains(r3) == false) goto L10;
        this.i.remove(r3);     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L10:
        throw new IllegalStateException("Cannot unregister not yet registered manager");     // Catch: Throwable -> L11
    }
}
