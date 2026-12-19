package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes4.dex */
class ImageViewAction extends Action<ImageView> {
    Callback callback;

    ImageViewAction(Picasso r12, ImageView r13, Request r14, int r15, int r16, int r17, Drawable r18, String r19, Object r20, Callback r21, boolean r22) {
        super(r12, r13, r14, r15, r16, r17, r18, r19, r20, r22);
        this.callback = r21;
    }

    @Override // com.squareup.picasso.Action
    void cancel() {
        super.cancel();
        if (this.callback == null) goto L6;
        this.callback = null;
        return;
    }

    @Override // com.squareup.picasso.Action
    public void complete(Bitmap r8, Picasso.LoadedFrom r9) {
        if (r8 == null) goto L11;
        ImageView r1 = (ImageView) this.target.get();
        if (r1 != null) goto L6;
        return;
    L6:
        Picasso r0 = this.picasso;
        PicassoDrawable.setBitmap(r1, r0.context, r8, r9, this.noFade, r0.indicatorsEnabled);
        Callback r10 = this.callback;
        if (r10 == null) goto L12;
        r10.onSuccess();
        return;
    L12:
        return;
    L11:
        throw new AssertionError(String.format("Attempted to complete action with no result!\n%s", new Object[]{this}));
    }

    @Override // com.squareup.picasso.Action
    public void error(Exception r4) {
        ImageView r0 = (ImageView) this.target.get();
        if (r0 != null) goto L5;
        return;
    L5:
        Object r1 = r0.getDrawable();
        if ((r1 instanceof Animatable) == false) goto L8;
        ((Animatable) r1).stop();
    L8:
        int r2 = this.errorResId;
        if (r2 == 0) goto L11;
        r0.setImageResource(r2);
    L14:
        Callback r3 = this.callback;
        if (r3 == null) goto L18;
        r3.onError(r4);
        return;
    L18:
        return;
    L11:
        Drawable r5 = this.errorDrawable;
        if (r5 == null) goto L14;
        r0.setImageDrawable(r5);
        goto L14
    }
}
