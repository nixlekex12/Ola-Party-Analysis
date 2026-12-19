package com.yy.webservice.webwindow.titlebar;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.DrawableRes;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes10.dex */
public class WebTitleButton {
    public WeakReference<View.OnClickListener> clickListener;
    public Drawable iconDrawable;

    @DrawableRes
    public int iconResId;
    public int iconType;
    public String iconUrl;

    public interface IconType {
    }

    public WebTitleButton() {
    }

    public View.OnClickListener getOnClickListener() {
        WeakReference<View.OnClickListener> r0 = this.clickListener;
        if (r0 == null) goto L5;
        View.OnClickListener r1 = r0.get();
    L6:
        if (r1 == null) goto L8;
        return r1;
    L8:
        return new AnonymousClass1(this);
    L5:
        r1 = null;
        goto L6
    }

    public void setOnClickListener(View.OnClickListener r2) {
        if (r2 != null) goto L5;
        this.clickListener = null;
        return;
    L5:
        this.clickListener = new WeakReference(r2);
    }
}
