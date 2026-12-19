package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import biz.SeatUser;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ChannelSeat extends AndroidMessage<ChannelSeat, Builder> {
    public static final ProtoAdapter<ChannelSeat> ADAPTER = null;
    public static final Parcelable.Creator<ChannelSeat> CREATOR = null;
    public static final String DEFAULT_CID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "biz.SeatUser#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<SeatUser> seat_users;

    public static final class Builder extends Message.Builder<ChannelSeat, Builder> {
        public String cid;
        public List<SeatUser> seat_users;

        public Builder() {
            this.seat_users = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ChannelSeat build() {
            return new ChannelSeat(this.cid, this.seat_users, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder seat_users(List<SeatUser> r1) {
            Internal.checkElementsNotNull(r1);
            this.seat_users = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ChannelSeat> r0 = ProtoAdapter.newMessageAdapter(ChannelSeat.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ChannelSeat(String r2, List<SeatUser> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public ChannelSeat(String r2, List<SeatUser> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.cid = r2;
        this.seat_users = Internal.immutableCopyOf("seat_users", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ChannelSeat) == true) goto L8;
        return false;
    L8:
        ChannelSeat r6 = (ChannelSeat) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L15;
        if (this.seat_users.equals(r6.seat_users) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.seat_users.hashCode();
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
        r0.cid = this.cid;
        r0.seat_users = Internal.copyOf(this.seat_users);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
