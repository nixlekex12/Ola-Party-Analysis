package pl.droidsonroids.gif;

import androidx.annotation.IntRange;

/* JADX INFO: loaded from: classes12.dex */
public class f {
    char a;
    boolean b;

    public f() {
        a();
    }

    private void a() {
        this.a = 1;
        this.b = false;
    }

    public void b(@IntRange int r3) {
        if (r3 >= 1) goto L5;
    L8:
        this.a = 1;
        return;
    L5:
        if (r3 > 65535) goto L8;
        this.a = (char) r3;
    }
}
