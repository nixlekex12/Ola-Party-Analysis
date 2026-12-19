package net.ihago.money.api.theme3d;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RoomLvChangeNotify extends AndroidMessage<RoomLvChangeNotify, Builder> {
    public static final ProtoAdapter<RoomLvChangeNotify> ADAPTER = null;
    public static final Parcelable.Creator<RoomLvChangeNotify> CREATOR = null;
    public static final Integer DEFAULT_AFTER_LV = null;
    public static final Integer DEFAULT_AFTER_LV_STATUS = null;
    public static final Integer DEFAULT_BEFORE_LV = null;
    public static final Integer DEFAULT_BEFORE_LV_STATUS = null;
    public static final Integer DEFAULT_FUTURE_REWARD_LV = null;
    public static final Boolean DEFAULT_IS_FUTURE_REWARD = null;
    public static final String DEFAULT_SEQ_ID = "";
    public static final String DEFAULT_THEME_ID = "";
    public static final Integer DEFAULT_TRUE_AFTER_LV = null;
    public static final Integer DEFAULT_TRUE_BEFORE_LV = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer after_lv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer after_lv_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer before_lv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer before_lv_status;

    @WireField(adapter = "net.ihago.money.api.theme3d.RoomCapacity#ADAPTER", tag = 11)
    public final RoomCapacity capacity;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 21)
    public final Integer future_reward_lv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 20)
    public final Boolean is_future_reward;

    @WireField(adapter = "net.ihago.money.api.theme3d.RoomRecPlus#ADAPTER", tag = 12)
    public final RoomRecPlus rec_plus;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String seq_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String theme_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer true_after_lv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer true_before_lv;

    @WireField(adapter = "net.ihago.money.api.theme3d.RoomUnLockTheme#ADAPTER", tag = 10)
    public final RoomUnLockTheme unlock_theme;

    public static final class Builder extends Message.Builder<RoomLvChangeNotify, Builder> {
        public int after_lv;
        public int after_lv_status;
        public int before_lv;
        public int before_lv_status;
        public RoomCapacity capacity;
        public int future_reward_lv;
        public boolean is_future_reward;
        public RoomRecPlus rec_plus;
        public String seq_id;
        public String theme_id;
        public int true_after_lv;
        public int true_before_lv;
        public RoomUnLockTheme unlock_theme;

        public Builder() {
        }

        public Builder after_lv(Integer r1) {
            this.after_lv = r1.intValue();
            return this;
        }

        public Builder after_lv_status(Integer r1) {
            this.after_lv_status = r1.intValue();
            return this;
        }

        public Builder before_lv(Integer r1) {
            this.before_lv = r1.intValue();
            return this;
        }

        public Builder before_lv_status(Integer r1) {
            this.before_lv_status = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RoomLvChangeNotify build() {
            return new RoomLvChangeNotify(Integer.valueOf(this.before_lv), Integer.valueOf(this.after_lv), this.theme_id, this.seq_id, Integer.valueOf(this.before_lv_status), Integer.valueOf(this.after_lv_status), Integer.valueOf(this.true_before_lv), Integer.valueOf(this.true_after_lv), this.unlock_theme, this.capacity, this.rec_plus, Boolean.valueOf(this.is_future_reward), Integer.valueOf(this.future_reward_lv), super.buildUnknownFields());
        }

        public Builder capacity(RoomCapacity r1) {
            this.capacity = r1;
            return this;
        }

        public Builder future_reward_lv(Integer r1) {
            this.future_reward_lv = r1.intValue();
            return this;
        }

        public Builder is_future_reward(Boolean r1) {
            this.is_future_reward = r1.booleanValue();
            return this;
        }

        public Builder rec_plus(RoomRecPlus r1) {
            this.rec_plus = r1;
            return this;
        }

        public Builder seq_id(String r1) {
            this.seq_id = r1;
            return this;
        }

        public Builder theme_id(String r1) {
            this.theme_id = r1;
            return this;
        }

        public Builder true_after_lv(Integer r1) {
            this.true_after_lv = r1.intValue();
            return this;
        }

        public Builder true_before_lv(Integer r1) {
            this.true_before_lv = r1.intValue();
            return this;
        }

        public Builder unlock_theme(RoomUnLockTheme r1) {
            this.unlock_theme = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RoomLvChangeNotify> r0 = ProtoAdapter.newMessageAdapter(RoomLvChangeNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_BEFORE_LV = 0;
        DEFAULT_AFTER_LV = 0;
        DEFAULT_BEFORE_LV_STATUS = 0;
        DEFAULT_AFTER_LV_STATUS = 0;
        DEFAULT_TRUE_BEFORE_LV = 0;
        DEFAULT_TRUE_AFTER_LV = 0;
        DEFAULT_IS_FUTURE_REWARD = Boolean.FALSE;
        DEFAULT_FUTURE_REWARD_LV = 0;
    }

    public RoomLvChangeNotify(Integer r16, Integer r17, String r18, String r19, Integer r20, Integer r21, Integer r22, Integer r23, RoomUnLockTheme r24, RoomCapacity r25, RoomRecPlus r26, Boolean r27, Integer r28) {
        this(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, ByteString.EMPTY);
    }

    public RoomLvChangeNotify(Integer r2, Integer r3, String r4, String r5, Integer r6, Integer r7, Integer r8, Integer r9, RoomUnLockTheme r10, RoomCapacity r11, RoomRecPlus r12, Boolean r13, Integer r14, ByteString r15) {
        super(ADAPTER, r15);
        this.before_lv = r2;
        this.after_lv = r3;
        this.theme_id = r4;
        this.seq_id = r5;
        this.before_lv_status = r6;
        this.after_lv_status = r7;
        this.true_before_lv = r8;
        this.true_after_lv = r9;
        this.unlock_theme = r10;
        this.capacity = r11;
        this.rec_plus = r12;
        this.is_future_reward = r13;
        this.future_reward_lv = r14;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RoomLvChangeNotify) == true) goto L8;
        return false;
    L8:
        RoomLvChangeNotify r6 = (RoomLvChangeNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L37:
        return false;
    L11:
        if (Internal.equals(this.before_lv, r6.before_lv) == false) goto L37;
        if (Internal.equals(this.after_lv, r6.after_lv) == false) goto L37;
        if (Internal.equals(this.theme_id, r6.theme_id) == false) goto L37;
        if (Internal.equals(this.seq_id, r6.seq_id) == false) goto L37;
        if (Internal.equals(this.before_lv_status, r6.before_lv_status) == false) goto L37;
        if (Internal.equals(this.after_lv_status, r6.after_lv_status) == false) goto L37;
        if (Internal.equals(this.true_before_lv, r6.true_before_lv) == false) goto L37;
        if (Internal.equals(this.true_after_lv, r6.true_after_lv) == false) goto L37;
        if (Internal.equals(this.unlock_theme, r6.unlock_theme) == false) goto L37;
        if (Internal.equals(this.capacity, r6.capacity) == false) goto L37;
        if (Internal.equals(this.rec_plus, r6.rec_plus) == false) goto L37;
        if (Internal.equals(this.is_future_reward, r6.is_future_reward) == false) goto L37;
        if (Internal.equals(this.future_reward_lv, r6.future_reward_lv) == false) goto L37;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L57;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.before_lv;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.after_lv;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.theme_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.seq_id;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.before_lv_status;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.after_lv_status;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.true_before_lv;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.true_after_lv;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        RoomUnLockTheme r27 = this.unlock_theme;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        RoomCapacity r30 = this.capacity;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        RoomRecPlus r33 = this.rec_plus;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Boolean r36 = this.is_future_reward;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Integer r39 = this.future_reward_lv;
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
        r0.before_lv = this.before_lv.intValue();
        r0.after_lv = this.after_lv.intValue();
        r0.theme_id = this.theme_id;
        r0.seq_id = this.seq_id;
        r0.before_lv_status = this.before_lv_status.intValue();
        r0.after_lv_status = this.after_lv_status.intValue();
        r0.true_before_lv = this.true_before_lv.intValue();
        r0.true_after_lv = this.true_after_lv.intValue();
        r0.unlock_theme = this.unlock_theme;
        r0.capacity = this.capacity;
        r0.rec_plus = this.rec_plus;
        r0.is_future_reward = this.is_future_reward.booleanValue();
        r0.future_reward_lv = this.future_reward_lv.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
