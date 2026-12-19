package com.hiyo.kmm.feedback.internal.bridge;

import com.hiyo.kmm.feedback.j;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tv.athena.klog.api.ILogService;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class e {

    @NotNull
    public static final e a = null;

    static {
        a = new e();
    }

    private e() {
    }

    public final void a(@NotNull Function1<? super List<d>, Unit> r6) {
        Intrinsics.checkNotNullParameter(r6, "callback");
        tv.athena.core.axis.a.C2840a r1 = tv.athena.core.axis.a.a;
        ILogService r2 = (ILogService) r1.a(ILogService.class);
        if (r2 == null) goto L5;
        r2.flushBlocking(5000);
    L5:
        ILogService r0 = (ILogService) r1.a(ILogService.class);
        if (r0 == null) goto L12;
        String r3 = j.a.a().getPackageName();
        Intrinsics.checkNotNullExpressionValue(r3, "FeedbackManager.appContent.packageName");
        File[] r4 = r0.fileLogList(r3);
        if (r4 == null) goto L12;
        List r5 = kotlin.collections.j.h0(r4);
        if (r5 == null) goto L12;
    L13:
        ArrayList r7 = new ArrayList(r.w(r5, 10));
        Iterator r8 = r5.iterator();
    L15:
        if (r8.hasNext() == false) goto L17;
        File r9 = (File) r8.next();
        r7.add(c.a.a(r9));
        goto L15
    L17:
        r6.invoke(r7);
        return;
    L12:
        r5 = r.m();
        goto L13
    }
}
