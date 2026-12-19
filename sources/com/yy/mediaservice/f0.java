package com.yy.mediaservice;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.voice.mediav1impl.preload.CdnStreamPreWatcher;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class f0 implements x, com.yy.mediaservice.room.b {

    @NotNull
    public static final a d = null;

    @Nullable
    private com.yy.mediaservice.room.a a;

    @NotNull
    private final ConcurrentHashMap<String, com.yy.mediaservice.room.a> b;

    @NotNull
    private final ConcurrentHashMap<String, c0> c;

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

    public f0() {
        this.b = new ConcurrentHashMap();
        this.c = new ConcurrentHashMap();
    }

    private final c0 b(String r3) {
        com.yy.voice.yyvoicemanager.yyvoicesdk.b r0 = com.yy.voice.yyvoicemanager.yyvoicesdk.b.a;
        if (r0.b() == false) goto L6;
        return new CdnStreamPreWatcher(r3);
    L6:
        if (r0.c() == true) goto L11;
        return null;
    L11:
        return new com.yy.voice.mediav1impl.preload.a(r3);
    }

    @Override // com.yy.mediaservice.x
    @Nullable
    public com.yy.mediaservice.room.a Ji() {
        return this.a;
    }

    @Override // com.yy.mediaservice.room.b
    public synchronized void M7(@NotNull com.yy.mediaservice.room.a r5, int r6) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r5, "room");     // Catch: Throwable -> L32
        String r0 = r5.a();     // Catch: Throwable -> L32
        com.yy.base.logger.m.l("MediaComponent", "onRoomStatusChanged " + r0 + ' ' + r6 + ", mCurRoom: " + this.a, new Object[0]);     // Catch: Throwable -> L32
        com.yy.mediaservice.room.a.C2651a r1 = com.yy.mediaservice.room.a.a8;     // Catch: Throwable -> L32
        if (r6 != r1.a()) goto L13;
        this.c.remove(r0);     // Catch: Throwable -> L32
        this.b.remove(r0);     // Catch: Throwable -> L32
        ((d0) ServiceManagerProxy.getService(d0.class)).ON();     // Catch: Throwable -> L32
        com.yy.mediaservice.room.a r7 = this.a;     // Catch: Throwable -> L32
        if (r7 == null) goto L8;
        String r8 = r7.a();     // Catch: Throwable -> L32
    L10:
        if (Intrinsics.c(r0, r8) == false) goto L30;
        this.a = null;     // Catch: Throwable -> L32
    L30:
        monitor-exit(this);
        return;
    L8:
        r8 = null;
        goto L10
    L13:
        if (r6 != r1.c()) goto L16;
        this.b.remove(r0);     // Catch: Throwable -> L32
        goto L30
    L16:
        if (r6 != r1.d()) goto L19;
        this.a = r5;     // Catch: Throwable -> L32
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.appbase.notify.a.H0, r0));     // Catch: Throwable -> L32
        goto L30
    L19:
        if (r6 != r1.b()) goto L30;
        c0 r9 = this.c.get(r0);     // Catch: Throwable -> L32
        if (r9 == null) goto L24;
        r9.stop();     // Catch: Throwable -> L32
    L24:
        if (com.yy.base.g.f == false) goto L30;
        if (this.b.size() <= 4) goto L30;
        throw new RuntimeException("存在mediaroom实例" + this.b.size() + "个，请检查是否内存泄漏");     // Catch: Throwable -> L32
    L32:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.mediaservice.x
    @Nullable
    public com.yy.mediaservice.room.a SE(@NotNull String r8, boolean r9) {
        Intrinsics.checkNotNullParameter(r8, "cid");
        com.yy.mediaservice.room.a r0 = this.b.get(r8);
        if (r0 != null) goto L7;
        if (r9 == false) goto L8;
        MediaRoom r1 = new MediaRoom(com.yy.appbase.account.b.n(), r8, RtcProviderDef.Thunderbolt, this);
        this.b.put(r8, r1);
        return r1;
    L8:
        return r0;
    L7:
        return r0;
    }

    @Override // com.yy.mediaservice.x
    @NotNull
    public g Vw(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        com.yy.mediaservice.room.a r1 = SE(r3, true);
        Intrinsics.e(r1);
        return new RtcStreamPlayer(r1, r3);
    }

    @Override // com.yy.mediaservice.x
    @Nullable
    public c0 Y8(@NotNull String r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        c0 r0 = this.c.get(r2);
        if (r0 != null) goto L8;
        if (r3 == false) goto L8;
        r0 = b(r2);
        if (r0 == null) goto L8;
        this.c.put(r2, r0);
    L8:
        return r0;
    }

    public final synchronized void c() {
        monitor-enter(this);
        com.yy.mediaservice.room.a r0 = this.a;     // Catch: Throwable -> L8
        if (r0 == null) goto L6;
        r0.exit();     // Catch: Throwable -> L8
        this.b.remove(r0.a());     // Catch: Throwable -> L8
        this.a = null;     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.mediaservice.x
    @NotNull
    public u cv() {
        return new t();
    }
}
