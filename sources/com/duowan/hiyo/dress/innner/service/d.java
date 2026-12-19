package com.duowan.hiyo.dress.innner.service;

import com.duowan.hiyo.dress.base.bean.DressUpItem;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.utils.x0;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.dressup.DressItem;
import net.ihago.money.api.dressup.Tab;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class d {

    @SourceDebugExtension
    public static final class a<T> implements Comparator {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T r3, T r4) {
            return kotlin.comparisons.a.d(Long.valueOf(((MallItem) r4).getUpTimestamp()), Long.valueOf(((MallItem) r3).getUpTimestamp()));
        }
    }

    @SourceDebugExtension
    public static final class b<T> implements Comparator {
        public b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T r3, T r4) {
            return kotlin.comparisons.a.d(Long.valueOf(((WardrobeItem) r4).getBuyTimeStamp()), Long.valueOf(((WardrobeItem) r3).getBuyTimeStamp()));
        }
    }

    private static final List<SubMallTab> a(List<SubMallTab> r6) {
        List<SubMallTab> r7 = r.X0(r6);
        Iterator r0 = r7.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Object r1 = r0.next();
        if (((SubMallTab) r1).isAll() == false) goto L4;
    L9:
        SubMallTab r2 = (SubMallTab) r1;
        if (r2 == null) goto L22;
        r7.remove(r2);
        r7.add(0, r2);
        ArrayList r3 = new ArrayList();
        Iterator r4 = r7.iterator();
    L13:
        if (r4.hasNext() == false) goto L15;
        r.A(r3, ((SubMallTab) r4.next()).getItems());
        goto L13
    L15:
        HashSet r5 = new HashSet();
        ArrayList r8 = new ArrayList();
        Iterator r9 = r3.iterator();
    L17:
        if (r9.hasNext() == false) goto L21;
        Object r10 = r9.next();
        if (r5.add(((MallBaseItem) r10).getKey()) == false) goto L17;
        r8.add(r10);
        goto L17
    L21:
        r2.setItems(r8);
    L22:
        return r7;
    L8:
        r1 = null;
        goto L9
    }

    @NotNull
    public static final DressUpItem b(@NotNull MallBaseItem r4) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        return new DressUpItem(r4.getKey().b(), r4.getKey().a(), r4.getColor());
    }

    @NotNull
    public static final DressUpItem c(@NotNull DressItem r5) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        Long r1 = r5.id;
        Intrinsics.checkNotNullExpressionValue(r1, "id");
        long r2 = r1.longValue();
        Integer r3 = r5.category;
        Intrinsics.checkNotNullExpressionValue(r3, "category");
        int r4 = r3.intValue();
        String r6 = r5.color;
        Intrinsics.checkNotNullExpressionValue(r6, RemoteMessageConst.Notification.COLOR);
        return new DressUpItem(r2, r4, r6);
    }

    @NotNull
    public static final DressItem d(@NotNull DressUpItem r3) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        return new DressItem(Long.valueOf(r3.getId()), Integer.valueOf(r3.getCategory()), r3.getColor());
    }

    @NotNull
    public static final SubMallTab e(@NotNull Tab r11, int r12, @NotNull TopMallTab r13, boolean r14) {
        Intrinsics.checkNotNullParameter(r11, "<this>");
        Intrinsics.checkNotNullParameter(r13, "topMallTab");
        Long r0 = r11.id;
        if (r0 != null) goto L6;
    L10:
        Long r1 = r11.id;
    L11:
        Intrinsics.checkNotNullExpressionValue(r1, "tabId");
        SubMallTab r10 = new SubMallTab(new c(r1.longValue(), r12), 0, 2, null);
        String r15 = r11.name;
        if (r15 != null) goto L14;
        r15 = "";
    L14:
        r10.setName(r15);
        r10.setTopTab(r13);
        Boolean r16 = r11.is_all;
        Intrinsics.checkNotNullExpressionValue(r16, "is_all");
        r10.setAll(r16.booleanValue());
        if (r10.getName().length() != 0) goto L17;
        boolean r17 = true;
    L18:
        if (r17 == false) goto L23;
        Boolean r18 = r11.is_all;
        Intrinsics.checkNotNullExpressionValue(r18, "is_all");
        if (r18.booleanValue() == false) goto L23;
        String r19 = x0.k(R.string.dress_all_sub_tab_name);
        Intrinsics.checkNotNullExpressionValue(r19, "getString(R.string.dress_all_sub_tab_name)");
        r10.setName(r19);
    L23:
        if (r14 == false) goto L42;
        List<net.ihago.money.api.dressup.MallItem> r110 = r11.mall_items;
        Intrinsics.checkNotNullExpressionValue(r110, "mall_items");
        ArrayList r111 = new ArrayList(r.w(r110, 10));
        Iterator<T> r112 = r110.iterator();
    L26:
        if (r112.hasNext() == false) goto L28;
        net.ihago.money.api.dressup.MallItem r5 = (net.ihago.money.api.dressup.MallItem) r112.next();
        MallItem.a r4 = MallItem.Companion;
        Intrinsics.checkNotNullExpressionValue(r5, "it");
        r111.add(MallItem.a.c(r4, r5, r10, 0, 4, null));
        goto L26
    L28:
        ArrayList r113 = new ArrayList();
        Iterator r114 = r111.iterator();
    L30:
        if (r114.hasNext() == false) goto L47;
        Object r115 = r114.next();
        MallItem r2 = (MallItem) r115;
        if (r2.getUpTimestamp() <= 0) goto L39;
        l.a r6 = l.a;
        if (r6.a() <= 0) goto L39;
        if (r2.getUpTimestamp() < r6.a()) goto L39;
        boolean r3 = false;
    L40:
        if (r3 == false) goto L30;
        r113.add(r115);
    L39:
        r3 = true;
    L47:
        r10.setItems(r113);
        return r10;
    L42:
        List<net.ihago.money.api.dressup.WardrobeItem> r116 = r11.wardrobe_items;
        Intrinsics.checkNotNullExpressionValue(r116, "wardrobe_items");
        ArrayList r117 = new ArrayList(r.w(r116, 10));
        Iterator<T> r118 = r116.iterator();
    L44:
        if (r118.hasNext() == false) goto L46;
        net.ihago.money.api.dressup.WardrobeItem r119 = (net.ihago.money.api.dressup.WardrobeItem) r118.next();
        WardrobeItem.a r7 = WardrobeItem.Companion;
        Intrinsics.checkNotNullExpressionValue(r119, "it");
        r117.add(r7.a(r119, r10));
        goto L44
    L46:
        r113 = r117;
        goto L47
    L17:
        r17 = false;
        goto L18
    L6:
        if (r0.longValue() != 0) goto L10;
        Boolean r8 = r11.is_all;
        Intrinsics.checkNotNullExpressionValue(r8, "is_all");
        if (r8.booleanValue() == false) goto L10;
        r1 = -4L;
        goto L11
    }

    @NotNull
    public static final MallTab f(@NotNull Tab r8, int r9) {
        Intrinsics.checkNotNullParameter(r8, "<this>");
        Long r2 = r8.id;
        Intrinsics.checkNotNullExpressionValue(r2, "id");
        MallTab r0 = new MallTab(new c(r2.longValue(), r9));
        String r1 = r8.name;
        if (r1 != null) goto L5;
        r1 = "";
    L5:
        r0.setName(r1);
        String r3 = r8.icon;
        if (r3 != null) goto L8;
        r3 = "";
    L8:
        r0.setIcon(r3);
        String r4 = r8.icon_select;
        if (r4 != null) goto L11;
        r4 = "";
    L11:
        r0.setIcon_selected(r4);
        List<net.ihago.money.api.dressup.MallItem> r5 = r8.mall_items;
        Intrinsics.checkNotNullExpressionValue(r5, "mall_items");
        if ((!r5.isEmpty()) == false) goto L17;
        List r10 = r.e(new Tab.Builder().id(-1L).icon("").name("").mall_items(r8.mall_items).build());
        ArrayList r6 = new ArrayList(r.w(r10, 10));
        Iterator r11 = r10.iterator();
    L15:
        if (r11.hasNext() == false) goto L21;
        Tab r7 = (Tab) r11.next();
        Intrinsics.checkNotNullExpressionValue(r7, "it");
        r6.add(e(r7, r9, r0, true));
    L21:
        r0.setSubTabs(r6);
        Iterator<T> r12 = r0.getSubTabs().iterator();
    L22:
        Object r13 = null;
        if (r12.hasNext() == false) goto L27;
        Object r14 = r12.next();
        if (((SubMallTab) r14).isAll() == false) goto L22;
    L28:
        SubMallTab r15 = (SubMallTab) r14;
        if (r15 == null) goto L35;
        List<SubMallTab> r16 = r0.getSubTabs();
        ArrayList r17 = new ArrayList();
        Iterator<T> r18 = r16.iterator();
    L32:
        if (r18.hasNext() == false) goto L34;
        r.A(r17, ((SubMallTab) r18.next()).getItems());
        goto L32
    L34:
        r15.setItems(r17);
    L35:
        List<SubMallTab> r19 = a(r0.getSubTabs());
        ArrayList r20 = new ArrayList();
        Iterator<T> r21 = r19.iterator();
    L37:
        if (r21.hasNext() == false) goto L41;
        Object r22 = r21.next();
        if ((!((SubMallTab) r22).getItems().isEmpty()) == false) goto L37;
        r20.add(r22);
        goto L37
    L41:
        r0.setSubTabs(r20);
        Iterator<T> r23 = r0.getSubTabs().iterator();
    L43:
        if (r23.hasNext() == false) goto L47;
        Object r24 = r23.next();
        if (((SubMallTab) r24).isAll() == false) goto L43;
        r13 = r24;
    L47:
        SubMallTab r25 = (SubMallTab) r13;
        if (r25 == null) goto L56;
        List<MallBaseItem> r26 = r25.getItems();
        ArrayList r27 = new ArrayList();
        Iterator<T> r28 = r26.iterator();
    L51:
        if (r28.hasNext() == false) goto L55;
        Object r29 = r28.next();
        if ((r29 instanceof MallItem) == false) goto L51;
        r27.add(r29);
        goto L51
    L55:
        r25.setItems(r.J0(r27, new a()));
    L56:
        return r0;
    L27:
        r14 = null;
        goto L28
    L17:
        List<Tab> r30 = r8.sub_tabs;
        Intrinsics.checkNotNullExpressionValue(r30, "sub_tabs");
        r6 = new ArrayList(r.w(r30, 10));
        Iterator<T> r31 = r30.iterator();
    L19:
        if (r31.hasNext() == false) goto L21;
        Tab r32 = (Tab) r31.next();
        Intrinsics.checkNotNullExpressionValue(r32, "it");
        r6.add(e(r32, r9, r0, true));
        goto L19
    }

    @NotNull
    public static final WardrobeTab g(@NotNull net.ihago.money.api.dressup.WardrobeTab r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        WardrobeTab r0 = new WardrobeTab(r5);
        String r1 = x0.k(R.string.dress_tab_name_me);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.dress_tab_name_me)");
        r0.setName(r1);
        List<Tab> r6 = r4.tabs;
        Intrinsics.checkNotNullExpressionValue(r6, "tabs");
        ArrayList r2 = new ArrayList(r.w(r6, 10));
        Iterator<T> r7 = r6.iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        Tab r3 = (Tab) r7.next();
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        r2.add(e(r3, r5, r0, false));
        goto L4
    L6:
        r0.setSubTabs(a(r2));
        Iterator r8 = r2.iterator();
    L8:
        if (r8.hasNext() == false) goto L12;
        Object r9 = r8.next();
        if (((SubMallTab) r9).isAll() == false) goto L8;
    L13:
        SubMallTab r10 = (SubMallTab) r9;
        if (r10 == null) goto L22;
        List<MallBaseItem> r11 = r10.getItems();
        ArrayList r12 = new ArrayList();
        Iterator<T> r13 = r11.iterator();
    L17:
        if (r13.hasNext() == false) goto L21;
        Object r14 = r13.next();
        if ((r14 instanceof WardrobeItem) == false) goto L17;
        r12.add(r14);
        goto L17
    L21:
        r10.setItems(r.J0(r12, new b()));
    L22:
        return r0;
    L12:
        r9 = null;
        goto L13
    }

    @NotNull
    public static final List<MallTab> h(@Nullable net.ihago.money.api.dressup.MallTab r3, int r4) {
        if (r3 == null) goto L4;
        List<Tab> r5 = r3.tabs;
        Intrinsics.checkNotNullExpressionValue(r5, "tabs");
        ArrayList r0 = new ArrayList(r.w(r5, 10));
        Iterator<T> r6 = r5.iterator();
    L7:
        if (r6.hasNext() == false) goto L9;
        Tab r1 = (Tab) r6.next();
        Intrinsics.checkNotNullExpressionValue(r1, "it");
        r0.add(f(r1, r4));
        goto L7
    L9:
        return r0;
    L4:
        return r.m();
    }
}
