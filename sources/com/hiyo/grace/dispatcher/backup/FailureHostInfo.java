package com.hiyo.grace.dispatcher.backup;

import com.hago.kmmbase.g;
import com.hago.kmmbase.k;
import com.hago.kmmbase.l;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class FailureHostInfo {

    @NotNull
    public static final a h = null;

    @NotNull
    private final String a;

    @NotNull
    private List<Long> b;

    @NotNull
    private final k c;
    private boolean d;

    @Nullable
    private String e;
    private boolean f;

    @NotNull
    private final j g;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        h = new a(null);
    }

    public FailureHostInfo(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "host");
        this.a = r2;
        this.b = new ArrayList();
        this.c = new k();
        this.g = kotlin.k.b(FailureHostInfo$flowRandom$2.INSTANCE);
    }

    public static final /* synthetic */ int a(FailureHostInfo r0) {
        return r0.c();
    }

    public static final /* synthetic */ List b(FailureHostInfo r0) {
        return r0.b;
    }

    private final int c() {
        return ((Number) this.g.getValue()).intValue();
    }

    public final boolean d() {
        return this.d;
    }

    @NotNull
    public final String e() {
        return this.a;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof FailureHostInfo) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.a, ((FailureHostInfo) r4).a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    @Nullable
    public final String f() {
        return this.e;
    }

    public final void g(final long r3) {
        l.b(this.c, null, new FailureHostInfo$initLastHappenTime$1(this, r3), 1, null);
    }

    public final boolean h(@NotNull final e r3, @Nullable final g r4) {
        Intrinsics.checkNotNullParameter(r3, "config");
        return ((Boolean) l.d(this.c, null, new FailureHostInfo$isExceedLimit$1(r3, this, r4), 1, null)).booleanValue();
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public final boolean i() {
        return this.f;
    }

    @Nullable
    public final Long j() {
        return (Long) l.d(this.c, null, new FailureHostInfo$lastHappenTime$1(this), 1, null);
    }

    public final void k(@NotNull final String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
        l.b(this.c, null, new FailureHostInfo$recordFailed$1(this, r4), 1, null);
    }

    public final void l(boolean r1) {
        this.d = r1;
    }

    public final void m(boolean r1) {
        this.f = r1;
    }

    public final void n(@Nullable String r1) {
        this.e = r1;
    }

    @NotNull
    public String toString() {
        return "FailureHostInfo(host='" + this.a + "', happenTimes=" + this.b.size() + ", lastErrorUrl=" + this.e + ", isJudgeBroken=" + this.f + ", flowRandom=" + c() + ')';
    }
}
