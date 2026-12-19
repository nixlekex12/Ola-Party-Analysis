package com.hiyo.netquality.monitor;

import android.content.Context;
import com.hiyo.grace.i0;
import com.hiyo.grace.n0;
import com.hiyo.grace.v0;
import com.hiyo.netquality.common.NetQualityTask;
import com.hiyo.netquality.detect.NetworkType;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class NetworkQualityStrategy {

    @NotNull
    private final com.hiyo.netquality.api.c a;

    @NotNull
    private NetworkType b;

    @Nullable
    private j c;

    @NotNull
    private com.hiyo.netquality.monitor.helper.a d;

    @NotNull
    private final com.hiyo.netquality.detect.e e;

    @NotNull
    private final f f;

    /* JADX INFO: renamed from: com.hiyo.netquality.monitor.NetworkQualityStrategy$1, reason: invalid class name */
    @Metadata
    static final class AnonymousClass1 extends Lambda implements Function0<Unit> {
        final /* synthetic */ NetworkQualityStrategy this$0;

        AnonymousClass1(NetworkQualityStrategy r1) {
            this.this$0 = r1;
            super(0);
        }

        public static /* synthetic */ void a(NetworkQualityStrategy r0) {
            invoke$lambda$1(r0);
        }

        private static final void invoke$lambda$1(NetworkQualityStrategy r5) {
            Intrinsics.checkNotNullParameter(r5, "this$0");
            com.hiyo.netquality.monitor.helper.c r0 = NetworkQualityStrategy.c(r5).a(NetworkQualityStrategy.b(r5), 0);
            if (r0 == null) goto L6;
            NetworkQualityStrategy.e(r5, r0.b(), j0.j(new Pair[]{o.a("startReason", "error out of limit")}));
            return;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (this.this$0.f() != NetworkType.NET_TYPE_GOOD) goto L5;
        L6:
            NetQualityTask r0 = NetQualityTask.a;
            final NetworkQualityStrategy r1 = this.this$0;
            r0.execute(new h(r1));
            return;
        L5:
            if (this.this$0.f() == NetworkType.NET_TYPE_UNKNOWN) goto L6;
        }
    }

    @Metadata
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[NetworkType.values().length];
            r0[NetworkType.NET_TYPE_GOOD.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r0[NetworkType.NET_TYPE_POOR.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            a = r0;
        }
    }

    @Metadata
    public static final class b implements j {
        final /* synthetic */ NetworkQualityStrategy a;

        b(NetworkQualityStrategy r1) {
            this.a = r1;
        }

        @Override // com.hiyo.netquality.monitor.j
        public void onChange(@NotNull NetworkType r2, @Nullable Map<String, ? extends Object> r3) {
            Intrinsics.checkNotNullParameter(r2, "netType");
            NetworkQualityStrategy.d(this.a, r2, r3);
        }
    }

    public NetworkQualityStrategy(@NotNull com.hiyo.netquality.api.c r3) {
        Intrinsics.checkNotNullParameter(r3, "contextGetter");
        this.a = r3;
        this.b = NetworkType.NET_TYPE_UNKNOWN;
        this.d = new com.hiyo.netquality.monitor.helper.b();
        com.hiyo.netquality.detect.e r0 = new com.hiyo.netquality.detect.e(r3);
        r0.n(new b(this));
        this.e = r0;
        f r1 = new f(r3);
        this.f = r1;
        r1.g(new AnonymousClass1(this));
    }

    public static /* synthetic */ void a(NetworkQualityStrategy r0, NetworkType r1, Map r2) {
        j(r0, r1, r2);
    }

    public static final /* synthetic */ com.hiyo.netquality.api.c b(NetworkQualityStrategy r0) {
        return r0.a;
    }

    public static final /* synthetic */ com.hiyo.netquality.monitor.helper.a c(NetworkQualityStrategy r0) {
        return r0.d;
    }

    public static final /* synthetic */ void d(NetworkQualityStrategy r0, NetworkType r1, Map r2) {
        r0.i(r1, r2);
    }

    public static final /* synthetic */ void e(NetworkQualityStrategy r0, NetworkType r1, Map r2) {
        r0.l(r1, r2);
    }

    private final void i(final NetworkType r3, final Map<String, ? extends Object> r4) {
        NetQualityTask.a.execute(new g(this, r3, r4));
    }

    private static final void j(NetworkQualityStrategy r1, NetworkType r2, Map r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$netType");
        HashMap r0 = new HashMap();
        if (r3 == null) goto L5;
        r0.putAll(r3);
    L5:
        NetworkType r4 = r1.k(r2, r0);
        if (r4 == null) goto L9;
        r1.l(r4, r0);
        return;
    }

    private final NetworkType k(NetworkType r7, Map<String, Object> r8) {
        Context r0 = this.a.appContext();
        int r1 = 2;
        if (r0 == null) goto L12;
        v0 r2 = v0.a;
        if (r2.c(r0) == true) goto L9;
        return NetworkType.NET_TYPE_OFFLINE;
    L9:
        if (r2.b(r0) != 2) goto L12;
        return NetworkType.NET_TYPE_POOR;
    L12:
        boolean r3 = false;
        int r4 = a.a[r7.ordinal()];
        if (r4 == 1) goto L20;
        if (r4 == 2) goto L17;
    L22:
        r1 = -1;
    L23:
        if (r3 == false) goto L33;
        com.hiyo.netquality.monitor.helper.c r9 = this.d.a(this.a, r1);
        if (r9 == null) goto L27;
        Map<String, Object> r5 = r9.a();
    L28:
        if (r5 == null) goto L30;
        r8.putAll(r9.a());
    L30:
        if (r9 != null) goto L32;
        return null;
    L32:
        return r9.b();
    L27:
        r5 = null;
        goto L28
    L33:
        return r7;
    L17:
        if (this.b != NetworkType.NET_TYPE_GOOD) goto L22;
        r3 = true;
        r1 = 1;
        goto L23
    L20:
        if (this.b != NetworkType.NET_TYPE_POOR) goto L22;
        r3 = true;
        goto L23
    }

    private final void l(NetworkType r2, Map<String, ? extends Object> r3) {
        if (this.b == r2) goto L8;
        this.b = r2;
        j r0 = this.c;
        if (r0 == null) goto L9;
        r0.onChange(r2, r3);
        return;
    L9:
        return;
    }

    @NotNull
    public final NetworkType f() {
        return this.b;
    }

    @NotNull
    public final List<n0.a> g() {
        return r.p(new n0.a[]{this.e, this.f});
    }

    @NotNull
    public final i0 h() {
        return this.e.g();
    }

    public final void m(@Nullable j r1) {
        this.c = r1;
    }

    public final void n(@Nullable i r2) {
        this.e.o(r2);
    }
}
