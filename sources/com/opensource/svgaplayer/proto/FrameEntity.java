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
public final class FrameEntity extends AndroidMessage<FrameEntity, Builder> {
    public static final ProtoAdapter<FrameEntity> ADAPTER = null;
    public static final Parcelable.Creator<FrameEntity> CREATOR = null;
    public static final Float DEFAULT_ALPHA = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", returnDefaultValue = false, tag = 1)
    public final Float alpha;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", returnDefaultValue = false, tag = 4)
    public final String clipPath;

    @WireField(adapter = "com.opensource.svgaplayer.proto.Layout#ADAPTER", returnDefaultValue = false, tag = 2)
    public final Layout layout;

    @WireField(adapter = "com.opensource.svgaplayer.proto.ShapeEntity#ADAPTER", label = WireField.Label.REPEATED, returnDefaultValue = false, tag = 5)
    public final List<ShapeEntity> shapes;

    @WireField(adapter = "com.opensource.svgaplayer.proto.Transform#ADAPTER", returnDefaultValue = false, tag = 3)
    public final Transform transform;

    public static final class Builder extends Message.Builder<FrameEntity, Builder> {
        public float alpha;
        public String clipPath;
        public Layout layout;
        public List<ShapeEntity> shapes;
        public Transform transform;

        public Builder() {
            this.shapes = Internal.newMutableList();
        }

        public Builder alpha(Float r1) {
            this.alpha = r1.floatValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public FrameEntity build() {
            return new FrameEntity(Float.valueOf(this.alpha), this.layout, this.transform, this.clipPath, this.shapes, super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        public Builder clipPath(String r1) {
            this.clipPath = r1;
            return this;
        }

        public Builder layout(Layout r1) {
            this.layout = r1;
            return this;
        }

        public Builder shapes(List<ShapeEntity> r1) {
            Internal.checkElementsNotNull(r1);
            this.shapes = r1;
            return this;
        }

        public Builder transform(Transform r1) {
            this.transform = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<FrameEntity> r0 = ProtoAdapter.newMessageAdapter(FrameEntity.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ALPHA = Float.valueOf(0.0f);
    }

    public FrameEntity(Float r8, Layout r9, Transform r10, String r11, List<ShapeEntity> r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public FrameEntity(Float r2, Layout r3, Transform r4, String r5, List<ShapeEntity> r6, ByteString r7) {
        super(ADAPTER, r7);
        this.alpha = r2;
        this.layout = r3;
        this.transform = r4;
        this.clipPath = r5;
        this.shapes = Internal.immutableCopyOf("shapes", r6);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FrameEntity) == true) goto L8;
        return false;
    L8:
        FrameEntity r6 = (FrameEntity) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.alpha, r6.alpha) == false) goto L21;
        if (Internal.equals(this.layout, r6.layout) == false) goto L21;
        if (Internal.equals(this.transform, r6.transform) == false) goto L21;
        if (Internal.equals(this.clipPath, r6.clipPath) == false) goto L21;
        if (this.shapes.equals(r6.shapes) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Float r2 = this.alpha;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Layout r6 = this.layout;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Transform r9 = this.transform;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.clipPath;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = ((r11 + r3) * 37) + this.shapes.hashCode();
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
        r0.alpha = this.alpha.floatValue();
        r0.layout = this.layout;
        r0.transform = this.transform;
        r0.clipPath = this.clipPath;
        r0.shapes = Internal.copyOf(this.shapes);
        r0.addUnknownFields(unknownFields());
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }
}
