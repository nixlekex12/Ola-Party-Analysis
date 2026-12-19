package kotlinx.coroutines.flow;

import kotlin.BuilderInference;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
final /* synthetic */ class q {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @SourceDebugExtension
    public static final class a<T> implements d<T> {
        final /* synthetic */ Object a;

        public a(Object r1) {
            this.a = r1;
        }

        @Override // kotlinx.coroutines.flow.d
        @Nullable
        public Object a(@NotNull e<? super T> r2, @NotNull kotlin.coroutines.c<? super Unit> r3) {
            Object r4 = r2.emit((Object) this.a, r3);
            if (r4 != kotlin.coroutines.intrinsics.a.d()) goto L6;
            return r4;
        L6:
            return Unit.a;
        }
    }

    @NotNull
    public static final <T> d<T> a(@BuilderInference @NotNull Function2<? super e<? super T>, ? super kotlin.coroutines.c<? super Unit>, ? extends Object> r1) {
        return new j1(r1);
    }

    @NotNull
    public static final <T> d<T> b(T r1) {
        return new a(r1);
    }
}
