package kotlin.sequences;

import java.util.Iterator;
import kotlin.BuilderInference;
import kotlin.SinceKotlin;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
class l {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @SourceDebugExtension
    public static final class a<T> implements Sequence<T> {
        final /* synthetic */ Function2 a;

        public a(Function2 r1) {
            this.a = r1;
        }

        @Override // kotlin.sequences.Sequence
        @NotNull
        public Iterator<T> iterator() {
            return k.a(this.a);
        }
    }

    public l() {
    }

    @SinceKotlin
    @NotNull
    public static <T> Iterator<T> a(@BuilderInference @NotNull Function2<? super j<? super T>, ? super kotlin.coroutines.c<? super Unit>, ? extends Object> r1) {
        Intrinsics.checkNotNullParameter(r1, "block");
        i r0 = new i();
        r0.i(kotlin.coroutines.intrinsics.a.b(r1, r0, r0));
        return r0;
    }

    @SinceKotlin
    @NotNull
    public static <T> Sequence<T> b(@BuilderInference @NotNull Function2<? super j<? super T>, ? super kotlin.coroutines.c<? super Unit>, ? extends Object> r1) {
        Intrinsics.checkNotNullParameter(r1, "block");
        return new a(r1);
    }
}
