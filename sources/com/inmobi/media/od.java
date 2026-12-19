package com.inmobi.media;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class od {

    @Nullable
    public final p0 a;

    @Nullable
    public final String b;

    @NotNull
    public final String c;
    public String d;

    public od(@Nullable p0 r2, @Nullable String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "markupType");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @NotNull
    public final Map<String, Object> a() {
        LinkedHashMap r0 = new LinkedHashMap();
        p0 r1 = this.a;
        if (r1 == null) goto L9;
        String r2 = r1.a.x();
        if (r2 == null) goto L9;
        r0.put("adType", r2);
    L9:
        p0 r3 = this.a;
        if (r3 == null) goto L13;
        r0.put("plId", Long.valueOf(r3.a.Q().l()));
    L13:
        p0 r4 = this.a;
        if (r4 == null) goto L20;
        String r5 = r4.a.Q().m();
        if (r5 == null) goto L20;
        r0.put("plType", r5);
    L20:
        p0 r6 = this.a;
        String r7 = null;
        if (r6 == null) goto L30;
        m0 r8 = r6.a.G();
        if (r8 != null) goto L26;
        Boolean r9 = null;
    L27:
        if (r9 == null) goto L30;
        r0.put("isRewarded", Boolean.valueOf(r9.booleanValue()));
        goto L30
    L26:
        r9 = r8.o();
    L30:
        String r10 = this.b;
        if (r10 == null) goto L34;
        r0.put("creativeId", r10);
    L34:
        r0.put("markupType", this.c);
        String r11 = this.d;
        if (r11 != null) goto L38;
        Intrinsics.x("triggerSource");
        r11 = null;
    L38:
        r0.put("trigger", r11);
        p0 r12 = this.a;
        boolean r13 = false;
        if (r12 != null) goto L42;
    L47:
        if (r13 == false) goto L53;
        p0 r14 = this.a;
        if (r14 == null) goto L52;
        r7 = r14.a();
    L52:
        r0.put("metadataBlob", r7.toString());
    L53:
        return r0;
    L42:
        if (r12.a().length() <= 0) goto L44;
        boolean r15 = true;
    L45:
        if (r15 != true) goto L47;
        r13 = true;
        goto L47
    L44:
        r15 = false;
        goto L45
    }

    public final void a(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "reason");
        Map<String, Object> r1 = a();
        r1.put("networkType", u3.q());
        r1.put("errorCode", (short) 2178);
        r1.put("reason", r5);
        fd.a("AdImpressionSuccessful", r1, null, 4);
    }

    public final void b() {
        p0 r0 = this.a;
        boolean r1 = true;
        if (r0 == null) goto L14;
        pd r2 = r0.b;
        if (r2 == null) goto L14;
        AtomicBoolean r3 = r2.a;
        if (r3 == null) goto L14;
        if (r3.getAndSet(true) != true) goto L14;
    L15:
        if (r1 == false) goto L17;
        return;
    L17:
        a().put("networkType", u3.q());
        a().put("errorCode", (short) 2180);
        fd.a("AdImpressionSuccessful", a(), null, 4);
        return;
    L14:
        r1 = false;
        goto L15
    }

    public final void b(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }

    public final void c() {
        p0 r0 = this.a;
        boolean r1 = true;
        if (r0 == null) goto L14;
        pd r2 = r0.b;
        if (r2 == null) goto L14;
        AtomicBoolean r3 = r2.a;
        if (r3 == null) goto L14;
        if (r3.getAndSet(true) != true) goto L14;
    L15:
        if (r1 == false) goto L17;
        return;
    L17:
        a().put("networkType", u3.q());
        a().put("errorCode", (short) 2177);
        fd.a("AdImpressionSuccessful", a(), null, 4);
        return;
    L14:
        r1 = false;
        goto L15
    }

    public final void d() {
        p0 r0 = this.a;
        boolean r2 = true;
        if (r0 == null) goto L14;
        pd r1 = r0.b;
        if (r1 == null) goto L14;
        AtomicBoolean r3 = r1.a;
        if (r3 == null) goto L14;
        if (r3.getAndSet(true) != true) goto L14;
    L15:
        if (r2 == false) goto L17;
        return;
    L17:
        a().put("networkType", u3.q());
        a().put("errorCode", (short) 0);
        fd.a("AdImpressionSuccessful", a(), null, 4);
        return;
    L14:
        r2 = false;
        goto L15
    }
}
