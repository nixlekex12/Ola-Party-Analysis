package com.hiyo.grace.singlerequest;

import com.hiyo.grace.k0;
import com.hiyo.grace.r1;
import com.hiyo.grace.s1;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.BufferedSource;
import okio.Okio;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class c extends com.hiyo.grace.a {

    @NotNull
    private final r1<?> a;

    @NotNull
    private final s1 b;

    @Metadata
    public static final class a extends s1 {
        final /* synthetic */ c c;
        final /* synthetic */ b d;

        a(c r1, b r2) {
            this.c = r1;
            this.d = r2;
        }

        @Override // com.hiyo.grace.s1
        public long d() {
            s1 r0 = c.l(this.c).j().a();
            Intrinsics.e(r0);
            return r0.d();
        }

        @Override // com.hiyo.grace.s1
        @Nullable
        public k0 e() {
            return c.l(this.c).f();
        }

        @Override // com.hiyo.grace.s1
        @NotNull
        public BufferedSource i() {
            return Okio.buffer(this.d);
        }
    }

    public c(@NotNull r1<?> r2, @NotNull f r3) {
        Intrinsics.checkNotNullParameter(r2, "response");
        Intrinsics.checkNotNullParameter(r3, "datasource");
        this.a = r2;
        b r4 = new b(r3);
        r3.p(r4);
        this.b = new a(this, r4);
    }

    public static final /* synthetic */ r1 l(c r0) {
        return r0.a;
    }

    @Override // com.hiyo.grace.a
    @NotNull
    public s1 a() {
        return this.b;
    }

    @Override // com.hiyo.grace.a
    public void b() throws IOException {
        com.hiyo.grace.common.a.d(this.b);
    }

    @Override // com.hiyo.grace.a
    public int c() {
        return this.a.e();
    }

    @Override // com.hiyo.grace.a
    @Nullable
    public Map<String, List<String>> d() {
        return this.a.j().d();
    }

    @Override // com.hiyo.grace.a
    @Nullable
    public String e(@Nullable String r2) {
        return this.a.j().e(r2);
    }

    @Override // com.hiyo.grace.a
    @Nullable
    public String f(@Nullable String r2, @Nullable String r3) {
        return this.a.j().f(r2, r3);
    }

    @Override // com.hiyo.grace.a
    @Nullable
    public String g() {
        return this.a.j().g();
    }

    @Override // com.hiyo.grace.a
    public boolean h() {
        return this.a.h();
    }

    @Override // com.hiyo.grace.a
    @Nullable
    public String i() {
        return this.a.i();
    }

    @Override // com.hiyo.grace.a
    @NotNull
    public String j() {
        return "local";
    }

    @Override // com.hiyo.grace.a
    @Nullable
    public String k() {
        return null;
    }
}
