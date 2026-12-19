package kotlin.random;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class PlatformRandom extends kotlin.random.a implements Serializable {

    @NotNull
    private static final a Companion = null;
    private static final long serialVersionUID = 0;

    @NotNull
    private final java.util.Random impl;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public PlatformRandom(@NotNull java.util.Random r2) {
        Intrinsics.checkNotNullParameter(r2, "impl");
        this.impl = r2;
    }

    @Override // kotlin.random.a
    @NotNull
    public java.util.Random getImpl() {
        return this.impl;
    }
}
