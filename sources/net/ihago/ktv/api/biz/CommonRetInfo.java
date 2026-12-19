package net.ihago.ktv.api.biz;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CommonRetInfo extends AndroidMessage<CommonRetInfo, Builder> {
    public static final ProtoAdapter<CommonRetInfo> ADAPTER = null;
    public static final Parcelable.Creator<CommonRetInfo> CREATOR = null;
    public static final Integer DEFAULT_ERR_CODE = null;
    public static final String DEFAULT_ERR_STRING = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer err_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String err_string;

    public static final class Builder extends Message.Builder<CommonRetInfo, Builder> {
        public int err_code;
        public String err_string;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CommonRetInfo build() {
            return new CommonRetInfo(Integer.valueOf(this.err_code), this.err_string, super.buildUnknownFields());
        }

        public Builder err_code(Integer r1) {
            this.err_code = r1.intValue();
            return this;
        }

        public Builder err_string(String r1) {
            this.err_string = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<CommonRetInfo> r0 = ProtoAdapter.newMessageAdapter(CommonRetInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ERR_CODE = 0;
    }

    public CommonRetInfo(Integer r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public CommonRetInfo(Integer r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.err_code = r2;
        this.err_string = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CommonRetInfo) == true) goto L8;
        return false;
    L8:
        CommonRetInfo r6 = (CommonRetInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.err_code, r6.err_code) == false) goto L15;
        if (Internal.equals(this.err_string, r6.err_string) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.err_code;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.err_string;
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
        r0.err_code = this.err_code.intValue();
        r0.err_string = this.err_string;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
