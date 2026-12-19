package net.ihago.money.api.redpacket;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class UserJoinNotify extends AndroidMessage<UserJoinNotify, Builder> {
    public static final ProtoAdapter<UserJoinNotify> ADAPTER = null;
    public static final Parcelable.Creator<UserJoinNotify> CREATOR = null;
    public static final String DEFAULT_ROOMID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.redpacket.PacketInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<PacketInfo> packets;

    @WireField(adapter = "net.ihago.money.api.redpacket.PacketInfo#ADAPTER", tag = 2)
    public final PacketInfo rec_packet;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String roomid;

    public static final class Builder extends Message.Builder<UserJoinNotify, Builder> {
        public List<PacketInfo> packets;
        public PacketInfo rec_packet;
        public String roomid;

        public Builder() {
            this.packets = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UserJoinNotify build() {
            return new UserJoinNotify(this.roomid, this.rec_packet, this.packets, super.buildUnknownFields());
        }

        public Builder packets(List<PacketInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.packets = r1;
            return this;
        }

        public Builder rec_packet(PacketInfo r1) {
            this.rec_packet = r1;
            return this;
        }

        public Builder roomid(String r1) {
            this.roomid = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<UserJoinNotify> r0 = ProtoAdapter.newMessageAdapter(UserJoinNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public UserJoinNotify(String r2, PacketInfo r3, List<PacketInfo> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public UserJoinNotify(String r2, PacketInfo r3, List<PacketInfo> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.roomid = r2;
        this.rec_packet = r3;
        this.packets = Internal.immutableCopyOf("packets", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UserJoinNotify) == true) goto L8;
        return false;
    L8:
        UserJoinNotify r6 = (UserJoinNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.roomid, r6.roomid) == false) goto L17;
        if (Internal.equals(this.rec_packet, r6.rec_packet) == false) goto L17;
        if (this.packets.equals(r6.packets) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.roomid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        PacketInfo r6 = this.rec_packet;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.packets.hashCode();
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
        r0.roomid = this.roomid;
        r0.rec_packet = this.rec_packet;
        r0.packets = Internal.copyOf(this.packets);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
