package net.ihago.money.api.giftwall;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Gift extends AndroidMessage<Gift, Builder> {
    public static final ProtoAdapter<Gift> ADAPTER = null;
    public static final Parcelable.Creator<Gift> CREATOR = null;
    public static final Long DEFAULT_AMOUNT = null;
    public static final String DEFAULT_AVATAR = "";
    public static final Long DEFAULT_CARD_LITUP_NUM = null;
    public static final String DEFAULT_CORNER_ICON = "";
    public static final Long DEFAULT_CORNER_ICON_TIME = null;
    public static final Boolean DEFAULT_IS_LITUP = null;
    public static final String DEFAULT_JUMP_URL = "";
    public static final Long DEFAULT_MY_SEND = null;
    public static final String DEFAULT_NAME = "";
    public static final String DEFAULT_NICK = "";
    public static final Long DEFAULT_PROPS_ID = null;
    public static final Long DEFAULT_SEND = null;
    public static final String DEFAULT_STATIC_ICON = "";
    public static final Long DEFAULT_TIMESTAMP = null;
    public static final Long DEFAULT_TO_LITUP_TIP = null;
    public static final Long DEFAULT_TYPE = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 15)
    public final Long amount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 16)
    public final Long card_litup_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String corner_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 17)
    public final Long corner_icon_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean is_litup;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long my_send;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long props_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long send;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String static_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long timestamp;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long to_litup_tip;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long uid;

    public static final class Builder extends Message.Builder<Gift, Builder> {
        public long amount;
        public String avatar;
        public long card_litup_num;
        public String corner_icon;
        public long corner_icon_time;
        public boolean is_litup;
        public String jump_url;
        public long my_send;
        public String name;
        public String nick;
        public long props_id;
        public long send;
        public String static_icon;
        public long timestamp;
        public long to_litup_tip;
        public long type;
        public long uid;

        public Builder() {
        }

        public Builder amount(Long r3) {
            this.amount = r3.longValue();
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
        public Gift build() {
            return new Gift(this, super.buildUnknownFields());
        }

        public Builder card_litup_num(Long r3) {
            this.card_litup_num = r3.longValue();
            return this;
        }

        public Builder corner_icon(String r1) {
            this.corner_icon = r1;
            return this;
        }

        public Builder corner_icon_time(Long r3) {
            this.corner_icon_time = r3.longValue();
            return this;
        }

        public Builder is_litup(Boolean r1) {
            this.is_litup = r1.booleanValue();
            return this;
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder my_send(Long r3) {
            this.my_send = r3.longValue();
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder nick(String r1) {
            this.nick = r1;
            return this;
        }

        public Builder props_id(Long r3) {
            this.props_id = r3.longValue();
            return this;
        }

        public Builder send(Long r3) {
            this.send = r3.longValue();
            return this;
        }

        public Builder static_icon(String r1) {
            this.static_icon = r1;
            return this;
        }

        public Builder timestamp(Long r3) {
            this.timestamp = r3.longValue();
            return this;
        }

        public Builder to_litup_tip(Long r3) {
            this.to_litup_tip = r3.longValue();
            return this;
        }

        public Builder type(Long r3) {
            this.type = r3.longValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<Gift> r0 = ProtoAdapter.newMessageAdapter(Gift.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = 0L;
        DEFAULT_PROPS_ID = 0L;
        DEFAULT_IS_LITUP = Boolean.FALSE;
        DEFAULT_UID = 0L;
        DEFAULT_SEND = 0L;
        DEFAULT_TIMESTAMP = 0L;
        DEFAULT_MY_SEND = 0L;
        DEFAULT_TO_LITUP_TIP = 0L;
        DEFAULT_AMOUNT = 0L;
        DEFAULT_CARD_LITUP_NUM = 0L;
        DEFAULT_CORNER_ICON_TIME = 0L;
    }

    public Gift(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.type = Long.valueOf(r3.type);
        this.props_id = Long.valueOf(r3.props_id);
        this.name = r3.name;
        this.static_icon = r3.static_icon;
        this.is_litup = Boolean.valueOf(r3.is_litup);
        this.uid = Long.valueOf(r3.uid);
        this.nick = r3.nick;
        this.avatar = r3.avatar;
        this.send = Long.valueOf(r3.send);
        this.timestamp = Long.valueOf(r3.timestamp);
        this.corner_icon = r3.corner_icon;
        this.my_send = Long.valueOf(r3.my_send);
        this.to_litup_tip = Long.valueOf(r3.to_litup_tip);
        this.jump_url = r3.jump_url;
        this.amount = Long.valueOf(r3.amount);
        this.card_litup_num = Long.valueOf(r3.card_litup_num);
        this.corner_icon_time = Long.valueOf(r3.corner_icon_time);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Gift) == true) goto L8;
        return false;
    L8:
        Gift r6 = (Gift) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L45:
        return false;
    L11:
        if (Internal.equals(this.type, r6.type) == false) goto L45;
        if (Internal.equals(this.props_id, r6.props_id) == false) goto L45;
        if (Internal.equals(this.name, r6.name) == false) goto L45;
        if (Internal.equals(this.static_icon, r6.static_icon) == false) goto L45;
        if (Internal.equals(this.is_litup, r6.is_litup) == false) goto L45;
        if (Internal.equals(this.uid, r6.uid) == false) goto L45;
        if (Internal.equals(this.nick, r6.nick) == false) goto L45;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L45;
        if (Internal.equals(this.send, r6.send) == false) goto L45;
        if (Internal.equals(this.timestamp, r6.timestamp) == false) goto L45;
        if (Internal.equals(this.corner_icon, r6.corner_icon) == false) goto L45;
        if (Internal.equals(this.my_send, r6.my_send) == false) goto L45;
        if (Internal.equals(this.to_litup_tip, r6.to_litup_tip) == false) goto L45;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L45;
        if (Internal.equals(this.amount, r6.amount) == false) goto L45;
        if (Internal.equals(this.card_litup_num, r6.card_litup_num) == false) goto L45;
        if (Internal.equals(this.corner_icon_time, r6.corner_icon_time) == false) goto L45;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L73;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.props_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.name;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.static_icon;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.is_litup;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.uid;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.nick;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.avatar;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.send;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.timestamp;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.corner_icon;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Long r36 = this.my_send;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Long r39 = this.to_litup_tip;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        String r42 = this.jump_url;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        Long r45 = this.amount;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        Long r48 = this.card_litup_num;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        Long r51 = this.corner_icon_time;
        if (r51 == null) goto L71;
        r3 = r51.hashCode();
    L71:
        int r52 = r50 + r3;
        this.hashCode = r52;
        return r52;
    L67:
        r49 = 0;
        goto L68
    L63:
        r46 = 0;
        goto L64
    L59:
        r43 = 0;
        goto L60
    L55:
        r40 = 0;
        goto L56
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
    L73:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.type = this.type.longValue();
        r0.props_id = this.props_id.longValue();
        r0.name = this.name;
        r0.static_icon = this.static_icon;
        r0.is_litup = this.is_litup.booleanValue();
        r0.uid = this.uid.longValue();
        r0.nick = this.nick;
        r0.avatar = this.avatar;
        r0.send = this.send.longValue();
        r0.timestamp = this.timestamp.longValue();
        r0.corner_icon = this.corner_icon;
        r0.my_send = this.my_send.longValue();
        r0.to_litup_tip = this.to_litup_tip.longValue();
        r0.jump_url = this.jump_url;
        r0.amount = this.amount.longValue();
        r0.card_litup_num = this.card_litup_num.longValue();
        r0.corner_icon_time = this.corner_icon_time.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
