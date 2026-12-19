package com.duowan.hiyo.dress.innner.business.shopcart.data;

import com.duowan.hiyo.dress.innner.service.ItemUiState;
import com.duowan.hiyo.dress.innner.service.MallItem;
import com.duowan.hiyo.dress.innner.service.SelectState;
import com.duowan.hiyo.dress.innner.service.c;
import com.yy.base.event.kvo.e;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.dressup.PriceItem;
import net.ihago.money.api.dressup.RenewInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class CartItem extends e {

    @NotNull
    private final c id;

    @NotNull
    private final ItemUiState itemUiState;

    @Nullable
    private final Long labelId;

    @NotNull
    private final MallItem mallItem;

    @NotNull
    private final SelectState selected;

    public CartItem(@NotNull c r2, @Nullable Long r3, @NotNull SelectState r4, @NotNull MallItem r5, @NotNull ItemUiState r6) {
        Intrinsics.checkNotNullParameter(r2, "id");
        Intrinsics.checkNotNullParameter(r4, "selected");
        Intrinsics.checkNotNullParameter(r5, "mallItem");
        Intrinsics.checkNotNullParameter(r6, "itemUiState");
        this.id = r2;
        this.labelId = r3;
        this.selected = r4;
        this.mallItem = r5;
        this.itemUiState = r6;
    }

    public /* synthetic */ CartItem(c r7, Long r8, SelectState r9, MallItem r10, ItemUiState r11, int r12, DefaultConstructorMarker r13) {
        if ((r12 & 2) == 0) goto L5;
        r8 = null;
    L5:
        Long r2 = r8;
        if ((r12 & 4) == 0) goto L8;
        r9 = new SelectState();
    L8:
        this(r7, r2, r9, r10, r11);
    }

    public static /* synthetic */ CartItem copy$default(CartItem r3, c r4, Long r5, SelectState r6, MallItem r7, ItemUiState r8, int r9, Object r10) {
        if ((r9 & 1) == 0) goto L6;
        r4 = r3.id;
    L6:
        if ((r9 & 2) == 0) goto L8;
        r5 = r3.labelId;
    L8:
        Long r11 = r5;
        if ((r9 & 4) == 0) goto L11;
        r6 = r3.selected;
    L11:
        SelectState r0 = r6;
        if ((r9 & 8) == 0) goto L14;
        r7 = r3.mallItem;
    L14:
        MallItem r1 = r7;
        if ((r9 & 16) == 0) goto L17;
        r8 = r3.itemUiState;
    L17:
        c r12 = r4;
        return r3.copy(r12, r11, r0, r1, r8);
    }

    @NotNull
    public final c component1() {
        return this.id;
    }

    @Nullable
    public final Long component2() {
        return this.labelId;
    }

    @NotNull
    public final SelectState component3() {
        return this.selected;
    }

    @NotNull
    public final MallItem component4() {
        return this.mallItem;
    }

    @NotNull
    public final ItemUiState component5() {
        return this.itemUiState;
    }

    @NotNull
    public final CartItem copy(@NotNull c r8, @Nullable Long r9, @NotNull SelectState r10, @NotNull MallItem r11, @NotNull ItemUiState r12) {
        Intrinsics.checkNotNullParameter(r8, "id");
        Intrinsics.checkNotNullParameter(r10, "selected");
        Intrinsics.checkNotNullParameter(r11, "mallItem");
        Intrinsics.checkNotNullParameter(r12, "itemUiState");
        return new CartItem(r8, r9, r10, r11, r12);
    }

    public final long discountPrice() {
        long r0 = originPrice();
        RenewInfo r2 = this.mallItem.getRenewalInfo();
        Boolean r3 = r2.first_renew;
        Intrinsics.checkNotNullExpressionValue(r3, "renewInfo.first_renew");
        if (r3.booleanValue() == false) goto L8;
        Long r4 = r2.first_discount;
        Intrinsics.checkNotNullExpressionValue(r4, "renewInfo.first_discount");
        if (r4.longValue() > 100) goto L9;
        Long r5 = r2.first_discount;
        Intrinsics.checkNotNullExpressionValue(r5, "renewInfo.first_discount");
        return (long) Math.ceil((r0 * r5.longValue()) / 100.0d);
    L9:
        return r0;
    L8:
        return r0;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof CartItem) == true) goto L8;
        return false;
    L8:
        CartItem r6 = (CartItem) r5;
        if (Intrinsics.c(this.id, r6.id) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.labelId, r6.labelId) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.selected, r6.selected) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.mallItem, r6.mallItem) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.itemUiState, r6.itemUiState) == true) goto L23;
        return false;
    L23:
        return true;
    }

    @NotNull
    public final c getId() {
        return this.id;
    }

    @NotNull
    public final ItemUiState getItemUiState() {
        return this.itemUiState;
    }

    @Nullable
    public final Long getLabelId() {
        return this.labelId;
    }

    @NotNull
    public final MallItem getMallItem() {
        return this.mallItem;
    }

    @NotNull
    public final SelectState getSelected() {
        return this.selected;
    }

    public int hashCode() {
        int r0 = this.id.hashCode() * 31;
        Long r1 = this.labelId;
        if (r1 != null) goto L5;
        int r2 = 0;
    L7:
        return ((((((r0 + r2) * 31) + this.selected.hashCode()) * 31) + this.mallItem.hashCode()) * 31) + this.itemUiState.hashCode();
    L5:
        r2 = r1.hashCode();
        goto L7
    }

    public final long originPrice() {
        Iterator<T> r0 = this.mallItem.getPriceList().iterator();
    L4:
        if (r0.hasNext() == false) goto L14;
        Object r1 = r0.next();
        Long r2 = ((PriceItem) r1).id;
        long r3 = this.itemUiState.getSelectPrice();
        if (r2 != null) goto L9;
    L11:
        boolean r4 = false;
    L12:
        if (r4 == false) goto L4;
    L15:
        PriceItem r5 = (PriceItem) r1;
        if (r5 == null) goto L19;
        Long r6 = r5.price;
        Intrinsics.checkNotNullExpressionValue(r6, "price.price");
        return r6.longValue();
    L19:
        return this.mallItem.getPrice();
    L9:
        if (r2.longValue() != r3) goto L11;
        r4 = true;
        goto L12
    L14:
        r1 = null;
        goto L15
    }

    public final long reduceCount() {
        long r0 = originPrice() - discountPrice();
        if (r0 < 0) goto L5;
        return r0;
    L5:
        return 0;
    }

    @NotNull
    public String toString() {
        return "CartItem(id=" + this.id + ", labelId=" + this.labelId + "), selectPriceId=" + this.itemUiState.getSelectPrice();
    }
}
