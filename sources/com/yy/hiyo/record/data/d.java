package com.yy.hiyo.record.data;

import java.io.File;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.mask.MaskIconInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class d extends h {

    @NotNull
    private final MaskIconInfo b;
    private int c;
    private int d;

    @NotNull
    private String e;

    @NotNull
    private String f;

    public d(@NotNull MaskIconInfo r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "mask");
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = "";
        this.f = "";
    }

    public /* synthetic */ d(MaskIconInfo r2, int r3, int r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 2) == 0) goto L6;
        r3 = 0;
    L6:
        if ((r5 & 4) == 0) goto L8;
        r4 = 0;
    L8:
        this(r2, r3, r4);
    }

    private final File c(String r9, File r10) {
        if (r10.isDirectory() == false) goto L24;
        File[] r11 = r10.listFiles();
        if (r11 == null) goto L25;
        int r0 = r11.length;
        File r4 = null;
        int r3 = 0;
    L7:
        if (r3 >= r0) goto L18;
        File r5 = r11[r3];
        if (r5.isDirectory() == false) goto L13;
        Intrinsics.checkNotNullExpressionValue(r5, "it");
        r4 = c(r9, r5);
        if (r4 == null) goto L16;
        return r4;
    L16:
        r3 = r3 + 1;
        goto L7
    L13:
        String r6 = r5.getName();
        Intrinsics.checkNotNullExpressionValue(r6, "it.name");
        if (kotlin.text.h.y(r6, r9, false, 2, null) == false) goto L16;
        return r5;
    L18:
        return r4;
    L25:
        return null;
    L24:
        return null;
    }

    private final String i() {
        return com.yy.base.utils.filestorage.b.l().g("EffectDownload", true, false, false, 0).getAbsolutePath();
    }

    @NotNull
    public final String d() {
        return i() + '/' + this.b.id + '_' + this.b.md5 + ".zip";
    }

    @NotNull
    public final String e() {
        if (this.f.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L15;
        File r1 = c(".ofeffect", new File(j()));
        if (r1 == null) goto L10;
        String r2 = r1.getAbsolutePath();
    L11:
        if (r2 != null) goto L13;
        r2 = "";
    L13:
        this.f = r2;
        goto L15
    L10:
        r2 = null;
    L15:
        return this.f;
    L5:
        r0 = false;
        goto L6
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof d) == true) goto L8;
        return false;
    L8:
        d r6 = (d) r5;
        if (Intrinsics.c(this.b, r6.b) == true) goto L12;
        return false;
    L12:
        if (this.c == r6.c) goto L15;
        return false;
    L15:
        if (this.d == r6.d) goto L17;
        return false;
    L17:
        return true;
    }

    @NotNull
    public final MaskIconInfo f() {
        return this.b;
    }

    public final int g() {
        Integer r0 = this.b.id;
        Intrinsics.checkNotNullExpressionValue(r0, "mask.id");
        return r0.intValue();
    }

    public final int h() {
        return this.c;
    }

    public int hashCode() {
        return (((this.b.hashCode() * 31) + this.c) * 31) + this.d;
    }

    @NotNull
    public final String j() {
        if (this.e.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L9;
        this.e = i() + '/' + this.b.id + '_' + this.b.md5;
    L9:
        return this.e;
    L5:
        r0 = false;
        goto L6
    }

    public final void k(int r1) {
        this.c = r1;
    }

    @NotNull
    public String toString() {
        return "LocalExpression(mask=" + this.b + ", state=" + this.c + ", progress=" + this.d + ')';
    }
}
