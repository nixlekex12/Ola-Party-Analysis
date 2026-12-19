package com.yy.hiyo.newchannellist.v5;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.base.event.kvo.list.KvoListHelper;
import com.yy.hiyo.newchannellist.ListTab;
import com.yy.hiyo.newchannellist.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class b implements a {

    @Nullable
    private ListTab a;

    public b() {
    }

    private final void b(long r3, boolean r5, List<? extends l> r6) {
        if (r5 == false) goto L11;
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        Long r4 = Long.valueOf(r3);
        ArrayList r7 = new ArrayList();
        Iterator<T> r8 = r6.iterator();
    L6:
        if (r8.hasNext() == false) goto L10;
        com.yy.appbase.recommend.bean.c r1 = c.a((l) r8.next());
        if (r1 == null) goto L6;
        r7.add(r1);
        goto L6
    L10:
        r0.jp(r5, r4, r7);
        return;
    L11:
        com.yy.hiyo.channel.base.l r9 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        Long r10 = Long.valueOf(r3);
        ArrayList r11 = new ArrayList();
        Iterator<T> r12 = r6.iterator();
    L13:
        if (r12.hasNext() == false) goto L17;
        com.yy.appbase.recommend.bean.c r2 = c.a((l) r12.next());
        if (r2 == null) goto L13;
        r11.add(r2);
        goto L13
    L17:
        r9.Is(r10, r11);
    }

    @KvoMethodAnnotation(name = "totalList", sourceClass = ListTab.class)
    private final void tabTotalListChanged(com.yy.base.event.kvo.b r6) {
        KvoListHelper.KvoListChangeType r0 = KvoListHelper.b(r6);
        Intrinsics.checkNotNullExpressionValue(r0, "getNotifyType(intent)");
        KvoListHelper.a r1 = KvoListHelper.a(r6);
        e r7 = r6.t();
        Intrinsics.checkNotNullExpressionValue(r7, "intent.source<ListTab>()");
        ListTab r8 = (ListTab) r7;
        if (r0 != KvoListHelper.KvoListChangeType.KvoEventArg_Type_Insert) goto L5;
        long r2 = r8.getTabId();
        com.yy.base.event.kvo.list.a<l> r9 = r8.getTotalList();
        int r4 = r1.a;
        List<l> r10 = r9.subList(r4, r1.b + r4);
        Intrinsics.checkNotNullExpressionValue(r10, "tab.totalList.subList(ra….position + range.length)");
        b(r2, true, r10);
        return;
    L5:
        b(r8.getTabId(), false, r8.getTotalList());
    }

    @Override // com.yy.hiyo.newchannellist.v5.a
    public void Bx(@NotNull ListTab r4) {
        Intrinsics.checkNotNullParameter(r4, "tab");
        if (Intrinsics.c(r4, this.a) == false) goto L5;
        return;
    L5:
        ListTab r0 = this.a;
        if (r0 == null) goto L9;
        com.yy.base.event.kvo.a.e(r0, this);
    L9:
        if (r4.isLiveV5() == false) goto L11;
    L14:
        this.a = r4;
        com.yy.base.event.kvo.a.c(r4, this);
        return;
    L11:
        if (r4.isNearByV5() == true) goto L14;
        this.a = null;
        ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).Is(Long.valueOf(r4.getTabId()), r.m());
    }
}
