package net.ihago.room.api.calculator;

import android.os.Parcelable;
import com.huawei.hms.api.ConnectionResult;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetRoomCalculatorRes extends AndroidMessage<GetRoomCalculatorRes, Builder> {
    public static final ProtoAdapter<GetRoomCalculatorRes> ADAPTER = null;
    public static final Parcelable.Creator<GetRoomCalculatorRes> CREATOR = null;
    public static final Boolean DEFAULT_IS_OPEN = null;
    public static final Boolean DEFAULT_IS_SHOW_HAT = null;
    public static final Integer DEFAULT_PICKME_ROUND = null;
    public static final String DEFAULT_PICKME_ROUND_NEW = "";
    public static final Integer DEFAULT_PLAY_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.api.calculator.CharmValue#ADAPTER", label = WireField.Label.REPEATED, tag = 13)
    public final List<CharmValue> charm_values;

    @WireField(adapter = "net.ihago.room.api.calculator.HatSpecialEffect#ADAPTER", tag = 17)
    public final HatSpecialEffect girl_hat_effect;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 12)
    public final Boolean is_open;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 15)
    public final Boolean is_show_hat;

    @WireField(adapter = "net.ihago.room.api.calculator.HatSpecialEffect#ADAPTER", tag = 16)
    public final HatSpecialEffect man_hat_effect;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 18)
    public final Integer pickme_round;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final String pickme_round_new;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer play_type;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.room.api.calculator.SpecialEffect#ADAPTER", tag = 14)
    public final SpecialEffect special_effect;

    public static final class Builder extends Message.Builder<GetRoomCalculatorRes, Builder> {
        public List<CharmValue> charm_values;
        public HatSpecialEffect girl_hat_effect;
        public boolean is_open;
        public boolean is_show_hat;
        public HatSpecialEffect man_hat_effect;
        public int pickme_round;
        public String pickme_round_new;
        public int play_type;
        public Result result;
        public SpecialEffect special_effect;

        public Builder() {
            this.charm_values = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRoomCalculatorRes build() {
            return new GetRoomCalculatorRes(this.result, Integer.valueOf(this.play_type), Boolean.valueOf(this.is_open), this.charm_values, this.special_effect, Boolean.valueOf(this.is_show_hat), this.man_hat_effect, this.girl_hat_effect, Integer.valueOf(this.pickme_round), this.pickme_round_new, super.buildUnknownFields());
        }

        public Builder charm_values(List<CharmValue> r1) {
            Internal.checkElementsNotNull(r1);
            this.charm_values = r1;
            return this;
        }

        public Builder girl_hat_effect(HatSpecialEffect r1) {
            this.girl_hat_effect = r1;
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

        public Builder man_hat_effect(HatSpecialEffect r1) {
            this.man_hat_effect = r1;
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

        public Builder play_type(Integer r1) {
            this.play_type = r1.intValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder special_effect(SpecialEffect r1) {
            this.special_effect = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetRoomCalculatorRes> r0 = ProtoAdapter.newMessageAdapter(GetRoomCalculatorRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PLAY_TYPE = 0;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_IS_OPEN = r1;
        DEFAULT_IS_SHOW_HAT = r1;
        DEFAULT_PICKME_ROUND = 0;
    }

    public GetRoomCalculatorRes(Result r13, Integer r14, Boolean r15, List<CharmValue> r16, SpecialEffect r17, Boolean r18, HatSpecialEffect r19, HatSpecialEffect r20, Integer r21, String r22) {
        this(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, ByteString.EMPTY);
    }

    public GetRoomCalculatorRes(Result r2, Integer r3, Boolean r4, List<CharmValue> r5, SpecialEffect r6, Boolean r7, HatSpecialEffect r8, HatSpecialEffect r9, Integer r10, String r11, ByteString r12) {
        super(ADAPTER, r12);
        this.result = r2;
        this.play_type = r3;
        this.is_open = r4;
        this.charm_values = Internal.immutableCopyOf("charm_values", r5);
        this.special_effect = r6;
        this.is_show_hat = r7;
        this.man_hat_effect = r8;
        this.girl_hat_effect = r9;
        this.pickme_round = r10;
        this.pickme_round_new = r11;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRoomCalculatorRes) == true) goto L8;
        return false;
    L8:
        GetRoomCalculatorRes r6 = (GetRoomCalculatorRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L31:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L31;
        if (Internal.equals(this.play_type, r6.play_type) == false) goto L31;
        if (Internal.equals(this.is_open, r6.is_open) == false) goto L31;
        if (this.charm_values.equals(r6.charm_values) == false) goto L31;
        if (Internal.equals(this.special_effect, r6.special_effect) == false) goto L31;
        if (Internal.equals(this.is_show_hat, r6.is_show_hat) == false) goto L31;
        if (Internal.equals(this.man_hat_effect, r6.man_hat_effect) == false) goto L31;
        if (Internal.equals(this.girl_hat_effect, r6.girl_hat_effect) == false) goto L31;
        if (Internal.equals(this.pickme_round, r6.pickme_round) == false) goto L31;
        if (Internal.equals(this.pickme_round_new, r6.pickme_round_new) == false) goto L31;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L41;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.play_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.is_open;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.charm_values.hashCode()) * 37;
        SpecialEffect r12 = this.special_effect;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.is_show_hat;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        HatSpecialEffect r18 = this.man_hat_effect;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        HatSpecialEffect r21 = this.girl_hat_effect;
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
        r3 = r27.hashCode();
    L39:
        int r28 = r26 + r3;
        this.hashCode = r28;
        return r28;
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
    L41:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.result = this.result;
        r0.play_type = this.play_type.intValue();
        r0.is_open = this.is_open.booleanValue();
        r0.charm_values = Internal.copyOf(this.charm_values);
        r0.special_effect = this.special_effect;
        r0.is_show_hat = this.is_show_hat.booleanValue();
        r0.man_hat_effect = this.man_hat_effect;
        r0.girl_hat_effect = this.girl_hat_effect;
        r0.pickme_round = this.pickme_round.intValue();
        r0.pickme_round_new = this.pickme_round_new;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
