package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetTreasureInfoRsp extends AndroidMessage<GetTreasureInfoRsp, Builder> {
    public static final ProtoAdapter<GetTreasureInfoRsp> ADAPTER = null;
    public static final Parcelable.Creator<GetTreasureInfoRsp> CREATOR = null;
    public static final Boolean DEFAULT_HAS_LEFT = null;
    public static final Integer DEFAULT_TICKETS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseRsp#ADAPTER", tag = 1)
    public final BaseRsp base;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean has_left;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.TreasureItem#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<TreasureItem> items;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer tickets;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 4)
    public final List<Integer> winner_treasure_ids;

    public static final class Builder extends Message.Builder<GetTreasureInfoRsp, Builder> {
        public BaseRsp base;
        public boolean has_left;
        public List<TreasureItem> items;
        public int tickets;
        public List<Integer> winner_treasure_ids;

        public Builder() {
            this.items = Internal.newMutableList();
            this.winner_treasure_ids = Internal.newMutableList();
        }

        public Builder base(BaseRsp r1) {
            this.base = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetTreasureInfoRsp build() {
            return new GetTreasureInfoRsp(this.base, this.items, Boolean.valueOf(this.has_left), this.winner_treasure_ids, Integer.valueOf(this.tickets), super.buildUnknownFields());
        }

        public Builder has_left(Boolean r1) {
            this.has_left = r1.booleanValue();
            return this;
        }

        public Builder items(List<TreasureItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.items = r1;
            return this;
        }

        public Builder tickets(Integer r1) {
            this.tickets = r1.intValue();
            return this;
        }

        public Builder winner_treasure_ids(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.winner_treasure_ids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetTreasureInfoRsp> r0 = ProtoAdapter.newMessageAdapter(GetTreasureInfoRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_HAS_LEFT = Boolean.FALSE;
        DEFAULT_TICKETS = 0;
    }

    public GetTreasureInfoRsp(BaseRsp r8, List<TreasureItem> r9, Boolean r10, List<Integer> r11, Integer r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetTreasureInfoRsp(BaseRsp r2, List<TreasureItem> r3, Boolean r4, List<Integer> r5, Integer r6, ByteString r7) {
        super(ADAPTER, r7);
        this.base = r2;
        this.items = Internal.immutableCopyOf("items", r3);
        this.has_left = r4;
        this.winner_treasure_ids = Internal.immutableCopyOf("winner_treasure_ids", r5);
        this.tickets = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetTreasureInfoRsp) == true) goto L8;
        return false;
    L8:
        GetTreasureInfoRsp r6 = (GetTreasureInfoRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L21;
        if (this.items.equals(r6.items) == false) goto L21;
        if (Internal.equals(this.has_left, r6.has_left) == false) goto L21;
        if (this.winner_treasure_ids.equals(r6.winner_treasure_ids) == false) goto L21;
        if (Internal.equals(this.tickets, r6.tickets) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        BaseRsp r2 = this.base;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.items.hashCode()) * 37;
        Boolean r6 = this.has_left;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.winner_treasure_ids.hashCode()) * 37;
        Integer r9 = this.tickets;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.base = this.base;
        r0.items = Internal.copyOf(this.items);
        r0.has_left = this.has_left.booleanValue();
        r0.winner_treasure_ids = Internal.copyOf(this.winner_treasure_ids);
        r0.tickets = this.tickets.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
