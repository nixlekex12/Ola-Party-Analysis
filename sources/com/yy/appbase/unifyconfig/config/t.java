package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.SystemUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class t {

    @SerializedName("version")
    private final int a;

    @SerializedName("country_configs")
    @NotNull
    private final List<u> b;

    /* JADX WARN: Multi-variable type inference failed */
    public t() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }

    public t(int r2, @NotNull List<u> r3) {
        Intrinsics.checkNotNullParameter(r3, "countryConfigs");
        this.a = r2;
        this.b = r3;
    }

    public /* synthetic */ t(int r1, List r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = 0;
    L6:
        if ((r3 & 2) == 0) goto L8;
        r2 = kotlin.collections.r.m();
    L8:
        this(r1, r2);
    }

    public static /* synthetic */ u b(t r0, String r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L8;
        r1 = SystemUtils.e();
        if (r1 != null) goto L8;
        r1 = "";
    L8:
        return r0.a(r1);
    }

    @Nullable
    public final u a(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "userCountry");
        Iterator<T> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Object r1 = r0.next();
        if (kotlin.text.h.z(r5, ((u) r1).a(), true) == false) goto L4;
    L10:
        return (u) r1;
    L8:
        r1 = null;
        goto L10
    }

    public final int c() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof t) == true) goto L8;
        return false;
    L8:
        t r6 = (t) r5;
        if (this.a == r6.a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (this.a * 31) + this.b.hashCode();
    }

    @NotNull
    public String toString() {
        return "AppPolicyConfigData(version=" + this.a + ", countryConfigs=" + this.b + ')';
    }
}
