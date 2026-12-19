package com.squareup.picasso;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes4.dex */
class GetAction extends Action<Void> {
    GetAction(Picasso r12, Request r13, int r14, int r15, Object r16, String r17) {
        super(r12, null, r13, r14, r15, 0, null, r17, r16, false);
    }

    @Override // com.squareup.picasso.Action
    void complete(Bitmap r1, Picasso.LoadedFrom r2) {
    }

    @Override // com.squareup.picasso.Action
    public void error(Exception r1) {
    }
}
