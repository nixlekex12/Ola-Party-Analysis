package com.yy.hiyo.newhome.homgdialog.rate.ratescene;

import com.yy.appbase.unifyconfig.config.r2;
import com.yy.base.logger.m;
import com.yy.hiyo.newhome.homgdialog.rate.RateGuideController;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class GameTypeScene extends RateAbstractScene {

    @NotNull
    public static final a d = null;

    @NotNull
    private final kotlin.j c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new a(null);
    }

    public GameTypeScene(@NotNull final r2 r2) {
        Intrinsics.checkNotNullParameter(r2, "configData");
        this.c = kotlin.k.b(new GameTypeScene$TOGGLE_COUNT$2(r2));
    }

    public static /* synthetic */ void d(GameTypeScene r0, RateGuideController.e r1, List r2) {
        i(r0, r1, r2);
    }

    public static /* synthetic */ void e(GameTypeScene r0, RateGuideController.e r1) {
        g(r0, r1);
    }

    private static final void g(GameTypeScene r1, RateGuideController.e r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$callback");
        r1.h(r2);
    }

    private final void h(final RateGuideController.e r5) {
        com.yy.appbase.kvomodule.d r0 = com.yy.appbase.kvomodule.e.i(com.yy.hiyo.game.kvomodule.b.class);
        Intrinsics.e(r0);
        ((com.yy.hiyo.game.kvomodule.b) r0).j(b(), new e(this, r5));
    }

    private static final void i(GameTypeScene r4, RateGuideController.e r5, List r6) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "$callback");
        boolean r1 = false;
        m.l("GameTypeScene", "checkMatchScene size: " + r6.size() + " toggle count: " + r4.j(), new Object[0]);
        if (r6.size() < r4.j()) goto L5;
        r1 = true;
    L5:
        r5.a(r1, 12);
    }

    private final int j() {
        return ((Number) this.c.getValue()).intValue();
    }

    public final void f(@NotNull final RateGuideController.e r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        if (com.yy.appbase.kvomodule.e.o() == false) goto L5;
        h(r2);
        return;
    L5:
        com.yy.appbase.kvomodule.e.a(new d(this, r2));
    }
}
