package com.yy.hiyo.newchannellist.internal;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.newchannellist.ListTab;
import com.yy.hiyo.newchannellist.NewChannelListData;
import com.yy.hiyo.newchannellist.h;
import com.yy.hiyo.newchannellist.l;
import com.yy.hiyo.newchannellist.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class d {

    @NotNull
    private final Function2<ListTab, m, Unit> a;

    @NotNull
    private final com.yy.base.event.kvo.helper.a b;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ d a;
        final /* synthetic */ com.yy.base.event.kvo.b b;
        final /* synthetic */ m c;

        public a(d r1, com.yy.base.event.kvo.b r2, m r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Function2 r0 = d.a(this.a);
            e r1 = this.b.t();
            Intrinsics.checkNotNullExpressionValue(r1, "intent.source()");
            r0.invoke(r1, this.c);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d(@NotNull Function2<? super ListTab, ? super m, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "next");
        this.a = r2;
        com.yy.base.event.kvo.helper.a r3 = new com.yy.base.event.kvo.helper.a(this);
        this.b = r3;
        r3.d(((h) ServiceManagerProxy.getService(h.class)).M());
    }

    public static final /* synthetic */ Function2 a(d r0) {
        return r0.a;
    }

    @KvoMethodAnnotation(name = "totalList", sourceClass = ListTab.class)
    private final void tabTotals(com.yy.base.event.kvo.b r5) {
        com.yy.base.event.kvo.list.a<l> r0 = ((ListTab) r5.t()).getTotalList();
        ArrayList r1 = new ArrayList();
        Iterator<l> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L11;
        l r3 = r2.next();
        if ((r3 instanceof m) == false) goto L8;
        m r4 = (m) r3;
    L9:
        if (r4 == null) goto L4;
        r1.add(r4);
        goto L4
    L8:
        r4 = null;
        goto L9
    L11:
        m r6 = (m) r.j0(r1);
        if (r6 == null) goto L20;
        u.X(new a(this, r5, r6), 0);
        return;
    }

    @KvoMethodAnnotation(name = "tabs", sourceClass = NewChannelListData.class)
    private final void tabs(com.yy.base.event.kvo.b r3) {
        List r4 = (List) r3.o();
        if (r4 != null) goto L5;
        r4 = r.m();
    L5:
        Iterator r5 = r4.iterator();
    L7:
        if (r5.hasNext() == false) goto L11;
        Object r0 = r5.next();
        if (((ListTab) r0).isLiveV5() == false) goto L7;
    L12:
        ListTab r1 = (ListTab) r0;
        if (r1 == null) goto L19;
        this.b.d(r1);
        return;
    L19:
        return;
    L11:
        r0 = null;
        goto L12
    }

    public final void b() {
        this.b.a();
    }
}
