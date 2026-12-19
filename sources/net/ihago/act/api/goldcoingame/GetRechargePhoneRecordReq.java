package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetRechargePhoneRecordReq extends AndroidMessage<GetRechargePhoneRecordReq, Builder> {
    public static final ProtoAdapter<GetRechargePhoneRecordReq> ADAPTER = null;
    public static final Parcelable.Creator<GetRechargePhoneRecordReq> CREATOR = null;
    public static final String DEFAULT_BEGIN_TIME = "";
    public static final String DEFAULT_END_TIME = "";
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseReq#ADAPTER", tag = 1)
    public final BaseReq base;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String begin_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String end_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long uid;

    public static final class Builder extends Message.Builder<GetRechargePhoneRecordReq, Builder> {
        public BaseReq base;
        public String begin_time;
        public String end_time;
        public long uid;

        public Builder() {
        }

        public Builder base(BaseReq r1) {
            this.base = r1;
            return this;
        }

        public Builder begin_time(String r1) {
            this.begin_time = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRechargePhoneRecordReq build() {
            return new GetRechargePhoneRecordReq(this.base, Long.valueOf(this.uid), this.begin_time, this.end_time, super.buildUnknownFields());
        }

        public Builder end_time(String r1) {
            this.end_time = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetRechargePhoneRecordReq> r0 = ProtoAdapter.newMessageAdapter(GetRechargePhoneRecordReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
    }

    public GetRechargePhoneRecordReq(BaseReq r7, Long r8, String r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetRechargePhoneRecordReq(BaseReq r2, Long r3, String r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.base = r2;
        this.uid = r3;
        this.begin_time = r4;
        this.end_time = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRechargePhoneRecordReq) == true) goto L8;
        return false;
    L8:
        GetRechargePhoneRecordReq r6 = (GetRechargePhoneRecordReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L19;
        if (Internal.equals(this.uid, r6.uid) == false) goto L19;
        if (Internal.equals(this.begin_time, r6.begin_time) == false) goto L19;
        if (Internal.equals(this.end_time, r6.end_time) == false) goto L19;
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
        Long r6 = this.uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.begin_time;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.end_time;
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
        r0.uid = this.uid.longValue();
        r0.begin_time = this.begin_time;
        r0.end_time = this.end_time;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
