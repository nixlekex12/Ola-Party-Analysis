package com.duowan.hiyo.dress.innner.business.page.bean;

import com.duowan.hiyo.dress.base.bean.DressCustomizationOperationInfo;
import com.duowan.hiyo.dress.base.bean.DressUpListInfo;
import com.duowan.hiyo.dress.innner.business.shopcart.data.b;
import com.duowan.hiyo.dress.innner.service.DressMallCategoryData;
import com.duowan.hiyo.dress.innner.service.ItemUiState;
import com.duowan.hiyo.dress.innner.service.MallBaseItem;
import com.duowan.hiyo.dress.innner.service.SubMallTab;
import com.duowan.hiyo.dress.innner.service.TabUiState;
import com.duowan.hiyo.dress.innner.service.c;
import com.duowan.hiyo.dress.innner.service.h;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import commodity.CommodityType;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.dressup.DressItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class DressPageData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_can_back")
    private boolean canBack;

    @KvoFieldAnnotation(name = "kvo_can_face_back")
    private boolean canFaceBack;

    @KvoFieldAnnotation(name = "kvo_can_face_recover")
    private boolean canFaceRecover;

    @KvoFieldAnnotation(name = "kvo_can_recover")
    private boolean canRecover;

    @KvoFieldAnnotation(name = "kvo_curSelectedCategory")
    private int curSelectedCategory;

    @KvoFieldAnnotation(name = "kvo_gender")
    private int gender;

    @KvoFieldAnnotation(name = "kvo_lastClickItem")
    @Nullable
    private MallBaseItem lastSelectItem;

    @NotNull
    private final h mallUiData;

    @NotNull
    private final OperateStep<DressCustomizationOperationInfo> operateFaceStep;

    @NotNull
    private final OperateStep<DressUpListInfo> operateStep;

    @NotNull
    private final b shoppingCartListData;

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

    public DressPageData(long r2, @NotNull com.duowan.hiyo.dress.innner.business.shopcart.data.a r4) {
        Intrinsics.checkNotNullParameter(r4, "shoppingCartInterceptor");
        this.mallUiData = new h(r2);
        this.shoppingCartListData = new b(r4);
        this.curSelectedCategory = CommodityType.CommodityTypePersonalDecorate.getValue();
        this.operateStep = new OperateStep(0, 1, null);
        this.operateFaceStep = new OperateStep(100);
    }

    public final boolean getCanBack() {
        return this.canBack;
    }

    public final boolean getCanFaceBack() {
        return this.canFaceBack;
    }

    public final boolean getCanFaceRecover() {
        return this.canFaceRecover;
    }

    public final boolean getCanRecover() {
        return this.canRecover;
    }

    public final int getCurSelectedCategory() {
        return this.curSelectedCategory;
    }

    public final int getGender() {
        return this.gender;
    }

    @NotNull
    public final ItemUiState getItemUiState(@NotNull c r2) {
        Intrinsics.checkNotNullParameter(r2, "id");
        return this.mallUiData.b(r2);
    }

    @Nullable
    public final MallBaseItem getLastSelectItem() {
        return this.lastSelectItem;
    }

    @NotNull
    public final DressMallCategoryData getMallData() {
        return this.mallUiData.e(this.curSelectedCategory);
    }

    @NotNull
    public final h getMallUiData() {
        return this.mallUiData;
    }

    @NotNull
    public final OperateStep<DressCustomizationOperationInfo> getOperateFaceStep() {
        return this.operateFaceStep;
    }

    @NotNull
    public final OperateStep<DressUpListInfo> getOperateStep() {
        return this.operateStep;
    }

    @NotNull
    public final b getShoppingCartListData() {
        return this.shoppingCartListData;
    }

    @NotNull
    public final TabUiState getSubTabUiState(@NotNull SubMallTab r2) {
        Intrinsics.checkNotNullParameter(r2, "sub");
        return this.mallUiData.c(r2);
    }

    @NotNull
    public final TabUiState getTopTabUiState(@NotNull c r2) {
        Intrinsics.checkNotNullParameter(r2, "id");
        return this.mallUiData.d(r2);
    }

    public final void onPageExit() {
        this.operateStep.clear();
        this.operateFaceStep.clear();
        setCurSelectedCategory(CommodityType.CommodityTypePersonalDecorate.getValue());
        setCanBack(false);
        setCanRecover(false);
        setCanFaceBack(false);
        setCanFaceRecover(false);
    }

    public final void setCanBack(boolean r2) {
        if (r2 == this.canBack) goto L6;
        setValue("kvo_can_back", Boolean.valueOf(r2));
        return;
    }

    public final void setCanFaceBack(boolean r2) {
        if (r2 == this.canFaceBack) goto L6;
        setValue("kvo_can_face_back", Boolean.valueOf(r2));
        return;
    }

    public final void setCanFaceRecover(boolean r2) {
        if (r2 == this.canFaceRecover) goto L6;
        setValue("kvo_can_face_recover", Boolean.valueOf(r2));
        return;
    }

    public final void setCanRecover(boolean r2) {
        if (r2 == this.canRecover) goto L6;
        setValue("kvo_can_recover", Boolean.valueOf(r2));
        return;
    }

    public final void setCurSelectedCategory(int r2) {
        if (r2 == this.curSelectedCategory) goto L6;
        setValue("kvo_curSelectedCategory", Integer.valueOf(r2));
        return;
    }

    public final void setGender(int r2) {
        if (this.gender == r2) goto L6;
        setValue("kvo_gender", Integer.valueOf(r2));
        return;
    }

    public final void setLastSelectItem(@Nullable MallBaseItem r2) {
        setValue("kvo_lastClickItem", r2);
    }

    public final void updateCollectTab(@NotNull List<DressItem> r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "list");
        this.mallUiData.e(this.curSelectedCategory).updateCollectionsTab(r3, r4);
    }
}
