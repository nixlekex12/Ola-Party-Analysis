package net.ihago.money.api.spinach;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NotPaidInfo extends AndroidMessage<NotPaidInfo, Builder> {
    public static final ProtoAdapter<NotPaidInfo> ADAPTER = null;
    public static final Parcelable.Creator<NotPaidInfo> CREATOR = null;
    public static final Long DEFAULT_RECORD_ID = null;
    public static final String DEFAULT_RID = "";
    public static final NotPaidType DEFAULT_TYPE = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long record_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String rid;

    @WireField(adapter = "net.ihago.money.api.spinach.NotPaidType#ADAPTER", tag = 4)
    public final NotPaidType type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long uid;

    public static final class Builder extends Message.Builder<NotPaidInfo, Builder> {
        private int _type_value;
        public long record_id;
        public String rid;
        public NotPaidType type;
        public long uid;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._type_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NotPaidInfo build() {
            return new NotPaidInfo(this.rid, Long.valueOf(this.record_id), Long.valueOf(this.uid), this.type, this._type_value, super.buildUnknownFields());
        }

        public Builder record_id(Long r3) {
            this.record_id = r3.longValue();
            return this;
        }

        public Builder rid(String r1) {
            this.rid = r1;
            return this;
        }

        public Builder type(NotPaidType r2) {
            this.type = r2;
            if (r2 == NotPaidType.UNRECOGNIZED) goto L5;
            this._type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<NotPaidInfo> r0 = ProtoAdapter.newMessageAdapter(NotPaidInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RECORD_ID = 0L;
        DEFAULT_UID = 0L;
        DEFAULT_TYPE = NotPaidType.NotPaidTypeNone;
    }

    public NotPaidInfo(String r8, Long r9, Long r10, NotPaidType r11, int r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public NotPaidInfo(String r2, Long r3, Long r4, NotPaidType r5, int r6, ByteString r7) {
        super(ADAPTER, r7);
        DEFAULT_TYPE.getValue();
        this.rid = r2;
        this.record_id = r3;
        this.uid = r4;
        this.type = r5;
        this._type_value = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NotPaidInfo) == true) goto L8;
        return false;
    L8:
        NotPaidInfo r6 = (NotPaidInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.rid, r6.rid) == false) goto L21;
        if (Internal.equals(this.record_id, r6.record_id) == false) goto L21;
        if (Internal.equals(this.uid, r6.uid) == false) goto L21;
        if (Internal.equals(this.type, r6.type) == false) goto L21;
        if (Internal.equals(Integer.valueOf(this._type_value), Integer.valueOf(r6._type_value)) == false) goto L21;
        return true;
    }

    public final int getTypeValue() {
        return this._type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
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
        Long r9 = this.uid;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        NotPaidType r12 = this.type;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = ((r11 + r3) * 37) + this._type_value;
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
        r0.rid = this.rid;
        r0.record_id = this.record_id.longValue();
        r0.uid = this.uid.longValue();
        r0.type = this.type;
        Builder.access$002(r0, this._type_value);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
