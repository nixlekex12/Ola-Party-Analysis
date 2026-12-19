package com.hiyo.kmm.feedback;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class a implements g {
    public a() {
    }

    @Override // com.hiyo.kmm.feedback.g
    public void a(long r1, @NotNull Function0<Unit> r3) {
        Intrinsics.checkNotNullParameter(r3, "task");
        r3.invoke();
    }
}
