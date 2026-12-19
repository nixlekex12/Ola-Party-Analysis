package com.yy.hiyo.login.module;

import android.content.Context;
import android.os.Message;
import androidx.lifecycle.u;
import com.yy.appbase.deeplink.DeepLinkService;
import com.yy.appbase.deeplink.data.DeepLinkBundle;
import com.yy.base.g;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.hiyo.login.s0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends k {

    @NotNull
    private final String a;
    private long b;

    @NotNull
    private String c;

    @NotNull
    private final u<DeepLinkBundle> d;

    public b(@Nullable final m r2) {
        super(r2);
        this.a = "NewUserLoginController";
        this.c = "";
        this.d = new a(this, r2);
    }

    private final void AO() {
        DeepLinkService.a.I(this.d);
    }

    public static /* synthetic */ void tO(b r0, m r1, DeepLinkBundle r2) {
        wO(r0, r1, r2);
    }

    private final void uO() {
        DeepLinkService.a.C(this.d);
    }

    private final void vO() {
        Message r0 = new Message();
        r0.what = s0.j;
        sendMessage(r0);
    }

    private static final void wO(b r5, m r6, DeepLinkBundle r7) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        if (r7 != null) goto L5;
        return;
    L5:
        if (Intrinsics.c("true", r7.getUri().getQueryParameter("isGameUser")) == true) goto L7;
        return;
    L7:
        if (r5.b != 0) goto L9;
        return;
    L9:
        if ((System.currentTimeMillis() - r5.b) <= 3000) goto L11;
        return;
    L11:
        if (g.f == false) goto L16;
        if (r6 == null) goto L14;
        Context r8 = r6.getContext();
    L15:
        ToastUtils.q(r8, "识别到的uri为=" + r7, 0);
        goto L16
    L14:
        r8 = null;
    L16:
        r5.vO();
        d1.u("key_is_new_gameuser", true);
    }

    public final void f2() {
        d1.y("key_guide_login_gameid", this.c);
        this.c = "";
    }

    public final void xO() {
        AO();
    }

    public final void yO() {
        if (com.yy.appbase.account.b.n() > 0) goto L6;
        this.b = System.currentTimeMillis();
        uO();
        return;
    }

    public final void zO(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }
}
