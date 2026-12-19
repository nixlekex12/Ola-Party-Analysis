package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NoticeItem extends AndroidMessage<NoticeItem, Builder> {
    public static final ProtoAdapter<NoticeItem> ADAPTER = null;
    public static final Parcelable.Creator<NoticeItem> CREATOR = null;
    public static final String DEFAULT_GAMEID = "";
    public static final Boolean DEFAULT_HAS_READ = null;
    public static final Integer DEFAULT_INVITE_TYPE = null;
    public static final ByteString DEFAULT_PAYLOAD = null;
    public static final Boolean DEFAULT_PROCESSED = null;
    public static final Long DEFAULT_SEQID = null;
    public static final String DEFAULT_SOURCE = "";
    public static final Integer DEFAULT_TAB_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String gameid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean has_read;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer invite_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BYTES", tag = 3)
    public final ByteString payload;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 14)
    public final Boolean processed;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long seqid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String source;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 13)
    public final Integer tab_type;

    public static final class Builder extends Message.Builder<NoticeItem, Builder> {
        public String gameid;
        public boolean has_read;
        public int invite_type;
        public ByteString payload;
        public boolean processed;
        public long seqid;
        public String source;
        public int tab_type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NoticeItem build() {
            return new NoticeItem(Long.valueOf(this.seqid), Boolean.valueOf(this.has_read), this.payload, this.source, this.gameid, Integer.valueOf(this.invite_type), Integer.valueOf(this.tab_type), Boolean.valueOf(this.processed), super.buildUnknownFields());
        }

        public Builder gameid(String r1) {
            this.gameid = r1;
            return this;
        }

        public Builder has_read(Boolean r1) {
            this.has_read = r1.booleanValue();
            return this;
        }

        public Builder invite_type(Integer r1) {
            this.invite_type = r1.intValue();
            return this;
        }

        public Builder payload(ByteString r1) {
            this.payload = r1;
            return this;
        }

        public Builder processed(Boolean r1) {
            this.processed = r1.booleanValue();
            return this;
        }

        public Builder seqid(Long r3) {
            this.seqid = r3.longValue();
            return this;
        }

        public Builder source(String r1) {
            this.source = r1;
            return this;
        }

        public Builder tab_type(Integer r1) {
            this.tab_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<NoticeItem> r0 = ProtoAdapter.newMessageAdapter(NoticeItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQID = 0L;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_HAS_READ = r1;
        DEFAULT_PAYLOAD = ByteString.EMPTY;
        DEFAULT_INVITE_TYPE = 0;
        DEFAULT_TAB_TYPE = 0;
        DEFAULT_PROCESSED = r1;
    }

    public NoticeItem(Long r11, Boolean r12, ByteString r13, String r14, String r15, Integer r16, Integer r17, Boolean r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public NoticeItem(Long r2, Boolean r3, ByteString r4, String r5, String r6, Integer r7, Integer r8, Boolean r9, ByteString r10) {
        super(ADAPTER, r10);
        this.seqid = r2;
        this.has_read = r3;
        this.payload = r4;
        this.source = r5;
        this.gameid = r6;
        this.invite_type = r7;
        this.tab_type = r8;
        this.processed = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NoticeItem) == true) goto L8;
        return false;
    L8:
        NoticeItem r6 = (NoticeItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.seqid, r6.seqid) == false) goto L27;
        if (Internal.equals(this.has_read, r6.has_read) == false) goto L27;
        if (Internal.equals(this.payload, r6.payload) == false) goto L27;
        if (Internal.equals(this.source, r6.source) == false) goto L27;
        if (Internal.equals(this.gameid, r6.gameid) == false) goto L27;
        if (Internal.equals(this.invite_type, r6.invite_type) == false) goto L27;
        if (Internal.equals(this.tab_type, r6.tab_type) == false) goto L27;
        if (Internal.equals(this.processed, r6.processed) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.seqid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.has_read;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        ByteString r9 = this.payload;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.source;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.gameid;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.invite_type;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.tab_type;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Boolean r24 = this.processed;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = r23 + r3;
        this.hashCode = r25;
        return r25;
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
    L37:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.seqid = this.seqid.longValue();
        r0.has_read = this.has_read.booleanValue();
        r0.payload = this.payload;
        r0.source = this.source;
        r0.gameid = this.gameid;
        r0.invite_type = this.invite_type.intValue();
        r0.tab_type = this.tab_type.intValue();
        r0.processed = this.processed.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
