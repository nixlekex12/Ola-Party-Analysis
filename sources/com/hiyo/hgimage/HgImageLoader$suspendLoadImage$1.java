package com.hiyo.hgimage;

import kotlin.Result;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "com.hiyo.hgimage.HgImageLoader", f = "IHgImageLoader.kt", l = {245}, m = "suspendLoadImage-gIAlu-s")
final class HgImageLoader$suspendLoadImage$1<T> extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HgImageLoader this$0;

    HgImageLoader$suspendLoadImage$1(HgImageLoader r1, kotlin.coroutines.c<? super HgImageLoader$suspendLoadImage$1> r2) {
        this.this$0 = r1;
        super(r2);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r2) {
        this.result = r2;
        this.label |= Integer.MIN_VALUE;
        Object r3 = this.this$0.p(null, this);
        if (r3 != kotlin.coroutines.intrinsics.a.d()) goto L6;
        return r3;
    L6:
        return Result.m825boximpl(r3);
    }
}
