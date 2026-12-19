package net.ihago.room.api.bigemoji;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SendResponse extends AndroidMessage<SendResponse, Builder> {
    public static final ProtoAdapter<SendResponse> ADAPTER = null;
    public static final Parcelable.Creator<SendResponse> CREATOR = null;
    public static final Integer DEFAULT_CODE = null;
    public static final String DEFAULT_MESSAGE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.api.bigemoji.BCInfo#ADAPTER", tag = 3)
    public final BCInfo bcinfo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String message;

    public static final class Builder extends Message.Builder<SendResponse, Builder> {
        public BCInfo bcinfo;
        public int code;
        public String message;

        public Builder() {
        }

        public Builder bcinfo(BCInfo r1) {
            this.bcinfo = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SendResponse build() {
            return new SendResponse(Integer.valueOf(this.code), this.message, this.bcinfo, super.buildUnknownFields());
        }

        public Builder code(Integer r1) {
            this.code = r1.intValue();
            return this;
        }

        public Builder message(String r1) {
            this.message = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SendResponse> r0 = ProtoAdapter.newMessageAdapter(SendResponse.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CODE = 0;
    }

    public SendResponse(Integer r2, String r3, BCInfo r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public SendResponse(Integer r2, String r3, BCInfo r4, ByteString r5) {
        super(ADAPTER, r5);
        this.code = r2;
        this.message = r3;
        this.bcinfo = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SendResponse) == true) goto L8;
        return false;
    L8:
        SendResponse r6 = (SendResponse) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.code, r6.code) == false) goto L17;
        if (Internal.equals(this.message, r6.message) == false) goto L17;
        if (Internal.equals(this.bcinfo, r6.bcinfo) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.code;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.message;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        BCInfo r9 = this.bcinfo;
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
        r0.code = this.code.intValue();
        r0.message = this.message;
        r0.bcinfo = this.bcinfo;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
