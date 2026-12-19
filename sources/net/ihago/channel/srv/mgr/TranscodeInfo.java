package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class TranscodeInfo extends AndroidMessage<TranscodeInfo, Builder> {
    public static final ProtoAdapter<TranscodeInfo> ADAPTER = null;
    public static final Parcelable.Creator<TranscodeInfo> CREATOR = null;
    public static final String DEFAULT_STREAM_ID = "";
    public static final TranscodeMiddleground DEFAULT_TRANSCODE_MIDDLEGROUND_MODE = null;
    public static final Integer DEFAULT_TRANSCODE_MIDDLEGROUND_MODE_V2 = null;
    public static final TranscodeMode DEFAULT_TRANSCODE_MODE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _transcode_middleground_mode_value;
    private int _transcode_mode_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String stream_id;

    @WireField(adapter = "net.ihago.channel.srv.mgr.TranscodeMiddleground#ADAPTER", tag = 4)
    public final TranscodeMiddleground transcode_middleground_mode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer transcode_middleground_mode_v2;

    @WireField(adapter = "net.ihago.channel.srv.mgr.TranscodeMode#ADAPTER", tag = 1)
    public final TranscodeMode transcode_mode;

    @WireField(adapter = "net.ihago.channel.srv.mgr.TranscodeParameter#ADAPTER", tag = 3)
    public final TranscodeParameter transcode_param;

    public static final class Builder extends Message.Builder<TranscodeInfo, Builder> {
        private int _transcode_middleground_mode_value;
        private int _transcode_mode_value;
        public String stream_id;
        public TranscodeMiddleground transcode_middleground_mode;
        public int transcode_middleground_mode_v2;
        public TranscodeMode transcode_mode;
        public TranscodeParameter transcode_param;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._transcode_mode_value = r1;
            return r1;
        }

        static /* synthetic */ int access$102(Builder r0, int r1) {
            r0._transcode_middleground_mode_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TranscodeInfo build() {
            return new TranscodeInfo(this.transcode_mode, this._transcode_mode_value, this.stream_id, this.transcode_param, this.transcode_middleground_mode, this._transcode_middleground_mode_value, Integer.valueOf(this.transcode_middleground_mode_v2), super.buildUnknownFields());
        }

        public Builder stream_id(String r1) {
            this.stream_id = r1;
            return this;
        }

        public Builder transcode_middleground_mode(TranscodeMiddleground r2) {
            this.transcode_middleground_mode = r2;
            if (r2 == TranscodeMiddleground.UNRECOGNIZED) goto L5;
            this._transcode_middleground_mode_value = r2.getValue();
        L5:
            return this;
        }

        public Builder transcode_middleground_mode_v2(Integer r1) {
            this.transcode_middleground_mode_v2 = r1.intValue();
            return this;
        }

        public Builder transcode_mode(TranscodeMode r2) {
            this.transcode_mode = r2;
            if (r2 == TranscodeMode.UNRECOGNIZED) goto L5;
            this._transcode_mode_value = r2.getValue();
        L5:
            return this;
        }

        public Builder transcode_param(TranscodeParameter r1) {
            this.transcode_param = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<TranscodeInfo> r0 = ProtoAdapter.newMessageAdapter(TranscodeInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TRANSCODE_MODE = TranscodeMode.TRANSCODE_MODE_LD;
        DEFAULT_TRANSCODE_MIDDLEGROUND_MODE = TranscodeMiddleground.TRANSCODE_MODE_0P;
        DEFAULT_TRANSCODE_MIDDLEGROUND_MODE_V2 = 0;
    }

    public TranscodeInfo(TranscodeMode r10, int r11, String r12, TranscodeParameter r13, TranscodeMiddleground r14, int r15, Integer r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public TranscodeInfo(TranscodeMode r2, int r3, String r4, TranscodeParameter r5, TranscodeMiddleground r6, int r7, Integer r8, ByteString r9) {
        super(ADAPTER, r9);
        this._transcode_mode_value = DEFAULT_TRANSCODE_MODE.getValue();
        DEFAULT_TRANSCODE_MIDDLEGROUND_MODE.getValue();
        this.transcode_mode = r2;
        this._transcode_mode_value = r3;
        this.stream_id = r4;
        this.transcode_param = r5;
        this.transcode_middleground_mode = r6;
        this._transcode_middleground_mode_value = r7;
        this.transcode_middleground_mode_v2 = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TranscodeInfo) == true) goto L8;
        return false;
    L8:
        TranscodeInfo r6 = (TranscodeInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.transcode_mode, r6.transcode_mode) == false) goto L25;
        if (Internal.equals(Integer.valueOf(this._transcode_mode_value), Integer.valueOf(r6._transcode_mode_value)) == false) goto L25;
        if (Internal.equals(this.stream_id, r6.stream_id) == false) goto L25;
        if (Internal.equals(this.transcode_param, r6.transcode_param) == false) goto L25;
        if (Internal.equals(this.transcode_middleground_mode, r6.transcode_middleground_mode) == false) goto L25;
        if (Internal.equals(Integer.valueOf(this._transcode_middleground_mode_value), Integer.valueOf(r6._transcode_middleground_mode_value)) == false) goto L25;
        if (Internal.equals(this.transcode_middleground_mode_v2, r6.transcode_middleground_mode_v2) == false) goto L25;
        return true;
    }

    public final int getTranscode_middleground_modeValue() {
        return this._transcode_middleground_mode_value;
    }

    public final int getTranscode_modeValue() {
        return this._transcode_mode_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        TranscodeMode r2 = this.transcode_mode;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this._transcode_mode_value) * 37;
        String r6 = this.stream_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        TranscodeParameter r9 = this.transcode_param;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        TranscodeMiddleground r12 = this.transcode_middleground_mode;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (((r11 + r13) * 37) + this._transcode_middleground_mode_value) * 37;
        Integer r15 = this.transcode_middleground_mode_v2;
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
        r0.transcode_mode = this.transcode_mode;
        Builder.access$002(r0, this._transcode_mode_value);
        r0.stream_id = this.stream_id;
        r0.transcode_param = this.transcode_param;
        r0.transcode_middleground_mode = this.transcode_middleground_mode;
        Builder.access$102(r0, this._transcode_middleground_mode_value);
        r0.transcode_middleground_mode_v2 = this.transcode_middleground_mode_v2.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
