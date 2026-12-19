package net.ihago.money.api.noble;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class UserNobleInfo extends AndroidMessage<UserNobleInfo, Builder> {
    public static final ProtoAdapter<UserNobleInfo> ADAPTER = null;
    public static final Parcelable.Creator<UserNobleInfo> CREATOR = null;
    public static final Long DEFAULT_BEGIN_TIME = null;
    public static final String DEFAULT_BG_ICON = "";
    public static final Long DEFAULT_END_TIME = null;
    public static final String DEFAULT_NOBLE_ICON = "";
    public static final String DEFAULT_NOBLE_NAME = "";
    public static final NobleStatus DEFAULT_NOBLE_STATUS = null;
    public static final NobleType DEFAULT_NOBLE_TYPE = null;
    public static final String DEFAULT_NOTICE = "";
    public static final Long DEFAULT_REBATE_DIAMOND_ALREADY = null;
    public static final Long DEFAULT_REBATE_DIAMOND_SURPLUS = null;
    public static final Long DEFAULT_REMAIN_SECONDS = null;
    public static final Long DEFAULT_UID = null;
    public static final Long DEFAULT_VIP_LEVEL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _noble_status_value;
    private int _noble_type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long begin_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String bg_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long end_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String noble_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String noble_name;

    @WireField(adapter = "net.ihago.money.api.noble.NobleStatus#ADAPTER", tag = 11)
    public final NobleStatus noble_status;

    @WireField(adapter = "net.ihago.money.api.noble.NobleType#ADAPTER", tag = 2)
    public final NobleType noble_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String notice;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 20)
    public final Long rebate_diamond_already;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 21)
    public final Long rebate_diamond_surplus;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 14)
    public final Long remain_seconds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 15)
    public final Long vip_level;

    public static final class Builder extends Message.Builder<UserNobleInfo, Builder> {
        private int _noble_status_value;
        private int _noble_type_value;
        public long begin_time;
        public String bg_icon;
        public long end_time;
        public String noble_icon;
        public String noble_name;
        public NobleStatus noble_status;
        public NobleType noble_type;
        public String notice;
        public long rebate_diamond_already;
        public long rebate_diamond_surplus;
        public long remain_seconds;
        public long uid;
        public long vip_level;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._noble_type_value = r1;
            return r1;
        }

        static /* synthetic */ int access$102(Builder r0, int r1) {
            r0._noble_status_value = r1;
            return r1;
        }

        public Builder begin_time(Long r3) {
            this.begin_time = r3.longValue();
            return this;
        }

        public Builder bg_icon(String r1) {
            this.bg_icon = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UserNobleInfo build() {
            return new UserNobleInfo(Long.valueOf(this.uid), this.noble_type, this._noble_type_value, this.noble_icon, this.noble_name, this.notice, this.bg_icon, this.noble_status, this._noble_status_value, Long.valueOf(this.begin_time), Long.valueOf(this.end_time), Long.valueOf(this.remain_seconds), Long.valueOf(this.vip_level), Long.valueOf(this.rebate_diamond_already), Long.valueOf(this.rebate_diamond_surplus), super.buildUnknownFields());
        }

        public Builder end_time(Long r3) {
            this.end_time = r3.longValue();
            return this;
        }

        public Builder noble_icon(String r1) {
            this.noble_icon = r1;
            return this;
        }

        public Builder noble_name(String r1) {
            this.noble_name = r1;
            return this;
        }

        public Builder noble_status(NobleStatus r2) {
            this.noble_status = r2;
            if (r2 == NobleStatus.UNRECOGNIZED) goto L5;
            this._noble_status_value = r2.getValue();
        L5:
            return this;
        }

        public Builder noble_type(NobleType r2) {
            this.noble_type = r2;
            if (r2 == NobleType.UNRECOGNIZED) goto L5;
            this._noble_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder notice(String r1) {
            this.notice = r1;
            return this;
        }

        public Builder rebate_diamond_already(Long r3) {
            this.rebate_diamond_already = r3.longValue();
            return this;
        }

        public Builder rebate_diamond_surplus(Long r3) {
            this.rebate_diamond_surplus = r3.longValue();
            return this;
        }

        public Builder remain_seconds(Long r3) {
            this.remain_seconds = r3.longValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }

        public Builder vip_level(Long r3) {
            this.vip_level = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<UserNobleInfo> r0 = ProtoAdapter.newMessageAdapter(UserNobleInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_NOBLE_TYPE = NobleType.NobleTypeNone;
        DEFAULT_NOBLE_STATUS = NobleStatus.NobleStatusNone;
        DEFAULT_BEGIN_TIME = 0L;
        DEFAULT_END_TIME = 0L;
        DEFAULT_REMAIN_SECONDS = 0L;
        DEFAULT_VIP_LEVEL = 0L;
        DEFAULT_REBATE_DIAMOND_ALREADY = 0L;
        DEFAULT_REBATE_DIAMOND_SURPLUS = 0L;
    }

    public UserNobleInfo(Long r18, NobleType r19, int r20, String r21, String r22, String r23, String r24, NobleStatus r25, int r26, Long r27, Long r28, Long r29, Long r30, Long r31, Long r32) {
        this(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, ByteString.EMPTY);
    }

    public UserNobleInfo(Long r4, NobleType r5, int r6, String r7, String r8, String r9, String r10, NobleStatus r11, int r12, Long r13, Long r14, Long r15, Long r16, Long r17, Long r18, ByteString r19) {
        super(ADAPTER, r19);
        this._noble_type_value = DEFAULT_NOBLE_TYPE.getValue();
        DEFAULT_NOBLE_STATUS.getValue();
        this.uid = r4;
        this.noble_type = r5;
        this._noble_type_value = r6;
        this.noble_icon = r7;
        this.noble_name = r8;
        this.notice = r9;
        this.bg_icon = r10;
        this.noble_status = r11;
        this._noble_status_value = r12;
        this.begin_time = r13;
        this.end_time = r14;
        this.remain_seconds = r15;
        this.vip_level = r16;
        this.rebate_diamond_already = r17;
        this.rebate_diamond_surplus = r18;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UserNobleInfo) == true) goto L8;
        return false;
    L8:
        UserNobleInfo r6 = (UserNobleInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L41:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L41;
        if (Internal.equals(this.noble_type, r6.noble_type) == false) goto L41;
        if (Internal.equals(Integer.valueOf(this._noble_type_value), Integer.valueOf(r6._noble_type_value)) == false) goto L41;
        if (Internal.equals(this.noble_icon, r6.noble_icon) == false) goto L41;
        if (Internal.equals(this.noble_name, r6.noble_name) == false) goto L41;
        if (Internal.equals(this.notice, r6.notice) == false) goto L41;
        if (Internal.equals(this.bg_icon, r6.bg_icon) == false) goto L41;
        if (Internal.equals(this.noble_status, r6.noble_status) == false) goto L41;
        if (Internal.equals(Integer.valueOf(this._noble_status_value), Integer.valueOf(r6._noble_status_value)) == false) goto L41;
        if (Internal.equals(this.begin_time, r6.begin_time) == false) goto L41;
        if (Internal.equals(this.end_time, r6.end_time) == false) goto L41;
        if (Internal.equals(this.remain_seconds, r6.remain_seconds) == false) goto L41;
        if (Internal.equals(this.vip_level, r6.vip_level) == false) goto L41;
        if (Internal.equals(this.rebate_diamond_already, r6.rebate_diamond_already) == false) goto L41;
        if (Internal.equals(this.rebate_diamond_surplus, r6.rebate_diamond_surplus) == false) goto L41;
        return true;
    }

    public final int getNoble_statusValue() {
        return this._noble_status_value;
    }

    public final int getNoble_typeValue() {
        return this._noble_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L57;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        NobleType r6 = this.noble_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._noble_type_value) * 37;
        String r9 = this.noble_icon;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.noble_name;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.notice;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.bg_icon;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        NobleStatus r21 = this.noble_status;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (((r20 + r22) * 37) + this._noble_status_value) * 37;
        Long r24 = this.begin_time;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.end_time;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.remain_seconds;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Long r33 = this.vip_level;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Long r36 = this.rebate_diamond_already;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Long r39 = this.rebate_diamond_surplus;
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
        r0.uid = this.uid.longValue();
        r0.noble_type = this.noble_type;
        Builder.access$002(r0, this._noble_type_value);
        r0.noble_icon = this.noble_icon;
        r0.noble_name = this.noble_name;
        r0.notice = this.notice;
        r0.bg_icon = this.bg_icon;
        r0.noble_status = this.noble_status;
        Builder.access$102(r0, this._noble_status_value);
        r0.begin_time = this.begin_time.longValue();
        r0.end_time = this.end_time.longValue();
        r0.remain_seconds = this.remain_seconds.longValue();
        r0.vip_level = this.vip_level.longValue();
        r0.rebate_diamond_already = this.rebate_diamond_already.longValue();
        r0.rebate_diamond_surplus = this.rebate_diamond_surplus.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
