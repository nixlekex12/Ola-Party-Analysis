package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ServerLeaveReq extends AndroidMessage<ServerLeaveReq, Builder> {
    public static final ProtoAdapter<ServerLeaveReq> ADAPTER = null;
    public static final Parcelable.Creator<ServerLeaveReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Integer DEFAULT_LEAVEREASON = null;
    public static final Boolean DEFAULT_ONLY_CLEAN_INROOM = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer leaveReason;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean only_clean_inroom;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<ServerLeaveReq, Builder> {
        public String cid;
        public int leaveReason;
        public boolean only_clean_inroom;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ServerLeaveReq build() {
            return new ServerLeaveReq(Long.valueOf(this.uid), this.cid, Integer.valueOf(this.leaveReason), Boolean.valueOf(this.only_clean_inroom), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder leaveReason(Integer r1) {
            this.leaveReason = r1.intValue();
            return this;
        }

        public Builder only_clean_inroom(Boolean r1) {
            this.only_clean_inroom = r1.booleanValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ServerLeaveReq> r0 = ProtoAdapter.newMessageAdapter(ServerLeaveReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_LEAVEREASON = 0;
        DEFAULT_ONLY_CLEAN_INROOM = Boolean.FALSE;
    }

    public ServerLeaveReq(Long r7, String r8, Integer r9, Boolean r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public ServerLeaveReq(Long r2, String r3, Integer r4, Boolean r5, ByteString r6) {
        super(ADAPTER, r6);
        this.uid = r2;
        this.cid = r3;
        this.leaveReason = r4;
        this.only_clean_inroom = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ServerLeaveReq) == true) goto L8;
        return false;
    L8:
        ServerLeaveReq r6 = (ServerLeaveReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L19;
        if (Internal.equals(this.cid, r6.cid) == false) goto L19;
        if (Internal.equals(this.leaveReason, r6.leaveReason) == false) goto L19;
        if (Internal.equals(this.only_clean_inroom, r6.only_clean_inroom) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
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
        Integer r9 = this.leaveReason;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.only_clean_inroom;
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
        r0.uid = this.uid.longValue();
        r0.cid = this.cid;
        r0.leaveReason = this.leaveReason.intValue();
        r0.only_clean_inroom = this.only_clean_inroom.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
