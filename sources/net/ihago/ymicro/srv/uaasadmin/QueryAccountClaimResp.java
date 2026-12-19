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
public final class QueryAccountClaimResp extends AndroidMessage<QueryAccountClaimResp, Builder> {
    public static final ProtoAdapter<QueryAccountClaimResp> ADAPTER = null;
    public static final Parcelable.Creator<QueryAccountClaimResp> CREATOR = null;
    public static final String DEFAULT_COUNTRY_CODE = "";
    public static final String DEFAULT_MOBILE = "";
    public static final Long DEFAULT_VID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.ymicro.srv.uaasadmin.AccountClaimResult#ADAPTER", tag = 2)
    public final AccountClaimResult claim_result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String country_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String mobile;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long vid;

    public static final class Builder extends Message.Builder<QueryAccountClaimResp, Builder> {
        public AccountClaimResult claim_result;
        public String country_code;
        public String mobile;
        public Result result;
        public long vid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public QueryAccountClaimResp build() {
            return new QueryAccountClaimResp(this.result, this.claim_result, Long.valueOf(this.vid), this.mobile, this.country_code, super.buildUnknownFields());
        }

        public Builder claim_result(AccountClaimResult r1) {
            this.claim_result = r1;
            return this;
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

        public Builder vid(Long r3) {
            this.vid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<QueryAccountClaimResp> r0 = ProtoAdapter.newMessageAdapter(QueryAccountClaimResp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_VID = 0L;
    }

    public QueryAccountClaimResp(Result r8, AccountClaimResult r9, Long r10, String r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public QueryAccountClaimResp(Result r2, AccountClaimResult r3, Long r4, String r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.claim_result = r3;
        this.vid = r4;
        this.mobile = r5;
        this.country_code = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof QueryAccountClaimResp) == true) goto L8;
        return false;
    L8:
        QueryAccountClaimResp r6 = (QueryAccountClaimResp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.claim_result, r6.claim_result) == false) goto L21;
        if (Internal.equals(this.vid, r6.vid) == false) goto L21;
        if (Internal.equals(this.mobile, r6.mobile) == false) goto L21;
        if (Internal.equals(this.country_code, r6.country_code) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        AccountClaimResult r6 = this.claim_result;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.vid;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.mobile;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.country_code;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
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
    L25:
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
        r0.claim_result = this.claim_result;
        r0.vid = this.vid.longValue();
        r0.mobile = this.mobile;
        r0.country_code = this.country_code;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
