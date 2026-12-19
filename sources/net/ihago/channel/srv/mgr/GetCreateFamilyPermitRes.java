package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetCreateFamilyPermitRes extends AndroidMessage<GetCreateFamilyPermitRes, Builder> {
    public static final ProtoAdapter<GetCreateFamilyPermitRes> ADAPTER = null;
    public static final Parcelable.Creator<GetCreateFamilyPermitRes> CREATOR = null;
    public static final Long DEFAULT_CO_FOUNDERS_COUNT = null;
    public static final Integer DEFAULT_CREATE_TYPE = null;
    public static final String DEFAULT_NOT_PERMIT_REASON = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long co_founders_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer create_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String not_permit_reason;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetCreateFamilyPermitRes, Builder> {
        public long co_founders_count;
        public int create_type;
        public String not_permit_reason;
        public Result result;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetCreateFamilyPermitRes build() {
            return new GetCreateFamilyPermitRes(this.result, Integer.valueOf(this.create_type), Long.valueOf(this.co_founders_count), this.not_permit_reason, super.buildUnknownFields());
        }

        public Builder co_founders_count(Long r3) {
            this.co_founders_count = r3.longValue();
            return this;
        }

        public Builder create_type(Integer r1) {
            this.create_type = r1.intValue();
            return this;
        }

        public Builder not_permit_reason(String r1) {
            this.not_permit_reason = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetCreateFamilyPermitRes> r0 = ProtoAdapter.newMessageAdapter(GetCreateFamilyPermitRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CREATE_TYPE = 0;
        DEFAULT_CO_FOUNDERS_COUNT = 0L;
    }

    public GetCreateFamilyPermitRes(Result r7, Integer r8, Long r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetCreateFamilyPermitRes(Result r2, Integer r3, Long r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.create_type = r3;
        this.co_founders_count = r4;
        this.not_permit_reason = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetCreateFamilyPermitRes) == true) goto L8;
        return false;
    L8:
        GetCreateFamilyPermitRes r6 = (GetCreateFamilyPermitRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.create_type, r6.create_type) == false) goto L19;
        if (Internal.equals(this.co_founders_count, r6.co_founders_count) == false) goto L19;
        if (Internal.equals(this.not_permit_reason, r6.not_permit_reason) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.create_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.co_founders_count;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.not_permit_reason;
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
        r0.result = this.result;
        r0.create_type = this.create_type.intValue();
        r0.co_founders_count = this.co_founders_count.longValue();
        r0.not_permit_reason = this.not_permit_reason;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
