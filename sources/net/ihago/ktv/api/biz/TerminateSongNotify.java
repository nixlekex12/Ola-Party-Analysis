package net.ihago.ktv.api.biz;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class TerminateSongNotify extends AndroidMessage<TerminateSongNotify, Builder> {
    public static final ProtoAdapter<TerminateSongNotify> ADAPTER = null;
    public static final Parcelable.Creator<TerminateSongNotify> CREATOR = null;
    public static final Integer DEFAULT_FINISHED_DISPLAY_TIME = null;
    public static final Integer DEFAULT_FLAG = null;
    public static final Long DEFAULT_OPT_UID = null;
    public static final Integer DEFAULT_VERSION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", tag = 6)
    public final Integer finished_display_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", tag = 5)
    public final Integer flag;

    @WireField(adapter = "net.ihago.ktv.api.biz.KaraokeSongInfo#ADAPTER", tag = 2)
    public final KaraokeSongInfo next_song;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long opt_uid;

    @WireField(adapter = "net.ihago.ktv.api.biz.KaraokeSongInfo#ADAPTER", tag = 1)
    public final KaraokeSongInfo terminate_song;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer version;

    public static final class Builder extends Message.Builder<TerminateSongNotify, Builder> {
        public int finished_display_time;
        public int flag;
        public KaraokeSongInfo next_song;
        public long opt_uid;
        public KaraokeSongInfo terminate_song;
        public int version;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TerminateSongNotify build() {
            return new TerminateSongNotify(this.terminate_song, this.next_song, Long.valueOf(this.opt_uid), Integer.valueOf(this.version), Integer.valueOf(this.flag), Integer.valueOf(this.finished_display_time), super.buildUnknownFields());
        }

        public Builder finished_display_time(Integer r1) {
            this.finished_display_time = r1.intValue();
            return this;
        }

        public Builder flag(Integer r1) {
            this.flag = r1.intValue();
            return this;
        }

        public Builder next_song(KaraokeSongInfo r1) {
            this.next_song = r1;
            return this;
        }

        public Builder opt_uid(Long r3) {
            this.opt_uid = r3.longValue();
            return this;
        }

        public Builder terminate_song(KaraokeSongInfo r1) {
            this.terminate_song = r1;
            return this;
        }

        public Builder version(Integer r1) {
            this.version = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<TerminateSongNotify> r0 = ProtoAdapter.newMessageAdapter(TerminateSongNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OPT_UID = 0L;
        DEFAULT_VERSION = 0;
        DEFAULT_FLAG = 0;
        DEFAULT_FINISHED_DISPLAY_TIME = 0;
    }

    public TerminateSongNotify(KaraokeSongInfo r9, KaraokeSongInfo r10, Long r11, Integer r12, Integer r13, Integer r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public TerminateSongNotify(KaraokeSongInfo r2, KaraokeSongInfo r3, Long r4, Integer r5, Integer r6, Integer r7, ByteString r8) {
        super(ADAPTER, r8);
        this.terminate_song = r2;
        this.next_song = r3;
        this.opt_uid = r4;
        this.version = r5;
        this.flag = r6;
        this.finished_display_time = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TerminateSongNotify) == true) goto L8;
        return false;
    L8:
        TerminateSongNotify r6 = (TerminateSongNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.terminate_song, r6.terminate_song) == false) goto L23;
        if (Internal.equals(this.next_song, r6.next_song) == false) goto L23;
        if (Internal.equals(this.opt_uid, r6.opt_uid) == false) goto L23;
        if (Internal.equals(this.version, r6.version) == false) goto L23;
        if (Internal.equals(this.flag, r6.flag) == false) goto L23;
        if (Internal.equals(this.finished_display_time, r6.finished_display_time) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        KaraokeSongInfo r2 = this.terminate_song;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        KaraokeSongInfo r6 = this.next_song;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.opt_uid;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.version;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.flag;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.finished_display_time;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
    L23:
        r16 = 0;
        goto L24
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L29:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.terminate_song = this.terminate_song;
        r0.next_song = this.next_song;
        r0.opt_uid = this.opt_uid.longValue();
        r0.version = this.version.intValue();
        r0.flag = this.flag.intValue();
        r0.finished_display_time = this.finished_display_time.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
