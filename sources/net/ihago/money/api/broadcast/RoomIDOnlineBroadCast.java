package net.ihago.money.api.broadcast;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RoomIDOnlineBroadCast extends AndroidMessage<RoomIDOnlineBroadCast, Builder> {
    public static final ProtoAdapter<RoomIDOnlineBroadCast> ADAPTER = null;
    public static final Parcelable.Creator<RoomIDOnlineBroadCast> CREATOR = null;
    public static final String DEFAULT_BROADCAST_PAYLOAD = "";
    public static final String DEFAULT_MSG = "";
    public static final String DEFAULT_ROOM_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String broadcast_payload;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String room_id;

    public static final class Builder extends Message.Builder<RoomIDOnlineBroadCast, Builder> {
        public String broadcast_payload;
        public String msg;
        public String room_id;

        public Builder() {
        }

        public Builder broadcast_payload(String r1) {
            this.broadcast_payload = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RoomIDOnlineBroadCast build() {
            return new RoomIDOnlineBroadCast(this.msg, this.broadcast_payload, this.room_id, super.buildUnknownFields());
        }

        public Builder msg(String r1) {
            this.msg = r1;
            return this;
        }

        public Builder room_id(String r1) {
            this.room_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RoomIDOnlineBroadCast> r0 = ProtoAdapter.newMessageAdapter(RoomIDOnlineBroadCast.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public RoomIDOnlineBroadCast(String r2, String r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public RoomIDOnlineBroadCast(String r2, String r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.msg = r2;
        this.broadcast_payload = r3;
        this.room_id = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RoomIDOnlineBroadCast) == true) goto L8;
        return false;
    L8:
        RoomIDOnlineBroadCast r6 = (RoomIDOnlineBroadCast) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.msg, r6.msg) == false) goto L17;
        if (Internal.equals(this.broadcast_payload, r6.broadcast_payload) == false) goto L17;
        if (Internal.equals(this.room_id, r6.room_id) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.msg;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.broadcast_payload;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.room_id;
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
        r0.msg = this.msg;
        r0.broadcast_payload = this.broadcast_payload;
        r0.room_id = this.room_id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
