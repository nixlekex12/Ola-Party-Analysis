package com.hiyo.hgimage.api;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "com.hiyo.hgimage.api.ImageData$Builder", f = "ImageData.kt", l = {420}, m = "suspendLoadImage-IoAF18A")
final class ImageData$Builder$suspendLoadImage$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ImageData.Builder<T> this$0;

    ImageData$Builder$suspendLoadImage$1(ImageData.Builder<T> r1, kotlin.coroutines.c<? super ImageData$Builder$suspendLoadImage$1> r2) {
        this.this$0 = r1;
        super(r2);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type kotlin.coroutines.c to com.hiyo.hgimage.api.ImageData$Builder$suspendLoadImage$1 for r1v1 'this'  kotlin.coroutines.c
        	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
        	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
        	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r2) {
        r1.result = r2;
        int r2 = r1.label;
        int r2 = r2 | Integer.MIN_VALUE;
        r1.label = r2;
        com.hiyo.hgimage.api.ImageData.Builder<T> r2 = r1.this$0;
        kotlin.coroutines.c r1 = (kotlin.coroutines.c<? super kotlin.Result<? extends T>>) r1;
        java.lang.Object r2 = r2.G(r1);
        java.lang.Object r0 = kotlin.coroutines.intrinsics.a.d();
        if (r2 != r0) goto L5;
        return r2;
    L5:
        kotlin.Result r2 = kotlin.Result.m825boximpl(r2);
        return r2;
    }
}
