package com.inmobi.media;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends Lambda implements Function0<Unit> {
    public final /* synthetic */ Function0<Unit> a;

    public b(Function0<Unit> r1) {
        this.a = r1;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public Unit invoke() {
        this.a.invoke();
        return Unit.a;
    }
}
