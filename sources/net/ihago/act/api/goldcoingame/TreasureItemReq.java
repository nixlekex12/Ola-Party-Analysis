package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class TreasureItemReq extends AndroidMessage<TreasureItemReq, Builder> {
    public static final ProtoAdapter<TreasureItemReq> ADAPTER = null;
    public static final Parcelable.Creator<TreasureItemReq> CREATOR = null;
    public static final Integer DEFAULT_ITEM_ID = null;
    public static final Integer DEFAULT_NUM = null;
    public static final Integer DEFAULT_TREASURE_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseReq#ADAPTER", tag = 1)
    public final BaseReq base;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer item_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer treasure_id;

    public static final class Builder extends Message.Builder<TreasureItemReq, Builder> {
        public BaseReq base;
        public int item_id;
        public int num;
        public int treasure_id;

        public Builder() {
        }

        public Builder base(BaseReq r1) {
            this.base = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TreasureItemReq build() {
            return new TreasureItemReq(this.base, Integer.valueOf(this.item_id), Integer.valueOf(this.treasure_id), Integer.valueOf(this.num), super.buildUnknownFields());
        }

        public Builder item_id(Integer r1) {
            this.item_id = r1.intValue();
            return this;
        }

        public Builder num(Integer r1) {
            this.num = r1.intValue();
            return this;
        }

        public Builder treasure_id(Integer r1) {
            this.treasure_id = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<TreasureItemReq> r0 = ProtoAdapter.newMessageAdapter(TreasureItemReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ITEM_ID = 0;
        DEFAULT_TREASURE_ID = 0;
        DEFAULT_NUM = 0;
    }

    public TreasureItemReq(BaseReq r7, Integer r8, Integer r9, Integer r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public TreasureItemReq(BaseReq r2, Integer r3, Integer r4, Integer r5, ByteString r6) {
        super(ADAPTER, r6);
        this.base = r2;
        this.item_id = r3;
        this.treasure_id = r4;
        this.num = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TreasureItemReq) == true) goto L8;
        return false;
    L8:
        TreasureItemReq r6 = (TreasureItemReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L19;
        if (Internal.equals(this.item_id, r6.item_id) == false) goto L19;
        if (Internal.equals(this.treasure_id, r6.treasure_id) == false) goto L19;
        if (Internal.equals(this.num, r6.num) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        BaseReq r2 = this.base;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.item_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.treasure_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.num;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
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
        r0.item_id = this.item_id.intValue();
        r0.treasure_id = this.treasure_id.intValue();
        r0.num = this.num.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
