package common;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class Header extends AndroidMessage<Header, Builder> {
    public static final ProtoAdapter<Header> ADAPTER = null;
    public static final Parcelable.Creator<Header> CREATOR = null;
    public static final Boolean DEFAULT_BACK_GROUND = null;
    public static final ByteString DEFAULT_BIZ = null;
    public static final Long DEFAULT_CODE = null;
    public static final String DEFAULT_GAMEID = "";
    public static final String DEFAULT_LANG = "";
    public static final String DEFAULT_METHOD = "";
    public static final MSGTYPE DEFAULT_MSGTYPE = null;
    public static final String DEFAULT_ROOMID = "";
    public static final ByteString DEFAULT_ROUTING_KEY = null;
    public static final Long DEFAULT_SEQID = null;
    public static final String DEFAULT_SNAME = "";
    public static final String DEFAULT_TID = "";
    public static final String DEFAULT_VERSION = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _msgtype_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean back_ground;

    /* JADX INFO: renamed from: biz, reason: collision with root package name */
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BYTES", tag = 11)
    public final ByteString f1020biz;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BYTES", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final Map<String, ByteString> extend;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String gameid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String lang;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String method;

    @WireField(adapter = "common.Header$MSGTYPE#ADAPTER", tag = 9)
    public final MSGTYPE msgtype;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String roomid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BYTES", tag = 13)
    public final ByteString routing_key;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long seqid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String sname;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String tid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String version;

    public static final class Builder extends Message.Builder<Header, Builder> {
        private int _msgtype_value;
        public boolean back_ground;

        /* JADX INFO: renamed from: biz, reason: collision with root package name */
        public ByteString f1021biz;
        public long code;
        public Map<String, ByteString> extend;
        public String gameid;
        public String lang;
        public String method;
        public MSGTYPE msgtype;
        public String roomid;
        public ByteString routing_key;
        public long seqid;
        public String sname;
        public String tid;
        public String version;

        public Builder() {
            this.extend = Internal.newMutableMap();
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._msgtype_value = r1;
            return r1;
        }

        public Builder back_ground(Boolean r1) {
            this.back_ground = r1.booleanValue();
            return this;
        }

        public Builder biz(ByteString r1) {
            this.f1021biz = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Header build() {
            return new Header(this.sname, Long.valueOf(this.seqid), Long.valueOf(this.code), this.lang, this.tid, this.roomid, this.method, this.version, this.msgtype, this._msgtype_value, Boolean.valueOf(this.back_ground), this.f1021biz, this.extend, this.routing_key, this.gameid, super.buildUnknownFields());
        }

        public Builder code(Long r3) {
            this.code = r3.longValue();
            return this;
        }

        public Builder extend(Map<String, ByteString> r1) {
            Internal.checkElementsNotNull(r1);
            this.extend = r1;
            return this;
        }

        public Builder gameid(String r1) {
            this.gameid = r1;
            return this;
        }

        public Builder lang(String r1) {
            this.lang = r1;
            return this;
        }

        public Builder method(String r1) {
            this.method = r1;
            return this;
        }

        public Builder msgtype(MSGTYPE r2) {
            this.msgtype = r2;
            if (r2 == MSGTYPE.UNRECOGNIZED) goto L5;
            this._msgtype_value = r2.getValue();
        L5:
            return this;
        }

        public Builder roomid(String r1) {
            this.roomid = r1;
            return this;
        }

        public Builder routing_key(ByteString r1) {
            this.routing_key = r1;
            return this;
        }

        public Builder seqid(Long r3) {
            this.seqid = r3.longValue();
            return this;
        }

        public Builder sname(String r1) {
            this.sname = r1;
            return this;
        }

        public Builder tid(String r1) {
            this.tid = r1;
            return this;
        }

        public Builder version(String r1) {
            this.version = r1;
            return this;
        }
    }

    public static final enum MSGTYPE extends Enum<MSGTYPE> implements WireEnum {
        private static final /* synthetic */ MSGTYPE[] $VALUES = null;
        public static final ProtoAdapter<MSGTYPE> ADAPTER = null;
        public static final MSGTYPE MSGTYPE_NOTICE = null;
        public static final MSGTYPE MSGTYPE_REQ = null;
        public static final MSGTYPE MSGTYPE_RESP = null;
        public static final MSGTYPE MSGTYPE_UNKNOWN = null;
        public static final MSGTYPE UNRECOGNIZED = null;
        private final int value;

        static {
            MSGTYPE r0 = new MSGTYPE("MSGTYPE_UNKNOWN", 0, 0);
            MSGTYPE_UNKNOWN = r0;
            MSGTYPE r1 = new MSGTYPE("MSGTYPE_REQ", 1, 1);
            MSGTYPE_REQ = r1;
            MSGTYPE r3 = new MSGTYPE("MSGTYPE_RESP", 2, 2);
            MSGTYPE_RESP = r3;
            MSGTYPE r5 = new MSGTYPE("MSGTYPE_NOTICE", 3, 3);
            MSGTYPE_NOTICE = r5;
            MSGTYPE r7 = new MSGTYPE("UNRECOGNIZED", 4, -1);
            UNRECOGNIZED = r7;
            $VALUES = new MSGTYPE[]{r0, r1, r3, r5, r7};
            ADAPTER = ProtoAdapter.newEnumAdapter(MSGTYPE.class);
        }

        private MSGTYPE(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static MSGTYPE fromValue(int r1) {
            if (r1 == 0) goto L18;
            if (r1 == 1) goto L16;
            if (r1 == 2) goto L14;
            if (r1 == 3) goto L12;
            return UNRECOGNIZED;
        L12:
            return MSGTYPE_NOTICE;
        L14:
            return MSGTYPE_RESP;
        L16:
            return MSGTYPE_REQ;
        L18:
            return MSGTYPE_UNKNOWN;
        }

        public static MSGTYPE valueOf(String r1) {
            return (MSGTYPE) Enum.valueOf(MSGTYPE.class, r1);
        }

        public static MSGTYPE[] values() {
            return (MSGTYPE[]) $VALUES.clone();
        }

        @Override // com.squareup.wire.WireEnum
        public int getValue() {
            return this.value;
        }
    }

    static {
        ProtoAdapter<Header> r0 = ProtoAdapter.newMessageAdapter(Header.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQID = 0L;
        DEFAULT_CODE = 0L;
        DEFAULT_MSGTYPE = MSGTYPE.MSGTYPE_UNKNOWN;
        DEFAULT_BACK_GROUND = Boolean.FALSE;
        ByteString r1 = ByteString.EMPTY;
        DEFAULT_BIZ = r1;
        DEFAULT_ROUTING_KEY = r1;
    }

    public Header(String r18, Long r19, Long r20, String r21, String r22, String r23, String r24, String r25, MSGTYPE r26, int r27, Boolean r28, ByteString r29, Map<String, ByteString> r30, ByteString r31, String r32) {
        this(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, ByteString.EMPTY);
    }

    public Header(String r4, Long r5, Long r6, String r7, String r8, String r9, String r10, String r11, MSGTYPE r12, int r13, Boolean r14, ByteString r15, Map<String, ByteString> r16, ByteString r17, String r18, ByteString r19) {
        super(ADAPTER, r19);
        DEFAULT_MSGTYPE.getValue();
        this.sname = r4;
        this.seqid = r5;
        this.code = r6;
        this.lang = r7;
        this.tid = r8;
        this.roomid = r9;
        this.method = r10;
        this.version = r11;
        this.msgtype = r12;
        this._msgtype_value = r13;
        this.back_ground = r14;
        this.f1020biz = r15;
        this.extend = Internal.immutableCopyOf("extend", r16);
        this.routing_key = r17;
        this.gameid = r18;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Header) == true) goto L8;
        return false;
    L8:
        Header r6 = (Header) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L41:
        return false;
    L11:
        if (Internal.equals(this.sname, r6.sname) == false) goto L41;
        if (Internal.equals(this.seqid, r6.seqid) == false) goto L41;
        if (Internal.equals(this.code, r6.code) == false) goto L41;
        if (Internal.equals(this.lang, r6.lang) == false) goto L41;
        if (Internal.equals(this.tid, r6.tid) == false) goto L41;
        if (Internal.equals(this.roomid, r6.roomid) == false) goto L41;
        if (Internal.equals(this.method, r6.method) == false) goto L41;
        if (Internal.equals(this.version, r6.version) == false) goto L41;
        if (Internal.equals(this.msgtype, r6.msgtype) == false) goto L41;
        if (Internal.equals(Integer.valueOf(this._msgtype_value), Integer.valueOf(r6._msgtype_value)) == false) goto L41;
        if (Internal.equals(this.back_ground, r6.back_ground) == false) goto L41;
        if (Internal.equals(this.f1020biz, r6.f1020biz) == false) goto L41;
        if (this.extend.equals(r6.extend) == false) goto L41;
        if (Internal.equals(this.routing_key, r6.routing_key) == false) goto L41;
        if (Internal.equals(this.gameid, r6.gameid) == false) goto L41;
        return true;
    }

    public final int getMsgtypeValue() {
        return this._msgtype_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L57;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.sname;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.seqid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.code;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.lang;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.tid;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.roomid;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.method;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.version;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        MSGTYPE r27 = this.msgtype;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (((r26 + r28) * 37) + this._msgtype_value) * 37;
        Boolean r30 = this.back_ground;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        ByteString r33 = this.f1020biz;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (((r32 + r34) * 37) + this.extend.hashCode()) * 37;
        ByteString r36 = this.routing_key;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        String r39 = this.gameid;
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
        r0.sname = this.sname;
        r0.seqid = this.seqid.longValue();
        r0.code = this.code.longValue();
        r0.lang = this.lang;
        r0.tid = this.tid;
        r0.roomid = this.roomid;
        r0.method = this.method;
        r0.version = this.version;
        r0.msgtype = this.msgtype;
        Builder.access$002(r0, this._msgtype_value);
        r0.back_ground = this.back_ground.booleanValue();
        r0.f1021biz = this.f1020biz;
        r0.extend = Internal.copyOf(this.extend);
        r0.routing_key = this.routing_key;
        r0.gameid = this.gameid;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
