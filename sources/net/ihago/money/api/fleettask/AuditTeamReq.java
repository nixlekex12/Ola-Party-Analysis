package net.ihago.money.api.fleettask;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AuditTeamReq extends AndroidMessage<AuditTeamReq, Builder> {
    public static final ProtoAdapter<AuditTeamReq> ADAPTER = null;
    public static final Parcelable.Creator<AuditTeamReq> CREATOR = null;
    public static final String DEFAULT_AUDIT_ID = "";
    public static final Long DEFAULT_AUDIT_STATUS = null;
    public static final Long DEFAULT_SEQUENCE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String audit_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long audit_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long sequence;

    public static final class Builder extends Message.Builder<AuditTeamReq, Builder> {
        public String audit_id;
        public long audit_status;
        public long sequence;

        public Builder() {
        }

        public Builder audit_id(String r1) {
            this.audit_id = r1;
            return this;
        }

        public Builder audit_status(Long r3) {
            this.audit_status = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AuditTeamReq build() {
            return new AuditTeamReq(Long.valueOf(this.sequence), this.audit_id, Long.valueOf(this.audit_status), super.buildUnknownFields());
        }

        public Builder sequence(Long r3) {
            this.sequence = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<AuditTeamReq> r0 = ProtoAdapter.newMessageAdapter(AuditTeamReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQUENCE = 0L;
        DEFAULT_AUDIT_STATUS = 0L;
    }

    public AuditTeamReq(Long r2, String r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public AuditTeamReq(Long r2, String r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.sequence = r2;
        this.audit_id = r3;
        this.audit_status = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AuditTeamReq) == true) goto L8;
        return false;
    L8:
        AuditTeamReq r6 = (AuditTeamReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.sequence, r6.sequence) == false) goto L17;
        if (Internal.equals(this.audit_id, r6.audit_id) == false) goto L17;
        if (Internal.equals(this.audit_status, r6.audit_status) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.sequence;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.audit_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.audit_status;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.sequence = this.sequence.longValue();
        r0.audit_id = this.audit_id;
        r0.audit_status = this.audit_status.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
