package net.ihago.room.api.calculator;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CharmValueRaiseNotify extends AndroidMessage<CharmValueRaiseNotify, Builder> {
    public static final ProtoAdapter<CharmValueRaiseNotify> ADAPTER = null;
    public static final Parcelable.Creator<CharmValueRaiseNotify> CREATOR = null;
    public static final Integer DEFAULT_EGG_ID = null;
    public static final Integer DEFAULT_HAT_ROOM_NEW_LEVEL = null;
    public static final Integer DEFAULT_HAT_ROOM_OLD_LEVEL = null;
    public static final Boolean DEFAULT_IS_OPEN = null;
    public static final Boolean DEFAULT_IS_SHOW_HAT = null;
    public static final Integer DEFAULT_PICKME_ROUND = null;
    public static final String DEFAULT_PICKME_ROUND_NEW = "";
    public static final Integer DEFAULT_ROOM_NEW_LEVEL = null;
    public static final Integer DEFAULT_ROOM_OLD_LEVEL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.api.calculator.CharmValue#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<CharmValue> charm_values;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer egg_id;

    @WireField(adapter = "net.ihago.room.api.calculator.NotifyExtend#ADAPTER", tag = 20)
    public final NotifyExtend ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer hat_room_new_level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer hat_room_old_level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean is_open;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 8)
    public final Boolean is_show_hat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer pickme_round;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String pickme_round_new;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer room_new_level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer room_old_level;

    public static final class Builder extends Message.Builder<CharmValueRaiseNotify, Builder> {
        public List<CharmValue> charm_values;
        public int egg_id;
        public NotifyExtend ext;
        public int hat_room_new_level;
        public int hat_room_old_level;
        public boolean is_open;
        public boolean is_show_hat;
        public int pickme_round;
        public String pickme_round_new;
        public int room_new_level;
        public int room_old_level;

        public Builder() {
            this.charm_values = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CharmValueRaiseNotify build() {
            return new CharmValueRaiseNotify(Boolean.valueOf(this.is_open), this.charm_values, Integer.valueOf(this.egg_id), Integer.valueOf(this.room_old_level), Integer.valueOf(this.room_new_level), Boolean.valueOf(this.is_show_hat), Integer.valueOf(this.hat_room_old_level), Integer.valueOf(this.hat_room_new_level), Integer.valueOf(this.pickme_round), this.pickme_round_new, this.ext, super.buildUnknownFields());
        }

        public Builder charm_values(List<CharmValue> r1) {
            Internal.checkElementsNotNull(r1);
            this.charm_values = r1;
            return this;
        }

        public Builder egg_id(Integer r1) {
            this.egg_id = r1.intValue();
            return this;
        }

        public Builder ext(NotifyExtend r1) {
            this.ext = r1;
            return this;
        }

        public Builder hat_room_new_level(Integer r1) {
            this.hat_room_new_level = r1.intValue();
            return this;
        }

        public Builder hat_room_old_level(Integer r1) {
            this.hat_room_old_level = r1.intValue();
            return this;
        }

        public Builder is_open(Boolean r1) {
            this.is_open = r1.booleanValue();
            return this;
        }

        public Builder is_show_hat(Boolean r1) {
            this.is_show_hat = r1.booleanValue();
            return this;
        }

        public Builder pickme_round(Integer r1) {
            this.pickme_round = r1.intValue();
            return this;
        }

        public Builder pickme_round_new(String r1) {
            this.pickme_round_new = r1;
            return this;
        }

        public Builder room_new_level(Integer r1) {
            this.room_new_level = r1.intValue();
            return this;
        }

        public Builder room_old_level(Integer r1) {
            this.room_old_level = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CharmValueRaiseNotify> r0 = ProtoAdapter.newMessageAdapter(CharmValueRaiseNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_IS_OPEN = r1;
        DEFAULT_EGG_ID = 0;
        DEFAULT_ROOM_OLD_LEVEL = 0;
        DEFAULT_ROOM_NEW_LEVEL = 0;
        DEFAULT_IS_SHOW_HAT = r1;
        DEFAULT_HAT_ROOM_OLD_LEVEL = 0;
        DEFAULT_HAT_ROOM_NEW_LEVEL = 0;
        DEFAULT_PICKME_ROUND = 0;
    }

    public CharmValueRaiseNotify(Boolean r14, List<CharmValue> r15, Integer r16, Integer r17, Integer r18, Boolean r19, Integer r20, Integer r21, Integer r22, String r23, NotifyExtend r24) {
        this(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, ByteString.EMPTY);
    }

    public CharmValueRaiseNotify(Boolean r2, List<CharmValue> r3, Integer r4, Integer r5, Integer r6, Boolean r7, Integer r8, Integer r9, Integer r10, String r11, NotifyExtend r12, ByteString r13) {
        super(ADAPTER, r13);
        this.is_open = r2;
        this.charm_values = Internal.immutableCopyOf("charm_values", r3);
        this.egg_id = r4;
        this.room_old_level = r5;
        this.room_new_level = r6;
        this.is_show_hat = r7;
        this.hat_room_old_level = r8;
        this.hat_room_new_level = r9;
        this.pickme_round = r10;
        this.pickme_round_new = r11;
        this.ext = r12;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CharmValueRaiseNotify) == true) goto L8;
        return false;
    L8:
        CharmValueRaiseNotify r6 = (CharmValueRaiseNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L33:
        return false;
    L11:
        if (Internal.equals(this.is_open, r6.is_open) == false) goto L33;
        if (this.charm_values.equals(r6.charm_values) == false) goto L33;
        if (Internal.equals(this.egg_id, r6.egg_id) == false) goto L33;
        if (Internal.equals(this.room_old_level, r6.room_old_level) == false) goto L33;
        if (Internal.equals(this.room_new_level, r6.room_new_level) == false) goto L33;
        if (Internal.equals(this.is_show_hat, r6.is_show_hat) == false) goto L33;
        if (Internal.equals(this.hat_room_old_level, r6.hat_room_old_level) == false) goto L33;
        if (Internal.equals(this.hat_room_new_level, r6.hat_room_new_level) == false) goto L33;
        if (Internal.equals(this.pickme_round, r6.pickme_round) == false) goto L33;
        if (Internal.equals(this.pickme_round_new, r6.pickme_round_new) == false) goto L33;
        if (Internal.equals(this.ext, r6.ext) == false) goto L33;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L45;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.is_open;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.charm_values.hashCode()) * 37;
        Integer r6 = this.egg_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.room_old_level;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.room_new_level;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.is_show_hat;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.hat_room_old_level;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.hat_room_new_level;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.pickme_round;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.pickme_round_new;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        NotifyExtend r30 = this.ext;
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
        r0.is_open = this.is_open.booleanValue();
        r0.charm_values = Internal.copyOf(this.charm_values);
        r0.egg_id = this.egg_id.intValue();
        r0.room_old_level = this.room_old_level.intValue();
        r0.room_new_level = this.room_new_level.intValue();
        r0.is_show_hat = this.is_show_hat.booleanValue();
        r0.hat_room_old_level = this.hat_room_old_level.intValue();
        r0.hat_room_new_level = this.hat_room_new_level.intValue();
        r0.pickme_round = this.pickme_round.intValue();
        r0.pickme_round_new = this.pickme_round_new;
        r0.ext = this.ext;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
