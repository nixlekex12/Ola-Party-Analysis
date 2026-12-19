package net.ihago.money.api.family;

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
public final class GetFamilyMonthRanksRes extends AndroidMessage<GetFamilyMonthRanksRes, Builder> {
    public static final ProtoAdapter<GetFamilyMonthRanksRes> ADAPTER = null;
    public static final Parcelable.Creator<GetFamilyMonthRanksRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.family.FamilyLvInfo#ADAPTER", tag = 3)
    public final FamilyLvInfo my_info;

    @WireField(adapter = "net.ihago.money.api.family.FamilyLvInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<FamilyLvInfo> ranks;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetFamilyMonthRanksRes, Builder> {
        public FamilyLvInfo my_info;
        public List<FamilyLvInfo> ranks;
        public Result result;

        public Builder() {
            this.ranks = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetFamilyMonthRanksRes build() {
            return new GetFamilyMonthRanksRes(this.result, this.ranks, this.my_info, super.buildUnknownFields());
        }

        public Builder my_info(FamilyLvInfo r1) {
            this.my_info = r1;
            return this;
        }

        public Builder ranks(List<FamilyLvInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.ranks = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetFamilyMonthRanksRes> r0 = ProtoAdapter.newMessageAdapter(GetFamilyMonthRanksRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetFamilyMonthRanksRes(Result r2, List<FamilyLvInfo> r3, FamilyLvInfo r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetFamilyMonthRanksRes(Result r2, List<FamilyLvInfo> r3, FamilyLvInfo r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.ranks = Internal.immutableCopyOf("ranks", r3);
        this.my_info = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetFamilyMonthRanksRes) == true) goto L8;
        return false;
    L8:
        GetFamilyMonthRanksRes r6 = (GetFamilyMonthRanksRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (this.ranks.equals(r6.ranks) == false) goto L17;
        if (Internal.equals(this.my_info, r6.my_info) == false) goto L17;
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
        int r5 = (((r1 + r4) * 37) + this.ranks.hashCode()) * 37;
        FamilyLvInfo r6 = this.my_info;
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
        r0.ranks = Internal.copyOf(this.ranks);
        r0.my_info = this.my_info;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
