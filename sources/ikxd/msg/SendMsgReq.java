package ikxd.msg;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class SendMsgReq extends AndroidMessage<SendMsgReq, Builder> {
    public static final ProtoAdapter<SendMsgReq> ADAPTER = null;
    public static final Parcelable.Creator<SendMsgReq> CREATOR = null;
    public static final String DEFAULT_MSG = "";
    public static final Long DEFAULT_MSG_INNERTYPE = null;
    public static final Long DEFAULT_MSG_TYPE = null;
    public static final Boolean DEFAULT_NOPUSH = null;
    public static final String DEFAULT_PUSH_CONTENT = "";
    public static final String DEFAULT_PUSH_PAYLOAD = "";
    public static final String DEFAULT_PUSH_TITLE = "";
    public static final String DEFAULT_SEQ = "";
    public static final String DEFAULT_SESSION_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long msg_innertype;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long msg_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 9)
    public final Boolean nopush;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String push_content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String push_payload;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String push_title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String seq;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String session_id;

    public static final class Builder extends Message.Builder<SendMsgReq, Builder> {
        public String msg;
        public long msg_innertype;
        public long msg_type;
        public boolean nopush;
        public String push_content;
        public String push_payload;
        public String push_title;
        public String seq;
        public String session_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SendMsgReq build() {
            return new SendMsgReq(this.seq, this.session_id, Long.valueOf(this.msg_type), Long.valueOf(this.msg_innertype), this.msg, this.push_title, this.push_content, this.push_payload, Boolean.valueOf(this.nopush), super.buildUnknownFields());
        }

        public Builder msg(String r1) {
            this.msg = r1;
            return this;
        }

        public Builder msg_innertype(Long r3) {
            this.msg_innertype = r3.longValue();
            return this;
        }

        public Builder msg_type(Long r3) {
            this.msg_type = r3.longValue();
            return this;
        }

        public Builder nopush(Boolean r1) {
            this.nopush = r1.booleanValue();
            return this;
        }

        public Builder push_content(String r1) {
            this.push_content = r1;
            return this;
        }

        public Builder push_payload(String r1) {
            this.push_payload = r1;
            return this;
        }

        public Builder push_title(String r1) {
            this.push_title = r1;
            return this;
        }

        public Builder seq(String r1) {
            this.seq = r1;
            return this;
        }

        public Builder session_id(String r1) {
            this.session_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SendMsgReq> r0 = ProtoAdapter.newMessageAdapter(SendMsgReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_MSG_TYPE = 0L;
        DEFAULT_MSG_INNERTYPE = 0L;
        DEFAULT_NOPUSH = Boolean.FALSE;
    }

    public SendMsgReq(String r12, String r13, Long r14, Long r15, String r16, String r17, String r18, String r19, Boolean r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public SendMsgReq(String r2, String r3, Long r4, Long r5, String r6, String r7, String r8, String r9, Boolean r10, ByteString r11) {
        super(ADAPTER, r11);
        this.seq = r2;
        this.session_id = r3;
        this.msg_type = r4;
        this.msg_innertype = r5;
        this.msg = r6;
        this.push_title = r7;
        this.push_content = r8;
        this.push_payload = r9;
        this.nopush = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SendMsgReq) == true) goto L8;
        return false;
    L8:
        SendMsgReq r6 = (SendMsgReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.seq, r6.seq) == false) goto L29;
        if (Internal.equals(this.session_id, r6.session_id) == false) goto L29;
        if (Internal.equals(this.msg_type, r6.msg_type) == false) goto L29;
        if (Internal.equals(this.msg_innertype, r6.msg_innertype) == false) goto L29;
        if (Internal.equals(this.msg, r6.msg) == false) goto L29;
        if (Internal.equals(this.push_title, r6.push_title) == false) goto L29;
        if (Internal.equals(this.push_content, r6.push_content) == false) goto L29;
        if (Internal.equals(this.push_payload, r6.push_payload) == false) goto L29;
        if (Internal.equals(this.nopush, r6.nopush) == false) goto L29;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L41;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.seq;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.session_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.msg_type;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.msg_innertype;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.msg;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.push_title;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.push_content;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.push_payload;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Boolean r27 = this.nopush;
        if (r27 == null) goto L39;
        r3 = r27.hashCode();
    L39:
        int r28 = r26 + r3;
        this.hashCode = r28;
        return r28;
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
    L41:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.seq = this.seq;
        r0.session_id = this.session_id;
        r0.msg_type = this.msg_type.longValue();
        r0.msg_innertype = this.msg_innertype.longValue();
        r0.msg = this.msg;
        r0.push_title = this.push_title;
        r0.push_content = this.push_content;
        r0.push_payload = this.push_payload;
        r0.nopush = this.nopush.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
