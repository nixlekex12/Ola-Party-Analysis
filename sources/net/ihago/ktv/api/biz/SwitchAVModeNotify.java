package net.ihago.ktv.api.biz;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SwitchAVModeNotify extends AndroidMessage<SwitchAVModeNotify, Builder> {
    public static final ProtoAdapter<SwitchAVModeNotify> ADAPTER = null;
    public static final Parcelable.Creator<SwitchAVModeNotify> CREATOR = null;
    public static final SwitchAVModeReq.AVMode DEFAULT_MODE = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _mode_value;

    @WireField(adapter = "net.ihago.ktv.api.biz.SwitchAVModeReq$AVMode#ADAPTER", tag = 2)
    public final SwitchAVModeReq.AVMode mode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<SwitchAVModeNotify, Builder> {
        private int _mode_value;
        public SwitchAVModeReq.AVMode mode;
        public long uid;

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
        public SwitchAVModeNotify build() {
            return new SwitchAVModeNotify(Long.valueOf(this.uid), this.mode, this._mode_value, super.buildUnknownFields());
        }

        public Builder mode(SwitchAVModeReq.AVMode r2) {
            this.mode = r2;
            if (r2 == SwitchAVModeReq.AVMode.UNRECOGNIZED) goto L5;
            this._mode_value = r2.getValue();
        L5:
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<SwitchAVModeNotify> r0 = ProtoAdapter.newMessageAdapter(SwitchAVModeNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_MODE = SwitchAVModeReq.AVMode.AVMode_Audio;
    }

    public SwitchAVModeNotify(Long r2, SwitchAVModeReq.AVMode r3, int r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public SwitchAVModeNotify(Long r2, SwitchAVModeReq.AVMode r3, int r4, ByteString r5) {
        super(ADAPTER, r5);
        DEFAULT_MODE.getValue();
        this.uid = r2;
        this.mode = r3;
        this._mode_value = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SwitchAVModeNotify) == true) goto L8;
        return false;
    L8:
        SwitchAVModeNotify r6 = (SwitchAVModeNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L17;
        if (Internal.equals(this.mode, r6.mode) == false) goto L17;
        if (Internal.equals(Integer.valueOf(this._mode_value), Integer.valueOf(r6._mode_value)) == false) goto L17;
        return true;
    }

    public final int getModeValue() {
        return this._mode_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        SwitchAVModeReq.AVMode r6 = this.mode;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this._mode_value;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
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
        r0.mode = this.mode;
        Builder.access$002(r0, this._mode_value);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
