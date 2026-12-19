package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes4.dex */
final class TargetAction extends Action<Target> {
    TargetAction(Picasso r12, Target r13, Request r14, int r15, int r16, Drawable r17, String r18, Object r19, int r20) {
        super(r12, r13, r14, r15, r16, r20, r17, r18, r19, false);
    }

    @Override // com.squareup.picasso.Action
    void complete(Bitmap r2, Picasso.LoadedFrom r3) {
        if (r2 == null) goto L12;
        Target r0 = getTarget();
        if (r0 == null) goto L10;
        r0.onBitmapLoaded(r2, r3);
        if (r2.isRecycled() == true) goto L9;
        return;
    L9:
        throw new IllegalStateException("Target callback must not recycle bitmap!");
    L10:
        return;
    L12:
        throw new AssertionError(String.format("Attempted to complete action with no result!\n%s", new Object[]{this}));
    }

    @Override // com.squareup.picasso.Action
    void error(Exception r4) {
        Target r0 = getTarget();
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.errorResId == 0) goto L7;
        Drawable r1 = this.picasso.context.getResources().getDrawable(this.errorResId);
    L8:
        r0.onBitmapFailed(r4, r1);
        return;
    L7:
        r1 = this.errorDrawable;
        goto L8
    }
}
