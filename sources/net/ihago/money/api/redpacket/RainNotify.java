package net.ihago.money.api.redpacket;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RainNotify extends AndroidMessage<RainNotify, Builder> {
    public static final ProtoAdapter<RainNotify> ADAPTER = null;
    public static final Parcelable.Creator<RainNotify> CREATOR = null;
    public static final Integer DEFAULT_RAIN_SECOND = null;
    public static final String DEFAULT_ROOMID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.redpacket.PacketInfo#ADAPTER", tag = 2)
    public final PacketInfo packet_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer rain_second;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String roomid;

    public static final class Builder extends Message.Builder<RainNotify, Builder> {
        public PacketInfo packet_info;
        public int rain_second;
        public String roomid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RainNotify build() {
            return new RainNotify(this.roomid, this.packet_info, Integer.valueOf(this.rain_second), super.buildUnknownFields());
        }

        public Builder packet_info(PacketInfo r1) {
            this.packet_info = r1;
            return this;
        }

        public Builder rain_second(Integer r1) {
            this.rain_second = r1.intValue();
            return this;
        }

        public Builder roomid(String r1) {
            this.roomid = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RainNotify> r0 = ProtoAdapter.newMessageAdapter(RainNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RAIN_SECOND = 0;
    }

    public RainNotify(String r2, PacketInfo r3, Integer r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public RainNotify(String r2, PacketInfo r3, Integer r4, ByteString r5) {
        super(ADAPTER, r5);
        this.roomid = r2;
        this.packet_info = r3;
        this.rain_second = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RainNotify) == true) goto L8;
        return false;
    L8:
        RainNotify r6 = (RainNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.roomid, r6.roomid) == false) goto L17;
        if (Internal.equals(this.packet_info, r6.packet_info) == false) goto L17;
        if (Internal.equals(this.rain_second, r6.rain_second) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.roomid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        PacketInfo r6 = this.packet_info;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.rain_second;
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
        r0.roomid = this.roomid;
        r0.packet_info = this.packet_info;
        r0.rain_second = this.rain_second.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
