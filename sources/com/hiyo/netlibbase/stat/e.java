package com.hiyo.netlibbase.stat;

import com.hiyo.grace.r0;
import com.hiyo.grace.w1;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class e extends a {

    @NotNull
    private final r0.a b;

    public e(@NotNull r0.a r2) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        this.b = r2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [com.hiyo.netlibbase.stat.a, com.hiyo.netlibbase.stat.e] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14, types: [int] */
    /* JADX WARN: Type inference failed for: r8v21 */
    @Override // com.hiyo.netlibbase.stat.a
    public void b(@NotNull String r13, @Nullable b r14, int r15, int r16, @Nullable Exception r17, @Nullable String r18, @Nullable String r19, @Nullable String r20, @Nullable String r21, boolean r22, @Nullable Map<String, String> r23) {
        Intrinsics.checkNotNullParameter(r13, "netType");
        w1 r4 = this.b.getStatListener();
        int r5 = 0;
        if (r4 != null) goto L5;
    L7:
        boolean r7 = false;
    L8:
        if (r7 == true) goto L10;
        return;
    L10:
        HashMap r8 = new HashMap();
        r8.put("type", r13);
        r8.put("code", String.valueOf(r15));
        int r1 = -1;
        String r9 = null;
        if ((r14 instanceof c) == false) goto L13;
        c r2 = (c) r14;
        c r3 = r2;
        r1 = r2.a();
    L14:
        r8.put("biztype", r1 + "");
        r8.put("status", String.valueOf(r16));
        if (r17 == null) goto L18;
        String r10 = r17.toString();
        if (r10 == null) goto L18;
    L19:
        r8.put("errmsg", r10);
        r8.put("method", r18);
        r8.put(RemoteMessageConst.Notification.URL, r19);
        r8.put("sname", r20);
        r8.put("ymic_method", r21);
        if (r23 == null) goto L23;
        r8.putAll(r23);
    L23:
        if (r16 != 1) goto L25;
        ?? r11 = com.hiyo.grace.bridge.d.g();
    L26:
        if (r23 == null) goto L28;
        r9 = r23.get("reqend");
    L28:
        if (r9 == null) goto L30;
        r8.put("temp_1", r9);
    L30:
        r8.put("temp_2", r11 + "");
        r8.put("temp_3", (r22 ? 1 : 0) + "");
        StringBuilder r6 = new StringBuilder();
        if (r3 != null) goto L33;
    L35:
        r6.append(r5);
        r6.append("");
        r8.put("temp_4", r6.toString());
        if (r3 != null) goto L38;
    L40:
        String r12 = "0";
    L41:
        r8.put("failover", r12);
        a(this.b, r8);
        r4.stat(r8, "quicstatus");
        return;
    L38:
        if (r3.b() == false) goto L40;
        r12 = "1";
        goto L41
    L33:
        if (r3.c() == false) goto L35;
        r5 = 1;
        goto L35
    L25:
        r11 = 1;
    L18:
        r10 = "";
        goto L19
    L13:
        r3 = null;
        goto L14
    L5:
        if (r4.isSwitchOn() != true) goto L7;
        r7 = true;
        goto L8
    }
}
