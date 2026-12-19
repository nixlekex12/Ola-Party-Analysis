package net.ihago.money.api.broadcast;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MoneyBroadCast extends AndroidMessage<MoneyBroadCast, Builder> {
    public static final ProtoAdapter<MoneyBroadCast> ADAPTER = null;
    public static final Parcelable.Creator<MoneyBroadCast> CREATOR = null;
    public static final BroadCastUri DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "net.ihago.money.api.broadcast.AllRoomOnlineBroadCast#ADAPTER", tag = 12)
    public final AllRoomOnlineBroadCast all_room_online;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.money.api.broadcast.RoomIDOnlineBroadCast#ADAPTER", tag = 11)
    public final RoomIDOnlineBroadCast roomid_online;

    @WireField(adapter = "net.ihago.money.api.broadcast.SvgaBroadCast#ADAPTER", tag = 13)
    public final SvgaBroadCast svga_broadcast;

    @WireField(adapter = "net.ihago.money.api.broadcast.SvgaBroadCastWithPluginType#ADAPTER", tag = 14)
    public final SvgaBroadCastWithPluginType svga_broadcast_new;

    @WireField(adapter = "net.ihago.money.api.broadcast.BroadCastUri#ADAPTER", tag = 2)
    public final BroadCastUri uri;

    public static final class Builder extends Message.Builder<MoneyBroadCast, Builder> {
        private int _uri_value;
        public AllRoomOnlineBroadCast all_room_online;
        public Header header;
        public RoomIDOnlineBroadCast roomid_online;
        public SvgaBroadCast svga_broadcast;
        public SvgaBroadCastWithPluginType svga_broadcast_new;
        public BroadCastUri uri;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._uri_value = r1;
            return r1;
        }

        public Builder all_room_online(AllRoomOnlineBroadCast r1) {
            this.all_room_online = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MoneyBroadCast build() {
            return new MoneyBroadCast(this.header, this.uri, this._uri_value, this.roomid_online, this.all_room_online, this.svga_broadcast, this.svga_broadcast_new, super.buildUnknownFields());
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder roomid_online(RoomIDOnlineBroadCast r1) {
            this.roomid_online = r1;
            return this;
        }

        public Builder svga_broadcast(SvgaBroadCast r1) {
            this.svga_broadcast = r1;
            return this;
        }

        public Builder svga_broadcast_new(SvgaBroadCastWithPluginType r1) {
            this.svga_broadcast_new = r1;
            return this;
        }

        public Builder uri(BroadCastUri r2) {
            this.uri = r2;
            if (r2 == BroadCastUri.UNRECOGNIZED) goto L5;
            this._uri_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<MoneyBroadCast> r0 = ProtoAdapter.newMessageAdapter(MoneyBroadCast.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = BroadCastUri.kUriNone;
    }

    public MoneyBroadCast(Header r10, BroadCastUri r11, int r12, RoomIDOnlineBroadCast r13, AllRoomOnlineBroadCast r14, SvgaBroadCast r15, SvgaBroadCastWithPluginType r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public MoneyBroadCast(Header r2, BroadCastUri r3, int r4, RoomIDOnlineBroadCast r5, AllRoomOnlineBroadCast r6, SvgaBroadCast r7, SvgaBroadCastWithPluginType r8, ByteString r9) {
        super(ADAPTER, r9);
        DEFAULT_URI.getValue();
        this.header = r2;
        this.uri = r3;
        this._uri_value = r4;
        this.roomid_online = r5;
        this.all_room_online = r6;
        this.svga_broadcast = r7;
        this.svga_broadcast_new = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MoneyBroadCast) == true) goto L8;
        return false;
    L8:
        MoneyBroadCast r6 = (MoneyBroadCast) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L25;
        if (Internal.equals(this.uri, r6.uri) == false) goto L25;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L25;
        if (Internal.equals(this.roomid_online, r6.roomid_online) == false) goto L25;
        if (Internal.equals(this.all_room_online, r6.all_room_online) == false) goto L25;
        if (Internal.equals(this.svga_broadcast, r6.svga_broadcast) == false) goto L25;
        if (Internal.equals(this.svga_broadcast_new, r6.svga_broadcast_new) == false) goto L25;
        return true;
    }

    public final int getUriValue() {
        return this._uri_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        BroadCastUri r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._uri_value) * 37;
        RoomIDOnlineBroadCast r9 = this.roomid_online;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        AllRoomOnlineBroadCast r12 = this.all_room_online;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        SvgaBroadCast r15 = this.svga_broadcast;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        SvgaBroadCastWithPluginType r18 = this.svga_broadcast_new;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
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
    L29:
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
        r0.roomid_online = this.roomid_online;
        r0.all_room_online = this.all_room_online;
        r0.svga_broadcast = this.svga_broadcast;
        r0.svga_broadcast_new = this.svga_broadcast_new;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
