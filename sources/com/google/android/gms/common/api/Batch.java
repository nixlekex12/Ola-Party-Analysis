package com.google.android.gms.common.api;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class Batch extends BasePendingResult<BatchResult> {
    private int zae;
    private boolean zaf;
    private boolean zag;
    private final PendingResult[] zah;
    private final Object zai;

    public static final class Builder {
        private final List zaa;
        private final GoogleApiClient zab;

        public Builder(@NonNull GoogleApiClient r2) {
            this.zaa = new ArrayList();
            this.zab = r2;
        }

        @NonNull
        @ResultIgnorabilityUnspecified
        public <R extends Result> BatchResultToken<R> add(@NonNull PendingResult<R> r3) {
            BatchResultToken<R> r0 = new BatchResultToken(this.zaa.size());
            this.zaa.add(r3);
            return r0;
        }

        @NonNull
        public Batch build() {
            return new Batch(this.zaa, this.zab, null);
        }
    }

    /* synthetic */ Batch(List r2, GoogleApiClient r3, zac r4) {
        super(r3);
        this.zai = new Object();
        int r5 = r2.size();
        this.zae = r5;
        PendingResult[] r6 = new PendingResult[r5];
        this.zah = r6;
        if (r2.isEmpty() == true) goto L9;
        int r7 = 0;
    L6:
        if (r7 >= r2.size()) goto L8;
        PendingResult r8 = (PendingResult) r2.get(r7);
        this.zah[r7] = r8;
        r8.addStatusListener(new zab(this));
        r7 = r7 + 1;
        goto L6
    L8:
        return;
    L9:
        setResult(new BatchResult(Status.RESULT_SUCCESS, r6));
    }

    static /* bridge */ /* synthetic */ int zaa(Batch r0) {
        return r0.zae;
    }

    static /* bridge */ /* synthetic */ Object zab(Batch r0) {
        return r0.zai;
    }

    static /* bridge */ /* synthetic */ void zac(Batch r0, boolean r1) {
        r0.zaf = true;
    }

    static /* bridge */ /* synthetic */ void zad(Batch r0, boolean r1) {
        r0.zag = true;
    }

    static /* bridge */ /* synthetic */ void zae(Batch r0, int r1) {
        r0.zae = r1;
    }

    static /* synthetic */ void zaf(Batch r0) {
        super.cancel();
    }

    static /* bridge */ /* synthetic */ boolean zag(Batch r0) {
        return r0.zaf;
    }

    static /* bridge */ /* synthetic */ boolean zah(Batch r0) {
        return r0.zag;
    }

    static /* bridge */ /* synthetic */ PendingResult[] zai(Batch r0) {
        return r0.zah;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, com.google.android.gms.common.api.PendingResult
    public void cancel() {
        super.cancel();
        PendingResult[] r0 = this.zah;
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L5;
        r0[r2].cancel();
        r2 = r2 + 1;
        goto L3
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    @NonNull
    public BatchResult createFailedResult(@NonNull Status r3) {
        return new BatchResult(r3, this.zah);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    @NonNull
    public final /* bridge */ /* synthetic */ Result createFailedResult(@NonNull Status r1) {
        return createFailedResult(r1);
    }
}
