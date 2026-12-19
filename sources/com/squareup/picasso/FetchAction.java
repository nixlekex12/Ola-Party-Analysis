package com.squareup.picasso;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes4.dex */
class FetchAction extends Action<Object> {
    private Callback callback;
    private final Object target;

    FetchAction(Picasso r13, Request r14, int r15, int r16, Object r17, String r18, Callback r19) {
        super(r13, null, r14, r15, r16, 0, null, r18, r17, false);
        this.target = new Object();
        this.callback = r19;
    }

    @Override // com.squareup.picasso.Action
    void cancel() {
        super.cancel();
        this.callback = null;
    }

    @Override // com.squareup.picasso.Action
    void complete(Bitmap r1, Picasso.LoadedFrom r2) {
        Callback r3 = this.callback;
        if (r3 == null) goto L6;
        r3.onSuccess();
        return;
    }

    @Override // com.squareup.picasso.Action
    void error(Exception r2) {
        Callback r0 = this.callback;
        if (r0 == null) goto L6;
        r0.onError(r2);
        return;
    }

    @Override // com.squareup.picasso.Action
    Object getTarget() {
        return this.target;
    }
}
