package com.yy.hiyo.match_game.base.bean;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class MatchGameItemBean implements Parcelable {

    @NotNull
    public static final a CREATOR = null;

    @Nullable
    private String coverUrl;

    @Nullable
    private final String gid;

    @Nullable
    private String name;
    private boolean selected;

    public static final class a implements Parcelable.Creator<MatchGameItemBean> {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public MatchGameItemBean a(@NotNull Parcel r2) {
            Intrinsics.checkNotNullParameter(r2, "parcel");
            return new MatchGameItemBean(r2);
        }

        @NotNull
        public MatchGameItemBean[] b(int r1) {
            return new MatchGameItemBean[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ MatchGameItemBean createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ MatchGameItemBean[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a(null);
    }

    public MatchGameItemBean(@NotNull Parcel r4) {
        Intrinsics.checkNotNullParameter(r4, "parcel");
        String r0 = r4.readString();
        String r1 = r4.readString();
        String r2 = r4.readString();
        if (r4.readByte() == 0) goto L5;
        boolean r5 = true;
    L6:
        this(r0, r1, r2, r5);
        return;
    L5:
        r5 = false;
        goto L6
    }

    public MatchGameItemBean(@Nullable String r1, @Nullable String r2, @Nullable String r3, boolean r4) {
        this.gid = r1;
        this.name = r2;
        this.coverUrl = r3;
        this.selected = r4;
    }

    public /* synthetic */ MatchGameItemBean(String r2, String r3, String r4, boolean r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 2) == 0) goto L6;
        r3 = "";
    L6:
        if ((r6 & 4) == 0) goto L9;
        r4 = "";
    L9:
        if ((r6 & 8) == 0) goto L11;
        r5 = false;
    L11:
        this(r2, r3, r4, r5);
    }

    public static /* synthetic */ MatchGameItemBean copy$default(MatchGameItemBean r0, String r1, String r2, String r3, boolean r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = r0.gid;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r2 = r0.name;
    L9:
        if ((r5 & 4) == 0) goto L12;
        r3 = r0.coverUrl;
    L12:
        if ((r5 & 8) == 0) goto L15;
        r4 = r0.selected;
    L15:
        return r0.copy(r1, r2, r3, r4);
    }

    @Nullable
    public final String component1() {
        return this.gid;
    }

    @Nullable
    public final String component2() {
        return this.name;
    }

    @Nullable
    public final String component3() {
        return this.coverUrl;
    }

    public final boolean component4() {
        return this.selected;
    }

    @NotNull
    public final MatchGameItemBean copy(@Nullable String r2, @Nullable String r3, @Nullable String r4, boolean r5) {
        return new MatchGameItemBean(r2, r3, r4, r5);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof MatchGameItemBean) == true) goto L8;
        return false;
    L8:
        MatchGameItemBean r6 = (MatchGameItemBean) r5;
        if (Intrinsics.c(this.gid, r6.gid) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.name, r6.name) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.coverUrl, r6.coverUrl) == true) goto L18;
        return false;
    L18:
        if (this.selected == r6.selected) goto L20;
        return false;
    L20:
        return true;
    }

    @Nullable
    public final String getCoverUrl() {
        return this.coverUrl;
    }

    @Nullable
    public final String getGid() {
        return this.gid;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6 */
    public int hashCode() {
        String r0 = this.gid;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        int r3 = r2 * 31;
        String r4 = this.name;
        if (r4 != null) goto L9;
        int r5 = 0;
    L10:
        int r6 = (r3 + r5) * 31;
        String r7 = this.coverUrl;
        if (r7 == null) goto L14;
        r1 = r7.hashCode();
    L14:
        int r8 = (r6 + r1) * 31;
        boolean r9 = this.selected;
        ?? r10 = r9;
        if (r9 == false) goto L18;
        r10 = 1;
    L18:
        return r8 + r10;
    L9:
        r5 = r4.hashCode();
        goto L10
    L5:
        r2 = r0.hashCode();
        goto L6
    }

    public final void setCoverUrl(@Nullable String r1) {
        this.coverUrl = r1;
    }

    public final void setName(@Nullable String r1) {
        this.name = r1;
    }

    public final void setSelected(boolean r1) {
        this.selected = r1;
    }

    @NotNull
    public String toString() {
        return "MatchGameItemBean(gid=" + this.gid + ", name=" + this.name + ", coverUrl=" + this.coverUrl + ", selected=" + this.selected + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "parcel");
        r1.writeString(this.gid);
        r1.writeString(this.name);
        r1.writeString(this.coverUrl);
        r1.writeByte(this.selected ? 1 : 0);
    }
}
