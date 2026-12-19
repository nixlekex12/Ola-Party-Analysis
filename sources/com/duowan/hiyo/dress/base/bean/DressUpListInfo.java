package com.duowan.hiyo.dress.base.bean;

import androidx.annotation.Keep;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@SourceDebugExtension
public final class DressUpListInfo {

    @NotNull
    private final List<DressUpInfo> dressList;

    @Nullable
    private final List<DressFaceBSInfo> faceBSList;
    private final int gender;
    private final int skinColor;
    private final long uid;

    public DressUpListInfo(long r2, int r4, int r5, @NotNull List<DressUpInfo> r6, @Nullable List<DressFaceBSInfo> r7) {
        Intrinsics.checkNotNullParameter(r6, "dressList");
        this.uid = r2;
        this.gender = r4;
        this.skinColor = r5;
        this.dressList = r6;
        this.faceBSList = r7;
    }

    public /* synthetic */ DressUpListInfo(long r8, int r10, int r11, List r12, List r13, int r14, DefaultConstructorMarker r15) {
        if ((r14 & 1) == 0) goto L5;
        r8 = 0;
    L5:
        long r1 = r8;
        if ((r14 & 8) == 0) goto L8;
        r12 = r.m();
    L8:
        this(r1, r10, r11, r12, r13);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DressUpListInfo copy$default(DressUpListInfo r7, long r8, int r10, int r11, List r12, List r13, int r14, Object r15) {
        if ((r14 & 1) == 0) goto L5;
        r8 = r7.uid;
    L5:
        long r1 = r8;
        if ((r14 & 2) == 0) goto L8;
        r10 = r7.gender;
    L8:
        int r3 = r10;
        if ((r14 & 4) == 0) goto L11;
        r11 = r7.skinColor;
    L11:
        int r4 = r11;
        if ((r14 & 8) == 0) goto L14;
        r12 = r7.dressList;
    L14:
        List r5 = r12;
        if ((r14 & 16) == 0) goto L18;
        r13 = r7.faceBSList;
    L18:
        return r7.copy(r1, r3, r4, r5, r13);
    }

    public final long component1() {
        return this.uid;
    }

    public final int component2() {
        return this.gender;
    }

    public final int component3() {
        return this.skinColor;
    }

    @NotNull
    public final List<DressUpInfo> component4() {
        return this.dressList;
    }

    @Nullable
    public final List<DressFaceBSInfo> component5() {
        return this.faceBSList;
    }

    @NotNull
    public final DressUpListInfo copy(long r9, int r11, int r12, @NotNull List<DressUpInfo> r13, @Nullable List<DressFaceBSInfo> r14) {
        Intrinsics.checkNotNullParameter(r13, "dressList");
        return new DressUpListInfo(r9, r11, r12, r13, r14);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 == null) goto L8;
        Class<?> r2 = r8.getClass();
    L10:
        if (Intrinsics.c(DressUpListInfo.class, r2) == true) goto L12;
        return false;
    L12:
        Intrinsics.f(r8, "null cannot be cast to non-null type com.duowan.hiyo.dress.base.bean.DressUpListInfo");
        DressUpListInfo r9 = (DressUpListInfo) r8;
        if (this.uid == r9.uid) goto L16;
        return false;
    L16:
        if (this.gender == r9.gender) goto L19;
        return false;
    L19:
        if (this.skinColor == r9.skinColor) goto L22;
        return false;
    L22:
        if (this.dressList.size() == r9.dressList.size()) goto L24;
        return false;
    L24:
        List<DressFaceBSInfo> r1 = this.faceBSList;
        if (r1 == null) goto L27;
        int r3 = r1.size();
    L28:
        List<DressFaceBSInfo> r4 = r9.faceBSList;
        if (r4 == null) goto L31;
        int r5 = r4.size();
    L32:
        if (r3 == r5) goto L34;
        return false;
    L34:
        Iterator<T> r6 = this.dressList.iterator();
    L36:
        if (r6.hasNext() == false) goto L40;
        if (r9.dressList.contains((DressUpInfo) r6.next()) == true) goto L36;
        return false;
    L40:
        List<DressFaceBSInfo> r7 = this.faceBSList;
        if (r7 != null) goto L43;
    L52:
        return true;
    L43:
        if ((!r7.isEmpty()) == false) goto L52;
        if (r9.faceBSList == null) goto L52;
        Iterator<T> r10 = this.faceBSList.iterator();
    L48:
        if (r10.hasNext() == false) goto L52;
        if (r9.faceBSList.contains((DressFaceBSInfo) r10.next()) == true) goto L48;
        return false;
    L31:
        r5 = 0;
        goto L32
    L27:
        r3 = 0;
        goto L28
    L8:
        r2 = null;
        goto L10
    }

    @NotNull
    public final List<DressUpInfo> getDressList() {
        return this.dressList;
    }

    @Nullable
    public final List<DressFaceBSInfo> getFaceBSList() {
        return this.faceBSList;
    }

    public final int getGender() {
        return this.gender;
    }

    public final int getSkinColor() {
        return this.skinColor;
    }

    public final long getUid() {
        return this.uid;
    }

    public int hashCode() {
        return (((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.uid) * 31) + this.gender) * 31) + this.skinColor) * 31) + this.dressList.hashCode();
    }

    @NotNull
    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("(gender=");
        r0.append(this.gender);
        r0.append(", skinColor=");
        r0.append(this.skinColor);
        r0.append(", dressList=");
        r0.append(this.dressList.size());
        r0.append("), faceBSList=");
        List<DressFaceBSInfo> r1 = this.faceBSList;
        if (r1 == null) goto L5;
        int r2 = r1.size();
    L6:
        r0.append(r2);
        return r0.toString();
    L5:
        r2 = 0;
        goto L6
    }
}
