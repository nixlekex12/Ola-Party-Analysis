package kmm.com.hummer.im._internals.log;

import android.util.Log;

/* JADX INFO: loaded from: classes10.dex */
public class a implements HummerLog.Logger {
    private final String a;

    public a(String r1) {
        this.a = r1;
    }

    @Override // kmm.com.hummer.im._internals.log.HummerLog.Logger
    public void a(int r2, String r3) {
        if (r2 != 4) goto L5;
        Log.i(this.a, r3);
        return;
    L5:
        if (r2 != 5) goto L7;
        Log.w(this.a, r3);
        return;
    L7:
        if (r2 != 6) goto L15;
        Log.e(this.a, r3);
        return;
    }
}
