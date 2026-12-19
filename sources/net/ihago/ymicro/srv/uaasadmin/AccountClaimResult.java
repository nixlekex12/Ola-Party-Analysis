package net.ihago.ymicro.srv.uaasadmin;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AccountClaimResult extends AndroidMessage<AccountClaimResult, Builder> {
    public static final ProtoAdapter<AccountClaimResult> ADAPTER = null;
    public static final Parcelable.Creator<AccountClaimResult> CREATOR = null;
    public static final ClaimStatus DEFAULT_STATUS = null;
    public static final Long DEFAULT_SUBMIT_TIMESTAMP = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _status_value;

    @WireField(adapter = "net.ihago.ymicro.srv.uaasadmin.AccountClaimAuditInfo#ADAPTER", tag = 4)
    public final AccountClaimAuditInfo audit;

    @WireField(adapter = "net.ihago.ymicro.srv.uaasadmin.ClientEvidence#ADAPTER", tag = 3)
    public final ClientEvidence evidence;

    @WireField(adapter = "net.ihago.ymicro.srv.uaasadmin.ClaimStatus#ADAPTER", tag = 2)
    public final ClaimStatus status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long submit_timestamp;

    public static final class Builder extends Message.Builder<AccountClaimResult, Builder> {
        private int _status_value;
        public AccountClaimAuditInfo audit;
        public ClientEvidence evidence;
        public ClaimStatus status;
        public long submit_timestamp;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._status_value = r1;
            return r1;
        }

        public Builder audit(AccountClaimAuditInfo r1) {
            this.audit = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AccountClaimResult build() {
            return new AccountClaimResult(this.status, this._status_value, this.evidence, this.audit, Long.valueOf(this.submit_timestamp), super.buildUnknownFields());
        }

        public Builder evidence(ClientEvidence r1) {
            this.evidence = r1;
            return this;
        }

        public Builder status(ClaimStatus r2) {
            this.status = r2;
            if (r2 == ClaimStatus.UNRECOGNIZED) goto L5;
            this._status_value = r2.getValue();
        L5:
            return this;
        }

        public Builder submit_timestamp(Long r3) {
            this.submit_timestamp = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<AccountClaimResult> r0 = ProtoAdapter.newMessageAdapter(AccountClaimResult.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_STATUS = ClaimStatus.kCSDefault;
        DEFAULT_SUBMIT_TIMESTAMP = 0L;
    }

    public AccountClaimResult(ClaimStatus r8, int r9, ClientEvidence r10, AccountClaimAuditInfo r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public AccountClaimResult(ClaimStatus r2, int r3, ClientEvidence r4, AccountClaimAuditInfo r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        DEFAULT_STATUS.getValue();
        this.status = r2;
        this._status_value = r3;
        this.evidence = r4;
        this.audit = r5;
        this.submit_timestamp = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AccountClaimResult) == true) goto L8;
        return false;
    L8:
        AccountClaimResult r6 = (AccountClaimResult) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.status, r6.status) == false) goto L21;
        if (Internal.equals(Integer.valueOf(this._status_value), Integer.valueOf(r6._status_value)) == false) goto L21;
        if (Internal.equals(this.evidence, r6.evidence) == false) goto L21;
        if (Internal.equals(this.audit, r6.audit) == false) goto L21;
        if (Internal.equals(this.submit_timestamp, r6.submit_timestamp) == false) goto L21;
        return true;
    }

    public final int getStatusValue() {
        return this._status_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        ClaimStatus r2 = this.status;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this._status_value) * 37;
        ClientEvidence r6 = this.evidence;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        AccountClaimAuditInfo r9 = this.audit;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.submit_timestamp;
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
        r0.status = this.status;
        Builder.access$002(r0, this._status_value);
        r0.evidence = this.evidence;
        r0.audit = this.audit;
        r0.submit_timestamp = this.submit_timestamp.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
