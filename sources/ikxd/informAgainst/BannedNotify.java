package ikxd.informAgainst;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class BannedNotify extends AndroidMessage<BannedNotify, Builder> {
    public static final ProtoAdapter<BannedNotify> ADAPTER = null;
    public static final Parcelable.Creator<BannedNotify> CREATOR = null;
    public static final String DEFAULT_AGAINST_DESC = "";
    public static final String DEFAULT_AGAINST_SOURCE = "";
    public static final Integer DEFAULT_DAYS = null;
    public static final String DEFAULT_DETAIL_URL = "";
    public static final String DEFAULT_MSG = "";
    public static final String DEFAULT_NEW_TOKEN = "";
    public static final Integer DEFAULT_REASON = null;
    public static final String DEFAULT_REASON_MSG = "";
    public static final Long DEFAULT_REMAIN_SECOND = null;
    public static final Long DEFAULT_UNSEAL_TIME = null;
    public static final Boolean DEFAULT_VIP = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String against_desc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String against_source;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer days;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String detail_url;

    @WireField(adapter = "ikxd.informAgainst.FastUnseal#ADAPTER", tag = 16)
    public final FastUnseal fast_unseal;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 17)
    public final String new_token;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer reason;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String reason_msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long remain_second;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long unseal_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 13)
    public final Boolean vip;

    public static final class Builder extends Message.Builder<BannedNotify, Builder> {
        public String against_desc;
        public String against_source;
        public int days;
        public String detail_url;
        public FastUnseal fast_unseal;
        public String msg;
        public String new_token;
        public int reason;
        public String reason_msg;
        public long remain_second;
        public long unseal_time;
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

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BannedNotify build() {
            return new BannedNotify(Integer.valueOf(this.reason), Long.valueOf(this.unseal_time), this.msg, this.reason_msg, Integer.valueOf(this.days), Long.valueOf(this.remain_second), this.against_source, this.against_desc, Boolean.valueOf(this.vip), this.detail_url, this.fast_unseal, this.new_token, super.buildUnknownFields());
        }

        public Builder days(Integer r1) {
            this.days = r1.intValue();
            return this;
        }

        public Builder detail_url(String r1) {
            this.detail_url = r1;
            return this;
        }

        public Builder fast_unseal(FastUnseal r1) {
            this.fast_unseal = r1;
            return this;
        }

        public Builder msg(String r1) {
            this.msg = r1;
            return this;
        }

        public Builder new_token(String r1) {
            this.new_token = r1;
            return this;
        }

        public Builder reason(Integer r1) {
            this.reason = r1.intValue();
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

        public Builder unseal_time(Long r3) {
            this.unseal_time = r3.longValue();
            return this;
        }

        public Builder vip(Boolean r1) {
            this.vip = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<BannedNotify> r0 = ProtoAdapter.newMessageAdapter(BannedNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_REASON = 0;
        DEFAULT_UNSEAL_TIME = 0L;
        DEFAULT_DAYS = 0;
        DEFAULT_REMAIN_SECOND = 0L;
        DEFAULT_VIP = Boolean.FALSE;
    }

    public BannedNotify(Integer r15, Long r16, String r17, String r18, Integer r19, Long r20, String r21, String r22, Boolean r23, String r24, FastUnseal r25, String r26) {
        this(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, ByteString.EMPTY);
    }

    public BannedNotify(Integer r2, Long r3, String r4, String r5, Integer r6, Long r7, String r8, String r9, Boolean r10, String r11, FastUnseal r12, String r13, ByteString r14) {
        super(ADAPTER, r14);
        this.reason = r2;
        this.unseal_time = r3;
        this.msg = r4;
        this.reason_msg = r5;
        this.days = r6;
        this.remain_second = r7;
        this.against_source = r8;
        this.against_desc = r9;
        this.vip = r10;
        this.detail_url = r11;
        this.fast_unseal = r12;
        this.new_token = r13;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BannedNotify) == true) goto L8;
        return false;
    L8:
        BannedNotify r6 = (BannedNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L35:
        return false;
    L11:
        if (Internal.equals(this.reason, r6.reason) == false) goto L35;
        if (Internal.equals(this.unseal_time, r6.unseal_time) == false) goto L35;
        if (Internal.equals(this.msg, r6.msg) == false) goto L35;
        if (Internal.equals(this.reason_msg, r6.reason_msg) == false) goto L35;
        if (Internal.equals(this.days, r6.days) == false) goto L35;
        if (Internal.equals(this.remain_second, r6.remain_second) == false) goto L35;
        if (Internal.equals(this.against_source, r6.against_source) == false) goto L35;
        if (Internal.equals(this.against_desc, r6.against_desc) == false) goto L35;
        if (Internal.equals(this.vip, r6.vip) == false) goto L35;
        if (Internal.equals(this.detail_url, r6.detail_url) == false) goto L35;
        if (Internal.equals(this.fast_unseal, r6.fast_unseal) == false) goto L35;
        if (Internal.equals(this.new_token, r6.new_token) == false) goto L35;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L53;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.reason;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.unseal_time;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.msg;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.reason_msg;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.days;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.remain_second;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.against_source;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.against_desc;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Boolean r27 = this.vip;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.detail_url;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        FastUnseal r33 = this.fast_unseal;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.new_token;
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
        r0.reason = this.reason.intValue();
        r0.unseal_time = this.unseal_time.longValue();
        r0.msg = this.msg;
        r0.reason_msg = this.reason_msg;
        r0.days = this.days.intValue();
        r0.remain_second = this.remain_second.longValue();
        r0.against_source = this.against_source;
        r0.against_desc = this.against_desc;
        r0.vip = this.vip.booleanValue();
        r0.detail_url = this.detail_url;
        r0.fast_unseal = this.fast_unseal;
        r0.new_token = this.new_token;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
