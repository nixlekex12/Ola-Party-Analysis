package com.google.android.gms.common.data;

import android.content.ContentValues;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
final class zab extends DataHolder.Builder {
    zab(String[] r1, String r2) {
        super(r1, null, null);
    }

    @Override // com.google.android.gms.common.data.DataHolder.Builder
    public final DataHolder.Builder withRow(ContentValues r2) {
        throw new UnsupportedOperationException("Cannot add data to empty builder");
    }

    @Override // com.google.android.gms.common.data.DataHolder.Builder
    public final DataHolder.Builder zaa(HashMap r2) {
        throw new UnsupportedOperationException("Cannot add data to empty builder");
    }
}
