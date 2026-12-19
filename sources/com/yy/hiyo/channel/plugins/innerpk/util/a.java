package com.yy.hiyo.channel.plugins.innerpk.util;

import com.live.party.R;
import com.yy.base.g;
import com.yy.base.utils.ToastUtils;
import net.ihago.channel.srv.innerpk.ECode;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    private final void c(int r3) {
        ToastUtils.m(g.b, r3, 0);
    }

    public final int a(int r5) {
        if (r5 == 2) goto L11;
        if (r5 == 3) goto L10;
        if (r5 == 4) goto L9;
        if (r5 != 5) goto L16;
        return 3;
    L16:
        return r5;
    L9:
        return 2;
    L10:
        return 5;
    L11:
        return 4;
    }

    public final void b(int r2) {
        if (r2 != ECode.ERR_NOT_IN_PKING.getValue()) goto L7;
        int r3 = R.string.tips_match_fail_try;
    L5:
        c(r3);
        return;
    L7:
        if (r2 != ECode.ERR_PKING.getValue()) goto L10;
        r3 = R.string.short_inner_pk_tips_other_is_pking;
        goto L5
    L10:
        if (r2 != ECode.ERR_SENSITIVE.getValue()) goto L12;
        r3 = R.string.short_tips_audio_pk_punish_error;
        goto L5
    L12:
        r3 = R.string.tips_gift_service_error;
        goto L5
    }
}
