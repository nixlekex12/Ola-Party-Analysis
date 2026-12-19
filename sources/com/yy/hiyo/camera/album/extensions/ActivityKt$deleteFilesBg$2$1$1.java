package com.yy.hiyo.camera.album.extensions;

import com.yy.hiyo.camera.album.activities.BaseSimpleActivity;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes6.dex */
final class ActivityKt$deleteFilesBg$2$1$1 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ Function1<Boolean, Unit> $callback;
    final /* synthetic */ ArrayList<com.yy.hiyo.camera.album.models.b> $files;
    final /* synthetic */ int $index;
    final /* synthetic */ BaseSimpleActivity $this_deleteFilesBg;
    final /* synthetic */ Ref$BooleanRef $wasSuccess;

    /* JADX WARN: Multi-variable type inference failed */
    ActivityKt$deleteFilesBg$2$1$1(Ref$BooleanRef r1, int r2, ArrayList<com.yy.hiyo.camera.album.models.b> r3, BaseSimpleActivity r4, Function1<? super Boolean, Unit> r5) {
        this.$wasSuccess = r1;
        this.$index = r2;
        this.$files = r3;
        this.$this_deleteFilesBg = r4;
        this.$callback = r5;
        super(1);
    }

    public static /* synthetic */ void a(Function1 r0, Ref$BooleanRef r1) {
        invoke$lambda$0(r0, r1);
    }

    private static final void invoke$lambda$0(Function1 r1, Ref$BooleanRef r2) {
        Intrinsics.checkNotNullParameter(r2, "$wasSuccess");
        if (r1 == null) goto L6;
        r1.invoke(Boolean.valueOf(r2.element));
        return;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean r1) {
        invoke(r1.booleanValue());
        return Unit.a;
    }

    public final void invoke(boolean r4) {
        if (r4 == false) goto L6;
        this.$wasSuccess.element = true;
    L6:
        if (this.$index != (this.$files.size() - 1)) goto L9;
        BaseSimpleActivity r5 = this.$this_deleteFilesBg;
        final Function1<Boolean, Unit> r0 = this.$callback;
        final Ref$BooleanRef r1 = this.$wasSuccess;
        r5.runOnUiThread(new g(r0, r1));
        return;
    }
}
