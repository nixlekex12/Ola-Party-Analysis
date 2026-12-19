package net.ihago.ymicro.srv.uaasadmin;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CreateAccountClaimReq extends AndroidMessage<CreateAccountClaimReq, Builder> {
    public static final ProtoAdapter<CreateAccountClaimReq> ADAPTER = null;
    public static final Parcelable.Creator<CreateAccountClaimReq> CREATOR = null;
    public static final String DEFAULT_NONCE = "";
    public static final String DEFAULT_SMS_CODE = "";
    public static final String DEFAULT_TS = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.ymicro.srv.uaasadmin.ClientEvidence#ADAPTER", tag = 3)
    public final ClientEvidence evidence;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String nonce;

    @WireField(adapter = "net.ihago.ymicro.srv.uaasadmin.WorkOrder#ADAPTER", tag = 2)
    public final WorkOrder order;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String sms_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String ts;

    public static final class Builder extends Message.Builder<CreateAccountClaimReq, Builder> {
        public ClientEvidence evidence;
        public String nonce;
        public WorkOrder order;
        public String sms_code;
        public String ts;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CreateAccountClaimReq build() {
            return new CreateAccountClaimReq(this.order, this.evidence, this.sms_code, this.nonce, this.ts, super.buildUnknownFields());
        }

        public Builder evidence(ClientEvidence r1) {
            this.evidence = r1;
            return this;
        }

        public Builder nonce(String r1) {
            this.nonce = r1;
            return this;
        }

        public Builder order(WorkOrder r1) {
            this.order = r1;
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
        ProtoAdapter<CreateAccountClaimReq> r0 = ProtoAdapter.newMessageAdapter(CreateAccountClaimReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public CreateAccountClaimReq(WorkOrder r8, ClientEvidence r9, String r10, String r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public CreateAccountClaimReq(WorkOrder r2, ClientEvidence r3, String r4, String r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.order = r2;
        this.evidence = r3;
        this.sms_code = r4;
        this.nonce = r5;
        this.ts = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CreateAccountClaimReq) == true) goto L8;
        return false;
    L8:
        CreateAccountClaimReq r6 = (CreateAccountClaimReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.order, r6.order) == false) goto L21;
        if (Internal.equals(this.evidence, r6.evidence) == false) goto L21;
        if (Internal.equals(this.sms_code, r6.sms_code) == false) goto L21;
        if (Internal.equals(this.nonce, r6.nonce) == false) goto L21;
        if (Internal.equals(this.ts, r6.ts) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        WorkOrder r2 = this.order;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        ClientEvidence r6 = this.evidence;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.sms_code;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.nonce;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.ts;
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
        r0.order = this.order;
        r0.evidence = this.evidence;
        r0.sms_code = this.sms_code;
        r0.nonce = this.nonce;
        r0.ts = this.ts;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
