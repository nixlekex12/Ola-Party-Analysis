package com.yy.mobile.http;

import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public interface Request<T> extends Comparable<Request<T>>, d0 {

    public static final enum Priority extends Enum<Priority> {
        private static final /* synthetic */ Priority[] $VALUES = null;
        public static final Priority HIGH = null;
        public static final Priority LOW = null;
        public static final Priority NORMAL = null;

        static {
            Priority r0 = new Priority("LOW", 0);
            LOW = r0;
            Priority r1 = new Priority("NORMAL", 1);
            NORMAL = r1;
            Priority r3 = new Priority("HIGH", 2);
            HIGH = r3;
            $VALUES = new Priority[]{r0, r1, r3};
        }

        private Priority(String r1, int r2) {
            super(r1, r2);
        }

        public static Priority valueOf(String r1) {
            return (Priority) Enum.valueOf(Priority.class, r1);
        }

        public static Priority[] values() {
            return (Priority[]) $VALUES.clone();
        }
    }

    Map<String, Object> I();

    void J(RequestError r1);

    s K();

    v L();

    void M(r r1);

    c N();

    z O();

    y P();

    String Q();

    c.a R();

    a0 S();

    o T();

    void U(c.a r1);

    void V();

    void cancel();

    void finish(String r1);

    Map<String, String> getHeaders();

    String getKey();

    Priority getPriority();

    w<T> getResponse();

    int getSequence();

    Object getTag();

    int getTimeoutMs();

    String getUrl();

    boolean hasHadResponseDelivered();

    boolean isCanceled();

    void j(int r1);

    void k(String r1);

    void l(Runnable r1);

    void m(x r1);

    void markDelivered();

    void n(v r1);

    void setUrl(String r1);

    boolean shouldCache();
}
