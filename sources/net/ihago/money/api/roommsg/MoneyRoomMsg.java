package net.ihago.money.api.roommsg;

import android.os.Parcelable;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MoneyRoomMsg extends AndroidMessage<MoneyRoomMsg, Builder> {
    public static final ProtoAdapter<MoneyRoomMsg> ADAPTER = null;
    public static final Parcelable.Creator<MoneyRoomMsg> CREATOR = null;
    public static final MsgBroadCastUri DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "net.ihago.money.api.roommsg.AllRoomOnlineMsgBroadCast#ADAPTER", tag = 12)
    public final AllRoomOnlineMsgBroadCast all_room_msg;

    @WireField(adapter = "net.ihago.money.api.roommsg.AllRoomOnlineMuchMsgBroadCast#ADAPTER", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final AllRoomOnlineMuchMsgBroadCast all_room_much_msg;

    @WireField(adapter = "net.ihago.money.api.roommsg.BulletScreenBroadCast#ADAPTER", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final BulletScreenBroadCast bullet_screen;

    @WireField(adapter = "net.ihago.money.api.roommsg.RoomIdOnlineMuchMsgBroadCast#ADAPTER", tag = 21)
    public final RoomIdOnlineMuchMsgBroadCast every_room_much_msg;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.money.api.roommsg.RoomMsgBroadCast#ADAPTER", tag = 30)
    public final RoomMsgBroadCast room_msg;

    @WireField(adapter = "net.ihago.money.api.roommsg.RoomIdOnlineMsgBroadCast#ADAPTER", tag = 11)
    public final RoomIdOnlineMsgBroadCast roomid_msg;

    @WireField(adapter = "net.ihago.money.api.roommsg.MsgBroadCastUri#ADAPTER", tag = 2)
    public final MsgBroadCastUri uri;

    public static final class Builder extends Message.Builder<MoneyRoomMsg, Builder> {
        private int _uri_value;
        public AllRoomOnlineMsgBroadCast all_room_msg;
        public AllRoomOnlineMuchMsgBroadCast all_room_much_msg;
        public BulletScreenBroadCast bullet_screen;
        public RoomIdOnlineMuchMsgBroadCast every_room_much_msg;
        public Header header;
        public RoomMsgBroadCast room_msg;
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

        public Builder all_room_much_msg(AllRoomOnlineMuchMsgBroadCast r1) {
            this.all_room_much_msg = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MoneyRoomMsg build() {
            return new MoneyRoomMsg(this.header, this.uri, this._uri_value, this.roomid_msg, this.all_room_msg, this.every_room_much_msg, this.all_room_much_msg, this.room_msg, this.bullet_screen, super.buildUnknownFields());
        }

        public Builder bullet_screen(BulletScreenBroadCast r1) {
            this.bullet_screen = r1;
            return this;
        }

        public Builder every_room_much_msg(RoomIdOnlineMuchMsgBroadCast r1) {
            this.every_room_much_msg = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder room_msg(RoomMsgBroadCast r1) {
            this.room_msg = r1;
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
        ProtoAdapter<MoneyRoomMsg> r0 = ProtoAdapter.newMessageAdapter(MoneyRoomMsg.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = MsgBroadCastUri.kUriNone;
    }

    public MoneyRoomMsg(Header r12, MsgBroadCastUri r13, int r14, RoomIdOnlineMsgBroadCast r15, AllRoomOnlineMsgBroadCast r16, RoomIdOnlineMuchMsgBroadCast r17, AllRoomOnlineMuchMsgBroadCast r18, RoomMsgBroadCast r19, BulletScreenBroadCast r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public MoneyRoomMsg(Header r2, MsgBroadCastUri r3, int r4, RoomIdOnlineMsgBroadCast r5, AllRoomOnlineMsgBroadCast r6, RoomIdOnlineMuchMsgBroadCast r7, AllRoomOnlineMuchMsgBroadCast r8, RoomMsgBroadCast r9, BulletScreenBroadCast r10, ByteString r11) {
        super(ADAPTER, r11);
        DEFAULT_URI.getValue();
        this.header = r2;
        this.uri = r3;
        this._uri_value = r4;
        this.roomid_msg = r5;
        this.all_room_msg = r6;
        this.every_room_much_msg = r7;
        this.all_room_much_msg = r8;
        this.room_msg = r9;
        this.bullet_screen = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MoneyRoomMsg) == true) goto L8;
        return false;
    L8:
        MoneyRoomMsg r6 = (MoneyRoomMsg) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L29;
        if (Internal.equals(this.uri, r6.uri) == false) goto L29;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L29;
        if (Internal.equals(this.roomid_msg, r6.roomid_msg) == false) goto L29;
        if (Internal.equals(this.all_room_msg, r6.all_room_msg) == false) goto L29;
        if (Internal.equals(this.every_room_much_msg, r6.every_room_much_msg) == false) goto L29;
        if (Internal.equals(this.all_room_much_msg, r6.all_room_much_msg) == false) goto L29;
        if (Internal.equals(this.room_msg, r6.room_msg) == false) goto L29;
        if (Internal.equals(this.bullet_screen, r6.bullet_screen) == false) goto L29;
        return true;
    }

    public final int getUriValue() {
        return this._uri_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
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
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        RoomIdOnlineMuchMsgBroadCast r15 = this.every_room_much_msg;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        AllRoomOnlineMuchMsgBroadCast r18 = this.all_room_much_msg;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        RoomMsgBroadCast r21 = this.room_msg;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        BulletScreenBroadCast r24 = this.bullet_screen;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = r23 + r3;
        this.hashCode = r25;
        return r25;
    L31:
        r22 = 0;
        goto L32
    L27:
        r19 = 0;
        goto L28
    L23:
        r16 = 0;
        goto L24
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L37:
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
        r0.every_room_much_msg = this.every_room_much_msg;
        r0.all_room_much_msg = this.all_room_much_msg;
        r0.room_msg = this.room_msg;
        r0.bullet_screen = this.bullet_screen;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
