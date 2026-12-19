package com.opensource.svgaplayer.proto;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class SpriteEntity extends AndroidMessage<SpriteEntity, Builder> {
    public static final ProtoAdapter<SpriteEntity> ADAPTER = null;
    public static final Parcelable.Creator<SpriteEntity> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.opensource.svgaplayer.proto.FrameEntity#ADAPTER", label = WireField.Label.REPEATED, returnDefaultValue = false, tag = 2)
    public final List<FrameEntity> frames;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", returnDefaultValue = false, tag = 1)
    public final String imageKey;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", returnDefaultValue = false, tag = 3)
    public final String matteKey;

    public static final class Builder extends Message.Builder<SpriteEntity, Builder> {
        public List<FrameEntity> frames;
        public String imageKey;
        public String matteKey;

        public Builder() {
            this.frames = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public SpriteEntity build() {
            return new SpriteEntity(this.imageKey, this.frames, this.matteKey, super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        public Builder frames(List<FrameEntity> r1) {
            Internal.checkElementsNotNull(r1);
            this.frames = r1;
            return this;
        }

        public Builder imageKey(String r1) {
            this.imageKey = r1;
            return this;
        }

        public Builder matteKey(String r1) {
            this.matteKey = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SpriteEntity> r0 = ProtoAdapter.newMessageAdapter(SpriteEntity.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public SpriteEntity(String r2, List<FrameEntity> r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public SpriteEntity(String r2, List<FrameEntity> r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.imageKey = r2;
        this.frames = Internal.immutableCopyOf("frames", r3);
        this.matteKey = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SpriteEntity) == true) goto L8;
        return false;
    L8:
        SpriteEntity r6 = (SpriteEntity) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.imageKey, r6.imageKey) == false) goto L17;
        if (this.frames.equals(r6.frames) == false) goto L17;
        if (Internal.equals(this.matteKey, r6.matteKey) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.imageKey;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.frames.hashCode()) * 37;
        String r6 = this.matteKey;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.imageKey = this.imageKey;
        r0.frames = Internal.copyOf(this.frames);
        r0.matteKey = this.matteKey;
        r0.addUnknownFields(unknownFields());
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }
}
