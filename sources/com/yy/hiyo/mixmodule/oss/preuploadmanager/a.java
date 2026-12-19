package com.yy.hiyo.mixmodule.oss.preuploadmanager;

/* JADX INFO: loaded from: classes8.dex */
public class a {
    private volatile ParcelableUpload a;

    public a() {
    }

    private void b() {
        monitor-enter(a.class);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (this.a != null) goto L11;
        Object r1 = com.yy.base.utils.filestorage.b.l().r("parcelable_upload");     // Catch: Throwable -> L13
        if ((r1 instanceof ParcelableUpload) == false) goto L10;
        ParcelableUpload r2 = (ParcelableUpload) r1;     // Catch: Throwable -> L13
    L9:
        this.a = r2;     // Catch: Throwable -> L13
        goto L11
    L10:
        r2 = new ParcelableUpload();     // Catch: Throwable -> L13
    L11:
        monitor-exit(a.class);     // Catch: Throwable -> L13
    }

    private void e() {
        com.yy.base.utils.filestorage.b.l().C(this.a, "parcelable_upload");
    }

    public StashStatus a(String r2) {
        b();
        return this.a.getUrl(r2);
    }

    public void c(String r2, StashStatus r3) {
        b();
        this.a.put(r2, r3);
        e();
    }

    public StashStatus d(String r2) {
        b();
        StashStatus r3 = this.a.remove(r2);
        e();
        return r3;
    }
}
