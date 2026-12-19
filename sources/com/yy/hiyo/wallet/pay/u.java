package com.yy.hiyo.wallet.pay;

import android.content.Context;
import com.live.party.R;
import com.yy.appbase.risk.RiskSdk;
import com.yy.base.utils.ToastUtils;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class u {

    @NotNull
    public static final u a = null;

    public interface a {
        void a(@Nullable String r1, int r2);
    }

    static {
        a = new u();
    }

    private u() {
    }

    public static /* synthetic */ void a(String r0, a r1, String r2, int r3) {
        c(r0, r1, r2, r3);
    }

    private static final void c(String r1, a r2, String r3, int r4) {
        Intrinsics.checkNotNullParameter(r1, "$challengeExtension");
        if (r2 == null) goto L6;
        r2.a(r3, r4);
        return;
    }

    public final void b(@NotNull final String r3, @Nullable final a r4) {
        Intrinsics.checkNotNullParameter(r3, "challengeExtension");
        RiskSdk.a.j().e(r3, new t(r3, r4));
    }

    public final void d(int r3) {
        if (r3 != (-4)) goto L5;
        Context r4 = com.yy.base.g.b;
        int r0 = R.string.tips_challenge_fail_again;
    L15:
        ToastUtils.l(r4, r0);
        return;
    L5:
        if (r3 != (-3)) goto L7;
    L13:
        ToastUtils.l(com.yy.base.g.b, R.string.tips_challenge_illegal_param);
        return;
    L7:
        if (r3 != (-2)) goto L9;
        r4 = com.yy.base.g.b;
        r0 = R.string.tips_challenge_cancel;
        goto L15
    L9:
        if (r3 != (-1)) goto L13;
        r4 = com.yy.base.g.b;
        r0 = R.string.tips_challenge_fail;
        goto L15
    }
}
