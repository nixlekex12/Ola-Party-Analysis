package com.opensource.svgaplayer.proto;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class AudioEntity extends AndroidMessage<AudioEntity, Builder> {
    public static final ProtoAdapter<AudioEntity> ADAPTER = null;
    public static final Parcelable.Creator<AudioEntity> CREATOR = null;
    public static final Integer DEFAULT_ENDFRAME = null;
    public static final Integer DEFAULT_STARTFRAME = null;
    public static final Integer DEFAULT_STARTTIME = null;
    public static final Integer DEFAULT_TOTALTIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", returnDefaultValue = false, tag = 1)
    public final String audioKey;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", returnDefaultValue = false, tag = 3)
    public final Integer endFrame;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", returnDefaultValue = false, tag = 2)
    public final Integer startFrame;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", returnDefaultValue = false, tag = 4)
    public final Integer startTime;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", returnDefaultValue = false, tag = 5)
    public final Integer totalTime;

    public static final class Builder extends Message.Builder<AudioEntity, Builder> {
        public String audioKey;
        public int endFrame;
        public int startFrame;
        public int startTime;
        public int totalTime;

        public Builder() {
        }

        public Builder audioKey(String r1) {
            this.audioKey = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public AudioEntity build() {
            return new AudioEntity(this.audioKey, Integer.valueOf(this.startFrame), Integer.valueOf(this.endFrame), Integer.valueOf(this.startTime), Integer.valueOf(this.totalTime), super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        public Builder endFrame(Integer r1) {
            this.endFrame = r1.intValue();
            return this;
        }

        public Builder startFrame(Integer r1) {
            this.startFrame = r1.intValue();
            return this;
        }

        public Builder startTime(Integer r1) {
            this.startTime = r1.intValue();
            return this;
        }

        public Builder totalTime(Integer r1) {
            this.totalTime = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<AudioEntity> r0 = ProtoAdapter.newMessageAdapter(AudioEntity.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_STARTFRAME = 0;
        DEFAULT_ENDFRAME = 0;
        DEFAULT_STARTTIME = 0;
        DEFAULT_TOTALTIME = 0;
    }

    public AudioEntity(String r8, Integer r9, Integer r10, Integer r11, Integer r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public AudioEntity(String r2, Integer r3, Integer r4, Integer r5, Integer r6, ByteString r7) {
        super(ADAPTER, r7);
        this.audioKey = r2;
        this.startFrame = r3;
        this.endFrame = r4;
        this.startTime = r5;
        this.totalTime = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AudioEntity) == true) goto L8;
        return false;
    L8:
        AudioEntity r6 = (AudioEntity) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.audioKey, r6.audioKey) == false) goto L21;
        if (Internal.equals(this.startFrame, r6.startFrame) == false) goto L21;
        if (Internal.equals(this.endFrame, r6.endFrame) == false) goto L21;
        if (Internal.equals(this.startTime, r6.startTime) == false) goto L21;
        if (Internal.equals(this.totalTime, r6.totalTime) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.audioKey;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.startFrame;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.endFrame;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.startTime;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.totalTime;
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
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.audioKey = this.audioKey;
        r0.startFrame = this.startFrame.intValue();
        r0.endFrame = this.endFrame.intValue();
        r0.startTime = this.startTime.intValue();
        r0.totalTime = this.totalTime.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }
}
