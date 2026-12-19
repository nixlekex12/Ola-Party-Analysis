package com.yy.base.ani;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;

/* JADX INFO: loaded from: classes5.dex */
public class e {
    public static Animator a(Context r0, int r1) throws Resources.NotFoundException {
        Animator r2 = AnimatorInflater.loadAnimator(r0, r1);
        b.e(r2);
        return r2;
    }
}
