package kotlin.text;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes10.dex */
final class StringsKt___StringsKt$windowedSequence$2 extends Lambda implements Function1<Integer, Object> {
    final /* synthetic */ int $size;
    final /* synthetic */ CharSequence $this_windowedSequence;
    final /* synthetic */ Function1<CharSequence, Object> $transform;

    /* JADX WARN: Multi-variable type inference failed */
    StringsKt___StringsKt$windowedSequence$2(int r1, CharSequence r2, Function1<? super CharSequence, Object> r3) {
        this.$size = r1;
        this.$this_windowedSequence = r2;
        this.$transform = r3;
        super(1);
    }

    public final Object invoke(int r4) {
        int r0 = this.$size + r4;
        if (r0 >= 0) goto L5;
    L6:
        r0 = this.$this_windowedSequence.length();
    L8:
        return this.$transform.invoke(this.$this_windowedSequence.subSequence(r4, r0));
    L5:
        if (r0 <= this.$this_windowedSequence.length()) goto L8;
        goto L6
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Integer r1) {
        return invoke(r1.intValue());
    }
}
