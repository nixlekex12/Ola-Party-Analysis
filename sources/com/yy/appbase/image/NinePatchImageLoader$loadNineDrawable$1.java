package com.yy.appbase.image;

import android.content.Context;
import android.graphics.drawable.Drawable;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
final class NinePatchImageLoader$loadNineDrawable$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ File $file;
    final /* synthetic */ m.a $listener;
    final /* synthetic */ String $path;

    NinePatchImageLoader$loadNineDrawable$1(Context r1, String r2, m.a r3, File r4) {
        this.$context = r1;
        this.$path = r2;
        this.$listener = r3;
        this.$file = r4;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        m r0 = m.a;
        final Drawable r1 = r0.f(this.$context, this.$path);
        if (r1 == null) goto L5;
        final m.a r4 = this.$listener;
        r0.c(true, new AnonymousClass1(r4, r1));
        return;
    L5:
        final File r3 = this.$file;
        r0.c(false, new AnonymousClass2(r3));
    }
}
