package net.ihago.ktv.api.biz;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class KaraokeTerminateSongReq extends AndroidMessage<KaraokeTerminateSongReq, Builder> {
    public static final ProtoAdapter<KaraokeTerminateSongReq> ADAPTER = null;
    public static final Parcelable.Creator<KaraokeTerminateSongReq> CREATOR = null;
    public static final Integer DEFAULT_FLAG = null;
    public static final String DEFAULT_SONG_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", tag = 2)
    public final Integer flag;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String song_id;

    public static final class Builder extends Message.Builder<KaraokeTerminateSongReq, Builder> {
        public int flag;
        public String song_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public KaraokeTerminateSongReq build() {
            return new KaraokeTerminateSongReq(this.song_id, Integer.valueOf(this.flag), super.buildUnknownFields());
        }

        public Builder flag(Integer r1) {
            this.flag = r1.intValue();
            return this;
        }

        public Builder song_id(String r1) {
            this.song_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<KaraokeTerminateSongReq> r0 = ProtoAdapter.newMessageAdapter(KaraokeTerminateSongReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_FLAG = 0;
    }

    public KaraokeTerminateSongReq(String r2, Integer r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public KaraokeTerminateSongReq(String r2, Integer r3, ByteString r4) {
        super(ADAPTER, r4);
        this.song_id = r2;
        this.flag = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof KaraokeTerminateSongReq) == true) goto L8;
        return false;
    L8:
        KaraokeTerminateSongReq r6 = (KaraokeTerminateSongReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.song_id, r6.song_id) == false) goto L15;
        if (Internal.equals(this.flag, r6.flag) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.song_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.flag;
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
        r0.song_id = this.song_id;
        r0.flag = this.flag.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
