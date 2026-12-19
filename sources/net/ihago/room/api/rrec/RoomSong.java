package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RoomSong extends AndroidMessage<RoomSong, Builder> {
    public static final ProtoAdapter<RoomSong> ADAPTER = null;
    public static final Parcelable.Creator<RoomSong> CREATOR = null;
    public static final Integer DEFAULT_MODE = null;
    public static final String DEFAULT_ROOM_ID = "";
    public static final String DEFAULT_SONG = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer mode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String room_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String song;

    public static final class Builder extends Message.Builder<RoomSong, Builder> {
        public int mode;
        public String room_id;
        public String song;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RoomSong build() {
            return new RoomSong(this.room_id, this.song, Integer.valueOf(this.mode), super.buildUnknownFields());
        }

        public Builder mode(Integer r1) {
            this.mode = r1.intValue();
            return this;
        }

        public Builder room_id(String r1) {
            this.room_id = r1;
            return this;
        }

        public Builder song(String r1) {
            this.song = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RoomSong> r0 = ProtoAdapter.newMessageAdapter(RoomSong.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_MODE = 0;
    }

    public RoomSong(String r2, String r3, Integer r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public RoomSong(String r2, String r3, Integer r4, ByteString r5) {
        super(ADAPTER, r5);
        this.room_id = r2;
        this.song = r3;
        this.mode = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RoomSong) == true) goto L8;
        return false;
    L8:
        RoomSong r6 = (RoomSong) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.room_id, r6.room_id) == false) goto L17;
        if (Internal.equals(this.song, r6.song) == false) goto L17;
        if (Internal.equals(this.mode, r6.mode) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.room_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.song;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.mode;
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
        r0.room_id = this.room_id;
        r0.song = this.song;
        r0.mode = this.mode.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
