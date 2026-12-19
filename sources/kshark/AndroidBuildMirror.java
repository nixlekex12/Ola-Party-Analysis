package kshark;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class AndroidBuildMirror {

    @NotNull
    public static final Companion c = null;

    @NotNull
    private final String a;
    private final int b;

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final AndroidBuildMirror a(@NotNull final i r4) {
            Intrinsics.checkNotNullParameter(r4, "graph");
            f r0 = r4.getContext();
            String r1 = AndroidBuildMirror.class.getName();
            Intrinsics.checkNotNullExpressionValue(r1, "AndroidBuildMirror::class.java.name");
            return (AndroidBuildMirror) r0.a(r1, new AndroidBuildMirror$Companion$fromHeapGraph$1(r4));
        }
    }

    static {
        c = new Companion(null);
    }

    public AndroidBuildMirror(@NotNull String r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "manufacturer");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }
}
