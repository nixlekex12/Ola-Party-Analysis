package com.yy.socialplatformbase.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
@Parcelize
public final class BBSShareData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<BBSShareData> CREATOR = null;

    @SerializedName("gameId")
    @NotNull
    private final String gameId;

    @SerializedName("imgPath")
    @NotNull
    private final String imgPath;

    @SerializedName("innerMode")
    private final int innerMode;

    @SerializedName("jumpLink")
    @NotNull
    private final String jumpLink;

    @SerializedName("otherUid")
    private final long otherUid;

    @SerializedName("score")
    private final int score;
    private int sourceType;

    @SerializedName("star")
    private final int star;

    @SerializedName("tagId")
    @NotNull
    private final String tagId;

    @SerializedName("videoPath")
    @NotNull
    private final String videoPath;

    public static final class a implements Parcelable.Creator<BBSShareData> {
        public a() {
        }

        @NotNull
        public final BBSShareData a(@NotNull Parcel r13) {
            Intrinsics.checkNotNullParameter(r13, "parcel");
            return new BBSShareData(r13.readString(), r13.readInt(), r13.readLong(), r13.readString(), r13.readString(), r13.readString(), r13.readString(), r13.readInt(), r13.readInt());
        }

        @NotNull
        public final BBSShareData[] b(int r1) {
            return new BBSShareData[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ BBSShareData createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ BBSShareData[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public BBSShareData() {
        this(null, 0, 0, null, null, null, null, 0, 0, 511, null);
    }

    public BBSShareData(@NotNull String r2, int r3, long r4, @NotNull String r6, @NotNull String r7, @NotNull String r8, @NotNull String r9, int r10, int r11) {
        Intrinsics.checkNotNullParameter(r2, "gameId");
        Intrinsics.checkNotNullParameter(r6, "jumpLink");
        Intrinsics.checkNotNullParameter(r7, "imgPath");
        Intrinsics.checkNotNullParameter(r8, "videoPath");
        Intrinsics.checkNotNullParameter(r9, "tagId");
        this.gameId = r2;
        this.innerMode = r3;
        this.otherUid = r4;
        this.jumpLink = r6;
        this.imgPath = r7;
        this.videoPath = r8;
        this.tagId = r9;
        this.score = r10;
        this.star = r11;
    }

    public /* synthetic */ BBSShareData(String r12, int r13, long r14, String r16, String r17, String r18, String r19, int r20, int r21, int r22, DefaultConstructorMarker r23) {
        String r2 = "";
        if ((r22 & 1) == 0) goto L5;
        String r1 = "";
    L7:
        if ((r22 & 2) == 0) goto L9;
        int r3 = -1;
    L11:
        if ((r22 & 4) == 0) goto L13;
        long r4 = 0;
    L15:
        if ((r22 & 8) == 0) goto L17;
        String r6 = "";
    L19:
        if ((r22 & 16) == 0) goto L21;
        String r7 = "";
    L23:
        if ((r22 & 32) == 0) goto L25;
        String r8 = "";
    L27:
        if ((r22 & 64) != 0) goto L30;
        r2 = r19;
    L30:
        int r10 = 0;
        if ((r22 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        int r9 = 0;
    L35:
        if ((r22 & 256) != 0) goto L38;
        r10 = r21;
    L38:
        this(r1, r3, r4, r6, r7, r8, r2, r9, r10);
        return;
    L33:
        r9 = r20;
        goto L35
    L25:
        r8 = r18;
        goto L27
    L21:
        r7 = r17;
        goto L23
    L17:
        r6 = r16;
        goto L19
    L13:
        r4 = r14;
        goto L15
    L9:
        r3 = r13;
        goto L11
    L5:
        r1 = r12;
        goto L7
    }

    public static /* synthetic */ BBSShareData copy$default(BBSShareData r11, String r12, int r13, long r14, String r16, String r17, String r18, String r19, int r20, int r21, int r22, Object r23) {
        if ((r22 & 1) == 0) goto L5;
        String r2 = r11.gameId;
    L7:
        if ((r22 & 2) == 0) goto L9;
        int r3 = r11.innerMode;
    L11:
        if ((r22 & 4) == 0) goto L13;
        long r4 = r11.otherUid;
    L15:
        if ((r22 & 8) == 0) goto L17;
        String r6 = r11.jumpLink;
    L19:
        if ((r22 & 16) == 0) goto L21;
        String r7 = r11.imgPath;
    L23:
        if ((r22 & 32) == 0) goto L25;
        String r8 = r11.videoPath;
    L27:
        if ((r22 & 64) == 0) goto L29;
        String r9 = r11.tagId;
    L31:
        if ((r22 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        int r10 = r11.score;
    L35:
        if ((r22 & 256) == 0) goto L37;
        int r1 = r11.star;
    L39:
        return r11.copy(r2, r3, r4, r6, r7, r8, r9, r10, r1);
    L37:
        r1 = r21;
        goto L39
    L33:
        r10 = r20;
        goto L35
    L29:
        r9 = r19;
        goto L31
    L25:
        r8 = r18;
        goto L27
    L21:
        r7 = r17;
        goto L23
    L17:
        r6 = r16;
        goto L19
    L13:
        r4 = r14;
        goto L15
    L9:
        r3 = r13;
        goto L11
    L5:
        r2 = r12;
        goto L7
    }

    public static /* synthetic */ void getSourceType$annotations() {
    }

    @NotNull
    public final String component1() {
        return this.gameId;
    }

    public final int component2() {
        return this.innerMode;
    }

    public final long component3() {
        return this.otherUid;
    }

    @NotNull
    public final String component4() {
        return this.jumpLink;
    }

    @NotNull
    public final String component5() {
        return this.imgPath;
    }

    @NotNull
    public final String component6() {
        return this.videoPath;
    }

    @NotNull
    public final String component7() {
        return this.tagId;
    }

    public final int component8() {
        return this.score;
    }

    public final int component9() {
        return this.star;
    }

    @NotNull
    public final BBSShareData copy(@NotNull String r13, int r14, long r15, @NotNull String r17, @NotNull String r18, @NotNull String r19, @NotNull String r20, int r21, int r22) {
        Intrinsics.checkNotNullParameter(r13, "gameId");
        Intrinsics.checkNotNullParameter(r17, "jumpLink");
        Intrinsics.checkNotNullParameter(r18, "imgPath");
        Intrinsics.checkNotNullParameter(r19, "videoPath");
        Intrinsics.checkNotNullParameter(r20, "tagId");
        return new BBSShareData(r13, r14, r15, r17, r18, r19, r20, r21, r22);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof BBSShareData) == true) goto L8;
        return false;
    L8:
        BBSShareData r9 = (BBSShareData) r8;
        if (Intrinsics.c(this.gameId, r9.gameId) == true) goto L12;
        return false;
    L12:
        if (this.innerMode == r9.innerMode) goto L15;
        return false;
    L15:
        if (this.otherUid == r9.otherUid) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.jumpLink, r9.jumpLink) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.imgPath, r9.imgPath) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.videoPath, r9.videoPath) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.tagId, r9.tagId) == true) goto L30;
        return false;
    L30:
        if (this.score == r9.score) goto L33;
        return false;
    L33:
        if (this.star == r9.star) goto L35;
        return false;
    L35:
        return true;
    }

    @NotNull
    public final String getGameId() {
        return this.gameId;
    }

    @NotNull
    public final String getImgPath() {
        return this.imgPath;
    }

    public final int getInnerMode() {
        return this.innerMode;
    }

    @NotNull
    public final String getJumpLink() {
        return this.jumpLink;
    }

    public final long getOtherUid() {
        return this.otherUid;
    }

    public final int getScore() {
        return this.score;
    }

    public final int getSourceType() {
        return this.sourceType;
    }

    public final int getStar() {
        return this.star;
    }

    @NotNull
    public final String getTagId() {
        return this.tagId;
    }

    @NotNull
    public final String getVideoPath() {
        return this.videoPath;
    }

    public int hashCode() {
        return (((((((((((((((this.gameId.hashCode() * 31) + this.innerMode) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.otherUid)) * 31) + this.jumpLink.hashCode()) * 31) + this.imgPath.hashCode()) * 31) + this.videoPath.hashCode()) * 31) + this.tagId.hashCode()) * 31) + this.score) * 31) + this.star;
    }

    public final void setSourceType(int r1) {
        this.sourceType = r1;
    }

    @NotNull
    public String toString() {
        return "BBSShareData(gameId=" + this.gameId + ", innerMode=" + this.innerMode + ", otherUid=" + this.otherUid + ", jumpLink=" + this.jumpLink + ", imgPath=" + this.imgPath + ", videoPath=" + this.videoPath + ", tagId=" + this.tagId + ", score=" + this.score + ", star=" + this.star + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "out");
        r3.writeString(this.gameId);
        r3.writeInt(this.innerMode);
        r3.writeLong(this.otherUid);
        r3.writeString(this.jumpLink);
        r3.writeString(this.imgPath);
        r3.writeString(this.videoPath);
        r3.writeString(this.tagId);
        r3.writeInt(this.score);
        r3.writeInt(this.star);
    }
}
