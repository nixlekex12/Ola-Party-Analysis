package com.hiyo.grace.dispatcher.backup;

import com.hago.kmmbase.g;
import com.hago.kmmbase.k;
import com.hago.kmmbase.l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class RecoveryHostInfo {

    @NotNull
    public static final a l = null;

    @NotNull
    private final String a;
    private final long b;
    private final int c;
    private final int d;
    private final int e;
    private final int f;

    @Nullable
    private final g g;

    @NotNull
    private final k h;
    private int i;
    private int j;
    private int k;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        l = new a(null);
    }

    public RecoveryHostInfo(@NotNull String r2, long r3, int r5, int r6, int r7, int r8, @Nullable g r9) {
        Intrinsics.checkNotNullParameter(r2, "host");
        this.a = r2;
        this.b = r3;
        this.c = r5;
        this.d = r6;
        this.e = r7;
        this.f = r8;
        this.g = r9;
        this.h = new k();
        this.i = 50;
    }

    public static final /* synthetic */ int a(RecoveryHostInfo r0) {
        return r0.k;
    }

    public static final /* synthetic */ int b(RecoveryHostInfo r0) {
        return r0.j;
    }

    public static final /* synthetic */ void c(RecoveryHostInfo r0, Function1 r1, int r2) {
        r0.p(r1, r2);
    }

    public static final /* synthetic */ void d(RecoveryHostInfo r0, int r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void e(RecoveryHostInfo r0, int r1) {
        r0.j = r1;
    }

    private final void p(Function1<? super Integer, Unit> r4, int r5) {
        g r0 = this.g;
        if (r0 == null) goto L6;
        r0.i("RecoveryHostInfo", "update traffic: " + r5);
    L6:
        if (r5 > 0) goto L8;
        r5 = 0;
    L10:
        this.i = r5;
        r4.invoke(Integer.valueOf(r5));
        return;
    L8:
        if (r5 < 100) goto L10;
        r5 = 100;
        goto L10
    }

    public final int f() {
        return this.f;
    }

    public final int g() {
        return ((Number) l.d(this.h, null, new RecoveryHostInfo$getFailureCount$1(this), 1, null)).intValue();
    }

    public final int h() {
        return this.e;
    }

    public final long i() {
        return this.b;
    }

    @NotNull
    public final String j() {
        return this.a;
    }

    @Nullable
    public final g k() {
        return this.g;
    }

    public final int l() {
        return this.i;
    }

    public final int m() {
        return this.d;
    }

    public final int n() {
        return ((Number) l.d(this.h, null, new RecoveryHostInfo$getSuccessCount$1(this), 1, null)).intValue();
    }

    public final int o() {
        return this.c;
    }

    public final void q(@NotNull final Function1<? super Integer, Unit> r4) {
        Intrinsics.checkNotNullParameter(r4, "onFlowChange");
        l.b(this.h, null, new RecoveryHostInfo$onFail$1(this, r4), 1, null);
    }

    public final void r(@NotNull final Function1<? super Integer, Unit> r4) {
        Intrinsics.checkNotNullParameter(r4, "onFlowChange");
        l.b(this.h, null, new RecoveryHostInfo$onSuccess$1(this, r4), 1, null);
    }

    public final void s(final int r4) {
        l.b(this.h, null, new RecoveryHostInfo$setFailureCount$1(this, r4), 1, null);
    }

    public final void t(int r1) {
        this.i = r1;
    }

    @NotNull
    public String toString() {
        return "RecoveryHostInfo(host='" + this.a + "', successLevel=" + this.c + ", successAmount=" + this.d + ", failureLevel=" + this.e + ", failureAmount=" + this.f + ", recoveryTraffic=" + this.i + ", successCount=" + this.j + ", errorCount=" + this.k + ')';
    }

    public final void u(final int r4) {
        l.b(this.h, null, new RecoveryHostInfo$setSuccessCount$1(this, r4), 1, null);
    }
}
