package com.hgrouter.yyuri;

import android.net.Uri;
import com.huawei.hms.framework.common.ContainerUtils;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class c {

    @NotNull
    private final Uri a;

    @Nullable
    private final Object b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;

    @NotNull
    private final String e;

    @NotNull
    private final String f;

    @NotNull
    private final Map<String, String> g;

    public c(@NotNull Uri r2, @Nullable Object r3) {
        Intrinsics.checkNotNullParameter(r2, "uri");
        this.a = r2;
        this.b = r3;
        String r4 = r2.getScheme();
        String r0 = "";
        if (r4 != null) goto L5;
        r4 = "";
    L5:
        this.c = r4;
        String r5 = r2.getHost();
        if (r5 != null) goto L8;
        r5 = "";
    L8:
        this.d = r5;
        String r6 = r2.getPath();
        if (r6 != null) goto L11;
        r6 = "";
    L11:
        this.e = r6;
        String r7 = r2.getQuery();
        if (r7 == null) goto L15;
        r0 = r7;
    L15:
        this.f = r0;
        this.g = e();
    }

    private final Map<String, String> e() {
        LinkedHashMap r0 = new LinkedHashMap();
        Iterator r1 = h.J0(this.f, new String[]{ContainerUtils.FIELD_DELIMITER}, false, 0, 6, null).iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        List r2 = h.J0((String) r1.next(), new String[]{ContainerUtils.KEY_VALUE_DELIMITER}, false, 0, 6, null);
        if (r2.size() != 2) goto L4;
        r0.put(r2.get(0), r2.get(1));
        goto L4
    L8:
        return r0;
    }

    @NotNull
    public final String a() {
        return this.d;
    }

    @NotNull
    public final String b() {
        return this.e;
    }

    @NotNull
    public final String c() {
        return this.c;
    }

    @NotNull
    public final Uri d() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof c) == true) goto L8;
        return false;
    L8:
        c r6 = (c) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        int r0 = this.a.hashCode() * 31;
        Object r1 = this.b;
        if (r1 != null) goto L5;
        int r2 = 0;
    L7:
        return r0 + r2;
    L5:
        r2 = r1.hashCode();
        goto L7
    }

    @NotNull
    public String toString() {
        return "UriData(scheme='" + this.c + "', host='" + this.d + "', path='" + this.e + "', query='" + this.f + "')";
    }
}
