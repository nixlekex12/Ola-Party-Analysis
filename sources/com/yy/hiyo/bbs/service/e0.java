package com.yy.hiyo.bbs.service;

import android.text.TextUtils;
import com.live.party.R;
import com.yy.base.utils.x0;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.bbs.srv.mgr.ECode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class e0 {

    @NotNull
    private final com.yy.framework.core.ui.dialog.frame.h a;

    public e0(@NotNull com.yy.framework.core.ui.dialog.frame.h r2) {
        Intrinsics.checkNotNullParameter(r2, "dialogLinkManager");
        this.a = r2;
    }

    private final void b(String r3) {
        com.yy.appbase.ui.dialog.l r4 = com.yy.appbase.ui.dialog.l.c().k(true).l(true).m(x0.k(R.string.btn_ok)).p(r3).j();
        this.a.x(r4);
    }

    public final void a(long r4, @Nullable String r6) {
        if (r4 == ECode.E_CODE_BLACK_LIST.getValue()) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r6) == true) goto L7;
        Intrinsics.e(r6);
    L8:
        Intrinsics.checkNotNullExpressionValue(r6, "tips");
        b(r6);
        return;
    L7:
        r6 = x0.k(R.string.tips_like_post_fail_by_black);
        goto L8
    }
}
