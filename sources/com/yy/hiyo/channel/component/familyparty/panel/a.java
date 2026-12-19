package com.yy.hiyo.channel.component.familyparty.panel;

import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.familyparty.FamilyInfo;
import net.ihago.money.api.familyparty.FamilyPartyConfigRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @NotNull
    private FamilyInfo a;

    @NotNull
    private String b;

    @NotNull
    private String c;

    @Nullable
    private MyJoinChannelItem d;
    private long e;
    private long f;
    private boolean g;

    @Nullable
    private FamilyPartyConfigRes h;

    public a(@NotNull FamilyInfo r2, @NotNull String r3, @NotNull String r4, @Nullable MyJoinChannelItem r5, long r6, long r8, boolean r10) {
        Intrinsics.checkNotNullParameter(r2, "familyInfo");
        Intrinsics.checkNotNullParameter(r3, "title");
        Intrinsics.checkNotNullParameter(r4, "desc");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r8;
        this.g = r10;
    }

    public /* synthetic */ a(FamilyInfo r9, String r10, String r11, MyJoinChannelItem r12, long r13, long r15, boolean r17, int r18, DefaultConstructorMarker r19) {
        String r1 = "";
        if ((r18 & 2) == 0) goto L5;
        String r0 = "";
    L7:
        if ((r18 & 4) != 0) goto L11;
        r1 = r11;
    L11:
        if ((r18 & 8) == 0) goto L13;
        MyJoinChannelItem r2 = null;
    L14:
        long r4 = 0;
        if ((r18 & 16) == 0) goto L17;
        long r6 = 0;
    L19:
        if ((r18 & 32) != 0) goto L23;
        r4 = r15;
    L23:
        if ((r18 & 64) == 0) goto L25;
        boolean r3 = false;
    L26:
        this(r9, r0, r1, r2, r6, r4, r3);
        return;
    L25:
        r3 = r17;
        goto L26
    L17:
        r6 = r13;
        goto L19
    L13:
        r2 = r12;
        goto L14
    L5:
        r0 = r10;
        goto L7
    }

    @Nullable
    public final FamilyPartyConfigRes a() {
        return this.h;
    }

    @NotNull
    public final String b() {
        return this.c;
    }

    public final long c() {
        return this.f;
    }

    public final boolean d() {
        return this.g;
    }

    @Nullable
    public final MyJoinChannelItem e() {
        return this.d;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof a) == true) goto L8;
        return false;
    L8:
        a r9 = (a) r8;
        if (Intrinsics.c(this.a, r9.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r9.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r9.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r9.d) == true) goto L21;
        return false;
    L21:
        if (this.e == r9.e) goto L24;
        return false;
    L24:
        if (this.f == r9.f) goto L27;
        return false;
    L27:
        if (this.g == r9.g) goto L29;
        return false;
    L29:
        return true;
    }

    public final long f() {
        return this.e;
    }

    @NotNull
    public final String g() {
        return this.b;
    }

    public final boolean h() {
        if (this.d != null) goto L5;
    L9:
        return false;
    L5:
        if (this.e == 0) goto L9;
        if (this.f == 0) goto L9;
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [int] */
    /* JADX WARN: Type inference failed for: r1v12, types: [int] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v15 */
    public int hashCode() {
        int r0 = ((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31;
        MyJoinChannelItem r1 = this.d;
        if (r1 != null) goto L5;
        int r2 = 0;
    L6:
        int r3 = (((((r0 + r2) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.e)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.f)) * 31;
        boolean r4 = this.g;
        ?? r5 = r4;
        if (r4 == false) goto L10;
        r5 = 1;
    L10:
        return r3 + r5;
    L5:
        r2 = r1.hashCode();
        goto L6
    }

    public final void i(@Nullable FamilyPartyConfigRes r1) {
        this.h = r1;
    }

    public final void j(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    public final void k(long r1) {
        this.f = r1;
    }

    public final void l(boolean r1) {
        this.g = r1;
    }

    public final void m(@Nullable MyJoinChannelItem r1) {
        this.d = r1;
    }

    public final void n(long r1) {
        this.e = r1;
    }

    public final void o(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    @NotNull
    public String toString() {
        return "FamilyPartyActivityConfigureInfo(familyInfo=" + this.a + ", title=" + this.b + ", desc=" + this.c + ", room=" + this.d + ", startTime=" + this.e + ", endTime=" + this.f + ", notifyAll=" + this.g + ')';
    }
}
