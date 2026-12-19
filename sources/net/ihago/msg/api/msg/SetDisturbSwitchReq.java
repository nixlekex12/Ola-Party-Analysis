package net.ihago.msg.api.msg;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SetDisturbSwitchReq extends AndroidMessage<SetDisturbSwitchReq, Builder> {
    public static final ProtoAdapter<SetDisturbSwitchReq> ADAPTER = null;
    public static final Parcelable.Creator<SetDisturbSwitchReq> CREATOR = null;
    public static final Integer DEFAULT_STATUS = null;
    public static final Integer DEFAULT_SWITCH_ = null;
    public static final Long DEFAULT_VALID_TS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer switch_;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long valid_ts;

    public static final class Builder extends Message.Builder<SetDisturbSwitchReq, Builder> {
        public int status;
        public int switch_;
        public long valid_ts;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SetDisturbSwitchReq build() {
            return new SetDisturbSwitchReq(Integer.valueOf(this.switch_), Integer.valueOf(this.status), Long.valueOf(this.valid_ts), super.buildUnknownFields());
        }

        public Builder status(Integer r1) {
            this.status = r1.intValue();
            return this;
        }

        public Builder switch_(Integer r1) {
            this.switch_ = r1.intValue();
            return this;
        }

        public Builder valid_ts(Long r3) {
            this.valid_ts = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<SetDisturbSwitchReq> r0 = ProtoAdapter.newMessageAdapter(SetDisturbSwitchReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SWITCH_ = 0;
        DEFAULT_STATUS = 0;
        DEFAULT_VALID_TS = 0L;
    }

    public SetDisturbSwitchReq(Integer r2, Integer r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public SetDisturbSwitchReq(Integer r2, Integer r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.switch_ = r2;
        this.status = r3;
        this.valid_ts = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SetDisturbSwitchReq) == true) goto L8;
        return false;
    L8:
        SetDisturbSwitchReq r6 = (SetDisturbSwitchReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.switch_, r6.switch_) == false) goto L17;
        if (Internal.equals(this.status, r6.status) == false) goto L17;
        if (Internal.equals(this.valid_ts, r6.valid_ts) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.switch_;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.status;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.valid_ts;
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
        r0.switch_ = this.switch_.intValue();
        r0.status = this.status.intValue();
        r0.valid_ts = this.valid_ts.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
