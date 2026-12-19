package com.yy.hiyo.tools.revenue.point;

import androidx.annotation.Keep;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@Keep
public final class PkLuckBagNone extends PkLuckBag {

    @NotNull
    public static final PkLuckBagNone INSTANCE = null;

    static {
        INSTANCE = new PkLuckBagNone();
    }

    private PkLuckBagNone() {
        super(0, 0, new PkLuckBagVipUser("", "", ""), null);
    }
}
