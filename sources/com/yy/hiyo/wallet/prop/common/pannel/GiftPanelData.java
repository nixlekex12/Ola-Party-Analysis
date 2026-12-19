package com.yy.hiyo.wallet.prop.common.pannel;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.hiyo.wallet.base.action.GiftPanelAction;
import com.yy.hiyo.wallet.base.bean.GiftAdBean;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftExpandInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.param.GiftHandlerParam;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.j0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class GiftPanelData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_current_tab_pos")
    private int currentGiftTabPos;

    @KvoFieldAnnotation(name = "kvo_gift_count_expend")
    private int expendGiftNumStatus;

    @KvoFieldAnnotation(name = "kvo_gift_action_data")
    @Nullable
    private GiftPanelAction giftAction;

    @NotNull
    private final GiftAdBean giftAdData;

    @NotNull
    private final Map<String, w> giftItemPanelList;

    @KvoFieldAnnotation(name = "gifts")
    @NotNull
    private Map<String, ? extends List<? extends GiftItemInfo>> gifts;

    @KvoFieldAnnotation(name = "kvo_jump_type_tab")
    @NotNull
    private String jumpTabType;

    @NotNull
    private final ConcurrentHashMap<String, GiftExpandInfo.GiftPanelTabInfo> mActBannerGiftTabMap;

    @NotNull
    private Map<Integer, ? extends List<? extends com.yy.hiyo.wallet.prop.common.pannel.bean.c>> mCacheAllGiftByPropIdMap;

    @NotNull
    private Map<String, ? extends List<? extends List<? extends com.yy.hiyo.wallet.prop.common.pannel.bean.c>>> mCacheAllGiftByTabMap;

    @NotNull
    private Map<String, com.yy.hiyo.wallet.prop.common.pannel.bean.c> mCachePageSelectGift;

    @KvoFieldAnnotation(name = "kvo_currency_type")
    private int mCurrencyType;

    @Nullable
    private CopyOnWriteArrayList<GiftItemInfo> mGiftList;

    @NotNull
    private List<GiftExpandInfo.GiftPanelTabInfo> mGiftTabList;
    private int mH5SelectPropId;

    @Nullable
    private GiftHandlerParam mHandlerParam;
    private int mPanelFrom;

    @KvoFieldAnnotation(name = "selectItem")
    @Nullable
    private com.yy.hiyo.wallet.prop.common.pannel.bean.c mSelectedGift;

    @KvoFieldAnnotation(name = "kvo_gift_refresh_selected")
    private int refreshSelectGift;

    @KvoFieldAnnotation(name = "kvo_second_pos_update")
    private int secondPosUpdate;

    @KvoFieldAnnotation(name = "selectCount")
    private int selectCount;
    private boolean selectDefaultGift;

    @KvoFieldAnnotation(name = "kvo_type_page_list")
    @NotNull
    private List<? extends com.yy.appbase.data.o> typePageList;
    private boolean userNewUI;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public GiftPanelData() {
        this.mGiftList = new CopyOnWriteArrayList();
        this.mCacheAllGiftByPropIdMap = new ConcurrentHashMap();
        this.mGiftTabList = new ArrayList();
        this.mActBannerGiftTabMap = new ConcurrentHashMap(5);
        this.mCacheAllGiftByTabMap = new ConcurrentHashMap();
        this.giftItemPanelList = new LinkedHashMap();
        this.mCachePageSelectGift = new ConcurrentHashMap();
        this.giftAdData = new GiftAdBean();
        this.typePageList = new com.yy.base.event.kvo.list.a(this, "kvo_type_page_list");
        this.gifts = j0.h();
        this.jumpTabType = "--";
    }

    public static /* synthetic */ void getMPanelFrom$annotations() {
    }

    private final boolean isContains(String r3) {
        Iterator<? extends com.yy.appbase.data.o> r0 = this.typePageList.iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        if (Intrinsics.c(r0.next().a(), r3) == false) goto L4;
        return true;
    L9:
        return false;
    }

    @NotNull
    public final List<GiftExpandInfo.GiftPanelTabInfo> getALlGiftTabList() {
        CopyOnWriteArrayList r0 = new CopyOnWriteArrayList(this.mGiftTabList);
        r0.addAll(this.mActBannerGiftTabMap.values());
        return r0;
    }

    public final int getCurrentGiftTabPos() {
        return this.currentGiftTabPos;
    }

    @NotNull
    public final String getCurrentTabType() {
        if (this.typePageList.isEmpty() == false) goto L5;
    L7:
        return "";
    L5:
        if (this.currentGiftTabPos >= this.typePageList.size()) goto L7;
        return this.typePageList.get(this.currentGiftTabPos).a();
    }

    public final int getExpendGiftNumStatus() {
        return this.expendGiftNumStatus;
    }

    @Nullable
    public final GiftPanelAction getGiftAction() {
        return this.giftAction;
    }

    @NotNull
    public final GiftAdBean getGiftAdData() {
        return this.giftAdData;
    }

    @NotNull
    public final Map<String, w> getGiftItemPanelList() {
        return this.giftItemPanelList;
    }

    @Nullable
    public final List<List<com.yy.hiyo.wallet.prop.common.pannel.bean.c>> getGiftList(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "type");
        if (this.mCacheAllGiftByTabMap.containsKey(r2) == true) goto L5;
        return null;
    L5:
        return (List) this.mCacheAllGiftByTabMap.get(r2);
    }

    @NotNull
    public final Map<String, List<GiftItemInfo>> getGifts() {
        return this.gifts;
    }

    @Nullable
    public final com.yy.hiyo.wallet.prop.common.pannel.bean.c getH5SelectedGift() {
        if (this.mH5SelectPropId <= 0) goto L13;
        com.yy.hiyo.wallet.prop.common.pannel.bean.c r0 = this.mSelectedGift;
        if (r0 == null) goto L13;
        boolean r1 = false;
        if (r0 != null) goto L9;
    L11:
        if (r1 == false) goto L13;
        return this.mSelectedGift;
    L9:
        if (r0.o() != this.mH5SelectPropId) goto L11;
        r1 = true;
    L13:
        return null;
    }

    @NotNull
    public final String getJumpTabType() {
        return this.jumpTabType;
    }

    @NotNull
    public final ConcurrentHashMap<String, GiftExpandInfo.GiftPanelTabInfo> getMActBannerGiftTabMap() {
        return this.mActBannerGiftTabMap;
    }

    @NotNull
    public final Map<Integer, List<com.yy.hiyo.wallet.prop.common.pannel.bean.c>> getMCacheAllGiftByPropIdMap() {
        return this.mCacheAllGiftByPropIdMap;
    }

    @NotNull
    public final Map<String, List<List<com.yy.hiyo.wallet.prop.common.pannel.bean.c>>> getMCacheAllGiftByTabMap() {
        return this.mCacheAllGiftByTabMap;
    }

    @NotNull
    public final Map<String, com.yy.hiyo.wallet.prop.common.pannel.bean.c> getMCachePageSelectGift() {
        return this.mCachePageSelectGift;
    }

    public final int getMCurrencyType() {
        return this.mCurrencyType;
    }

    @Nullable
    public final CopyOnWriteArrayList<GiftItemInfo> getMGiftList() {
        return this.mGiftList;
    }

    @NotNull
    public final List<GiftExpandInfo.GiftPanelTabInfo> getMGiftTabList() {
        return this.mGiftTabList;
    }

    public final int getMH5SelectPropId() {
        return this.mH5SelectPropId;
    }

    @Nullable
    public final GiftHandlerParam getMHandlerParam() {
        return this.mHandlerParam;
    }

    public final int getMPanelFrom() {
        return this.mPanelFrom;
    }

    @Nullable
    public final com.yy.hiyo.wallet.prop.common.pannel.bean.c getMSelectedGift() {
        return this.mSelectedGift;
    }

    public final int getRefreshSelectGift() {
        return this.refreshSelectGift;
    }

    @Nullable
    public final String getRoomId() {
        GiftHandlerParam r0 = this.mHandlerParam;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getRoomId();
    }

    public final int getRoomMode() {
        GiftHandlerParam r0 = this.mHandlerParam;
        if (r0 == null) goto L7;
        com.yy.hiyo.wallet.base.revenue.gift.event.d r1 = r0.getBehavior();
        if (r1 == null) goto L7;
        return r1.l();
    L7:
        return 0;
    }

    public final int getSecondPosUpdate() {
        return this.secondPosUpdate;
    }

    public final int getSecondSelectTabPosition() {
        String r0 = getCurrentTabType();
        w r1 = this.giftItemPanelList.get(r0);
        if (r1 != null) goto L7;
        return -1;
    L7:
        return r1.getCurrentTabPos();
    }

    public final int getSelectCount() {
        return this.selectCount;
    }

    public final boolean getSelectDefaultGift() {
        return this.selectDefaultGift;
    }

    @Nullable
    public final com.yy.hiyo.wallet.prop.common.pannel.bean.c getTypeFirstGift(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "type");
        List<List<com.yy.hiyo.wallet.prop.common.pannel.bean.c>> r3 = getGiftList(r2);
        if (r3 == null) goto L7;
        List r4 = (List) kotlin.collections.r.h0(r3);
        if (r4 == null) goto L7;
        return (com.yy.hiyo.wallet.prop.common.pannel.bean.c) kotlin.collections.r.h0(r4);
    L7:
        return null;
    }

    @NotNull
    public final List<com.yy.appbase.data.o> getTypePageList() {
        return this.typePageList;
    }

    public final boolean getUserNewUI() {
        return this.userNewUI;
    }

    public final boolean isAdTab() {
        com.yy.hiyo.wallet.prop.common.pannel.bean.c r0 = this.mSelectedGift;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.t() != 36) goto L9;
        return true;
    L9:
        return false;
    }

    public final boolean isCrystal() {
        if (this.mCurrencyType != 1826) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean isCurrency() {
        if (this.mCurrencyType != 1805) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean isTabChange(@NotNull List<? extends com.yy.appbase.data.o> r4) {
        Intrinsics.checkNotNullParameter(r4, "pageEntityList");
        if (r4.size() != this.typePageList.size()) goto L15;
        Iterator<? extends com.yy.appbase.data.o> r5 = r4.iterator();
    L6:
        if (r5.hasNext() == false) goto L10;
        if (isContains(r5.next().a()) == true) goto L6;
        return true;
    L10:
        return false;
    L15:
        return true;
    }

    public final boolean isVideo() {
        GiftHandlerParam r0 = this.mHandlerParam;
        if (r0 == null) goto L10;
        com.yy.hiyo.wallet.base.revenue.gift.event.d r1 = r0.getBehavior();
        if (r1 != null) goto L7;
        return false;
    L7:
        if (r1.u() != 2) goto L12;
        return true;
    L12:
        return false;
    L10:
        return false;
    }

    public final void refreshSelectGift() {
        int r0 = this.refreshSelectGift;
        if (r0 <= 10) goto L5;
        setRefreshSelectGift(1);
        return;
    L5:
        setRefreshSelectGift(r0 + 1);
    }

    public final void secondPosUpdate() {
        int r0 = this.secondPosUpdate;
        if (r0 <= 10) goto L5;
        setSecondPosUpdate(1);
        return;
    L5:
        setSecondPosUpdate(r0 + 1);
    }

    public final void setCurrentGiftTabPos(int r2) {
        setValue("kvo_current_tab_pos", Integer.valueOf(r2));
    }

    public final void setExpendGiftNumStatus(int r2) {
        setValue("kvo_gift_count_expend", Integer.valueOf(r2));
    }

    public final void setGiftAction(@Nullable GiftPanelAction r2) {
        setValue("kvo_gift_action_data", r2);
    }

    public final void setGifts(@NotNull Map<String, ? extends List<? extends GiftItemInfo>> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("gifts", r2);
    }

    public final void setJumpTabType(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_jump_type_tab", r2);
    }

    public final void setMCacheAllGiftByPropIdMap(@NotNull Map<Integer, ? extends List<? extends com.yy.hiyo.wallet.prop.common.pannel.bean.c>> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.mCacheAllGiftByPropIdMap = r2;
    }

    public final void setMCacheAllGiftByTabMap(@NotNull Map<String, ? extends List<? extends List<? extends com.yy.hiyo.wallet.prop.common.pannel.bean.c>>> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.mCacheAllGiftByTabMap = r2;
    }

    public final void setMCachePageSelectGift(@NotNull Map<String, com.yy.hiyo.wallet.prop.common.pannel.bean.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.mCachePageSelectGift = r2;
    }

    public final void setMCurrencyType(int r2) {
        setValue("kvo_currency_type", Integer.valueOf(r2));
    }

    public final void setMGiftList(@Nullable CopyOnWriteArrayList<GiftItemInfo> r1) {
        this.mGiftList = r1;
    }

    public final void setMGiftTabList(@NotNull List<GiftExpandInfo.GiftPanelTabInfo> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.mGiftTabList = r2;
    }

    public final void setMH5SelectPropId(int r1) {
        this.mH5SelectPropId = r1;
    }

    public final void setMHandlerParam(@Nullable GiftHandlerParam r1) {
        this.mHandlerParam = r1;
    }

    public final void setMPanelFrom(int r1) {
        this.mPanelFrom = r1;
    }

    public final void setMSelectedGift(@Nullable com.yy.hiyo.wallet.prop.common.pannel.bean.c r4) {
        com.yy.hiyo.wallet.prop.common.pannel.bean.c r0 = this.mSelectedGift;
        int r1 = 1;
        if (r0 == null) goto L6;
        r0.w(true);
    L6:
        setValue("selectItem", r4);
        if (com.yy.appbase.abtest.newab.d.n0.matchB() == false) goto L18;
        if (r4 == null) goto L14;
        GiftItemInfo r5 = r4.f();
        if (r5 == null) goto L14;
        if (r5.getAutoSpread() != true) goto L14;
        boolean r6 = true;
    L15:
        if (r6 == false) goto L18;
        if (this.selectDefaultGift == true) goto L18;
    L19:
        setExpendGiftNumStatus(r1);
        return;
    L14:
        r6 = false;
    L18:
        r1 = 0;
        goto L19
    }

    public final void setRefreshSelectGift(int r2) {
        setValue("kvo_gift_refresh_selected", Integer.valueOf(r2));
    }

    public final void setSecondPosUpdate(int r2) {
        setValue("kvo_second_pos_update", Integer.valueOf(r2));
    }

    public final void setSelectCount(int r2) {
        setValue("selectCount", Integer.valueOf(r2));
    }

    public final void setSelectDefaultGift(boolean r1) {
        this.selectDefaultGift = r1;
    }

    public final void setTypePageList(@NotNull List<? extends com.yy.appbase.data.o> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_type_page_list", r2);
    }

    public final void setUserNewUI(boolean r1) {
        this.userNewUI = r1;
    }

    public final void updateCachePageSelectItem(@Nullable com.yy.hiyo.wallet.prop.common.pannel.bean.c r7) {
        if (r7 != null) goto L4;
        return;
    L4:
        Map<String, com.yy.hiyo.wallet.prop.common.pannel.bean.c> r0 = this.mCachePageSelectGift;
        LinkedHashMap r1 = new LinkedHashMap();
        Iterator<Map.Entry<String, com.yy.hiyo.wallet.prop.common.pannel.bean.c>> r2 = r0.entrySet().iterator();
    L6:
        if (r2.hasNext() == false) goto L16;
        Map.Entry<String, com.yy.hiyo.wallet.prop.common.pannel.bean.c> r3 = r2.next();
        com.yy.hiyo.wallet.prop.common.pannel.bean.c r4 = r3.getValue();
        boolean r5 = false;
        if (r4 == null) goto L14;
        GiftItemInfo r6 = r4.f();
        if (r6 == null) goto L14;
        if (r6.getPropsId() != r7.o()) goto L14;
        r5 = true;
    L14:
        if (r5 == false) goto L6;
        r1.put(r3.getKey(), r3.getValue());
        goto L6
    L16:
        Iterator r8 = r1.entrySet().iterator();
    L18:
        if (r8.hasNext() == false) goto L20;
        Map.Entry r9 = (Map.Entry) r8.next();
        this.mCachePageSelectGift.remove(r9.getKey());
        goto L18
    L20:
        this.mCachePageSelectGift.put(r7.p(), r7);
    }
}
