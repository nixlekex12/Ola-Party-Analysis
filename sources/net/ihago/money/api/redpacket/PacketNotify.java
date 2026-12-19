package net.ihago.money.api.redpacket;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PacketNotify extends AndroidMessage<PacketNotify, Builder> {
    public static final ProtoAdapter<PacketNotify> ADAPTER = null;
    public static final Parcelable.Creator<PacketNotify> CREATOR = null;
    public static final Uri DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.money.api.redpacket.RainNotify#ADAPTER", tag = 10)
    public final RainNotify rain_notify;

    @WireField(adapter = "net.ihago.money.api.redpacket.RoomMsgNotify#ADAPTER", tag = 12)
    public final RoomMsgNotify room_msg_notify;

    @WireField(adapter = "net.ihago.money.api.redpacket.Uri#ADAPTER", tag = 2)
    public final Uri uri;

    @WireField(adapter = "net.ihago.money.api.redpacket.UserGrabNotify#ADAPTER", tag = 13)
    public final UserGrabNotify user_grab_notify;

    @WireField(adapter = "net.ihago.money.api.redpacket.UserJoinNotify#ADAPTER", tag = 11)
    public final UserJoinNotify user_join_notify;

    public static final class Builder extends Message.Builder<PacketNotify, Builder> {
        private int _uri_value;
        public Header header;
        public RainNotify rain_notify;
        public RoomMsgNotify room_msg_notify;
        public Uri uri;
        public UserGrabNotify user_grab_notify;
        public UserJoinNotify user_join_notify;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._uri_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PacketNotify build() {
            return new PacketNotify(this.header, this.uri, this._uri_value, this.rain_notify, this.user_join_notify, this.room_msg_notify, this.user_grab_notify, super.buildUnknownFields());
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder rain_notify(RainNotify r1) {
            this.rain_notify = r1;
            return this;
        }

        public Builder room_msg_notify(RoomMsgNotify r1) {
            this.room_msg_notify = r1;
            return this;
        }

        public Builder uri(Uri r2) {
            this.uri = r2;
            if (r2 == Uri.UNRECOGNIZED) goto L5;
            this._uri_value = r2.getValue();
        L5:
            return this;
        }

        public Builder user_grab_notify(UserGrabNotify r1) {
            this.user_grab_notify = r1;
            return this;
        }

        public Builder user_join_notify(UserJoinNotify r1) {
            this.user_join_notify = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PacketNotify> r0 = ProtoAdapter.newMessageAdapter(PacketNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = Uri.UriNone;
    }

    public PacketNotify(Header r10, Uri r11, int r12, RainNotify r13, UserJoinNotify r14, RoomMsgNotify r15, UserGrabNotify r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public PacketNotify(Header r2, Uri r3, int r4, RainNotify r5, UserJoinNotify r6, RoomMsgNotify r7, UserGrabNotify r8, ByteString r9) {
        super(ADAPTER, r9);
        DEFAULT_URI.getValue();
        this.header = r2;
        this.uri = r3;
        this._uri_value = r4;
        this.rain_notify = r5;
        this.user_join_notify = r6;
        this.room_msg_notify = r7;
        this.user_grab_notify = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PacketNotify) == true) goto L8;
        return false;
    L8:
        PacketNotify r6 = (PacketNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L25;
        if (Internal.equals(this.uri, r6.uri) == false) goto L25;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L25;
        if (Internal.equals(this.rain_notify, r6.rain_notify) == false) goto L25;
        if (Internal.equals(this.user_join_notify, r6.user_join_notify) == false) goto L25;
        if (Internal.equals(this.room_msg_notify, r6.room_msg_notify) == false) goto L25;
        if (Internal.equals(this.user_grab_notify, r6.user_grab_notify) == false) goto L25;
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
        Uri r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._uri_value) * 37;
        RainNotify r9 = this.rain_notify;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        UserJoinNotify r12 = this.user_join_notify;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        RoomMsgNotify r15 = this.room_msg_notify;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        UserGrabNotify r18 = this.user_grab_notify;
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
        r0.rain_notify = this.rain_notify;
        r0.user_join_notify = this.user_join_notify;
        r0.room_msg_notify = this.room_msg_notify;
        r0.user_grab_notify = this.user_grab_notify;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
