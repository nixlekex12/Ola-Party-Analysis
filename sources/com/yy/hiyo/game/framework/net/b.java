package com.yy.hiyo.game.framework.net;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.okhttp.g;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements c {

    @NotNull
    private final c a;

    @Nullable
    private com.yy.hiyo.game.framework.net.moitor.a b;

    @Nullable
    private String c;

    public final class a implements d {

        @NotNull
        private final d a;
        final /* synthetic */ b b;

        public a(@NotNull b r2, d r3) {
            Intrinsics.checkNotNullParameter(r3, "cb");
            this.b = r2;
            this.a = r3;
        }

        @Override // com.yy.hiyo.game.framework.net.d
        public void a(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            this.a.a(r2);
            com.yy.hiyo.game.framework.net.moitor.a r0 = b.e(this.b);
            if (r0 == null) goto L6;
            r0.f(r2);
            return;
        }

        @Override // com.yy.hiyo.game.framework.net.d
        public void b(@NotNull String r2, @NotNull com.yy.hiyo.game.framework.net.a r3) {
            Intrinsics.checkNotNullParameter(r2, "selectedProtocol");
            Intrinsics.checkNotNullParameter(r3, "gameWebInfo");
            this.a.b(r2, r3);
            com.yy.hiyo.game.framework.net.moitor.a r4 = b.e(this.b);
            if (r4 == null) goto L6;
            r4.h(r3);
            return;
        }

        @Override // com.yy.hiyo.game.framework.net.d
        public void c(@Nullable String r2, @Nullable Throwable r3, int r4) {
            com.yy.hiyo.game.framework.net.moitor.a r0 = b.e(this.b);
            if (r0 == null) goto L5;
            r0.e(r3, r4);
        L5:
            this.a.c(r2, r3, r4);
        }

        @Override // com.yy.hiyo.game.framework.net.d
        public void d(@Nullable String r2, int r3) {
            this.a.d(r2, r3);
            com.yy.hiyo.game.framework.net.moitor.a r4 = b.e(this.b);
            if (r4 == null) goto L6;
            r4.d(r3);
            return;
        }

        @Override // com.yy.hiyo.game.framework.net.d
        public void e(@NotNull byte[] r2) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            this.a.e(r2);
            com.yy.hiyo.game.framework.net.moitor.a r0 = b.e(this.b);
            if (r0 == null) goto L6;
            r0.g(r2);
            return;
        }
    }

    public b(@NotNull c r2) {
        Intrinsics.checkNotNullParameter(r2, "ws");
        this.a = r2;
    }

    public b(@NotNull com.yy.hiyo.game.framework.net.moitor.a r2, @NotNull c r3) {
        Intrinsics.checkNotNullParameter(r2, "monitor");
        Intrinsics.checkNotNullParameter(r3, "ws");
        this(r3);
        this.b = r2;
    }

    public static final /* synthetic */ com.yy.hiyo.game.framework.net.moitor.a e(b r0) {
        return r0.b;
    }

    @Override // com.yy.hiyo.game.framework.net.c
    public void a(@Nullable byte[] r2) {
        this.a.a(r2);
        com.yy.hiyo.game.framework.net.moitor.a r0 = this.b;
        if (r0 == null) goto L6;
        r0.k(r2);
        return;
    }

    @Override // com.yy.hiyo.game.framework.net.c
    public void b() {
        this.a.b();
    }

    @Override // com.yy.hiyo.game.framework.net.c
    public void c(@NotNull String r8, @NotNull String r9, @NotNull d r10, @NotNull String r11, @NotNull String r12) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r9, "protocols");
        Intrinsics.checkNotNullParameter(r10, "cb");
        Intrinsics.checkNotNullParameter(r11, "roomId");
        Intrinsics.checkNotNullParameter(r12, "gameId");
        com.yy.hiyo.game.framework.net.moitor.a r0 = this.b;
        if (r0 == null) goto L5;
        r0.l(r8);
    L5:
        this.a.c(r8, r9, new a(this, r10), r11, r12);
        this.c = r8;
        g.k(r8);
    }

    @Override // com.yy.hiyo.game.framework.net.c
    public void close() {
        com.yy.hiyo.game.framework.net.moitor.a r0 = this.b;
        if (r0 == null) goto L5;
        r0.i();
    L5:
        this.a.close();
        String r1 = this.c;
        if (r1 == null) goto L9;
        g.Q(r1);
        return;
    }

    @Override // com.yy.hiyo.game.framework.net.c
    public void d(@Nullable String r2) {
        this.a.d(r2);
        com.yy.hiyo.game.framework.net.moitor.a r0 = this.b;
        if (r0 == null) goto L6;
        r0.j(r2);
        return;
    }
}
