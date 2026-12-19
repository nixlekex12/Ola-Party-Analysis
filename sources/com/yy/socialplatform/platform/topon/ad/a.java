package com.yy.socialplatform.platform.topon.ad;

import android.content.Context;
import com.yy.base.g;
import com.yy.base.logger.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class a {

    @NotNull
    public static final a a = null;

    @Nullable
    private static Boolean b;

    @NotNull
    private static final List<Function1<Boolean, Unit>> c = null;
    private static volatile boolean d;

    static {
        a = new a();
        c = new ArrayList();
    }

    private a() {
    }

    private final void b(Context r2) {
        if (d == false) goto L5;
        return;
    L5:
        d = true;
        c(r2);
    }

    private final void c(Context r4) {
        m.l("FTAdvTopon.TopOnAdInitor", "initSdkInternal", new Object[0]);
        d(false);
    }

    private final void d(boolean r4) {
        Iterator r0 = r.U0(c).iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((Function1) r0.next()).invoke(Boolean.valueOf(r4));
        goto L4
    L6:
        c.clear();
    }

    public final void a(@NotNull Function1<? super Boolean, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "next");
        Boolean r0 = b;
        if (r0 == null) goto L5;
        Intrinsics.e(r0);
        r2.invoke(r0);
        return;
    L5:
        c.add(r2);
        Context r3 = g.b;
        Intrinsics.checkNotNullExpressionValue(r3, "sApplicationContext");
        b(r3);
    }
}
