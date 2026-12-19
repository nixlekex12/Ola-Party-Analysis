package com.yy.hiyo.channel.component.act.scrollact;

import com.yy.base.taskexecutor.u;
import com.yy.hiyo.wallet.base.action.ActivityActionList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
final class ScrollActPresenter$onResponse$1$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ ActivityActionList $data;
    final /* synthetic */ ScrollActPresenter this$0;

    static final class a implements Runnable {
        final /* synthetic */ ScrollActPresenter a;
        final /* synthetic */ ActivityActionList b;

        a(ScrollActPresenter r1, ActivityActionList r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ScrollActPresenter.sf(this.a, this.b);
        }
    }

    ScrollActPresenter$onResponse$1$1(ScrollActPresenter r1, ActivityActionList r2) {
        this.this$0 = r1;
        this.$data = r2;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        a r0 = new a(this.this$0, this.$data);
        if (com.yy.base.g.e != 1) goto L5;
        long r1 = 3000;
    L6:
        u.X(r0, r1);
        return;
    L5:
        r1 = 1000;
        goto L6
    }
}
