package net.ihago.money.api.itemguide;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GuideNotify extends AndroidMessage<GuideNotify, Builder> {
    public static final ProtoAdapter<GuideNotify> ADAPTER = null;
    public static final Parcelable.Creator<GuideNotify> CREATOR = null;
    public static final Long DEFAULT_GIFT_ID = null;
    public static final String DEFAULT_GUIDE_MSG = "";
    public static final String DEFAULT_ICON_URL = "";
    public static final Boolean DEFAULT_IS_NEW = null;
    public static final String DEFAULT_KEY = "";
    public static final String DEFAULT_SENDER_NICK = "";
    public static final Long DEFAULT_SENDER_UID = null;
    public static final Integer DEFAULT_URI = null;
    public static final String DEFAULT_VAL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long gift_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String guide_msg;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String icon_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 13)
    public final Boolean is_new;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String key;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String sender_nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long sender_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer uri;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String val;

    public static final class Builder extends Message.Builder<GuideNotify, Builder> {
        public long gift_id;
        public String guide_msg;
        public Header header;
        public String icon_url;
        public boolean is_new;
        public String key;
        public String sender_nick;
        public long sender_uid;
        public int uri;
        public String val;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GuideNotify build() {
            return new GuideNotify(this.header, Integer.valueOf(this.uri), this.icon_url, this.sender_nick, Long.valueOf(this.sender_uid), Long.valueOf(this.gift_id), this.guide_msg, this.key, this.val, Boolean.valueOf(this.is_new), super.buildUnknownFields());
        }

        public Builder gift_id(Long r3) {
            this.gift_id = r3.longValue();
            return this;
        }

        public Builder guide_msg(String r1) {
            this.guide_msg = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder icon_url(String r1) {
            this.icon_url = r1;
            return this;
        }

        public Builder is_new(Boolean r1) {
            this.is_new = r1.booleanValue();
            return this;
        }

        public Builder key(String r1) {
            this.key = r1;
            return this;
        }

        public Builder sender_nick(String r1) {
            this.sender_nick = r1;
            return this;
        }

        public Builder sender_uid(Long r3) {
            this.sender_uid = r3.longValue();
            return this;
        }

        public Builder uri(Integer r1) {
            this.uri = r1.intValue();
            return this;
        }

        public Builder val(String r1) {
            this.val = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GuideNotify> r0 = ProtoAdapter.newMessageAdapter(GuideNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = 0;
        DEFAULT_SENDER_UID = 0L;
        DEFAULT_GIFT_ID = 0L;
        DEFAULT_IS_NEW = Boolean.FALSE;
    }

    public GuideNotify(Header r13, Integer r14, String r15, String r16, Long r17, Long r18, String r19, String r20, String r21, Boolean r22) {
        this(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, ByteString.EMPTY);
    }

    public GuideNotify(Header r2, Integer r3, String r4, String r5, Long r6, Long r7, String r8, String r9, String r10, Boolean r11, ByteString r12) {
        super(ADAPTER, r12);
        this.header = r2;
        this.uri = r3;
        this.icon_url = r4;
        this.sender_nick = r5;
        this.sender_uid = r6;
        this.gift_id = r7;
        this.guide_msg = r8;
        this.key = r9;
        this.val = r10;
        this.is_new = r11;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GuideNotify) == true) goto L8;
        return false;
    L8:
        GuideNotify r6 = (GuideNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L31:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L31;
        if (Internal.equals(this.uri, r6.uri) == false) goto L31;
        if (Internal.equals(this.icon_url, r6.icon_url) == false) goto L31;
        if (Internal.equals(this.sender_nick, r6.sender_nick) == false) goto L31;
        if (Internal.equals(this.sender_uid, r6.sender_uid) == false) goto L31;
        if (Internal.equals(this.gift_id, r6.gift_id) == false) goto L31;
        if (Internal.equals(this.guide_msg, r6.guide_msg) == false) goto L31;
        if (Internal.equals(this.key, r6.key) == false) goto L31;
        if (Internal.equals(this.val, r6.val) == false) goto L31;
        if (Internal.equals(this.is_new, r6.is_new) == false) goto L31;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L45;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.icon_url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.sender_nick;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.sender_uid;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.gift_id;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.guide_msg;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.key;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.val;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Boolean r30 = this.is_new;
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
        r0.header = this.header;
        r0.uri = this.uri.intValue();
        r0.icon_url = this.icon_url;
        r0.sender_nick = this.sender_nick;
        r0.sender_uid = this.sender_uid.longValue();
        r0.gift_id = this.gift_id.longValue();
        r0.guide_msg = this.guide_msg;
        r0.key = this.key;
        r0.val = this.val;
        r0.is_new = this.is_new.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
