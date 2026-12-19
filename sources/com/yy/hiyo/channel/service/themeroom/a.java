package com.yy.hiyo.channel.service.themeroom;

import com.yy.base.logger.m;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class a {

    @NotNull
    public static final C1773a d = null;

    @NotNull
    private final List<Integer> a;

    @NotNull
    private final List<Long> b;
    private final long c;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.service.themeroom.a$a, reason: collision with other inner class name */
    public static final class C1773a {
        private C1773a() {
        }

        public /* synthetic */ C1773a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new C1773a(null);
    }

    public a(@NotNull List<Integer> r2, @NotNull List<Long> r3, long r4) {
        Intrinsics.checkNotNullParameter(r2, "themeList");
        Intrinsics.checkNotNullParameter(r3, "countList");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public boolean equals(@Nullable Object r9) {
    L36:
        e = move-exception;
        m.d("ChatThemeRedPoint", "equals error: " + kotlin.e.b(e), new Object[0]);
    L39:
        return super.equals(r9);
    L4:
        if ((r9 instanceof a) == false) goto L39;
        if (this.a.size() == ((a) r9).a.size()) goto L8;
    L35:
        return false;
    L8:
        if (this.b.size() != ((a) r9).b.size()) goto L35;
        if (this.c != ((a) r9).c) goto L35;
        Iterator<T> r1 = this.a.iterator();     // Catch: Exception -> L36
        int r2 = 0;
    L14:
        if (r1.hasNext() == false) goto L22;
        Object r3 = r1.next();     // Catch: Exception -> L36
        int r4 = r2 + 1;     // Catch: Exception -> L36
        if (r2 >= 0) goto L19;
        r.v();     // Catch: Exception -> L36
    L19:
        if (((a) r9).a.get(r2).intValue() != ((Number) r3).intValue()) goto L20;
        r2 = r4;
        goto L14
    L20:
        return false;
    L22:
        Iterator<T> r5 = this.b.iterator();     // Catch: Exception -> L36
        int r6 = 0;
    L23:
        if (r5.hasNext() == false) goto L33;
        Object r7 = r5.next();     // Catch: Exception -> L36
        int r8 = r6 + 1;     // Catch: Exception -> L36
        if (r6 >= 0) goto L30;
        r.v();     // Catch: Exception -> L36
    L30:
        if (((a) r9).b.get(r6).longValue() > ((Number) r7).longValue()) goto L31;
        r6 = r8;
        goto L23
    L31:
        return false;
    L33:
        return true;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c);
    }

    @NotNull
    public String toString() {
        return "ChatThemeRedPoint(themeList=" + this.a + ", countList=" + this.b + ", timestamp=" + this.c + ')';
    }
}
