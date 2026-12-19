package com.facebook.login;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class l {

    @NotNull
    public static final a d = null;

    @NotNull
    private final Set<String> a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new a(null);
    }

    @JvmOverloads
    public l(@Nullable Collection<String> r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "nonce");
        this(r2, r3, w.c());
    }

    public /* synthetic */ l(Collection r1, String r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(r2, "randomUUID().toString()");
    L5:
        this(r1, r2);
    }

    public l(@Nullable Collection<String> r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "nonce");
        Intrinsics.checkNotNullParameter(r4, "codeVerifier");
        if (v.a(r3) == true) goto L5;
    L7:
        boolean r0 = false;
    L8:
        if (r0 == false) goto L16;
        if (r2 == null) goto L12;
        HashSet r1 = new HashSet(r2);
    L13:
        r1.add("openid");
        Set<String> r5 = Collections.unmodifiableSet(r1);
        Intrinsics.checkNotNullExpressionValue(r5, "unmodifiableSet(permissions)");
        this.a = r5;
        this.b = r3;
        this.c = r4;
        return;
    L12:
        r1 = new HashSet();
        goto L13
    L16:
        throw new IllegalArgumentException("Failed requirement.".toString());
    L5:
        if (w.d(r4) == false) goto L7;
        r0 = true;
        goto L8
    }

    @NotNull
    public final String a() {
        return this.c;
    }

    @NotNull
    public final String b() {
        return this.b;
    }

    @NotNull
    public final Set<String> c() {
        return this.a;
    }
}
