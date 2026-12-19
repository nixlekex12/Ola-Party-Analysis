package com.yy.hiyo.newhome.homgdialog.rate.ratescene;

import com.yy.appbase.unifyconfig.config.r2;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.base.utils.s1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class StreakWinScene extends RateAbstractScene {

    @NotNull
    public static final a e = null;

    @NotNull
    private final kotlin.j c;
    private int d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        e = new a(null);
    }

    public StreakWinScene(@NotNull final r2 r2) {
        Intrinsics.checkNotNullParameter(r2, "configData");
        this.c = kotlin.k.b(new StreakWinScene$TOGGLE_COUNT$2(r2));
        j();
    }

    private final long f() {
        long r0 = d1.m(g());
        if (r0 != (-1)) goto L7;
        return 0;
    L7:
        return r0;
    }

    private final String g() {
        return "game_first_win_time" + c();
    }

    private final String h() {
        return "rate_guide_current_win_streak" + c();
    }

    private final int i() {
        return ((Number) this.c.getValue()).intValue();
    }

    private final void j() {
        if (s1.r(f(), a()) == false) goto L5;
        this.d = d1.l(h(), 0);
        return;
    L5:
        this.d = 0;
    }

    private final void m(long r2) {
        d1.x(g(), r2);
    }

    public boolean d() {
        m.l("StreakWinScene", "checkMatchScene streakCount: " + this.d + " toggle_count: " + i(), new Object[0]);
        if (this.d < i()) goto L6;
        return true;
    L6:
        return false;
    }

    public final int e() {
        return this.d;
    }

    public final void k() {
        this.d = 0;
        d1.w(h(), 0);
        m(0);
    }

    public final void l(int r5) {
        if (r5 != 0) goto L5;
        return;
    L5:
        if (s1.r(a(), f()) == false) goto L7;
        this.d = r5;
        d1.w(h(), r5);
        return;
    L7:
        this.d = 1;
        d1.w(h(), 1);
        m(a());
    }
}
