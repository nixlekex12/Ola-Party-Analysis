package kotlinx.coroutines.internal;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ServiceLoader;
import java.util.Set;
import java.util.jar.JarFile;
import java.util.zip.ZipEntry;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class j {

    @NotNull
    public static final j a = null;

    static {
        a = new j();
    }

    private j() {
    }

    private final <S> S a(String r2, ClassLoader r3, Class<S> r4) {
        Class<?> r5 = Class.forName(r2, false, r3);
        if (r4.isAssignableFrom(r5) == false) goto L7;
        return r4.cast(r5.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
    L7:
        throw new IllegalArgumentException(("Expected service of class " + r4 + ", but found " + r5).toString());
    }

    private final <S> List<S> b(Class<S> r1, ClassLoader r2) {
        return d(r1, r2);
    L5:
        return kotlin.collections.r.U0(ServiceLoader.load(r1, r2));
    }

    private final List<String> e(URL r6) {
        String r0 = r6.toString();
        if (kotlin.text.h.P(r0, "jar", false, 2, null) == false) goto L25;
        String r7 = kotlin.text.h.Z0(kotlin.text.h.U0(r0, "jar:file:", null, 2, null), '!', null, 2, null);
        String r1 = kotlin.text.h.U0(r0, "!/", null, 2, null);
        JarFile r2 = new JarFile(r7, false);
        BufferedReader r8 = new BufferedReader(new InputStreamReader(r2.getInputStream(new ZipEntry(r1)), "UTF-8"));     // Catch: Throwable -> L17
        List<String> r3 = a.f(r8);     // Catch: Throwable -> L12
        kotlin.io.b.a(r8, null);     // Catch: Throwable -> L17
        r2.close();     // Catch: Throwable -> L10
        return r3;
    L10:
        th = move-exception;
        throw th;
    L12:
        th = move-exception;
        throw th;     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        kotlin.io.b.a(r8, th);     // Catch: Throwable -> L17
        throw th;     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        throw th;     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        r2.close();     // Catch: Throwable -> L22
        throw th;
    L22:
        th = move-exception;
        kotlin.e.a(th, th);
        throw th;
    L25:
        BufferedReader r4 = new BufferedReader(new InputStreamReader(r6.openStream()));
        List<String> r9 = a.f(r4);     // Catch: Throwable -> L29
        kotlin.io.b.a(r4, null);
        return r9;
    L29:
        th = move-exception;
        throw th;     // Catch: Throwable -> L31
    L31:
        th = move-exception;
        kotlin.io.b.a(r4, th);
        throw th;
    }

    private final List<String> f(BufferedReader r8) {
        LinkedHashSet r0 = new LinkedHashSet();
    L3:
        String r1 = r8.readLine();
        if (r1 == null) goto L6;
        String r2 = kotlin.text.h.f1(kotlin.text.h.a1(r1, "#", null, 2, null)).toString();
        boolean r3 = false;
        int r4 = 0;
    L9:
        if (r4 >= r2.length()) goto L20;
        char r5 = r2.charAt(r4);
        if (r5 != '.') goto L13;
    L16:
        boolean r6 = true;
    L17:
        if (r6 == false) goto L18;
        r4 = r4 + 1;
        goto L9
    L18:
        boolean r7 = false;
    L21:
        if (r7 == false) goto L28;
        if (r2.length() <= 0) goto L25;
        r3 = true;
    L25:
        if (r3 == false) goto L3;
        r0.add(r2);
        goto L3
    L28:
        throw new IllegalArgumentException(("Illegal service provider class name: " + r2).toString());
    L13:
        if (Character.isJavaIdentifierPart(r5) == true) goto L16;
        r6 = false;
        goto L17
    L20:
        r7 = true;
        goto L21
    L6:
        return kotlin.collections.r.U0(r0);
    }

    @NotNull
    public final List<s> c() {
        if (k.a() == false) goto L5;
        ArrayList r1 = new ArrayList(2);     // Catch: Throwable -> L20
        s r3 = null;
        s r2 = (s) s.class.cast(Class.forName("kotlinx.coroutines.android.a", true, s.class.getClassLoader()).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));     // Catch: ClassNotFoundException -> L10 Throwable -> L20
    L11:
        if (r2 == null) goto L26;
        r1.add(r2);     // Catch: Throwable -> L20
    L26:
        r3 = (s) s.class.cast(Class.forName("kotlinx.coroutines.test.internal.TestMainDispatcherFactory", true, s.class.getClassLoader()).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));     // Catch: ClassNotFoundException -> L16 Throwable -> L20
    L17:
        if (r3 == null) goto L28;
        r1.add(r3);     // Catch: Throwable -> L20
        return r1;
    L28:
        return r1;
    L10:
        r2 = null;
    L21:
        return b(s.class, s.class.getClassLoader());
    L5:
        return b(s.class, s.class.getClassLoader());
    }

    @NotNull
    public final <S> List<S> d(@NotNull Class<S> r5, @NotNull ClassLoader r6) {
        ArrayList r0 = Collections.list(r6.getResources("META-INF/services/" + r5.getName()));
        Intrinsics.checkNotNullExpressionValue(r0, "list(this)");
        ArrayList r1 = new ArrayList();
        Iterator r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L6;
        kotlin.collections.r.A(r1, a.e((URL) r2.next()));
        goto L4
    L6:
        Set r3 = kotlin.collections.r.Z0(r1);
        if ((!r3.isEmpty()) == false) goto L14;
        ArrayList r4 = new ArrayList(kotlin.collections.r.w(r3, 10));
        Iterator r7 = r3.iterator();
    L10:
        if (r7.hasNext() == false) goto L12;
        r4.add(a.a((String) r7.next(), r6, r5));
        goto L10
    L12:
        return r4;
    L14:
        throw new IllegalArgumentException("No providers were loaded with FastServiceLoader".toString());
    }
}
