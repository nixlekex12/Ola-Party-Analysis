package net.ihago.inform.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BanInfo extends AndroidMessage<BanInfo, Builder> {
    public static final ProtoAdapter<BanInfo> ADAPTER = null;
    public static final Parcelable.Creator<BanInfo> CREATOR = null;
    public static final String DEFAULT_AGAINST_DESC = "";
    public static final String DEFAULT_AGAINST_SOURCE = "";
    public static final Boolean DEFAULT_BANNED = null;
    public static final Long DEFAULT_BAN_REASON = null;
    public static final Integer DEFAULT_DAYS = null;
    public static final String DEFAULT_DETAIL_URL = "";
    public static final String DEFAULT_DEVICE = "";
    public static final Long DEFAULT_ILL_SCORE = null;
    public static final String DEFAULT_MSG = "";
    public static final String DEFAULT_REASON_MSG = "";
    public static final Long DEFAULT_REMAIN_SECOND = null;
    public static final Long DEFAULT_UID = null;
    public static final Long DEFAULT_UNSEAL_TIME = null;
    public static final Boolean DEFAULT_USE_TOKEN = null;
    public static final Boolean DEFAULT_VIP = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String against_desc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String against_source;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long ban_reason;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean banned;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer days;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String detail_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String device;

    @WireField(adapter = "net.ihago.inform.srv.mgr.FastUnseal#ADAPTER", tag = 16)
    public final FastUnseal fast_unseal;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long ill_score;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String reason_msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long remain_second;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long unseal_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 7)
    public final Boolean use_token;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 14)
    public final Boolean vip;

    public static final class Builder extends Message.Builder<BanInfo, Builder> {
        public String against_desc;
        public String against_source;
        public long ban_reason;
        public boolean banned;
        public int days;
        public String detail_url;
        public String device;
        public FastUnseal fast_unseal;
        public long ill_score;
        public String msg;
        public String reason_msg;
        public long remain_second;
        public long uid;
        public long unseal_time;
        public boolean use_token;
        public boolean vip;

        public Builder() {
        }

        public Builder against_desc(String r1) {
            this.against_desc = r1;
            return this;
        }

        public Builder against_source(String r1) {
            this.against_source = r1;
            return this;
        }

        public Builder ban_reason(Long r3) {
            this.ban_reason = r3.longValue();
            return this;
        }

        public Builder banned(Boolean r1) {
            this.banned = r1.booleanValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BanInfo build() {
            return new BanInfo(this, super.buildUnknownFields());
        }

        public Builder days(Integer r1) {
            this.days = r1.intValue();
            return this;
        }

        public Builder detail_url(String r1) {
            this.detail_url = r1;
            return this;
        }

        public Builder device(String r1) {
            this.device = r1;
            return this;
        }

        public Builder fast_unseal(FastUnseal r1) {
            this.fast_unseal = r1;
            return this;
        }

        public Builder ill_score(Long r3) {
            this.ill_score = r3.longValue();
            return this;
        }

        public Builder msg(String r1) {
            this.msg = r1;
            return this;
        }

        public Builder reason_msg(String r1) {
            this.reason_msg = r1;
            return this;
        }

        public Builder remain_second(Long r3) {
            this.remain_second = r3.longValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }

        public Builder unseal_time(Long r3) {
            this.unseal_time = r3.longValue();
            return this;
        }

        public Builder use_token(Boolean r1) {
            this.use_token = r1.booleanValue();
            return this;
        }

        public Builder vip(Boolean r1) {
            this.vip = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<BanInfo> r0 = ProtoAdapter.newMessageAdapter(BanInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_BANNED = r1;
        DEFAULT_ILL_SCORE = 0L;
        DEFAULT_UNSEAL_TIME = 0L;
        DEFAULT_BAN_REASON = 0L;
        DEFAULT_USE_TOKEN = r1;
        DEFAULT_DAYS = 0;
        DEFAULT_REMAIN_SECOND = 0L;
        DEFAULT_VIP = r1;
    }

    public BanInfo(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.uid = Long.valueOf(r3.uid);
        this.device = r3.device;
        this.banned = Boolean.valueOf(r3.banned);
        this.ill_score = Long.valueOf(r3.ill_score);
        this.unseal_time = Long.valueOf(r3.unseal_time);
        this.ban_reason = Long.valueOf(r3.ban_reason);
        this.use_token = Boolean.valueOf(r3.use_token);
        this.msg = r3.msg;
        this.reason_msg = r3.reason_msg;
        this.days = Integer.valueOf(r3.days);
        this.remain_second = Long.valueOf(r3.remain_second);
        this.against_source = r3.against_source;
        this.against_desc = r3.against_desc;
        this.vip = Boolean.valueOf(r3.vip);
        this.detail_url = r3.detail_url;
        this.fast_unseal = r3.fast_unseal;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BanInfo) == true) goto L8;
        return false;
    L8:
        BanInfo r6 = (BanInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L43:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L43;
        if (Internal.equals(this.device, r6.device) == false) goto L43;
        if (Internal.equals(this.banned, r6.banned) == false) goto L43;
        if (Internal.equals(this.ill_score, r6.ill_score) == false) goto L43;
        if (Internal.equals(this.unseal_time, r6.unseal_time) == false) goto L43;
        if (Internal.equals(this.ban_reason, r6.ban_reason) == false) goto L43;
        if (Internal.equals(this.use_token, r6.use_token) == false) goto L43;
        if (Internal.equals(this.msg, r6.msg) == false) goto L43;
        if (Internal.equals(this.reason_msg, r6.reason_msg) == false) goto L43;
        if (Internal.equals(this.days, r6.days) == false) goto L43;
        if (Internal.equals(this.remain_second, r6.remain_second) == false) goto L43;
        if (Internal.equals(this.against_source, r6.against_source) == false) goto L43;
        if (Internal.equals(this.against_desc, r6.against_desc) == false) goto L43;
        if (Internal.equals(this.vip, r6.vip) == false) goto L43;
        if (Internal.equals(this.detail_url, r6.detail_url) == false) goto L43;
        if (Internal.equals(this.fast_unseal, r6.fast_unseal) == false) goto L43;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L69;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.device;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.banned;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.ill_score;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.unseal_time;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.ban_reason;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Boolean r21 = this.use_token;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.msg;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.reason_msg;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Integer r30 = this.days;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Long r33 = this.remain_second;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.against_source;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        String r39 = this.against_desc;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        Boolean r42 = this.vip;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        String r45 = this.detail_url;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        FastUnseal r48 = this.fast_unseal;
        if (r48 == null) goto L67;
        r3 = r48.hashCode();
    L67:
        int r49 = r47 + r3;
        this.hashCode = r49;
        return r49;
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
    L69:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.uid = this.uid.longValue();
        r0.device = this.device;
        r0.banned = this.banned.booleanValue();
        r0.ill_score = this.ill_score.longValue();
        r0.unseal_time = this.unseal_time.longValue();
        r0.ban_reason = this.ban_reason.longValue();
        r0.use_token = this.use_token.booleanValue();
        r0.msg = this.msg;
        r0.reason_msg = this.reason_msg;
        r0.days = this.days.intValue();
        r0.remain_second = this.remain_second.longValue();
        r0.against_source = this.against_source;
        r0.against_desc = this.against_desc;
        r0.vip = this.vip.booleanValue();
        r0.detail_url = this.detail_url;
        r0.fast_unseal = this.fast_unseal;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
