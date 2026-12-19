package com.hiyo.grace;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class h1<T> implements g<T> {

    @NotNull
    private final RequestAdapter<T> a;
    private boolean b;

    @Nullable
    private String c;

    @Nullable
    private x1<T> d;

    public h1(@NotNull RequestAdapter<T> r2) {
        Intrinsics.checkNotNullParameter(r2, "requestAdapter");
        this.a = r2;
    }

    public static /* synthetic */ void a(h1 r0, h r1) {
        c(r0, r1);
    }

    private final boolean b(Request<T> r1) {
        return com.hiyo.grace.bridge.d.f(r1);
    }

    private static final void c(h1 r3, h r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$callback");
        String r1 = r3.c;
        Intrinsics.e(r1);
        x1<T> r0 = new x1(r1, r3.a);
        r3.d = r0;
        r0.c(r4);
    }

    private final boolean d(Request<T> r4) {
        com.hiyo.grace.singlerequest.strategy.b r0 = this.a.H();
        boolean r1 = false;
        if (r0 != null) goto L6;
        return false;
    L6:
        if (r0.d() == true) goto L8;
    L16:
        this.b = false;
        return false;
    L8:
        if (b(r4) == false) goto L16;
        String r5 = r0.b(r4);
        this.c = r5;
        if (r5 != null) goto L12;
    L13:
        r1 = true;
    L14:
        boolean r6 = !r1;
        this.b = r6;
        return r6;
    L12:
        if (r5.length() != 0) goto L14;
        goto L13
    }

    @Override // com.hiyo.grace.g
    public void cancel() {
        x1<T> r0 = this.d;
        if (r0 == null) goto L6;
        if (r0 == null) goto L8;
        r0.a();
        return;
    L8:
        return;
    L6:
        this.a.cancel();
    }

    @Override // com.hiyo.grace.g
    public void disconnect() {
        x1<T> r0 = this.d;
        if (r0 == null) goto L6;
        if (r0 == null) goto L8;
        r0.b();
        return;
    L8:
        return;
    L6:
        this.a.disconnect();
    }

    @Override // com.hiyo.grace.g
    public void enqueue(@NotNull final h<T> r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        if (d(request()) == false) goto L5;
        this.a.D().m(new g1(this, r3));
        return;
    L5:
        this.a.enqueue(r3);
    }

    @Override // com.hiyo.grace.g
    @Nullable
    public r1<T> execute() throws IOException {
        if (d(request()) == false) goto L6;
        String r1 = this.c;
        Intrinsics.e(r1);
        x1<T> r0 = new x1(r1, this.a);
        this.d = r0;
        return r0.d();
    L6:
        return this.a.execute();
    }

    @Override // com.hiyo.grace.g
    @Nullable
    public p1 getFinalRequestInfo() {
        return this.a.getFinalRequestInfo();
    }

    @Override // com.hiyo.grace.g
    public boolean isCanceled() {
        return this.a.isCanceled();
    }

    @Override // com.hiyo.grace.g
    @NotNull
    public Request<T> request() {
        return this.a.request();
    }
}
