package com.yy.hiyo.im.session.service;

import androidx.lifecycle.LiveData;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.kvomodule.e;
import com.yy.appbase.kvomodule.module.ImModule;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.o;
import com.yy.base.logger.m;
import com.yy.base.utils.s1;
import com.yy.hiyo.im.session.model.ChatSession;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class CheckExpireService implements com.yy.hiyo.im.session.base.c {

    @NotNull
    private static final a a = null;

    @NotNull
    private static final j<Boolean> b = null;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final boolean a() {
            return ((Boolean) CheckExpireService.d().getValue()).booleanValue();
        }
    }

    static {
        a = new a(null);
        b = k.b(CheckExpireService$Companion$isEnable$2.INSTANCE);
    }

    public CheckExpireService() {
    }

    public static /* synthetic */ void b(CheckExpireService r0, ArrayList r1) {
        f(r0, r1);
    }

    public static final /* synthetic */ com.yy.appbase.data.j c(CheckExpireService r0) {
        return r0.i();
    }

    public static final /* synthetic */ j d() {
        return b;
    }

    public static final /* synthetic */ boolean e(CheckExpireService r0, ImMessageDBBean r1, ImMessageDBBean r2) {
        return r0.n(r1, r2);
    }

    private static final void f(CheckExpireService r1, ArrayList r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r1.hq(r2);
    }

    private final void h(LiveData<List<?>> r2, ImMessageDBBean r3, List<? extends ImMessageDBBean> r4, Function1<? super ImMessageDBBean, Unit> r5, Function2<? super ChatSession<?>, ? super ImMessageDBBean, Unit> r6) {
        l(r2, r3, new CheckExpireService$findAndUpdateLastMsg$1(this, r5, r6, r4));
    }

    private final com.yy.appbase.data.j<ImMessageDBBean> i() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L7;
        o r1 = (o) r0.U(o.class);
        if (r1 == null) goto L7;
        com.yy.appbase.data.j r2 = r1.Pk(ImMessageDBBean.class);
    L9:
        if ((r2 instanceof com.yy.appbase.data.j) == true) goto L11;
        return null;
    L11:
        return r2;
    L7:
        r2 = null;
        goto L9
    }

    private final void l(LiveData<List<?>> r5, ImMessageDBBean r6, Function2<? super ChatSession<?>, ? super ImMessageDBBean, Unit> r7) {
        ImMessageDBBean r0 = null;
        if (r5 == null) goto L17;
        List<?> r8 = r5.f();
        if (r8 == null) goto L17;
        Iterator<T> r9 = r8.iterator();
    L8:
        if (r9.hasNext() == false) goto L17;
        Object r1 = r9.next();
        if ((r1 instanceof ChatSession) == true) goto L12;
    L14:
        boolean r2 = false;
    L15:
        if (r2 == false) goto L8;
    L19:
        if ((r1 instanceof ChatSession) == false) goto L21;
        ChatSession r3 = (ChatSession) r1;
    L22:
        if (r3 == null) goto L24;
        Object r10 = r3.q();
    L26:
        if ((r10 instanceof ImMessageDBBean) == false) goto L28;
        r0 = (ImMessageDBBean) r10;
    L28:
        if (r0 != null) goto L30;
        return;
    L30:
        if (n(r0, r6) == false) goto L39;
        r7.invoke(r3, r0);
        return;
    L39:
        return;
    L24:
        r10 = null;
        goto L26
    L21:
        r3 = null;
        goto L22
    L12:
        if (Intrinsics.c(((ChatSession) r1).getSessionId(), r6.getSessionId()) == false) goto L14;
        r2 = true;
    L17:
        r1 = null;
        goto L19
    }

    private final boolean n(ImMessageDBBean r6, ImMessageDBBean r7) {
        if (r6.getSendTime() == r7.getSendTime()) goto L7;
        if (r6.getClientSendTime() == r7.getClientSendTime()) goto L7;
    L11:
        return false;
    L7:
        if (Intrinsics.c(r6.getContent(), r7.getContent()) == false) goto L11;
        if (Intrinsics.c(r6.getSessionId(), r7.getSessionId()) == false) goto L11;
        return true;
    }

    private final void p(List<? extends ImMessageDBBean> r4) {
        m.l("CheckExpireService", "updateChatSession", new Object[0]);
        ImModule r0 = (ImModule) e.i(ImModule.class);
        if (r0 == null) goto L8;
        Iterator<T> r1 = r4.iterator();
    L6:
        if (r1.hasNext() == false) goto L10;
        ImMessageDBBean r2 = (ImMessageDBBean) r1.next();
        t(r0, r2, r4);
        s(r0, r2, r4);
        q(r0, r2, r4);
        goto L6
    L10:
        return;
    }

    private final void q(final ImModule r7, ImMessageDBBean r8, List<? extends ImMessageDBBean> r9) {
        h(r7.u(), r8, r9, new CheckExpireService$updateGamePublicSession$1(r7), new CheckExpireService$updateGamePublicSession$2(r7));
    }

    private final void s(final ImModule r7, ImMessageDBBean r8, List<? extends ImMessageDBBean> r9) {
        h(r7.f0(), r8, r9, new CheckExpireService$updateNormalSession$1(r7), new CheckExpireService$updateNormalSession$2(r7));
    }

    private final void t(final ImModule r7, ImMessageDBBean r8, List<? extends ImMessageDBBean> r9) {
        h(r7.a0(), r8, r9, new CheckExpireService$updateStrangerSession$1(r7), new CheckExpireService$updateStrangerSession$2(r7));
    }

    @Override // com.yy.hiyo.im.session.base.c
    @NotNull
    public ArrayList<ImMessageDBBean> hq(@NotNull ArrayList<ImMessageDBBean> r19) {
        Intrinsics.checkNotNullParameter(r19, "list");
        StringBuilder r1 = new StringBuilder();
        r1.append("filterExpired from size ");
        r1.append(r19.size());
        r1.append(", isEnable ");
        a r2 = a;
        r1.append(r2.a());
        m.l("CheckExpireService", r1.toString(), new Object[0]);
        if (r2.a() == true) goto L5;
        return r19;
    L5:
        long r3 = s1.k();
        if (r3 <= 0) goto L8;
        long r8 = r3;
    L9:
        m.l("CheckExpireService", "now " + r8 + ", server " + r3 + ", server - now: " + (r3 - r8), new Object[0]);
        ArrayList r4 = new ArrayList();
        Iterator<T> r5 = r19.iterator();
    L10:
        boolean r10 = true;
        if (r5.hasNext() == false) goto L22;
        Object r6 = r5.next();
        ImMessageDBBean r11 = (ImMessageDBBean) r6;
        r11.getTtl();
        if (r11.getTtl() > 0) goto L15;
    L19:
        r10 = false;
    L20:
        if (r10 == false) goto L10;
        r4.add(r6);
        goto L10
    L15:
        if (r11.getSendTime() <= 0) goto L19;
        if ((r8 - r11.getSendTime()) <= (((long) r11.getTtl()) * 1000)) goto L19;
    L22:
        List r7 = r.X0(r19);
        m.l("CheckExpireService", "filterExpired expired size: " + r4.size(), new Object[0]);
        if ((!r4.isEmpty()) == false) goto L28;
        m.l("CheckExpireService", "filterExpired remove expired " + r4.size(), new Object[0]);
        p(r4);
        com.yy.appbase.data.j<ImMessageDBBean> r0 = i();
        if (r0 == null) goto L27;
        r0.A(r4);
    L27:
        r7.removeAll(r4);
        m.l("CheckExpireService", "filterExpired final size: " + r7.size(), new Object[0]);
        return new ArrayList(r7);
    L28:
        m.l("CheckExpireService", "filterExpired do nothing", new Object[0]);
        return r19;
    L8:
        r8 = System.currentTimeMillis();
        goto L9
    }

    @Override // com.yy.hiyo.im.session.base.c
    public void lp() {
        StringBuilder r0 = new StringBuilder();
        r0.append("checkExpired isEnable ");
        a r1 = a;
        r0.append(r1.a());
        m.l("CheckExpireService", r0.toString(), new Object[0]);
        if (r1.a() == true) goto L6;
        return;
    L6:
        if (com.yy.appbase.account.b.n() > 0) goto L8;
        return;
    L8:
        m.l("CheckExpireService", "checkExpired begin", new Object[0]);
        com.yy.appbase.data.j<ImMessageDBBean> r2 = i();
        if (r2 == null) goto L12;
        r2.F(new com.yy.hiyo.im.session.service.a(this));
        return;
    }
}
