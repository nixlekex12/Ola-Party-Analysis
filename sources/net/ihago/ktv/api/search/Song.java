package net.ihago.ktv.api.search;

import android.os.Parcelable;
import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import java.util.List;
import okio.ByteString;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes11.dex */
public final class Song extends AndroidMessage<Song, Builder> {
    public static final ProtoAdapter<Song> ADAPTER = null;
    public static final Parcelable.Creator<Song> CREATOR = null;
    public static final Long DEFAULT_ABTEST_INSTRUMENTAL_LEN = null;
    public static final String DEFAULT_ABTEST_INSTRUMENTAL_MD5 = "";
    public static final String DEFAULT_ABTEST_INSTRUMENTAL_URL = "";
    public static final Long DEFAULT_ABTEST_PKG_LEN = null;
    public static final String DEFAULT_ABTEST_PKG_MD5 = "";
    public static final String DEFAULT_ABTEST_PKG_URL = "";
    public static final String DEFAULT_ALBUM_NAME = "";
    public static final String DEFAULT_ARTIST_NAME = "";
    public static final Long DEFAULT_AUDIO_LEN = null;
    public static final String DEFAULT_AUDIO_MD5 = "";
    public static final String DEFAULT_AUDIO_URL = "";
    public static final AwardClass DEFAULT_AWARD = null;
    public static final Long DEFAULT_BITRATE_IN_KBPS = null;
    public static final String DEFAULT_COMPOSER = "";
    public static final Boolean DEFAULT_COPYRIGHT = null;
    public static final String DEFAULT_COVER_IMAGE_URL = "";
    public static final Long DEFAULT_DURATION_IN_SEC = null;
    public static final Genre DEFAULT_GENRE = null;
    public static final Long DEFAULT_INSTRUMENTAL_LEN = null;
    public static final String DEFAULT_INSTRUMENTAL_MD5 = "";
    public static final String DEFAULT_INSTRUMENTAL_URL = "";
    public static final Long DEFAULT_LYRIC_LEN = null;
    public static final String DEFAULT_LYRIC_MD5 = "";
    public static final String DEFAULT_LYRIC_URL = "";
    public static final Long DEFAULT_PITCH_LEN = null;
    public static final String DEFAULT_PITCH_MD5 = "";
    public static final String DEFAULT_PITCH_URL = "";
    public static final Long DEFAULT_PKG_LEN = null;
    public static final String DEFAULT_PKG_MD5 = "";
    public static final String DEFAULT_PKG_URL = "";
    public static final Long DEFAULT_PUBLISH_YEAR = null;
    public static final Quality DEFAULT_QUALITY = null;
    public static final Long DEFAULT_RHYTHM_LEN = null;
    public static final String DEFAULT_RHYTHM_MD5 = "";
    public static final String DEFAULT_RHYTHM_URL = "";
    public static final String DEFAULT_SONG_ID = "";
    public static final String DEFAULT_SONG_LANG = "";
    public static final Language DEFAULT_SONG_LANG2 = null;
    public static final String DEFAULT_SONG_NAME = "";
    public static final SongStatus DEFAULT_SONG_STATUS = null;
    public static final String DEFAULT_SONG_WRITERS = "";
    public static final String DEFAULT_UPLOAD_BY = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _award_value;
    private int _genre_value;
    private int _quality_value;
    private int _song_lang2_value;
    private int _song_status_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 83)
    public final Long abtest_instrumental_len;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 82)
    public final String abtest_instrumental_md5;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 81)
    public final String abtest_instrumental_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 73)
    public final Long abtest_pkg_len;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 72)
    public final String abtest_pkg_md5;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 71)
    public final String abtest_pkg_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String album_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String artist_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 33)
    public final Long audio_len;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = TJ.FLAG_FORCESSE2)
    public final String audio_md5;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final String audio_url;

    @WireField(adapter = "net.ihago.ktv.api.search.AwardClass#ADAPTER", tag = 14)
    public final AwardClass award;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long bitrate_in_kbps;

    @WireField(adapter = "net.ihago.ktv.api.search.BitRateUrl#ADAPTER", label = WireField.Label.REPEATED, tag = 44)
    public final List<BitRateUrl> bitrate_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 91)
    public final String composer;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 17)
    public final Boolean copyright;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String cover_image_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long duration_in_sec;

    @WireField(adapter = "net.ihago.ktv.api.search.Genre#ADAPTER", tag = 12)
    public final Genre genre;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 43)
    public final Long instrumental_len;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 42)
    public final String instrumental_md5;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 41)
    public final String instrumental_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 23)
    public final Long lyric_len;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final String lyric_md5;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 21)
    public final String lyric_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 63)
    public final Long pitch_len;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 62)
    public final String pitch_md5;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 61)
    public final String pitch_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 53)
    public final Long pkg_len;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 52)
    public final String pkg_md5;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 51)
    public final String pkg_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long publish_year;

    @WireField(adapter = "net.ihago.ktv.api.search.Quality#ADAPTER", tag = 15)
    public final Quality quality;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 103)
    public final Long rhythm_len;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY)
    public final String rhythm_md5;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 101)
    public final String rhythm_url;

    @WireField(adapter = "net.ihago.ktv.api.search.Singer#ADAPTER", label = WireField.Label.REPEATED, tag = 9)
    public final List<Singer> singers;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String song_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String song_lang;

    @WireField(adapter = "net.ihago.ktv.api.search.Language#ADAPTER", tag = 13)
    public final Language song_lang2;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String song_name;

    @WireField(adapter = "net.ihago.ktv.api.search.SongStatus#ADAPTER", tag = 16)
    public final SongStatus song_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 90)
    public final String song_writers;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String upload_by;

    public static final class Builder extends Message.Builder<Song, Builder> {
        private int _award_value;
        private int _genre_value;
        private int _quality_value;
        private int _song_lang2_value;
        private int _song_status_value;
        public long abtest_instrumental_len;
        public String abtest_instrumental_md5;
        public String abtest_instrumental_url;
        public long abtest_pkg_len;
        public String abtest_pkg_md5;
        public String abtest_pkg_url;
        public String album_name;
        public String artist_name;
        public long audio_len;
        public String audio_md5;
        public String audio_url;
        public AwardClass award;
        public long bitrate_in_kbps;
        public List<BitRateUrl> bitrate_url;
        public String composer;
        public boolean copyright;
        public String cover_image_url;
        public long duration_in_sec;
        public Genre genre;
        public long instrumental_len;
        public String instrumental_md5;
        public String instrumental_url;
        public long lyric_len;
        public String lyric_md5;
        public String lyric_url;
        public long pitch_len;
        public String pitch_md5;
        public String pitch_url;
        public long pkg_len;
        public String pkg_md5;
        public String pkg_url;
        public long publish_year;
        public Quality quality;
        public long rhythm_len;
        public String rhythm_md5;
        public String rhythm_url;
        public List<Singer> singers;
        public String song_id;
        public String song_lang;
        public Language song_lang2;
        public String song_name;
        public SongStatus song_status;
        public String song_writers;
        public String upload_by;

        public Builder() {
            this.singers = Internal.newMutableList();
            this.bitrate_url = Internal.newMutableList();
        }

        static /* synthetic */ int access$000(Builder r0) {
            return r0._genre_value;
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._genre_value = r1;
            return r1;
        }

        static /* synthetic */ int access$100(Builder r0) {
            return r0._song_lang2_value;
        }

        static /* synthetic */ int access$102(Builder r0, int r1) {
            r0._song_lang2_value = r1;
            return r1;
        }

        static /* synthetic */ int access$200(Builder r0) {
            return r0._award_value;
        }

        static /* synthetic */ int access$202(Builder r0, int r1) {
            r0._award_value = r1;
            return r1;
        }

        static /* synthetic */ int access$300(Builder r0) {
            return r0._quality_value;
        }

        static /* synthetic */ int access$302(Builder r0, int r1) {
            r0._quality_value = r1;
            return r1;
        }

        static /* synthetic */ int access$400(Builder r0) {
            return r0._song_status_value;
        }

        static /* synthetic */ int access$402(Builder r0, int r1) {
            r0._song_status_value = r1;
            return r1;
        }

        public Builder abtest_instrumental_len(Long r3) {
            this.abtest_instrumental_len = r3.longValue();
            return this;
        }

        public Builder abtest_instrumental_md5(String r1) {
            this.abtest_instrumental_md5 = r1;
            return this;
        }

        public Builder abtest_instrumental_url(String r1) {
            this.abtest_instrumental_url = r1;
            return this;
        }

        public Builder abtest_pkg_len(Long r3) {
            this.abtest_pkg_len = r3.longValue();
            return this;
        }

        public Builder abtest_pkg_md5(String r1) {
            this.abtest_pkg_md5 = r1;
            return this;
        }

        public Builder abtest_pkg_url(String r1) {
            this.abtest_pkg_url = r1;
            return this;
        }

        public Builder album_name(String r1) {
            this.album_name = r1;
            return this;
        }

        public Builder artist_name(String r1) {
            this.artist_name = r1;
            return this;
        }

        public Builder audio_len(Long r3) {
            this.audio_len = r3.longValue();
            return this;
        }

        public Builder audio_md5(String r1) {
            this.audio_md5 = r1;
            return this;
        }

        public Builder audio_url(String r1) {
            this.audio_url = r1;
            return this;
        }

        public Builder award(AwardClass r2) {
            this.award = r2;
            if (r2 == AwardClass.UNRECOGNIZED) goto L5;
            this._award_value = r2.getValue();
        L5:
            return this;
        }

        public Builder bitrate_in_kbps(Long r3) {
            this.bitrate_in_kbps = r3.longValue();
            return this;
        }

        public Builder bitrate_url(List<BitRateUrl> r1) {
            Internal.checkElementsNotNull(r1);
            this.bitrate_url = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Song build() {
            return new Song(this, super.buildUnknownFields());
        }

        public Builder composer(String r1) {
            this.composer = r1;
            return this;
        }

        public Builder copyright(Boolean r1) {
            this.copyright = r1.booleanValue();
            return this;
        }

        public Builder cover_image_url(String r1) {
            this.cover_image_url = r1;
            return this;
        }

        public Builder duration_in_sec(Long r3) {
            this.duration_in_sec = r3.longValue();
            return this;
        }

        public Builder genre(Genre r2) {
            this.genre = r2;
            if (r2 == Genre.UNRECOGNIZED) goto L5;
            this._genre_value = r2.getValue();
        L5:
            return this;
        }

        public Builder instrumental_len(Long r3) {
            this.instrumental_len = r3.longValue();
            return this;
        }

        public Builder instrumental_md5(String r1) {
            this.instrumental_md5 = r1;
            return this;
        }

        public Builder instrumental_url(String r1) {
            this.instrumental_url = r1;
            return this;
        }

        public Builder lyric_len(Long r3) {
            this.lyric_len = r3.longValue();
            return this;
        }

        public Builder lyric_md5(String r1) {
            this.lyric_md5 = r1;
            return this;
        }

        public Builder lyric_url(String r1) {
            this.lyric_url = r1;
            return this;
        }

        public Builder pitch_len(Long r3) {
            this.pitch_len = r3.longValue();
            return this;
        }

        public Builder pitch_md5(String r1) {
            this.pitch_md5 = r1;
            return this;
        }

        public Builder pitch_url(String r1) {
            this.pitch_url = r1;
            return this;
        }

        public Builder pkg_len(Long r3) {
            this.pkg_len = r3.longValue();
            return this;
        }

        public Builder pkg_md5(String r1) {
            this.pkg_md5 = r1;
            return this;
        }

        public Builder pkg_url(String r1) {
            this.pkg_url = r1;
            return this;
        }

        public Builder publish_year(Long r3) {
            this.publish_year = r3.longValue();
            return this;
        }

        public Builder quality(Quality r2) {
            this.quality = r2;
            if (r2 == Quality.UNRECOGNIZED) goto L5;
            this._quality_value = r2.getValue();
        L5:
            return this;
        }

        public Builder rhythm_len(Long r3) {
            this.rhythm_len = r3.longValue();
            return this;
        }

        public Builder rhythm_md5(String r1) {
            this.rhythm_md5 = r1;
            return this;
        }

        public Builder rhythm_url(String r1) {
            this.rhythm_url = r1;
            return this;
        }

        public Builder singers(List<Singer> r1) {
            Internal.checkElementsNotNull(r1);
            this.singers = r1;
            return this;
        }

        public Builder song_id(String r1) {
            this.song_id = r1;
            return this;
        }

        public Builder song_lang(String r1) {
            this.song_lang = r1;
            return this;
        }

        public Builder song_lang2(Language r2) {
            this.song_lang2 = r2;
            if (r2 == Language.UNRECOGNIZED) goto L5;
            this._song_lang2_value = r2.getValue();
        L5:
            return this;
        }

        public Builder song_name(String r1) {
            this.song_name = r1;
            return this;
        }

        public Builder song_status(SongStatus r2) {
            this.song_status = r2;
            if (r2 == SongStatus.UNRECOGNIZED) goto L5;
            this._song_status_value = r2.getValue();
        L5:
            return this;
        }

        public Builder song_writers(String r1) {
            this.song_writers = r1;
            return this;
        }

        public Builder upload_by(String r1) {
            this.upload_by = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<Song> r0 = ProtoAdapter.newMessageAdapter(Song.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_DURATION_IN_SEC = 0L;
        DEFAULT_BITRATE_IN_KBPS = 0L;
        DEFAULT_PUBLISH_YEAR = 0L;
        DEFAULT_GENRE = Genre.kGenreUnknown;
        DEFAULT_SONG_LANG2 = Language.kLangUnknown;
        DEFAULT_AWARD = AwardClass.kAwardClassUnknown;
        DEFAULT_QUALITY = Quality.kQualityUnknown;
        DEFAULT_SONG_STATUS = SongStatus.kStatusNormal;
        DEFAULT_COPYRIGHT = Boolean.FALSE;
        DEFAULT_LYRIC_LEN = 0L;
        DEFAULT_AUDIO_LEN = 0L;
        DEFAULT_INSTRUMENTAL_LEN = 0L;
        DEFAULT_PKG_LEN = 0L;
        DEFAULT_PITCH_LEN = 0L;
        DEFAULT_ABTEST_PKG_LEN = 0L;
        DEFAULT_ABTEST_INSTRUMENTAL_LEN = 0L;
        DEFAULT_RHYTHM_LEN = 0L;
    }

    public Song(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this._genre_value = DEFAULT_GENRE.getValue();
        this._song_lang2_value = DEFAULT_SONG_LANG2.getValue();
        this._award_value = DEFAULT_AWARD.getValue();
        this._quality_value = DEFAULT_QUALITY.getValue();
        this._song_status_value = DEFAULT_SONG_STATUS.getValue();
        this.song_id = r3.song_id;
        this.song_name = r3.song_name;
        this.artist_name = r3.artist_name;
        this.duration_in_sec = Long.valueOf(r3.duration_in_sec);
        this.upload_by = r3.upload_by;
        this.cover_image_url = r3.cover_image_url;
        this.song_lang = r3.song_lang;
        this.album_name = r3.album_name;
        this.singers = Internal.immutableCopyOf("singers", r3.singers);
        this.bitrate_in_kbps = Long.valueOf(r3.bitrate_in_kbps);
        this.publish_year = Long.valueOf(r3.publish_year);
        this.genre = r3.genre;
        this._genre_value = Builder.access$000(r3);
        this.song_lang2 = r3.song_lang2;
        this._song_lang2_value = Builder.access$100(r3);
        this.award = r3.award;
        this._award_value = Builder.access$200(r3);
        this.quality = r3.quality;
        this._quality_value = Builder.access$300(r3);
        this.song_status = r3.song_status;
        this._song_status_value = Builder.access$400(r3);
        this.copyright = Boolean.valueOf(r3.copyright);
        this.lyric_url = r3.lyric_url;
        this.lyric_md5 = r3.lyric_md5;
        this.lyric_len = Long.valueOf(r3.lyric_len);
        this.audio_url = r3.audio_url;
        this.audio_md5 = r3.audio_md5;
        this.audio_len = Long.valueOf(r3.audio_len);
        this.instrumental_url = r3.instrumental_url;
        this.instrumental_md5 = r3.instrumental_md5;
        this.instrumental_len = Long.valueOf(r3.instrumental_len);
        this.bitrate_url = Internal.immutableCopyOf("bitrate_url", r3.bitrate_url);
        this.pkg_url = r3.pkg_url;
        this.pkg_md5 = r3.pkg_md5;
        this.pkg_len = Long.valueOf(r3.pkg_len);
        this.pitch_url = r3.pitch_url;
        this.pitch_md5 = r3.pitch_md5;
        this.pitch_len = Long.valueOf(r3.pitch_len);
        this.abtest_pkg_url = r3.abtest_pkg_url;
        this.abtest_pkg_md5 = r3.abtest_pkg_md5;
        this.abtest_pkg_len = Long.valueOf(r3.abtest_pkg_len);
        this.abtest_instrumental_url = r3.abtest_instrumental_url;
        this.abtest_instrumental_md5 = r3.abtest_instrumental_md5;
        this.abtest_instrumental_len = Long.valueOf(r3.abtest_instrumental_len);
        this.song_writers = r3.song_writers;
        this.composer = r3.composer;
        this.rhythm_url = r3.rhythm_url;
        this.rhythm_md5 = r3.rhythm_md5;
        this.rhythm_len = Long.valueOf(r3.rhythm_len);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Song) == true) goto L8;
        return false;
    L8:
        Song r6 = (Song) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L109:
        return false;
    L11:
        if (Internal.equals(this.song_id, r6.song_id) == false) goto L109;
        if (Internal.equals(this.song_name, r6.song_name) == false) goto L109;
        if (Internal.equals(this.artist_name, r6.artist_name) == false) goto L109;
        if (Internal.equals(this.duration_in_sec, r6.duration_in_sec) == false) goto L109;
        if (Internal.equals(this.upload_by, r6.upload_by) == false) goto L109;
        if (Internal.equals(this.cover_image_url, r6.cover_image_url) == false) goto L109;
        if (Internal.equals(this.song_lang, r6.song_lang) == false) goto L109;
        if (Internal.equals(this.album_name, r6.album_name) == false) goto L109;
        if (this.singers.equals(r6.singers) == false) goto L109;
        if (Internal.equals(this.bitrate_in_kbps, r6.bitrate_in_kbps) == false) goto L109;
        if (Internal.equals(this.publish_year, r6.publish_year) == false) goto L109;
        if (Internal.equals(this.genre, r6.genre) == false) goto L109;
        if (Internal.equals(Integer.valueOf(this._genre_value), Integer.valueOf(r6._genre_value)) == false) goto L109;
        if (Internal.equals(this.song_lang2, r6.song_lang2) == false) goto L109;
        if (Internal.equals(Integer.valueOf(this._song_lang2_value), Integer.valueOf(r6._song_lang2_value)) == false) goto L109;
        if (Internal.equals(this.award, r6.award) == false) goto L109;
        if (Internal.equals(Integer.valueOf(this._award_value), Integer.valueOf(r6._award_value)) == false) goto L109;
        if (Internal.equals(this.quality, r6.quality) == false) goto L109;
        if (Internal.equals(Integer.valueOf(this._quality_value), Integer.valueOf(r6._quality_value)) == false) goto L109;
        if (Internal.equals(this.song_status, r6.song_status) == false) goto L109;
        if (Internal.equals(Integer.valueOf(this._song_status_value), Integer.valueOf(r6._song_status_value)) == false) goto L109;
        if (Internal.equals(this.copyright, r6.copyright) == false) goto L109;
        if (Internal.equals(this.lyric_url, r6.lyric_url) == false) goto L109;
        if (Internal.equals(this.lyric_md5, r6.lyric_md5) == false) goto L109;
        if (Internal.equals(this.lyric_len, r6.lyric_len) == false) goto L109;
        if (Internal.equals(this.audio_url, r6.audio_url) == false) goto L109;
        if (Internal.equals(this.audio_md5, r6.audio_md5) == false) goto L109;
        if (Internal.equals(this.audio_len, r6.audio_len) == false) goto L109;
        if (Internal.equals(this.instrumental_url, r6.instrumental_url) == false) goto L109;
        if (Internal.equals(this.instrumental_md5, r6.instrumental_md5) == false) goto L109;
        if (Internal.equals(this.instrumental_len, r6.instrumental_len) == false) goto L109;
        if (this.bitrate_url.equals(r6.bitrate_url) == false) goto L109;
        if (Internal.equals(this.pkg_url, r6.pkg_url) == false) goto L109;
        if (Internal.equals(this.pkg_md5, r6.pkg_md5) == false) goto L109;
        if (Internal.equals(this.pkg_len, r6.pkg_len) == false) goto L109;
        if (Internal.equals(this.pitch_url, r6.pitch_url) == false) goto L109;
        if (Internal.equals(this.pitch_md5, r6.pitch_md5) == false) goto L109;
        if (Internal.equals(this.pitch_len, r6.pitch_len) == false) goto L109;
        if (Internal.equals(this.abtest_pkg_url, r6.abtest_pkg_url) == false) goto L109;
        if (Internal.equals(this.abtest_pkg_md5, r6.abtest_pkg_md5) == false) goto L109;
        if (Internal.equals(this.abtest_pkg_len, r6.abtest_pkg_len) == false) goto L109;
        if (Internal.equals(this.abtest_instrumental_url, r6.abtest_instrumental_url) == false) goto L109;
        if (Internal.equals(this.abtest_instrumental_md5, r6.abtest_instrumental_md5) == false) goto L109;
        if (Internal.equals(this.abtest_instrumental_len, r6.abtest_instrumental_len) == false) goto L109;
        if (Internal.equals(this.song_writers, r6.song_writers) == false) goto L109;
        if (Internal.equals(this.composer, r6.composer) == false) goto L109;
        if (Internal.equals(this.rhythm_url, r6.rhythm_url) == false) goto L109;
        if (Internal.equals(this.rhythm_md5, r6.rhythm_md5) == false) goto L109;
        if (Internal.equals(this.rhythm_len, r6.rhythm_len) == false) goto L109;
        return true;
    }

    public final int getAwardValue() {
        return this._award_value;
    }

    public final int getGenreValue() {
        return this._genre_value;
    }

    public final int getQualityValue() {
        return this._quality_value;
    }

    public final int getSong_lang2Value() {
        return this._song_lang2_value;
    }

    public final int getSong_statusValue() {
        return this._song_status_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L173;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.song_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.song_name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.artist_name;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.duration_in_sec;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.upload_by;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.cover_image_url;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.song_lang;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.album_name;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (((r23 + r25) * 37) + this.singers.hashCode()) * 37;
        Long r27 = this.bitrate_in_kbps;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.publish_year;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Genre r33 = this.genre;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (((r32 + r34) * 37) + this._genre_value) * 37;
        Language r36 = this.song_lang2;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (((r35 + r37) * 37) + this._song_lang2_value) * 37;
        AwardClass r39 = this.award;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (((r38 + r40) * 37) + this._award_value) * 37;
        Quality r42 = this.quality;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (((r41 + r43) * 37) + this._quality_value) * 37;
        SongStatus r45 = this.song_status;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (((r44 + r46) * 37) + this._song_status_value) * 37;
        Boolean r48 = this.copyright;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        String r51 = this.lyric_url;
        if (r51 == null) goto L71;
        int r52 = r51.hashCode();
    L72:
        int r53 = (r50 + r52) * 37;
        String r54 = this.lyric_md5;
        if (r54 == null) goto L75;
        int r55 = r54.hashCode();
    L76:
        int r56 = (r53 + r55) * 37;
        Long r57 = this.lyric_len;
        if (r57 == null) goto L79;
        int r58 = r57.hashCode();
    L80:
        int r59 = (r56 + r58) * 37;
        String r60 = this.audio_url;
        if (r60 == null) goto L83;
        int r61 = r60.hashCode();
    L84:
        int r62 = (r59 + r61) * 37;
        String r63 = this.audio_md5;
        if (r63 == null) goto L87;
        int r64 = r63.hashCode();
    L88:
        int r65 = (r62 + r64) * 37;
        Long r66 = this.audio_len;
        if (r66 == null) goto L91;
        int r67 = r66.hashCode();
    L92:
        int r68 = (r65 + r67) * 37;
        String r69 = this.instrumental_url;
        if (r69 == null) goto L95;
        int r70 = r69.hashCode();
    L96:
        int r71 = (r68 + r70) * 37;
        String r72 = this.instrumental_md5;
        if (r72 == null) goto L99;
        int r73 = r72.hashCode();
    L100:
        int r74 = (r71 + r73) * 37;
        Long r75 = this.instrumental_len;
        if (r75 == null) goto L103;
        int r76 = r75.hashCode();
    L104:
        int r77 = (((r74 + r76) * 37) + this.bitrate_url.hashCode()) * 37;
        String r78 = this.pkg_url;
        if (r78 == null) goto L107;
        int r79 = r78.hashCode();
    L108:
        int r80 = (r77 + r79) * 37;
        String r81 = this.pkg_md5;
        if (r81 == null) goto L111;
        int r82 = r81.hashCode();
    L112:
        int r83 = (r80 + r82) * 37;
        Long r84 = this.pkg_len;
        if (r84 == null) goto L115;
        int r85 = r84.hashCode();
    L116:
        int r86 = (r83 + r85) * 37;
        String r87 = this.pitch_url;
        if (r87 == null) goto L119;
        int r88 = r87.hashCode();
    L120:
        int r89 = (r86 + r88) * 37;
        String r90 = this.pitch_md5;
        if (r90 == null) goto L123;
        int r91 = r90.hashCode();
    L124:
        int r92 = (r89 + r91) * 37;
        Long r93 = this.pitch_len;
        if (r93 == null) goto L127;
        int r94 = r93.hashCode();
    L128:
        int r95 = (r92 + r94) * 37;
        String r96 = this.abtest_pkg_url;
        if (r96 == null) goto L131;
        int r97 = r96.hashCode();
    L132:
        int r98 = (r95 + r97) * 37;
        String r99 = this.abtest_pkg_md5;
        if (r99 == null) goto L135;
        int r100 = r99.hashCode();
    L136:
        int r101 = (r98 + r100) * 37;
        Long r102 = this.abtest_pkg_len;
        if (r102 == null) goto L139;
        int r103 = r102.hashCode();
    L140:
        int r104 = (r101 + r103) * 37;
        String r105 = this.abtest_instrumental_url;
        if (r105 == null) goto L143;
        int r106 = r105.hashCode();
    L144:
        int r107 = (r104 + r106) * 37;
        String r108 = this.abtest_instrumental_md5;
        if (r108 == null) goto L147;
        int r109 = r108.hashCode();
    L148:
        int r110 = (r107 + r109) * 37;
        Long r111 = this.abtest_instrumental_len;
        if (r111 == null) goto L151;
        int r112 = r111.hashCode();
    L152:
        int r113 = (r110 + r112) * 37;
        String r114 = this.song_writers;
        if (r114 == null) goto L155;
        int r115 = r114.hashCode();
    L156:
        int r116 = (r113 + r115) * 37;
        String r117 = this.composer;
        if (r117 == null) goto L159;
        int r118 = r117.hashCode();
    L160:
        int r119 = (r116 + r118) * 37;
        String r120 = this.rhythm_url;
        if (r120 == null) goto L163;
        int r121 = r120.hashCode();
    L164:
        int r122 = (r119 + r121) * 37;
        String r123 = this.rhythm_md5;
        if (r123 == null) goto L167;
        int r124 = r123.hashCode();
    L168:
        int r125 = (r122 + r124) * 37;
        Long r126 = this.rhythm_len;
        if (r126 == null) goto L171;
        r3 = r126.hashCode();
    L171:
        int r127 = r125 + r3;
        this.hashCode = r127;
        return r127;
    L167:
        r124 = 0;
        goto L168
    L163:
        r121 = 0;
        goto L164
    L159:
        r118 = 0;
        goto L160
    L155:
        r115 = 0;
        goto L156
    L151:
        r112 = 0;
        goto L152
    L147:
        r109 = 0;
        goto L148
    L143:
        r106 = 0;
        goto L144
    L139:
        r103 = 0;
        goto L140
    L135:
        r100 = 0;
        goto L136
    L131:
        r97 = 0;
        goto L132
    L127:
        r94 = 0;
        goto L128
    L123:
        r91 = 0;
        goto L124
    L119:
        r88 = 0;
        goto L120
    L115:
        r85 = 0;
        goto L116
    L111:
        r82 = 0;
        goto L112
    L107:
        r79 = 0;
        goto L108
    L103:
        r76 = 0;
        goto L104
    L99:
        r73 = 0;
        goto L100
    L95:
        r70 = 0;
        goto L96
    L91:
        r67 = 0;
        goto L92
    L87:
        r64 = 0;
        goto L88
    L83:
        r61 = 0;
        goto L84
    L79:
        r58 = 0;
        goto L80
    L75:
        r55 = 0;
        goto L76
    L71:
        r52 = 0;
        goto L72
    L67:
        r49 = 0;
        goto L68
    L63:
        r46 = 0;
        goto L64
    L59:
        r43 = 0;
        goto L60
    L55:
        r40 = 0;
        goto L56
    L51:
        r37 = 0;
        goto L52
    L47:
        r34 = 0;
        goto L48
    L43:
        r31 = 0;
        goto L44
    L39:
        r28 = 0;
        goto L40
    L35:
        r25 = 0;
        goto L36
    L31:
        r22 = 0;
        goto L32
    L27:
        r19 = 0;
        goto L28
    L23:
        r16 = 0;
        goto L24
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L173:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.song_id = this.song_id;
        r0.song_name = this.song_name;
        r0.artist_name = this.artist_name;
        r0.duration_in_sec = this.duration_in_sec.longValue();
        r0.upload_by = this.upload_by;
        r0.cover_image_url = this.cover_image_url;
        r0.song_lang = this.song_lang;
        r0.album_name = this.album_name;
        r0.singers = Internal.copyOf(this.singers);
        r0.bitrate_in_kbps = this.bitrate_in_kbps.longValue();
        r0.publish_year = this.publish_year.longValue();
        r0.genre = this.genre;
        Builder.access$002(r0, this._genre_value);
        r0.song_lang2 = this.song_lang2;
        Builder.access$102(r0, this._song_lang2_value);
        r0.award = this.award;
        Builder.access$202(r0, this._award_value);
        r0.quality = this.quality;
        Builder.access$302(r0, this._quality_value);
        r0.song_status = this.song_status;
        Builder.access$402(r0, this._song_status_value);
        r0.copyright = this.copyright.booleanValue();
        r0.lyric_url = this.lyric_url;
        r0.lyric_md5 = this.lyric_md5;
        r0.lyric_len = this.lyric_len.longValue();
        r0.audio_url = this.audio_url;
        r0.audio_md5 = this.audio_md5;
        r0.audio_len = this.audio_len.longValue();
        r0.instrumental_url = this.instrumental_url;
        r0.instrumental_md5 = this.instrumental_md5;
        r0.instrumental_len = this.instrumental_len.longValue();
        r0.bitrate_url = Internal.copyOf(this.bitrate_url);
        r0.pkg_url = this.pkg_url;
        r0.pkg_md5 = this.pkg_md5;
        r0.pkg_len = this.pkg_len.longValue();
        r0.pitch_url = this.pitch_url;
        r0.pitch_md5 = this.pitch_md5;
        r0.pitch_len = this.pitch_len.longValue();
        r0.abtest_pkg_url = this.abtest_pkg_url;
        r0.abtest_pkg_md5 = this.abtest_pkg_md5;
        r0.abtest_pkg_len = this.abtest_pkg_len.longValue();
        r0.abtest_instrumental_url = this.abtest_instrumental_url;
        r0.abtest_instrumental_md5 = this.abtest_instrumental_md5;
        r0.abtest_instrumental_len = this.abtest_instrumental_len.longValue();
        r0.song_writers = this.song_writers;
        r0.composer = this.composer;
        r0.rhythm_url = this.rhythm_url;
        r0.rhythm_md5 = this.rhythm_md5;
        r0.rhythm_len = this.rhythm_len.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
