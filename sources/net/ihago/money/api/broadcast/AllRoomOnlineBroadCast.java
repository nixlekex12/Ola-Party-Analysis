package net.ihago.money.api.broadcast;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AllRoomOnlineBroadCast extends AndroidMessage<AllRoomOnlineBroadCast, Builder> {
    public static final ProtoAdapter<AllRoomOnlineBroadCast> ADAPTER = null;
    public static final Parcelable.Creator<AllRoomOnlineBroadCast> CREATOR = null;
    public static final String DEFAULT_BROADCAST_PAYLOAD = "";
    public static final String DEFAULT_MSG = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String broadcast_payload;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String msg;

    public static final class Builder extends Message.Builder<AllRoomOnlineBroadCast, Builder> {
        public String broadcast_payload;
        public String msg;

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
        public AllRoomOnlineBroadCast build() {
            return new AllRoomOnlineBroadCast(this.msg, this.broadcast_payload, super.buildUnknownFields());
        }

        public Builder msg(String r1) {
            this.msg = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<AllRoomOnlineBroadCast> r0 = ProtoAdapter.newMessageAdapter(AllRoomOnlineBroadCast.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public AllRoomOnlineBroadCast(String r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public AllRoomOnlineBroadCast(String r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.msg = r2;
        this.broadcast_payload = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AllRoomOnlineBroadCast) == true) goto L8;
        return false;
    L8:
        AllRoomOnlineBroadCast r6 = (AllRoomOnlineBroadCast) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.msg, r6.msg) == false) goto L15;
        if (Internal.equals(this.broadcast_payload, r6.broadcast_payload) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.msg;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.broadcast_payload;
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
        r0.msg = this.msg;
        r0.broadcast_payload = this.broadcast_payload;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
