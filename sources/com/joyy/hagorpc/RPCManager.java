package com.joyy.hagorpc;

import android.content.Context;
import com.joyy.hagorpc.impl.DefaultNetworkDelegate;
import com.joyy.hagorpc.internal.RPCCore;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class RPCManager extends BaseManager {

    @NotNull
    public static final RPCManager d = null;

    @NotNull
    private static final kotlinx.atomicfu.a e = null;

    @Nullable
    private static i f;

    @NotNull
    private static u g;

    @NotNull
    private static final kotlin.j h = null;

    @Metadata
    public static final class a implements b0 {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ byte[] d;

        a(String r1, String r2, String r3, byte[] r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.joyy.hagorpc.b0
        @Nullable
        public RPCPacketV2 a() {
            v.a r0 = RPCCore.a.M(this.a, true);
            String r1 = this.b;
            String r3 = "";
            if (r1 != null) goto L5;
            r1 = "";
        L5:
            v.a r2 = r0.t(r1);
            String r4 = this.c;
            if (r4 == null) goto L9;
            r3 = r4;
        L9:
            v.a r5 = r2.v(r3);
            i r6 = RPCManager.B(RPCManager.d);
            if (r6 == null) goto L12;
            String r7 = r6.e();
        L14:
            if (r7 != null) goto L16;
        L19:
            boolean r8 = true;
        L20:
            if (r8 == true) goto L23;
            HashMap r9 = new HashMap(1);
            r9.put("X-Pcid", ByteString.Companion.encodeUtf8(r7).toByteArray());
            r5.b(r9);
        L23:
            return new RPCPacketV2(r5.a(), 0, this.d);
        L16:
            if (r7.length() == 0) goto L19;
            r8 = false;
            goto L20
        L12:
            r7 = null;
            goto L14
        }

        @Override // com.joyy.hagorpc.b0
        @Nullable
        public String b() {
            return null;
        }

        @Override // com.joyy.hagorpc.b0
        public boolean c() {
            return true;
        }

        @Override // com.joyy.hagorpc.b0
        @NotNull
        public String name() {
            return this.a + '-' + this.b;
        }
    }

    static {
        d = new RPCManager();
        e = kotlinx.atomicfu.b.a(false);
        g = new u(null, null);
        h = kotlin.k.b(RPCManager$mInternalContext$2.INSTANCE);
    }

    private RPCManager() {
    }

    public static final /* synthetic */ i B(RPCManager r0) {
        return r0.F();
    }

    public static final /* synthetic */ u C() {
        return g;
    }

    private final i F() {
        return f;
    }

    public final void D() {
        RPCCore.a.F();
    }

    public final void E() {
        RPCCore.a.G();
    }

    @NotNull
    public final c G() {
        return (c) h.getValue();
    }

    public final synchronized void H(@NotNull i r4, @NotNull u r5) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r4, "dataProvider");     // Catch: Throwable -> L15
        Intrinsics.checkNotNullParameter(r5, "config");     // Catch: Throwable -> L15
        if (e.a(false, true) == false) goto L12;
        f = r4;     // Catch: Throwable -> L15
        u r6 = new u(r5);     // Catch: Throwable -> L15
        g = r6;     // Catch: Throwable -> L15
        Context r7 = r6.a();     // Catch: Throwable -> L15
        if (r7 == null) goto L11;
        m r0 = g.i();     // Catch: Throwable -> L15
        if ((r0 instanceof DefaultNetworkDelegate) == false) goto L10;
        ((DefaultNetworkDelegate) r0).e(r7);     // Catch: Throwable -> L15
    L10:
        com.joyy.hagorpc.internal.a0.a.d(r7);     // Catch: Throwable -> L15
    L11:
        n(G());     // Catch: Throwable -> L15
        h().d(l(), "init");     // Catch: Throwable -> L15
        h().c(l(), "init config: " + r5);     // Catch: Throwable -> L15
    L13:
        monitor-exit(this);
        return;
    L12:
        h().c(l(), "init already");     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    }

    @Override // com.joyy.hagorpc.BaseManager
    @NotNull
    protected e h() {
        return g.f();
    }

    @Override // com.joyy.hagorpc.BaseManager
    @NotNull
    protected b0 p(@NotNull String r2, @Nullable String r3, @Nullable String r4, @NotNull byte[] r5) {
        Intrinsics.checkNotNullParameter(r2, "sname");
        Intrinsics.checkNotNullParameter(r5, "rawData");
        return new a(r2, r3, r4, r5);
    }

    @Override // com.joyy.hagorpc.BaseManager
    @NotNull
    protected b0 q(@NotNull final byte[] r2) {
        Intrinsics.checkNotNullParameter(r2, "rawData");
        return new RPCManager$provideFactory$1(r2);
    }
}
