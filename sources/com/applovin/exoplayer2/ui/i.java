package com.applovin.exoplayer2.ui;

/* JADX INFO: loaded from: classes.dex */
public interface i {

    public interface a {
        void a(i r1, long r2);

        void a(i r1, long r2, boolean r4);

        void b(i r1, long r2);
    }

    void a(a r1);

    void a(long[] r1, boolean[] r2, int r3);

    long getPreferredUpdateDelay();

    void setBufferedPosition(long r1);

    void setDuration(long r1);

    void setEnabled(boolean r1);

    void setPosition(long r1);
}
