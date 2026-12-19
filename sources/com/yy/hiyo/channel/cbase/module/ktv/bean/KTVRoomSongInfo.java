package com.yy.hiyo.channel.cbase.module.ktv.bean;

import androidx.annotation.NonNull;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import net.ihago.ktv.api.biz.ExtendKey;
import net.ihago.ktv.api.biz.KaraokeSongInfo;

/* JADX INFO: loaded from: classes6.dex */
public final class KTVRoomSongInfo extends e {
    private String avatar;
    private String composer;
    private String coverImageUrl;
    private boolean isEmpty;
    private String nick;
    private String originalSinger;
    private int position;
    private String resourceId;

    @KvoFieldAnnotation(name = "songId")
    private String songId;
    private String songName;
    private String songWriter;

    @KvoFieldAnnotation(name = "status")
    private int status;

    @KvoFieldAnnotation(name = "uid")
    private long uid;

    static /* synthetic */ class a {
    }

    public static final class b {
        private String a;
        private String b;
        private long c;
        private int d;
        private int e;
        private String f;
        private String g;
        private String h;
        private String i;
        private String j;
        private String k;
        private String l;
        private boolean m;

        public b() {
            this.d = -2;
        }

        static /* synthetic */ String a(b r0) {
            return r0.a;
        }

        static /* synthetic */ String b(b r0) {
            return r0.b;
        }

        static /* synthetic */ String c(b r0) {
            return r0.j;
        }

        static /* synthetic */ String d(b r0) {
            return r0.k;
        }

        static /* synthetic */ boolean e(b r0) {
            return r0.m;
        }

        static /* synthetic */ long f(b r2) {
            return r2.c;
        }

        static /* synthetic */ int g(b r0) {
            return r0.d;
        }

        static /* synthetic */ String h(b r0) {
            return r0.f;
        }

        static /* synthetic */ String i(b r0) {
            return r0.g;
        }

        static /* synthetic */ String j(b r0) {
            return r0.l;
        }

        static /* synthetic */ String k(b r0) {
            return r0.h;
        }

        static /* synthetic */ String l(b r0) {
            return r0.i;
        }

        static /* synthetic */ int m(b r0) {
            return r0.e;
        }

        public b A(long r1) {
            this.c = r1;
            return this;
        }

        public b n(String r1) {
            this.g = r1;
            return this;
        }

        public KTVRoomSongInfo o() {
            return new KTVRoomSongInfo(this, null);
        }

        public b p(String r1) {
            this.j = r1;
            return this;
        }

        public b q(String r1) {
            this.l = r1;
            return this;
        }

        public b r(String r1) {
            this.f = r1;
            return this;
        }

        public b s(String r1) {
            this.i = r1;
            return this;
        }

        public b t(int r1) {
            this.e = r1;
            return this;
        }

        public b u(@NonNull String r1) {
            this.b = r1;
            return this;
        }

        public b v(boolean r1) {
            this.m = r1;
            return this;
        }

        public b w(@NonNull String r1) {
            this.a = r1;
            return this;
        }

        public b x(String r1) {
            this.h = r1;
            return this;
        }

        public b y(int r1) {
            this.d = r1;
            return this;
        }

        public b z(String r1) {
            this.k = r1;
            return this;
        }
    }

    private KTVRoomSongInfo(b r3) {
        this.songId = b.a(r3);
        this.resourceId = b.b(r3);
        this.uid = b.f(r3);
        this.status = b.g(r3);
        this.nick = b.h(r3);
        this.avatar = b.i(r3);
        this.coverImageUrl = b.j(r3);
        this.songName = b.k(r3);
        this.originalSinger = b.l(r3);
        this.position = b.m(r3);
        this.composer = b.c(r3);
        this.songWriter = b.d(r3);
        this.isEmpty = b.e(r3);
    }

    /* synthetic */ KTVRoomSongInfo(b r1, a r2) {
        this(r1);
    }

    public static KTVRoomSongInfo clone(@NonNull KTVRoomSongInfo r3) {
        return new b().w(r3.getSongId()).u(r3.getResourceId()).A(r3.getUid()).y(r3.getStatus()).r(r3.getNick()).n(r3.getAvatar()).q(r3.getCoverImageUrl()).x(r3.getSongName()).s(r3.getOriginalSinger()).t(r3.getPosition()).p(r3.getComposer()).z(r3.getSongWriter()).o();
    }

    public static KTVRoomSongInfo convertTo(@NonNull KaraokeSongInfo r3) {
        if (r3 != null) goto L6;
        b r4 = new b();
    L5:
        return r4.o();
    L6:
        r4 = new b().w(r3.id).u(r3.resource_id).A(r3.uid.longValue()).y(r3.getStatusValue()).r(r3.extend_info.get(Integer.valueOf(ExtendKey.Nick.getValue()))).n(r3.extend_info.get(Integer.valueOf(ExtendKey.Avatar.getValue()))).x(r3.extend_info.get(Integer.valueOf(ExtendKey.SongName.getValue()))).s(r3.extend_info.get(Integer.valueOf(ExtendKey.OriginalSinger.getValue()))).p(r3.extend_info.get(Integer.valueOf(ExtendKey.Composer.getValue()))).z(r3.extend_info.get(Integer.valueOf(ExtendKey.SongWriters.getValue()))).q(r3.extend_info.get(Integer.valueOf(ExtendKey.CoverImageUrl.getValue())));
        goto L5
    }

    public String getAvatar() {
        return this.avatar;
    }

    public String getComposer() {
        return this.composer;
    }

    public String getCoverImageUrl() {
        return this.coverImageUrl;
    }

    public String getNick() {
        return this.nick;
    }

    public String getOriginalSinger() {
        return this.originalSinger;
    }

    public int getPosition() {
        return this.position;
    }

    public String getResourceId() {
        return this.resourceId;
    }

    public String getSongId() {
        return this.songId;
    }

    public String getSongName() {
        return this.songName;
    }

    public String getSongWriter() {
        return this.songWriter;
    }

    public int getStatus() {
        return this.status;
    }

    public long getUid() {
        return this.uid;
    }

    public boolean isEmpty() {
        return this.isEmpty;
    }

    public boolean isSinger() {
        if (this.uid != com.yy.appbase.account.b.n()) goto L5;
        return true;
    L5:
        return false;
    }

    public void setAvatar(String r1) {
        this.avatar = r1;
    }

    public void setComposer(String r1) {
        this.composer = r1;
    }

    public void setCoverImageUrl(String r1) {
        this.coverImageUrl = r1;
    }

    public void setNick(String r1) {
        this.nick = r1;
    }

    public void setOriginalSinger(String r1) {
        this.originalSinger = r1;
    }

    public void setPosition(int r1) {
        this.position = r1;
    }

    public void setResourceId(String r1) {
        this.resourceId = r1;
    }

    public void setSongId(String r2) {
        setValue("songId", r2);
    }

    public void setSongName(String r1) {
        this.songName = r1;
    }

    public void setSongWriter(String r1) {
        this.songWriter = r1;
    }

    public void setStatus(int r2) {
        setValue("status", Integer.valueOf(r2));
    }

    public void setUid(long r1) {
        setValue("uid", Long.valueOf(r1));
    }

    public String toString() {
        return "KTVRoomSongInfo{songId='" + this.songId + "', resourceId='" + this.resourceId + "', uid=" + this.uid + ", status=" + this.status + ", nick='" + this.nick + "', avatar='" + this.avatar + "', coverImageUrl='" + this.coverImageUrl + "', songName='" + this.songName + "', originalSinger='" + this.originalSinger + "', position=" + this.position + ", composer=" + this.composer + ", songWriter=" + this.songWriter + '}';
    }
}
