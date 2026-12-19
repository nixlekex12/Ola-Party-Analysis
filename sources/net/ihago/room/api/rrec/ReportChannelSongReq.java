package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ReportChannelSongReq extends AndroidMessage<ReportChannelSongReq, Builder> {
    public static final ProtoAdapter<ReportChannelSongReq> ADAPTER = null;
    public static final Parcelable.Creator<ReportChannelSongReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Long DEFAULT_DURATION = null;
    public static final String DEFAULT_SONG = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long duration;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String song;

    public static final class Builder extends Message.Builder<ReportChannelSongReq, Builder> {
        public String cid;
        public long duration;
        public String song;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ReportChannelSongReq build() {
            return new ReportChannelSongReq(this.cid, this.song, Long.valueOf(this.duration), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder duration(Long r3) {
            this.duration = r3.longValue();
            return this;
        }

        public Builder song(String r1) {
            this.song = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ReportChannelSongReq> r0 = ProtoAdapter.newMessageAdapter(ReportChannelSongReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_DURATION = 0L;
    }

    public ReportChannelSongReq(String r2, String r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public ReportChannelSongReq(String r2, String r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.cid = r2;
        this.song = r3;
        this.duration = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ReportChannelSongReq) == true) goto L8;
        return false;
    L8:
        ReportChannelSongReq r6 = (ReportChannelSongReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L17;
        if (Internal.equals(this.song, r6.song) == false) goto L17;
        if (Internal.equals(this.duration, r6.duration) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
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
        Long r9 = this.duration;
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
        r0.cid = this.cid;
        r0.song = this.song;
        r0.duration = this.duration.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
