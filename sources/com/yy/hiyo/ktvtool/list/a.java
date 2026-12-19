package com.yy.hiyo.ktvtool.list;

import android.content.Context;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.live.party.R;

/* JADX INFO: loaded from: classes8.dex */
public class a {
    private Context a;
    private Animation b;

    public a(Context r1) {
        this.a = r1;
    }

    public Animation a() {
        if (this.b != null) goto L6;
        this.b = AnimationUtils.loadAnimation(this.a, R.anim.anim_scale_out_in);
    L6:
        return this.b;
    }
}
