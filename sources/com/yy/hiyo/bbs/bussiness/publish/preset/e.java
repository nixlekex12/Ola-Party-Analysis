package com.yy.hiyo.bbs.bussiness.publish.preset;

import android.text.TextUtils;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.videorecord.u;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    @NotNull
    public static final e a = null;
    private static final long b = 0;
    private static final long c = 0;

    static {
        a = new e();
        b = 60000;
        c = 26214400;
    }

    private e() {
    }

    public final boolean a(@Nullable String r8, @NotNull d r9) {
        Intrinsics.checkNotNullParameter(r9, "info");
        boolean r0 = false;
        if (TextUtils.isEmpty(r8) == false) goto L5;
        return false;
    L5:
        com.yy.hiyo.videorecord.bean.c r10 = ((u) ServiceManagerProxy.getService(u.class)).sv(r8);
        if (r10 != null) goto L8;
    L31:
        return true;
    L8:
        if (r10.j <= 0) goto L31;
        if (r10.k <= 0) goto L31;
        if (r10.f <= c) goto L14;
    L29:
        m.l(com.yy.appbase.extensions.b.a(this), "size is too big " + r10.e, new Object[0]);
        ToastUtils.l(g.b, R.string.video_file_size_limit);
        return false;
    L14:
        if (r10.e > b) goto L29;
        com.yy.base.image.compress.a r2 = new com.yy.base.image.compress.a();
        Intrinsics.e(r8);
        r2.b = r8;
        if (Math.abs(r10.n) != 90.0d) goto L19;
        boolean r11 = true;
    L20:
        if (r11 == false) goto L22;
    L27:
        r2.c = r10.k;
        int r12 = r10.j;
    L28:
        r2.d = r12;
        goto L31
    L22:
        if (Math.abs(r10.n) != 270.0d) goto L24;
        r0 = true;
    L24:
        if (r0 == true) goto L27;
        r2.c = r10.j;
        r12 = r10.k;
        goto L28
    L19:
        r11 = false;
        goto L20
    }
}
