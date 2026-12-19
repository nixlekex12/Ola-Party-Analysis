package com.facebook.login;

import com.facebook.AccessToken;
import com.facebook.AuthenticationToken;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class t {

    @NotNull
    private final AccessToken a;

    @Nullable
    private final AuthenticationToken b;

    @NotNull
    private final Set<String> c;

    @NotNull
    private final Set<String> d;

    @JvmOverloads
    public t(@NotNull AccessToken r2, @Nullable AuthenticationToken r3, @NotNull Set<String> r4, @NotNull Set<String> r5) {
        Intrinsics.checkNotNullParameter(r2, "accessToken");
        Intrinsics.checkNotNullParameter(r4, "recentlyGrantedPermissions");
        Intrinsics.checkNotNullParameter(r5, "recentlyDeniedPermissions");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    @NotNull
    public final AccessToken a() {
        return this.a;
    }

    @NotNull
    public final Set<String> b() {
        return this.c;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof t) == true) goto L8;
        return false;
    L8:
        t r6 = (t) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r6.d) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public int hashCode() {
        int r0 = this.a.hashCode() * 31;
        AuthenticationToken r1 = this.b;
        if (r1 != null) goto L5;
        int r2 = 0;
    L7:
        return ((((r0 + r2) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
    L5:
        r2 = r1.hashCode();
        goto L7
    }

    @NotNull
    public String toString() {
        return "LoginResult(accessToken=" + this.a + ", authenticationToken=" + this.b + ", recentlyGrantedPermissions=" + this.c + ", recentlyDeniedPermissions=" + this.d + ')';
    }
}
