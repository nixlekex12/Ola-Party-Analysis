package co.touchlab.stately.collections;

import co.touchlab.stately.isolate.IsoStateKt;
import co.touchlab.stately.isolate.e;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata
public class IsoMutableSet<T> extends IsoMutableCollection<T> implements Set<T>, f {
    public IsoMutableSet(@NotNull e<? extends Set<T>> r2) {
        Intrinsics.checkNotNullParameter(r2, "stateHolder");
        super(r2);
    }

    public IsoMutableSet(@Nullable co.touchlab.stately.isolate.f r2, @NotNull Function0<? extends Set<T>> r3) {
        Intrinsics.checkNotNullParameter(r3, "producer");
        this(IsoStateKt.a(r2, r3));
    }

    public /* synthetic */ IsoMutableSet(co.touchlab.stately.isolate.f r1, Function0 r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = null;
    L6:
        if ((r3 & 2) == 0) goto L8;
        r2 = AnonymousClass1.INSTANCE;
    L8:
        this(r1, r2);
    }
}
