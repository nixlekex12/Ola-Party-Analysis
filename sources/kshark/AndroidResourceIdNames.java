package kshark;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class AndroidResourceIdNames {

    @NotNull
    public static final Companion c = null;

    @NotNull
    private final int[] a;

    @NotNull
    private final String[] b;

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        @Nullable
        public final AndroidResourceIdNames a(@NotNull final i r4) {
            Intrinsics.checkNotNullParameter(r4, "graph");
            f r0 = r4.getContext();
            String r1 = AndroidResourceIdNames.class.getName();
            Intrinsics.checkNotNullExpressionValue(r1, "AndroidResourceIdNames::class.java.name");
            return (AndroidResourceIdNames) r0.a(r1, new AndroidResourceIdNames$Companion$readFromHeap$1(r4));
        }
    }

    static {
        c = new Companion(null);
    }

    private AndroidResourceIdNames(int[] r1, String[] r2) {
        this.a = r1;
        this.b = r2;
    }

    public /* synthetic */ AndroidResourceIdNames(int[] r1, String[] r2, DefaultConstructorMarker r3) {
        this(r1, r2);
    }

    @Nullable
    public final String a(int r7) {
        int r8 = kotlin.collections.j.f(this.a, r7, 0, 0, 6, null);
        if (r8 >= 0) goto L7;
        return null;
    L7:
        return this.b[r8];
    }
}
