package com.yy.hiyo.bbs.base.bean.sectioninfo;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.utils.x1;
import com.yy.hiyo.videorecord.VideoRateInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Keep
@SourceDebugExtension
public final class VideoSectionInfo extends b {

    @NotNull
    public static final a Companion = null;
    private static final int DEFAULT_DOWNLOADED_RATED = 750000;

    @Nullable
    private byte[] mBlurSnap;

    @Nullable
    private String mBlurSnapUrl;

    @SerializedName("h")
    @Nullable
    private Integer mHeight;

    @SerializedName("l")
    @Nullable
    private Integer mLength;

    @SerializedName("mpd")
    @Nullable
    private String mMpdUrl;

    @SerializedName("song_id")
    @Nullable
    private String mMtvSongId;

    @SerializedName("rate")
    @Nullable
    private String mOriginRate;

    @SerializedName("rates")
    @Nullable
    private List<VideoRateInfo> mRates;

    @SerializedName("snap")
    @Nullable
    private String mSnap;

    @Nullable
    private String mSnapThumbnail;

    @SerializedName("song_name")
    @Nullable
    private String mSongName;

    @SerializedName(RemoteMessageConst.Notification.URL)
    @Nullable
    private String mUrl;

    @SerializedName("codec")
    @Nullable
    private String mVideoCodec;
    private long mVideoPlayStartPosition;

    @Nullable
    private com.yy.weight.span.d mVideoSize;

    @SerializedName("water_mark_rates")
    @Nullable
    private List<VideoRateInfo> mWaterMarkRates;

    @SerializedName("w")
    @Nullable
    private Integer mWidth;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public VideoSectionInfo() {
    }

    public static /* synthetic */ int a(Function2 r0, Object r1, Object r2) {
        return getDownloadVideoUrl$lambda$2(r0, r1, r2);
    }

    private final String getDownloadVideoUrl(List<VideoRateInfo> r6) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r7 = r6.iterator();
    L4:
        if (r7.hasNext() == false) goto L8;
        Object r1 = r7.next();
        if (Intrinsics.c(((VideoRateInfo) r1).getEncodeType(), "h264") == false) goto L4;
        r0.add(r1);
        goto L4
    L8:
        final AnonymousClass2 r8 = AnonymousClass2.INSTANCE;
        Iterator r9 = r.J0(r0, new q(r8)).iterator();
        VideoRateInfo r2 = null;
    L10:
        if (r9.hasNext() == false) goto L16;
        VideoRateInfo r3 = (VideoRateInfo) r9.next();
        if (r2 == null) goto L15;
        if (Math.abs(r2.getRateVal() - DEFAULT_DOWNLOADED_RATED) <= Math.abs(r3.getRateVal() - DEFAULT_DOWNLOADED_RATED)) goto L10;
    L15:
        r2 = r3;
        goto L10
    L16:
        if (r2 == null) goto L19;
        String r10 = r2.getUrl();
        if (r10 == null) goto L19;
        return r10;
    L19:
        return "";
    }

    private static final int getDownloadVideoUrl$lambda$2(Function2 r1, Object r2, Object r3) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        return ((Number) r1.invoke(r2, r3)).intValue();
    }

    private final com.yy.weight.span.d getNewVideoSize(Integer r5, Integer r6, Integer r7) {
        int r0 = com.yy.hiyo.bbs.bussiness.post.d.a.a();
        if (r5 == null) goto L35;
        if (r6 == null) goto L35;
        if (r5.intValue() <= 0) goto L35;
        if (r6.intValue() <= 0) goto L35;
        if (r7 == null) goto L19;
        if (r7.intValue() != 2) goto L19;
        float r8 = r0;
        float r9 = 0.882f;
    L16:
        float r10 = r8 * r9;
    L17:
        int r11 = (int) r10;
    L36:
        com.yy.weight.span.d r12 = com.yy.weight.span.d.a(r0, r11);
        Intrinsics.checkNotNullExpressionValue(r12, "of(showWidth, showHeight)");
        return r12;
    L19:
        if (r7 == null) goto L24;
        if (r7.intValue() != 3) goto L24;
    L34:
        r10 = r0 * 1.25f;
    L24:
        if (r7 == null) goto L30;
        if (r7.intValue() == 1) goto L34;
    L30:
        if (r5.intValue() <= r6.intValue()) goto L33;
        r8 = r0;
        r9 = 0.75f;
        goto L16
    L33:
        if (r5.intValue() < r6.intValue()) goto L34;
    L35:
        r11 = r0;
        goto L36
    }

    static /* synthetic */ com.yy.weight.span.d getNewVideoSize$default(VideoSectionInfo r0, Integer r1, Integer r2, Integer r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L6;
        r3 = 0;
    L6:
        return r0.getNewVideoSize(r1, r2, r3);
    }

    public static /* synthetic */ void initVideoSize$default(VideoSectionInfo r0, Integer r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = 0;
    L5:
        r0.initVideoSize(r1);
    }

    @NotNull
    public final String getDownloadVideoUrl() {
        List<VideoRateInfo> r0 = this.mWaterMarkRates;
        boolean r1 = false;
        if (r0 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        String r3 = "";
        if (r2 == false) goto L11;
        List<VideoRateInfo> r4 = this.mWaterMarkRates;
        Intrinsics.e(r4);
        String r5 = getDownloadVideoUrl(r4);
    L13:
        if (r5.length() != 0) goto L15;
        boolean r6 = true;
    L16:
        if (r6 == false) goto L26;
        List<VideoRateInfo> r7 = this.mRates;
        if (r7 != null) goto L20;
    L22:
        boolean r8 = false;
    L23:
        if (r8 == false) goto L26;
        List<VideoRateInfo> r9 = this.mRates;
        Intrinsics.e(r9);
        r5 = getDownloadVideoUrl(r9);
        goto L26
    L20:
        if ((!r7.isEmpty()) != true) goto L22;
        r8 = true;
    L26:
        if (r5.length() != 0) goto L28;
        r1 = true;
    L28:
        if (r1 == false) goto L35;
        String r10 = this.mUrl;
        if (r10 == null) goto L34;
        r3 = r10;
    L34:
        return r3;
    L35:
        return r5;
    L15:
        r6 = false;
        goto L16
    L11:
        r5 = "";
        goto L13
    L5:
        if ((!r0.isEmpty()) != true) goto L7;
        r2 = true;
        goto L8
    }

    @Nullable
    public final byte[] getMBlurSnap() {
        return this.mBlurSnap;
    }

    @Nullable
    public final String getMBlurSnapUrl() {
        return this.mBlurSnapUrl;
    }

    @Nullable
    public final Integer getMHeight() {
        return this.mHeight;
    }

    @Nullable
    public final Integer getMLength() {
        return this.mLength;
    }

    @Nullable
    public final String getMMpdUrl() {
        return this.mMpdUrl;
    }

    @Nullable
    public final String getMMtvSongId() {
        return this.mMtvSongId;
    }

    @Nullable
    public final String getMOriginRate() {
        return this.mOriginRate;
    }

    @Nullable
    public final List<VideoRateInfo> getMRates() {
        return this.mRates;
    }

    @Nullable
    public final String getMSnap() {
        return this.mSnap;
    }

    @Nullable
    public final String getMSnapThumbnail() {
        return this.mSnapThumbnail;
    }

    @Nullable
    public final String getMSongName() {
        return this.mSongName;
    }

    @Nullable
    public final String getMUrl() {
        return this.mUrl;
    }

    @Nullable
    public final String getMVideoCodec() {
        return this.mVideoCodec;
    }

    public final long getMVideoPlayStartPosition() {
        return this.mVideoPlayStartPosition;
    }

    @Nullable
    public final com.yy.weight.span.d getMVideoSize() {
        return this.mVideoSize;
    }

    @Nullable
    public final List<VideoRateInfo> getMWaterMarkRates() {
        return this.mWaterMarkRates;
    }

    @Nullable
    public final Integer getMWidth() {
        return this.mWidth;
    }

    public final void initVideoSize(@Nullable Integer r5) {
        com.yy.weight.span.d r6 = getNewVideoSize(this.mWidth, this.mHeight, r5);
        this.mSnapThumbnail = this.mSnap + x1.v(r6.a, r6.b, true);
        byte[] r0 = this.mBlurSnap;
        if (r0 == null) goto L10;
        boolean r1 = false;
        if (r0 != null) goto L7;
    L9:
        if (r1 == true) goto L10;
    L11:
        this.mVideoSize = r6;
        return;
    L7:
        if (r0.length != 0) goto L9;
        r1 = true;
    L10:
        this.mBlurSnapUrl = this.mSnap + x1.n(r6.a, r6.b, true);
        goto L11
    }

    public final void setMBlurSnap(@Nullable byte[] r1) {
        this.mBlurSnap = r1;
    }

    public final void setMBlurSnapUrl(@Nullable String r1) {
        this.mBlurSnapUrl = r1;
    }

    public final void setMHeight(@Nullable Integer r1) {
        this.mHeight = r1;
    }

    public final void setMLength(@Nullable Integer r1) {
        this.mLength = r1;
    }

    public final void setMMpdUrl(@Nullable String r1) {
        this.mMpdUrl = r1;
    }

    public final void setMMtvSongId(@Nullable String r1) {
        this.mMtvSongId = r1;
    }

    public final void setMOriginRate(@Nullable String r1) {
        this.mOriginRate = r1;
    }

    public final void setMRates(@Nullable List<VideoRateInfo> r1) {
        this.mRates = r1;
    }

    public final void setMSnap(@Nullable String r1) {
        this.mSnap = r1;
    }

    public final void setMSnapThumbnail(@Nullable String r1) {
        this.mSnapThumbnail = r1;
    }

    public final void setMSongName(@Nullable String r1) {
        this.mSongName = r1;
    }

    public final void setMUrl(@Nullable String r1) {
        this.mUrl = r1;
    }

    public final void setMVideoCodec(@Nullable String r1) {
        this.mVideoCodec = r1;
    }

    public final void setMVideoPlayStartPosition(long r1) {
        this.mVideoPlayStartPosition = r1;
    }

    public final void setMVideoSize(@Nullable com.yy.weight.span.d r1) {
        this.mVideoSize = r1;
    }

    public final void setMWaterMarkRates(@Nullable List<VideoRateInfo> r1) {
        this.mWaterMarkRates = r1;
    }

    public final void setMWidth(@Nullable Integer r1) {
        this.mWidth = r1;
    }
}
