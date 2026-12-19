package com.google.firebase.encoders;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public interface ValueEncoderContext {
    @NonNull
    ValueEncoderContext add(double r1) throws IOException;

    @NonNull
    ValueEncoderContext add(float r1) throws IOException;

    @NonNull
    ValueEncoderContext add(int r1) throws IOException;

    @NonNull
    ValueEncoderContext add(long r1) throws IOException;

    @NonNull
    ValueEncoderContext add(@Nullable String r1) throws IOException;

    @NonNull
    ValueEncoderContext add(boolean r1) throws IOException;

    @NonNull
    ValueEncoderContext add(@NonNull byte[] r1) throws IOException;
}
