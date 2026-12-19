package com.yy.im.chatim.adapter;

import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
final class AbsMsgAdapter$sendIMMsg$2 extends Lambda implements Function0<Unit> {
    final /* synthetic */ com.yy.hiyo.im.base.data.d $msg;
    final /* synthetic */ AbsMsgAdapter this$0;

    AbsMsgAdapter$sendIMMsg$2(AbsMsgAdapter r1, com.yy.hiyo.im.base.data.d r2) {
        this.this$0 = r1;
        this.$msg = r2;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        Iterator<com.yy.hiyo.im.base.e> r0 = this.this$0.f().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().f4(this.$msg);
        goto L4
    }
}
