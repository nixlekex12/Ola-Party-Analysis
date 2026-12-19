package net.ihago.ktv.api.biz;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class KaraokeSongDragSortReq extends AndroidMessage<KaraokeSongDragSortReq, Builder> {
    public static final ProtoAdapter<KaraokeSongDragSortReq> ADAPTER = null;
    public static final Parcelable.Creator<KaraokeSongDragSortReq> CREATOR = null;
    public static final String DEFAULT_AFTER_SONG_ID = "";
    public static final String DEFAULT_DRAG_SONG_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String after_song_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String drag_song_id;

    public static final class Builder extends Message.Builder<KaraokeSongDragSortReq, Builder> {
        public String after_song_id;
        public String drag_song_id;

        public Builder() {
        }

        public Builder after_song_id(String r1) {
            this.after_song_id = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public KaraokeSongDragSortReq build() {
            return new KaraokeSongDragSortReq(this.drag_song_id, this.after_song_id, super.buildUnknownFields());
        }

        public Builder drag_song_id(String r1) {
            this.drag_song_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<KaraokeSongDragSortReq> r0 = ProtoAdapter.newMessageAdapter(KaraokeSongDragSortReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public KaraokeSongDragSortReq(String r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public KaraokeSongDragSortReq(String r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.drag_song_id = r2;
        this.after_song_id = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof KaraokeSongDragSortReq) == true) goto L8;
        return false;
    L8:
        KaraokeSongDragSortReq r6 = (KaraokeSongDragSortReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.drag_song_id, r6.drag_song_id) == false) goto L15;
        if (Internal.equals(this.after_song_id, r6.after_song_id) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.drag_song_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.after_song_id;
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
        r0.drag_song_id = this.drag_song_id;
        r0.after_song_id = this.after_song_id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
