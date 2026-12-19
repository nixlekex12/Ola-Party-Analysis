package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CallJoinAlreadyRoomReq extends AndroidMessage<CallJoinAlreadyRoomReq, Builder> {
    public static final ProtoAdapter<CallJoinAlreadyRoomReq> ADAPTER = null;
    public static final Parcelable.Creator<CallJoinAlreadyRoomReq> CREATOR = null;
    public static final String DEFAULT_FID = "";
    public static final String DEFAULT_RID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String fid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String rid;

    public static final class Builder extends Message.Builder<CallJoinAlreadyRoomReq, Builder> {
        public String fid;
        public String rid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CallJoinAlreadyRoomReq build() {
            return new CallJoinAlreadyRoomReq(this.fid, this.rid, super.buildUnknownFields());
        }

        public Builder fid(String r1) {
            this.fid = r1;
            return this;
        }

        public Builder rid(String r1) {
            this.rid = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<CallJoinAlreadyRoomReq> r0 = ProtoAdapter.newMessageAdapter(CallJoinAlreadyRoomReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public CallJoinAlreadyRoomReq(String r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public CallJoinAlreadyRoomReq(String r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.fid = r2;
        this.rid = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CallJoinAlreadyRoomReq) == true) goto L8;
        return false;
    L8:
        CallJoinAlreadyRoomReq r6 = (CallJoinAlreadyRoomReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.fid, r6.fid) == false) goto L15;
        if (Internal.equals(this.rid, r6.rid) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.fid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.rid;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.fid = this.fid;
        r0.rid = this.rid;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
