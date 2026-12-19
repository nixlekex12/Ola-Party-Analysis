package com.google.android.gms.common.api;

/* JADX INFO: loaded from: classes2.dex */
final class zab implements PendingResult.StatusListener {
    final /* synthetic */ Batch zaa;

    zab(Batch r1) {
        this.zaa = r1;
    }

    @Override // com.google.android.gms.common.api.PendingResult.StatusListener
    public final void onComplete(Status r5) {
        Object r0 = Batch.zab(this.zaa);
        monitor-enter(r0);
    L26:
        th = move-exception;
        throw th;
    L5:
        if (this.zaa.isCanceled() == false) goto L9;
        monitor-exit(r0);     // Catch: Throwable -> L26
        return;
    L9:
        if (r5.isCanceled() == false) goto L12;
        Batch.zad(this.zaa, true);     // Catch: Throwable -> L26
    L14:
        Batch r6 = this.zaa;     // Catch: Throwable -> L26
        Batch.zae(r6, Batch.zaa(r6) - 1);     // Catch: Throwable -> L26
        Batch r7 = this.zaa;     // Catch: Throwable -> L26
        if (Batch.zaa(r7) == 0) goto L17;
    L24:
        monitor-exit(r0);     // Catch: Throwable -> L26
        return;
    L17:
        if (Batch.zah(r7) == false) goto L20;
        Batch.zaf(r7);     // Catch: Throwable -> L26
        goto L24
    L20:
        if (Batch.zag(r7) == false) goto L22;
        Status r8 = new Status(13);     // Catch: Throwable -> L26
    L23:
        Batch r1 = this.zaa;     // Catch: Throwable -> L26
        r1.setResult(new BatchResult(r8, Batch.zai(r1)));     // Catch: Throwable -> L26
        goto L24
    L22:
        r8 = Status.RESULT_SUCCESS;     // Catch: Throwable -> L26
        goto L23
    L12:
        if (r5.isSuccess() == true) goto L14;
        Batch.zac(this.zaa, true);     // Catch: Throwable -> L26
        goto L14
    }
}
