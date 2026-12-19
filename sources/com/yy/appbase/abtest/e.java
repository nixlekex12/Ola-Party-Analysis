package com.yy.appbase.abtest;

import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.s1;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class e {

    @NotNull
    public static final e a = null;

    @NotNull
    private static final CopyOnWriteArrayList<String> b = null;
    private static long c;

    static {
        a = new e();
        b = new CopyOnWriteArrayList();
        c = s1.m();
    }

    private e() {
    }

    public static /* synthetic */ void a(String r0) {
        d(r0);
    }

    private final boolean b() {
        if (Math.abs(System.currentTimeMillis() - c) <= com.yy.base.utils.m.a) goto L6;
        c = s1.m();
        return false;
    L6:
        return true;
    }

    private static final void d(String r1) {
        Intrinsics.checkNotNullParameter(r1, "$testId");
        com.yy.abtest.i.b().a(r1);
    }

    public final void c(@NotNull final String r4) {
        Intrinsics.checkNotNullParameter(r4, "testId");
        CopyOnWriteArrayList<String> r0 = b;
        if (r0.contains(r4) == true) goto L5;
    L8:
        JSONObject r1 = com.yy.abtest.i.b().c(r4);
        if (r1 != null) goto L11;
    L13:
        com.yy.base.logger.m.d("AbTestReport", "report ab but sdk is null %s", new Object[]{r4});
    L14:
        u.q(new d(r4));
        return;
    L11:
        if (CommonExtensionsKt.k(r1.toString()) == false) goto L13;
        r0.add(r4);
        goto L14
    L5:
        if (b() == false) goto L7;
        return;
    L7:
        r0.clear();
        goto L8
    }
}
