package pl.droidsonroids.relinker;

import android.os.Build;

/* JADX INFO: loaded from: classes12.dex */
final class d implements b.InterfaceC2834b {
    d() {
    }

    @Override // pl.droidsonroids.relinker.b.InterfaceC2834b
    public String a(String r3) {
        return r3.substring(3, r3.length() - 3);
    }

    @Override // pl.droidsonroids.relinker.b.InterfaceC2834b
    public String[] b() {
        String[] r0 = Build.SUPPORTED_ABIS;
        if (r0.length <= 0) goto L5;
        return r0;
    L5:
        String r1 = Build.CPU_ABI2;
        if (e.a(r1) == true) goto L10;
        return new String[]{Build.CPU_ABI, r1};
    L10:
        return new String[]{Build.CPU_ABI};
    }

    @Override // pl.droidsonroids.relinker.b.InterfaceC2834b
    public void c(String r1) {
        com.yy.hiyo.aab.aop.a.c(r1);
    }

    @Override // pl.droidsonroids.relinker.b.InterfaceC2834b
    public String d(String r2) {
        if (r2.startsWith("lib") == false) goto L8;
        if (r2.endsWith(".so") == false) goto L8;
        return r2;
    L8:
        return System.mapLibraryName(r2);
    }

    @Override // pl.droidsonroids.relinker.b.InterfaceC2834b
    public void loadLibrary(String r1) {
        com.yy.hiyo.aab.aop.a.d(r1);
    }
}
