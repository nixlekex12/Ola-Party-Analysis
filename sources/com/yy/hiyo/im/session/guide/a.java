package com.yy.hiyo.im.session.guide;

import com.yy.appbase.abtest.newab.d;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.d1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    public final void a() {
        if (com.yy.appbase.account.b.r() == true) goto L5;
        return;
    L5:
        if (d.w().matchC() == false) goto L13;
        long r1 = d1.m("key_last_guest_guide_show_time");
        if ((System.currentTimeMillis() - r1) > 86400000) goto L9;
        return;
    L9:
        if (((com.yy.hiyo.im.session.base.b) ServiceManagerProxy.getService(com.yy.hiyo.im.session.base.b.class)).M().getTotalRedPoint().getRedCount() <= 0) goto L15;
        com.yy.hiyo.login.base.utils.a.e(1);
        d1.x("key_last_guest_guide_show_time", System.currentTimeMillis());
        return;
    L15:
        return;
    }
}
