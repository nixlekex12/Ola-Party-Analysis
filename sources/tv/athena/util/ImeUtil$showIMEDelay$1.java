package tv.athena.util;

import android.app.Activity;
import android.view.View;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.g0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
final class ImeUtil$showIMEDelay$1 extends Lambda implements Function1<g0, Unit> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ View $view;

    ImeUtil$showIMEDelay$1(Activity r1, View r2) {
        this.$activity = r1;
        this.$view = r2;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(g0 r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull g0 r2) {
        Intrinsics.g(r2, "it");
        d.a(this.$activity, this.$view);
    }
}
