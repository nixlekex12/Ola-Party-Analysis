package com.opensource.svgaplayer.proto;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class MovieParams extends AndroidMessage<MovieParams, Builder> {
    public static final ProtoAdapter<MovieParams> ADAPTER = null;
    public static final Parcelable.Creator<MovieParams> CREATOR = null;
    public static final Integer DEFAULT_FPS = null;
    public static final Integer DEFAULT_FRAMES = null;
    public static final Float DEFAULT_VIEWBOXHEIGHT = null;
    public static final Float DEFAULT_VIEWBOXWIDTH = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", returnDefaultValue = false, tag = 3)
    public final Integer fps;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", returnDefaultValue = false, tag = 4)
    public final Integer frames;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", returnDefaultValue = false, tag = 2)
    public final Float viewBoxHeight;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", returnDefaultValue = false, tag = 1)
    public final Float viewBoxWidth;

    public static final class Builder extends Message.Builder<MovieParams, Builder> {
        public int fps;
        public int frames;
        public float viewBoxHeight;
        public float viewBoxWidth;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public MovieParams build() {
            return new MovieParams(Float.valueOf(this.viewBoxWidth), Float.valueOf(this.viewBoxHeight), Integer.valueOf(this.fps), Integer.valueOf(this.frames), super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        public Builder fps(Integer r1) {
            this.fps = r1.intValue();
            return this;
        }

        public Builder frames(Integer r1) {
            this.frames = r1.intValue();
            return this;
        }

        public Builder viewBoxHeight(Float r1) {
            this.viewBoxHeight = r1.floatValue();
            return this;
        }

        public Builder viewBoxWidth(Float r1) {
            this.viewBoxWidth = r1.floatValue();
            return this;
        }
    }

    static {
        ProtoAdapter<MovieParams> r0 = ProtoAdapter.newMessageAdapter(MovieParams.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Float r1 = Float.valueOf(0.0f);
        DEFAULT_VIEWBOXWIDTH = r1;
        DEFAULT_VIEWBOXHEIGHT = r1;
        DEFAULT_FPS = 0;
        DEFAULT_FRAMES = 0;
    }

    public MovieParams(Float r7, Float r8, Integer r9, Integer r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public MovieParams(Float r2, Float r3, Integer r4, Integer r5, ByteString r6) {
        super(ADAPTER, r6);
        this.viewBoxWidth = r2;
        this.viewBoxHeight = r3;
        this.fps = r4;
        this.frames = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MovieParams) == true) goto L8;
        return false;
    L8:
        MovieParams r6 = (MovieParams) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.viewBoxWidth, r6.viewBoxWidth) == false) goto L19;
        if (Internal.equals(this.viewBoxHeight, r6.viewBoxHeight) == false) goto L19;
        if (Internal.equals(this.fps, r6.fps) == false) goto L19;
        if (Internal.equals(this.frames, r6.frames) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Float r2 = this.viewBoxWidth;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Float r6 = this.viewBoxHeight;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.fps;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.frames;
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
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.viewBoxWidth = this.viewBoxWidth.floatValue();
        r0.viewBoxHeight = this.viewBoxHeight.floatValue();
        r0.fps = this.fps.intValue();
        r0.frames = this.frames.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }
}
