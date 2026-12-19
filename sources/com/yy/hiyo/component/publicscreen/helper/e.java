package com.yy.hiyo.component.publicscreen.helper;

import com.yy.framework.core.a0;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.v0;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.channel.service.entered.EnteredChannel;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class e {

    @NotNull
    public static final e a = null;

    @NotNull
    private static final ConcurrentHashMap<j, com.yy.hiyo.component.publicscreen.bean.c> b = null;

    @NotNull
    private static final a c = null;
    private static boolean d;

    @SourceDebugExtension
    public static final class a implements t {
        a() {
        }

        @Override // com.yy.framework.core.t
        public void notify(@Nullable y r3) {
            boolean r0 = false;
            if (r3 != null) goto L5;
        L7:
            if (r0 == false) goto L21;
            Iterator r4 = e.a().entrySet().iterator();
        L10:
            if (r4.hasNext() == false) goto L14;
            com.yy.hiyo.component.publicscreen.bean.c r1 = (com.yy.hiyo.component.publicscreen.bean.c) ((Map.Entry) r4.next()).getValue();
            if (r1 == null) goto L10;
            r1.e();
            goto L10
        L14:
            e.a().clear();
            return;
        L21:
            return;
        L5:
            if (r3.a != a0.q0) goto L7;
            r0 = true;
            goto L7
        }
    }

    static {
        a = new e();
        b = new ConcurrentHashMap();
        c = new a();
    }

    private e() {
    }

    public static final /* synthetic */ ConcurrentHashMap a() {
        return b;
    }

    public final void b(@NotNull j r4, @NotNull List<? extends BaseImMsg> r5) {
        Intrinsics.checkNotNullParameter(r4, "channel");
        Intrinsics.checkNotNullParameter(r5, "currMsgList");
        EnterParam r0 = r4.v();
        boolean r1 = false;
        if (r0 != null) goto L5;
    L7:
        if (r1 == true) goto L9;
        return;
    L9:
        if (d == true) goto L12;
        d = true;
        z.i().p(a0.q0, c);
    L12:
        if ((r4 instanceof EnteredChannel) == false) goto L14;
        r4 = ((EnteredChannel) r4).g();
    L14:
        ConcurrentHashMap<j, com.yy.hiyo.component.publicscreen.bean.c> r2 = b;
        com.yy.hiyo.component.publicscreen.bean.c r3 = r2.get(r4);
        if (r3 != null) goto L17;
        r3 = new com.yy.hiyo.component.publicscreen.bean.c(r4);
    L17:
        r2.put(r4, r3);
        r3.h(r5);
        return;
    L5:
        if (r0.savingStatesForTeamUp != true) goto L7;
        r1 = true;
        goto L7
    }

    public final void c(@NotNull j r4, @NotNull List<BaseImMsg> r5, @Nullable v0.b r6, @NotNull com.yy.hiyo.channel.cbase.publicscreen.callback.j r7) {
        Intrinsics.checkNotNullParameter(r4, "channel");
        Intrinsics.checkNotNullParameter(r5, "currMsgList");
        Intrinsics.checkNotNullParameter(r7, "publicScreenPresenter");
        if ((r4 instanceof EnteredChannel) == false) goto L5;
        r4 = ((EnteredChannel) r4).g();
    L5:
        ConcurrentHashMap<j, com.yy.hiyo.component.publicscreen.bean.c> r0 = b;
        com.yy.hiyo.component.publicscreen.bean.c r1 = r0.get(r4);
        if (r1 == null) goto L10;
        r5.addAll(r1.f());
        if (r6 == null) goto L10;
        r1.g(r6, r7);
    L10:
        r0.remove(r4);
        if (d == false) goto L14;
        d = false;
        z.i().t(a0.q0, c);
        return;
    }
}
