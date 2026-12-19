package net.ihago.ktv.api.biz;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetRoomKaraokeInfoRsp extends AndroidMessage<GetRoomKaraokeInfoRsp, Builder> {
    public static final ProtoAdapter<GetRoomKaraokeInfoRsp> ADAPTER = null;
    public static final Parcelable.Creator<GetRoomKaraokeInfoRsp> CREATOR = null;
    public static final Integer DEFAULT_CURSOR = null;
    public static final Integer DEFAULT_TOTAL_SONGS_COUNT = null;
    public static final Integer DEFAULT_VERSION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.ktv.api.biz.CommonRetInfo#ADAPTER", tag = 1)
    public final CommonRetInfo common_ret;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer cursor;

    @WireField(adapter = "net.ihago.ktv.api.biz.KaraokeSongInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<KaraokeSongInfo> songs;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer total_songs_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer version;

    public static final class Builder extends Message.Builder<GetRoomKaraokeInfoRsp, Builder> {
        public CommonRetInfo common_ret;
        public int cursor;
        public List<KaraokeSongInfo> songs;
        public int total_songs_count;
        public int version;

        public Builder() {
            this.songs = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRoomKaraokeInfoRsp build() {
            return new GetRoomKaraokeInfoRsp(this.common_ret, this.songs, Integer.valueOf(this.cursor), Integer.valueOf(this.version), Integer.valueOf(this.total_songs_count), super.buildUnknownFields());
        }

        public Builder common_ret(CommonRetInfo r1) {
            this.common_ret = r1;
            return this;
        }

        public Builder cursor(Integer r1) {
            this.cursor = r1.intValue();
            return this;
        }

        public Builder songs(List<KaraokeSongInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.songs = r1;
            return this;
        }

        public Builder total_songs_count(Integer r1) {
            this.total_songs_count = r1.intValue();
            return this;
        }

        public Builder version(Integer r1) {
            this.version = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetRoomKaraokeInfoRsp> r0 = ProtoAdapter.newMessageAdapter(GetRoomKaraokeInfoRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CURSOR = 0;
        DEFAULT_VERSION = 0;
        DEFAULT_TOTAL_SONGS_COUNT = 0;
    }

    public GetRoomKaraokeInfoRsp(CommonRetInfo r8, List<KaraokeSongInfo> r9, Integer r10, Integer r11, Integer r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetRoomKaraokeInfoRsp(CommonRetInfo r2, List<KaraokeSongInfo> r3, Integer r4, Integer r5, Integer r6, ByteString r7) {
        super(ADAPTER, r7);
        this.common_ret = r2;
        this.songs = Internal.immutableCopyOf("songs", r3);
        this.cursor = r4;
        this.version = r5;
        this.total_songs_count = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRoomKaraokeInfoRsp) == true) goto L8;
        return false;
    L8:
        GetRoomKaraokeInfoRsp r6 = (GetRoomKaraokeInfoRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.common_ret, r6.common_ret) == false) goto L21;
        if (this.songs.equals(r6.songs) == false) goto L21;
        if (Internal.equals(this.cursor, r6.cursor) == false) goto L21;
        if (Internal.equals(this.version, r6.version) == false) goto L21;
        if (Internal.equals(this.total_songs_count, r6.total_songs_count) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        CommonRetInfo r2 = this.common_ret;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.songs.hashCode()) * 37;
        Integer r6 = this.cursor;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.version;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.total_songs_count;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.common_ret = this.common_ret;
        r0.songs = Internal.copyOf(this.songs);
        r0.cursor = this.cursor.intValue();
        r0.version = this.version.intValue();
        r0.total_songs_count = this.total_songs_count.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
