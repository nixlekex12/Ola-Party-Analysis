package net.ihago.room.api.calculator;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NotifyPickMeCycleResetReq extends AndroidMessage<NotifyPickMeCycleResetReq, Builder> {
    public static final ProtoAdapter<NotifyPickMeCycleResetReq> ADAPTER = null;
    public static final Parcelable.Creator<NotifyPickMeCycleResetReq> CREATOR = null;
    public static final Integer DEFAULT_OPER_TYPE = null;
    public static final String DEFAULT_ROOM_ID = "";
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer oper_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String room_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<NotifyPickMeCycleResetReq, Builder> {
        public int oper_type;
        public String room_id;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NotifyPickMeCycleResetReq build() {
            return new NotifyPickMeCycleResetReq(Long.valueOf(this.uid), this.room_id, Integer.valueOf(this.oper_type), super.buildUnknownFields());
        }

        public Builder oper_type(Integer r1) {
            this.oper_type = r1.intValue();
            return this;
        }

        public Builder room_id(String r1) {
            this.room_id = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<NotifyPickMeCycleResetReq> r0 = ProtoAdapter.newMessageAdapter(NotifyPickMeCycleResetReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_OPER_TYPE = 0;
    }

    public NotifyPickMeCycleResetReq(Long r2, String r3, Integer r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public NotifyPickMeCycleResetReq(Long r2, String r3, Integer r4, ByteString r5) {
        super(ADAPTER, r5);
        this.uid = r2;
        this.room_id = r3;
        this.oper_type = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NotifyPickMeCycleResetReq) == true) goto L8;
        return false;
    L8:
        NotifyPickMeCycleResetReq r6 = (NotifyPickMeCycleResetReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L17;
        if (Internal.equals(this.room_id, r6.room_id) == false) goto L17;
        if (Internal.equals(this.oper_type, r6.oper_type) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.room_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.oper_type;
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
        r0.uid = this.uid.longValue();
        r0.room_id = this.room_id;
        r0.oper_type = this.oper_type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
