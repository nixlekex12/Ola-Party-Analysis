package com.yy.hiyo.channel.cbase.module.ktv.bean;

/* JADX INFO: loaded from: classes6.dex */
public final class b {
    private KTVRoomSongInfo a;
    private long b;
    private int c;

    public static final class a {
        private KTVRoomSongInfo a;
        private long b;
        private int c;

        public a() {
        }

        static /* synthetic */ KTVRoomSongInfo a(a r0) {
            return r0.a;
        }

        static /* synthetic */ long b(a r2) {
            return r2.b;
        }

        static /* synthetic */ int c(a r0) {
            return r0.c;
        }

        public b d() {
            return new b(this);
        }

        public a e(KTVRoomSongInfo r1) {
            this.a = r1;
            return this;
        }

        public a f(int r1) {
            this.c = r1;
            return this;
        }

        public a g(long r1) {
            this.b = r1;
            return this;
        }
    }

    public b(a r3) {
        this.a = a.a(r3);
        this.b = a.b(r3);
        this.c = a.c(r3);
    }

    public KTVRoomSongInfo a() {
        return this.a;
    }

    public int b() {
        return this.c;
    }

    public long c() {
        return this.b;
    }
}
