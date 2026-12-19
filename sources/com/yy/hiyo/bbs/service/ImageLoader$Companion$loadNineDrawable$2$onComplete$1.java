package com.yy.hiyo.bbs.service;

import android.content.Context;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes6.dex */
final class ImageLoader$Companion$loadNineDrawable$2$onComplete$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ l.b $listener;
    final /* synthetic */ String $path;
    final /* synthetic */ String $url;

    ImageLoader$Companion$loadNineDrawable$2$onComplete$1(String r1, Context r2, l.b r3, String r4) {
        this.$path = r1;
        this.$context = r2;
        this.$listener = r3;
        this.$url = r4;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [T, android.graphics.drawable.Drawable] */
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        File r0 = new File(this.$path);
        final Ref$ObjectRef r1 = new Ref$ObjectRef();
        if (r0.exists() == false) goto L8;
        l.a r2 = l.a;
        ?? r3 = r2.f(this.$context, this.$path);
        r1.element = r3;
        if (r3 == 0) goto L7;
        final l.b r4 = this.$listener;
        r2.c(true, new AnonymousClass1(r4, r1));
        return;
    L7:
        final l.b r5 = this.$listener;
        final String r6 = this.$url;
        final String r7 = this.$path;
        Function0<Unit> r8 = new AnonymousClass2(r5, r6, r7);
    L9:
        r2.c(true, r8);
        return;
    L8:
        r2 = l.a;
        final l.b r9 = this.$listener;
        final String r10 = this.$url;
        final String r11 = this.$path;
        r8 = new AnonymousClass3(r9, r10, r11);
        goto L9
    }
}
