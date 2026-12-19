package com.yy.hiyo.wallet.prop.im.panel;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftExpandInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import java.util.List;
import java.util.Map;
import kotlin.collections.j0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ImGiftPanelData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_gift_tab")
    @Nullable
    private List<GiftExpandInfo.GiftPanelTabInfo> giftTab;

    @KvoFieldAnnotation(name = "gifts")
    @NotNull
    private Map<String, ? extends List<? extends GiftItemInfo>> gifts;

    @KvoFieldAnnotation(name = "selectCount")
    private int selectCount;

    @KvoFieldAnnotation(name = "selectItem")
    @Nullable
    private GiftItemInfo selectItem;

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

    public ImGiftPanelData() {
        this.gifts = j0.h();
        this.selectCount = 1;
    }

    @Nullable
    public final List<GiftExpandInfo.GiftPanelTabInfo> getGiftTab() {
        return this.giftTab;
    }

    @NotNull
    public final Map<String, List<GiftItemInfo>> getGifts() {
        return this.gifts;
    }

    public final int getSelectCount() {
        return this.selectCount;
    }

    @Nullable
    public final GiftItemInfo getSelectItem() {
        return this.selectItem;
    }

    public final void setGiftTab(@Nullable List<GiftExpandInfo.GiftPanelTabInfo> r2) {
        setValue("kvo_gift_tab", r2);
    }

    public final void setGifts(@NotNull Map<String, ? extends List<? extends GiftItemInfo>> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("gifts", r2);
    }

    public final void setSelectCount(int r2) {
        setValue("selectCount", Integer.valueOf(r2));
    }

    public final void setSelectItem(@Nullable GiftItemInfo r2) {
        setValue("selectItem", r2);
    }
}
