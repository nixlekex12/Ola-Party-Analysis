package com.yy.hiyo.channel.component.act.rightbanner.ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.opensource.svgaplayer.SVGAImageView;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class AttachSvgaView extends SVGAImageView {
    private Drawable s;

    public AttachSvgaView(@Nullable Context r1) {
        super(r1);
    }

    public AttachSvgaView(@Nullable Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
    }

    public AttachSvgaView(@Nullable Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    @Override // com.opensource.svgaplayer.SVGAImageView, android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable r0 = this.s;
        if (r0 == null) goto L6;
        setImageDrawable(r0);
        A();
        return;
    }

    @Override // com.opensource.svgaplayer.SVGAImageView, androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(@Nullable Drawable r1) {
        super.setImageDrawable(r1);
        this.s = r1;
    }
}
