package kotlin.internal;

import java.lang.reflect.Method;
import kotlin.collections.j;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public class a {

    /* JADX INFO: renamed from: kotlin.internal.a$a, reason: collision with other inner class name */
    @SourceDebugExtension
    private static final class C2790a {

        @NotNull
        public static final C2790a a = null;

        @JvmField
        @Nullable
        public static final Method b = null;

        @JvmField
        @Nullable
        public static final Method c = null;

        static {
            a = new C2790a();
            Method[] r1 = Throwable.class.getMethods();
            Intrinsics.checkNotNullExpressionValue(r1, "throwableMethods");
            int r2 = r1.length;
            int r3 = 0;
            int r4 = 0;
        L3:
            Method r5 = null;
            if (r4 >= r2) goto L14;
            Method r6 = r1[r4];
            if (Intrinsics.c(r6.getName(), "addSuppressed") == false) goto L10;
            Class<?>[] r7 = r6.getParameterTypes();
            Intrinsics.checkNotNullExpressionValue(r7, "it.parameterTypes");
            if (Intrinsics.c(j.Z(r7), Throwable.class) == false) goto L10;
            boolean r8 = true;
        L11:
            if (r8 == true) goto L15;
            r4 = r4 + 1;
        L15:
            b = r6;
            int r0 = r1.length;
        L16:
            if (r3 >= r0) goto L21;
            Method r9 = r1[r3];
            if (Intrinsics.c(r9.getName(), "getSuppressed") == true) goto L19;
            r3 = r3 + 1;
            goto L16
        L19:
            r5 = r9;
        L21:
            c = r5;
            return;
        L10:
            r8 = false;
            goto L11
        L14:
            r6 = null;
            goto L15
        }

        private C2790a() {
        }
    }

    public a() {
    }

    public void a(@NotNull Throwable r4, @NotNull Throwable r5) {
        Intrinsics.checkNotNullParameter(r4, "cause");
        Intrinsics.checkNotNullParameter(r5, "exception");
        Method r0 = C2790a.b;
        if (r0 == null) goto L6;
        r0.invoke(r4, new Object[]{r5});
        return;
    }

    @NotNull
    public Random b() {
        return new kotlin.random.b();
    }
}
