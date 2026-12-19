package tv.athena.live.base.manager;

/* JADX INFO: loaded from: classes12.dex */
class e {
    public static tv.athena.live.base.arch.a a(Class<? extends tv.athena.live.base.arch.a> r1) {
        if (r1 != null) goto L11;
    L10:
        return null;
    L11:
        return r1.newInstance();
    L8:
        e = move-exception;
        e.printStackTrace();
        goto L10
    }
}
