package com.duowan.hiyo.dress.innner.service;

import com.duowan.hiyo.dress.base.bean.DressUpItem;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.utils.SystemUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.dressup.DressItem;
import net.ihago.money.api.dressup.GetTabsRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressMallCategoryData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;
    private final int category;

    @NotNull
    private Map<c, MallItem> collectItems;

    @NotNull
    private CollectTab collectTab;

    @KvoFieldAnnotation(name = "colors")
    @NotNull
    private Map<Long, String> colors;
    private boolean hadData;

    @NotNull
    private Map<c, MallItem> mallItems;

    @NotNull
    private List<MallTab> mallTabs;

    @NotNull
    private final Map<Long, Long> stocks;

    @KvoFieldAnnotation(name = "tabs")
    @NotNull
    private List<? extends TopMallTab> tabs;
    private final long uid;

    @NotNull
    private Map<c, WardrobeItem> wardrobeItems;

    @NotNull
    private WardrobeTab wardrobeTab;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b<T> implements Comparator {
        public b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T r3, T r4) {
            return kotlin.comparisons.a.d(Long.valueOf(((MallItem) r4).getCollectTs()), Long.valueOf(((MallItem) r3).getCollectTs()));
        }
    }

    static {
        Companion = new a(null);
    }

    public DressMallCategoryData(long r1, int r3) {
        this.uid = r1;
        this.category = r3;
        this.mallItems = j0.h();
        this.wardrobeItems = j0.h();
        this.collectItems = j0.h();
        this.tabs = r.m();
        this.mallTabs = r.m();
        this.wardrobeTab = new WardrobeTab(r3);
        this.collectTab = new CollectTab(r3);
        this.stocks = new LinkedHashMap();
        this.colors = new LinkedHashMap();
    }

    private final List<MallTab> filterMallList(int r10, GetTabsRes r11, Function1<? super MallBaseItem, Unit> r12) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r13 = d.h(r11.mall_tab, r10).iterator();
    L4:
        if (r13.hasNext() == false) goto L19;
        MallTab r1 = (MallTab) r13.next();
        ArrayList r2 = new ArrayList();
        Iterator<T> r3 = r1.getSubTabs().iterator();
    L7:
        if (r3.hasNext() == false) goto L18;
        SubMallTab r4 = (SubMallTab) r3.next();
        ArrayList r5 = new ArrayList();
        Iterator<T> r6 = r4.getItems().iterator();
    L10:
        if (r6.hasNext() == false) goto L15;
        MallBaseItem r7 = (MallBaseItem) r6.next();
        if (needRemove(r7, r11) == true) goto L10;
        r5.add(r7);
        r12.invoke(r7);
        goto L10
    L15:
        if ((!r5.isEmpty()) == false) goto L17;
        r4.setItems(r5);
    L17:
        r2.add(r4);
        goto L7
    L18:
        r1.setSubTabs(r2);
        r0.add(r1);
        goto L4
    L19:
        return r0;
    }

    private final List<TopMallTab> getConfigTabs() {
        ArrayList r0 = new ArrayList();
        r0.add(this.wardrobeTab);
        r0.add(this.collectTab);
        if ((!this.mallItems.isEmpty()) == false) goto L5;
        r0.addAll(this.mallTabs);
    L5:
        return r0;
    }

    private final boolean needRemove(MallBaseItem r3, GetTabsRes r4) {
        if ((r3 instanceof MallItem) == false) goto L10;
        Long r5 = r4.stocks.get(Long.valueOf(r3.getKey().b()));
        if (r5 == null) goto L7;
        long r0 = r5.longValue();
    L9:
        return ((MallItem) r3).needRemove(r0);
    L7:
        r0 = 0;
        goto L9
    L10:
        return false;
    }

    private final void updateBuyState() {
        StringBuilder r0 = new StringBuilder();
        Iterator<Map.Entry<c, WardrobeItem>> r1 = this.wardrobeItems.entrySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L13;
        Map.Entry<c, WardrobeItem> r2 = r1.next();
        MallItem r3 = this.mallItems.get(r2.getKey());
        if (r3 == null) goto L4;
        r3.setBuyed(true);
        if (r2.getValue().getExpireTime() != 0) goto L4;
        if (r3.getValidSeconds() < 0) goto L12;
        r0.append(r2.getKey().toString());
    L12:
        r3.setValidSeconds(0);
        goto L4
    L13:
        com.yy.base.logger.m.l("FTDressMallData", "updateBuyState difGoods: " + r0 + ' ', new Object[0]);
    }

    @NotNull
    public final List<TopMallTab> createMallCategoryTabData(@NotNull GetTabsRes r3) {
        Intrinsics.checkNotNullParameter(r3, "res");
        net.ihago.money.api.dressup.WardrobeTab r0 = r3.wardrobe_tab;
        Intrinsics.checkNotNullExpressionValue(r0, "res.wardrobe_tab");
        setWardrobeTab(d.g(r0, this.category));
        setMallTabs(filterMallList(this.category, r3, DressMallCategoryData$createMallCategoryTabData$mallTabs$1.INSTANCE));
        updateBuyState();
        updateCollectionsTab(null, false);
        return getConfigTabs();
    }

    public final int getCategory() {
        return this.category;
    }

    @NotNull
    public final Map<c, MallItem> getCollectItems() {
        return this.collectItems;
    }

    @NotNull
    public final CollectTab getCollectTab() {
        return this.collectTab;
    }

    @NotNull
    public final Map<Long, String> getColors() {
        return this.colors;
    }

    public final boolean getHadData() {
        return this.hadData;
    }

    @NotNull
    public final Map<c, MallItem> getMallItems() {
        return this.mallItems;
    }

    @NotNull
    public final List<MallTab> getMallTabs() {
        return this.mallTabs;
    }

    @NotNull
    public final Map<Long, Long> getStocks() {
        return this.stocks;
    }

    @NotNull
    public final List<TopMallTab> getTabs() {
        return this.tabs;
    }

    public final long getUid() {
        return this.uid;
    }

    @NotNull
    public final Map<c, WardrobeItem> getWardrobeItems() {
        return this.wardrobeItems;
    }

    @NotNull
    public final WardrobeTab getWardrobeTab() {
        return this.wardrobeTab;
    }

    public final void notifyAllTabsUpdate() {
        setTabs(getConfigTabs());
    }

    public final void parseTabFinish() {
        this.hadData = true;
    }

    public final void setCollectTab(@NotNull CollectTab r7) {
        Intrinsics.checkNotNullParameter(r7, "value");
        this.collectTab = r7;
        List<SubMallTab> r8 = r7.getSubTabs();
        ArrayList r0 = new ArrayList();
        Iterator<T> r9 = r8.iterator();
    L4:
        if (r9.hasNext() == false) goto L6;
        r.A(r0, ((SubMallTab) r9.next()).getItems());
        goto L4
    L6:
        ArrayList r10 = new ArrayList();
        Iterator r1 = r0.iterator();
    L8:
        if (r1.hasNext() == false) goto L12;
        Object r2 = r1.next();
        if ((r2 instanceof MallItem) == false) goto L8;
        r10.add(r2);
        goto L8
    L12:
        LinkedHashMap r3 = new LinkedHashMap(kotlin.ranges.l.c(j0.d(r.w(r10, 10)), 16));
        Iterator r11 = r10.iterator();
    L14:
        if (r11.hasNext() == false) goto L19;
        Object r4 = r11.next();
        MallItem r5 = (MallItem) r4;
        r5.setStock(CommonExtensionsKt.p(this.stocks.get(Long.valueOf(r5.getKey().b()))));
        String r6 = this.colors.get(Long.valueOf(r5.getKey().b()));
        if (r6 != null) goto L18;
        r6 = "";
    L18:
        r5.setColor(r6);
        r3.put(r5.getKey(), r4);
        goto L14
    L19:
        this.collectItems = r3;
    }

    public final void setColors(@NotNull Map<Long, String> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("colors", r2);
    }

    public final void setMallTabs(@NotNull List<MallTab> r7) {
        Intrinsics.checkNotNullParameter(r7, "value");
        this.mallTabs = r7;
        ArrayList r0 = new ArrayList();
        Iterator<T> r8 = r7.iterator();
    L4:
        if (r8.hasNext() == false) goto L6;
        r.A(r0, ((MallTab) r8.next()).getSubTabs());
        goto L4
    L6:
        ArrayList r9 = new ArrayList();
        Iterator r1 = r0.iterator();
    L8:
        if (r1.hasNext() == false) goto L10;
        r.A(r9, ((SubMallTab) r1.next()).getItems());
        goto L8
    L10:
        ArrayList r2 = new ArrayList();
        Iterator r10 = r9.iterator();
    L12:
        if (r10.hasNext() == false) goto L16;
        Object r3 = r10.next();
        if ((r3 instanceof MallItem) == false) goto L12;
        r2.add(r3);
        goto L12
    L16:
        LinkedHashMap r4 = new LinkedHashMap(kotlin.ranges.l.c(j0.d(r.w(r2, 10)), 16));
        Iterator r11 = r2.iterator();
    L18:
        if (r11.hasNext() == false) goto L23;
        Object r5 = r11.next();
        MallItem r6 = (MallItem) r5;
        r6.setStock(CommonExtensionsKt.p(this.stocks.get(Long.valueOf(r6.getKey().b()))));
        String r12 = this.colors.get(Long.valueOf(r6.getKey().b()));
        if (r12 != null) goto L22;
        r12 = "";
    L22:
        r6.setColor(r12);
        r4.put(r6.getKey(), r5);
        goto L18
    L23:
        this.mallItems = r4;
    }

    public final void setTabs(@NotNull List<? extends TopMallTab> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("tabs", r2);
    }

    public final void setWardrobeTab(@NotNull WardrobeTab r7) {
        Intrinsics.checkNotNullParameter(r7, "value");
        this.wardrobeTab = r7;
        List<SubMallTab> r8 = r7.getSubTabs();
        ArrayList r0 = new ArrayList();
        Iterator<T> r9 = r8.iterator();
    L4:
        if (r9.hasNext() == false) goto L6;
        r.A(r0, ((SubMallTab) r9.next()).getItems());
        goto L4
    L6:
        ArrayList r10 = new ArrayList();
        Iterator r1 = r0.iterator();
    L8:
        if (r1.hasNext() == false) goto L12;
        Object r2 = r1.next();
        if ((r2 instanceof WardrobeItem) == false) goto L8;
        r10.add(r2);
        goto L8
    L12:
        LinkedHashMap r3 = new LinkedHashMap(kotlin.ranges.l.c(j0.d(r.w(r10, 10)), 16));
        Iterator r11 = r10.iterator();
    L14:
        if (r11.hasNext() == false) goto L19;
        Object r4 = r11.next();
        WardrobeItem r5 = (WardrobeItem) r4;
        String r6 = this.colors.get(Long.valueOf(r5.getKey().b()));
        if (r6 != null) goto L18;
        r6 = "";
    L18:
        r5.setColor(r6);
        r3.put(r5.getKey(), r4);
        goto L14
    L19:
        this.wardrobeItems = r3;
    }

    public final void updateCollectionsTab(@Nullable List<DressItem> r10, boolean r11) {
        if (r10 == null) goto L27;
        LinkedHashMap r1 = new LinkedHashMap(kotlin.ranges.l.c(j0.d(r.w(r10, 10)), 16));
        Iterator<T> r12 = r10.iterator();
    L5:
        if (r12.hasNext() == false) goto L7;
        Object r0 = r12.next();
        DressItem r2 = (DressItem) r0;
        Long r4 = r2.id;
        Intrinsics.checkNotNullExpressionValue(r4, "it.id");
        long r5 = r4.longValue();
        Integer r3 = r2.category;
        Intrinsics.checkNotNullExpressionValue(r3, "it.category");
        r1.put(new c(r5, r3.intValue()), r0);
        goto L5
    L7:
        Iterator r13 = r1.entrySet().iterator();
    L9:
        if (r13.hasNext() == false) goto L27;
        Map.Entry r6 = (Map.Entry) r13.next();
        MallItem r7 = this.mallItems.get(r6.getKey());
        if (r7 == null) goto L14;
        r7.setCollected(r11);
    L14:
        MallItem r8 = this.collectItems.get(r6.getKey());
        if (r8 == null) goto L18;
        r8.setCollected(r11);
    L18:
        if (r11 == false) goto L9;
        MallItem r9 = this.mallItems.get(r6.getKey());
        if (r9 == null) goto L23;
        r9.setCollectTs(SystemUtils.b());
    L23:
        MallItem r14 = this.collectItems.get(r6.getKey());
        if (r14 == null) goto L9;
        r14.setCollectTs(SystemUtils.b());
    L27:
        Map<c, MallItem> r15 = this.mallItems;
        ArrayList r16 = new ArrayList(r15.size());
        Iterator<Map.Entry<c, MallItem>> r17 = r15.entrySet().iterator();
    L29:
        if (r17.hasNext() == false) goto L31;
        r16.add(r17.next().getValue());
        goto L29
    L31:
        ArrayList r18 = new ArrayList();
        Iterator r19 = r16.iterator();
    L33:
        if (r19.hasNext() == false) goto L37;
        Object r20 = r19.next();
        if (((MallItem) r20).getCollected() == false) goto L33;
        r18.add(r20);
        goto L33
    L37:
        ArrayList r110 = new ArrayList();
        Iterator r111 = r18.iterator();
    L38:
        boolean r21 = false;
        if (r111.hasNext() == false) goto L49;
        Object r22 = r111.next();
        MallItem r23 = (MallItem) r22;
        if (r23.isBuyed() == false) goto L45;
        if (r23.getValidSeconds() <= 0) goto L45;
    L46:
        r21 = true;
    L47:
        if (r21 == false) goto L38;
        r110.add(r22);
    L45:
        if (r23.isBuyed() == true) goto L47;
    L49:
        List r112 = r.J0(r110, new b());
        CollectTab r113 = new CollectTab(this.category);
        r113.setName("Collect");
        if ((!this.collectTab.getSubTabs().isEmpty()) == false) goto L52;
        SubMallTab r24 = this.collectTab.getSubTabs().get(0);
    L53:
        r24.setTopTab(r113);
        ArrayList r25 = new ArrayList();
        Iterator r114 = r112.iterator();
    L55:
        if (r114.hasNext() == false) goto L57;
        r25.add(MallItem.Companion.a((MallItem) r114.next(), r24));
        goto L55
    L57:
        r24.setItems(r25);
        r113.setSubTabs(r.e(r24));
        setCollectTab(r113);
        return;
    L52:
        r24 = new SubMallTab(new c(-1, this.category), 0, 2, null);
        goto L53
    }

    public final void updateColors(@NotNull Map<Long, DressItem> r9) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.FROM);
        Collection<DressItem> r0 = r9.values();
        LinkedHashMap r2 = new LinkedHashMap(kotlin.ranges.l.c(j0.d(r.w(r0, 10)), 16));
        Iterator<T> r1 = r0.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        Object r3 = r1.next();
        DressItem r4 = (DressItem) r3;
        Long r5 = r4.id;
        Intrinsics.checkNotNullExpressionValue(r5, "it.id");
        long r6 = r5.longValue();
        Integer r7 = r4.category;
        Intrinsics.checkNotNullExpressionValue(r7, "it.category");
        r2.put(new c(r6, r7.intValue()), r3);
        goto L4
    L6:
        Iterator r8 = r2.entrySet().iterator();
    L8:
        if (r8.hasNext() == false) goto L17;
        Map.Entry r10 = (Map.Entry) r8.next();
        MallItem r11 = this.mallItems.get(r10.getKey());
        if (r11 == null) goto L13;
        String r12 = ((DressItem) r10.getValue()).color;
        Intrinsics.checkNotNullExpressionValue(r12, "it.value.color");
        r11.setColor(r12);
    L13:
        WardrobeItem r13 = this.wardrobeItems.get(r10.getKey());
        if (r13 == null) goto L8;
        String r14 = ((DressItem) r10.getValue()).color;
        Intrinsics.checkNotNullExpressionValue(r14, "it.value.color");
        r13.setColor(r14);
        goto L8
    L17:
        LinkedHashMap r15 = new LinkedHashMap();
        Iterator<Map.Entry<Long, DressItem>> r16 = r9.entrySet().iterator();
    L19:
        if (r16.hasNext() == false) goto L21;
        Map.Entry<Long, DressItem> r17 = r16.next();
        Long r18 = r17.getKey();
        String r19 = r17.getValue().color;
        Intrinsics.checkNotNullExpressionValue(r19, "it.value.color");
        r15.put(r18, r19);
        goto L19
    L21:
        setColors(r15);
    }

    public final void updateColorsByDressItem(@NotNull List<DressUpItem> r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.FROM);
        Iterator<T> r0 = r7.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        DressUpItem r1 = (DressUpItem) r0.next();
        this.colors.put(Long.valueOf(r1.getId()), r1.getColor());
        goto L4
    L6:
        LinkedHashMap r2 = new LinkedHashMap(kotlin.ranges.l.c(j0.d(r.w(r7, 10)), 16));
        Iterator<T> r8 = r7.iterator();
    L8:
        if (r8.hasNext() == false) goto L10;
        Object r3 = r8.next();
        DressUpItem r4 = (DressUpItem) r3;
        r2.put(new c(r4.getId(), r4.getCategory()), r3);
        goto L8
    L10:
        Iterator r9 = r2.entrySet().iterator();
    L12:
        if (r9.hasNext() == false) goto L21;
        Map.Entry r5 = (Map.Entry) r9.next();
        MallItem r6 = this.mallItems.get(r5.getKey());
        if (r6 == null) goto L17;
        r6.setColor(((DressUpItem) r5.getValue()).getColor());
    L17:
        WardrobeItem r10 = this.wardrobeItems.get(r5.getKey());
        if (r10 == null) goto L12;
        r10.setColor(((DressUpItem) r5.getValue()).getColor());
        goto L12
    }

    public final void updateStocks(@NotNull Map<Long, Long> r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.FROM);
        this.stocks.clear();
        this.stocks.putAll(r5);
        Iterator<T> r0 = this.mallItems.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        MallItem r1 = (MallItem) r0.next();
        r1.setStock(CommonExtensionsKt.p(r5.get(Long.valueOf(r1.getKey().b()))));
        goto L4
    L6:
        Iterator<T> r2 = this.collectItems.values().iterator();
    L8:
        if (r2.hasNext() == false) goto L10;
        MallItem r3 = (MallItem) r2.next();
        r3.setStock(CommonExtensionsKt.p(r5.get(Long.valueOf(r3.getKey().b()))));
        goto L8
    }
}
