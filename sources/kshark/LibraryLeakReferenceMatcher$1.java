package kshark;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final class LibraryLeakReferenceMatcher$1 extends Lambda implements Function1<i, Boolean> {
    public static final LibraryLeakReferenceMatcher$1 INSTANCE = null;

    static {
        INSTANCE = new LibraryLeakReferenceMatcher$1();
    }

    LibraryLeakReferenceMatcher$1() {
        super(1);
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Boolean invoke2(@NotNull i r2) {
        Intrinsics.checkNotNullParameter(r2, "it");
        return Boolean.TRUE;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(i r1) {
        return invoke2(r1);
    }
}
