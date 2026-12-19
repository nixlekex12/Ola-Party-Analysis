package com.yy.hiyo.channel.cbase.module.ktv.bean;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ihago.ktv.api.biz.GetRoomKaraokeInfoRsp;
import net.ihago.ktv.api.biz.KaraokeSongInfo;

/* JADX INFO: loaded from: classes6.dex */
public final class c {
    private List<KTVRoomSongInfo> a;
    private int b;
    private int c;
    private int d;

    static /* synthetic */ class a {
    }

    public static final class b {
        private List<KTVRoomSongInfo> a;
        private int b;
        private int c;
        private int d;

        public b() {
        }

        static /* synthetic */ List a(b r0) {
            return r0.a;
        }

        static /* synthetic */ int b(b r0) {
            return r0.b;
        }

        static /* synthetic */ int c(b r0) {
            return r0.c;
        }

        static /* synthetic */ int d(b r0) {
            return r0.d;
        }

        public c e() {
            return new c(this, null);
        }

        public b f(int r1) {
            this.b = r1;
            return this;
        }

        public b g(List<KTVRoomSongInfo> r1) {
            this.a = r1;
            return this;
        }

        public b h(int r1) {
            this.d = r1;
            return this;
        }

        public b i(int r1) {
            this.c = r1;
            return this;
        }
    }

    private c(b r2) {
        this.a = b.a(r2);
        this.b = b.b(r2);
        this.c = b.c(r2);
        this.d = b.d(r2);
    }

    /* synthetic */ c(b r1, a r2) {
        this(r1);
    }

    public static c a(GetRoomKaraokeInfoRsp r3) {
        ArrayList r0 = new ArrayList();
        Iterator<KaraokeSongInfo> r1 = r3.songs.iterator();
    L4:
        if (r1.hasNext() == false) goto L7;
        r0.add(KTVRoomSongInfo.convertTo(r1.next()));
        goto L4
    L7:
        return new b().g(r0).f(r3.cursor.intValue()).i(r3.version.intValue()).h(r3.total_songs_count.intValue()).e();
    }

    public List<KTVRoomSongInfo> b() {
        return this.a;
    }

    public int c() {
        return this.c;
    }
}
