package net.ihago.room.api.calculator;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CharmValue extends AndroidMessage<CharmValue, Builder> {
    public static final ProtoAdapter<CharmValue> ADAPTER = null;
    public static final Parcelable.Creator<CharmValue> CREATOR = null;
    public static final Long DEFAULT_CHARM_VALUE = null;
    public static final Integer DEFAULT_EFFECT_ID = null;
    public static final Integer DEFAULT_HAT_EFFECT_ID = null;
    public static final Integer DEFAULT_HAT_NEW_LEVEL = null;
    public static final Integer DEFAULT_HAT_OLD_LEVEL = null;
    public static final Integer DEFAULT_NEW_LEVEL = null;
    public static final Integer DEFAULT_OLD_LEVEL = null;
    public static final Long DEFAULT_RAISE_VALUE = null;
    public static final Long DEFAULT_SEAT = null;
    public static final Integer DEFAULT_SEX = null;
    public static final Boolean DEFAULT_SHOW_UPGRADE = null;
    public static final Long DEFAULT_UID = null;
    public static final Long DEFAULT_UPGRADE_TIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long charm_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer effect_id;

    @WireField(adapter = "net.ihago.room.api.calculator.DataExt#ADAPTER", tag = 20)
    public final DataExt ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer hat_effect_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer hat_new_level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer hat_old_level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer new_level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer old_level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long raise_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long seat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 13)
    public final Integer sex;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 9)
    public final Boolean show_upgrade;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long upgrade_time;

    public static final class Builder extends Message.Builder<CharmValue, Builder> {
        public long charm_value;
        public int effect_id;
        public DataExt ext;
        public int hat_effect_id;
        public int hat_new_level;
        public int hat_old_level;
        public int new_level;
        public int old_level;
        public long raise_value;
        public long seat;
        public int sex;
        public boolean show_upgrade;
        public long uid;
        public long upgrade_time;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CharmValue build() {
            return new CharmValue(Long.valueOf(this.uid), Long.valueOf(this.charm_value), Long.valueOf(this.seat), Long.valueOf(this.raise_value), Integer.valueOf(this.old_level), Integer.valueOf(this.new_level), Integer.valueOf(this.effect_id), Long.valueOf(this.upgrade_time), Boolean.valueOf(this.show_upgrade), Integer.valueOf(this.hat_old_level), Integer.valueOf(this.hat_new_level), Integer.valueOf(this.hat_effect_id), Integer.valueOf(this.sex), this.ext, super.buildUnknownFields());
        }

        public Builder charm_value(Long r3) {
            this.charm_value = r3.longValue();
            return this;
        }

        public Builder effect_id(Integer r1) {
            this.effect_id = r1.intValue();
            return this;
        }

        public Builder ext(DataExt r1) {
            this.ext = r1;
            return this;
        }

        public Builder hat_effect_id(Integer r1) {
            this.hat_effect_id = r1.intValue();
            return this;
        }

        public Builder hat_new_level(Integer r1) {
            this.hat_new_level = r1.intValue();
            return this;
        }

        public Builder hat_old_level(Integer r1) {
            this.hat_old_level = r1.intValue();
            return this;
        }

        public Builder new_level(Integer r1) {
            this.new_level = r1.intValue();
            return this;
        }

        public Builder old_level(Integer r1) {
            this.old_level = r1.intValue();
            return this;
        }

        public Builder raise_value(Long r3) {
            this.raise_value = r3.longValue();
            return this;
        }

        public Builder seat(Long r3) {
            this.seat = r3.longValue();
            return this;
        }

        public Builder sex(Integer r1) {
            this.sex = r1.intValue();
            return this;
        }

        public Builder show_upgrade(Boolean r1) {
            this.show_upgrade = r1.booleanValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }

        public Builder upgrade_time(Long r3) {
            this.upgrade_time = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CharmValue> r0 = ProtoAdapter.newMessageAdapter(CharmValue.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_CHARM_VALUE = 0L;
        DEFAULT_SEAT = 0L;
        DEFAULT_RAISE_VALUE = 0L;
        DEFAULT_OLD_LEVEL = 0;
        DEFAULT_NEW_LEVEL = 0;
        DEFAULT_EFFECT_ID = 0;
        DEFAULT_UPGRADE_TIME = 0L;
        DEFAULT_SHOW_UPGRADE = Boolean.FALSE;
        DEFAULT_HAT_OLD_LEVEL = 0;
        DEFAULT_HAT_NEW_LEVEL = 0;
        DEFAULT_HAT_EFFECT_ID = 0;
        DEFAULT_SEX = 0;
    }

    public CharmValue(Long r17, Long r18, Long r19, Long r20, Integer r21, Integer r22, Integer r23, Long r24, Boolean r25, Integer r26, Integer r27, Integer r28, Integer r29, DataExt r30) {
        this(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, ByteString.EMPTY);
    }

    public CharmValue(Long r4, Long r5, Long r6, Long r7, Integer r8, Integer r9, Integer r10, Long r11, Boolean r12, Integer r13, Integer r14, Integer r15, Integer r16, DataExt r17, ByteString r18) {
        super(ADAPTER, r18);
        this.uid = r4;
        this.charm_value = r5;
        this.seat = r6;
        this.raise_value = r7;
        this.old_level = r8;
        this.new_level = r9;
        this.effect_id = r10;
        this.upgrade_time = r11;
        this.show_upgrade = r12;
        this.hat_old_level = r13;
        this.hat_new_level = r14;
        this.hat_effect_id = r15;
        this.sex = r16;
        this.ext = r17;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CharmValue) == true) goto L8;
        return false;
    L8:
        CharmValue r6 = (CharmValue) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L39:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L39;
        if (Internal.equals(this.charm_value, r6.charm_value) == false) goto L39;
        if (Internal.equals(this.seat, r6.seat) == false) goto L39;
        if (Internal.equals(this.raise_value, r6.raise_value) == false) goto L39;
        if (Internal.equals(this.old_level, r6.old_level) == false) goto L39;
        if (Internal.equals(this.new_level, r6.new_level) == false) goto L39;
        if (Internal.equals(this.effect_id, r6.effect_id) == false) goto L39;
        if (Internal.equals(this.upgrade_time, r6.upgrade_time) == false) goto L39;
        if (Internal.equals(this.show_upgrade, r6.show_upgrade) == false) goto L39;
        if (Internal.equals(this.hat_old_level, r6.hat_old_level) == false) goto L39;
        if (Internal.equals(this.hat_new_level, r6.hat_new_level) == false) goto L39;
        if (Internal.equals(this.hat_effect_id, r6.hat_effect_id) == false) goto L39;
        if (Internal.equals(this.sex, r6.sex) == false) goto L39;
        if (Internal.equals(this.ext, r6.ext) == false) goto L39;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L61;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.charm_value;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.seat;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.raise_value;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.old_level;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.new_level;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.effect_id;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.upgrade_time;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Boolean r27 = this.show_upgrade;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Integer r30 = this.hat_old_level;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Integer r33 = this.hat_new_level;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Integer r36 = this.hat_effect_id;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Integer r39 = this.sex;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        DataExt r42 = this.ext;
        if (r42 == null) goto L59;
        r3 = r42.hashCode();
    L59:
        int r43 = r41 + r3;
        this.hashCode = r43;
        return r43;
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
    L61:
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
        r0.charm_value = this.charm_value.longValue();
        r0.seat = this.seat.longValue();
        r0.raise_value = this.raise_value.longValue();
        r0.old_level = this.old_level.intValue();
        r0.new_level = this.new_level.intValue();
        r0.effect_id = this.effect_id.intValue();
        r0.upgrade_time = this.upgrade_time.longValue();
        r0.show_upgrade = this.show_upgrade.booleanValue();
        r0.hat_old_level = this.hat_old_level.intValue();
        r0.hat_new_level = this.hat_new_level.intValue();
        r0.hat_effect_id = this.hat_effect_id.intValue();
        r0.sex = this.sex.intValue();
        r0.ext = this.ext;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
