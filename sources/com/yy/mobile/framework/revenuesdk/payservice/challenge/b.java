package com.yy.mobile.framework.revenuesdk.payservice.challenge;

import android.text.TextUtils;
import com.yy.mobile.framework.revenuesdk.baseapi.utils.c;
import com.yy.mobile.framework.revenuesdk.payapi.callbackresult.e;
import com.yy.mobile.framework.revenuesdk.payapi.g;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class b {

    @NotNull
    public static final b a = null;

    @Metadata
    public interface a {
        void a(int r1);

        void b();

        void c();
    }

    static {
        a = new b();
    }

    private b() {
    }

    public static /* synthetic */ void a(a r0, String r1, int r2) {
        c(r0, r1, r2);
    }

    @JvmStatic
    public static final void b(@NotNull g r1, @Nullable e r2, @NotNull final a r3) {
        Intrinsics.checkNotNullParameter(r1, "riskProvider");
        Intrinsics.checkNotNullParameter(r3, "callback");
        if (r2 != null) goto L6;
        r3.b();
        return;
    L6:
        String r4 = c.c(r2.a());
        if (TextUtils.isEmpty(r4) == false) goto L10;
        r3.b();
        return;
    L10:
        r1.get().e(r4, new com.yy.mobile.framework.revenuesdk.payservice.challenge.a(r3));
    }

    private static final void c(a r2, String r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "$callback");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.ChallengeHelper", "checkChallenge result: message = " + r3 + ", code = " + r4);
        if (r4 != 0) goto L5;
        r2.c();
        return;
    L5:
        int r1 = -711;
        if (r4 != (-4)) goto L8;
        r1 = -714;
    L15:
        r2.a(r1);
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.ChallengeHelper", "checkChallenge onFail: riskFailCode = " + r1);
        return;
    L8:
        if (r4 != (-3)) goto L10;
        r1 = -713;
        goto L15
    L10:
        if (r4 != (-2)) goto L15;
        r1 = -712;
        goto L15
    }
}
