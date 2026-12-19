package com.yy.hiyo.channel.cbase.module.ktv.bean;

import com.google.gson.annotations.SerializedName;
import net.ihago.ktv.api.biz.AudioPosition;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @SerializedName("songId")
    private String a;

    @SerializedName("audioTs")
    private long b;

    @SerializedName("position")
    private int c;

    @SerializedName("totalDuration")
    private int d;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.cbase.module.ktv.bean.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C1231a {
    }

    public static final class b {
        private String a;
        private long b;
        private int c;
        private int d;

        public b() {
            this.a = "";
        }

        static /* synthetic */ String a(b r0) {
            return r0.a;
        }

        static /* synthetic */ long b(b r2) {
            return r2.b;
        }

        static /* synthetic */ int c(b r0) {
            return r0.c;
        }

        static /* synthetic */ int d(b r0) {
            return r0.d;
        }

        public b e(long r1) {
            this.b = r1;
            return this;
        }

        public a f() {
            return new a(this, null);
        }

        public b g(int r1) {
            this.c = r1;
            return this;
        }

        public b h(String r1) {
            this.a = r1;
            return this;
        }

        public b i(int r1) {
            this.d = r1;
            return this;
        }
    }

    private a(b r3) {
        this.a = "";
        this.a = b.a(r3);
        this.b = b.b(r3);
        this.c = b.c(r3);
        this.d = b.d(r3);
    }

    /* synthetic */ a(b r1, C1231a r2) {
        this(r1);
    }

    public static AudioPosition a(a r3) {
        return new AudioPosition.Builder().song_id(r3.d()).audio_ts(Long.valueOf(r3.b())).position(Integer.valueOf(r3.c())).total_duration(Integer.valueOf(r3.e())).build();
    }

    public long b() {
        return this.b;
    }

    public int c() {
        return this.c;
    }

    public String d() {
        return this.a;
    }

    public int e() {
        return this.d;
    }

    public String toString() {
        return "KTVAudioPosition{songId='" + this.a + "', audioTs=" + this.b + ", position=" + this.c + ", totalDuration=" + this.d + '}';
    }
}
