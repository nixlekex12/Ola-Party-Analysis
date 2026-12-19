package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class TreasureUserCodeReq extends AndroidMessage<TreasureUserCodeReq, Builder> {
    public static final ProtoAdapter<TreasureUserCodeReq> ADAPTER = null;
    public static final Parcelable.Creator<TreasureUserCodeReq> CREATOR = null;
    public static final Integer DEFAULT_ITEM_ID = null;
    public static final Integer DEFAULT_LIMIT = null;
    public static final Integer DEFAULT_OFFSET = null;
    public static final Integer DEFAULT_TREASURE_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseReq#ADAPTER", tag = 1)
    public final BaseReq base;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer item_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer offset;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer treasure_id;

    public static final class Builder extends Message.Builder<TreasureUserCodeReq, Builder> {
        public BaseReq base;
        public int item_id;
        public int limit;
        public int offset;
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
        public TreasureUserCodeReq build() {
            return new TreasureUserCodeReq(this.base, Integer.valueOf(this.item_id), Integer.valueOf(this.treasure_id), Integer.valueOf(this.offset), Integer.valueOf(this.limit), super.buildUnknownFields());
        }

        public Builder item_id(Integer r1) {
            this.item_id = r1.intValue();
            return this;
        }

        public Builder limit(Integer r1) {
            this.limit = r1.intValue();
            return this;
        }

        public Builder offset(Integer r1) {
            this.offset = r1.intValue();
            return this;
        }

        public Builder treasure_id(Integer r1) {
            this.treasure_id = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<TreasureUserCodeReq> r0 = ProtoAdapter.newMessageAdapter(TreasureUserCodeReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ITEM_ID = 0;
        DEFAULT_TREASURE_ID = 0;
        DEFAULT_OFFSET = 0;
        DEFAULT_LIMIT = 0;
    }

    public TreasureUserCodeReq(BaseReq r8, Integer r9, Integer r10, Integer r11, Integer r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public TreasureUserCodeReq(BaseReq r2, Integer r3, Integer r4, Integer r5, Integer r6, ByteString r7) {
        super(ADAPTER, r7);
        this.base = r2;
        this.item_id = r3;
        this.treasure_id = r4;
        this.offset = r5;
        this.limit = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TreasureUserCodeReq) == true) goto L8;
        return false;
    L8:
        TreasureUserCodeReq r6 = (TreasureUserCodeReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L21;
        if (Internal.equals(this.item_id, r6.item_id) == false) goto L21;
        if (Internal.equals(this.treasure_id, r6.treasure_id) == false) goto L21;
        if (Internal.equals(this.offset, r6.offset) == false) goto L21;
        if (Internal.equals(this.limit, r6.limit) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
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
        Integer r12 = this.offset;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.limit;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L25:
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
        r0.offset = this.offset.intValue();
        r0.limit = this.limit.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
