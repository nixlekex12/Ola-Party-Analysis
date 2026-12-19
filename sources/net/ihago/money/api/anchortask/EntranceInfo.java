package net.ihago.money.api.anchortask;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class EntranceInfo extends AndroidMessage<EntranceInfo, Builder> {
    public static final ProtoAdapter<EntranceInfo> ADAPTER = null;
    public static final Parcelable.Creator<EntranceInfo> CREATOR = null;
    public static final Long DEFAULT_COUNT_DOWN = null;
    public static final Long DEFAULT_GIFT_TYPE = null;
    public static final Boolean DEFAULT_IS_OPEN = null;
    public static final String DEFAULT_JUMP_URL = "";
    public static final String DEFAULT_MSG = "";
    public static final String DEFAULT_PIC_URL = "";
    public static final Float DEFAULT_RATE = null;
    public static final Long DEFAULT_RATE_TYPE = null;
    public static final String DEFAULT_ROOM_ID = "";
    public static final Long DEFAULT_SVGA_REPEAT = null;
    public static final String DEFAULT_SVGA_URL = "";
    public static final Long DEFAULT_SWEEP_REPEAT = null;
    public static final Long DEFAULT_SWEEP_TYPE = null;
    public static final Long DEFAULT_TIP_EXPIRE = null;
    public static final String DEFAULT_TIP_MSG = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long count_down;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long gift_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean is_open;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String pic_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 5)
    public final Float rate;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long rate_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String room_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long svga_repeat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String svga_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 15)
    public final Long sweep_repeat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 14)
    public final Long sweep_type;

    @WireField(adapter = "net.ihago.money.api.anchortask.TemporaryInfo#ADAPTER", tag = 9)
    public final TemporaryInfo temporary_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 16)
    public final Long tip_expire;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String tip_msg;

    public static final class Builder extends Message.Builder<EntranceInfo, Builder> {
        public long count_down;
        public long gift_type;
        public boolean is_open;
        public String jump_url;
        public String msg;
        public String pic_url;
        public float rate;
        public long rate_type;
        public String room_id;
        public long svga_repeat;
        public String svga_url;
        public long sweep_repeat;
        public long sweep_type;
        public TemporaryInfo temporary_info;
        public long tip_expire;
        public String tip_msg;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public EntranceInfo build() {
            return new EntranceInfo(this, super.buildUnknownFields());
        }

        public Builder count_down(Long r3) {
            this.count_down = r3.longValue();
            return this;
        }

        public Builder gift_type(Long r3) {
            this.gift_type = r3.longValue();
            return this;
        }

        public Builder is_open(Boolean r1) {
            this.is_open = r1.booleanValue();
            return this;
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder msg(String r1) {
            this.msg = r1;
            return this;
        }

        public Builder pic_url(String r1) {
            this.pic_url = r1;
            return this;
        }

        public Builder rate(Float r1) {
            this.rate = r1.floatValue();
            return this;
        }

        public Builder rate_type(Long r3) {
            this.rate_type = r3.longValue();
            return this;
        }

        public Builder room_id(String r1) {
            this.room_id = r1;
            return this;
        }

        public Builder svga_repeat(Long r3) {
            this.svga_repeat = r3.longValue();
            return this;
        }

        public Builder svga_url(String r1) {
            this.svga_url = r1;
            return this;
        }

        public Builder sweep_repeat(Long r3) {
            this.sweep_repeat = r3.longValue();
            return this;
        }

        public Builder sweep_type(Long r3) {
            this.sweep_type = r3.longValue();
            return this;
        }

        public Builder temporary_info(TemporaryInfo r1) {
            this.temporary_info = r1;
            return this;
        }

        public Builder tip_expire(Long r3) {
            this.tip_expire = r3.longValue();
            return this;
        }

        public Builder tip_msg(String r1) {
            this.tip_msg = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<EntranceInfo> r0 = ProtoAdapter.newMessageAdapter(EntranceInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RATE = Float.valueOf(0.0f);
        DEFAULT_RATE_TYPE = 0L;
        DEFAULT_GIFT_TYPE = 0L;
        DEFAULT_IS_OPEN = Boolean.FALSE;
        DEFAULT_COUNT_DOWN = 0L;
        DEFAULT_SVGA_REPEAT = 0L;
        DEFAULT_SWEEP_TYPE = 0L;
        DEFAULT_SWEEP_REPEAT = 0L;
        DEFAULT_TIP_EXPIRE = 0L;
    }

    public EntranceInfo(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.room_id = r3.room_id;
        this.jump_url = r3.jump_url;
        this.pic_url = r3.pic_url;
        this.msg = r3.msg;
        this.rate = Float.valueOf(r3.rate);
        this.rate_type = Long.valueOf(r3.rate_type);
        this.gift_type = Long.valueOf(r3.gift_type);
        this.tip_msg = r3.tip_msg;
        this.temporary_info = r3.temporary_info;
        this.is_open = Boolean.valueOf(r3.is_open);
        this.count_down = Long.valueOf(r3.count_down);
        this.svga_url = r3.svga_url;
        this.svga_repeat = Long.valueOf(r3.svga_repeat);
        this.sweep_type = Long.valueOf(r3.sweep_type);
        this.sweep_repeat = Long.valueOf(r3.sweep_repeat);
        this.tip_expire = Long.valueOf(r3.tip_expire);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof EntranceInfo) == true) goto L8;
        return false;
    L8:
        EntranceInfo r6 = (EntranceInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L43:
        return false;
    L11:
        if (Internal.equals(this.room_id, r6.room_id) == false) goto L43;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L43;
        if (Internal.equals(this.pic_url, r6.pic_url) == false) goto L43;
        if (Internal.equals(this.msg, r6.msg) == false) goto L43;
        if (Internal.equals(this.rate, r6.rate) == false) goto L43;
        if (Internal.equals(this.rate_type, r6.rate_type) == false) goto L43;
        if (Internal.equals(this.gift_type, r6.gift_type) == false) goto L43;
        if (Internal.equals(this.tip_msg, r6.tip_msg) == false) goto L43;
        if (Internal.equals(this.temporary_info, r6.temporary_info) == false) goto L43;
        if (Internal.equals(this.is_open, r6.is_open) == false) goto L43;
        if (Internal.equals(this.count_down, r6.count_down) == false) goto L43;
        if (Internal.equals(this.svga_url, r6.svga_url) == false) goto L43;
        if (Internal.equals(this.svga_repeat, r6.svga_repeat) == false) goto L43;
        if (Internal.equals(this.sweep_type, r6.sweep_type) == false) goto L43;
        if (Internal.equals(this.sweep_repeat, r6.sweep_repeat) == false) goto L43;
        if (Internal.equals(this.tip_expire, r6.tip_expire) == false) goto L43;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L69;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.room_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.jump_url;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.pic_url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.msg;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Float r15 = this.rate;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.rate_type;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.gift_type;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.tip_msg;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        TemporaryInfo r27 = this.temporary_info;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Boolean r30 = this.is_open;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Long r33 = this.count_down;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.svga_url;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Long r39 = this.svga_repeat;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        Long r42 = this.sweep_type;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        Long r45 = this.sweep_repeat;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        Long r48 = this.tip_expire;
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
        r0.room_id = this.room_id;
        r0.jump_url = this.jump_url;
        r0.pic_url = this.pic_url;
        r0.msg = this.msg;
        r0.rate = this.rate.floatValue();
        r0.rate_type = this.rate_type.longValue();
        r0.gift_type = this.gift_type.longValue();
        r0.tip_msg = this.tip_msg;
        r0.temporary_info = this.temporary_info;
        r0.is_open = this.is_open.booleanValue();
        r0.count_down = this.count_down.longValue();
        r0.svga_url = this.svga_url;
        r0.svga_repeat = this.svga_repeat.longValue();
        r0.sweep_type = this.sweep_type.longValue();
        r0.sweep_repeat = this.sweep_repeat.longValue();
        r0.tip_expire = this.tip_expire.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
