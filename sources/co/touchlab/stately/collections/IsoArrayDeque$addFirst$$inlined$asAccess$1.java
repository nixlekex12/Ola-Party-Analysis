package co.touchlab.stately.collections;

import java.util.Collection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.i;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata
public final class IsoArrayDeque$addFirst$$inlined$asAccess$1 extends Lambda implements Function1<Collection<Object>, Unit> {
    final /* synthetic */ Object $element$inlined;

    public IsoArrayDeque$addFirst$$inlined$asAccess$1(Object r1) {
        this.$element$inlined = r1;
        super(1);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, kotlin.Unit] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Collection<Object> r1) {
        return invoke2(r1);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Unit invoke2(@NotNull Collection<Object> r2) {
        Intrinsics.checkNotNullParameter(r2, "it");
        ((i) r2).addFirst(this.$element$inlined);
        return Unit.a;
    }
}
