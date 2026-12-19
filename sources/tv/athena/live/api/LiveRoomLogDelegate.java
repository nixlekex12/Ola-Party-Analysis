package tv.athena.live.api;

/* JADX INFO: loaded from: classes12.dex */
public class LiveRoomLogDelegate implements ILogDelegate {
    public ISimpleLogDelegate mSimpleLogDelegate;

    public LiveRoomLogDelegate() {
    }

    @Override // tv.athena.live.api.ILogDelegate
    public void d(String r2, String r3) {
        ISimpleLogDelegate r0 = this.mSimpleLogDelegate;
        if (r0 == null) goto L6;
        r0.v(r2, r3);
        return;
    }

    @Override // tv.athena.live.api.ILogDelegate
    public void d(String r2, String r3, Throwable r4) {
        ISimpleLogDelegate r0 = this.mSimpleLogDelegate;
        if (r0 == null) goto L6;
        r0.v(r2, r3, r4);
        return;
    }

    @Override // tv.athena.live.api.ILogDelegate
    public void e(String r2, String r3) {
        ISimpleLogDelegate r0 = this.mSimpleLogDelegate;
        if (r0 == null) goto L6;
        r0.v(r2, r3);
        return;
    }

    @Override // tv.athena.live.api.ILogDelegate
    public void e(String r2, String r3, Throwable r4) {
        ISimpleLogDelegate r0 = this.mSimpleLogDelegate;
        if (r0 == null) goto L6;
        r0.v(r2, r3, r4);
        return;
    }

    @Override // tv.athena.live.api.ILogDelegate
    public void i(String r2, String r3) {
        ISimpleLogDelegate r0 = this.mSimpleLogDelegate;
        if (r0 == null) goto L6;
        r0.v(r2, r3);
        return;
    }

    @Override // tv.athena.live.api.ILogDelegate
    public void v(String r2, String r3) {
        ISimpleLogDelegate r0 = this.mSimpleLogDelegate;
        if (r0 == null) goto L6;
        r0.v(r2, r3);
        return;
    }

    @Override // tv.athena.live.api.ILogDelegate
    public void w(String r2, String r3) {
        ISimpleLogDelegate r0 = this.mSimpleLogDelegate;
        if (r0 == null) goto L6;
        r0.v(r2, r3);
        return;
    }
}
