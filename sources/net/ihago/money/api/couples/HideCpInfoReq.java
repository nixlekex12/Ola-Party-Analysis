package net.ihago.money.api.couples;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class HideCpInfoReq extends AndroidMessage<HideCpInfoReq, Builder> {
    public static final ProtoAdapter<HideCpInfoReq> ADAPTER = null;
    public static final Parcelable.Creator<HideCpInfoReq> CREATOR = null;
    public static final Long DEFAULT_CP_UID = null;
    public static final Integer DEFAULT_OPERATE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long cp_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer operate;

    public static final class Builder extends Message.Builder<HideCpInfoReq, Builder> {
        public long cp_uid;
        public int operate;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public HideCpInfoReq build() {
            return new HideCpInfoReq(Long.valueOf(this.cp_uid), Integer.valueOf(this.operate), super.buildUnknownFields());
        }

        public Builder cp_uid(Long r3) {
            this.cp_uid = r3.longValue();
            return this;
        }

        public Builder operate(Integer r1) {
            this.operate = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<HideCpInfoReq> r0 = ProtoAdapter.newMessageAdapter(HideCpInfoReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CP_UID = 0L;
        DEFAULT_OPERATE = 0;
    }

    public HideCpInfoReq(Long r2, Integer r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public HideCpInfoReq(Long r2, Integer r3, ByteString r4) {
        super(ADAPTER, r4);
        this.cp_uid = r2;
        this.operate = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof HideCpInfoReq) == true) goto L8;
        return false;
    L8:
        HideCpInfoReq r6 = (HideCpInfoReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.cp_uid, r6.cp_uid) == false) goto L15;
        if (Internal.equals(this.operate, r6.operate) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.cp_uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.operate;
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
        r0.cp_uid = this.cp_uid.longValue();
        r0.operate = this.operate.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
