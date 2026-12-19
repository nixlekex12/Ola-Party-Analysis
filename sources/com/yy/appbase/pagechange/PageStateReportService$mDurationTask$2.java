package com.yy.appbase.pagechange;

import com.yy.appbase.cevent.CEventReportService;
import com.yy.base.taskexecutor.u;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
final class PageStateReportService$mDurationTask$2 extends Lambda implements Function0<Runnable> {
    public static final PageStateReportService$mDurationTask$2 INSTANCE = null;

    static {
        INSTANCE = new PageStateReportService$mDurationTask$2();
    }

    PageStateReportService$mDurationTask$2() {
        super(0);
    }

    public static /* synthetic */ void a() {
        invoke$lambda$1();
    }

    private static final void invoke$lambda$1() {
        PageStateReportService r0 = PageStateReportService.a;
        com.yy.appbase.cevent.a r1 = PageStateReportService.a(r0, PageStateReportService.c(), PageStateReportService.e());
        if (r1 == null) goto L5;
        CEventReportService.a.j(r1);
    L5:
        CopyOnWriteArrayList r2 = PageStateReportService.b();
        int r3 = 0;
        if (r2 != null) goto L8;
    L11:
        boolean r4 = true;
    L12:
        if (r4 == false) goto L14;
    L16:
        PageStateReportService.f(r3);
        return;
    L14:
        if (PageStateReportService.e() == 0) goto L16;
        Integer r5 = (Integer) PageStateReportService.b().remove(0);
        int r6 = r5.intValue() - PageStateReportService.e();
        u.X(PageStateReportService.d(r0), ((long) r6) * 1000);
        Intrinsics.checkNotNullExpressionValue(r5, "{\n                val du…   duration\n            }");
        r3 = r5.intValue();
        goto L16
    L8:
        if (r2.isEmpty() == true) goto L11;
        r4 = false;
        goto L12
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Runnable invoke() {
        return invoke2();
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Runnable invoke2() {
        return new a();
    }
}
