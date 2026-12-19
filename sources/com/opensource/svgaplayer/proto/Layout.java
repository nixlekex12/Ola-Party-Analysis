package com.opensource.svgaplayer.proto;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class Layout extends AndroidMessage<Layout, Builder> {
    public static final ProtoAdapter<Layout> ADAPTER = null;
    public static final Parcelable.Creator<Layout> CREATOR = null;
    public static final Float DEFAULT_HEIGHT = null;
    public static final Float DEFAULT_WIDTH = null;
    public static final Float DEFAULT_X = null;
    public static final Float DEFAULT_Y = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", returnDefaultValue = false, tag = 4)
    public final Float height;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", returnDefaultValue = false, tag = 3)
    public final Float width;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", returnDefaultValue = false, tag = 1)
    public final Float x;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", returnDefaultValue = false, tag = 2)
    public final Float y;

    public static final class Builder extends Message.Builder<Layout, Builder> {
        public float height;
        public float width;
        public float x;
        public float y;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public Layout build() {
            return new Layout(Float.valueOf(this.x), Float.valueOf(this.y), Float.valueOf(this.width), Float.valueOf(this.height), super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        public Builder height(Float r1) {
            this.height = r1.floatValue();
            return this;
        }

        public Builder width(Float r1) {
            this.width = r1.floatValue();
            return this;
        }

        public Builder x(Float r1) {
            this.x = r1.floatValue();
            return this;
        }

        public Builder y(Float r1) {
            this.y = r1.floatValue();
            return this;
        }
    }

    static {
        ProtoAdapter<Layout> r0 = ProtoAdapter.newMessageAdapter(Layout.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Float r1 = Float.valueOf(0.0f);
        DEFAULT_X = r1;
        DEFAULT_Y = r1;
        DEFAULT_WIDTH = r1;
        DEFAULT_HEIGHT = r1;
    }

    public Layout(Float r7, Float r8, Float r9, Float r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public Layout(Float r2, Float r3, Float r4, Float r5, ByteString r6) {
        super(ADAPTER, r6);
        this.x = r2;
        this.y = r3;
        this.width = r4;
        this.height = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Layout) == true) goto L8;
        return false;
    L8:
        Layout r6 = (Layout) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.x, r6.x) == false) goto L19;
        if (Internal.equals(this.y, r6.y) == false) goto L19;
        if (Internal.equals(this.width, r6.width) == false) goto L19;
        if (Internal.equals(this.height, r6.height) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Float r2 = this.x;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Float r6 = this.y;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Float r9 = this.width;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Float r12 = this.height;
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
        r0.x = this.x.floatValue();
        r0.y = this.y.floatValue();
        r0.width = this.width.floatValue();
        r0.height = this.height.floatValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }
}
