package kotlin.internal;

import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class b {

    @JvmField
    @NotNull
    public static final a a = null;

    static {
        Object r5 = kotlin.internal.jdk8.a.class.newInstance();     // Catch: ClassNotFoundException -> L15
        Intrinsics.checkNotNullExpressionValue(r5, "forName(\"kotlin.internal…entations\").newInstance()");     // Catch: ClassNotFoundException -> L15
        if (r5 == null) goto L9;
        a r6 = (a) r5;     // Catch: ClassCastException -> L6 ClassNotFoundException -> L15
    L52:
        a = r6;
        return;
    L9:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.internal.PlatformImplementations");     // Catch: ClassCastException -> L6 ClassNotFoundException -> L15
    L6:
        e = move-exception;
        ClassLoader r7 = r5.getClass().getClassLoader();     // Catch: ClassNotFoundException -> L15
        ClassLoader r8 = a.class.getClassLoader();     // Catch: ClassNotFoundException -> L15
        if (Intrinsics.c(r7, r8) == false) goto L13;
        throw e;     // Catch: ClassNotFoundException -> L15
    L13:
        throw new ClassNotFoundException("Instance class was loaded from a different classloader: " + r7 + ", base type classloader: " + r8, e);     // Catch: ClassNotFoundException -> L15
    L27:
        Object r9 = kotlin.internal.jdk7.a.class.newInstance();     // Catch: ClassNotFoundException -> L39
        Intrinsics.checkNotNullExpressionValue(r9, "forName(\"kotlin.internal…entations\").newInstance()");     // Catch: ClassNotFoundException -> L39
        if (r9 == null) goto L33;
        r6 = (a) r9;     // Catch: ClassCastException -> L30 ClassNotFoundException -> L39
        goto L52
    L33:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.internal.PlatformImplementations");     // Catch: ClassCastException -> L30 ClassNotFoundException -> L39
    L30:
        e = move-exception;
        ClassLoader r10 = r9.getClass().getClassLoader();     // Catch: ClassNotFoundException -> L39
        ClassLoader r11 = a.class.getClassLoader();     // Catch: ClassNotFoundException -> L39
        if (Intrinsics.c(r10, r11) == false) goto L37;
        throw e;     // Catch: ClassNotFoundException -> L39
    L37:
        throw new ClassNotFoundException("Instance class was loaded from a different classloader: " + r10 + ", base type classloader: " + r11, e);     // Catch: ClassNotFoundException -> L39
    L39:
        Object r12 = Class.forName("kotlin.internal.JRE7PlatformImplementations").newInstance();     // Catch: ClassNotFoundException -> L51
        Intrinsics.checkNotNullExpressionValue(r12, "forName(\"kotlin.internal…entations\").newInstance()");     // Catch: ClassNotFoundException -> L51
        if (r12 == null) goto L45;
        r6 = (a) r12;     // Catch: ClassCastException -> L42 ClassNotFoundException -> L51
        goto L52
    L45:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.internal.PlatformImplementations");     // Catch: ClassCastException -> L42 ClassNotFoundException -> L51
    L42:
        e = move-exception;
        ClassLoader r4 = r12.getClass().getClassLoader();     // Catch: ClassNotFoundException -> L51
        ClassLoader r2 = a.class.getClassLoader();     // Catch: ClassNotFoundException -> L51
        if (Intrinsics.c(r4, r2) == false) goto L49;
        throw e;     // Catch: ClassNotFoundException -> L51
    L49:
        throw new ClassNotFoundException("Instance class was loaded from a different classloader: " + r4 + ", base type classloader: " + r2, e);     // Catch: ClassNotFoundException -> L51
    L51:
        r6 = new a();
    L15:
        Object r13 = Class.forName("kotlin.internal.JRE8PlatformImplementations").newInstance();     // Catch: ClassNotFoundException -> L27
        Intrinsics.checkNotNullExpressionValue(r13, "forName(\"kotlin.internal…entations\").newInstance()");     // Catch: ClassNotFoundException -> L27
        if (r13 == null) goto L21;
        r6 = (a) r13;     // Catch: ClassCastException -> L18 ClassNotFoundException -> L27
        goto L52
    L21:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.internal.PlatformImplementations");     // Catch: ClassCastException -> L18 ClassNotFoundException -> L27
    L18:
        e = move-exception;
        ClassLoader r14 = r13.getClass().getClassLoader();     // Catch: ClassNotFoundException -> L27
        ClassLoader r15 = a.class.getClassLoader();     // Catch: ClassNotFoundException -> L27
        if (Intrinsics.c(r14, r15) == false) goto L25;
        throw e;     // Catch: ClassNotFoundException -> L27
    L25:
        throw new ClassNotFoundException("Instance class was loaded from a different classloader: " + r14 + ", base type classloader: " + r15, e);     // Catch: ClassNotFoundException -> L27
    }
}
