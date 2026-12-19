package net.ihago.im.api.imcheck;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CheckUseCimResponse extends AndroidMessage<CheckUseCimResponse, Builder> {
    public static final ProtoAdapter<CheckUseCimResponse> ADAPTER = null;
    public static final Parcelable.Creator<CheckUseCimResponse> CREATOR = null;
    public static final Boolean DEFAULT_IS_USE_CIM = null;
    public static final Long DEFAULT_LOG_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean is_use_cim;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long log_id;

    public static final class Builder extends Message.Builder<CheckUseCimResponse, Builder> {
        public boolean is_use_cim;
        public long log_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CheckUseCimResponse build() {
            return new CheckUseCimResponse(Long.valueOf(this.log_id), Boolean.valueOf(this.is_use_cim), super.buildUnknownFields());
        }

        public Builder is_use_cim(Boolean r1) {
            this.is_use_cim = r1.booleanValue();
            return this;
        }

        public Builder log_id(Long r3) {
            this.log_id = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CheckUseCimResponse> r0 = ProtoAdapter.newMessageAdapter(CheckUseCimResponse.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LOG_ID = 0L;
        DEFAULT_IS_USE_CIM = Boolean.FALSE;
    }

    public CheckUseCimResponse(Long r2, Boolean r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public CheckUseCimResponse(Long r2, Boolean r3, ByteString r4) {
        super(ADAPTER, r4);
        this.log_id = r2;
        this.is_use_cim = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CheckUseCimResponse) == true) goto L8;
        return false;
    L8:
        CheckUseCimResponse r6 = (CheckUseCimResponse) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.log_id, r6.log_id) == false) goto L15;
        if (Internal.equals(this.is_use_cim, r6.is_use_cim) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.log_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.is_use_cim;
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
        r0.log_id = this.log_id.longValue();
        r0.is_use_cim = this.is_use_cim.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
