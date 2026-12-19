package com.hiyo.grace.dispatcher.host;

import com.hago.kmmbase.g;
import com.hiyo.grace.a0;
import com.hiyo.grace.dispatcher.backup.HostBackupService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public abstract class b implements d {

    @NotNull
    private static final a f = null;

    @NotNull
    private final Object a;

    @NotNull
    private final c b;

    @NotNull
    private final a0 c;

    @Nullable
    private final HostBackupService d;

    @NotNull
    private List<? extends f> e;

    @Metadata
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
    }

    public b(@NotNull Object r2, @NotNull c r3, @NotNull a0 r4, @Nullable HostBackupService r5) {
        Intrinsics.checkNotNullParameter(r2, "dispatcherId");
        Intrinsics.checkNotNullParameter(r3, "configProvider");
        Intrinsics.checkNotNullParameter(r4, "graceContext");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r.m();
        g r6 = r4.logger();
        if (r6 == null) goto L6;
        r6.i("HostDispatcher", "init host dispatcher list for " + r2);
        return;
    }

    private final int p() {
        return com.hiyo.grace.common.b.a.a(q());
    }

    private final List<f> r() {
        List<List<com.hiyo.grace.dispatcher.bean.a>> r1 = this.b.a();
        if (r1 != null) goto L5;
        r1 = r.m();
    L5:
        ArrayList r2 = new ArrayList(r1);
        ArrayList r3 = new ArrayList();     // Catch: Exception -> L14
        Iterator r4 = r2.iterator();     // Catch: Exception -> L14
    L8:
        if (r4.hasNext() == false) goto L13;
        List<com.hiyo.grace.dispatcher.bean.a> r5 = (List) r4.next();     // Catch: Exception -> L14
        Object r6 = this.a;     // Catch: Exception -> L14
        Intrinsics.checkNotNullExpressionValue(r5, "it");     // Catch: Exception -> L14
        r3.add(s(r6, r5, p()));     // Catch: Exception -> L14
        g r7 = this.c.logger();     // Catch: Exception -> L14
        if (r7 == null) goto L8;
        r7.i("HostDispatcher", "config iterator normal: " + r.r0(r5, ",", null, null, 0, null, null, 62, null));     // Catch: Exception -> L14
        goto L8
    L13:
        return r3;
    L14:
        e = move-exception;
        g r8 = this.c.logger();
        if (r8 == null) goto L19;
        r8.e("HostDispatcher", "on init config fail", e);
    L19:
        return new ArrayList();
    }

    @Override // com.hiyo.grace.dispatcher.c
    public void a() {
        g r0 = this.c.logger();
        if (r0 == null) goto L5;
        r0.i("HostDispatcher", "config update for " + this.a);
    L5:
        this.e = r();
    }

    @Override // com.hiyo.grace.dispatcher.host.d
    @NotNull
    public com.hiyo.grace.dispatcher.a e(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "originUrl");
        String r0 = com.hiyo.grace.bridge.d.d(r6);
        if (r0 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == true) goto L11;
        Iterator<T> r3 = this.e.iterator();
    L14:
        if (r3.hasNext() == false) goto L18;
        Object r4 = r3.next();
        if (((f) r4).d(r0) == false) goto L14;
    L19:
        f r5 = (f) r4;
        if (r5 == null) goto L25;
        com.hiyo.grace.dispatcher.a r1 = r5.e(r6);
        if (r1 == null) goto L25;
        return r1;
    L25:
        return new com.hiyo.grace.dispatcher.a(r6, false);
    L18:
        r4 = null;
        goto L19
    L11:
        return new com.hiyo.grace.dispatcher.a(r6, false);
    L5:
        if (r0.length() == 0) goto L8;
        r2 = false;
        goto L9
    }

    @Nullable
    protected final f f(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "host");
        Iterator<T> r0 = this.e.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Object r1 = r0.next();
        if (((f) r1).d(r4) == false) goto L4;
    L10:
        return (f) r1;
    L8:
        r1 = null;
        goto L10
    }

    @Override // com.hiyo.grace.dispatcher.host.d
    @NotNull
    public com.hiyo.grace.dispatcher.a g(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "originUrl");
        String r0 = com.hiyo.grace.bridge.d.d(r6);
        if (r0 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == true) goto L11;
        Iterator<T> r3 = this.e.iterator();
    L14:
        if (r3.hasNext() == false) goto L18;
        Object r4 = r3.next();
        if (((f) r4).d(r0) == false) goto L14;
    L19:
        f r5 = (f) r4;
        if (r5 == null) goto L25;
        com.hiyo.grace.dispatcher.a r1 = r5.g(r6);
        if (r1 == null) goto L25;
        return r1;
    L25:
        return new com.hiyo.grace.dispatcher.a(r6, false);
    L18:
        r4 = null;
        goto L19
    L11:
        return new com.hiyo.grace.dispatcher.a(r6, false);
    L5:
        if (r0.length() == 0) goto L8;
        r2 = false;
        goto L9
    }

    @NotNull
    protected final a0 n() {
        return this.c;
    }

    @Nullable
    protected final HostBackupService o() {
        return this.d;
    }

    @NotNull
    protected abstract String q();

    @NotNull
    protected abstract f s(@NotNull Object r1, @NotNull List<com.hiyo.grace.dispatcher.bean.a> r2, int r3);
}
