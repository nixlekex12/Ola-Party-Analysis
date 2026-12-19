package com.hiyo.grace.singlerequest.manager;

import com.hago.kmmbase.k;
import com.hago.kmmbase.l;
import com.hiyo.grace.bridge.d;
import com.hiyo.grace.bridge.g;
import com.hiyo.grace.c0;
import com.hiyo.grace.u;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.atomicfu.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class FileCacheManager {

    @NotNull
    public static final FileCacheManager a = null;

    @NotNull
    private static final kotlinx.atomicfu.a b = null;

    @NotNull
    private static final k c = null;
    private static int d;

    static {
        a = new FileCacheManager();
        b = b.a(false);
        c = new k();
    }

    private FileCacheManager() {
    }

    public static /* synthetic */ void a(g r0, g r1) {
        g(r0, r1);
    }

    public static final /* synthetic */ void b(FileCacheManager r0, u r1) {
        r0.f(r1);
    }

    public static final /* synthetic */ g c(FileCacheManager r0, String r1) {
        return r0.h(r1);
    }

    public static final /* synthetic */ int d() {
        return d;
    }

    public static final /* synthetic */ String e(FileCacheManager r0, int r1) {
        return r0.j(r1);
    }

    private final void f(u r5) {
        String r0 = d.c();
        if (r0 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L12;
        return;
    L12:
        if (b.b(true) == true) goto L17;
        final g r1 = new g(r0 + "/request0");
        final g r3 = new g(r0 + "/request1");
        d = r1.c() ? 1 : 0;
        c0 r6 = r5.queue();
        if (r6 == null) goto L18;
        r6.execute(new a(r3, r1));
        return;
    L18:
        return;
    L17:
        return;
    L5:
        if (r0.length() == 0) goto L8;
        r2 = false;
        goto L9
    }

    private static final void g(g r1, g r2) {
        Intrinsics.checkNotNullParameter(r1, "$fileB");
        Intrinsics.checkNotNullParameter(r2, "$fileA");
        if (d != 0) goto L5;
        r1.b();
        return;
    L5:
        r2.b();
    }

    private final g h(String r3) {
        g r0 = new g(r3);
        String r4 = r0.f();
        if (r4 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == true) goto L14;
        g r2 = new g(r4);
        if (r2.c() == true) goto L14;
        r2.e();
    L14:
        if (r0.c() == false) goto L20;
    L19:
        return r0;
    L20:
        r0.a();     // Catch: IOException -> L17
    L17:
        e = move-exception;
        e.printStackTrace();
        goto L19
    L5:
        if (r4.length() == 0) goto L8;
        r1 = false;
        goto L9
    }

    private final String j(int r1) {
        if (r1 != 0) goto L4;
        return "datasource";
    L4:
        return "DELEGATE";
    }

    @Nullable
    public final g i(@NotNull final u r3, @NotNull final String r4, final int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
        return (g) l.d(c, null, new FileCacheManager$createTmpFile$1(r3, r4, r5), 1, null);
    }
}
