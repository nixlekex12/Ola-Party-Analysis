package kotlin.internal.jdk8;

import kotlin.jvm.JvmField;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class a extends kotlin.internal.jdk7.a {

    /* JADX INFO: renamed from: kotlin.internal.jdk8.a$a, reason: collision with other inner class name */
    @SourceDebugExtension
    private static final class C2792a {

        @NotNull
        public static final C2792a a = null;

        @JvmField
        @Nullable
        public static final Integer b = null;

        static {
            a = new C2792a();
            Integer r0 = null;
            Object r1 = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);     // Catch: Throwable -> L7
            if ((r1 instanceof Integer) == false) goto L8;
            Integer r2 = (Integer) r1;     // Catch: Throwable -> L7
        L9:
            if (r2 != null) goto L11;
        L16:
            b = r0;
            return;
        L11:
            if (r2.intValue() <= 0) goto L13;
            boolean r3 = true;
        L14:
            if (r3 == false) goto L16;
            r0 = r2;
            goto L16
        L13:
            r3 = false;
        L8:
            r2 = null;
            goto L9
        }

        private C2792a() {
        }
    }

    public a() {
    }

    private final boolean c(int r2) {
        Integer r0 = C2792a.b;
        if (r0 != null) goto L5;
    L8:
        return true;
    L5:
        if (r0.intValue() >= r2) goto L8;
        return false;
    }

    @Override // kotlin.internal.a
    @NotNull
    public Random b() {
        if (c(34) == false) goto L6;
        return new kotlin.random.jdk8.a();
    L6:
        return super.b();
    }
}
