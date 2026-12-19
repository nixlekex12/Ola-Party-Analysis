package net.ihago.ymicro.srv.uaasadmin;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AccountClaimAuditInfo extends AndroidMessage<AccountClaimAuditInfo, Builder> {
    public static final ProtoAdapter<AccountClaimAuditInfo> ADAPTER = null;
    public static final Parcelable.Creator<AccountClaimAuditInfo> CREATOR = null;
    public static final String DEFAULT_APPLY_OPER = "";
    public static final String DEFAULT_AUDIT_OPER = "";
    public static final Long DEFAULT_AUDIT_TIMESTAMP = null;
    public static final String DEFAULT_CLAIM_NO = "";
    public static final String DEFAULT_REMARK = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String apply_oper;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String audit_oper;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long audit_timestamp;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String claim_no;

    @WireField(adapter = "net.ihago.ymicro.srv.uaasadmin.AuditOpinion#ADAPTER", tag = 7)
    public final AuditOpinion options;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String remark;

    public static final class Builder extends Message.Builder<AccountClaimAuditInfo, Builder> {
        public String apply_oper;
        public String audit_oper;
        public long audit_timestamp;
        public String claim_no;
        public AuditOpinion options;
        public String remark;

        public Builder() {
        }

        public Builder apply_oper(String r1) {
            this.apply_oper = r1;
            return this;
        }

        public Builder audit_oper(String r1) {
            this.audit_oper = r1;
            return this;
        }

        public Builder audit_timestamp(Long r3) {
            this.audit_timestamp = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AccountClaimAuditInfo build() {
            return new AccountClaimAuditInfo(this.claim_no, Long.valueOf(this.audit_timestamp), this.audit_oper, this.apply_oper, this.remark, this.options, super.buildUnknownFields());
        }

        public Builder claim_no(String r1) {
            this.claim_no = r1;
            return this;
        }

        public Builder options(AuditOpinion r1) {
            this.options = r1;
            return this;
        }

        public Builder remark(String r1) {
            this.remark = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<AccountClaimAuditInfo> r0 = ProtoAdapter.newMessageAdapter(AccountClaimAuditInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_AUDIT_TIMESTAMP = 0L;
    }

    public AccountClaimAuditInfo(String r9, Long r10, String r11, String r12, String r13, AuditOpinion r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public AccountClaimAuditInfo(String r2, Long r3, String r4, String r5, String r6, AuditOpinion r7, ByteString r8) {
        super(ADAPTER, r8);
        this.claim_no = r2;
        this.audit_timestamp = r3;
        this.audit_oper = r4;
        this.apply_oper = r5;
        this.remark = r6;
        this.options = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AccountClaimAuditInfo) == true) goto L8;
        return false;
    L8:
        AccountClaimAuditInfo r6 = (AccountClaimAuditInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.claim_no, r6.claim_no) == false) goto L23;
        if (Internal.equals(this.audit_timestamp, r6.audit_timestamp) == false) goto L23;
        if (Internal.equals(this.audit_oper, r6.audit_oper) == false) goto L23;
        if (Internal.equals(this.apply_oper, r6.apply_oper) == false) goto L23;
        if (Internal.equals(this.remark, r6.remark) == false) goto L23;
        if (Internal.equals(this.options, r6.options) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.claim_no;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.audit_timestamp;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.audit_oper;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.apply_oper;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.remark;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        AuditOpinion r18 = this.options;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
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
    L29:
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
        r0.audit_timestamp = this.audit_timestamp.longValue();
        r0.audit_oper = this.audit_oper;
        r0.apply_oper = this.apply_oper;
        r0.remark = this.remark;
        r0.options = this.options;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
