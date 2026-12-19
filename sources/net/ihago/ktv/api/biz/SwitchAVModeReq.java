package net.ihago.ktv.api.biz;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SwitchAVModeReq extends AndroidMessage<SwitchAVModeReq, Builder> {
    public static final ProtoAdapter<SwitchAVModeReq> ADAPTER = null;
    public static final Parcelable.Creator<SwitchAVModeReq> CREATOR = null;
    public static final AVMode DEFAULT_MODE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _mode_value;

    @WireField(adapter = "net.ihago.ktv.api.biz.SwitchAVModeReq$AVMode#ADAPTER", tag = 1)
    public final AVMode mode;

    public static final enum AVMode extends Enum<AVMode> implements WireEnum {
        private static final /* synthetic */ AVMode[] $VALUES = null;
        public static final ProtoAdapter<AVMode> ADAPTER = null;
        public static final AVMode AVMode_Audio = null;
        public static final AVMode AVMode_Video = null;
        public static final AVMode UNRECOGNIZED = null;
        private final int value;

        static {
            AVMode r0 = new AVMode("AVMode_Audio", 0, 0);
            AVMode_Audio = r0;
            AVMode r1 = new AVMode("AVMode_Video", 1, 1);
            AVMode_Video = r1;
            AVMode r3 = new AVMode("UNRECOGNIZED", 2, -1);
            UNRECOGNIZED = r3;
            $VALUES = new AVMode[]{r0, r1, r3};
            ADAPTER = ProtoAdapter.newEnumAdapter(AVMode.class);
        }

        private AVMode(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static AVMode fromValue(int r1) {
            if (r1 == 0) goto L10;
            if (r1 == 1) goto L8;
            return UNRECOGNIZED;
        L8:
            return AVMode_Video;
        L10:
            return AVMode_Audio;
        }

        public static AVMode valueOf(String r1) {
            return (AVMode) Enum.valueOf(AVMode.class, r1);
        }

        public static AVMode[] values() {
            return (AVMode[]) $VALUES.clone();
        }

        @Override // com.squareup.wire.WireEnum
        public int getValue() {
            return this.value;
        }
    }

    public static final class Builder extends Message.Builder<SwitchAVModeReq, Builder> {
        private int _mode_value;
        public AVMode mode;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._mode_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SwitchAVModeReq build() {
            return new SwitchAVModeReq(this.mode, this._mode_value, super.buildUnknownFields());
        }

        public Builder mode(AVMode r2) {
            this.mode = r2;
            if (r2 == AVMode.UNRECOGNIZED) goto L5;
            this._mode_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<SwitchAVModeReq> r0 = ProtoAdapter.newMessageAdapter(SwitchAVModeReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_MODE = AVMode.AVMode_Audio;
    }

    public SwitchAVModeReq(AVMode r2, int r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public SwitchAVModeReq(AVMode r2, int r3, ByteString r4) {
        super(ADAPTER, r4);
        DEFAULT_MODE.getValue();
        this.mode = r2;
        this._mode_value = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SwitchAVModeReq) == true) goto L8;
        return false;
    L8:
        SwitchAVModeReq r6 = (SwitchAVModeReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.mode, r6.mode) == false) goto L15;
        if (Internal.equals(Integer.valueOf(this._mode_value), Integer.valueOf(r6._mode_value)) == false) goto L15;
        return true;
    }

    public final int getModeValue() {
        return this._mode_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        AVMode r2 = this.mode;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this._mode_value;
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
        r0.mode = this.mode;
        Builder.access$002(r0, this._mode_value);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
