package com.google.android.gms.common.server.response;

import androidx.annotation.Nullable;
import java.io.BufferedReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
final class zaa implements zai {
    zaa() {
    }

    @Override // com.google.android.gms.common.server.response.zai
    @Nullable
    public final /* synthetic */ Object zaa(FastParser r1, BufferedReader r2) throws FastParser.ParseException, IOException {
        return Integer.valueOf(FastParser.zac(r1, r2));
    }
}
