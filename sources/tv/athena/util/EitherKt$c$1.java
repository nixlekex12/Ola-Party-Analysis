package tv.athena.util;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
final class EitherKt$c$1 extends Lambda implements Function1<Object, Object> {
    final /* synthetic */ Function1 $f;
    final /* synthetic */ Function1 $this_c;

    EitherKt$c$1(Function1 r1, Function1 r2) {
        this.$this_c = r1;
        this.$f = r2;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object r3) {
        return this.$f.invoke(this.$this_c.invoke(r3));
    }
}
