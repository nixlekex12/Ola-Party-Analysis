package com.google.firebase.encoders;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public interface ObjectEncoderContext {
    @NonNull
    ObjectEncoderContext add(@NonNull FieldDescriptor r1, double r2) throws IOException;

    @NonNull
    ObjectEncoderContext add(@NonNull FieldDescriptor r1, float r2) throws IOException;

    @NonNull
    ObjectEncoderContext add(@NonNull FieldDescriptor r1, int r2) throws IOException;

    @NonNull
    ObjectEncoderContext add(@NonNull FieldDescriptor r1, long r2) throws IOException;

    @NonNull
    ObjectEncoderContext add(@NonNull FieldDescriptor r1, @Nullable Object r2) throws IOException;

    @NonNull
    ObjectEncoderContext add(@NonNull FieldDescriptor r1, boolean r2) throws IOException;

    @NonNull
    @Deprecated
    ObjectEncoderContext add(@NonNull String r1, double r2) throws IOException;

    @NonNull
    @Deprecated
    ObjectEncoderContext add(@NonNull String r1, int r2) throws IOException;

    @NonNull
    @Deprecated
    ObjectEncoderContext add(@NonNull String r1, long r2) throws IOException;

    @NonNull
    @Deprecated
    ObjectEncoderContext add(@NonNull String r1, @Nullable Object r2) throws IOException;

    @NonNull
    @Deprecated
    ObjectEncoderContext add(@NonNull String r1, boolean r2) throws IOException;

    @NonNull
    ObjectEncoderContext inline(@Nullable Object r1) throws IOException;

    @NonNull
    ObjectEncoderContext nested(@NonNull FieldDescriptor r1) throws IOException;

    @NonNull
    ObjectEncoderContext nested(@NonNull String r1) throws IOException;
}
