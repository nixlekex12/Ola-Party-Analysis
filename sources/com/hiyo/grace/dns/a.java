package com.hiyo.grace.dns;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public class a {

    @NotNull
    public static final C0496a a = null;

    /* JADX INFO: renamed from: com.hiyo.grace.dns.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C0496a {
        private C0496a() {
        }

        public /* synthetic */ C0496a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new C0496a(null);
    }

    public a() {
    }

    @NotNull
    protected final String a(@Nullable Integer r3) {
        if (r3 == null) goto L8;
        if (r3.intValue() != 0) goto L8;
        return "none";
    L8:
        if (r3 == null) goto L14;
        if (r3.intValue() != 1) goto L14;
        return "cache";
    L14:
        if (r3 == null) goto L20;
        if (r3.intValue() != 2) goto L20;
        return "udp";
    L20:
        if (r3 == null) goto L26;
        if (r3.intValue() != 3) goto L26;
        return "http";
    L26:
        if (r3 == null) goto L32;
        if (r3.intValue() != 4) goto L32;
        return "local";
    L32:
        if (r3 != null) goto L35;
    L37:
        return "unknown";
    L35:
        if (r3.intValue() != 5) goto L37;
        return "external";
    }

    @NotNull
    public final String b(@NotNull String r6, @Nullable Map<String, ? extends Object> r7) {
        Intrinsics.checkNotNullParameter(r6, "name");
        if (r7 != null) goto L5;
    L8:
        boolean r0 = true;
    L10:
        if (r0 == false) goto L12;
        return "-1";
    L12:
        Object r2 = r7.get("ret");
        String r4 = null;
        if ((r2 instanceof String) == false) goto L15;
        String r3 = (String) r2;
    L16:
        if (r3 == null) goto L18;
        return r3;
    L18:
        int r5 = r6.hashCode();
        if (r5 == (-1970446635)) goto L44;
        if (r5 == (-1611171413)) goto L34;
        if (r5 == 3182434) goto L26;
    L45:
        Object r8 = r7.get("ret");     // Catch: Exception -> L52
        if ((r8 instanceof String) == false) goto L48;
        r4 = (String) r8;     // Catch: Exception -> L52
    L48:
        if (r4 != null) goto L51;
        return "-1";
    L51:
        return r4;
    L26:
        if (r6.equals("gslb") == false) goto L45;
        Object r9 = r7.get("source");     // Catch: Exception -> L52
        if ((r9 instanceof String) == false) goto L32;
        r4 = (String) r9;     // Catch: Exception -> L52
    L32:
        return String.valueOf(c(r4));
    L34:
        if (r6.equals("gslb_query") == false) goto L45;
        Object r10 = r7.get("httpErrCode");     // Catch: Exception -> L52
        if ((r10 instanceof String) == false) goto L39;
        r4 = (String) r10;     // Catch: Exception -> L52
    L39:
        if (r4 != null) goto L42;
        return "-1";
    L42:
        return r4;
    L44:
        if (r6.equals("gslb_protocol") == false) goto L45;
        Object r11 = r7.get("code");     // Catch: Exception -> L52
        if ((r11 instanceof String) == false) goto L57;
        r4 = (String) r11;     // Catch: Exception -> L52
    L57:
        if (r4 != null) goto L60;
        return "-1";
    L60:
        return r4;
    L52:
        e = move-exception;
        e.printStackTrace();
        return "-1";
    L15:
        r3 = null;
        goto L16
    L5:
        if (r7.isEmpty() == true) goto L8;
        r0 = false;
        goto L10
    }

    protected final int c(@Nullable String r2) {
        if (r2 != null) goto L4;
    L26:
        return -2;
    L4:
        switch(r2.hashCode()) {
            case 48: goto L23;
            case 49: goto L19;
            case 50: goto L26;
            case 51: goto L15;
            case 52: goto L11;
            case 53: goto L7;
            default: goto L26;
        };
    L7:
        if (r2.equals("5") == false) goto L26;
        return 3;
    L11:
        if (r2.equals("4") == false) goto L26;
        return 2;
    L15:
        if (r2.equals("3") == false) goto L26;
        return 0;
    L19:
        if (r2.equals("1") == false) goto L26;
        return 1;
    L23:
        if (r2.equals("0") == false) goto L26;
        return -1;
    }
}
