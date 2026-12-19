package com.yy.appbase.ui.widget.banner;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.r;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class e extends b<RecycleImageView> {
    private List<String> b;
    private TimeInterpolator c;
    private boolean d;

    public e() {
        this.c = new AccelerateDecelerateInterpolator();
        this.d = true;
    }

    @Override // com.yy.appbase.ui.widget.banner.b
    public /* bridge */ /* synthetic */ View b(Context r1, int r2) {
        return j(r1, r2);
    }

    @Override // com.yy.appbase.ui.widget.banner.b
    public int d() {
        List<String> r0 = this.b;
        if (r0 != null) goto L6;
        return 0;
    L6:
        return r0.size();
    }

    @Override // com.yy.appbase.ui.widget.banner.b
    public boolean h(int r1, View r2, MotionEvent r3) {
        if (this.d == false) goto L7;
        com.yy.weight.press.d.f(r2, r3, this.c);
        return false;
    L7:
        return false;
    }

    public RecycleImageView j(Context r3, int r4) {
        RecycleImageView r0 = new RecycleImageView(r3);
        r0.setScaleType(ImageView.ScaleType.CENTER_CROP);
        r0.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        g.R(r0, this.b.get(r4), R.drawable.icon_default_photo);
        return r0;
    }

    public String k(int r2) {
        if (r2 >= 0) goto L4;
        return "";
    L4:
        if (r2 < r.t(this.b)) goto L7;
        return "";
    L7:
        return this.b.get(r2);
    }

    public void l(boolean r1) {
        this.d = r1;
    }

    public void m(List<String> r2) {
        if (r.k(this.b, r2) == true) goto L6;
        this.b = r2;
        f();
        return;
    }
}
