package com.google.firebase.encoders;

import androidx.annotation.NonNull;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes2.dex */
public interface DataEncoder {
    @NonNull
    String encode(@NonNull Object r1);

    void encode(@NonNull Object r1, @NonNull Writer r2) throws IOException;
}
