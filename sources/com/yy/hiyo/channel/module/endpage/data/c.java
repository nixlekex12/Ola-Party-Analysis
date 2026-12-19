package com.yy.hiyo.channel.module.endpage.data;

import com.inmobi.media.cg;
import com.yy.base.logger.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.anchorlevel.GetShowAnchorCurrentLiveCharmRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    @NotNull
    public static final a f = null;
    private final long a;
    private final long b;
    private final long c;
    private final double d;
    private final long e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final c a(@NotNull GetShowAnchorCurrentLiveCharmRes r15) {
            Intrinsics.checkNotNullParameter(r15, "res");
            m.l("LiveStatInfo video_beans %s, audio_beans %s", String.valueOf(r15.video_beans), new Object[]{String.valueOf(r15.audio_beans)});
            long r1 = r15.video_beans.longValue();
            Long r3 = r15.audio_beans;
            Intrinsics.checkNotNullExpressionValue(r3, "audio_beans");
            long r2 = r1 + r3.longValue();
            Long r4 = r15.video_beans;
            Intrinsics.checkNotNullExpressionValue(r4, "video_beans");
            long r6 = r4.longValue();
            Long r5 = r15.audio_beans;
            Intrinsics.checkNotNullExpressionValue(r5, "audio_beans");
            long r8 = r5.longValue();
            Long r16 = r15.charm;
            Intrinsics.checkNotNullExpressionValue(r16, "charm");
            return new c(r2, r6, r8, 0.0d, r16.longValue());
        }
    }

    static {
        f = new a(null);
    }

    public c(long r1, long r3, long r5, double r7, long r9) {
        this.a = r1;
        this.b = r3;
        this.c = r5;
        this.d = r7;
        this.e = r9;
    }

    public final long a() {
        return this.e;
    }

    public final double b() {
        return this.d;
    }

    public final long c() {
        return this.c;
    }

    public final long d() {
        return this.a;
    }

    public final long e() {
        return this.b;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof c) == true) goto L8;
        return false;
    L8:
        c r9 = (c) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L15;
        return false;
    L15:
        if (this.c == r9.c) goto L18;
        return false;
    L18:
        if (Double.compare(this.d, r9.d) == 0) goto L21;
        return false;
    L21:
        if (this.e == r9.e) goto L23;
        return false;
    L23:
        return true;
    }

    public int hashCode() {
        return (((((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c)) * 31) + cg.a(this.d)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.e);
    }

    @NotNull
    public String toString() {
        return "LiveStatInfo(radioTotalBeans=" + this.a + ", radioVideoBeans=" + this.b + ", radioAudioBeans=" + this.c + ", increaseRadio=" + this.d + ", charm=" + this.e + ')';
    }
}
