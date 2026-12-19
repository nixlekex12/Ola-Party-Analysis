package com.yy.appbase.abtest;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements k {

    @NotNull
    public static final a b = null;

    @SerializedName("value")
    @Nullable
    private String a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public c(@Nullable String r1) {
        this.a = r1;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if (r4 == null) goto L8;
        Class<?> r2 = r4.getClass();
    L10:
        if (Intrinsics.c(c.class, r2) == true) goto L12;
        return false;
    L12:
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.appbase.abtest.ABV");
        if (Intrinsics.c(this.a, ((c) r4).a) == true) goto L15;
        return false;
    L15:
        return true;
    L8:
        r2 = null;
        goto L10
    }

    public int hashCode() {
        String r0 = this.a;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.hashCode();
    }

    @Override // com.yy.appbase.abtest.k
    public boolean isValid() {
        String r0 = this.a;
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L10:
        return !r1;
    L5:
        if (r0.length() == 0) goto L8;
        r1 = false;
        goto L10
    }

    @NotNull
    public String toString() {
        String r0 = this.a;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }
}
