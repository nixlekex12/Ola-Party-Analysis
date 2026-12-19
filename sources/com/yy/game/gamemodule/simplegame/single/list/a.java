package com.yy.game.gamemodule.simplegame.single.list;

import android.os.SystemClock;
import androidx.annotation.IntRange;
import com.yy.base.logger.m;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    long a;
    long b;

    public a(@IntRange int r4) {
        this.a = Math.max(0, r4);
        if (r4 >= 0) goto L6;
        m.d("ActionInterval", "[ActionInterval] wrong interval: %d", new Object[]{Integer.valueOf(r4)});
        return;
    }

    public boolean a() {
        if ((SystemClock.uptimeMillis() - this.b) < this.a) goto L5;
        return true;
    L5:
        return false;
    }

    public void b() {
        this.b = SystemClock.uptimeMillis();
    }
}
