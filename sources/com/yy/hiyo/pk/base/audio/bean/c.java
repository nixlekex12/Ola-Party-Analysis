package com.yy.hiyo.pk.base.audio.bean;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.innerpk.PropAction;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    @NotNull
    public static final a i = null;

    @Nullable
    private List<g> a;

    @Nullable
    private List<g> b;
    private final long c;
    private final long d;

    @NotNull
    private final String e;

    @NotNull
    private final String f;

    @NotNull
    private final String g;

    @NotNull
    private final String h;

    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @Nullable
        public final List<g> a(@Nullable List<PropAction> r8) {
            if (r8 != null) goto L5;
            return null;
        L5:
            ArrayList r0 = new ArrayList();
            Iterator<T> r9 = r8.iterator();
        L7:
            if (r9.hasNext() == false) goto L9;
            PropAction r1 = (PropAction) r9.next();
            Integer r3 = r1.type;
            Intrinsics.checkNotNullExpressionValue(r3, "it.type");
            int r4 = r3.intValue();
            Long r5 = r1.seconds;
            Intrinsics.checkNotNullExpressionValue(r5, "it.seconds");
            long r6 = r5.longValue();
            Float r2 = r1.value;
            Intrinsics.checkNotNullExpressionValue(r2, "it.value");
            r0.add(new g(r4, r6, r2.floatValue()));
            goto L7
        L9:
            return r0;
        }

        @Nullable
        public final List<g> b(@Nullable List<net.ihago.channel.srv.roompk.PropAction> r8) {
            if (r8 != null) goto L5;
            return null;
        L5:
            ArrayList r0 = new ArrayList();
            Iterator<T> r9 = r8.iterator();
        L7:
            if (r9.hasNext() == false) goto L9;
            net.ihago.channel.srv.roompk.PropAction r1 = (net.ihago.channel.srv.roompk.PropAction) r9.next();
            Integer r3 = r1.type;
            Intrinsics.checkNotNullExpressionValue(r3, "it.type");
            int r4 = r3.intValue();
            Long r5 = r1.seconds;
            Intrinsics.checkNotNullExpressionValue(r5, "it.seconds");
            long r6 = r5.longValue();
            Float r2 = r1.value;
            Intrinsics.checkNotNullExpressionValue(r2, "it.value");
            r0.add(new g(r4, r6, r2.floatValue()));
            goto L7
        L9:
            return r0;
        }
    }

    static {
        i = new a(null);
    }

    public c(@Nullable List<g> r2, @Nullable List<g> r3, long r4, long r6, @NotNull String r8, @NotNull String r9, @NotNull String r10, @NotNull String r11) {
        Intrinsics.checkNotNullParameter(r8, "ownLabelIcon");
        Intrinsics.checkNotNullParameter(r9, "ownLabelJump");
        Intrinsics.checkNotNullParameter(r10, "otherLabelIcon");
        Intrinsics.checkNotNullParameter(r11, "otherLabelJump");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r6;
        this.e = r8;
        this.f = r9;
        this.g = r10;
        this.h = r11;
    }

    public /* synthetic */ c(List r15, List r16, long r17, long r19, String r21, String r22, String r23, String r24, int r25, DefaultConstructorMarker r26) {
        if ((r25 & 16) == 0) goto L5;
        String r10 = "";
    L7:
        if ((r25 & 32) == 0) goto L9;
        String r11 = "";
    L11:
        if ((r25 & 64) == 0) goto L13;
        String r12 = "";
    L15:
        if ((r25 & TJ.FLAG_FORCESSE3) == 0) goto L17;
        String r13 = "";
    L18:
        this(r15, r16, r17, r19, r10, r11, r12, r13);
        return;
    L17:
        r13 = r24;
        goto L18
    L13:
        r12 = r23;
        goto L15
    L9:
        r11 = r22;
        goto L11
    L5:
        r10 = r21;
        goto L7
    }

    @NotNull
    public final String a() {
        return this.g;
    }

    @NotNull
    public final String b() {
        return this.h;
    }

    public final long c() {
        return this.d;
    }

    @Nullable
    public final List<g> d() {
        return this.b;
    }

    @NotNull
    public final String e() {
        return this.e;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof c) == true) goto L8;
        return false;
    L8:
        c r9 = (c) r8;
        if (Intrinsics.c(this.a, r9.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r9.b) == true) goto L15;
        return false;
    L15:
        if (this.c == r9.c) goto L18;
        return false;
    L18:
        if (this.d == r9.d) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.e, r9.e) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f, r9.f) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.g, r9.g) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.h, r9.h) == true) goto L32;
        return false;
    L32:
        return true;
    }

    @NotNull
    public final String f() {
        return this.f;
    }

    public final long g() {
        return this.c;
    }

    @Nullable
    public final List<g> h() {
        return this.a;
    }

    public int hashCode() {
        List<g> r0 = this.a;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        int r3 = r2 * 31;
        List<g> r4 = this.b;
        if (r4 == null) goto L11;
        r1 = r4.hashCode();
    L11:
        return ((((((((((((r3 + r1) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.d)) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode()) * 31) + this.h.hashCode();
    L5:
        r2 = r0.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "PkGiftAction(ownSide=" + this.a + ", otherSide=" + this.b + ", ownScore=" + this.c + ", otherScore=" + this.d + ", ownLabelIcon=" + this.e + ", ownLabelJump=" + this.f + ", otherLabelIcon=" + this.g + ", otherLabelJump=" + this.h + ')';
    }
}
