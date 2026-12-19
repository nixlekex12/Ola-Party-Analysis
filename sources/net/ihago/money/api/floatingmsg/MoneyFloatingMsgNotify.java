package net.ihago.money.api.floatingmsg;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MoneyFloatingMsgNotify extends AndroidMessage<MoneyFloatingMsgNotify, Builder> {
    public static final ProtoAdapter<MoneyFloatingMsgNotify> ADAPTER = null;
    public static final Parcelable.Creator<MoneyFloatingMsgNotify> CREATOR = null;
    public static final MsgBroadCastUri DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "net.ihago.money.api.floatingmsg.AllRoomOnlineMsgBroadCast#ADAPTER", tag = 12)
    public final AllRoomOnlineMsgBroadCast all_room_msg;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.money.api.floatingmsg.RoomIdOnlineMsgBroadCast#ADAPTER", tag = 11)
    public final RoomIdOnlineMsgBroadCast roomid_msg;

    @WireField(adapter = "net.ihago.money.api.floatingmsg.MsgBroadCastUri#ADAPTER", tag = 2)
    public final MsgBroadCastUri uri;

    public static final class Builder extends Message.Builder<MoneyFloatingMsgNotify, Builder> {
        private int _uri_value;
        public AllRoomOnlineMsgBroadCast all_room_msg;
        public Header header;
        public RoomIdOnlineMsgBroadCast roomid_msg;
        public MsgBroadCastUri uri;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._uri_value = r1;
            return r1;
        }

        public Builder all_room_msg(AllRoomOnlineMsgBroadCast r1) {
            this.all_room_msg = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MoneyFloatingMsgNotify build() {
            return new MoneyFloatingMsgNotify(this.header, this.uri, this._uri_value, this.roomid_msg, this.all_room_msg, super.buildUnknownFields());
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder roomid_msg(RoomIdOnlineMsgBroadCast r1) {
            this.roomid_msg = r1;
            return this;
        }

        public Builder uri(MsgBroadCastUri r2) {
            this.uri = r2;
            if (r2 == MsgBroadCastUri.UNRECOGNIZED) goto L5;
            this._uri_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<MoneyFloatingMsgNotify> r0 = ProtoAdapter.newMessageAdapter(MoneyFloatingMsgNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = MsgBroadCastUri.kUriNone;
    }

    public MoneyFloatingMsgNotify(Header r8, MsgBroadCastUri r9, int r10, RoomIdOnlineMsgBroadCast r11, AllRoomOnlineMsgBroadCast r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public MoneyFloatingMsgNotify(Header r2, MsgBroadCastUri r3, int r4, RoomIdOnlineMsgBroadCast r5, AllRoomOnlineMsgBroadCast r6, ByteString r7) {
        super(ADAPTER, r7);
        DEFAULT_URI.getValue();
        this.header = r2;
        this.uri = r3;
        this._uri_value = r4;
        this.roomid_msg = r5;
        this.all_room_msg = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MoneyFloatingMsgNotify) == true) goto L8;
        return false;
    L8:
        MoneyFloatingMsgNotify r6 = (MoneyFloatingMsgNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L21;
        if (Internal.equals(this.uri, r6.uri) == false) goto L21;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L21;
        if (Internal.equals(this.roomid_msg, r6.roomid_msg) == false) goto L21;
        if (Internal.equals(this.all_room_msg, r6.all_room_msg) == false) goto L21;
        return true;
    }

    public final int getUriValue() {
        return this._uri_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        MsgBroadCastUri r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._uri_value) * 37;
        RoomIdOnlineMsgBroadCast r9 = this.roomid_msg;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        AllRoomOnlineMsgBroadCast r12 = this.all_room_msg;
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
        r0.header = this.header;
        r0.uri = this.uri;
        Builder.access$002(r0, this._uri_value);
        r0.roomid_msg = this.roomid_msg;
        r0.all_room_msg = this.all_room_msg;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
