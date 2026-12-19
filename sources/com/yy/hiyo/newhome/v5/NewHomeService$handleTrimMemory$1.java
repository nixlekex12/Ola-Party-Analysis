package com.yy.hiyo.newhome.v5;

import com.yy.base.taskexecutor.u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
final class NewHomeService$handleTrimMemory$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ NewHomeService this$0;

    NewHomeService$handleTrimMemory$1(NewHomeService r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(NewHomeService r0) {
        invoke$lambda$4(r0);
    }

    private static final void invoke$lambda$4(NewHomeService r9) {
        Intrinsics.checkNotNullParameter(r9, "this$0");
        List<NaviItemV5> r0 = r9.d().getNaviItems();
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L8;
        Object r3 = r2.next();
        if ((true ^ ((NaviItemV5) r3).getSelected()) == false) goto L4;
        r1.add(r3);
        goto L4
    L8:
        ArrayList r4 = new ArrayList();
        Iterator r5 = r1.iterator();
    L10:
        if (r5.hasNext() == false) goto L24;
        NaviItemV5 r6 = (NaviItemV5) r5.next();
        Iterator<T> r7 = r9.d().getNaviModules().iterator();
    L13:
        if (r7.hasNext() == false) goto L20;
        Object r8 = r7.next();
        if (((IHomeTabModule) r8).getTabStatus().getNaviType() != r6.getType()) goto L17;
        boolean r10 = true;
    L18:
        if (r10 == false) goto L13;
    L21:
        IHomeTabModule r11 = (IHomeTabModule) r8;
        if (r11 == null) goto L10;
        r4.add(r11);
        goto L10
    L17:
        r10 = false;
        goto L18
    L20:
        r8 = null;
        goto L21
    L24:
        Iterator r12 = r4.iterator();
    L26:
        if (r12.hasNext() == false) goto L28;
        IHomeTabModule r13 = (IHomeTabModule) r12.next();
        com.yy.base.logger.m.l("HomeV5.NewHomeService", "handleTrimMemory destroy module: " + r13.getTabStatus(), new Object[0]);
        r13.onTrimMemory();
        goto L26
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        com.yy.base.logger.m.l("HomeV5.NewHomeService", "handleTrimMemory", new Object[0]);
        final NewHomeService r0 = this.this$0;
        u.X(new o(r0), 500);
    }
}
