package com.yy.gslbsdk;

/* JADX INFO: loaded from: classes5.dex */
public final enum GslbEvent extends Enum<GslbEvent> {
    private static final /* synthetic */ GslbEvent[] $VALUES = null;
    public static final GslbEvent INSTANCE = null;
    private volatile a listener;

    public interface a {
        void a(String r1);
    }

    static {
        GslbEvent r0 = new GslbEvent("INSTANCE", 0);
        INSTANCE = r0;
        $VALUES = new GslbEvent[]{r0};
    }

    private GslbEvent(String r1, int r2) {
        super(r1, r2);
    }

    public static GslbEvent valueOf(String r1) {
        return (GslbEvent) Enum.valueOf(GslbEvent.class, r1);
    }

    public static GslbEvent[] values() {
        return (GslbEvent[]) $VALUES.clone();
    }

    public void onMessage(String r2) {
        if (this.listener == null) goto L6;
        this.listener.a(r2);
        return;
    }

    public void setListener(a r1) {
        this.listener = r1;
    }
}
