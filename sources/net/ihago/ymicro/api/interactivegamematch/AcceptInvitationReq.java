package net.ihago.ymicro.api.interactivegamematch;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AcceptInvitationReq extends AndroidMessage<AcceptInvitationReq, Builder> {
    public static final ProtoAdapter<AcceptInvitationReq> ADAPTER = null;
    public static final Parcelable.Creator<AcceptInvitationReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final String DEFAULT_GID = "";
    public static final Long DEFAULT_INVITER_UID = null;
    public static final String DEFAULT_INVITE_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String gid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String invite_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long inviter_uid;

    public static final class Builder extends Message.Builder<AcceptInvitationReq, Builder> {
        public String cid;
        public String gid;
        public String invite_id;
        public long inviter_uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AcceptInvitationReq build() {
            return new AcceptInvitationReq(Long.valueOf(this.inviter_uid), this.invite_id, this.gid, this.cid, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder gid(String r1) {
            this.gid = r1;
            return this;
        }

        public Builder invite_id(String r1) {
            this.invite_id = r1;
            return this;
        }

        public Builder inviter_uid(Long r3) {
            this.inviter_uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<AcceptInvitationReq> r0 = ProtoAdapter.newMessageAdapter(AcceptInvitationReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_INVITER_UID = 0L;
    }

    public AcceptInvitationReq(Long r7, String r8, String r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public AcceptInvitationReq(Long r2, String r3, String r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.inviter_uid = r2;
        this.invite_id = r3;
        this.gid = r4;
        this.cid = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AcceptInvitationReq) == true) goto L8;
        return false;
    L8:
        AcceptInvitationReq r6 = (AcceptInvitationReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.inviter_uid, r6.inviter_uid) == false) goto L19;
        if (Internal.equals(this.invite_id, r6.invite_id) == false) goto L19;
        if (Internal.equals(this.gid, r6.gid) == false) goto L19;
        if (Internal.equals(this.cid, r6.cid) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.inviter_uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.invite_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.gid;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.cid;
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
        r0.inviter_uid = this.inviter_uid.longValue();
        r0.invite_id = this.invite_id;
        r0.gid = this.gid;
        r0.cid = this.cid;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
