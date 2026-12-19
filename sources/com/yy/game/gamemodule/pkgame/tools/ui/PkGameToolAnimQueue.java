package com.yy.game.gamemodule.pkgame.tools.ui;

import com.yy.base.logger.m;
import com.yy.game.gamemodule.pkgame.tools.Location;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class PkGameToolAnimQueue {

    @NotNull
    private final Map<Location, a> a;

    public PkGameToolAnimQueue() {
        this.a = new LinkedHashMap();
    }

    public static final /* synthetic */ void a(PkGameToolAnimQueue r0, a r1) {
        r0.c(r1);
    }

    private final void c(final a r6) {
        k r0 = r6.c();
        if (r0 != null) goto L6;
        m.w("PkGameToolAnim", "notifyQueueToPlay queue is empty", new Object[0]);
        return;
    L6:
        m.l("PkGameToolAnim", "notifyQueueToPlay " + r0, new Object[0]);
        r6.d(r0);
        r0.a().invoke(new PkGameToolAnimQueue$notifyQueueToPlay$1(r6, this));
    }

    public final void b(boolean r9, @NotNull com.yy.game.gamemodule.pkgame.tools.g r10, @NotNull Location r11, @NotNull Function1<? super Function0<Unit>, Unit> r12) {
        Intrinsics.checkNotNullParameter(r10, "item");
        Intrinsics.checkNotNullParameter(r11, "location");
        Intrinsics.checkNotNullParameter(r12, "onDequeue");
        Map<Location, a> r0 = this.a;
        a r1 = r0.get(r11);
        if (r1 != null) goto L5;
        r1 = new a(r11, null, null, 6, null);
        r0.put(r11, r1);
    L5:
        a r2 = r1;
        m.l("PkGameToolAnim", "enqueue " + r10 + ", " + r11 + ", queue " + r2, new Object[0]);
        r2.b(new k(r9, r10, r11, r12));
        if (r2.a() == true) goto L9;
        c(r2);
        return;
    }
}
