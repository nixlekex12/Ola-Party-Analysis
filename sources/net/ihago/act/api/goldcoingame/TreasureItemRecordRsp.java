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
public final class TreasureItemRecordRsp extends AndroidMessage<TreasureItemRecordRsp, Builder> {
    public static final ProtoAdapter<TreasureItemRecordRsp> ADAPTER = null;
    public static final Parcelable.Creator<TreasureItemRecordRsp> CREATOR = null;
    public static final Boolean DEFAULT_HAS_LEFT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseRsp#ADAPTER", tag = 1)
    public final BaseRsp base;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean has_left;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.TreasureRecord#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<TreasureRecord> records;

    public static final class Builder extends Message.Builder<TreasureItemRecordRsp, Builder> {
        public BaseRsp base;
        public boolean has_left;
        public List<TreasureRecord> records;

        public Builder() {
            this.records = Internal.newMutableList();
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
        public TreasureItemRecordRsp build() {
            return new TreasureItemRecordRsp(this.base, this.records, Boolean.valueOf(this.has_left), super.buildUnknownFields());
        }

        public Builder has_left(Boolean r1) {
            this.has_left = r1.booleanValue();
            return this;
        }

        public Builder records(List<TreasureRecord> r1) {
            Internal.checkElementsNotNull(r1);
            this.records = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<TreasureItemRecordRsp> r0 = ProtoAdapter.newMessageAdapter(TreasureItemRecordRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_HAS_LEFT = Boolean.FALSE;
    }

    public TreasureItemRecordRsp(BaseRsp r2, List<TreasureRecord> r3, Boolean r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public TreasureItemRecordRsp(BaseRsp r2, List<TreasureRecord> r3, Boolean r4, ByteString r5) {
        super(ADAPTER, r5);
        this.base = r2;
        this.records = Internal.immutableCopyOf("records", r3);
        this.has_left = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TreasureItemRecordRsp) == true) goto L8;
        return false;
    L8:
        TreasureItemRecordRsp r6 = (TreasureItemRecordRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L17;
        if (this.records.equals(r6.records) == false) goto L17;
        if (Internal.equals(this.has_left, r6.has_left) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        BaseRsp r2 = this.base;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.records.hashCode()) * 37;
        Boolean r6 = this.has_left;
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
        r0.base = this.base;
        r0.records = Internal.copyOf(this.records);
        r0.has_left = this.has_left.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
