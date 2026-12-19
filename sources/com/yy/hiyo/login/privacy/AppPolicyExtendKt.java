package com.yy.hiyo.login.privacy;

import android.text.style.TextAppearanceSpan;
import com.live.party.R;
import com.yy.base.utils.x0;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.IChainSpan;
import com.yy.weight.span.f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class AppPolicyExtendKt {
    @NotNull
    public static final CharSequence a(@NotNull final Runnable r17) {
        Intrinsics.checkNotNullParameter(r17, "onShowMoreClick");
        String r2 = x0.k(R.string.login_user_check_pivacy_hint_new);
        Intrinsics.checkNotNullExpressionValue(r2, "upgradeHint");
        int r1 = r2.length();
        int r4 = 0;
    L3:
        int r5 = -1;
        if (r4 >= r1) goto L12;
        if (r2.charAt(r4) != '{') goto L8;
        boolean r6 = true;
    L9:
        if (r6 == true) goto L13;
        r4 = r4 + 1;
    L13:
        int r3 = r4 - 1;
        int r7 = r2.length();
        int r8 = 0;
    L14:
        if (r8 >= r7) goto L22;
        if (r2.charAt(r8) != '}') goto L18;
        boolean r9 = true;
    L19:
        if (r9 == true) goto L20;
        r8 = r8 + 1;
        goto L14
    L20:
        r5 = r8;
        goto L22
    L18:
        r9 = false;
    L22:
        int r10 = r5 - 1;
        IChainSpan r11 = ChainSpan.b.c(ChainSpan.h, null, 1, null).append(h.J(h.J(r2, "{", "", false, 4, null), "}", "", false, 4, null));
        TextAppearanceSpan r12 = f.d().e(12).c(-34816).b();
        Intrinsics.checkNotNullExpressionValue(r12, "of().size(12).color(0xffFF7800.toInt()).build()");
        return r11.i(r12, r3, r10).i(new ChainSpan.ClickSpan(true, -34816, new AppPolicyExtendKt$loginUpgradePolicyText$1(r17)), r3, r10).l();
    L8:
        r6 = false;
        goto L9
    L12:
        r4 = -1;
        goto L13
    }
}
