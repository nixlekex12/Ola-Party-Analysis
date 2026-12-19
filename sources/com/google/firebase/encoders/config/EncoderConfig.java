package com.google.firebase.encoders.config;

import androidx.annotation.NonNull;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ValueEncoder;
import com.google.firebase.encoders.config.EncoderConfig;

/* JADX INFO: loaded from: classes2.dex */
public interface EncoderConfig<T extends EncoderConfig<T>> {
    @NonNull
    <U> T registerEncoder(@NonNull Class<U> r1, @NonNull ObjectEncoder<? super U> r2);

    @NonNull
    <U> T registerEncoder(@NonNull Class<U> r1, @NonNull ValueEncoder<? super U> r2);
}
