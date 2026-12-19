package net.ihago.channel.srv.themeroom;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class UpgradeData extends AndroidMessage<UpgradeData, Builder> {
    public static final ProtoAdapter<UpgradeData> ADAPTER = null;
    public static final Parcelable.Creator<UpgradeData> CREATOR = null;
    public static final Integer DEFAULT_CUR_LV = null;
    public static final Long DEFAULT_CUR_VAL = null;
    public static final Long DEFAULT_LEFT_TIME = null;
    public static final Long DEFAULT_OWNER = null;
    public static final Long DEFAULT_TARGET_VAL = null;
    public static final Integer DEFAULT_THEME_ID = null;
    public static final Integer DEFAULT_THEME_TYPE = null;
    public static final Integer DEFAULT_UPGRADE_LEVEL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer cur_lv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long cur_val;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long left_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long owner;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long target_val;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer theme_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer theme_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer upgrade_level;

    public static final class Builder extends Message.Builder<UpgradeData, Builder> {
        public int cur_lv;
        public long cur_val;
        public long left_time;
        public long owner;
        public long target_val;
        public int theme_id;
        public int theme_type;
        public int upgrade_level;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UpgradeData build() {
            return new UpgradeData(Integer.valueOf(this.theme_id), Integer.valueOf(this.upgrade_level), Long.valueOf(this.cur_val), Long.valueOf(this.target_val), Long.valueOf(this.left_time), Integer.valueOf(this.cur_lv), Long.valueOf(this.owner), Integer.valueOf(this.theme_type), super.buildUnknownFields());
        }

        public Builder cur_lv(Integer r1) {
            this.cur_lv = r1.intValue();
            return this;
        }

        public Builder cur_val(Long r3) {
            this.cur_val = r3.longValue();
            return this;
        }

        public Builder left_time(Long r3) {
            this.left_time = r3.longValue();
            return this;
        }

        public Builder owner(Long r3) {
            this.owner = r3.longValue();
            return this;
        }

        public Builder target_val(Long r3) {
            this.target_val = r3.longValue();
            return this;
        }

        public Builder theme_id(Integer r1) {
            this.theme_id = r1.intValue();
            return this;
        }

        public Builder theme_type(Integer r1) {
            this.theme_type = r1.intValue();
            return this;
        }

        public Builder upgrade_level(Integer r1) {
            this.upgrade_level = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<UpgradeData> r0 = ProtoAdapter.newMessageAdapter(UpgradeData.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_THEME_ID = 0;
        DEFAULT_UPGRADE_LEVEL = 0;
        DEFAULT_CUR_VAL = 0L;
        DEFAULT_TARGET_VAL = 0L;
        DEFAULT_LEFT_TIME = 0L;
        DEFAULT_CUR_LV = 0;
        DEFAULT_OWNER = 0L;
        DEFAULT_THEME_TYPE = 0;
    }

    public UpgradeData(Integer r11, Integer r12, Long r13, Long r14, Long r15, Integer r16, Long r17, Integer r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public UpgradeData(Integer r2, Integer r3, Long r4, Long r5, Long r6, Integer r7, Long r8, Integer r9, ByteString r10) {
        super(ADAPTER, r10);
        this.theme_id = r2;
        this.upgrade_level = r3;
        this.cur_val = r4;
        this.target_val = r5;
        this.left_time = r6;
        this.cur_lv = r7;
        this.owner = r8;
        this.theme_type = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UpgradeData) == true) goto L8;
        return false;
    L8:
        UpgradeData r6 = (UpgradeData) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.theme_id, r6.theme_id) == false) goto L27;
        if (Internal.equals(this.upgrade_level, r6.upgrade_level) == false) goto L27;
        if (Internal.equals(this.cur_val, r6.cur_val) == false) goto L27;
        if (Internal.equals(this.target_val, r6.target_val) == false) goto L27;
        if (Internal.equals(this.left_time, r6.left_time) == false) goto L27;
        if (Internal.equals(this.cur_lv, r6.cur_lv) == false) goto L27;
        if (Internal.equals(this.owner, r6.owner) == false) goto L27;
        if (Internal.equals(this.theme_type, r6.theme_type) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.theme_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.upgrade_level;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.cur_val;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.target_val;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.left_time;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.cur_lv;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.owner;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.theme_type;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = r23 + r3;
        this.hashCode = r25;
        return r25;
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
    L37:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.theme_id = this.theme_id.intValue();
        r0.upgrade_level = this.upgrade_level.intValue();
        r0.cur_val = this.cur_val.longValue();
        r0.target_val = this.target_val.longValue();
        r0.left_time = this.left_time.longValue();
        r0.cur_lv = this.cur_lv.intValue();
        r0.owner = this.owner.longValue();
        r0.theme_type = this.theme_type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
