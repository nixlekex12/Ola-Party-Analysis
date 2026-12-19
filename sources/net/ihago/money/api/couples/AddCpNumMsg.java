package net.ihago.money.api.couples;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AddCpNumMsg extends AndroidMessage<AddCpNumMsg, Builder> {
    public static final ProtoAdapter<AddCpNumMsg> ADAPTER = null;
    public static final Parcelable.Creator<AddCpNumMsg> CREATOR = null;
    public static final Long DEFAULT_ACCOMPANY_AGAIN_INTERVAL = null;
    public static final Long DEFAULT_ACCOMPANY_INTERVAL = null;
    public static final Long DEFAULT_ADD_CP_NUM = null;
    public static final Long DEFAULT_CP_LEVEL = null;
    public static final Long DEFAULT_CP_NUM = null;
    public static final Long DEFAULT_CP_UID = null;
    public static final Boolean DEFAULT_IS_TODAY_LIMIT = null;
    public static final String DEFAULT_JUMP_URL = "";
    public static final String DEFAULT_LEVEL_BG = "";
    public static final Long DEFAULT_LEVEL_END = null;
    public static final String DEFAULT_LEVEL_NAME = "";
    public static final Long DEFAULT_LEVEL_START = null;
    public static final String DEFAULT_NEW_LEVEL_BG = "";
    public static final Long DEFAULT_NEXT_ADD_CP_NUM = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long accompany_again_interval;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long accompany_interval;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long add_cp_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long cp_level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long cp_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long cp_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean is_today_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String level_bg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long level_end;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String level_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long level_start;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String new_level_bg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long next_add_cp_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<AddCpNumMsg, Builder> {
        public long accompany_again_interval;
        public long accompany_interval;
        public long add_cp_num;
        public long cp_level;
        public long cp_num;
        public long cp_uid;
        public boolean is_today_limit;
        public String jump_url;
        public String level_bg;
        public long level_end;
        public String level_name;
        public long level_start;
        public String new_level_bg;
        public long next_add_cp_num;
        public long uid;

        public Builder() {
        }

        public Builder accompany_again_interval(Long r3) {
            this.accompany_again_interval = r3.longValue();
            return this;
        }

        public Builder accompany_interval(Long r3) {
            this.accompany_interval = r3.longValue();
            return this;
        }

        public Builder add_cp_num(Long r3) {
            this.add_cp_num = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AddCpNumMsg build() {
            return new AddCpNumMsg(Long.valueOf(this.uid), Long.valueOf(this.cp_uid), Long.valueOf(this.cp_num), Long.valueOf(this.add_cp_num), Long.valueOf(this.cp_level), Long.valueOf(this.level_start), Long.valueOf(this.level_end), Long.valueOf(this.accompany_interval), Long.valueOf(this.accompany_again_interval), Long.valueOf(this.next_add_cp_num), Boolean.valueOf(this.is_today_limit), this.level_name, this.level_bg, this.jump_url, this.new_level_bg, super.buildUnknownFields());
        }

        public Builder cp_level(Long r3) {
            this.cp_level = r3.longValue();
            return this;
        }

        public Builder cp_num(Long r3) {
            this.cp_num = r3.longValue();
            return this;
        }

        public Builder cp_uid(Long r3) {
            this.cp_uid = r3.longValue();
            return this;
        }

        public Builder is_today_limit(Boolean r1) {
            this.is_today_limit = r1.booleanValue();
            return this;
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder level_bg(String r1) {
            this.level_bg = r1;
            return this;
        }

        public Builder level_end(Long r3) {
            this.level_end = r3.longValue();
            return this;
        }

        public Builder level_name(String r1) {
            this.level_name = r1;
            return this;
        }

        public Builder level_start(Long r3) {
            this.level_start = r3.longValue();
            return this;
        }

        public Builder new_level_bg(String r1) {
            this.new_level_bg = r1;
            return this;
        }

        public Builder next_add_cp_num(Long r3) {
            this.next_add_cp_num = r3.longValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<AddCpNumMsg> r0 = ProtoAdapter.newMessageAdapter(AddCpNumMsg.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_CP_UID = 0L;
        DEFAULT_CP_NUM = 0L;
        DEFAULT_ADD_CP_NUM = 0L;
        DEFAULT_CP_LEVEL = 0L;
        DEFAULT_LEVEL_START = 0L;
        DEFAULT_LEVEL_END = 0L;
        DEFAULT_ACCOMPANY_INTERVAL = 0L;
        DEFAULT_ACCOMPANY_AGAIN_INTERVAL = 0L;
        DEFAULT_NEXT_ADD_CP_NUM = 0L;
        DEFAULT_IS_TODAY_LIMIT = Boolean.FALSE;
    }

    public AddCpNumMsg(Long r18, Long r19, Long r20, Long r21, Long r22, Long r23, Long r24, Long r25, Long r26, Long r27, Boolean r28, String r29, String r30, String r31, String r32) {
        this(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, ByteString.EMPTY);
    }

    public AddCpNumMsg(Long r4, Long r5, Long r6, Long r7, Long r8, Long r9, Long r10, Long r11, Long r12, Long r13, Boolean r14, String r15, String r16, String r17, String r18, ByteString r19) {
        super(ADAPTER, r19);
        this.uid = r4;
        this.cp_uid = r5;
        this.cp_num = r6;
        this.add_cp_num = r7;
        this.cp_level = r8;
        this.level_start = r9;
        this.level_end = r10;
        this.accompany_interval = r11;
        this.accompany_again_interval = r12;
        this.next_add_cp_num = r13;
        this.is_today_limit = r14;
        this.level_name = r15;
        this.level_bg = r16;
        this.jump_url = r17;
        this.new_level_bg = r18;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AddCpNumMsg) == true) goto L8;
        return false;
    L8:
        AddCpNumMsg r6 = (AddCpNumMsg) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L41:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L41;
        if (Internal.equals(this.cp_uid, r6.cp_uid) == false) goto L41;
        if (Internal.equals(this.cp_num, r6.cp_num) == false) goto L41;
        if (Internal.equals(this.add_cp_num, r6.add_cp_num) == false) goto L41;
        if (Internal.equals(this.cp_level, r6.cp_level) == false) goto L41;
        if (Internal.equals(this.level_start, r6.level_start) == false) goto L41;
        if (Internal.equals(this.level_end, r6.level_end) == false) goto L41;
        if (Internal.equals(this.accompany_interval, r6.accompany_interval) == false) goto L41;
        if (Internal.equals(this.accompany_again_interval, r6.accompany_again_interval) == false) goto L41;
        if (Internal.equals(this.next_add_cp_num, r6.next_add_cp_num) == false) goto L41;
        if (Internal.equals(this.is_today_limit, r6.is_today_limit) == false) goto L41;
        if (Internal.equals(this.level_name, r6.level_name) == false) goto L41;
        if (Internal.equals(this.level_bg, r6.level_bg) == false) goto L41;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L41;
        if (Internal.equals(this.new_level_bg, r6.new_level_bg) == false) goto L41;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L65;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.cp_uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.cp_num;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.add_cp_num;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.cp_level;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.level_start;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.level_end;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.accompany_interval;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.accompany_again_interval;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.next_add_cp_num;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Boolean r33 = this.is_today_limit;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.level_name;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        String r39 = this.level_bg;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        String r42 = this.jump_url;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        String r45 = this.new_level_bg;
        if (r45 == null) goto L63;
        r3 = r45.hashCode();
    L63:
        int r46 = r44 + r3;
        this.hashCode = r46;
        return r46;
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
    L65:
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
        r0.cp_uid = this.cp_uid.longValue();
        r0.cp_num = this.cp_num.longValue();
        r0.add_cp_num = this.add_cp_num.longValue();
        r0.cp_level = this.cp_level.longValue();
        r0.level_start = this.level_start.longValue();
        r0.level_end = this.level_end.longValue();
        r0.accompany_interval = this.accompany_interval.longValue();
        r0.accompany_again_interval = this.accompany_again_interval.longValue();
        r0.next_add_cp_num = this.next_add_cp_num.longValue();
        r0.is_today_limit = this.is_today_limit.booleanValue();
        r0.level_name = this.level_name;
        r0.level_bg = this.level_bg;
        r0.jump_url = this.jump_url;
        r0.new_level_bg = this.new_level_bg;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
