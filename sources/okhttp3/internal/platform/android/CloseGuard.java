package okhttp3.internal.platform.android;

import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class CloseGuard {

    @NotNull
    public static final Companion Companion = null;

    @Nullable
    private final Method getMethod;

    @Nullable
    private final Method openMethod;

    @Nullable
    private final Method warnIfOpenMethod;

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final CloseGuard get() {
            Method r0 = null;
            Class<?> r1 = Class.forName("dalvik.system.CloseGuard");     // Catch: Exception -> L5
            Method r2 = r1.getMethod("get", new Class[0]);     // Catch: Exception -> L5
            Method r4 = r1.getMethod("open", new Class[]{String.class});     // Catch: Exception -> L5
            Method r3 = r1.getMethod("warnIfOpen", new Class[0]);     // Catch: Exception -> L5
            r0 = r2;
        L7:
            return new CloseGuard(r0, r4, r3);
        L5:
            r3 = null;
            r4 = null;
            goto L7
        }
    }

    static {
        Companion = new Companion(null);
    }

    public CloseGuard(@Nullable Method r1, @Nullable Method r2, @Nullable Method r3) {
        this.getMethod = r1;
        this.openMethod = r2;
        this.warnIfOpenMethod = r3;
    }

    @Nullable
    public final Object createAndOpen(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "closer");
        Method r0 = this.getMethod;
        if (r0 != null) goto L9;
    L7:
        return null;
    L9:
        Object r1 = r0.invoke(null, new Object[0]);     // Catch: Exception -> L8
        Method r3 = this.openMethod;     // Catch: Exception -> L8
        Intrinsics.e(r3);     // Catch: Exception -> L8
        r3.invoke(r1, new Object[]{r6});     // Catch: Exception -> L8
        return r1;
    }

    public final boolean warnIfOpen(@Nullable Object r4) {
        if (r4 == null) goto L10;
        Method r1 = this.warnIfOpenMethod;     // Catch: Exception -> L7
        Intrinsics.e(r1);     // Catch: Exception -> L7
        r1.invoke(r4, new Object[0]);     // Catch: Exception -> L7
        return true;
    L11:
        return false;
    L10:
        return false;
    }
}
