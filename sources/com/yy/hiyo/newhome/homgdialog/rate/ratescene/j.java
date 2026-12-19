package com.yy.hiyo.newhome.homgdialog.rate.ratescene;

import com.yy.appbase.unifyconfig.config.r2;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.base.utils.l;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import java.util.Calendar;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class j extends RateAbstractScene {

    @NotNull
    public static final a d = null;

    @NotNull
    private final r2 c;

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

    public j(@NotNull r2 r2) {
        Intrinsics.checkNotNullParameter(r2, "configData");
        this.c = r2;
    }

    private final String e() {
        return "key_received_gift_time" + c();
    }

    private final long f() {
        String r1 = d1.o(e());
        if (r.e(r1) == false) goto L5;
        return 0;
    L5:
        Intrinsics.checkNotNullExpressionValue(r1, "timeAndCount");
        List r0 = kotlin.text.h.J0(r1, new String[]{" "}, false, 0, 6, null);
        if (r0.size() == 2) goto L8;
        return 0;
    L8:
        String r2 = l.a(Calendar.getInstance().getTime(), "yyyy-MM-dd");
        if (p1.n((String) kotlin.collections.r.h0(r0), r2) == true) goto L12;
        return 0;
    L12:
        return Long.parseLong((String) r0.get(1));
    }

    public boolean d() {
        long r0 = f();
        m.l("ReceivedGiftScene", " masonryCount: " + r0, new Object[0]);
        if (r0 <= this.c.H1) goto L6;
        return true;
    L6:
        return false;
    }

    public final void g(@NotNull com.yy.hiyo.wallet.base.revenue.gift.bean.d r6) {
        Intrinsics.checkNotNullParameter(r6, "giftBean");
        long r0 = com.yy.hiyo.wallet.base.revenue.gift.c.o(r6.p());
        long r2 = f();
        d1.y(e(), l.a(Calendar.getInstance().getTime(), "yyyy-MM-dd") + ' ' + (r2 + r0));
    }
}
