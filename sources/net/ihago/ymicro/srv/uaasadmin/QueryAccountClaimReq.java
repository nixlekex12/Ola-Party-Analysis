package net.ihago.ymicro.srv.uaasadmin;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class QueryAccountClaimReq extends AndroidMessage<QueryAccountClaimReq, Builder> {
    public static final ProtoAdapter<QueryAccountClaimReq> ADAPTER = null;
    public static final Parcelable.Creator<QueryAccountClaimReq> CREATOR = null;
    public static final String DEFAULT_CLAIM_NO = "";
    public static final String DEFAULT_COUNTRY_CODE = "";
    public static final String DEFAULT_LANG = "";
    public static final String DEFAULT_MOBILE = "";
    public static final String DEFAULT_NONCE = "";
    public static final String DEFAULT_SMS_CODE = "";
    public static final String DEFAULT_TS = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String claim_no;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String country_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String lang;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String mobile;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String nonce;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String sms_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String ts;

    public static final class Builder extends Message.Builder<QueryAccountClaimReq, Builder> {
        public String claim_no;
        public String country_code;
        public String lang;
        public String mobile;
        public String nonce;
        public String sms_code;
        public String ts;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public QueryAccountClaimReq build() {
            return new QueryAccountClaimReq(this.claim_no, this.lang, this.mobile, this.country_code, this.sms_code, this.nonce, this.ts, super.buildUnknownFields());
        }

        public Builder claim_no(String r1) {
            this.claim_no = r1;
            return this;
        }

        public Builder country_code(String r1) {
            this.country_code = r1;
            return this;
        }

        public Builder lang(String r1) {
            this.lang = r1;
            return this;
        }

        public Builder mobile(String r1) {
            this.mobile = r1;
            return this;
        }

        public Builder nonce(String r1) {
            this.nonce = r1;
            return this;
        }

        public Builder sms_code(String r1) {
            this.sms_code = r1;
            return this;
        }

        public Builder ts(String r1) {
            this.ts = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<QueryAccountClaimReq> r0 = ProtoAdapter.newMessageAdapter(QueryAccountClaimReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public QueryAccountClaimReq(String r10, String r11, String r12, String r13, String r14, String r15, String r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public QueryAccountClaimReq(String r2, String r3, String r4, String r5, String r6, String r7, String r8, ByteString r9) {
        super(ADAPTER, r9);
        this.claim_no = r2;
        this.lang = r3;
        this.mobile = r4;
        this.country_code = r5;
        this.sms_code = r6;
        this.nonce = r7;
        this.ts = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof QueryAccountClaimReq) == true) goto L8;
        return false;
    L8:
        QueryAccountClaimReq r6 = (QueryAccountClaimReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.claim_no, r6.claim_no) == false) goto L25;
        if (Internal.equals(this.lang, r6.lang) == false) goto L25;
        if (Internal.equals(this.mobile, r6.mobile) == false) goto L25;
        if (Internal.equals(this.country_code, r6.country_code) == false) goto L25;
        if (Internal.equals(this.sms_code, r6.sms_code) == false) goto L25;
        if (Internal.equals(this.nonce, r6.nonce) == false) goto L25;
        if (Internal.equals(this.ts, r6.ts) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.claim_no;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.lang;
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
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.sms_code;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.nonce;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.ts;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
    L27:
        r19 = 0;
        goto L28
    L23:
        r16 = 0;
        goto L24
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L33:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.claim_no = this.claim_no;
        r0.lang = this.lang;
        r0.mobile = this.mobile;
        r0.country_code = this.country_code;
        r0.sms_code = this.sms_code;
        r0.nonce = this.nonce;
        r0.ts = this.ts;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
