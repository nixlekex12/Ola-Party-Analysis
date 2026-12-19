package com.yy.hiyo.channel.plugins.family.base;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.utils.t1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class i {

    @NotNull
    public static final i a = null;

    static {
        a = new i();
    }

    private i() {
    }

    @Nullable
    public final String a(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r3, "source");
        return t1.a(r2, "source", r3);
    }

    public final boolean b(@Nullable String r6) {
        if (r6 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L12;
        return false;
    L12:
        if (kotlin.text.h.U(r6, "hago-family/index", false, 2, null) == false) goto L16;
        if (kotlin.text.h.U(r6, "page=detail", false, 2, null) == false) goto L16;
        return true;
    L16:
        if (kotlin.text.h.U(r6, "hago://user/family?", false, 2, null) == true) goto L21;
        return false;
    L21:
        return true;
    L5:
        if (r6.length() == 0) goto L8;
        r2 = false;
        goto L9
    }
}
