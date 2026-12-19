package com.yy.hiyo.teamup.list.viewholder;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
final class GangupHallGroupVH$2 extends Lambda implements Function0<Boolean> {
    final /* synthetic */ j this$0;

    GangupHallGroupVH$2(j r1) {
        this.this$0 = r1;
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final Boolean invoke() {
        boolean r1 = true;
        if (j.w(this.this$0).s().size() == 1) goto L7;
        r1 = false;
    L7:
        return Boolean.valueOf(r1);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Boolean invoke() {
        return invoke();
    }
}
