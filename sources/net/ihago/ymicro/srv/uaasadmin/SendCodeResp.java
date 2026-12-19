package net.ihago.ymicro.srv.uaasadmin;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SendCodeResp extends AndroidMessage<SendCodeResp, Builder> {
    public static final ProtoAdapter<SendCodeResp> ADAPTER = null;
    public static final Parcelable.Creator<SendCodeResp> CREATOR = null;
    public static final String DEFAULT_ANTI_CHEAT_RESP = "";
    public static final String DEFAULT_COUNTRY_CODE = "";
    public static final String DEFAULT_MOBILE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String anti_cheat_resp;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String country_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String mobile;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<SendCodeResp, Builder> {
        public String anti_cheat_resp;
        public String country_code;
        public String mobile;
        public Result result;

        public Builder() {
        }

        public Builder anti_cheat_resp(String r1) {
            this.anti_cheat_resp = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SendCodeResp build() {
            return new SendCodeResp(this.result, this.anti_cheat_resp, this.mobile, this.country_code, super.buildUnknownFields());
        }

        public Builder country_code(String r1) {
            this.country_code = r1;
            return this;
        }

        public Builder mobile(String r1) {
            this.mobile = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SendCodeResp> r0 = ProtoAdapter.newMessageAdapter(SendCodeResp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public SendCodeResp(Result r7, String r8, String r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public SendCodeResp(Result r2, String r3, String r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.anti_cheat_resp = r3;
        this.mobile = r4;
        this.country_code = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SendCodeResp) == true) goto L8;
        return false;
    L8:
        SendCodeResp r6 = (SendCodeResp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.anti_cheat_resp, r6.anti_cheat_resp) == false) goto L19;
        if (Internal.equals(this.mobile, r6.mobile) == false) goto L19;
        if (Internal.equals(this.country_code, r6.country_code) == false) goto L19;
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
        String r6 = this.anti_cheat_resp;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.mobile;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.country_code;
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
        r0.anti_cheat_resp = this.anti_cheat_resp;
        r0.mobile = this.mobile;
        r0.country_code = this.country_code;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
