package net.ihago.ktv.api.biz;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class KaraokeStartSingReq extends AndroidMessage<KaraokeStartSingReq, Builder> {
    public static final ProtoAdapter<KaraokeStartSingReq> ADAPTER = null;
    public static final Parcelable.Creator<KaraokeStartSingReq> CREATOR = null;
    public static final SwitchAVModeReq.AVMode DEFAULT_MODE = null;
    public static final String DEFAULT_SONG_ID = "";
    public static final String DEFAULT_STREAM_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _mode_value;

    @WireField(adapter = "net.ihago.ktv.api.biz.SwitchAVModeReq$AVMode#ADAPTER", tag = 3)
    public final SwitchAVModeReq.AVMode mode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String song_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String stream_id;

    public static final class Builder extends Message.Builder<KaraokeStartSingReq, Builder> {
        private int _mode_value;
        public SwitchAVModeReq.AVMode mode;
        public String song_id;
        public String stream_id;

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
        public KaraokeStartSingReq build() {
            return new KaraokeStartSingReq(this.song_id, this.stream_id, this.mode, this._mode_value, super.buildUnknownFields());
        }

        public Builder mode(SwitchAVModeReq.AVMode r2) {
            this.mode = r2;
            if (r2 == SwitchAVModeReq.AVMode.UNRECOGNIZED) goto L5;
            this._mode_value = r2.getValue();
        L5:
            return this;
        }

        public Builder song_id(String r1) {
            this.song_id = r1;
            return this;
        }

        public Builder stream_id(String r1) {
            this.stream_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<KaraokeStartSingReq> r0 = ProtoAdapter.newMessageAdapter(KaraokeStartSingReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_MODE = SwitchAVModeReq.AVMode.AVMode_Audio;
    }

    public KaraokeStartSingReq(String r7, String r8, SwitchAVModeReq.AVMode r9, int r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public KaraokeStartSingReq(String r2, String r3, SwitchAVModeReq.AVMode r4, int r5, ByteString r6) {
        super(ADAPTER, r6);
        DEFAULT_MODE.getValue();
        this.song_id = r2;
        this.stream_id = r3;
        this.mode = r4;
        this._mode_value = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof KaraokeStartSingReq) == true) goto L8;
        return false;
    L8:
        KaraokeStartSingReq r6 = (KaraokeStartSingReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.song_id, r6.song_id) == false) goto L19;
        if (Internal.equals(this.stream_id, r6.stream_id) == false) goto L19;
        if (Internal.equals(this.mode, r6.mode) == false) goto L19;
        if (Internal.equals(Integer.valueOf(this._mode_value), Integer.valueOf(r6._mode_value)) == false) goto L19;
        return true;
    }

    public final int getModeValue() {
        return this._mode_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.song_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.stream_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        SwitchAVModeReq.AVMode r9 = this.mode;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((r8 + r3) * 37) + this._mode_value;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.song_id = this.song_id;
        r0.stream_id = this.stream_id;
        r0.mode = this.mode;
        Builder.access$002(r0, this._mode_value);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
