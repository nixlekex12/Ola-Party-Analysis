package com.yy.hiyo.camera.album.extensions;

import com.yy.hiyo.camera.album.activities.BaseSimpleActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
final class ActivityKt$renameFile$2 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function1<Boolean, Unit> $callback;
    final /* synthetic */ String $newPath;
    final /* synthetic */ BaseSimpleActivity $this_renameFile;

    /* JADX WARN: Multi-variable type inference failed */
    ActivityKt$renameFile$2(BaseSimpleActivity r1, String r2, Function1<? super Boolean, Unit> r3) {
        this.$this_renameFile = r1;
        this.$newPath = r2;
        this.$callback = r3;
        super(0);
    }

    public static /* synthetic */ void a(Function1 r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(Function1 r1) {
        if (r1 == null) goto L5;
        r1.invoke(Boolean.TRUE);
        return;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        BaseSimpleActivity r0 = this.$this_renameFile;
        final Function1<Boolean, Unit> r1 = this.$callback;
        r0.runOnUiThread(new m(r1));
        Context_storageKt.z(this.$this_renameFile, this.$newPath, null, 2, null);
    }
}
