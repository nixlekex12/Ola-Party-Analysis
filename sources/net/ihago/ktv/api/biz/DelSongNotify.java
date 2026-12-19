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
public final class DelSongNotify extends AndroidMessage<DelSongNotify, Builder> {
    public static final ProtoAdapter<DelSongNotify> ADAPTER = null;
    public static final Parcelable.Creator<DelSongNotify> CREATOR = null;
    public static final Integer DEFAULT_DEL_FLAG = null;
    public static final Long DEFAULT_OPT_UID = null;
    public static final Integer DEFAULT_VERSION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer del_flag;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long opt_uid;

    @WireField(adapter = "net.ihago.ktv.api.biz.KaraokeSongInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<KaraokeSongInfo> song;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer version;

    public static final class Builder extends Message.Builder<DelSongNotify, Builder> {
        public int del_flag;
        public long opt_uid;
        public List<KaraokeSongInfo> song;
        public int version;

        public Builder() {
            this.song = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public DelSongNotify build() {
            return new DelSongNotify(this.song, Integer.valueOf(this.version), Long.valueOf(this.opt_uid), Integer.valueOf(this.del_flag), super.buildUnknownFields());
        }

        public Builder del_flag(Integer r1) {
            this.del_flag = r1.intValue();
            return this;
        }

        public Builder opt_uid(Long r3) {
            this.opt_uid = r3.longValue();
            return this;
        }

        public Builder song(List<KaraokeSongInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.song = r1;
            return this;
        }

        public Builder version(Integer r1) {
            this.version = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<DelSongNotify> r0 = ProtoAdapter.newMessageAdapter(DelSongNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_VERSION = 0;
        DEFAULT_OPT_UID = 0L;
        DEFAULT_DEL_FLAG = 0;
    }

    public DelSongNotify(List<KaraokeSongInfo> r7, Integer r8, Long r9, Integer r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public DelSongNotify(List<KaraokeSongInfo> r2, Integer r3, Long r4, Integer r5, ByteString r6) {
        super(ADAPTER, r6);
        this.song = Internal.immutableCopyOf("song", r2);
        this.version = r3;
        this.opt_uid = r4;
        this.del_flag = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof DelSongNotify) == true) goto L8;
        return false;
    L8:
        DelSongNotify r6 = (DelSongNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (this.song.equals(r6.song) == false) goto L19;
        if (Internal.equals(this.version, r6.version) == false) goto L19;
        if (Internal.equals(this.opt_uid, r6.opt_uid) == false) goto L19;
        if (Internal.equals(this.del_flag, r6.del_flag) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = ((unknownFields().hashCode() * 37) + this.song.hashCode()) * 37;
        Integer r2 = this.version;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.opt_uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.del_flag;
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
        r0.song = Internal.copyOf(this.song);
        r0.version = this.version.intValue();
        r0.opt_uid = this.opt_uid.longValue();
        r0.del_flag = this.del_flag.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
