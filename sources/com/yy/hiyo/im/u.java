package com.yy.hiyo.im;

import com.live.party.R;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class u {

    @NotNull
    public static final u a = null;

    static {
        a = new u();
    }

    private u() {
    }

    @JvmStatic
    public static final long a() {
        return 13;
    }

    @JvmStatic
    public static final int b(long r4) {
        if (r4 != 15) goto L6;
        return R.drawable.icon_customer_service;
    L6:
        if (r4 != 16) goto L10;
        return R.drawable.icon_report;
    L10:
        if (r4 != 19) goto L13;
        return R.drawable.icon_customer_service;
    L13:
        if (r4 != 13) goto L17;
        return R.drawable.icon_recharge_account_avatar;
    L17:
        if (r4 != 14) goto L21;
        return R.drawable.icon_sign_assistant;
    L21:
        if (r4 != 17) goto L24;
        return R.drawable.icon_act_entrance_session;
    L24:
        return R.drawable.icon_public_msg_avatar;
    }

    @JvmStatic
    public static final boolean c(long r3) {
        if (r3 != 10) goto L5;
        return true;
    L5:
        if (r3 != 14) goto L7;
        return true;
    L7:
        if (r3 != 13) goto L9;
        return true;
    L9:
        if (r3 != 15) goto L11;
        return true;
    L11:
        if (r3 != 16) goto L13;
        return true;
    L13:
        if (r3 != 17) goto L15;
        return true;
    L15:
        if (r3 == 19) goto L26;
        return false;
    L26:
        return true;
    }
}
