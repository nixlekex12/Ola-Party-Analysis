package net.ihago.room.srv.micup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetSongLibTypeReq extends AndroidMessage<GetSongLibTypeReq, Builder> {
    public static final ProtoAdapter<GetSongLibTypeReq> ADAPTER = null;
    public static final Parcelable.Creator<GetSongLibTypeReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> rooms;

    public static final class Builder extends Message.Builder<GetSongLibTypeReq, Builder> {
        public List<String> rooms;

        public Builder() {
            this.rooms = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetSongLibTypeReq build() {
            return new GetSongLibTypeReq(this.rooms, super.buildUnknownFields());
        }

        public Builder rooms(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.rooms = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetSongLibTypeReq> r0 = ProtoAdapter.newMessageAdapter(GetSongLibTypeReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetSongLibTypeReq(List<String> r2) {
        this(r2, ByteString.EMPTY);
    }

    public GetSongLibTypeReq(List<String> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.rooms = Internal.immutableCopyOf("rooms", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetSongLibTypeReq) == true) goto L8;
        return false;
    L8:
        GetSongLibTypeReq r6 = (GetSongLibTypeReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.rooms.equals(r6.rooms) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.rooms.hashCode();
        this.hashCode = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.rooms = Internal.copyOf(this.rooms);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
