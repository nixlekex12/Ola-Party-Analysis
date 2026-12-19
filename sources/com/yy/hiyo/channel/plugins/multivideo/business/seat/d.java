package com.yy.hiyo.channel.plugins.multivideo.business.seat;

import android.app.Activity;
import com.yy.base.utils.r;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.bean.l0;
import com.yy.hiyo.channel.base.e0;
import com.yy.hiyo.channel.plugins.multivideo.MultiVideoWatchPresenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d {
    private boolean a;

    public d() {
    }

    public static /* synthetic */ int a(l0 r0, l0 r1) {
        return c(r0, r1);
    }

    private static final int c(l0 r5, l0 r6) {
        boolean r0 = e0.i(r5.status());
        if (r0 == e0.i(r6.status())) goto L5;
        if (r0 == false) goto L10;
        return -1;
    L10:
        return 1;
    L5:
        if ((r5.ts() - r6.ts()) < 0) goto L7;
        return 1;
    L7:
        return -1;
    }

    @NotNull
    public final <User extends l0> List<User> b(@NotNull List<? extends User> r8) {
        Intrinsics.checkNotNullParameter(r8, "list");
        ArrayList r0 = new ArrayList(r8.size());
        Iterator<? extends User> r9 = r8.iterator();
    L4:
        if (r9.hasNext() == false) goto L11;
        User r1 = r9.next();
        if (r1 == null) goto L4;
        if (r1.uid() == 0) goto L4;
        r0.add(r1);
        goto L4
    L11:
        if (r.f(r0) == true) goto L13;
        kotlin.collections.r.z(r0, new c());
    L13:
        return r0;
    }

    public final void d(@NotNull Activity r3, @NotNull com.yy.hiyo.multivideo.e r4, boolean r5, @NotNull com.yy.hiyo.mvp.base.h r6) {
        Intrinsics.checkNotNullParameter(r3, "mContext");
        Intrinsics.checkNotNullParameter(r4, "seatInfo");
        Intrinsics.checkNotNullParameter(r6, "mvpContext");
        if (r5 == true) goto L5;
        MultiVideoWatchPresenter r7 = (MultiVideoWatchPresenter) r6.getPresenter(MultiVideoWatchPresenter.class);
        if (r7 == null) goto L20;
    L19:
        r7.cg(r4.a());
    L20:
        MultiVideoWatchPresenter r8 = (MultiVideoWatchPresenter) r6.getPresenter(MultiVideoWatchPresenter.class);
        if (r8 == null) goto L24;
        r8.Xf(r4.b());
        return;
    L24:
        return;
    L5:
        if (this.a == true) goto L10;
        if (com.yy.appbase.permission.helper.e.q(r3) == false) goto L10;
        this.a = true;
    L10:
        if (this.a == false) goto L15;
        r7 = (MultiVideoWatchPresenter) r6.getPresenter(MultiVideoWatchPresenter.class);
        if (r7 == null) goto L20;
    L15:
        if (com.yy.appbase.permission.helper.e.z(r3) == false) goto L20;
        z.i().l(y.a(com.yy.hiyo.channel.service.media.a.a.a()));
        goto L20
    }
}
