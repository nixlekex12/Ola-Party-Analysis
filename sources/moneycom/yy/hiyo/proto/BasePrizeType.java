package moneycom.yy.hiyo.proto;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class BasePrizeType extends AndroidMessage<BasePrizeType, Builder> {
    public static final ProtoAdapter<BasePrizeType> ADAPTER = null;
    public static final Parcelable.Creator<BasePrizeType> CREATOR = null;
    public static final Long DEFAULT_CREATE_TIME = null;
    public static final Integer DEFAULT_ID = null;
    public static final String DEFAULT_NAME = "";
    public static final String DEFAULT_OPERATOR = "";
    public static final Integer DEFAULT_TYPE = null;
    public static final Long DEFAULT_UPDATE_TIME = null;
    public static final EPrizeValueType DEFAULT_VALUE_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _value_type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long create_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String operator;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long update_time;

    @WireField(adapter = "moneycom.yy.hiyo.proto.EPrizeValueType#ADAPTER", tag = 4)
    public final EPrizeValueType value_type;

    public static final class Builder extends Message.Builder<BasePrizeType, Builder> {
        private int _value_type_value;
        public long create_time;
        public int id;
        public String name;
        public String operator;
        public int type;
        public long update_time;
        public EPrizeValueType value_type;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._value_type_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BasePrizeType build() {
            return new BasePrizeType(Integer.valueOf(this.id), Integer.valueOf(this.type), this.name, this.value_type, this._value_type_value, this.operator, Long.valueOf(this.create_time), Long.valueOf(this.update_time), super.buildUnknownFields());
        }

        public Builder create_time(Long r3) {
            this.create_time = r3.longValue();
            return this;
        }

        public Builder id(Integer r1) {
            this.id = r1.intValue();
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder operator(String r1) {
            this.operator = r1;
            return this;
        }

        public Builder type(Integer r1) {
            this.type = r1.intValue();
            return this;
        }

        public Builder update_time(Long r3) {
            this.update_time = r3.longValue();
            return this;
        }

        public Builder value_type(EPrizeValueType r2) {
            this.value_type = r2;
            if (r2 == EPrizeValueType.UNRECOGNIZED) goto L5;
            this._value_type_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<BasePrizeType> r0 = ProtoAdapter.newMessageAdapter(BasePrizeType.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0;
        DEFAULT_TYPE = 0;
        DEFAULT_VALUE_TYPE = EPrizeValueType.EPrizeValueNone;
        DEFAULT_CREATE_TIME = 0L;
        DEFAULT_UPDATE_TIME = 0L;
    }

    public BasePrizeType(Integer r11, Integer r12, String r13, EPrizeValueType r14, int r15, String r16, Long r17, Long r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public BasePrizeType(Integer r2, Integer r3, String r4, EPrizeValueType r5, int r6, String r7, Long r8, Long r9, ByteString r10) {
        super(ADAPTER, r10);
        DEFAULT_VALUE_TYPE.getValue();
        this.id = r2;
        this.type = r3;
        this.name = r4;
        this.value_type = r5;
        this._value_type_value = r6;
        this.operator = r7;
        this.create_time = r8;
        this.update_time = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BasePrizeType) == true) goto L8;
        return false;
    L8:
        BasePrizeType r6 = (BasePrizeType) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L27;
        if (Internal.equals(this.type, r6.type) == false) goto L27;
        if (Internal.equals(this.name, r6.name) == false) goto L27;
        if (Internal.equals(this.value_type, r6.value_type) == false) goto L27;
        if (Internal.equals(Integer.valueOf(this._value_type_value), Integer.valueOf(r6._value_type_value)) == false) goto L27;
        if (Internal.equals(this.operator, r6.operator) == false) goto L27;
        if (Internal.equals(this.create_time, r6.create_time) == false) goto L27;
        if (Internal.equals(this.update_time, r6.update_time) == false) goto L27;
        return true;
    }

    public final int getValue_typeValue() {
        return this._value_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.name;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        EPrizeValueType r12 = this.value_type;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (((r11 + r13) * 37) + this._value_type_value) * 37;
        String r15 = this.operator;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.create_time;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.update_time;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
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
    L33:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.id = this.id.intValue();
        r0.type = this.type.intValue();
        r0.name = this.name;
        r0.value_type = this.value_type;
        Builder.access$002(r0, this._value_type_value);
        r0.operator = this.operator;
        r0.create_time = this.create_time.longValue();
        r0.update_time = this.update_time.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
