package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Wheat2DExtend extends AndroidMessage<Wheat2DExtend, Builder> {
    public static final ProtoAdapter<Wheat2DExtend> ADAPTER = null;
    public static final Parcelable.Creator<Wheat2DExtend> CREATOR = null;
    public static final Wheat2DChangeDirection DEFAULT_CHANGE_DIRECTION = null;
    public static final Wheat2DChangeType DEFAULT_CHANGE_TYPE = null;
    public static final Boolean DEFAULT_IS_ROLL = null;
    public static final Long DEFAULT_SERIES_ID = null;
    public static final Wheat2DStatus DEFAULT_WHEAT_STATUS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _change_direction_value;
    private int _change_type_value;
    private int _wheat_status_value;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.Wheat2DChangeDirection#ADAPTER", tag = 2)
    public final Wheat2DChangeDirection change_direction;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.Wheat2DChangeType#ADAPTER", tag = 1)
    public final Wheat2DChangeType change_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 3)
    public final List<String> colors;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean is_roll;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long series_id;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.Wheat2DStatus#ADAPTER", tag = 6)
    public final Wheat2DStatus wheat_status;

    public static final class Builder extends Message.Builder<Wheat2DExtend, Builder> {
        private int _change_direction_value;
        private int _change_type_value;
        private int _wheat_status_value;
        public Wheat2DChangeDirection change_direction;
        public Wheat2DChangeType change_type;
        public List<String> colors;
        public boolean is_roll;
        public long series_id;
        public Wheat2DStatus wheat_status;

        public Builder() {
            this.colors = Internal.newMutableList();
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._change_type_value = r1;
            return r1;
        }

        static /* synthetic */ int access$102(Builder r0, int r1) {
            r0._change_direction_value = r1;
            return r1;
        }

        static /* synthetic */ int access$202(Builder r0, int r1) {
            r0._wheat_status_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Wheat2DExtend build() {
            return new Wheat2DExtend(this.change_type, this._change_type_value, this.change_direction, this._change_direction_value, this.colors, Boolean.valueOf(this.is_roll), Long.valueOf(this.series_id), this.wheat_status, this._wheat_status_value, super.buildUnknownFields());
        }

        public Builder change_direction(Wheat2DChangeDirection r2) {
            this.change_direction = r2;
            if (r2 == Wheat2DChangeDirection.UNRECOGNIZED) goto L5;
            this._change_direction_value = r2.getValue();
        L5:
            return this;
        }

        public Builder change_type(Wheat2DChangeType r2) {
            this.change_type = r2;
            if (r2 == Wheat2DChangeType.UNRECOGNIZED) goto L5;
            this._change_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder colors(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.colors = r1;
            return this;
        }

        public Builder is_roll(Boolean r1) {
            this.is_roll = r1.booleanValue();
            return this;
        }

        public Builder series_id(Long r3) {
            this.series_id = r3.longValue();
            return this;
        }

        public Builder wheat_status(Wheat2DStatus r2) {
            this.wheat_status = r2;
            if (r2 == Wheat2DStatus.UNRECOGNIZED) goto L5;
            this._wheat_status_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<Wheat2DExtend> r0 = ProtoAdapter.newMessageAdapter(Wheat2DExtend.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CHANGE_TYPE = Wheat2DChangeType.Wheat2DChangeTypeNone;
        DEFAULT_CHANGE_DIRECTION = Wheat2DChangeDirection.Wheat2DChangeDirectionNone;
        DEFAULT_IS_ROLL = Boolean.FALSE;
        DEFAULT_SERIES_ID = 0L;
        DEFAULT_WHEAT_STATUS = Wheat2DStatus.Wheat2DStatusNone;
    }

    public Wheat2DExtend(Wheat2DChangeType r12, int r13, Wheat2DChangeDirection r14, int r15, List<String> r16, Boolean r17, Long r18, Wheat2DStatus r19, int r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public Wheat2DExtend(Wheat2DChangeType r2, int r3, Wheat2DChangeDirection r4, int r5, List<String> r6, Boolean r7, Long r8, Wheat2DStatus r9, int r10, ByteString r11) {
        super(ADAPTER, r11);
        this._change_type_value = DEFAULT_CHANGE_TYPE.getValue();
        this._change_direction_value = DEFAULT_CHANGE_DIRECTION.getValue();
        this._wheat_status_value = DEFAULT_WHEAT_STATUS.getValue();
        this.change_type = r2;
        this._change_type_value = r3;
        this.change_direction = r4;
        this._change_direction_value = r5;
        this.colors = Internal.immutableCopyOf("colors", r6);
        this.is_roll = r7;
        this.series_id = r8;
        this.wheat_status = r9;
        this._wheat_status_value = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Wheat2DExtend) == true) goto L8;
        return false;
    L8:
        Wheat2DExtend r6 = (Wheat2DExtend) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.change_type, r6.change_type) == false) goto L29;
        if (Internal.equals(Integer.valueOf(this._change_type_value), Integer.valueOf(r6._change_type_value)) == false) goto L29;
        if (Internal.equals(this.change_direction, r6.change_direction) == false) goto L29;
        if (Internal.equals(Integer.valueOf(this._change_direction_value), Integer.valueOf(r6._change_direction_value)) == false) goto L29;
        if (this.colors.equals(r6.colors) == false) goto L29;
        if (Internal.equals(this.is_roll, r6.is_roll) == false) goto L29;
        if (Internal.equals(this.series_id, r6.series_id) == false) goto L29;
        if (Internal.equals(this.wheat_status, r6.wheat_status) == false) goto L29;
        if (Internal.equals(Integer.valueOf(this._wheat_status_value), Integer.valueOf(r6._wheat_status_value)) == false) goto L29;
        return true;
    }

    public final int getChange_directionValue() {
        return this._change_direction_value;
    }

    public final int getChange_typeValue() {
        return this._change_type_value;
    }

    public final int getWheat_statusValue() {
        return this._wheat_status_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Wheat2DChangeType r2 = this.change_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this._change_type_value) * 37;
        Wheat2DChangeDirection r6 = this.change_direction;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((((r5 + r7) * 37) + this._change_direction_value) * 37) + this.colors.hashCode()) * 37;
        Boolean r9 = this.is_roll;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.series_id;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Wheat2DStatus r15 = this.wheat_status;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = ((r14 + r3) * 37) + this._wheat_status_value;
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
        r0.change_type = this.change_type;
        Builder.access$002(r0, this._change_type_value);
        r0.change_direction = this.change_direction;
        Builder.access$102(r0, this._change_direction_value);
        r0.colors = Internal.copyOf(this.colors);
        r0.is_roll = this.is_roll.booleanValue();
        r0.series_id = this.series_id.longValue();
        r0.wheat_status = this.wheat_status;
        Builder.access$202(r0, this._wheat_status_value);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
