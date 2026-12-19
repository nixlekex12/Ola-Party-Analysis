package net.ihago.bbs.srv.game;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class VideoData extends AndroidMessage<VideoData, Builder> {
    public static final ProtoAdapter<VideoData> ADAPTER = null;
    public static final Parcelable.Creator<VideoData> CREATOR = null;
    public static final String DEFAULT_GID = "";
    public static final Integer DEFAULT_HEIGHT = null;
    public static final String DEFAULT_JUMP_LINK = "";
    public static final Long DEFAULT_SCORE = null;
    public static final String DEFAULT_SEQ = "";
    public static final String DEFAULT_SNAPSHOT = "";
    public static final Integer DEFAULT_STARS = null;
    public static final Long DEFAULT_TARGET = null;
    public static final Long DEFAULT_UID = null;
    public static final String DEFAULT_URL = "";
    public static final Integer DEFAULT_WIDTH = null;
    public static final Boolean DEFAULT_WIN = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String gid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer height;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String jump_link;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long score;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String seq;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String snapshot;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer stars;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long target;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer width;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean win;

    public static final class Builder extends Message.Builder<VideoData, Builder> {
        public String gid;
        public int height;
        public String jump_link;
        public long score;
        public String seq;
        public String snapshot;
        public int stars;
        public long target;
        public long uid;
        public String url;
        public int width;
        public boolean win;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public VideoData build() {
            return new VideoData(this.snapshot, this.url, Boolean.valueOf(this.win), Long.valueOf(this.score), Long.valueOf(this.target), Long.valueOf(this.uid), this.gid, Integer.valueOf(this.stars), Integer.valueOf(this.width), Integer.valueOf(this.height), this.seq, this.jump_link, super.buildUnknownFields());
        }

        public Builder gid(String r1) {
            this.gid = r1;
            return this;
        }

        public Builder height(Integer r1) {
            this.height = r1.intValue();
            return this;
        }

        public Builder jump_link(String r1) {
            this.jump_link = r1;
            return this;
        }

        public Builder score(Long r3) {
            this.score = r3.longValue();
            return this;
        }

        public Builder seq(String r1) {
            this.seq = r1;
            return this;
        }

        public Builder snapshot(String r1) {
            this.snapshot = r1;
            return this;
        }

        public Builder stars(Integer r1) {
            this.stars = r1.intValue();
            return this;
        }

        public Builder target(Long r3) {
            this.target = r3.longValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }

        public Builder url(String r1) {
            this.url = r1;
            return this;
        }

        public Builder width(Integer r1) {
            this.width = r1.intValue();
            return this;
        }

        public Builder win(Boolean r1) {
            this.win = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<VideoData> r0 = ProtoAdapter.newMessageAdapter(VideoData.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_WIN = Boolean.FALSE;
        DEFAULT_SCORE = 0L;
        DEFAULT_TARGET = 0L;
        DEFAULT_UID = 0L;
        DEFAULT_STARS = 0;
        DEFAULT_WIDTH = 0;
        DEFAULT_HEIGHT = 0;
    }

    public VideoData(String r15, String r16, Boolean r17, Long r18, Long r19, Long r20, String r21, Integer r22, Integer r23, Integer r24, String r25, String r26) {
        this(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, ByteString.EMPTY);
    }

    public VideoData(String r2, String r3, Boolean r4, Long r5, Long r6, Long r7, String r8, Integer r9, Integer r10, Integer r11, String r12, String r13, ByteString r14) {
        super(ADAPTER, r14);
        this.snapshot = r2;
        this.url = r3;
        this.win = r4;
        this.score = r5;
        this.target = r6;
        this.uid = r7;
        this.gid = r8;
        this.stars = r9;
        this.width = r10;
        this.height = r11;
        this.seq = r12;
        this.jump_link = r13;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof VideoData) == true) goto L8;
        return false;
    L8:
        VideoData r6 = (VideoData) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L35:
        return false;
    L11:
        if (Internal.equals(this.snapshot, r6.snapshot) == false) goto L35;
        if (Internal.equals(this.url, r6.url) == false) goto L35;
        if (Internal.equals(this.win, r6.win) == false) goto L35;
        if (Internal.equals(this.score, r6.score) == false) goto L35;
        if (Internal.equals(this.target, r6.target) == false) goto L35;
        if (Internal.equals(this.uid, r6.uid) == false) goto L35;
        if (Internal.equals(this.gid, r6.gid) == false) goto L35;
        if (Internal.equals(this.stars, r6.stars) == false) goto L35;
        if (Internal.equals(this.width, r6.width) == false) goto L35;
        if (Internal.equals(this.height, r6.height) == false) goto L35;
        if (Internal.equals(this.seq, r6.seq) == false) goto L35;
        if (Internal.equals(this.jump_link, r6.jump_link) == false) goto L35;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L53;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.snapshot;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.url;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.win;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.score;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.target;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.uid;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.gid;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.stars;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Integer r27 = this.width;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Integer r30 = this.height;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.seq;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.jump_link;
        if (r36 == null) goto L51;
        r3 = r36.hashCode();
    L51:
        int r37 = r35 + r3;
        this.hashCode = r37;
        return r37;
    L47:
        r34 = 0;
        goto L48
    L43:
        r31 = 0;
        goto L44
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
    L53:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.snapshot = this.snapshot;
        r0.url = this.url;
        r0.win = this.win.booleanValue();
        r0.score = this.score.longValue();
        r0.target = this.target.longValue();
        r0.uid = this.uid.longValue();
        r0.gid = this.gid;
        r0.stars = this.stars.intValue();
        r0.width = this.width.intValue();
        r0.height = this.height.intValue();
        r0.seq = this.seq;
        r0.jump_link = this.jump_link;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
