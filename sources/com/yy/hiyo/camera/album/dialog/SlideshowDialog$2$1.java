package com.yy.hiyo.camera.album.dialog;

import android.view.View;
import android.widget.Button;
import com.yy.hiyo.camera.album.extensions.ActivityKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
final class SlideshowDialog$2$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ androidx.appcompat.app.b $this_apply;
    final /* synthetic */ SlideshowDialog this$0;

    SlideshowDialog$2$1(SlideshowDialog r1, androidx.appcompat.app.b r2) {
        this.this$0 = r1;
        this.$this_apply = r2;
        super(0);
    }

    public static /* synthetic */ void a(SlideshowDialog r0, androidx.appcompat.app.b r1, View r2) {
        invoke$lambda$0(r0, r1, r2);
    }

    private static final void invoke$lambda$0(SlideshowDialog r0, androidx.appcompat.app.b r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$this_apply");
        SlideshowDialog.k(r0);
        r0.o().invoke();
        r1.dismiss();
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ActivityKt.E(this.this$0.l(), this.this$0.p());
        Button r0 = this.$this_apply.a(-1);
        final SlideshowDialog r1 = this.this$0;
        final androidx.appcompat.app.b r2 = this.$this_apply;
        r0.setOnClickListener(new g0(r1, r2));
    }
}
