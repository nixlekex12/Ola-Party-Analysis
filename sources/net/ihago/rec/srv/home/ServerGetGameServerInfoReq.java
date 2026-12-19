package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ServerGetGameServerInfoReq extends AndroidMessage<ServerGetGameServerInfoReq, Builder> {
    public static final ProtoAdapter<ServerGetGameServerInfoReq> ADAPTER = null;
    public static final Parcelable.Creator<ServerGetGameServerInfoReq> CREATOR = null;
    public static final Integer DEFAULT_GROUPID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer groupId;

    public static final class Builder extends Message.Builder<ServerGetGameServerInfoReq, Builder> {
        public int groupId;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ServerGetGameServerInfoReq build() {
            return new ServerGetGameServerInfoReq(Integer.valueOf(this.groupId), super.buildUnknownFields());
        }

        public Builder groupId(Integer r1) {
            this.groupId = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ServerGetGameServerInfoReq> r0 = ProtoAdapter.newMessageAdapter(ServerGetGameServerInfoReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GROUPID = 0;
    }

    public ServerGetGameServerInfoReq(Integer r2) {
        this(r2, ByteString.EMPTY);
    }

    public ServerGetGameServerInfoReq(Integer r2, ByteString r3) {
        super(ADAPTER, r3);
        this.groupId = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ServerGetGameServerInfoReq) == true) goto L8;
        return false;
    L8:
        ServerGetGameServerInfoReq r6 = (ServerGetGameServerInfoReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.groupId, r6.groupId) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.groupId;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.groupId = this.groupId.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
