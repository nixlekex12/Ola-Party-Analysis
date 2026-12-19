package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class TranscodeParameter extends AndroidMessage<TranscodeParameter, Builder> {
    public static final ProtoAdapter<TranscodeParameter> ADAPTER = null;
    public static final Parcelable.Creator<TranscodeParameter> CREATOR = null;
    public static final Integer DEFAULT_FPS = null;
    public static final Integer DEFAULT_HEIGHT = null;
    public static final Integer DEFAULT_VIDEO_BITRATE_KBPS = null;
    public static final Integer DEFAULT_WIDTH = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer fps;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer height;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer video_bitrate_kbps;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer width;

    public static final class Builder extends Message.Builder<TranscodeParameter, Builder> {
        public int fps;
        public int height;
        public int video_bitrate_kbps;
        public int width;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TranscodeParameter build() {
            return new TranscodeParameter(Integer.valueOf(this.fps), Integer.valueOf(this.video_bitrate_kbps), Integer.valueOf(this.height), Integer.valueOf(this.width), super.buildUnknownFields());
        }

        public Builder fps(Integer r1) {
            this.fps = r1.intValue();
            return this;
        }

        public Builder height(Integer r1) {
            this.height = r1.intValue();
            return this;
        }

        public Builder video_bitrate_kbps(Integer r1) {
            this.video_bitrate_kbps = r1.intValue();
            return this;
        }

        public Builder width(Integer r1) {
            this.width = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<TranscodeParameter> r0 = ProtoAdapter.newMessageAdapter(TranscodeParameter.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_FPS = 0;
        DEFAULT_VIDEO_BITRATE_KBPS = 0;
        DEFAULT_HEIGHT = 0;
        DEFAULT_WIDTH = 0;
    }

    public TranscodeParameter(Integer r7, Integer r8, Integer r9, Integer r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public TranscodeParameter(Integer r2, Integer r3, Integer r4, Integer r5, ByteString r6) {
        super(ADAPTER, r6);
        this.fps = r2;
        this.video_bitrate_kbps = r3;
        this.height = r4;
        this.width = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TranscodeParameter) == true) goto L8;
        return false;
    L8:
        TranscodeParameter r6 = (TranscodeParameter) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.fps, r6.fps) == false) goto L19;
        if (Internal.equals(this.video_bitrate_kbps, r6.video_bitrate_kbps) == false) goto L19;
        if (Internal.equals(this.height, r6.height) == false) goto L19;
        if (Internal.equals(this.width, r6.width) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.fps;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.video_bitrate_kbps;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.height;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.width;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.fps = this.fps.intValue();
        r0.video_bitrate_kbps = this.video_bitrate_kbps.intValue();
        r0.height = this.height.intValue();
        r0.width = this.width.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
