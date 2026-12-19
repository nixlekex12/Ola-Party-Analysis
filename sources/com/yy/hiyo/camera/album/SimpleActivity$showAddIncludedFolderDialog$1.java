package com.yy.hiyo.camera.album;

import com.yy.hiyo.camera.album.extensions.ContextKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class SimpleActivity$showAddIncludedFolderDialog$1 extends Lambda implements Function1<String, Unit> {
    final /* synthetic */ Function0<Unit> $callback;
    final /* synthetic */ SimpleActivity this$0;

    SimpleActivity$showAddIncludedFolderDialog$1(SimpleActivity r1, Function0<Unit> r2) {
        this.this$0 = r1;
        this.$callback = r2;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull final String r3) {
        Intrinsics.checkNotNullParameter(r3, "it");
        ContextKt.m(this.this$0).H0(r3);
        ContextKt.m(this.this$0).J(r3);
        this.$callback.invoke();
        final SimpleActivity r1 = this.this$0;
        com.yy.hiyo.camera.base.ablum.helpers.b.b(new AnonymousClass1(r1, r3));
    }
}
