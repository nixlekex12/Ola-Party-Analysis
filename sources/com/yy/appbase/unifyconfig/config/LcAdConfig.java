package com.yy.appbase.unifyconfig.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Parcelize
public final class LcAdConfig implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<LcAdConfig> CREATOR = null;

    @SerializedName("countdown_time")
    private final int countdownTime;

    @SerializedName("target_gids")
    @Nullable
    private final List<String> gids;

    @SerializedName("image_url")
    @NotNull
    private final String imageUrl;

    @SerializedName("lc_package_id")
    @NotNull
    private final String lcPackageId;

    @SerializedName("jump_link")
    @NotNull
    private final String link;

    @SerializedName("window_bg_color")
    @Nullable
    private final String windowBgColor;

    public static final class a implements Parcelable.Creator<LcAdConfig> {
        public a() {
        }

        @NotNull
        public final LcAdConfig a(@NotNull Parcel r9) {
            Intrinsics.checkNotNullParameter(r9, "parcel");
            return new LcAdConfig(r9.readString(), r9.createStringArrayList(), r9.readString(), r9.readString(), r9.readInt(), r9.readString());
        }

        @NotNull
        public final LcAdConfig[] b(int r1) {
            return new LcAdConfig[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ LcAdConfig createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ LcAdConfig[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public LcAdConfig(@NotNull String r2, @Nullable List<String> r3, @NotNull String r4, @NotNull String r5, int r6, @Nullable String r7) {
        Intrinsics.checkNotNullParameter(r2, "imageUrl");
        Intrinsics.checkNotNullParameter(r4, "link");
        Intrinsics.checkNotNullParameter(r5, "lcPackageId");
        this.imageUrl = r2;
        this.gids = r3;
        this.link = r4;
        this.lcPackageId = r5;
        this.countdownTime = r6;
        this.windowBgColor = r7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LcAdConfig copy$default(LcAdConfig r4, String r5, List r6, String r7, String r8, int r9, String r10, int r11, Object r12) {
        if ((r11 & 1) == 0) goto L6;
        r5 = r4.imageUrl;
    L6:
        if ((r11 & 2) == 0) goto L8;
        r6 = r4.gids;
    L8:
        List r13 = r6;
        if ((r11 & 4) == 0) goto L11;
        r7 = r4.link;
    L11:
        String r0 = r7;
        if ((r11 & 8) == 0) goto L14;
        r8 = r4.lcPackageId;
    L14:
        String r1 = r8;
        if ((r11 & 16) == 0) goto L17;
        r9 = r4.countdownTime;
    L17:
        int r2 = r9;
        if ((r11 & 32) == 0) goto L20;
        r10 = r4.windowBgColor;
    L20:
        String r14 = r5;
        return r4.copy(r14, r13, r0, r1, r2, r10);
    }

    @NotNull
    public final String component1() {
        return this.imageUrl;
    }

    @Nullable
    public final List<String> component2() {
        return this.gids;
    }

    @NotNull
    public final String component3() {
        return this.link;
    }

    @NotNull
    public final String component4() {
        return this.lcPackageId;
    }

    public final int component5() {
        return this.countdownTime;
    }

    @Nullable
    public final String component6() {
        return this.windowBgColor;
    }

    @NotNull
    public final LcAdConfig copy(@NotNull String r9, @Nullable List<String> r10, @NotNull String r11, @NotNull String r12, int r13, @Nullable String r14) {
        Intrinsics.checkNotNullParameter(r9, "imageUrl");
        Intrinsics.checkNotNullParameter(r11, "link");
        Intrinsics.checkNotNullParameter(r12, "lcPackageId");
        return new LcAdConfig(r9, r10, r11, r12, r13, r14);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof LcAdConfig) == true) goto L8;
        return false;
    L8:
        LcAdConfig r6 = (LcAdConfig) r5;
        if (Intrinsics.c(this.imageUrl, r6.imageUrl) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.gids, r6.gids) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.link, r6.link) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.lcPackageId, r6.lcPackageId) == true) goto L21;
        return false;
    L21:
        if (this.countdownTime == r6.countdownTime) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.windowBgColor, r6.windowBgColor) == true) goto L26;
        return false;
    L26:
        return true;
    }

    public final int getCountdownTime() {
        return this.countdownTime;
    }

    @Nullable
    public final List<String> getGids() {
        return this.gids;
    }

    @NotNull
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @NotNull
    public final String getLcPackageId() {
        return this.lcPackageId;
    }

    @NotNull
    public final String getLink() {
        return this.link;
    }

    @Nullable
    public final String getWindowBgColor() {
        return this.windowBgColor;
    }

    public int hashCode() {
        int r0 = this.imageUrl.hashCode() * 31;
        List<String> r1 = this.gids;
        int r2 = 0;
        if (r1 != null) goto L5;
        int r3 = 0;
    L6:
        int r4 = (((((((r0 + r3) * 31) + this.link.hashCode()) * 31) + this.lcPackageId.hashCode()) * 31) + this.countdownTime) * 31;
        String r5 = this.windowBgColor;
        if (r5 == null) goto L11;
        r2 = r5.hashCode();
    L11:
        return r4 + r2;
    L5:
        r3 = r1.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "LcAdConfig(imageUrl=" + this.imageUrl + ", gids=" + this.gids + ", link=" + this.link + ", lcPackageId=" + this.lcPackageId + ", countdownTime=" + this.countdownTime + ", windowBgColor=" + this.windowBgColor + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "out");
        r1.writeString(this.imageUrl);
        r1.writeStringList(this.gids);
        r1.writeString(this.link);
        r1.writeString(this.lcPackageId);
        r1.writeInt(this.countdownTime);
        r1.writeString(this.windowBgColor);
    }
}
