package com.hiyo.netlibbase.stat;

import com.hiyo.grace.p0;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public abstract class a {

    @NotNull
    public static final C0508a a = null;

    /* JADX INFO: renamed from: com.hiyo.netlibbase.stat.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C0508a {
        private C0508a() {
        }

        public /* synthetic */ C0508a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new C0508a(null);
    }

    public a() {
    }

    protected final void a(@NotNull p0 r9, @NotNull Map<String, String> r10) {
        Intrinsics.checkNotNullParameter(r9, "context");
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.Notification.CONTENT);
        String r1 = r10.get("status");
        if (r1 == null) goto L5;
        int r2 = Integer.parseInt(r1);
    L7:
        if (r9.isDebuggable() == true) goto L9;
        if (r2 == 1) goto L9;
        return;
    L9:
        StringBuilder r3 = new StringBuilder();
        r3.append("\n");
        Iterator<Map.Entry<String, String>> r11 = r10.entrySet().iterator();
    L11:
        if (r11.hasNext() == false) goto L21;
        Map.Entry<String, String> r5 = r11.next();
        String r6 = r5.getKey();
        String r7 = r5.getValue();
        r3.append(r6);
        r3.append(" = ");
        if (Intrinsics.c("status", r6) == false) goto L19;
        if (r2 != 0) goto L16;
        r7 = "success";
        goto L19
    L16:
        if (r2 != 1) goto L18;
        r7 = "failure";
        goto L19
    L18:
        r7 = "cancel";
    L19:
        r3.append(r7);
        r3.append("\n");
        goto L11
    L21:
        if (r2 != 1) goto L23;
        String r4 = r3.toString();
        Intrinsics.checkNotNullExpressionValue(r4, "logBuilder.toString()");
        r9.e("NetStat", r4, null);
        return;
    L23:
        String r8 = r3.toString();
        Intrinsics.checkNotNullExpressionValue(r8, "logBuilder.toString()");
        r9.i("NetStat", r8);
        return;
    L5:
        r2 = 1;
        goto L7
    }

    public abstract void b(@NotNull String r1, @Nullable b r2, int r3, int r4, @Nullable Exception r5, @Nullable String r6, @Nullable String r7, @Nullable String r8, @Nullable String r9, boolean r10, @Nullable Map<String, String> r11);
}
