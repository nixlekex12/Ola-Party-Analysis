package pl.droidsonroids.gif;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.widget.ImageButton;

/* JADX INFO: loaded from: classes12.dex */
public class GifImageButton extends ImageButton {
    private boolean a;

    public GifImageButton(Context r1, AttributeSet r2) {
        super(r1, r2);
        a(h.c(this, r2, 0, 0));
    }

    public GifImageButton(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        a(h.c(this, r2, r3, 0));
    }

    private void a(h.a r2) {
        this.a = r2.a;
        int r0 = r2.c;
        if (r0 <= 0) goto L5;
        super.setImageResource(r0);
    L5:
        int r3 = r2.d;
        if (r3 <= 0) goto L9;
        super.setBackgroundResource(r3);
        return;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable r3) {
        if ((r3 instanceof GifViewSavedState) == true) goto L6;
        super.onRestoreInstanceState(r3);
        return;
    L6:
        GifViewSavedState r4 = (GifViewSavedState) r3;
        super.onRestoreInstanceState(r4.getSuperState());
        r4.restoreState(getDrawable(), 0);
        r4.restoreState(getBackground(), 1);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Drawable r1 = null;
        if (this.a == false) goto L5;
        Drawable r0 = getDrawable();
    L7:
        if (this.a == false) goto L10;
        r1 = getBackground();
    L10:
        return new GifViewSavedState(super.onSaveInstanceState(), new Drawable[]{r0, r1});
    L5:
        r0 = null;
        goto L7
    }

    @Override // android.view.View
    public void setBackgroundResource(int r2) {
        if (h.e(this, false, r2) == true) goto L6;
        super.setBackgroundResource(r2);
        return;
    }

    public void setFreezesAnimation(boolean r1) {
        this.a = r1;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int r2) {
        if (h.e(this, true, r2) == true) goto L6;
        super.setImageResource(r2);
        return;
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri r2) {
        if (h.d(this, r2) == true) goto L6;
        super.setImageURI(r2);
        return;
    }
}
