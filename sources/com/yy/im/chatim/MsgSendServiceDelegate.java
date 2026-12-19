package com.yy.im.chatim;

import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.hiyo.im.base.s;
import com.yy.im.protocol.MsgProtocolProxy;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class MsgSendServiceDelegate implements com.yy.hiyo.im.l {

    @NotNull
    private final kotlin.j a;

    @NotNull
    private final kotlin.j b;

    @NotNull
    private final kotlin.j c;

    @NotNull
    private final CopyOnWriteArrayList<kotlin.jvm.functions.n<com.yy.hiyo.im.base.m, ImMessageDBBean, com.yy.hiyo.im.base.d<s>, Boolean>> d;

    public MsgSendServiceDelegate() {
        this.a = kotlin.k.b(MsgSendServiceDelegate$msgModel$2.INSTANCE);
        this.b = kotlin.k.b(new MsgSendServiceDelegate$adapterManager$2(this));
        this.c = kotlin.k.b(MsgSendServiceDelegate$listeners$2.INSTANCE);
        this.d = new CopyOnWriteArrayList();
    }

    public static final /* synthetic */ List b(MsgSendServiceDelegate r0) {
        return r0.l();
    }

    public static final /* synthetic */ e j(MsgSendServiceDelegate r0) {
        return r0.m();
    }

    private final c k() {
        return (c) this.b.getValue();
    }

    private final List<com.yy.hiyo.im.base.e> l() {
        return (List) this.c.getValue();
    }

    private final e m() {
        return (e) this.a.getValue();
    }

    @Override // com.yy.hiyo.im.l
    public void a(@NotNull com.yy.hiyo.im.base.m r5, @Nullable com.yy.hiyo.im.base.d<s> r6) {
        Intrinsics.checkNotNullParameter(r5, "imMsgResParam");
        CopyOnWriteArrayList<kotlin.jvm.functions.n<com.yy.hiyo.im.base.m, ImMessageDBBean, com.yy.hiyo.im.base.d<s>, Boolean>> r0 = this.d;
        if ((r0 instanceof Collection) == true) goto L5;
    L7:
        Iterator<T> r1 = r0.iterator();
    L9:
        if (r1.hasNext() == false) goto L6;
        if (((Boolean) ((kotlin.jvm.functions.n) r1.next()).invoke(r5, null, r6)).booleanValue() == false) goto L9;
        boolean r2 = true;
    L13:
        if (r2 == false) goto L16;
        com.yy.base.logger.m.l("MsgSendServiceDelegate", "sendOldIMHttpMsg: 交给拦截器处理", new Object[0]);
        return;
    L16:
        com.yy.im.chatim.inter.b r3 = k().b((int) CommonExtensionsKt.p(Long.valueOf(r5.c())));
        if (r3 == null) goto L23;
        r3.a(r5, r6);
        return;
    L23:
        return;
    L6:
        r2 = false;
        goto L13
    L5:
        if (r0.isEmpty() == false) goto L7;
        goto L6
    }

    @Override // com.yy.hiyo.im.l
    public void c(@Nullable com.yy.hiyo.im.base.m r4, @Nullable ImMessageDBBean r5, @Nullable com.yy.hiyo.im.base.d<s> r6) {
        CopyOnWriteArrayList<kotlin.jvm.functions.n<com.yy.hiyo.im.base.m, ImMessageDBBean, com.yy.hiyo.im.base.d<s>, Boolean>> r0 = this.d;
        if ((r0 instanceof Collection) == true) goto L5;
    L7:
        Iterator<T> r1 = r0.iterator();
    L9:
        if (r1.hasNext() == false) goto L6;
        if (((Boolean) ((kotlin.jvm.functions.n) r1.next()).invoke(r4, r5, r6)).booleanValue() == false) goto L9;
        boolean r2 = true;
    L13:
        if (r2 == false) goto L16;
        com.yy.base.logger.m.l("MsgSendServiceDelegate", "sendOldIMToDbMsg: 交给拦截器处理", new Object[0]);
        return;
    L16:
        c r3 = k();
        if (r4 == null) goto L19;
        Long r7 = Long.valueOf(r4.c());
    L20:
        com.yy.im.chatim.inter.b r8 = r3.b((int) CommonExtensionsKt.p(r7));
        if (r8 == null) goto L27;
        r8.c(r4, r5, r6);
        return;
    L27:
        return;
    L19:
        r7 = null;
    L6:
        r2 = false;
        goto L13
    L5:
        if (r0.isEmpty() == false) goto L7;
        goto L6
    }

    @Override // com.yy.hiyo.im.l
    public void d(@NotNull kotlin.jvm.functions.n<? super com.yy.hiyo.im.base.m, ? super ImMessageDBBean, ? super com.yy.hiyo.im.base.d<s>, Boolean> r2) {
        Intrinsics.checkNotNullParameter(r2, "interceptor");
        this.d.remove(r2);
    }

    @Override // com.yy.hiyo.im.l
    public void e(@NotNull kotlin.jvm.functions.n<? super com.yy.hiyo.im.base.m, ? super ImMessageDBBean, ? super com.yy.hiyo.im.base.d<s>, Boolean> r2) {
        Intrinsics.checkNotNullParameter(r2, "interceptor");
        this.d.add(r2);
    }

    @Override // com.yy.hiyo.im.l
    public void f(@Nullable ImMessageDBBean r3) {
        c r0 = k();
        if (r3 == null) goto L5;
        Integer r1 = Integer.valueOf(r3.getMsgType());
    L6:
        com.yy.im.chatim.inter.a r2 = r0.a(CommonExtensionsKt.o(r1));
        if (r2 == null) goto L10;
        r2.b(r3);
        return;
    L10:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.im.l
    public void g(@NotNull final com.yy.hiyo.im.base.e r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        com.yy.weight.extensions.k.w(this, new MsgSendServiceDelegate$removeListener$1(this, r2));
    }

    @Override // com.yy.hiyo.im.l
    public void h(@NotNull final com.yy.hiyo.im.base.e r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        com.yy.weight.extensions.k.w(this, new MsgSendServiceDelegate$addListener$1(this, r2));
    }

    @Override // com.yy.hiyo.im.l
    public void i(@Nullable com.yy.hiyo.im.base.m r2, @Nullable com.yy.hiyo.im.base.d<?> r3) {
        MsgProtocolProxy.INSTANCE.revokeMsg(r2, r3);
    }
}
