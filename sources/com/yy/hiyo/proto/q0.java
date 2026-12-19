package com.yy.hiyo.proto;

import com.squareup.wire.AndroidMessage;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class q0 {

    @NotNull
    private static final Map<l, Pair<com.yy.hiyo.proto.callback.f<?>, Function1<Object, Unit>>> a = null;

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class a<T> implements com.yy.hiyo.proto.callback.f<T> {
        final /* synthetic */ Function1<T, Unit> a;
        final /* synthetic */ Class<T> b;
        final /* synthetic */ String c;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super T, Unit> r1, Class<T> r2, String r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        /* JADX WARN: Incorrect types in method signature: (TT;)V */
        public void a(@NotNull AndroidMessage r2) {
            Intrinsics.checkNotNullParameter(r2, "notify");
            this.a.invoke(r2);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public boolean g0() {
            return true;
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return this.c;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((AndroidMessage) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public Class<T> zJ() {
            return this.b;
        }
    }

    static {
        a = new LinkedHashMap();
    }

    public static final void a(@NotNull l r5) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        Map<l, Pair<com.yy.hiyo.proto.callback.f<?>, Function1<Object, Unit>>> r0 = a;
        Pair<com.yy.hiyo.proto.callback.f<?>, Function1<Object, Unit>> r1 = r0.get(r5);
        if (r1 == null) goto L8;
        com.yy.hiyo.proto.callback.f<?> r2 = r1.getFirst();
        if (r2 == null) goto L9;
        com.yy.base.logger.m.l("RpcService.Notify", "removeNotifyListener: " + r5, new Object[0]);
        r.o().S(r2);
        Pair<com.yy.hiyo.proto.callback.f<?>, Function1<Object, Unit>> r6 = r0.remove(r5);
        return;
    L9:
        return;
    }

    public static final <T extends AndroidMessage<?, ?>> void b(@NotNull l r7, @NotNull String r8, @NotNull Class<T> r9, @NotNull Function1<? super T, Unit> r10) {
        Intrinsics.checkNotNullParameter(r7, "<this>");
        Intrinsics.checkNotNullParameter(r8, "sName");
        Intrinsics.checkNotNullParameter(r9, "notifyClass");
        Intrinsics.checkNotNullParameter(r10, "listener");
        Map<l, Pair<com.yy.hiyo.proto.callback.f<?>, Function1<Object, Unit>>> r0 = a;
        if (r0.get(r7) == null) goto L5;
        com.yy.base.logger.m.e("RpcService.Notify", new RuntimeException("setNotifyListener: sname " + r8 + ", " + r0.get(r7) + ", already set"));
    L5:
        a(r7);
        com.yy.base.logger.m.l("RpcService.Notify", "setNotifyListener: sname " + r8 + ", " + r7 + ", listener " + r10.hashCode(), new Object[0]);
        a r1 = new a(r10, r9, r8);
        r0.put(r7, kotlin.o.a(r1, (Function1) kotlin.jvm.internal.e0.f(r10, 1)));
        r.o().B(r1);
    }
}
