package com.inmobi.media;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.pm.ResolveInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class q3 {

    @NotNull
    public static final q3 a = null;

    static {
        a = new q3();
    }

    public q3() {
    }

    public final int a(@NotNull Context r13, @NotNull String r14, @NotNull qb r15, @NotNull String r16, @Nullable l5 r17) {
        Intrinsics.checkNotNullParameter(r13, "context");
        Intrinsics.checkNotNullParameter(r14, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r15, "redirectionValidator");
        Intrinsics.checkNotNullParameter(r16, "api");
        if (r17 == null) goto L7;
        r17.a("DeeplinkHandler", "In appLinkOrDeepLinkHandled");
    L7:
        if (r14.length() != 0) goto L9;
        boolean r2 = true;
    L10:
        if (r2 == false) goto L16;
        if (r17 == null) goto L67;
        r17.a("DeeplinkHandler", "AppLink url is Empty or null");
        return 2;
    L67:
        return 2;
    L16:
        p2 r3 = p2.a;
        Intrinsics.checkNotNullParameter(r14, RemoteMessageConst.Notification.URL);
        ArrayList r0 = new ArrayList();
        if (r14.length() != 0) goto L19;
        boolean r10 = true;
    L20:
        if (r10 == true) goto L31;
        if (r13 == null) goto L31;
        List<ResolveInfo> r4 = r13.getPackageManager().queryIntentActivityOptions(null, null, r3.c(r14), 0);
        Intrinsics.checkNotNullExpressionValue(r4, "context.packageManager.q…ns(null, null, intent, 0)");
        Iterator<ResolveInfo> r5 = r4.iterator();
    L26:
        if (r5.hasNext() == false) goto L31;
        ResolveInfo r11 = r5.next();
        if (r11.activityInfo.exported == false) goto L26;
        Intrinsics.checkNotNullExpressionValue(r11, "resolveInfo");
        r0.add(r11);
    L31:
        if ((!r0.isEmpty()) == false) goto L42;
        if (r17 == null) goto L55;
        r17.a("DeeplinkHandler", Intrinsics.o("Resolve Info ", ((ResolveInfo) r0.get(0)).activityInfo.name));
    L55:
        return p2.a.a(r13, r14, (ResolveInfo) r0.get(0), r15, r16);
    L38:
        if (r17 == null) goto L63;
        r17.b("DeeplinkHandler", Intrinsics.o("ActivityNotFoundException for url: ", r14));
        return 6;
    L63:
        return 6;
    L42:
        if (r17 == null) goto L52;
        r17.a("DeeplinkHandler", " Resolve Info Empty");
    L52:
        return p2.a.a(r13, r14, r15, r16);
    L49:
        return 5;
    L47:
        p2.a.a(r13, r14, null, r15, r16);     // Catch: URISyntaxException -> L49 ActivityNotFoundException -> L50
    L66:
        return 0;
    L50:
        return 6;
    L19:
        r10 = false;
        goto L20
    L9:
        r2 = false;
        goto L10
    }
}
