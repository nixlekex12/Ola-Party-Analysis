package com.yy.hiyo.camera.album.extensions;

import android.widget.EditText;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
final class AlertDialogKt$showKeyboard$1$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ EditText $this_apply;

    AlertDialogKt$showKeyboard$1$1(EditText r1) {
        this.$this_apply = r1;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        EditText r0 = this.$this_apply;
        r0.setSelection(r0.getText().toString().length());
    }
}
