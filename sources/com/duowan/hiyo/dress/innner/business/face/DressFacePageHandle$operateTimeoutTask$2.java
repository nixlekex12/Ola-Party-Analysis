package com.duowan.hiyo.dress.innner.business.face;

import com.yy.base.logger.m;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
final class DressFacePageHandle$operateTimeoutTask$2 extends Lambda implements Function0<Runnable> {
    final /* synthetic */ DressFacePageHandle this$0;

    DressFacePageHandle$operateTimeoutTask$2(DressFacePageHandle r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(DressFacePageHandle r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(DressFacePageHandle r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (DressFacePageHandle.j(r3) == null) goto L6;
        m.d("FTDressDressFacePageHandle", "operateTimeoutTask operating: " + DressFacePageHandle.j(r3), new Object[0]);
        DressFacePageHandle.m(r3, null);
        return;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Runnable invoke() {
        return invoke2();
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Runnable invoke2() {
        final DressFacePageHandle r0 = this.this$0;
        return new e(r0);
    }
}
