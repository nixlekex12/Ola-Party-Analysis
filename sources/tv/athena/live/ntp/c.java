package tv.athena.live.ntp;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes12.dex */
class c implements a {
    private SharedPreferences a;

    public c(Context r3) {
        if (r3 == null) goto L6;
        this.a = r3.getSharedPreferences("tv.athena.live.ntp.shared_preferences", 0);
        return;
    }

    @Override // tv.athena.live.ntp.a
    public long a(String r2, long r3) {
        SharedPreferences r0 = this.a;
        if (r0 != null) goto L5;
        return r3;
    L5:
        return r0.getLong(r2, r3);
    }

    @Override // tv.athena.live.ntp.a
    public void b(String r2, long r3) {
        SharedPreferences r0 = this.a;
        if (r0 == null) goto L6;
        r0.edit().putLong(r2, r3).apply();
        return;
    }

    @Override // tv.athena.live.ntp.a
    public String getString(String r2, String r3) {
        SharedPreferences r0 = this.a;
        if (r0 != null) goto L5;
        return r3;
    L5:
        return r0.getString(r2, r3);
    }

    @Override // tv.athena.live.ntp.a
    public void putString(String r2, String r3) {
        SharedPreferences r0 = this.a;
        if (r0 == null) goto L6;
        r0.edit().putString(r2, r3).apply();
        return;
    }
}
