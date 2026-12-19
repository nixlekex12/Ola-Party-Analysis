package com.yy.appbase.db.test.objectbox;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DebugMetadata(c = "com.yy.appbase.db.test.objectbox.ReadWriteTest", f = "ObjectBoxReadWriteTest.kt", l = {69, 75, 78, 82, 84, 88, 90, 93}, m = "startTest")
final class ReadWriteTest$startTest$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ReadWriteTest this$0;

    ReadWriteTest$startTest$1(ReadWriteTest r1, kotlin.coroutines.c<? super ReadWriteTest$startTest$1> r2) {
        this.this$0 = r1;
        super(r2);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r2) {
        this.result = r2;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.t(this);
    }
}
