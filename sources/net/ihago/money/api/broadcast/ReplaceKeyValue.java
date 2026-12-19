package net.ihago.money.api.broadcast;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ReplaceKeyValue extends AndroidMessage<ReplaceKeyValue, Builder> {
    public static final ProtoAdapter<ReplaceKeyValue> ADAPTER = null;
    public static final Parcelable.Creator<ReplaceKeyValue> CREATOR = null;
    public static final String DEFAULT_COLOR = "";
    public static final String DEFAULT_KEY = "";
    public static final Integer DEFAULT_SIZE = null;
    public static final ReplaceType DEFAULT_TYPE = null;
    public static final String DEFAULT_VALUE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String key;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer size;

    @WireField(adapter = "net.ihago.money.api.broadcast.ReplaceType#ADAPTER", tag = 1)
    public final ReplaceType type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String value;

    public static final class Builder extends Message.Builder<ReplaceKeyValue, Builder> {
        private int _type_value;
        public String color;
        public String key;
        public int size;
        public ReplaceType type;
        public String value;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._type_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ReplaceKeyValue build() {
            return new ReplaceKeyValue(this.key, this.value, this.type, this._type_value, this.color, Integer.valueOf(this.size), super.buildUnknownFields());
        }

        public Builder color(String r1) {
            this.color = r1;
            return this;
        }

        public Builder key(String r1) {
            this.key = r1;
            return this;
        }

        public Builder size(Integer r1) {
            this.size = r1.intValue();
            return this;
        }

        public Builder type(ReplaceType r2) {
            this.type = r2;
            if (r2 == ReplaceType.UNRECOGNIZED) goto L5;
            this._type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder value(String r1) {
            this.value = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ReplaceKeyValue> r0 = ProtoAdapter.newMessageAdapter(ReplaceKeyValue.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = ReplaceType.kTypeNone;
        DEFAULT_SIZE = 0;
    }

    public ReplaceKeyValue(String r9, String r10, ReplaceType r11, int r12, String r13, Integer r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public ReplaceKeyValue(String r2, String r3, ReplaceType r4, int r5, String r6, Integer r7, ByteString r8) {
        super(ADAPTER, r8);
        DEFAULT_TYPE.getValue();
        this.key = r2;
        this.value = r3;
        this.type = r4;
        this._type_value = r5;
        this.color = r6;
        this.size = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ReplaceKeyValue) == true) goto L8;
        return false;
    L8:
        ReplaceKeyValue r6 = (ReplaceKeyValue) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.key, r6.key) == false) goto L23;
        if (Internal.equals(this.value, r6.value) == false) goto L23;
        if (Internal.equals(this.type, r6.type) == false) goto L23;
        if (Internal.equals(Integer.valueOf(this._type_value), Integer.valueOf(r6._type_value)) == false) goto L23;
        if (Internal.equals(this.color, r6.color) == false) goto L23;
        if (Internal.equals(this.size, r6.size) == false) goto L23;
        return true;
    }

    public final int getTypeValue() {
        return this._type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.key;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.value;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        ReplaceType r9 = this.type;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this._type_value) * 37;
        String r12 = this.color;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.size;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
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
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.key = this.key;
        r0.value = this.value;
        r0.type = this.type;
        Builder.access$002(r0, this._type_value);
        r0.color = this.color;
        r0.size = this.size.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
