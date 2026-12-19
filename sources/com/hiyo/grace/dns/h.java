package com.hiyo.grace.dns;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class h {

    @Metadata
    public interface a {
        @NotNull
        i lookup(@NotNull String r1);
    }

    public h() {
    }

    @Nullable
    public final i a(@NotNull String r10, @NotNull a... r11) {
        Intrinsics.checkNotNullParameter(r10, "host");
        Intrinsics.checkNotNullParameter(r11, "tasks");
        i r2 = null;
        com.hiyo.grace.dns.bridge.a.b("LookupLogic", "lookup task size: " + r11.length, null, 4, null);
        StringBuilder r0 = new StringBuilder();
        int r1 = r11.length;
        int r4 = 0;
    L3:
        if (r4 >= r1) goto L17;
        r2 = r11[r4].lookup(r10);
        String r5 = r2.e();
        if (r5 != null) goto L7;
    L10:
        boolean r6 = true;
    L11:
        if (r6 == true) goto L14;
        r0.append(i.f.a(r2.b()) + '[');
        r0.append(r5);
        r0.append("] ");
    L14:
        if (r2.f() == true) goto L17;
        r4 = r4 + 1;
        goto L3
    L7:
        if (r5.length() == 0) goto L10;
        r6 = false;
    L17:
        if (r2 == null) goto L19;
        r2.g(r2.d(), r2.a(), r0.toString());
    L19:
        return r2;
    }
}
