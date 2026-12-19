package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class KTVDraft extends AndroidMessage<KTVDraft, Builder> {
    public static final ProtoAdapter<KTVDraft> ADAPTER = null;
    public static final Parcelable.Creator<KTVDraft> CREATOR = null;
    public static final String DEFAULT_AUDIO_URL = "";
    public static final String DEFAULT_COVER_URL = "";
    public static final String DEFAULT_CREATE_TIME = "";
    public static final String DEFAULT_DIGEST = "";
    public static final String DEFAULT_ID = "";
    public static final String DEFAULT_LYRIC_URL = "";
    public static final String DEFAULT_NICK = "";
    public static final String DEFAULT_SONG_ID = "";
    public static final String DEFAULT_SONG_NAME = "";
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String audio_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String cover_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String create_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String digest;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String lyric_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String song_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String song_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long uid;

    public static final class Builder extends Message.Builder<KTVDraft, Builder> {
        public String audio_url;
        public String cover_url;
        public String create_time;
        public String digest;
        public String id;
        public String lyric_url;
        public String nick;
        public String song_id;
        public String song_name;
        public long uid;

        public Builder() {
        }

        public Builder audio_url(String r1) {
            this.audio_url = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public KTVDraft build() {
            return new KTVDraft(this.id, this.digest, this.audio_url, this.song_id, this.song_name, this.lyric_url, this.create_time, Long.valueOf(this.uid), this.nick, this.cover_url, super.buildUnknownFields());
        }

        public Builder cover_url(String r1) {
            this.cover_url = r1;
            return this;
        }

        public Builder create_time(String r1) {
            this.create_time = r1;
            return this;
        }

        public Builder digest(String r1) {
            this.digest = r1;
            return this;
        }

        public Builder id(String r1) {
            this.id = r1;
            return this;
        }

        public Builder lyric_url(String r1) {
            this.lyric_url = r1;
            return this;
        }

        public Builder nick(String r1) {
            this.nick = r1;
            return this;
        }

        public Builder song_id(String r1) {
            this.song_id = r1;
            return this;
        }

        public Builder song_name(String r1) {
            this.song_name = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<KTVDraft> r0 = ProtoAdapter.newMessageAdapter(KTVDraft.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
    }

    public KTVDraft(String r13, String r14, String r15, String r16, String r17, String r18, String r19, Long r20, String r21, String r22) {
        this(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, ByteString.EMPTY);
    }

    public KTVDraft(String r2, String r3, String r4, String r5, String r6, String r7, String r8, Long r9, String r10, String r11, ByteString r12) {
        super(ADAPTER, r12);
        this.id = r2;
        this.digest = r3;
        this.audio_url = r4;
        this.song_id = r5;
        this.song_name = r6;
        this.lyric_url = r7;
        this.create_time = r8;
        this.uid = r9;
        this.nick = r10;
        this.cover_url = r11;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof KTVDraft) == true) goto L8;
        return false;
    L8:
        KTVDraft r6 = (KTVDraft) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L31:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L31;
        if (Internal.equals(this.digest, r6.digest) == false) goto L31;
        if (Internal.equals(this.audio_url, r6.audio_url) == false) goto L31;
        if (Internal.equals(this.song_id, r6.song_id) == false) goto L31;
        if (Internal.equals(this.song_name, r6.song_name) == false) goto L31;
        if (Internal.equals(this.lyric_url, r6.lyric_url) == false) goto L31;
        if (Internal.equals(this.create_time, r6.create_time) == false) goto L31;
        if (Internal.equals(this.uid, r6.uid) == false) goto L31;
        if (Internal.equals(this.nick, r6.nick) == false) goto L31;
        if (Internal.equals(this.cover_url, r6.cover_url) == false) goto L31;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L45;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.digest;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.audio_url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.song_id;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.song_name;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.lyric_url;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.create_time;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.uid;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.nick;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.cover_url;
        if (r30 == null) goto L43;
        r3 = r30.hashCode();
    L43:
        int r31 = r29 + r3;
        this.hashCode = r31;
        return r31;
    L39:
        r28 = 0;
        goto L40
    L35:
        r25 = 0;
        goto L36
    L31:
        r22 = 0;
        goto L32
    L27:
        r19 = 0;
        goto L28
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
    L45:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.id = this.id;
        r0.digest = this.digest;
        r0.audio_url = this.audio_url;
        r0.song_id = this.song_id;
        r0.song_name = this.song_name;
        r0.lyric_url = this.lyric_url;
        r0.create_time = this.create_time;
        r0.uid = this.uid.longValue();
        r0.nick = this.nick;
        r0.cover_url = this.cover_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
