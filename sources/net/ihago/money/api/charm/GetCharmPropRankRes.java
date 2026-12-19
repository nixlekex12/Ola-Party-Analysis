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
public final class GetCharmPropRankRes extends AndroidMessage<GetCharmPropRankRes, Builder> {
    public static final ProtoAdapter<GetCharmPropRankRes> ADAPTER = null;
    public static final Parcelable.Creator<GetCharmPropRankRes> CREATOR = null;
    public static final Long DEFAULT_CHARM_VALUE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long charm_value;

    @WireField(adapter = "net.ihago.money.api.charm.PropRank#ADAPTER", label = WireField.Label.REPEATED, tag = 12)
    public final List<PropRank> prop_ranks;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetCharmPropRankRes, Builder> {
        public long charm_value;
        public List<PropRank> prop_ranks;
        public Result result;

        public Builder() {
            this.prop_ranks = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetCharmPropRankRes build() {
            return new GetCharmPropRankRes(this.result, Long.valueOf(this.charm_value), this.prop_ranks, super.buildUnknownFields());
        }

        public Builder charm_value(Long r3) {
            this.charm_value = r3.longValue();
            return this;
        }

        public Builder prop_ranks(List<PropRank> r1) {
            Internal.checkElementsNotNull(r1);
            this.prop_ranks = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetCharmPropRankRes> r0 = ProtoAdapter.newMessageAdapter(GetCharmPropRankRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CHARM_VALUE = 0L;
    }

    public GetCharmPropRankRes(Result r2, Long r3, List<PropRank> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetCharmPropRankRes(Result r2, Long r3, List<PropRank> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.charm_value = r3;
        this.prop_ranks = Internal.immutableCopyOf("prop_ranks", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetCharmPropRankRes) == true) goto L8;
        return false;
    L8:
        GetCharmPropRankRes r6 = (GetCharmPropRankRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.charm_value, r6.charm_value) == false) goto L17;
        if (this.prop_ranks.equals(r6.prop_ranks) == false) goto L17;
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
        int r5 = (r1 + r4) * 37;
        Long r6 = this.charm_value;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.prop_ranks.hashCode();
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
        r0.charm_value = this.charm_value.longValue();
        r0.prop_ranks = Internal.copyOf(this.prop_ranks);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
