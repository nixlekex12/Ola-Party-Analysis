package net.ihago.ktv.api.biz;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SongSetTopNotify extends AndroidMessage<SongSetTopNotify, Builder> {
    public static final ProtoAdapter<SongSetTopNotify> ADAPTER = null;
    public static final Parcelable.Creator<SongSetTopNotify> CREATOR = null;
    public static final Long DEFAULT_OPT_UID = null;
    public static final Integer DEFAULT_VERSION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long opt_uid;

    @WireField(adapter = "net.ihago.ktv.api.biz.KaraokeSongInfo#ADAPTER", tag = 1)
    public final KaraokeSongInfo song;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer version;

    public static final class Builder extends Message.Builder<SongSetTopNotify, Builder> {
        public long opt_uid;
        public KaraokeSongInfo song;
        public int version;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SongSetTopNotify build() {
            return new SongSetTopNotify(this.song, Integer.valueOf(this.version), Long.valueOf(this.opt_uid), super.buildUnknownFields());
        }

        public Builder opt_uid(Long r3) {
            this.opt_uid = r3.longValue();
            return this;
        }

        public Builder song(KaraokeSongInfo r1) {
            this.song = r1;
            return this;
        }

        public Builder version(Integer r1) {
            this.version = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<SongSetTopNotify> r0 = ProtoAdapter.newMessageAdapter(SongSetTopNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_VERSION = 0;
        DEFAULT_OPT_UID = 0L;
    }

    public SongSetTopNotify(KaraokeSongInfo r2, Integer r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public SongSetTopNotify(KaraokeSongInfo r2, Integer r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.song = r2;
        this.version = r3;
        this.opt_uid = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SongSetTopNotify) == true) goto L8;
        return false;
    L8:
        SongSetTopNotify r6 = (SongSetTopNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.song, r6.song) == false) goto L17;
        if (Internal.equals(this.version, r6.version) == false) goto L17;
        if (Internal.equals(this.opt_uid, r6.opt_uid) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        KaraokeSongInfo r2 = this.song;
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
        Long r9 = this.opt_uid;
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
        r0.song = this.song;
        r0.version = this.version.intValue();
        r0.opt_uid = this.opt_uid.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
