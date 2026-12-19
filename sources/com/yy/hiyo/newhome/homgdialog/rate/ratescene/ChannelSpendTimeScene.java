package com.yy.hiyo.newhome.homgdialog.rate.ratescene;

import com.yy.appbase.unifyconfig.config.r2;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.base.utils.s1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class ChannelSpendTimeScene extends RateAbstractScene {

    @NotNull
    public static final a e = null;

    @NotNull
    private final kotlin.j c;
    private long d;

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

    public ChannelSpendTimeScene(@NotNull final r2 r2) {
        Intrinsics.checkNotNullParameter(r2, "configData");
        this.c = kotlin.k.b(new ChannelSpendTimeScene$TOGGLE_TIME_MILLIS$2(r2));
    }

    private final String h() {
        return "key_channel_spend_time" + c();
    }

    private final String i() {
        return "key_channel_spend_time_enough" + c();
    }

    private final String j() {
        return "key_spend_time_save_time" + c();
    }

    private final long k() {
        return ((Number) this.c.getValue()).longValue();
    }

    private final boolean l(long r2, long r4) {
        if (s1.c.b(r2 - r4) > 24) goto L5;
        return true;
    L5:
        return false;
    }

    private final void m(long r5) {
        long r0 = a();
        if (l(r0, d1.m(j())) == false) goto L5;
        long r6 = (r5 - this.d) + d1.m(h());
    L6:
        m.l("ChannelSpendTimeScene", "channel spend seconds: " + s1.c.d(r6), new Object[0]);
        if (r6 < k()) goto L9;
        d1.u(i(), true);
        d1.x(h(), 0);
        return;
    L9:
        d1.u(i(), false);
        d1.x(h(), r6);
        return;
    L5:
        r6 = r5 - this.d;
        d1.x(j(), r0);
        goto L6
    }

    public final void d(long r1) {
        m(r1);
        this.d = a();
    }

    public boolean e() {
        long r0 = a();
        if (this.d == 0) goto L5;
        d(r0);
    L5:
        long r2 = d1.m(j());
        boolean r4 = d1.g(i(), false);
        boolean r1 = l(r0, r2);
        m.l("ChannelSpendTimeScene", "checkMatchScene, is_in_24_h: " + r1 + " timeEnough: " + r4, new Object[0]);
        if (r1 == false) goto L10;
        if (r4 == false) goto L11;
        return true;
    L11:
        return false;
    L10:
        return false;
    }

    public final void f(long r6) {
        if (this.d != 0) goto L6;
        this.d = r6;
        return;
    }

    public final void g(long r1) {
        m(r1);
        this.d = 0;
    }
}
