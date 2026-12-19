package net.ihago.money.api.spinach;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CloseInfo extends AndroidMessage<CloseInfo, Builder> {
    public static final ProtoAdapter<CloseInfo> ADAPTER = null;
    public static final Parcelable.Creator<CloseInfo> CREATOR = null;
    public static final CloseType DEFAULT_CLOSE_TYPE = null;
    public static final Long DEFAULT_RECORD_ID = null;
    public static final String DEFAULT_RID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _close_type_value;

    @WireField(adapter = "net.ihago.money.api.spinach.CloseType#ADAPTER", tag = 3)
    public final CloseType close_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long record_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String rid;

    public static final class Builder extends Message.Builder<CloseInfo, Builder> {
        private int _close_type_value;
        public CloseType close_type;
        public long record_id;
        public String rid;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._close_type_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CloseInfo build() {
            return new CloseInfo(this.rid, Long.valueOf(this.record_id), this.close_type, this._close_type_value, super.buildUnknownFields());
        }

        public Builder close_type(CloseType r2) {
            this.close_type = r2;
            if (r2 == CloseType.UNRECOGNIZED) goto L5;
            this._close_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder record_id(Long r3) {
            this.record_id = r3.longValue();
            return this;
        }

        public Builder rid(String r1) {
            this.rid = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<CloseInfo> r0 = ProtoAdapter.newMessageAdapter(CloseInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RECORD_ID = 0L;
        DEFAULT_CLOSE_TYPE = CloseType.CloseTypeNone;
    }

    public CloseInfo(String r7, Long r8, CloseType r9, int r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public CloseInfo(String r2, Long r3, CloseType r4, int r5, ByteString r6) {
        super(ADAPTER, r6);
        DEFAULT_CLOSE_TYPE.getValue();
        this.rid = r2;
        this.record_id = r3;
        this.close_type = r4;
        this._close_type_value = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CloseInfo) == true) goto L8;
        return false;
    L8:
        CloseInfo r6 = (CloseInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.rid, r6.rid) == false) goto L19;
        if (Internal.equals(this.record_id, r6.record_id) == false) goto L19;
        if (Internal.equals(this.close_type, r6.close_type) == false) goto L19;
        if (Internal.equals(Integer.valueOf(this._close_type_value), Integer.valueOf(r6._close_type_value)) == false) goto L19;
        return true;
    }

    public final int getClose_typeValue() {
        return this._close_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.rid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.record_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        CloseType r9 = this.close_type;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((r8 + r3) * 37) + this._close_type_value;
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
        r0.rid = this.rid;
        r0.record_id = this.record_id.longValue();
        r0.close_type = this.close_type;
        Builder.access$002(r0, this._close_type_value);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
