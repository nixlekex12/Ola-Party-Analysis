package net.ihago.ymicro.api.hmmatch;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ThrowMessageBottleRequest extends AndroidMessage<ThrowMessageBottleRequest, Builder> {
    public static final ProtoAdapter<ThrowMessageBottleRequest> ADAPTER = null;
    public static final Parcelable.Creator<ThrowMessageBottleRequest> CREATOR = null;
    public static final String DEFAULT_MSG = "";
    public static final Integer DEFAULT_TARGET_GENDER = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer target_gender;

    public static final class Builder extends Message.Builder<ThrowMessageBottleRequest, Builder> {
        public String msg;
        public int target_gender;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ThrowMessageBottleRequest build() {
            return new ThrowMessageBottleRequest(this.msg, Integer.valueOf(this.target_gender), super.buildUnknownFields());
        }

        public Builder msg(String r1) {
            this.msg = r1;
            return this;
        }

        public Builder target_gender(Integer r1) {
            this.target_gender = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ThrowMessageBottleRequest> r0 = ProtoAdapter.newMessageAdapter(ThrowMessageBottleRequest.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TARGET_GENDER = 0;
    }

    public ThrowMessageBottleRequest(String r2, Integer r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public ThrowMessageBottleRequest(String r2, Integer r3, ByteString r4) {
        super(ADAPTER, r4);
        this.msg = r2;
        this.target_gender = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ThrowMessageBottleRequest) == true) goto L8;
        return false;
    L8:
        ThrowMessageBottleRequest r6 = (ThrowMessageBottleRequest) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.msg, r6.msg) == false) goto L15;
        if (Internal.equals(this.target_gender, r6.target_gender) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.msg;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.target_gender;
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
        r0.msg = this.msg;
        r0.target_gender = this.target_gender.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
