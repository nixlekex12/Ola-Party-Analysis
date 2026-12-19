package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetSongRankReq extends AndroidMessage<GetSongRankReq, Builder> {
    public static final ProtoAdapter<GetSongRankReq> ADAPTER = null;
    public static final Parcelable.Creator<GetSongRankReq> CREATOR = null;
    public static final Boolean DEFAULT_REFRESH_CHANNEL = null;
    public static final String DEFAULT_SONG_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean refresh_channel;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String song_id;

    public static final class Builder extends Message.Builder<GetSongRankReq, Builder> {
        public boolean refresh_channel;
        public String song_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetSongRankReq build() {
            return new GetSongRankReq(this.song_id, Boolean.valueOf(this.refresh_channel), super.buildUnknownFields());
        }

        public Builder refresh_channel(Boolean r1) {
            this.refresh_channel = r1.booleanValue();
            return this;
        }

        public Builder song_id(String r1) {
            this.song_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetSongRankReq> r0 = ProtoAdapter.newMessageAdapter(GetSongRankReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_REFRESH_CHANNEL = Boolean.FALSE;
    }

    public GetSongRankReq(String r2, Boolean r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetSongRankReq(String r2, Boolean r3, ByteString r4) {
        super(ADAPTER, r4);
        this.song_id = r2;
        this.refresh_channel = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetSongRankReq) == true) goto L8;
        return false;
    L8:
        GetSongRankReq r6 = (GetSongRankReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.song_id, r6.song_id) == false) goto L15;
        if (Internal.equals(this.refresh_channel, r6.refresh_channel) == false) goto L15;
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
        Boolean r6 = this.refresh_channel;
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
        r0.refresh_channel = this.refresh_channel.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
