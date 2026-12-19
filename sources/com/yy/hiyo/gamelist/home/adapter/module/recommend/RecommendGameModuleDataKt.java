package com.yy.hiyo.gamelist.home.adapter.module.recommend;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.gamecard.CommonGameCardItemData;
import common.Page;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.n;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class RecommendGameModuleDataKt {
    @Nullable
    public static final Object a(@NotNull RecommendGameModuleData r7, @NotNull Page r8, @NotNull kotlin.coroutines.c<? super Pair<Page, ? extends List<CommonGameCardItemData>>> r9) {
        if ((r9 instanceof RecommendGameModuleDataKt$loadMoreModule$1) == false) goto L7;
        RecommendGameModuleDataKt$loadMoreModule$1 r0 = (RecommendGameModuleDataKt$loadMoreModule$1) r9;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r10 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L13;
        r8 = (Page) r0.L$1;
        r7 = (RecommendGameModuleData) r0.L$0;
        n.b(r10);
    L17:
        Pair r11 = (Pair) r10;
        Page r4 = (Page) r11.component1();
        List r12 = (List) r11.component2();
        m.l("FTHomePage.Data.RecommendGameModuleData", "loadMoreModule, items size " + r12.size() + ", " + f.a(r8) + " to " + f.a(r4), new Object[0]);
        r7.setPage(r4);
        if (r12.isEmpty() == true) goto L20;
        List<AItemData> r13 = r7.itemList;
        Intrinsics.checkNotNullExpressionValue(r13, "itemList");
        ArrayList r5 = new ArrayList(r.w(r13, 10));
        Iterator<T> r14 = r13.iterator();
    L23:
        if (r14.hasNext() == false) goto L25;
        r5.add(((AItemData) r14.next()).itemId);
        goto L23
    L25:
        Set r15 = r.Z0(r5);
        List<AItemData> r6 = r7.itemList;
        ArrayList r16 = new ArrayList();
        Iterator r17 = r12.iterator();
    L27:
        if (r17.hasNext() == false) goto L31;
        Object r18 = r17.next();
        if ((!r15.contains(((CommonGameCardItemData) r18).itemId)) == false) goto L27;
        r16.add(r18);
        goto L27
    L31:
        r6.addAll(r16);
        Iterator r19 = r12.iterator();
    L33:
        if (r19.hasNext() == false) goto L35;
        ((CommonGameCardItemData) r19.next()).moduleData = r7;
        goto L33
    L35:
        r7.notifyItemDataChange();
        return o.a(r4, r12);
    L20:
        return o.a(r4, r12);
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        n.b(r10);
        b r20 = (b) ServiceManagerProxy.getService(b.class);
        r0.L$0 = r7;
        r0.L$1 = r8;
        r0.label = 1;
        r10 = r20.MF(r8, r0);
        if (r10 != r2) goto L17;
        return r2;
    L7:
        r0 = new RecommendGameModuleDataKt$loadMoreModule$1(r9);
        goto L8
    }

    @Nullable
    public static final Object b(@NotNull RecommendGameModuleData r10, @NotNull kotlin.coroutines.c<? super Pair<Page, ? extends List<CommonGameCardItemData>>> r11) {
        if ((r11 instanceof RecommendGameModuleDataKt$refreshModule$1) == false) goto L7;
        RecommendGameModuleDataKt$refreshModule$1 r0 = (RecommendGameModuleDataKt$refreshModule$1) r11;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r12 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L13;
        r10 = (RecommendGameModuleData) r0.L$0;
        n.b(r12);
    L17:
        Pair r13 = (Pair) r12;
        Page r4 = (Page) r13.component1();
        List r14 = (List) r13.component2();
        m.l("FTHomePage.Data.RecommendGameModuleData", "refreshModule, items size " + r14.size() + ", " + f.a(r10.getPage()) + " to " + f.a(r4), new Object[0]);
        if (r14.isEmpty() == true) goto L20;
        r10.itemList.clear();
        r10.itemList.addAll(r14);
        Iterator r5 = r14.iterator();
    L23:
        if (r5.hasNext() == false) goto L25;
        ((CommonGameCardItemData) r5.next()).moduleData = r10;
        goto L23
    L25:
        r10.notifyItemDataChange();
        r10.setPage(r4);
        return o.a(r4, r14);
    L20:
        return o.a(r4, r14);
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        n.b(r12);
        b r15 = (b) ServiceManagerProxy.getService(b.class);
        Page r6 = new Page(kotlin.coroutines.jvm.internal.a.c(0), kotlin.coroutines.jvm.internal.a.c(0), kotlin.coroutines.jvm.internal.a.c(20), kotlin.coroutines.jvm.internal.a.c(0));
        r0.L$0 = r10;
        r0.label = 1;
        r12 = r15.MF(r6, r0);
        if (r12 != r2) goto L17;
        return r2;
    L7:
        r0 = new RecommendGameModuleDataKt$refreshModule$1(r11);
        goto L8
    }

    public static final void c(@NotNull RecommendGameModuleData r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        Intrinsics.checkNotNullParameter(r5, "token");
        m.l("FTHomePage.Data.RecommendGameModuleData", "parse, updateItemToken " + r5, new Object[0]);
        List<AItemData> r0 = r4.itemList;
        if (r0 != null) goto L5;
        r0 = r.m();
    L5:
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L7:
        if (r2.hasNext() == false) goto L11;
        Object r3 = r2.next();
        if ((r3 instanceof AGameItemData) == false) goto L7;
        r1.add(r3);
        goto L7
    L11:
        Iterator r6 = r1.iterator();
    L13:
        if (r6.hasNext() == false) goto L15;
        ((AGameItemData) r6.next()).recommendToken = r5;
        goto L13
    L15:
        List<AItemData> r7 = r4.moreList;
        if (r7 != null) goto L18;
        r7 = r.m();
    L18:
        ArrayList r8 = new ArrayList();
        Iterator<T> r9 = r7.iterator();
    L20:
        if (r9.hasNext() == false) goto L24;
        Object r10 = r9.next();
        if ((r10 instanceof AGameItemData) == false) goto L20;
        r8.add(r10);
        goto L20
    L24:
        Iterator r11 = r8.iterator();
    L26:
        if (r11.hasNext() == false) goto L28;
        ((AGameItemData) r11.next()).recommendToken = r5;
        goto L26
    }
}
