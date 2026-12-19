package com.yy.weight.extensions;

import android.graphics.drawable.Drawable;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes10.dex */
final class NinePatchUtils$getDrawable$1$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ com.yy.base.callback.a<Drawable> $callback;
    final /* synthetic */ File $file;

    NinePatchUtils$getDrawable$1$1(com.yy.base.callback.a<Drawable> r1, File r2) {
        this.$callback = r1;
        this.$file = r2;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        com.yy.base.callback.a<Drawable> r0 = this.$callback;
        if (r0 == null) goto L5;
        r0.onResponse(null);
    L5:
        com.yy.base.logger.m.d("NinePatchUtils", "decode from file fail, " + this.$file.getAbsolutePath(), new Object[0]);
    }
}
