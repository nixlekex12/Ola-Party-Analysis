package com.yy.appbase.data;

import com.yy.base.utils.DontProguardClass;
import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;
import io.objectbox.annotation.Index;
import io.objectbox.annotation.NameInDb;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
@Entity
public final class ThemeHistoryDbBean implements b {

    @Id
    @JvmField
    public long id;

    @Index
    @NameInDb
    @NotNull
    private String themeId;

    @NameInDb
    private long timestamp;

    public ThemeHistoryDbBean(long r2, @NotNull String r4, long r5) {
        Intrinsics.checkNotNullParameter(r4, "themeId");
        this.id = r2;
        this.themeId = r4;
        this.timestamp = r5;
    }

    public /* synthetic */ ThemeHistoryDbBean(long r7, String r9, long r10, int r12, DefaultConstructorMarker r13) {
        if ((r12 & 1) == 0) goto L5;
        r7 = 0;
    L5:
        long r1 = r7;
        if ((r12 & 4) == 0) goto L8;
        r10 = System.currentTimeMillis();
    L8:
        this(r1, r9, r10);
    }

    public static /* synthetic */ ThemeHistoryDbBean copy$default(ThemeHistoryDbBean r6, long r7, String r9, long r10, int r12, Object r13) {
        if ((r12 & 1) == 0) goto L5;
        r7 = r6.id;
    L5:
        long r1 = r7;
        if ((r12 & 2) == 0) goto L8;
        r9 = r6.themeId;
    L8:
        String r3 = r9;
        if ((r12 & 4) == 0) goto L12;
        r10 = r6.timestamp;
    L12:
        return r6.copy(r1, r3, r10);
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ boolean canDelete() {
        return a.a(this);
    }

    public final long component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.themeId;
    }

    public final long component3() {
        return this.timestamp;
    }

    @NotNull
    public final ThemeHistoryDbBean copy(long r8, @NotNull String r10, long r11) {
        Intrinsics.checkNotNullParameter(r10, "themeId");
        return new ThemeHistoryDbBean(r8, r10, r11);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof ThemeHistoryDbBean) == true) goto L8;
        return false;
    L8:
        ThemeHistoryDbBean r9 = (ThemeHistoryDbBean) r8;
        if (this.id == r9.id) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.themeId, r9.themeId) == true) goto L15;
        return false;
    L15:
        if (this.timestamp == r9.timestamp) goto L17;
        return false;
    L17:
        return true;
    }

    @Override // com.yy.appbase.data.b
    public long getId() {
        return this.id;
    }

    @Override // com.yy.appbase.data.b
    @NotNull
    public Object getIndex() {
        return this.themeId;
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ long getLongIndex() {
        return a.b(this);
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ int getMaxStoreNum() {
        return a.c(this);
    }

    @NotNull
    public final String getThemeId() {
        return this.themeId;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return (((androidx.privacysandbox.ads.adservices.adselection.b.a(this.id) * 31) + this.themeId.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.timestamp);
    }

    @Override // com.yy.appbase.data.b
    public void setId(long r1) {
        this.id = r1;
    }

    public final void setThemeId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.themeId = r2;
    }

    public final void setTimestamp(long r1) {
        this.timestamp = r1;
    }

    @NotNull
    public String toString() {
        return "ThemeHistoryDbBean(id=" + this.id + ", themeId=" + this.themeId + ", timestamp=" + this.timestamp + ')';
    }
}
