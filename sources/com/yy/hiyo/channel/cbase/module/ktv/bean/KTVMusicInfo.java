package com.yy.hiyo.channel.cbase.module.ktv.bean;

import androidx.annotation.NonNull;
import com.yy.base.env.l;
import com.yy.base.utils.DontProguardClass;
import net.ihago.ktv.api.search.Song;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public class KTVMusicInfo {
    private String mAlbumName;
    private String mArtistName;
    private long mAudioLength;
    private String mAudioMd5;
    private String mAudioUrl;
    private String mCoverImageUrl;
    private long mDurationInSec;
    private long mInstrumentalLength;
    private String mInstrumentalMd5;
    private String mInstrumentalUrl;
    private boolean mIsRequested;
    private long mLyricLength;
    private String mLyricMd5;
    private String mLyricUrl;
    private long mPkgLength;
    private String mPkgMd5;
    private String mPkgUrl;
    private long mRhythmLength;
    private String mRhythmMd5;
    private String mRhythmUrl;
    private String mSongId;
    private String mSongLang;
    private String mSongName;
    private String mUploadBy;

    static /* synthetic */ class a {
    }

    public static final class b {
        private String a;
        private String b;
        private String c;
        private String d;
        private String e;
        private String f;
        private String g;
        private long h;
        private String i;
        private String j;
        private long k;
        private String l;
        private String m;
        private long n;
        private String o;
        private String p;
        private long q;
        private String r;
        private String s;
        private long t;
        private String u;
        private String v;
        private long w;

        private b() {
        }

        /* synthetic */ b(a r1) {
            this();
        }

        static /* synthetic */ String a(b r0) {
            return r0.a;
        }

        static /* synthetic */ String b(b r0) {
            return r0.b;
        }

        static /* synthetic */ long c(b r2) {
            return r2.k;
        }

        static /* synthetic */ String d(b r0) {
            return r0.l;
        }

        static /* synthetic */ String e(b r0) {
            return r0.m;
        }

        static /* synthetic */ long f(b r2) {
            return r2.n;
        }

        static /* synthetic */ String g(b r0) {
            return r0.o;
        }

        static /* synthetic */ String h(b r0) {
            return r0.p;
        }

        static /* synthetic */ long i(b r2) {
            return r2.q;
        }

        static /* synthetic */ String j(b r0) {
            return r0.u;
        }

        static /* synthetic */ String k(b r0) {
            return r0.v;
        }

        static /* synthetic */ long l(b r2) {
            return r2.w;
        }

        static /* synthetic */ String m(b r0) {
            return r0.c;
        }

        static /* synthetic */ String n(b r0) {
            return r0.r;
        }

        static /* synthetic */ String o(b r0) {
            return r0.s;
        }

        static /* synthetic */ long p(b r2) {
            return r2.t;
        }

        static /* synthetic */ String q(b r0) {
            return r0.d;
        }

        static /* synthetic */ String r(b r0) {
            return r0.e;
        }

        static /* synthetic */ String s(b r0) {
            return r0.f;
        }

        static /* synthetic */ String t(b r0) {
            return r0.g;
        }

        static /* synthetic */ long u(b r2) {
            return r2.h;
        }

        static /* synthetic */ String v(b r0) {
            return r0.i;
        }

        static /* synthetic */ String w(b r0) {
            return r0.j;
        }

        public b A(String r1) {
            this.l = r1;
            return this;
        }

        public KTVMusicInfo B() {
            return new KTVMusicInfo(this, null);
        }

        public b C(String r1) {
            this.g = r1;
            return this;
        }

        public b D(long r1) {
            this.h = r1;
            return this;
        }

        public b E(long r1) {
            this.q = r1;
            return this;
        }

        public b F(String r1) {
            this.p = r1;
            return this;
        }

        public b G(String r1) {
            this.o = r1;
            return this;
        }

        public b H(long r1) {
            this.k = r1;
            return this;
        }

        public b I(String r1) {
            this.j = r1;
            return this;
        }

        public b J(String r1) {
            this.i = r1;
            return this;
        }

        public b K(long r1) {
            this.t = r1;
            return this;
        }

        public b L(String r1) {
            this.s = r1;
            return this;
        }

        public b M(String r1) {
            this.r = r1;
            return this;
        }

        public b N(String r1) {
            this.a = r1;
            return this;
        }

        public b O(String r1) {
            this.c = r1;
            return this;
        }

        public b P(String r1) {
            this.b = r1;
            return this;
        }

        public b Q(String r1) {
            this.d = r1;
            return this;
        }

        public b x(String r1) {
            this.e = r1;
            return this;
        }

        public b y(String r1) {
            this.f = r1;
            return this;
        }

        public b z(String r1) {
            this.m = r1;
            return this;
        }
    }

    private KTVMusicInfo(b r3) {
        this.mSongId = b.a(r3);
        this.mSongName = b.b(r3);
        this.mSongLang = b.m(r3);
        this.mUploadBy = b.q(r3);
        this.mAlbumName = b.r(r3);
        this.mArtistName = b.s(r3);
        this.mCoverImageUrl = b.t(r3);
        this.mDurationInSec = b.u(r3);
        this.mLyricUrl = b.v(r3);
        this.mLyricMd5 = b.w(r3);
        this.mLyricLength = b.c(r3);
        this.mAudioUrl = b.d(r3);
        this.mAudioMd5 = b.e(r3);
        this.mAudioLength = b.f(r3);
        this.mInstrumentalUrl = b.g(r3);
        this.mInstrumentalMd5 = b.h(r3);
        this.mInstrumentalLength = b.i(r3);
        this.mPkgUrl = b.j(r3);
        this.mPkgMd5 = b.k(r3);
        this.mPkgLength = b.l(r3);
        this.mRhythmUrl = b.n(r3);
        this.mRhythmMd5 = b.o(r3);
        this.mRhythmLength = b.p(r3);
    }

    /* synthetic */ KTVMusicInfo(b r1, a r2) {
        this(r1);
    }

    public static KTVMusicInfo convertTo(@NonNull Song r3) {
        return newBuilder().N(r3.song_id).P(r3.song_name).O(r3.song_lang).Q(r3.upload_by).x(r3.album_name).y(r3.artist_name).C(r3.cover_image_url).D(r3.duration_in_sec.longValue()).J(r3.lyric_url).I(r3.lyric_md5).H(r3.lyric_len.longValue()).A(r3.audio_url).z(r3.audio_md5).G(r3.instrumental_url).F(r3.instrumental_md5).E(r3.instrumental_len.longValue()).E(r3.instrumental_len.longValue()).M(r3.rhythm_url).L(r3.rhythm_md5).K(r3.rhythm_len.longValue()).B();
    }

    public static b newBuilder() {
        return new b(null);
    }

    public String getAlbumName() {
        return this.mAlbumName;
    }

    public String getArtistName() {
        return this.mArtistName;
    }

    public long getAudioLength() {
        return this.mAudioLength;
    }

    public String getAudioMd5() {
        return this.mAudioMd5;
    }

    public String getAudioUrl() {
        return this.mAudioUrl;
    }

    public String getCoverImageUrl() {
        return this.mCoverImageUrl;
    }

    public long getDurationInSec() {
        return this.mDurationInSec;
    }

    public long getInstrumentalLength() {
        return this.mInstrumentalLength;
    }

    public String getInstrumentalMd5() {
        return this.mInstrumentalMd5;
    }

    public String getInstrumentalUrl() {
        return this.mInstrumentalUrl;
    }

    public long getLyricLength() {
        return this.mLyricLength;
    }

    public String getLyricMd5() {
        return this.mLyricMd5;
    }

    public String getLyricUrl() {
        return this.mLyricUrl;
    }

    public long getPkgLength() {
        return this.mPkgLength;
    }

    public String getPkgMd5() {
        return this.mPkgMd5;
    }

    public String getPkgUrl() {
        return this.mPkgUrl;
    }

    public String getRhythmMd5() {
        return this.mRhythmMd5;
    }

    public String getRhythmUrl() {
        return this.mRhythmUrl;
    }

    public String getSongId() {
        return this.mSongId;
    }

    public String getSongLang() {
        return this.mSongLang;
    }

    public String getSongName() {
        return this.mSongName;
    }

    public String getUploadBy() {
        return this.mUploadBy;
    }

    public boolean isRequested() {
        return this.mIsRequested;
    }

    public void setRequested(boolean r1) {
        this.mIsRequested = r1;
    }

    public String toString() {
        if (l.E() == true) goto L7;
        StringBuilder r0 = new StringBuilder();
        r0.append("KTVLibrarySongInfo{mSongId='");
        r0.append(this.mSongId);
        r0.append('\'');
        r0.append(", mAudioUrl='");
        r0.append(this.mAudioUrl);
        r0.append('\'');
    L5:
        r0.append('}');
        return r0.toString();
    L7:
        r0 = new StringBuilder();
        r0.append("KTVLibrarySongInfo{mSongId='");
        r0.append(this.mSongId);
        r0.append('\'');
        r0.append(", mSongName='");
        r0.append(this.mSongName);
        r0.append('\'');
        r0.append(", mSongLang='");
        r0.append(this.mSongLang);
        r0.append('\'');
        r0.append(", mUploadBy='");
        r0.append(this.mUploadBy);
        r0.append('\'');
        r0.append(", mAlbumName='");
        r0.append(this.mAlbumName);
        r0.append('\'');
        r0.append(", mArtistName='");
        r0.append(this.mArtistName);
        r0.append('\'');
        r0.append(", mCoverImageUrl='");
        r0.append(this.mCoverImageUrl);
        r0.append('\'');
        r0.append(", mDurationInSec=");
        r0.append(this.mDurationInSec);
        r0.append(", mLyricUrl='");
        r0.append(this.mLyricUrl);
        r0.append('\'');
        r0.append(", mLyricMd5='");
        r0.append(this.mLyricMd5);
        r0.append('\'');
        r0.append(", mLyricLength=");
        r0.append(this.mLyricLength);
        r0.append(", mAudioUrl='");
        r0.append(this.mAudioUrl);
        r0.append('\'');
        r0.append(", mAudioMd5='");
        r0.append(this.mAudioMd5);
        r0.append('\'');
        r0.append(", mAudioLength=");
        r0.append(this.mAudioLength);
        r0.append(", mInstrumentalUrl='");
        r0.append(this.mInstrumentalUrl);
        r0.append('\'');
        r0.append(", mInstrumentalMd5='");
        r0.append(this.mInstrumentalMd5);
        r0.append('\'');
        r0.append(", mInstrumentalLength=");
        r0.append(this.mInstrumentalLength);
        r0.append(", mIsRequested=");
        r0.append(this.mIsRequested);
        r0.append(", mPkgUrl='");
        r0.append(this.mPkgUrl);
        r0.append('\'');
        r0.append(", mPkgMd5='");
        r0.append(this.mPkgMd5);
        r0.append('\'');
        r0.append(", mPkgLength=");
        r0.append(this.mPkgLength);
        r0.append(", mRhythmUrl=");
        r0.append(this.mRhythmUrl);
        r0.append(", mRhythmMd5=");
        r0.append(this.mRhythmMd5);
        r0.append(", mRhythmLength=");
        r0.append(this.mRhythmLength);
        goto L5
    }
}
