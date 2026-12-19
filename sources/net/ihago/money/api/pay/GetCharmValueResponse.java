package net.ihago.money.api.pay;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetCharmValueResponse extends AndroidMessage<GetCharmValueResponse, Builder> {
    public static final ProtoAdapter<GetCharmValueResponse> ADAPTER = null;
    public static final Parcelable.Creator<GetCharmValueResponse> CREATOR = null;
    public static final Long DEFAULT_CHARMVALUE = null;
    public static final Integer DEFAULT_CODE = null;
    public static final String DEFAULT_EXPAND = "";
    public static final String DEFAULT_MSG = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long charmValue;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String expand;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String msg;

    public static final class Builder extends Message.Builder<GetCharmValueResponse, Builder> {
        public long charmValue;
        public int code;
        public String expand;
        public String msg;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetCharmValueResponse build() {
            return new GetCharmValueResponse(Integer.valueOf(this.code), this.msg, Long.valueOf(this.charmValue), this.expand, super.buildUnknownFields());
        }

        public Builder charmValue(Long r3) {
            this.charmValue = r3.longValue();
            return this;
        }

        public Builder code(Integer r1) {
            this.code = r1.intValue();
            return this;
        }

        public Builder expand(String r1) {
            this.expand = r1;
            return this;
        }

        public Builder msg(String r1) {
            this.msg = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetCharmValueResponse> r0 = ProtoAdapter.newMessageAdapter(GetCharmValueResponse.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CODE = 0;
        DEFAULT_CHARMVALUE = 0L;
    }

    public GetCharmValueResponse(Integer r7, String r8, Long r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetCharmValueResponse(Integer r2, String r3, Long r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.code = r2;
        this.msg = r3;
        this.charmValue = r4;
        this.expand = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetCharmValueResponse) == true) goto L8;
        return false;
    L8:
        GetCharmValueResponse r6 = (GetCharmValueResponse) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.code, r6.code) == false) goto L19;
        if (Internal.equals(this.msg, r6.msg) == false) goto L19;
        if (Internal.equals(this.charmValue, r6.charmValue) == false) goto L19;
        if (Internal.equals(this.expand, r6.expand) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.code;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.msg;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.charmValue;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.expand;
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
        r0.code = this.code.intValue();
        r0.msg = this.msg;
        r0.charmValue = this.charmValue.longValue();
        r0.expand = this.expand;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
