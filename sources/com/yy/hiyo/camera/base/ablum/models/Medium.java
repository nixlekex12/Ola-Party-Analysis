package com.yy.hiyo.camera.base.ablum.models;

import android.content.Context;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import java.io.Serializable;
import java.util.Calendar;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes6.dex */
@Entity
public final class Medium extends b implements Serializable {

    @NotNull
    public static final a Companion = null;
    private static final long serialVersionUID = -6553149366975655L;

    @ColumnInfo
    private long deletedTS;

    @PrimaryKey
    @Nullable
    private Long id;

    @ColumnInfo
    private boolean isFavorite;

    @ColumnInfo
    private final long modified;

    @ColumnInfo
    @NotNull
    private String name;

    @ColumnInfo
    @NotNull
    private String parentPath;

    @ColumnInfo
    @NotNull
    private String path;

    @ColumnInfo
    private final long size;

    @ColumnInfo
    private long taken;

    @ColumnInfo
    private final int type;

    @ColumnInfo
    private final int videoDuration;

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

    public Medium(@Nullable Long r6, @NotNull String r7, @NotNull String r8, @NotNull String r9, long r10, long r12, long r14, int r16, int r17, boolean r18, long r19) {
        Intrinsics.checkNotNullParameter(r7, "name");
        Intrinsics.checkNotNullParameter(r8, "path");
        Intrinsics.checkNotNullParameter(r9, "parentPath");
        this.id = r6;
        this.name = r7;
        this.path = r8;
        this.parentPath = r9;
        this.modified = r10;
        this.taken = r12;
        this.size = r14;
        this.type = r16;
        this.videoDuration = r17;
        this.isFavorite = r18;
        this.deletedTS = r19;
    }

    public static /* synthetic */ Medium copy$default(Medium r16, Long r17, String r18, String r19, String r20, long r21, long r23, long r25, int r27, int r28, boolean r29, long r30, int r32, Object r33) {
        if ((r32 & 1) == 0) goto L5;
        Long r2 = r16.id;
    L7:
        if ((r32 & 2) == 0) goto L9;
        String r3 = r16.name;
    L11:
        if ((r32 & 4) == 0) goto L13;
        String r4 = r16.path;
    L15:
        if ((r32 & 8) == 0) goto L17;
        String r5 = r16.parentPath;
    L19:
        if ((r32 & 16) == 0) goto L21;
        long r6 = r16.modified;
    L23:
        if ((r32 & 32) == 0) goto L25;
        long r8 = r16.taken;
    L27:
        if ((r32 & 64) == 0) goto L29;
        long r10 = r16.size;
    L31:
        if ((r32 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        int r12 = r16.type;
    L35:
        if ((r32 & 256) == 0) goto L37;
        int r13 = r16.videoDuration;
    L39:
        if ((r32 & 512) == 0) goto L41;
        boolean r14 = r16.isFavorite;
    L42:
        boolean r210 = r14;
        if ((r32 & Segment.SHARE_MINIMUM) == 0) goto L45;
        long r15 = r16.deletedTS;
    L47:
        return r16.copy(r2, r3, r4, r5, r6, r8, r10, r12, r13, r210, r15);
    L45:
        r15 = r30;
        goto L47
    L41:
        r14 = r29;
        goto L42
    L37:
        r13 = r28;
        goto L39
    L33:
        r12 = r27;
        goto L35
    L29:
        r10 = r25;
        goto L31
    L25:
        r8 = r23;
        goto L27
    L21:
        r6 = r21;
        goto L23
    L17:
        r5 = r20;
        goto L19
    L13:
        r4 = r19;
        goto L15
    L9:
        r3 = r18;
        goto L11
    L5:
        r2 = r17;
        goto L7
    }

    private final String getDayStartTS(long r2, boolean r4) {
        Calendar r0 = Calendar.getInstance(Locale.ENGLISH);
        r0.setTimeInMillis(r2);
        r0.set(11, 0);
        r0.set(12, 0);
        r0.set(13, 0);
        r0.set(14, 0);
        if (r4 == false) goto L6;
        r0.set(5, 1);
    L6:
        return String.valueOf(r0.getTimeInMillis());
    }

    @Nullable
    public final Long component1() {
        return this.id;
    }

    public final boolean component10() {
        return this.isFavorite;
    }

    public final long component11() {
        return this.deletedTS;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    @NotNull
    public final String component3() {
        return this.path;
    }

    @NotNull
    public final String component4() {
        return this.parentPath;
    }

    public final long component5() {
        return this.modified;
    }

    public final long component6() {
        return this.taken;
    }

    public final long component7() {
        return this.size;
    }

    public final int component8() {
        return this.type;
    }

    public final int component9() {
        return this.videoDuration;
    }

    @NotNull
    public final Medium copy(@Nullable Long r18, @NotNull String r19, @NotNull String r20, @NotNull String r21, long r22, long r24, long r26, int r28, int r29, boolean r30, long r31) {
        Intrinsics.checkNotNullParameter(r19, "name");
        Intrinsics.checkNotNullParameter(r20, "path");
        Intrinsics.checkNotNullParameter(r21, "parentPath");
        return new Medium(r18, r19, r20, r21, r22, r24, r26, r28, r29, r30, r31);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof Medium) == true) goto L8;
        return false;
    L8:
        Medium r9 = (Medium) r8;
        if (Intrinsics.c(this.id, r9.id) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.name, r9.name) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.path, r9.path) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.parentPath, r9.parentPath) == true) goto L21;
        return false;
    L21:
        if (this.modified == r9.modified) goto L24;
        return false;
    L24:
        if (this.taken == r9.taken) goto L27;
        return false;
    L27:
        if (this.size == r9.size) goto L30;
        return false;
    L30:
        if (this.type == r9.type) goto L33;
        return false;
    L33:
        if (this.videoDuration == r9.videoDuration) goto L36;
        return false;
    L36:
        if (this.isFavorite == r9.isFavorite) goto L39;
        return false;
    L39:
        if (this.deletedTS == r9.deletedTS) goto L41;
        return false;
    L41:
        return true;
    }

    @NotNull
    public final String getBubbleText(int r3, @NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        if ((r3 & 1) == 0) goto L6;
        return this.name;
    L6:
        if ((r3 & 32) == 0) goto L9;
        return this.path;
    L9:
        if ((r3 & 4) == 0) goto L12;
        return com.yy.hiyo.camera.base.ablum.extensions.a.b(this.size);
    L12:
        if ((r3 & 2) == 0) goto L14;
        long r0 = this.modified;
    L16:
        return com.yy.hiyo.camera.base.ablum.extensions.a.a(r0, r4);
    L14:
        r0 = this.taken;
        goto L16
    }

    public final long getDeletedTS() {
        return this.deletedTS;
    }

    @NotNull
    public final String getFilenameExtension(@NotNull String r8) {
        Intrinsics.checkNotNullParameter(r8, "<this>");
        String r9 = r8.substring(h.n0(r8, ".", 0, false, 6, null) + 1);
        Intrinsics.checkNotNullExpressionValue(r9, "this as java.lang.String).substring(startIndex)");
        return r9;
    }

    @NotNull
    public final String getGroupingKey(int r5) {
        if ((r5 & 2) == 0) goto L7;
        long r2 = this.modified;
    L27:
        return getDayStartTS(r2, false);
    L7:
        if ((r5 & 64) == 0) goto L11;
        long r0 = this.modified;
    L28:
        return getDayStartTS(r0, true);
    L11:
        if ((r5 & 4) == 0) goto L14;
        r2 = this.taken;
        goto L27
    L14:
        if ((r5 & TJ.FLAG_FORCESSE3) == 0) goto L17;
        r0 = this.taken;
        goto L28
    L17:
        if ((r5 & 8) == 0) goto L20;
        return String.valueOf(this.type);
    L20:
        if ((r5 & 16) == 0) goto L23;
        String r6 = getFilenameExtension(this.name).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(r6, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return r6;
    L23:
        if ((r5 & 32) != 0) goto L31;
        return "";
    L31:
        return this.parentPath;
    }

    @Nullable
    public final Long getId() {
        return this.id;
    }

    public final boolean getIsInRecycleBin() {
        if (this.deletedTS == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final long getModified() {
        return this.modified;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getParentPath() {
        return this.parentPath;
    }

    @NotNull
    public final String getPath() {
        return this.path;
    }

    public final long getSize() {
        return this.size;
    }

    public final long getTaken() {
        return this.taken;
    }

    public final int getType() {
        return this.type;
    }

    public final int getVideoDuration() {
        return this.videoDuration;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [int] */
    /* JADX WARN: Type inference failed for: r1v15, types: [int] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    public int hashCode() {
        Long r0 = this.id;
        if (r0 != null) goto L5;
        int r1 = 0;
    L6:
        int r2 = ((((((((((((((((r1 * 31) + this.name.hashCode()) * 31) + this.path.hashCode()) * 31) + this.parentPath.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.modified)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.taken)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.size)) * 31) + this.type) * 31) + this.videoDuration) * 31;
        boolean r3 = this.isFavorite;
        ?? r4 = r3;
        if (r3 == false) goto L10;
        r4 = 1;
    L10:
        return ((r2 + r4) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.deletedTS);
    L5:
        r1 = r0.hashCode();
        goto L6
    }

    public final boolean isFavorite() {
        return this.isFavorite;
    }

    public final boolean isGIF() {
        if (this.type != 4) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean isHidden() {
        return h.O0(this.name, '.', false, 2, null);
    }

    public final boolean isImage() {
        if (this.type == 1) goto L7;
        return false;
    L7:
        return true;
    }

    public final boolean isRaw() {
        if (this.type != 8) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean isSVG() {
        if (this.type != 16) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean isVideo() {
        if (this.type != 2) goto L5;
        return true;
    L5:
        return false;
    }

    public final void setDeletedTS(long r1) {
        this.deletedTS = r1;
    }

    public final void setFavorite(boolean r1) {
        this.isFavorite = r1;
    }

    public final void setId(@Nullable Long r1) {
        this.id = r1;
    }

    public final void setName(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.name = r2;
    }

    public final void setParentPath(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.parentPath = r2;
    }

    public final void setPath(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.path = r2;
    }

    public final void setTaken(long r1) {
        this.taken = r1;
    }

    @NotNull
    public String toString() {
        return "Medium(id=" + this.id + ", name=" + this.name + ", path=" + this.path + ", parentPath=" + this.parentPath + ", modified=" + this.modified + ", taken=" + this.taken + ", size=" + this.size + ", type=" + this.type + ", videoDuration=" + this.videoDuration + ", isFavorite=" + this.isFavorite + ", deletedTS=" + this.deletedTS + ')';
    }
}
