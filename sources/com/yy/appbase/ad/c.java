package com.yy.appbase.ad;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    @NotNull
    public static final c a = null;

    @NotNull
    private static final String b = null;

    static {
        a = new c();
        b = "AdvertisingIdUtils";
    }

    private c() {
    }

    public static /* synthetic */ void a() {
        c();
    }

    private static final void c() {
        a.d();
    }

    private final String d() {
        String r1 = "";
        AdvertisingIdClient.Info r3 = AdvertisingIdClient.getAdvertisingIdInfo(g.b);     // Catch: Exception -> L11
        Intrinsics.checkNotNullExpressionValue(r3, "getAdvertisingIdInfo(Run…text.sApplicationContext)");     // Catch: Exception -> L11
        String r4 = r3.getId();     // Catch: Exception -> L11
        if (r4 == null) goto L8;
        r1 = r4;
    L8:
        if (TextUtils.isEmpty(r1) == false) goto L17;
        a r5 = a.a;     // Catch: Exception -> L11
        Context r6 = g.b;     // Catch: Exception -> L11
        Intrinsics.checkNotNullExpressionValue(r6, "sApplicationContext");     // Catch: Exception -> L11
        r1 = r5.a(r6);     // Catch: Exception -> L11
    L17:
        d1.y("key_google_advertising_id", r1);
        m.l(b, "AdvertisingId : %s", new Object[]{r1});
        return r1;
    L11:
        e = move-exception;
        m.c(b, "getId", e, new Object[0]);
        a r7 = a.a;     // Catch: Exception -> L15
        Context r8 = g.b;     // Catch: Exception -> L15
        Intrinsics.checkNotNullExpressionValue(r8, "sApplicationContext");     // Catch: Exception -> L15
        r1 = r7.a(r8);     // Catch: Exception -> L15
    L15:
        e = move-exception;
        m.c(b, "getId", e, new Object[0]);
        goto L17
    }

    @NotNull
    public final String b() {
        String r0 = d1.o("key_google_advertising_id");
        if (TextUtils.isEmpty(r0) == true) goto L7;
        u.q(new b());
        Intrinsics.e(r0);
        return r0;
    L7:
        return d();
    }
}
