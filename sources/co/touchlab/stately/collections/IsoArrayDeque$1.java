package co.touchlab.stately.collections;

import kotlin.Metadata;
import kotlin.collections.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata
final class IsoArrayDeque$1 extends Lambda implements Function0<i<Object>> {
    public static final IsoArrayDeque$1 INSTANCE = null;

    static {
        INSTANCE = new IsoArrayDeque$1();
    }

    IsoArrayDeque$1() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ i<Object> invoke() {
        return invoke2();
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final i<Object> invoke2() {
        return new i();
    }
}
