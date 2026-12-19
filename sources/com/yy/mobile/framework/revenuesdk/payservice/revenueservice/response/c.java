package com.yy.mobile.framework.revenuesdk.payservice.revenueservice.response;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class c implements a {
    private final int a;

    @Nullable
    private final String b;
    private final int c;

    @Nullable
    private final String d;

    @NotNull
    private final RequestState e;

    @Nullable
    private com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a f;

    @Nullable
    private Object g;

    public c(int r2, @Nullable String r3, int r4, @Nullable String r5, @NotNull RequestState r6) {
        Intrinsics.checkNotNullParameter(r6, "requestState");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
    }

    public /* synthetic */ c(int r7, String r8, int r9, String r10, RequestState r11, int r12, DefaultConstructorMarker r13) {
        if ((r12 & 16) == 0) goto L5;
        r11 = RequestState.Success;
    L5:
        this(r7, r8, r9, r10, r11);
    }

    @Override // com.yy.mobile.framework.revenuesdk.payservice.revenueservice.response.a
    @Nullable
    public com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a a() {
        return this.f;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payservice.revenueservice.response.a
    @Nullable
    public Object b() {
        return this.g;
    }

    public final int c() {
        return this.a;
    }

    @Nullable
    public String d() {
        return this.b;
    }

    public final void e(@Nullable Object r1) {
        this.g = r1;
    }

    public final void f(@Nullable com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a r1) {
        this.f = r1;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payservice.revenueservice.response.a
    @Nullable
    public String getMessage() {
        return this.d;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payservice.revenueservice.response.a
    public int getResponseCode() {
        return this.c;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payservice.revenueservice.response.a
    public boolean isSuccess() {
        if (this.c == 1) goto L5;
    L7:
        return false;
    L5:
        if (this.e != RequestState.Success) goto L7;
        return true;
    }
}
