package kotlin.coroutines.jvm.internal;

import java.lang.reflect.Method;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
final class f {

    @NotNull
    public static final f a = null;

    @NotNull
    private static final a b = null;

    @Nullable
    private static a c;

    private static final class a {

        @JvmField
        @Nullable
        public final Method a;

        @JvmField
        @Nullable
        public final Method b;

        @JvmField
        @Nullable
        public final Method c;

        public a(@Nullable Method r1, @Nullable Method r2, @Nullable Method r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }
    }

    static {
        a = new f();
        b = new a(null, null, null);
    }

    private f() {
    }

    private final a a(BaseContinuationImpl r6) {
        a r2 = new a(Class.class.getDeclaredMethod("getModule", new Class[0]), r6.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", new Class[0]), r6.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", new Class[0]));     // Catch: Exception -> L4
        c = r2;     // Catch: Exception -> L4
        return r2;
    L4:
        a r7 = b;
        c = r7;
        return r7;
    }

    @Nullable
    public final String b(@NotNull BaseContinuationImpl r6) {
        Intrinsics.checkNotNullParameter(r6, "continuation");
        a r0 = c;
        if (r0 != null) goto L6;
        r0 = a(r6);
    L6:
        if (r0 != b) goto L8;
        return null;
    L8:
        Method r1 = r0.a;
        if (r1 == null) goto L11;
        Object r7 = r1.invoke(r6.getClass(), new Object[0]);
    L12:
        if (r7 != null) goto L14;
        return null;
    L14:
        Method r2 = r0.b;
        if (r2 == null) goto L17;
        Object r8 = r2.invoke(r7, new Object[0]);
    L18:
        if (r8 != null) goto L20;
        return null;
    L20:
        Method r3 = r0.c;
        if (r3 == null) goto L23;
        Object r9 = r3.invoke(r8, new Object[0]);
    L25:
        if ((r9 instanceof String) == true) goto L27;
        return null;
    L27:
        return (String) r9;
    L23:
        r9 = null;
        goto L25
    L17:
        r8 = null;
        goto L18
    L11:
        r7 = null;
        goto L12
    }
}
