package com.yy.hiyo.bbs.service;

import android.content.Context;
import android.graphics.drawable.Drawable;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
final class ImageLoader$Companion$loadNineDrawable$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ File $file;
    final /* synthetic */ l.b $listener;
    final /* synthetic */ String $path;

    ImageLoader$Companion$loadNineDrawable$1(Context r1, String r2, l.b r3, File r4) {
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
        l.a r0 = l.a;
        final Drawable r1 = r0.f(this.$context, this.$path);
        if (r1 == null) goto L5;
        final l.b r4 = this.$listener;
        r0.c(true, new AnonymousClass1(r4, r1));
        return;
    L5:
        final File r3 = this.$file;
        r0.c(false, new AnonymousClass2(r3));
    }
}
