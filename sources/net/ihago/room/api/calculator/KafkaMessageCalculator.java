package net.ihago.room.api.calculator;

import android.os.Parcelable;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class KafkaMessageCalculator extends AndroidMessage<KafkaMessageCalculator, Builder> {
    public static final ProtoAdapter<KafkaMessageCalculator> ADAPTER = null;
    public static final Parcelable.Creator<KafkaMessageCalculator> CREATOR = null;
    public static final URI DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "net.ihago.room.api.calculator.CalculatorCharmRaiseMsg#ADAPTER", tag = 24)
    public final CalculatorCharmRaiseMsg charm_raise;

    @WireField(adapter = "net.ihago.room.api.calculator.CalculatorCloseMsg#ADAPTER", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final CalculatorCloseMsg close;

    @WireField(adapter = "net.ihago.room.api.calculator.CalculatorForceCloseMsg#ADAPTER", tag = 23)
    public final CalculatorForceCloseMsg force_close;

    @WireField(adapter = "net.ihago.room.api.calculator.CalculatorOpenMsg#ADAPTER", tag = 20)
    public final CalculatorOpenMsg open;

    @WireField(adapter = "net.ihago.room.api.calculator.CalculatorResetMsg#ADAPTER", tag = 21)
    public final CalculatorResetMsg reset_info;

    @WireField(adapter = "net.ihago.room.api.calculator.CalculatorResetUserDataMsg#ADAPTER", tag = AvailableCode.ERROR_ON_ACTIVITY_RESULT)
    public final CalculatorResetUserDataMsg reset_user_data;

    @WireField(adapter = "net.ihago.room.api.calculator.CalculatorSeatUserCharmMsg#ADAPTER", tag = AvailableCode.ERROR_NO_ACTIVITY)
    public final CalculatorSeatUserCharmMsg seat_charm;

    @WireField(adapter = "net.ihago.room.api.calculator.KafkaMessageCalculator$URI#ADAPTER", tag = 1)
    public final URI uri;

    public static final class Builder extends Message.Builder<KafkaMessageCalculator, Builder> {
        private int _uri_value;
        public CalculatorCharmRaiseMsg charm_raise;
        public CalculatorCloseMsg close;
        public CalculatorForceCloseMsg force_close;
        public CalculatorOpenMsg open;
        public CalculatorResetMsg reset_info;
        public CalculatorResetUserDataMsg reset_user_data;
        public CalculatorSeatUserCharmMsg seat_charm;
        public URI uri;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._uri_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public KafkaMessageCalculator build() {
            return new KafkaMessageCalculator(this.uri, this._uri_value, this.open, this.reset_info, this.close, this.force_close, this.charm_raise, this.reset_user_data, this.seat_charm, super.buildUnknownFields());
        }

        public Builder charm_raise(CalculatorCharmRaiseMsg r1) {
            this.charm_raise = r1;
            return this;
        }

        public Builder close(CalculatorCloseMsg r1) {
            this.close = r1;
            return this;
        }

        public Builder force_close(CalculatorForceCloseMsg r1) {
            this.force_close = r1;
            return this;
        }

        public Builder open(CalculatorOpenMsg r1) {
            this.open = r1;
            return this;
        }

        public Builder reset_info(CalculatorResetMsg r1) {
            this.reset_info = r1;
            return this;
        }

        public Builder reset_user_data(CalculatorResetUserDataMsg r1) {
            this.reset_user_data = r1;
            return this;
        }

        public Builder seat_charm(CalculatorSeatUserCharmMsg r1) {
            this.seat_charm = r1;
            return this;
        }

        public Builder uri(URI r2) {
            this.uri = r2;
            if (r2 == URI.UNRECOGNIZED) goto L5;
            this._uri_value = r2.getValue();
        L5:
            return this;
        }
    }

    public static final enum URI extends Enum<URI> implements WireEnum {
        private static final /* synthetic */ URI[] $VALUES = null;
        public static final ProtoAdapter<URI> ADAPTER = null;
        public static final URI UNRECOGNIZED = null;
        public static final URI URI_CALCULATOR_CHARM_RAISE = null;
        public static final URI URI_CALCULATOR_CLOSE = null;
        public static final URI URI_CALCULATOR_FORCE_CLOSE = null;
        public static final URI URI_CALCULATOR_OPEN = null;
        public static final URI URI_CALCULATOR_RESET = null;
        public static final URI URI_CALCULATOR_RESET_USER_DATA = null;
        public static final URI URI_CALCULATOR_SEAT_USER_CHARM = null;
        public static final URI URI_NONE = null;
        private final int value;

        static {
            URI r0 = new URI("URI_NONE", 0, 0);
            URI_NONE = r0;
            URI r1 = new URI("URI_CALCULATOR_OPEN", 1, 1);
            URI_CALCULATOR_OPEN = r1;
            URI r3 = new URI("URI_CALCULATOR_RESET", 2, 2);
            URI_CALCULATOR_RESET = r3;
            URI r5 = new URI("URI_CALCULATOR_CLOSE", 3, 3);
            URI_CALCULATOR_CLOSE = r5;
            URI r7 = new URI("URI_CALCULATOR_FORCE_CLOSE", 4, 4);
            URI_CALCULATOR_FORCE_CLOSE = r7;
            URI r9 = new URI("URI_CALCULATOR_CHARM_RAISE", 5, 5);
            URI_CALCULATOR_CHARM_RAISE = r9;
            URI r11 = new URI("URI_CALCULATOR_RESET_USER_DATA", 6, 6);
            URI_CALCULATOR_RESET_USER_DATA = r11;
            URI r13 = new URI("URI_CALCULATOR_SEAT_USER_CHARM", 7, 7);
            URI_CALCULATOR_SEAT_USER_CHARM = r13;
            URI r15 = new URI("UNRECOGNIZED", 8, -1);
            UNRECOGNIZED = r15;
            $VALUES = new URI[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
            ADAPTER = ProtoAdapter.newEnumAdapter(URI.class);
        }

        private URI(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static URI fromValue(int r0) {
            switch(r0) {
                case 0: goto L20;
                case 1: goto L18;
                case 2: goto L16;
                case 3: goto L14;
                case 4: goto L12;
                case 5: goto L10;
                case 6: goto L8;
                case 7: goto L6;
                default: goto L4;
            };
        L4:
            return UNRECOGNIZED;
        L6:
            return URI_CALCULATOR_SEAT_USER_CHARM;
        L8:
            return URI_CALCULATOR_RESET_USER_DATA;
        L10:
            return URI_CALCULATOR_CHARM_RAISE;
        L12:
            return URI_CALCULATOR_FORCE_CLOSE;
        L14:
            return URI_CALCULATOR_CLOSE;
        L16:
            return URI_CALCULATOR_RESET;
        L18:
            return URI_CALCULATOR_OPEN;
        L20:
            return URI_NONE;
        }

        public static URI valueOf(String r1) {
            return (URI) Enum.valueOf(URI.class, r1);
        }

        public static URI[] values() {
            return (URI[]) $VALUES.clone();
        }

        @Override // com.squareup.wire.WireEnum
        public int getValue() {
            return this.value;
        }
    }

    static {
        ProtoAdapter<KafkaMessageCalculator> r0 = ProtoAdapter.newMessageAdapter(KafkaMessageCalculator.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = URI.URI_NONE;
    }

    public KafkaMessageCalculator(URI r12, int r13, CalculatorOpenMsg r14, CalculatorResetMsg r15, CalculatorCloseMsg r16, CalculatorForceCloseMsg r17, CalculatorCharmRaiseMsg r18, CalculatorResetUserDataMsg r19, CalculatorSeatUserCharmMsg r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public KafkaMessageCalculator(URI r2, int r3, CalculatorOpenMsg r4, CalculatorResetMsg r5, CalculatorCloseMsg r6, CalculatorForceCloseMsg r7, CalculatorCharmRaiseMsg r8, CalculatorResetUserDataMsg r9, CalculatorSeatUserCharmMsg r10, ByteString r11) {
        super(ADAPTER, r11);
        DEFAULT_URI.getValue();
        this.uri = r2;
        this._uri_value = r3;
        this.open = r4;
        this.reset_info = r5;
        this.close = r6;
        this.force_close = r7;
        this.charm_raise = r8;
        this.reset_user_data = r9;
        this.seat_charm = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof KafkaMessageCalculator) == true) goto L8;
        return false;
    L8:
        KafkaMessageCalculator r6 = (KafkaMessageCalculator) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.uri, r6.uri) == false) goto L29;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L29;
        if (Internal.equals(this.open, r6.open) == false) goto L29;
        if (Internal.equals(this.reset_info, r6.reset_info) == false) goto L29;
        if (Internal.equals(this.close, r6.close) == false) goto L29;
        if (Internal.equals(this.force_close, r6.force_close) == false) goto L29;
        if (Internal.equals(this.charm_raise, r6.charm_raise) == false) goto L29;
        if (Internal.equals(this.reset_user_data, r6.reset_user_data) == false) goto L29;
        if (Internal.equals(this.seat_charm, r6.seat_charm) == false) goto L29;
        return true;
    }

    public final int getUriValue() {
        return this._uri_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        URI r2 = this.uri;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this._uri_value) * 37;
        CalculatorOpenMsg r6 = this.open;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        CalculatorResetMsg r9 = this.reset_info;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        CalculatorCloseMsg r12 = this.close;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        CalculatorForceCloseMsg r15 = this.force_close;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        CalculatorCharmRaiseMsg r18 = this.charm_raise;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        CalculatorResetUserDataMsg r21 = this.reset_user_data;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        CalculatorSeatUserCharmMsg r24 = this.seat_charm;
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
        r0.uri = this.uri;
        Builder.access$002(r0, this._uri_value);
        r0.open = this.open;
        r0.reset_info = this.reset_info;
        r0.close = this.close;
        r0.force_close = this.force_close;
        r0.charm_raise = this.charm_raise;
        r0.reset_user_data = this.reset_user_data;
        r0.seat_charm = this.seat_charm;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
