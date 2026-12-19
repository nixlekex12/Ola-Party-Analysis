package com.yy.hiyo.channel.plugins.cp.room.panel;

import android.os.SystemClock;
import com.yy.base.taskexecutor.i;
import com.yy.base.taskexecutor.u;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes7.dex */
final class CpPanelView$stayCpSeatTimeRunnable$2 extends Lambda implements Function0<i> {
    final /* synthetic */ CpPanelView this$0;

    CpPanelView$stayCpSeatTimeRunnable$2(CpPanelView r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(CpPanelView r0) {
        invoke$lambda$1(r0);
    }

    private static final void invoke$lambda$1(CpPanelView r6) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        com.yy.hiyo.cp.base.bean.a r0 = CpPanelView.v3(r6);
        if (r0 == null) goto L6;
        long r1 = r0.b() + ((SystemClock.elapsedRealtime() - CpPanelView.w3(r6)) / ((long) 1000));
        CpPanelView.u3(r6).d.setText(CpPanelView.t3(r6, r1));
        return;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final i invoke() {
        final CpPanelView r0 = this.this$0;
        return u.j(new c(r0), 990, true);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ i invoke() {
        return invoke();
    }
}
