package net.ihago.money.api.spinach;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CancelReq extends AndroidMessage<CancelReq, Builder> {
    public static final ProtoAdapter<CancelReq> ADAPTER = null;
    public static final Parcelable.Creator<CancelReq> CREATOR = null;
    public static final Long DEFAULT_RECORD_ID = null;
    public static final String DEFAULT_RID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long record_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String rid;

    public static final class Builder extends Message.Builder<CancelReq, Builder> {
        public long record_id;
        public String rid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CancelReq build() {
            return new CancelReq(this.rid, Long.valueOf(this.record_id), super.buildUnknownFields());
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
        ProtoAdapter<CancelReq> r0 = ProtoAdapter.newMessageAdapter(CancelReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RECORD_ID = 0L;
    }

    public CancelReq(String r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public CancelReq(String r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.rid = r2;
        this.record_id = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CancelReq) == true) goto L8;
        return false;
    L8:
        CancelReq r6 = (CancelReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.rid, r6.rid) == false) goto L15;
        if (Internal.equals(this.record_id, r6.record_id) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.rid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.record_id;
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
        r0.rid = this.rid;
        r0.record_id = this.record_id.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
