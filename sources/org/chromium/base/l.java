package org.chromium.base;

import org.chromium.base.annotations.CheckDiscard;

/* JADX INFO: loaded from: classes10.dex */
@CheckDiscard
final class l implements PowerMonitor.b {
    public static final g<PowerMonitor.b> a = null;

    class a implements g<PowerMonitor.b> {
        a() {
        }
    }

    static {
        a = new a();
    }

    l() {
    }

    public static PowerMonitor.b b() {
        j.a(false);
        return new l();
    }

    @Override // org.chromium.base.PowerMonitor.b
    public void a() {
        org.chromium.base.natives.a.j();
    }
}
