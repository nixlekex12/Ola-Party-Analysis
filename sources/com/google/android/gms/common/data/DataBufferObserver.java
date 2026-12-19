package com.google.android.gms.common.data;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public interface DataBufferObserver {

    public interface Observable {
        void addObserver(@NonNull DataBufferObserver r1);

        void removeObserver(@NonNull DataBufferObserver r1);
    }

    void onDataChanged();

    void onDataRangeChanged(int r1, int r2);

    void onDataRangeInserted(int r1, int r2);

    void onDataRangeMoved(int r1, int r2, int r3);

    void onDataRangeRemoved(int r1, int r2);
}
