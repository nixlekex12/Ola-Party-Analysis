package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MotionExtend extends AndroidMessage<MotionExtend, Builder> {
    public static final ProtoAdapter<MotionExtend> ADAPTER = null;
    public static final Parcelable.Creator<MotionExtend> CREATOR = null;
    public static final MotionType DEFAULT_MOTION_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _motion_type_value;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.MotionType#ADAPTER", tag = 1)
    public final MotionType motion_type;

    public static final class Builder extends Message.Builder<MotionExtend, Builder> {
        private int _motion_type_value;
        public MotionType motion_type;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._motion_type_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MotionExtend build() {
            return new MotionExtend(this.motion_type, this._motion_type_value, super.buildUnknownFields());
        }

        public Builder motion_type(MotionType r2) {
            this.motion_type = r2;
            if (r2 == MotionType.UNRECOGNIZED) goto L5;
            this._motion_type_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<MotionExtend> r0 = ProtoAdapter.newMessageAdapter(MotionExtend.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_MOTION_TYPE = MotionType.MotionTypeNone;
    }

    public MotionExtend(MotionType r2, int r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public MotionExtend(MotionType r2, int r3, ByteString r4) {
        super(ADAPTER, r4);
        DEFAULT_MOTION_TYPE.getValue();
        this.motion_type = r2;
        this._motion_type_value = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MotionExtend) == true) goto L8;
        return false;
    L8:
        MotionExtend r6 = (MotionExtend) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.motion_type, r6.motion_type) == false) goto L15;
        if (Internal.equals(Integer.valueOf(this._motion_type_value), Integer.valueOf(r6._motion_type_value)) == false) goto L15;
        return true;
    }

    public final int getMotion_typeValue() {
        return this._motion_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        MotionType r2 = this.motion_type;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this._motion_type_value;
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.motion_type = this.motion_type;
        Builder.access$002(r0, this._motion_type_value);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
