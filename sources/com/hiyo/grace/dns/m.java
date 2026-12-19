package com.hiyo.grace.dns;

import android.util.ArrayMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class m extends a {

    @NotNull
    public static final m b = null;

    static {
        b = new m();
    }

    private m() {
    }

    @NotNull
    public final Pair<String, Map<String, String>> d(@NotNull String r17, @Nullable com.yy.gslbsdk.b r18) {
        Intrinsics.checkNotNullParameter(r17, "host");
        ArrayMap r3 = new ArrayMap();
        r3.put("host", r17);
        String r0 = null;
        if (r18 == null) goto L5;
        String r2 = r18.a;
    L6:
        r3.put("requestId", r2);
        r3.put("ver", "3.5.0-duowan-abroad");
        if (r18 == null) goto L9;
        String r4 = Integer.valueOf(r18.c).toString();
    L10:
        r3.put("source", r4);
        m r5 = b;
        if (r18 == null) goto L13;
        Integer r6 = Integer.valueOf(r18.c);
    L14:
        r3.put("sourceName", r5.a(r6));
        int r7 = 0;
        if (r18 == null) goto L19;
        String[] r8 = r18.d;
        if (r8 == null) goto L19;
        int r9 = r8.length;
    L20:
        r3.put("ipsize", String.valueOf(r9));
        if (r18 == null) goto L25;
        String[] r10 = r18.d;
        if (r10 == null) goto L25;
        String r11 = kotlin.collections.j.U(r10, ",", null, null, 0, null, null, 62, null);
    L26:
        r3.put("resolveip", r11);
        if (r18 == null) goto L29;
        String r12 = r18.g;
    L30:
        String r13 = "";
        if (r12 != null) goto L33;
        r12 = "";
    L34:
        r3.put("usercfg", r12);
        if (r18 == null) goto L37;
        String r14 = r18.h;
    L38:
        if (r14 != null) goto L40;
        r14 = "";
    L41:
        r3.put("userregion", r14);
        if (r18 == null) goto L44;
        String r15 = r18.i;
    L45:
        if (r15 != null) goto L47;
        r15 = "";
    L48:
        r3.put("serverid", r15);
        if (r18 == null) goto L51;
        String r16 = r18.j;
    L52:
        if (r16 == null) goto L55;
        Intrinsics.checkNotNullExpressionValue(r16, "info?.mServerIp ?: \"\"");
        r13 = r16;
    L55:
        r3.put("serverip", r13);
        if (r18 == null) goto L58;
        String r19 = Integer.valueOf(r18.b).toString();
    L59:
        r3.put("errcode", r19);
        if (r18 == null) goto L64;
        String[] r20 = r18.k;
        if (r20 == null) goto L64;
        r7 = r20.length;
    L64:
        r3.put("seripsize", String.valueOf(r7));
        if (r18 == null) goto L69;
        String[] r21 = r18.k;
        if (r21 == null) goto L69;
        String r22 = kotlin.collections.j.U(r21, ",", null, null, 0, null, null, 62, null);
    L70:
        r3.put("serverips", r22);
        if (r18 == null) goto L73;
        r0 = Integer.valueOf(r18.c).toString();
    L73:
        r3.put("ret", String.valueOf(r5.c(r0)));
        return new Pair("gslb", r3);
    L69:
        r22 = null;
        goto L70
    L58:
        r19 = null;
        goto L59
    L51:
        r16 = null;
        goto L52
    L47:
        Intrinsics.checkNotNullExpressionValue(r15, "info?.mServerId ?: \"\"");
        goto L48
    L44:
        r15 = null;
        goto L45
    L40:
        Intrinsics.checkNotNullExpressionValue(r14, "info?.mRegion ?: \"\"");
        goto L41
    L37:
        r14 = null;
        goto L38
    L33:
        Intrinsics.checkNotNullExpressionValue(r12, "info?.usercfg ?: \"\"");
        goto L34
    L29:
        r12 = null;
    L25:
        r11 = null;
    L19:
        r9 = 0;
        goto L20
    L13:
        r6 = null;
        goto L14
    L9:
        r4 = null;
        goto L10
    L5:
        r2 = null;
        goto L6
    }
}
