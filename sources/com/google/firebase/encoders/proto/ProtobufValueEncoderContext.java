package com.google.firebase.encoders.proto;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.encoders.EncodingException;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ValueEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
class ProtobufValueEncoderContext implements ValueEncoderContext {
    private boolean encoded;
    private FieldDescriptor field;
    private final ProtobufDataEncoderContext objEncoderCtx;
    private boolean skipDefault;

    ProtobufValueEncoderContext(ProtobufDataEncoderContext r1) {
        this.objEncoderCtx = r1;
    }

    private void checkNotUsed() {
        if (this.encoded == true) goto L7;
        this.encoded = true;
        return;
    L7:
        throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    @NonNull
    public ValueEncoderContext add(double r4) throws IOException {
        checkNotUsed();
        this.objEncoderCtx.add(this.field, r4, this.skipDefault);
        return this;
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    @NonNull
    public ValueEncoderContext add(float r4) throws IOException {
        checkNotUsed();
        this.objEncoderCtx.add(this.field, r4, this.skipDefault);
        return this;
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    @NonNull
    public ValueEncoderContext add(int r4) throws IOException {
        checkNotUsed();
        this.objEncoderCtx.add(this.field, r4, this.skipDefault);
        return this;
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    @NonNull
    public ValueEncoderContext add(long r4) throws IOException {
        checkNotUsed();
        this.objEncoderCtx.add(this.field, r4, this.skipDefault);
        return this;
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    @NonNull
    public ValueEncoderContext add(@Nullable String r4) throws IOException {
        checkNotUsed();
        this.objEncoderCtx.add(this.field, r4, this.skipDefault);
        return this;
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    @NonNull
    public ValueEncoderContext add(boolean r4) throws IOException {
        checkNotUsed();
        this.objEncoderCtx.add(this.field, r4, this.skipDefault);
        return this;
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    @NonNull
    public ValueEncoderContext add(@NonNull byte[] r4) throws IOException {
        checkNotUsed();
        this.objEncoderCtx.add(this.field, r4, this.skipDefault);
        return this;
    }

    void resetContext(FieldDescriptor r2, boolean r3) {
        this.encoded = false;
        this.field = r2;
        this.skipDefault = r3;
    }
}
