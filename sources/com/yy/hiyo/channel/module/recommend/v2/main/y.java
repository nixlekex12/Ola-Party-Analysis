package com.yy.hiyo.channel.module.recommend.v2.main;

import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import com.yy.base.utils.s1;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class y {

    @NotNull
    public static final y a = null;

    public static final class a extends com.google.gson.reflect.a<List<String>> {
        a() {
        }
    }

    static {
        a = new y();
    }

    private y() {
    }

    public static /* synthetic */ void a(com.yy.appbase.recommend.bean.c r0) {
        g(r0);
    }

    private final void b() {
        com.yy.base.utils.filestorage.b.l().B(true, d());
    }

    @JvmStatic
    @WorkerThread
    @NotNull
    public static final List<String> c() {
        com.yy.base.utils.filestorage.b r0 = com.yy.base.utils.filestorage.b.l();
        y r1 = a;
        String r4 = r0.t(true, r1.d());
        if (TextUtils.isEmpty(r4) == true) goto L10;
        Intrinsics.checkNotNullExpressionValue(r4, "cacheString");
        List r2 = kotlin.text.h.J0(r4, new String[]{"##"}, false, 0, 6, null);
        String r3 = (String) r2.get(0);
        String r5 = (String) r2.get(1);
        if (r1.e(Long.parseLong(r3)) == false) goto L8;
        Object r6 = new com.google.gson.e().m(r5, new a().getType());
        Intrinsics.checkNotNullExpressionValue(r6, "Gson().fromJson(cacheVal…<String>>() {}.getType())");
        return (List) r6;
    L8:
        r1.b();
    L10:
        return new ArrayList();
    }

    private final String d() {
        return "fixedChannelCache##" + com.yy.appbase.account.b.n();
    }

    private final boolean e(long r5) {
        long r0 = s1.b.a(4);
        return s1.r(r5 - r0, System.currentTimeMillis() - r0);
    }

    @JvmStatic
    public static final void f(@NotNull final com.yy.appbase.recommend.bean.c r1) {
        Intrinsics.checkNotNullParameter(r1, "channel");
        com.yy.base.taskexecutor.u.q(new x(r1));
    }

    private static final void g(com.yy.appbase.recommend.bean.c r2) {
        Intrinsics.checkNotNullParameter(r2, "$channel");
        if (r2.isFixedChannel() == false) goto L8;
        List<String> r0 = c();
        if (r0.contains(r2.getId()) == true) goto L9;
        r0.add(r2.getId());
        a.h(r0);
        return;
    L9:
        return;
    }

    private final void h(List<String> r4) {
        com.yy.base.utils.filestorage.b.l().D(true, System.currentTimeMillis() + "##" + new com.google.gson.e().u(r4), d());
    }
}
