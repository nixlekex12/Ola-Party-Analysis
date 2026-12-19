package com.yy.hiyo.channel.base.bean;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public final class ShareLinkBean {

    @SerializedName("desc")
    @NotNull
    private String desc;

    @SerializedName("openLink")
    @NotNull
    private final String openLink;

    @NotNull
    private final String originUrl;

    @SerializedName("thumb")
    @NotNull
    private final String thumb;

    @SerializedName("thumbH")
    private final int thumbH;

    @SerializedName("thumbW")
    private final int thumbW;

    @SerializedName("title")
    @NotNull
    private final String title;

    @SerializedName("type")
    private final int type;

    public ShareLinkBean(@NotNull String r2, @NotNull String r3, @NotNull String r4, int r5, int r6, @NotNull String r7, int r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r2, "desc");
        Intrinsics.checkNotNullParameter(r3, "openLink");
        Intrinsics.checkNotNullParameter(r4, "thumb");
        Intrinsics.checkNotNullParameter(r7, "title");
        Intrinsics.checkNotNullParameter(r9, "originUrl");
        this.desc = r2;
        this.openLink = r3;
        this.thumb = r4;
        this.thumbH = r5;
        this.thumbW = r6;
        this.title = r7;
        this.type = r8;
        this.originUrl = r9;
    }

    public /* synthetic */ ShareLinkBean(String r12, String r13, String r14, int r15, int r16, String r17, int r18, String r19, int r20, DefaultConstructorMarker r21) {
        if ((r20 & 1) == 0) goto L5;
        String r3 = "";
    L7:
        if ((r20 & 2) == 0) goto L9;
        String r4 = "";
    L11:
        if ((r20 & 4) == 0) goto L13;
        String r5 = "";
    L15:
        if ((r20 & 8) == 0) goto L17;
        int r6 = 0;
    L19:
        if ((r20 & 16) == 0) goto L21;
        int r7 = 0;
    L23:
        if ((r20 & 32) == 0) goto L25;
        String r8 = "";
    L27:
        if ((r20 & 64) == 0) goto L29;
        int r9 = 0;
    L30:
        this(r3, r4, r5, r6, r7, r8, r9, r19);
        return;
    L29:
        r9 = r18;
        goto L30
    L25:
        r8 = r17;
        goto L27
    L21:
        r7 = r16;
        goto L23
    L17:
        r6 = r15;
        goto L19
    L13:
        r5 = r14;
        goto L15
    L9:
        r4 = r13;
        goto L11
    L5:
        r3 = r12;
        goto L7
    }

    public static /* synthetic */ ShareLinkBean copy$default(ShareLinkBean r9, String r10, String r11, String r12, int r13, int r14, String r15, int r16, String r17, int r18, Object r19) {
        if ((r18 & 1) == 0) goto L5;
        String r2 = r9.desc;
    L7:
        if ((r18 & 2) == 0) goto L9;
        String r3 = r9.openLink;
    L11:
        if ((r18 & 4) == 0) goto L13;
        String r4 = r9.thumb;
    L15:
        if ((r18 & 8) == 0) goto L17;
        int r5 = r9.thumbH;
    L19:
        if ((r18 & 16) == 0) goto L21;
        int r6 = r9.thumbW;
    L23:
        if ((r18 & 32) == 0) goto L25;
        String r7 = r9.title;
    L27:
        if ((r18 & 64) == 0) goto L29;
        int r8 = r9.type;
    L31:
        if ((r18 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        String r1 = r9.originUrl;
    L35:
        return r9.copy(r2, r3, r4, r5, r6, r7, r8, r1);
    L33:
        r1 = r17;
        goto L35
    L29:
        r8 = r16;
        goto L31
    L25:
        r7 = r15;
        goto L27
    L21:
        r6 = r14;
        goto L23
    L17:
        r5 = r13;
        goto L19
    L13:
        r4 = r12;
        goto L15
    L9:
        r3 = r11;
        goto L11
    L5:
        r2 = r10;
        goto L7
    }

    @NotNull
    public final String component1() {
        return this.desc;
    }

    @NotNull
    public final String component2() {
        return this.openLink;
    }

    @NotNull
    public final String component3() {
        return this.thumb;
    }

    public final int component4() {
        return this.thumbH;
    }

    public final int component5() {
        return this.thumbW;
    }

    @NotNull
    public final String component6() {
        return this.title;
    }

    public final int component7() {
        return this.type;
    }

    @NotNull
    public final String component8() {
        return this.originUrl;
    }

    @NotNull
    public final ShareLinkBean copy(@NotNull String r11, @NotNull String r12, @NotNull String r13, int r14, int r15, @NotNull String r16, int r17, @NotNull String r18) {
        Intrinsics.checkNotNullParameter(r11, "desc");
        Intrinsics.checkNotNullParameter(r12, "openLink");
        Intrinsics.checkNotNullParameter(r13, "thumb");
        Intrinsics.checkNotNullParameter(r16, "title");
        Intrinsics.checkNotNullParameter(r18, "originUrl");
        return new ShareLinkBean(r11, r12, r13, r14, r15, r16, r17, r18);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ShareLinkBean) == true) goto L8;
        return false;
    L8:
        ShareLinkBean r6 = (ShareLinkBean) r5;
        if (Intrinsics.c(this.desc, r6.desc) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.openLink, r6.openLink) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.thumb, r6.thumb) == true) goto L18;
        return false;
    L18:
        if (this.thumbH == r6.thumbH) goto L21;
        return false;
    L21:
        if (this.thumbW == r6.thumbW) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.title, r6.title) == true) goto L27;
        return false;
    L27:
        if (this.type == r6.type) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.originUrl, r6.originUrl) == true) goto L32;
        return false;
    L32:
        return true;
    }

    @NotNull
    public final String getDesc() {
        return this.desc;
    }

    @NotNull
    public final String getOpenLink() {
        return this.openLink;
    }

    @NotNull
    public final String getOriginUrl() {
        return this.originUrl;
    }

    @NotNull
    public final String getThumb() {
        return this.thumb;
    }

    public final int getThumbH() {
        return this.thumbH;
    }

    public final int getThumbW() {
        return this.thumbW;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((((((((((this.desc.hashCode() * 31) + this.openLink.hashCode()) * 31) + this.thumb.hashCode()) * 31) + this.thumbH) * 31) + this.thumbW) * 31) + this.title.hashCode()) * 31) + this.type) * 31) + this.originUrl.hashCode();
    }

    public final void setDesc(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.desc = r2;
    }

    @NotNull
    public String toString() {
        return "ShareLinkBean(desc=" + this.desc + ", openLink=" + this.openLink + ", thumb=" + this.thumb + ", thumbH=" + this.thumbH + ", thumbW=" + this.thumbW + ", title=" + this.title + ", type=" + this.type + ", originUrl=" + this.originUrl + ')';
    }
}
