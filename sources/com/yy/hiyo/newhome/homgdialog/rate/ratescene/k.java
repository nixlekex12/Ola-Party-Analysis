package com.yy.hiyo.newhome.homgdialog.rate.ratescene;

import com.yy.appbase.unifyconfig.config.r2;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.base.utils.s1;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class k extends RateAbstractScene {

    @NotNull
    public static final a c = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new a(null);
    }

    public k(@NotNull r2 r2) {
        Intrinsics.checkNotNullParameter(r2, "configData");
    }

    private final String e() {
        return "key_send_gift_time" + c();
    }

    public boolean d() {
        long r0 = d1.m(e());
        m.l("SendGiftScene", "checkMatchScene sendGiftTime: " + r0 + " currentTime: " + a(), new Object[0]);
        return s1.r(r0, a());
    }

    public final void f(@NotNull com.yy.hiyo.wallet.base.revenue.gift.bean.d r3) {
        Intrinsics.checkNotNullParameter(r3, "giftBean");
        if (r3.z() == false) goto L12;
        GiftItemInfo r4 = r3.p();
        boolean r0 = false;
        if (r4 != null) goto L7;
    L9:
        if (r0 == true) goto L13;
        d1.x(e(), a());
        return;
    L13:
        return;
    L7:
        if (r4.getType() != 10) goto L9;
        r0 = true;
        goto L9
    }
}
