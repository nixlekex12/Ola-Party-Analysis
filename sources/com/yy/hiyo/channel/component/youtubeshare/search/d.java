package com.yy.hiyo.channel.component.youtubeshare.search;

import android.os.Message;
import androidx.fragment.app.FragmentActivity;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends k {

    @Nullable
    private ShareLinkSearchWindow a;

    public d(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
    }

    private final void tO(int r4, Message r5) {
        ShareLinkSearchWindow r0 = this.a;
        if (r0 == null) goto L5;
        this.mWindowMgr.p(false, r0);
    L5:
        Object r6 = r5.obj;
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.String");
        FragmentActivity r1 = getActivity();
        Intrinsics.checkNotNullExpressionValue(r1, "activity");
        ShareLinkSearchWindow r2 = new ShareLinkSearchWindow(r1, r4, (String) r6, this);
        this.a = r2;
        this.mWindowMgr.r(r2, true);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r4) {
        super.handleMessage(r4);
        boolean r0 = false;
        if (r4 != null) goto L5;
    L7:
        if (r0 == false) goto L10;
        tO(r4.arg1, r4);
        return;
    L10:
        return;
    L5:
        if (r4.what != com.yy.appbase.a.d.r0) goto L7;
        r0 = true;
        goto L7
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (Intrinsics.c(this.a, r2) == false) goto L6;
        this.a = null;
        return;
    }
}
