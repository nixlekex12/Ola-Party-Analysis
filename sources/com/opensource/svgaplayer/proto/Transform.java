package com.opensource.svgaplayer.proto;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class Transform extends AndroidMessage<Transform, Builder> {
    public static final ProtoAdapter<Transform> ADAPTER = null;
    public static final Parcelable.Creator<Transform> CREATOR = null;
    public static final Float DEFAULT_A = null;
    public static final Float DEFAULT_B = null;
    public static final Float DEFAULT_C = null;
    public static final Float DEFAULT_D = null;
    public static final Float DEFAULT_TX = null;
    public static final Float DEFAULT_TY = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", returnDefaultValue = false, tag = 1)
    public final Float a;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", returnDefaultValue = false, tag = 2)
    public final Float b;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", returnDefaultValue = false, tag = 3)
    public final Float c;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", returnDefaultValue = false, tag = 4)
    public final Float d;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", returnDefaultValue = false, tag = 5)
    public final Float tx;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", returnDefaultValue = false, tag = 6)
    public final Float ty;

    public static final class Builder extends Message.Builder<Transform, Builder> {
        public float a;
        public float b;
        public float c;
        public float d;
        public float tx;
        public float ty;

        public Builder() {
        }

        public Builder a(Float r1) {
            this.a = r1.floatValue();
            return this;
        }

        public Builder b(Float r1) {
            this.b = r1.floatValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public Transform build() {
            return new Transform(Float.valueOf(this.a), Float.valueOf(this.b), Float.valueOf(this.c), Float.valueOf(this.d), Float.valueOf(this.tx), Float.valueOf(this.ty), super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        public Builder c(Float r1) {
            this.c = r1.floatValue();
            return this;
        }

        public Builder d(Float r1) {
            this.d = r1.floatValue();
            return this;
        }

        public Builder tx(Float r1) {
            this.tx = r1.floatValue();
            return this;
        }

        public Builder ty(Float r1) {
            this.ty = r1.floatValue();
            return this;
        }
    }

    static {
        ProtoAdapter<Transform> r0 = ProtoAdapter.newMessageAdapter(Transform.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Float r1 = Float.valueOf(0.0f);
        DEFAULT_A = r1;
        DEFAULT_B = r1;
        DEFAULT_C = r1;
        DEFAULT_D = r1;
        DEFAULT_TX = r1;
        DEFAULT_TY = r1;
    }

    public Transform(Float r9, Float r10, Float r11, Float r12, Float r13, Float r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public Transform(Float r2, Float r3, Float r4, Float r5, Float r6, Float r7, ByteString r8) {
        super(ADAPTER, r8);
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.tx = r6;
        this.ty = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Transform) == true) goto L8;
        return false;
    L8:
        Transform r6 = (Transform) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.a, r6.a) == false) goto L23;
        if (Internal.equals(this.b, r6.b) == false) goto L23;
        if (Internal.equals(this.c, r6.c) == false) goto L23;
        if (Internal.equals(this.d, r6.d) == false) goto L23;
        if (Internal.equals(this.tx, r6.tx) == false) goto L23;
        if (Internal.equals(this.ty, r6.ty) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Float r2 = this.a;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Float r6 = this.b;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Float r9 = this.c;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Float r12 = this.d;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Float r15 = this.tx;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Float r18 = this.ty;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
    L23:
        r16 = 0;
        goto L24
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
    L29:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.a = this.a.floatValue();
        r0.b = this.b.floatValue();
        r0.c = this.c.floatValue();
        r0.d = this.d.floatValue();
        r0.tx = this.tx.floatValue();
        r0.ty = this.ty.floatValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }
}
