package tv.athena.util.kotlin;

import android.content.Intent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class ActivityUtilsKt$restart$1 extends Lambda implements Function1<Intent, Unit> {
    public static final ActivityUtilsKt$restart$1 INSTANCE = null;

    static {
        INSTANCE = new ActivityUtilsKt$restart$1();
    }

    public ActivityUtilsKt$restart$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Intent r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull Intent r2) {
        Intrinsics.g(r2, "$receiver");
    }
}
