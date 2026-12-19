package com.joyy.hagorpc.internal;

import com.hago.kmmbase.PlatformUtils;
import com.joyy.hagorpc.RPCPacketV2;
import com.joyy.hagorpc.birdge.RPCPacketBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class y extends c {
    public y() {
    }

    private final com.joyy.hagorpc.t m(RPCPacketV2 r2, byte[] r3) {
    L6:
        com.joyy.hagorpc.birdge.b.a.b(h(), "get common notice header null");
    L7:
        return null;
    L3:
        if (Intrinsics.c(r2.a.a, "net.ihago.ymicro.srv.ypush") == false) goto L7;
        return RPCPacketBridge.a.b(r3);
    }

    private final d0 n(RPCPacketV2 r10, String r11, long r12, Map<com.joyy.hagorpc.p, ? extends List<? extends com.joyy.hagorpc.n>> r14) {
        if (r14.isEmpty() == false) goto L5;
        return null;
    L5:
        ArrayList r0 = new ArrayList();
        ArrayList r2 = new ArrayList();
        Iterator<Map.Entry<com.joyy.hagorpc.p, ? extends List<? extends com.joyy.hagorpc.n>>> r15 = r14.entrySet().iterator();
    L7:
        if (r15.hasNext() == false) goto L18;
        Map.Entry<com.joyy.hagorpc.p, ? extends List<? extends com.joyy.hagorpc.n>> r3 = r15.next();
        com.joyy.hagorpc.p r4 = r3.getKey();
        List<? extends com.joyy.hagorpc.n> r5 = r3.getValue();
        if (r4.a(r11, r12) == false) goto L7;
        Iterator<T> r6 = r5.iterator();
    L12:
        if (r6.hasNext() == false) goto L7;
        com.joyy.hagorpc.n r7 = (com.joyy.hagorpc.n) r6.next();
        if (r7.c() == true) goto L15;
        r2.add(r7);
        goto L12
    L15:
        r0.add(r7);
        goto L12
    L18:
        if ((!r0.isEmpty()) == false) goto L20;
    L23:
        d0 r16 = d0.e.a();
        com.joyy.hagorpc.v r8 = r10.a;
        r16.f(new com.joyy.hagorpc.a0(r11, r8.g, r12, r8));
        r16.i(r0);
        r16.h(r2);
        return r16;
    L20:
        if ((!r2.isEmpty()) == true) goto L23;
        return null;
    }

    @Override // com.joyy.hagorpc.internal.c
    @NotNull
    public List<d0> c(@NotNull com.joyy.hagorpc.z r9, @NotNull Map<com.joyy.hagorpc.p, ? extends List<? extends com.joyy.hagorpc.n>> r10) {
        Intrinsics.checkNotNullParameter(r9, "bundle");
        Intrinsics.checkNotNullParameter(r10, "observerMap");
        ArrayList r0 = new ArrayList();
        d0 r1 = n(r9.c(), r9.c().a.a, r9.c().b, r10);     // Catch: Exception -> L18
        if (r1 == null) goto L7;
        r1.g(r9.b());     // Catch: Exception -> L18
        r0.add(r1);     // Catch: Exception -> L18
    L7:
        if (PlatformUtils.a.d() == true) goto L14;
        com.joyy.hagorpc.t r2 = m(r9.c(), r9.b());     // Catch: Exception -> L18
        if (r2 == null) goto L14;
        d0 r11 = n(r9.c(), r2.b(), r2.c(), r10);     // Catch: Exception -> L18
        if (r11 == null) goto L14;
        r11.g(r2.a());     // Catch: Exception -> L18
        r0.add(r11);     // Catch: Exception -> L18
    L14:
        if ((!r0.isEmpty()) == false) goto L16;
        com.joyy.hagorpc.birdge.b.a.a(h(), "find action bundle: " + r9 + ", actionList: " + r0);     // Catch: Exception -> L18
    L19:
        return r0;
    L16:
        com.joyy.hagorpc.birdge.b.a.d(h(), "find action list empty, bundle: " + r9);     // Catch: Exception -> L18
    L18:
        com.joyy.hagorpc.birdge.b.a.b(h(), "find action error, bundle: " + r9);
        goto L19
    }

    @Override // com.joyy.hagorpc.internal.c
    @NotNull
    public String h() {
        return "RPCDispatcher";
    }
}
