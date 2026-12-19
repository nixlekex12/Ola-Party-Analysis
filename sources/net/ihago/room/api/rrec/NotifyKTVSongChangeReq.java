package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NotifyKTVSongChangeReq extends AndroidMessage<NotifyKTVSongChangeReq, Builder> {
    public static final ProtoAdapter<NotifyKTVSongChangeReq> ADAPTER = null;
    public static final Parcelable.Creator<NotifyKTVSongChangeReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.api.rrec.RoomSong#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<RoomSong> songs;

    public static final class Builder extends Message.Builder<NotifyKTVSongChangeReq, Builder> {
        public List<RoomSong> songs;

        public Builder() {
            this.songs = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NotifyKTVSongChangeReq build() {
            return new NotifyKTVSongChangeReq(this.songs, super.buildUnknownFields());
        }

        public Builder songs(List<RoomSong> r1) {
            Internal.checkElementsNotNull(r1);
            this.songs = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<NotifyKTVSongChangeReq> r0 = ProtoAdapter.newMessageAdapter(NotifyKTVSongChangeReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public NotifyKTVSongChangeReq(List<RoomSong> r2) {
        this(r2, ByteString.EMPTY);
    }

    public NotifyKTVSongChangeReq(List<RoomSong> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.songs = Internal.immutableCopyOf("songs", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NotifyKTVSongChangeReq) == true) goto L8;
        return false;
    L8:
        NotifyKTVSongChangeReq r6 = (NotifyKTVSongChangeReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.songs.equals(r6.songs) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.songs.hashCode();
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
        r0.songs = Internal.copyOf(this.songs);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
