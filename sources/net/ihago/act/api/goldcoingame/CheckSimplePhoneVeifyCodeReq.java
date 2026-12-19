package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class CheckSimplePhoneVeifyCodeReq extends AndroidMessage<CheckSimplePhoneVeifyCodeReq, Builder> {
    public static final ProtoAdapter<CheckSimplePhoneVeifyCodeReq> ADAPTER = null;
    public static final Parcelable.Creator<CheckSimplePhoneVeifyCodeReq> CREATOR = null;
    public static final String DEFAULT_CODE = "";
    public static final String DEFAULT_COUNTRY_CODE = "";
    public static final String DEFAULT_PHONE_NUMBER = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseReq#ADAPTER", tag = 1)
    public final BaseReq base;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String country_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String phone_number;

    public static final class Builder extends Message.Builder<CheckSimplePhoneVeifyCodeReq, Builder> {
        public BaseReq base;
        public String code;
        public String country_code;
        public String phone_number;

        public Builder() {
        }

        public Builder base(BaseReq r1) {
            this.base = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CheckSimplePhoneVeifyCodeReq build() {
            return new CheckSimplePhoneVeifyCodeReq(this.base, this.country_code, this.phone_number, this.code, super.buildUnknownFields());
        }

        public Builder code(String r1) {
            this.code = r1;
            return this;
        }

        public Builder country_code(String r1) {
            this.country_code = r1;
            return this;
        }

        public Builder phone_number(String r1) {
            this.phone_number = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<CheckSimplePhoneVeifyCodeReq> r0 = ProtoAdapter.newMessageAdapter(CheckSimplePhoneVeifyCodeReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public CheckSimplePhoneVeifyCodeReq(BaseReq r7, String r8, String r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public CheckSimplePhoneVeifyCodeReq(BaseReq r2, String r3, String r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.base = r2;
        this.country_code = r3;
        this.phone_number = r4;
        this.code = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CheckSimplePhoneVeifyCodeReq) == true) goto L8;
        return false;
    L8:
        CheckSimplePhoneVeifyCodeReq r6 = (CheckSimplePhoneVeifyCodeReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L19;
        if (Internal.equals(this.country_code, r6.country_code) == false) goto L19;
        if (Internal.equals(this.phone_number, r6.phone_number) == false) goto L19;
        if (Internal.equals(this.code, r6.code) == false) goto L19;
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
        String r6 = this.country_code;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.phone_number;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.code;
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
        r0.country_code = this.country_code;
        r0.phone_number = this.phone_number;
        r0.code = this.code;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
