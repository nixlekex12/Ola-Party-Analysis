package net.ihago.money.api.charm;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetContributionMonthStarRes extends AndroidMessage<GetContributionMonthStarRes, Builder> {
    public static final ProtoAdapter<GetContributionMonthStarRes> ADAPTER = null;
    public static final Parcelable.Creator<GetContributionMonthStarRes> CREATOR = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "net.ihago.money.api.charm.MonthStarItem#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<MonthStarItem> MonthStarItem_items;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.charm.AwardItem#ADAPTER", tag = 12)
    public final AwardItem month_star_award;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetContributionMonthStarRes, Builder> {
        public List<MonthStarItem> MonthStarItem_items;
        public AwardItem month_star_award;
        public Result result;

        public Builder() {
            this.MonthStarItem_items = Internal.newMutableList();
        }

        public Builder MonthStarItem_items(List<MonthStarItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.MonthStarItem_items = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetContributionMonthStarRes build() {
            return new GetContributionMonthStarRes(this.result, this.MonthStarItem_items, this.month_star_award, super.buildUnknownFields());
        }

        public Builder month_star_award(AwardItem r1) {
            this.month_star_award = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetContributionMonthStarRes> r0 = ProtoAdapter.newMessageAdapter(GetContributionMonthStarRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetContributionMonthStarRes(Result r2, List<MonthStarItem> r3, AwardItem r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetContributionMonthStarRes(Result r2, List<MonthStarItem> r3, AwardItem r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.MonthStarItem_items = Internal.immutableCopyOf("MonthStarItem_items", r3);
        this.month_star_award = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetContributionMonthStarRes) == true) goto L8;
        return false;
    L8:
        GetContributionMonthStarRes r6 = (GetContributionMonthStarRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (this.MonthStarItem_items.equals(r6.MonthStarItem_items) == false) goto L17;
        if (Internal.equals(this.month_star_award, r6.month_star_award) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.MonthStarItem_items.hashCode()) * 37;
        AwardItem r6 = this.month_star_award;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.result = this.result;
        r0.MonthStarItem_items = Internal.copyOf(this.MonthStarItem_items);
        r0.month_star_award = this.month_star_award;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
