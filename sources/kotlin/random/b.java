package kotlin.random;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class b extends kotlin.random.a {

    @NotNull
    private final a a;

    public static final class a extends ThreadLocal<java.util.Random> {
        a() {
        }

        @NotNull
        protected java.util.Random a() {
            return new java.util.Random();
        }

        @Override // java.lang.ThreadLocal
        public /* bridge */ /* synthetic */ java.util.Random initialValue() {
            return a();
        }
    }

    public b() {
        this.a = new a();
    }

    @Override // kotlin.random.a
    @NotNull
    public java.util.Random getImpl() {
        java.util.Random r0 = this.a.get();
        Intrinsics.checkNotNullExpressionValue(r0, "implStorage.get()");
        return r0;
    }
}
