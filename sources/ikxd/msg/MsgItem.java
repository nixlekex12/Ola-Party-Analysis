package ikxd.msg;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class MsgItem extends AndroidMessage<MsgItem, Builder> {
    public static final ProtoAdapter<MsgItem> ADAPTER = null;
    public static final Parcelable.Creator<MsgItem> CREATOR = null;
    public static final Action DEFAULT_ACTION = null;
    public static final String DEFAULT_AVATAR = "";
    public static final Long DEFAULT_FROM_UID = null;
    public static final String DEFAULT_MSG = "";
    public static final Long DEFAULT_MSG_INNERTYPE = null;
    public static final Long DEFAULT_MSG_TYPE = null;
    public static final Long DEFAULT_PUSHID = null;
    public static final String DEFAULT_PUSH_CONTENT = "";
    public static final String DEFAULT_PUSH_PAYLOAD = "";
    public static final String DEFAULT_PUSH_TITLE = "";
    public static final Long DEFAULT_SEND_TIME = null;
    public static final String DEFAULT_SEQ = "";
    public static final String DEFAULT_SESSION_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _action_value;

    @WireField(adapter = "ikxd.msg.Action#ADAPTER", tag = 8)
    public final Action action;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long from_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long msg_innertype;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long msg_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String push_content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String push_payload;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String push_title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long pushid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long send_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String seq;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String session_id;

    public static final class Builder extends Message.Builder<MsgItem, Builder> {
        private int _action_value;
        public Action action;
        public String avatar;
        public long from_uid;
        public String msg;
        public long msg_innertype;
        public long msg_type;
        public String push_content;
        public String push_payload;
        public String push_title;
        public long pushid;
        public long send_time;
        public String seq;
        public String session_id;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._action_value = r1;
            return r1;
        }

        public Builder action(Action r2) {
            this.action = r2;
            if (r2 == Action.UNRECOGNIZED) goto L5;
            this._action_value = r2.getValue();
        L5:
            return this;
        }

        public Builder avatar(String r1) {
            this.avatar = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MsgItem build() {
            return new MsgItem(this.session_id, Long.valueOf(this.from_uid), Long.valueOf(this.msg_type), Long.valueOf(this.msg_innertype), this.msg, Long.valueOf(this.send_time), this.seq, this.action, this._action_value, Long.valueOf(this.pushid), this.avatar, this.push_title, this.push_content, this.push_payload, super.buildUnknownFields());
        }

        public Builder from_uid(Long r3) {
            this.from_uid = r3.longValue();
            return this;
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

        public Builder pushid(Long r3) {
            this.pushid = r3.longValue();
            return this;
        }

        public Builder send_time(Long r3) {
            this.send_time = r3.longValue();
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
        ProtoAdapter<MsgItem> r0 = ProtoAdapter.newMessageAdapter(MsgItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_FROM_UID = 0L;
        DEFAULT_MSG_TYPE = 0L;
        DEFAULT_MSG_INNERTYPE = 0L;
        DEFAULT_SEND_TIME = 0L;
        DEFAULT_ACTION = Action.kAction_UNKNOWN;
        DEFAULT_PUSHID = 0L;
    }

    public MsgItem(String r17, Long r18, Long r19, Long r20, String r21, Long r22, String r23, Action r24, int r25, Long r26, String r27, String r28, String r29, String r30) {
        this(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, ByteString.EMPTY);
    }

    public MsgItem(String r4, Long r5, Long r6, Long r7, String r8, Long r9, String r10, Action r11, int r12, Long r13, String r14, String r15, String r16, String r17, ByteString r18) {
        super(ADAPTER, r18);
        DEFAULT_ACTION.getValue();
        this.session_id = r4;
        this.from_uid = r5;
        this.msg_type = r6;
        this.msg_innertype = r7;
        this.msg = r8;
        this.send_time = r9;
        this.seq = r10;
        this.action = r11;
        this._action_value = r12;
        this.pushid = r13;
        this.avatar = r14;
        this.push_title = r15;
        this.push_content = r16;
        this.push_payload = r17;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MsgItem) == true) goto L8;
        return false;
    L8:
        MsgItem r6 = (MsgItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L39:
        return false;
    L11:
        if (Internal.equals(this.session_id, r6.session_id) == false) goto L39;
        if (Internal.equals(this.from_uid, r6.from_uid) == false) goto L39;
        if (Internal.equals(this.msg_type, r6.msg_type) == false) goto L39;
        if (Internal.equals(this.msg_innertype, r6.msg_innertype) == false) goto L39;
        if (Internal.equals(this.msg, r6.msg) == false) goto L39;
        if (Internal.equals(this.send_time, r6.send_time) == false) goto L39;
        if (Internal.equals(this.seq, r6.seq) == false) goto L39;
        if (Internal.equals(this.action, r6.action) == false) goto L39;
        if (Internal.equals(Integer.valueOf(this._action_value), Integer.valueOf(r6._action_value)) == false) goto L39;
        if (Internal.equals(this.pushid, r6.pushid) == false) goto L39;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L39;
        if (Internal.equals(this.push_title, r6.push_title) == false) goto L39;
        if (Internal.equals(this.push_content, r6.push_content) == false) goto L39;
        if (Internal.equals(this.push_payload, r6.push_payload) == false) goto L39;
        return true;
    }

    public final int getActionValue() {
        return this._action_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L57;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.session_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.from_uid;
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
        Long r18 = this.send_time;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.seq;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Action r24 = this.action;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (((r23 + r25) * 37) + this._action_value) * 37;
        Long r27 = this.pushid;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.avatar;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.push_title;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.push_content;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        String r39 = this.push_payload;
        if (r39 == null) goto L55;
        r3 = r39.hashCode();
    L55:
        int r40 = r38 + r3;
        this.hashCode = r40;
        return r40;
    L51:
        r37 = 0;
        goto L52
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
    L57:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.session_id = this.session_id;
        r0.from_uid = this.from_uid.longValue();
        r0.msg_type = this.msg_type.longValue();
        r0.msg_innertype = this.msg_innertype.longValue();
        r0.msg = this.msg;
        r0.send_time = this.send_time.longValue();
        r0.seq = this.seq;
        r0.action = this.action;
        Builder.access$002(r0, this._action_value);
        r0.pushid = this.pushid.longValue();
        r0.avatar = this.avatar;
        r0.push_title = this.push_title;
        r0.push_content = this.push_content;
        r0.push_payload = this.push_payload;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
