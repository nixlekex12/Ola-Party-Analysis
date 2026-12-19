package com.google.firebase.encoders;

import androidx.annotation.NonNull;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
interface Encoder<TValue, TContext> {
    void encode(@NonNull TValue r1, @NonNull TContext r2) throws IOException;
}
