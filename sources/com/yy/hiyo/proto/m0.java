package com.yy.hiyo.proto;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.hiyo.proto.notify.INotifyInterceptor;
import java.lang.reflect.Type;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class m0<T> implements com.joyy.hagorpc.n, INotifyInterceptor.a {

    @NotNull
    public static final a d = null;

    @NotNull
    private final com.yy.hiyo.proto.notify.b<T> a;

    @Nullable
    private final b b;

    @NotNull
    private final ConcurrentHashMap<String, Type> c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
        boolean a(@NotNull Object r1, @Nullable com.joyy.hagorpc.a0 r2, @NotNull INotifyInterceptor.a r3);
    }

    static {
        d = new a(null);
    }

    public m0(@NotNull com.yy.hiyo.proto.notify.b<T> r2, @Nullable b r3) {
        Intrinsics.checkNotNullParameter(r2, "actualNotify");
        this.a = r2;
        this.b = r3;
        this.c = new ConcurrentHashMap();
    }

    public static /* synthetic */ void d(m0 r0, Object r1, com.yy.hiyo.proto.a.C2251a r2) {
        f(r0, r1, r2);
    }

    private final void e(final T r2, final com.yy.hiyo.proto.a.C2251a r3) {
        Runnable r0 = new l0(this, r2, r3);
        if (this.a.g0() == false) goto L5;
        com.yy.base.taskexecutor.u.W(r0);
        return;
    L5:
        r0.run();
    }

    private static final void f(m0 r1, Object r2, com.yy.hiyo.proto.a.C2251a r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.proto.notify.b<T> r4 = r1.a;
        if ((r4 instanceof com.yy.hiyo.proto.a) == false) goto L5;
        ((com.yy.hiyo.proto.a) r4).a(r2, r3);
        return;
    L5:
        Intrinsics.e(r2);
        r4.u(r2);
    }

    @Override // com.yy.hiyo.proto.notify.INotifyInterceptor.a
    public void a(@Nullable com.joyy.hagorpc.a0 r5, @NotNull AndroidMessage<?, ?> r6) {
        Intrinsics.checkNotNullParameter(r6, "notify");
        com.yy.hiyo.proto.a.C2251a r1 = null;
        if ((r6 instanceof Object) == true) goto L6;
        r6 = null;
    L6:
        if (r6 == null) goto L11;
        if (r5 == null) goto L10;
        r1 = new com.yy.hiyo.proto.a.C2251a();
        r1.a = r5.c();
        r1.b = r5.b();
        r1.c = r5.d();
        r1.d = r5.a().f;
    L10:
        e(r6, r1);
        return;
    L11:
        com.yy.base.logger.m.w("RpcNotifyHandler", "onReplayNotify fail, parseObj is null", new Object[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.joyy.hagorpc.n
    public void b(@NotNull byte[] r7, @Nullable com.joyy.hagorpc.a0 r8) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        com.yy.hiyo.proto.a.C2251a r0 = null;
        if (r8 == null) goto L5;
        String r1 = r8.c();
    L6:
        if (r1 != null) goto L8;
        r1 = "";
    L8:
        Type r2 = this.c.get(r1);
        if (r2 != null) goto L14;
        Type r3 = this.a.zJ();
        if (r3 != null) goto L15;
        r3 = t.b(this.a, com.yy.hiyo.proto.notify.b.class);
    L15:
        if (r2 != null) goto L18;
        if (r3 == null) goto L18;
        this.c.put(r1, r3);
    L18:
        Object r9 = t.l(r3, r7);
        if (r9 != null) goto L22;
        r9 = null;
    L22:
        if (r9 == null) goto L34;
        if (r8 == null) goto L26;
        r0 = new com.yy.hiyo.proto.a.C2251a();
        r0.a = r8.c();
        r0.b = r8.b();
        r0.c = r8.d();
        r0.d = r8.a().f;
    L26:
        if (r8 != null) goto L28;
    L27:
        boolean r4 = false;
    L31:
        if (r4 == true) goto L33;
        e(r9, r0);
        return;
    L33:
        com.yy.base.logger.m.l("RpcNotifyHandler", "onNotify intercept: " + r8, new Object[0]);
        return;
    L28:
        b r5 = this.b;
        if (r5 == null) goto L27;
        r4 = r5.a(r9, r8, this);
        goto L31
    L34:
        com.yy.base.logger.m.w("RpcNotifyHandler", "onNotify fail, parseObj is null", new Object[0]);
        this.c.remove(r1);
        return;
    L14:
        r3 = r2;
        goto L15
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.joyy.hagorpc.n
    public boolean c() {
        return false;
    }
}
