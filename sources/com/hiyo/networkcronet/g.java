package com.hiyo.networkcronet;

import com.hiyo.grace.r0;
import com.hiyo.grace.r1;
import com.hiyo.grace.s1;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.j0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class g implements f0.a {

    @NotNull
    public static final a c = null;

    @NotNull
    private final r0.a a;

    @NotNull
    private final com.hiyo.netlibbase.l b;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public static final class b extends com.hiyo.grace.a {
        final /* synthetic */ g a;
        final /* synthetic */ Throwable b;

        b(g r1, Throwable r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.hiyo.grace.a
        @Nullable
        public s1 a() {
            return null;
        }

        @Override // com.hiyo.grace.a
        public void b() {
        }

        @Override // com.hiyo.grace.a
        public int c() {
            return com.hiyo.networkcronet.impl.f.a.a(this.b);
        }

        @Override // com.hiyo.grace.a
        @Nullable
        public Map<String, List<String>> d() {
            return j0.h();
        }

        @Override // com.hiyo.grace.a
        @Nullable
        public String e(@Nullable String r1) {
            return null;
        }

        @Override // com.hiyo.grace.a
        @Nullable
        public String f(@Nullable String r1, @Nullable String r2) {
            return r2;
        }

        @Override // com.hiyo.grace.a
        @Nullable
        public String g() {
            return null;
        }

        @Override // com.hiyo.grace.a
        public boolean h() {
            return false;
        }

        @Override // com.hiyo.grace.a
        @Nullable
        public String i() {
            return null;
        }

        @Override // com.hiyo.grace.a
        @NotNull
        public String j() {
            return g.g(this.a).h();
        }

        @Override // com.hiyo.grace.a
        @Nullable
        public String k() {
            return null;
        }
    }

    static {
        c = new a(null);
    }

    public g(@NotNull r0.a r2, @NotNull com.hiyo.netlibbase.l r3) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        Intrinsics.checkNotNullParameter(r3, "mHandler");
        this.a = r2;
        this.b = r3;
    }

    public static final /* synthetic */ r0.a g(g r0) {
        return r0.a;
    }

    private final r1<?> h(f0.b r5, Throwable r6) {
        if (r5 == null) goto L7;
        this.a.d("CronetWebSocketListener", "websocket response code: " + r5.a() + ", responseTime: " + r5.d() + ", ip:" + r5.c() + ", header: " + r5.b());
        return r1.g.c(null, new f(r5));
    L7:
        return r1.g.c(null, new b(this, r6));
    }

    static /* synthetic */ r1 i(g r0, f0.b r1, Throwable r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = null;
    L6:
        return r0.h(r1, r2);
    }

    @Override // org.chromium.net.f0.a
    public void a(@NotNull f0 r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "webSocket");
        Intrinsics.checkNotNullParameter(r3, "text");
        this.b.o(r3);
    }

    @Override // org.chromium.net.f0.a
    public void b(@NotNull f0 r2, @NotNull byte[] r3) {
        Intrinsics.checkNotNullParameter(r2, "webSocket");
        Intrinsics.checkNotNullParameter(r3, "bytes");
        this.b.p(r3);
    }

    @Override // org.chromium.net.f0.a
    public void c(@NotNull f0 r2, int r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "webSocket");
        Intrinsics.checkNotNullParameter(r4, "reason");
        this.b.l(null, r3, r4);
    }

    @Override // org.chromium.net.f0.a
    public void d(@NotNull f0 r2, int r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "webSocket");
        Intrinsics.checkNotNullParameter(r4, "reason");
        this.b.j(null, r3, r4);
    }

    @Override // org.chromium.net.f0.a
    public void e(@NotNull f0 r3, @Nullable f0.b r4) {
        Intrinsics.checkNotNullParameter(r3, "webSocket");
        this.b.q(i(this, r4, null, 2, null));
    }

    @Override // org.chromium.net.f0.a
    public void f(@NotNull f0 r2, @NotNull Throwable r3, @Nullable f0.b r4) {
        Intrinsics.checkNotNullParameter(r2, "webSocket");
        Intrinsics.checkNotNullParameter(r3, "throwable");
        com.hiyo.netlibbase.a r5 = com.hiyo.netlibbase.a.a;
        if (r4 == null) goto L5;
        int r0 = r4.a();
    L6:
        int r6 = r5.a(r0);
        this.b.m(h(r4, r3), r6, r3);
        return;
    L5:
        r0 = com.hiyo.networkcronet.impl.f.a.a(r3);
        goto L6
    }
}
