package net.ihago.ktv.api.biz;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class KaraokeAddSongRsp extends AndroidMessage<KaraokeAddSongRsp, Builder> {
    public static final ProtoAdapter<KaraokeAddSongRsp> ADAPTER = null;
    public static final Parcelable.Creator<KaraokeAddSongRsp> CREATOR = null;
    public static final String DEFAULT_SONG_ID = "";
    public static final Integer DEFAULT_VERSION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.ktv.api.biz.CommonRetInfo#ADAPTER", tag = 1)
    public final CommonRetInfo common_ret;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String song_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer version;

    public static final class Builder extends Message.Builder<KaraokeAddSongRsp, Builder> {
        public CommonRetInfo common_ret;
        public String song_id;
        public int version;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public KaraokeAddSongRsp build() {
            return new KaraokeAddSongRsp(this.common_ret, Integer.valueOf(this.version), this.song_id, super.buildUnknownFields());
        }

        public Builder common_ret(CommonRetInfo r1) {
            this.common_ret = r1;
            return this;
        }

        public Builder song_id(String r1) {
            this.song_id = r1;
            return this;
        }

        public Builder version(Integer r1) {
            this.version = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<KaraokeAddSongRsp> r0 = ProtoAdapter.newMessageAdapter(KaraokeAddSongRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_VERSION = 0;
    }

    public KaraokeAddSongRsp(CommonRetInfo r2, Integer r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public KaraokeAddSongRsp(CommonRetInfo r2, Integer r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.common_ret = r2;
        this.version = r3;
        this.song_id = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof KaraokeAddSongRsp) == true) goto L8;
        return false;
    L8:
        KaraokeAddSongRsp r6 = (KaraokeAddSongRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.common_ret, r6.common_ret) == false) goto L17;
        if (Internal.equals(this.version, r6.version) == false) goto L17;
        if (Internal.equals(this.song_id, r6.song_id) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        CommonRetInfo r2 = this.common_ret;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.version;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.song_id;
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
        r0.common_ret = this.common_ret;
        r0.version = this.version.intValue();
        r0.song_id = this.song_id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
