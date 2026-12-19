package net.ihago.inform.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class OperateRoomReq extends AndroidMessage<OperateRoomReq, Builder> {
    public static final ProtoAdapter<OperateRoomReq> ADAPTER = null;
    public static final Parcelable.Creator<OperateRoomReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Long DEFAULT_DURATION = null;
    public static final Integer DEFAULT_OPR_TYPE = null;
    public static final String DEFAULT_REASON = "";
    public static final Integer DEFAULT_REASON_I32 = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long duration;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer opr_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String reason;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer reason_i32;

    public static final class Builder extends Message.Builder<OperateRoomReq, Builder> {
        public String cid;
        public long duration;
        public int opr_type;
        public String reason;
        public int reason_i32;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public OperateRoomReq build() {
            return new OperateRoomReq(Integer.valueOf(this.opr_type), this.cid, this.reason, Integer.valueOf(this.reason_i32), Long.valueOf(this.duration), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder duration(Long r3) {
            this.duration = r3.longValue();
            return this;
        }

        public Builder opr_type(Integer r1) {
            this.opr_type = r1.intValue();
            return this;
        }

        public Builder reason(String r1) {
            this.reason = r1;
            return this;
        }

        public Builder reason_i32(Integer r1) {
            this.reason_i32 = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<OperateRoomReq> r0 = ProtoAdapter.newMessageAdapter(OperateRoomReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OPR_TYPE = 0;
        DEFAULT_REASON_I32 = 0;
        DEFAULT_DURATION = 0L;
    }

    public OperateRoomReq(Integer r8, String r9, String r10, Integer r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public OperateRoomReq(Integer r2, String r3, String r4, Integer r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.opr_type = r2;
        this.cid = r3;
        this.reason = r4;
        this.reason_i32 = r5;
        this.duration = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof OperateRoomReq) == true) goto L8;
        return false;
    L8:
        OperateRoomReq r6 = (OperateRoomReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.opr_type, r6.opr_type) == false) goto L21;
        if (Internal.equals(this.cid, r6.cid) == false) goto L21;
        if (Internal.equals(this.reason, r6.reason) == false) goto L21;
        if (Internal.equals(this.reason_i32, r6.reason_i32) == false) goto L21;
        if (Internal.equals(this.duration, r6.duration) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.opr_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.cid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.reason;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.reason_i32;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.duration;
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
        r0.opr_type = this.opr_type.intValue();
        r0.cid = this.cid;
        r0.reason = this.reason;
        r0.reason_i32 = this.reason_i32.intValue();
        r0.duration = this.duration.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
