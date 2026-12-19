package com.yy.hiyo.newhome.homgdialog.rate.ratescene;

import com.yy.appbase.data.GamePlayInfoDBBean;
import com.yy.appbase.unifyconfig.config.r2;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.hiyo.game.base.bean.GamePlayInfo;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class HighQualityUserScene extends RateAbstractScene {

    @NotNull
    public static final a f = null;
    private long c;

    @NotNull
    private final kotlin.j d;

    @NotNull
    private final kotlin.j e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
    }

    public HighQualityUserScene(@NotNull final r2 r2) {
        Intrinsics.checkNotNullParameter(r2, "configData");
        this.d = kotlin.k.b(new HighQualityUserScene$TOGGLE_GAME_COUNTS$2(r2));
        this.e = kotlin.k.b(new HighQualityUserScene$TOGGLE_CHANNEL_USE_TIME_MILLIS$2(r2));
    }

    public static /* synthetic */ void d(com.yy.base.callback.a r0, Boolean r1) {
        j(r0, r1);
    }

    public static /* synthetic */ void e(HighQualityUserScene r0, com.yy.base.callback.a r1, List r2) {
        h(r0, r1, r2);
    }

    private final void g(final com.yy.base.callback.a<Boolean> r5) {
        com.yy.appbase.kvomodule.d r0 = com.yy.appbase.kvomodule.e.i(com.yy.hiyo.game.kvomodule.b.class);
        Intrinsics.e(r0);
        ((com.yy.hiyo.game.kvomodule.b) r0).j(b(), new g(this, r5));
    }

    private static final void h(HighQualityUserScene r8, com.yy.base.callback.a r9, List r10) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        Intrinsics.checkNotNullParameter(r9, "$callback");
        Iterator r11 = r10.iterator();
        boolean r0 = false;
        int r1 = 0;
    L4:
        if (r11.hasNext() == false) goto L12;
        Iterator<GamePlayInfoDBBean> r2 = ((GamePlayInfo) r11.next()).getGamePlayList().iterator();
    L7:
        if (r2.hasNext() == false) goto L4;
        if (r2.next().h() != com.yy.appbase.account.b.n()) goto L7;
        r1 = r1 + 1;
        goto L7
    L12:
        if (r1 < r8.o()) goto L14;
        r0 = true;
    L14:
        r9.onResponse(Boolean.valueOf(r0));
    }

    private static final void j(com.yy.base.callback.a r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "$callback");
        r1.onResponse(r2);
    }

    private final String m() {
        return "key_history_use_channel_time";
    }

    private final long n() {
        return ((Number) this.e.getValue()).longValue();
    }

    private final int o() {
        return ((Number) this.d.getValue()).intValue();
    }

    private final void p(long r6) {
        long r7 = r6 - this.c;
        long r0 = d1.m(m());
        if (r0 != (-1)) goto L5;
        r0 = 0;
    L5:
        d1.x(m(), r0 + r7);
    }

    public final void f(long r1) {
        p(r1);
        this.c = r1;
    }

    public void i(@NotNull final com.yy.base.callback.a<Boolean> r6) {
        Intrinsics.checkNotNullParameter(r6, "callback");
        if (this.c == 0) goto L5;
        f(a());
    L5:
        long r0 = d1.m(m());
        m.l("HighQualityUserScene", "checkMatchScene channel_all_use_time: " + r0 + " toggle_channel_time: " + n(), new Object[0]);
        if (r0 < n()) goto L8;
        r6.onResponse(Boolean.TRUE);
        return;
    L8:
        g(new f(r6));
    }

    public final void k(long r6) {
        if (this.c != 0) goto L6;
        this.c = r6;
        return;
    }

    public final void l(long r1) {
        p(r1);
        this.c = 0;
    }
}
