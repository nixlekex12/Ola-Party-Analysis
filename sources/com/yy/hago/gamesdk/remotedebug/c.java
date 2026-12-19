package com.yy.hago.gamesdk.remotedebug;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata
final class c implements Runnable {
    private final /* synthetic */ Function0 a;

    c(Function0 r1) {
        this.a = r1;
    }

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        Intrinsics.d(this.a.invoke(), "invoke(...)");
    }
}
