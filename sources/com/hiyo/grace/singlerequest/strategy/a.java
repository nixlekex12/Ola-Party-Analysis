package com.hiyo.grace.singlerequest.strategy;

import com.hiyo.grace.Request;
import com.hiyo.grace.d;
import com.hiyo.grace.r1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public class a implements b {
    public a() {
    }

    @Override // com.hiyo.grace.singlerequest.strategy.b
    public int a() {
        return 100;
    }

    @Override // com.hiyo.grace.singlerequest.strategy.b
    @Nullable
    public <T> String b(@NotNull Request<T> r4) {
        Intrinsics.checkNotNullParameter(r4, "request");
        boolean r2 = true;
        if (h.z("GET", r4.G(), true) == false) goto L14;
        String r0 = r4.E("Content-Range");
        if (r0 != null) goto L7;
    L10:
        if (r2 == true) goto L14;
        return null;
    L7:
        if (r0.length() == 0) goto L10;
        r2 = false;
    L14:
        return e(r4);
    }

    @Override // com.hiyo.grace.singlerequest.strategy.b
    public long c(@NotNull Request<?> r1, @Nullable r1<?> r2) {
        Intrinsics.checkNotNullParameter(r1, "request");
        Request.c r3 = r1.D();
        if (r3 == null) goto L5;
        int r4 = r3.group();
    L7:
        if (r4 != 2) goto L9;
    L13:
        return 3000;
    L9:
        if (r4 == 4) goto L13;
        if (r4 == 7) goto L13;
        return 0;
    L5:
        r4 = -1;
        goto L7
    }

    @Override // com.hiyo.grace.singlerequest.strategy.b
    public boolean d() {
        return false;
    }

    @NotNull
    public String e(@NotNull Request<?> r5) {
        Intrinsics.checkNotNullParameter(r5, "request");
        StringBuilder r1 = new StringBuilder(r5.M().toString());
        r1.append("+");
        r1.append(r5.G());
        r1.append("+");
        if (r5.b() == null) goto L9;
        d r6 = r5.b();
        if (r6 == null) goto L7;
        Long r7 = Long.valueOf(r6.a());
    L8:
        r1.append(r7);
    L10:
        String r8 = r1.toString();
        Intrinsics.checkNotNullExpressionValue(r8, "stringBuilder.toString()");
        return r8;
    L7:
        r7 = null;
        goto L8
    L9:
        r1.append("0");
        goto L10
    }
}
