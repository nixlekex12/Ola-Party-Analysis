package androidx.media;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
class i implements f {
    private String a;
    private int b;
    private int c;

    i(String r1, int r2, int r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof i) == true) goto L8;
        return false;
    L8:
        i r6 = (i) r5;
        if (TextUtils.equals(this.a, r6.a) == true) goto L11;
    L15:
        return false;
    L11:
        if (this.b != r6.b) goto L15;
        if (this.c != r6.c) goto L15;
        return true;
    }

    public int hashCode() {
        return androidx.core.util.c.b(new Object[]{this.a, Integer.valueOf(this.b), Integer.valueOf(this.c)});
    }
}
