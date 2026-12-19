package net.ihago.room.srv.celebration;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SetRoomConfReq extends AndroidMessage<SetRoomConfReq, Builder> {
    public static final ProtoAdapter<SetRoomConfReq> ADAPTER = null;
    public static final Parcelable.Creator<SetRoomConfReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.srv.celebration.RoomConf#ADAPTER", tag = 2)
    public final RoomConf field;

    @WireField(adapter = "net.ihago.room.srv.celebration.RoomConf#ADAPTER", tag = 1)
    public final RoomConf set_field;

    public static final class Builder extends Message.Builder<SetRoomConfReq, Builder> {
        public RoomConf field;
        public RoomConf set_field;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SetRoomConfReq build() {
            return new SetRoomConfReq(this.set_field, this.field, super.buildUnknownFields());
        }

        public Builder field(RoomConf r1) {
            this.field = r1;
            return this;
        }

        public Builder set_field(RoomConf r1) {
            this.set_field = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SetRoomConfReq> r0 = ProtoAdapter.newMessageAdapter(SetRoomConfReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public SetRoomConfReq(RoomConf r2, RoomConf r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public SetRoomConfReq(RoomConf r2, RoomConf r3, ByteString r4) {
        super(ADAPTER, r4);
        this.set_field = r2;
        this.field = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SetRoomConfReq) == true) goto L8;
        return false;
    L8:
        SetRoomConfReq r6 = (SetRoomConfReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.set_field, r6.set_field) == false) goto L15;
        if (Internal.equals(this.field, r6.field) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        RoomConf r2 = this.set_field;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        RoomConf r6 = this.field;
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
        r0.set_field = this.set_field;
        r0.field = this.field;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
