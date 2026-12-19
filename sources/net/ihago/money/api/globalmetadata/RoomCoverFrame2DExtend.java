package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RoomCoverFrame2DExtend extends AndroidMessage<RoomCoverFrame2DExtend, Builder> {
    public static final ProtoAdapter<RoomCoverFrame2DExtend> ADAPTER = null;
    public static final Parcelable.Creator<RoomCoverFrame2DExtend> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.Resource#ADAPTER", tag = 1)
    public final Resource chat_room_frame;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.Resource#ADAPTER", tag = 2)
    public final Resource show_frame;

    public static final class Builder extends Message.Builder<RoomCoverFrame2DExtend, Builder> {
        public Resource chat_room_frame;
        public Resource show_frame;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RoomCoverFrame2DExtend build() {
            return new RoomCoverFrame2DExtend(this.chat_room_frame, this.show_frame, super.buildUnknownFields());
        }

        public Builder chat_room_frame(Resource r1) {
            this.chat_room_frame = r1;
            return this;
        }

        public Builder show_frame(Resource r1) {
            this.show_frame = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RoomCoverFrame2DExtend> r0 = ProtoAdapter.newMessageAdapter(RoomCoverFrame2DExtend.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public RoomCoverFrame2DExtend(Resource r2, Resource r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public RoomCoverFrame2DExtend(Resource r2, Resource r3, ByteString r4) {
        super(ADAPTER, r4);
        this.chat_room_frame = r2;
        this.show_frame = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RoomCoverFrame2DExtend) == true) goto L8;
        return false;
    L8:
        RoomCoverFrame2DExtend r6 = (RoomCoverFrame2DExtend) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.chat_room_frame, r6.chat_room_frame) == false) goto L15;
        if (Internal.equals(this.show_frame, r6.show_frame) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Resource r2 = this.chat_room_frame;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Resource r6 = this.show_frame;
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
        r0.chat_room_frame = this.chat_room_frame;
        r0.show_frame = this.show_frame;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
