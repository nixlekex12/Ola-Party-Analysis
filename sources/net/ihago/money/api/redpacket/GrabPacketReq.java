package net.ihago.money.api.redpacket;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GrabPacketReq extends AndroidMessage<GrabPacketReq, Builder> {
    public static final ProtoAdapter<GrabPacketReq> ADAPTER = null;
    public static final Parcelable.Creator<GrabPacketReq> CREATOR = null;
    public static final String DEFAULT_AVATAR = "";
    public static final String DEFAULT_NICK = "";
    public static final GrabOrigin DEFAULT_ORIGIN = null;
    public static final String DEFAULT_PACKET_ID = "";
    public static final Long DEFAULT_SEQUENCE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _origin_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String nick;

    @WireField(adapter = "net.ihago.money.api.redpacket.GrabOrigin#ADAPTER", tag = 3)
    public final GrabOrigin origin;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String packet_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long sequence;

    public static final class Builder extends Message.Builder<GrabPacketReq, Builder> {
        private int _origin_value;
        public String avatar;
        public String nick;
        public GrabOrigin origin;
        public String packet_id;
        public long sequence;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._origin_value = r1;
            return r1;
        }

        public Builder avatar(String r1) {
            this.avatar = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GrabPacketReq build() {
            return new GrabPacketReq(Long.valueOf(this.sequence), this.packet_id, this.origin, this._origin_value, this.nick, this.avatar, super.buildUnknownFields());
        }

        public Builder nick(String r1) {
            this.nick = r1;
            return this;
        }

        public Builder origin(GrabOrigin r2) {
            this.origin = r2;
            if (r2 == GrabOrigin.UNRECOGNIZED) goto L5;
            this._origin_value = r2.getValue();
        L5:
            return this;
        }

        public Builder packet_id(String r1) {
            this.packet_id = r1;
            return this;
        }

        public Builder sequence(Long r3) {
            this.sequence = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GrabPacketReq> r0 = ProtoAdapter.newMessageAdapter(GrabPacketReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQUENCE = 0L;
        DEFAULT_ORIGIN = GrabOrigin.PacketRain;
    }

    public GrabPacketReq(Long r9, String r10, GrabOrigin r11, int r12, String r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GrabPacketReq(Long r2, String r3, GrabOrigin r4, int r5, String r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        DEFAULT_ORIGIN.getValue();
        this.sequence = r2;
        this.packet_id = r3;
        this.origin = r4;
        this._origin_value = r5;
        this.nick = r6;
        this.avatar = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GrabPacketReq) == true) goto L8;
        return false;
    L8:
        GrabPacketReq r6 = (GrabPacketReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.sequence, r6.sequence) == false) goto L23;
        if (Internal.equals(this.packet_id, r6.packet_id) == false) goto L23;
        if (Internal.equals(this.origin, r6.origin) == false) goto L23;
        if (Internal.equals(Integer.valueOf(this._origin_value), Integer.valueOf(r6._origin_value)) == false) goto L23;
        if (Internal.equals(this.nick, r6.nick) == false) goto L23;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L23;
        return true;
    }

    public final int getOriginValue() {
        return this._origin_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.sequence;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.packet_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        GrabOrigin r9 = this.origin;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this._origin_value) * 37;
        String r12 = this.nick;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.avatar;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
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
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.sequence = this.sequence.longValue();
        r0.packet_id = this.packet_id;
        r0.origin = this.origin;
        Builder.access$002(r0, this._origin_value);
        r0.nick = this.nick;
        r0.avatar = this.avatar;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
