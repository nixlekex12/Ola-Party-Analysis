package org.chromium.net;

import org.chromium.base.ApplicationStatus;

/* JADX INFO: loaded from: classes10.dex */
public class w extends NetworkChangeNotifierAutoDetect.h implements ApplicationStatus.b {
    private boolean b;

    public w() {
    }

    @Override // org.chromium.net.NetworkChangeNotifierAutoDetect.h
    protected void a() {
        if (this.b == false) goto L5;
        return;
    L5:
        ApplicationStatus.e(this);
        this.b = true;
    }

    @Override // org.chromium.net.NetworkChangeNotifierAutoDetect.h
    protected void b(NetworkChangeNotifierAutoDetect r1) {
        super.b(r1);
        ApplicationStatus.d(this);
        e(0);
    }

    public void e(int r1) {
        if (ApplicationStatus.hasVisibleActivities() == false) goto L5;
        c();
        return;
    L5:
        d();
    }
}
