package net.ihago.game.api.growthtask;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ReportInviteFriendTaskReq extends AndroidMessage<ReportInviteFriendTaskReq, Builder> {
    public static final ProtoAdapter<ReportInviteFriendTaskReq> ADAPTER = null;
    public static final Parcelable.Creator<ReportInviteFriendTaskReq> CREATOR = null;
    public static final Long DEFAULT_FRIEND_UID = null;
    public static final String DEFAULT_GID = "";
    public static final String DEFAULT_SESSION_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long friend_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String gid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String session_id;

    public static final class Builder extends Message.Builder<ReportInviteFriendTaskReq, Builder> {
        public long friend_uid;
        public String gid;
        public String session_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ReportInviteFriendTaskReq build() {
            return new ReportInviteFriendTaskReq(this.gid, Long.valueOf(this.friend_uid), this.session_id, super.buildUnknownFields());
        }

        public Builder friend_uid(Long r3) {
            this.friend_uid = r3.longValue();
            return this;
        }

        public Builder gid(String r1) {
            this.gid = r1;
            return this;
        }

        public Builder session_id(String r1) {
            this.session_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ReportInviteFriendTaskReq> r0 = ProtoAdapter.newMessageAdapter(ReportInviteFriendTaskReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_FRIEND_UID = 0L;
    }

    public ReportInviteFriendTaskReq(String r2, Long r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public ReportInviteFriendTaskReq(String r2, Long r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.gid = r2;
        this.friend_uid = r3;
        this.session_id = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ReportInviteFriendTaskReq) == true) goto L8;
        return false;
    L8:
        ReportInviteFriendTaskReq r6 = (ReportInviteFriendTaskReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.gid, r6.gid) == false) goto L17;
        if (Internal.equals(this.friend_uid, r6.friend_uid) == false) goto L17;
        if (Internal.equals(this.session_id, r6.session_id) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.gid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.friend_uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.session_id;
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
        r0.gid = this.gid;
        r0.friend_uid = this.friend_uid.longValue();
        r0.session_id = this.session_id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
