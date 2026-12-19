package com.yy.hiyo.wallet.pay.platform;

import android.content.Intent;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.wallet.base.ProductType;
import com.yy.hiyo.wallet.base.n;
import com.yy.hiyo.wallet.base.pay.PayPlatform;
import com.yy.hiyo.wallet.recharge.internal.sdk.d;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.j;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class PlatformPayFactory {

    @NotNull
    public static final PlatformPayFactory a = null;

    @NotNull
    private static final Map<PayPlatform, n> b = null;

    @NotNull
    private static final j c = null;

    static {
        PlatformPayFactory r0 = new PlatformPayFactory();
        a = r0;
        b = new ConcurrentHashMap(1);
        c = k.b(PlatformPayFactory$notifyImp$2.INSTANCE);
        z.i().p(com.yy.appbase.notify.a.K0, r0.c());
    }

    private PlatformPayFactory() {
    }

    public static final /* synthetic */ void a(PlatformPayFactory r0, y r1) {
        r0.g(r1);
    }

    private final n b(PayPlatform r1) {
        return new d();
    }

    private final t c() {
        return (t) c.getValue();
    }

    @JvmStatic
    @Nullable
    public static final n d(@NotNull PayPlatform r2) {
        Intrinsics.checkNotNullParameter(r2, "platform");
        Map<PayPlatform, n> r0 = b;
        if (r0.containsKey(r2) == true) goto L5;
        n r1 = a.b(r2);
        r0.put(r2, r1);
        return r1;
    L5:
        return r0.get(r2);
    }

    private final void f(int r3, int r4, Intent r5) {
        Iterator<n> r0 = b.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        n r1 = r0.next();
        if (r1 == null) goto L4;
        r1.onActivityResult(r3, r4, r5);
        goto L4
    }

    private final void g(y r6) {
        Intent r0 = null;
        if (r6 == null) goto L5;
        Object r7 = r6.b;
    L7:
        if ((r7 instanceof Object[]) == false) goto L9;
        Object[] r8 = (Object[]) r7;
    L10:
        if (r8 != null) goto L12;
        return;
    L12:
        if (r8.length != 3) goto L14;
        boolean r1 = true;
    L15:
        if (r1 == true) goto L18;
        r8 = null;
    L18:
        if (r8 == null) goto L25;
        PlatformPayFactory r2 = a;
        Object r3 = r8[0];
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.Int");
        int r4 = ((Integer) r3).intValue();
        Object r5 = r8[1];
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.Int");
        int r9 = ((Integer) r5).intValue();
        Object r10 = r8[2];
        if ((r10 instanceof Intent) == false) goto L22;
        r0 = (Intent) r10;
    L22:
        r2.f(r4, r9, r0);
        return;
    L25:
        return;
    L14:
        r1 = false;
        goto L15
    L9:
        r8 = null;
        goto L10
    L5:
        r7 = null;
        goto L7
    }

    @NotNull
    public final String e(@NotNull ProductType r2) {
        Intrinsics.checkNotNullParameter(r2, "type");
        if (r2 != ProductType.INAPP) goto L5;
        return "inapp";
    L5:
        return "subs";
    }
}
