package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SendAmongUsInviteMsgReq extends AndroidMessage<SendAmongUsInviteMsgReq, Builder> {
    public static final ProtoAdapter<SendAmongUsInviteMsgReq> ADAPTER = null;
    public static final Parcelable.Creator<SendAmongUsInviteMsgReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final String DEFAULT_CSEQ = "";
    public static final Integer DEFAULT_INVITE_MSG_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cseq;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer invite_msg_type;

    public static final class Builder extends Message.Builder<SendAmongUsInviteMsgReq, Builder> {
        public String cid;
        public String cseq;
        public int invite_msg_type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SendAmongUsInviteMsgReq build() {
            return new SendAmongUsInviteMsgReq(this.cseq, this.cid, Integer.valueOf(this.invite_msg_type), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder cseq(String r1) {
            this.cseq = r1;
            return this;
        }

        public Builder invite_msg_type(Integer r1) {
            this.invite_msg_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<SendAmongUsInviteMsgReq> r0 = ProtoAdapter.newMessageAdapter(SendAmongUsInviteMsgReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_INVITE_MSG_TYPE = 0;
    }

    public SendAmongUsInviteMsgReq(String r2, String r3, Integer r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public SendAmongUsInviteMsgReq(String r2, String r3, Integer r4, ByteString r5) {
        super(ADAPTER, r5);
        this.cseq = r2;
        this.cid = r3;
        this.invite_msg_type = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SendAmongUsInviteMsgReq) == true) goto L8;
        return false;
    L8:
        SendAmongUsInviteMsgReq r6 = (SendAmongUsInviteMsgReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.cseq, r6.cseq) == false) goto L17;
        if (Internal.equals(this.cid, r6.cid) == false) goto L17;
        if (Internal.equals(this.invite_msg_type, r6.invite_msg_type) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cseq;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.cid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.invite_msg_type;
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
        r0.cseq = this.cseq;
        r0.cid = this.cid;
        r0.invite_msg_type = this.invite_msg_type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
