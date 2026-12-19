package com.yy.hiyo.emotion.base;

import com.yy.hiyo.dyres.inner.n;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements n {
    public static final com.yy.hiyo.dyres.inner.d a = null;
    private static volatile List<com.yy.hiyo.dyres.inner.d> b;
    private static final Object c = null;

    /* JADX INFO: renamed from: com.yy.hiyo.emotion.base.a$a, reason: collision with other inner class name */
    class C1805a implements Comparator<com.yy.hiyo.dyres.inner.d> {
        final /* synthetic */ a a;

        C1805a(a r1) {
            this.a = r1;
        }

        public int a(com.yy.hiyo.dyres.inner.d r3, com.yy.hiyo.dyres.inner.d r4) {
            return Long.compare(r3.e(), r4.e());
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(com.yy.hiyo.dyres.inner.d r1, com.yy.hiyo.dyres.inner.d r2) {
            return a(r1, r2);
        }
    }

    static {
        a = new com.yy.hiyo.dyres.inner.d("emotion-base", "custom_emoji_empty.svga", "7470e772da37245b396fd17ac7ae3ea5", "https://o-static.ihago.net/ctest/7470e772da37245b396fd17ac7ae3ea5/custom_emoji_empty.svga", 0, 0);
        c = new Object();
        com.yy.hiyo.dyres.inner.c.a.b(new a());
    }

    private a() {
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final List<com.yy.hiyo.dyres.inner.d> getAllRes() {
        if (b != null) goto L15;
        Object r0 = c;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (b != null) goto L9;
        List r1 = Arrays.asList(new com.yy.hiyo.dyres.inner.d[]{a});     // Catch: Throwable -> L11
        Collections.sort(r1, new C1805a(this));     // Catch: Throwable -> L11
        b = Collections.unmodifiableList(r1);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return b;
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final String moduleId() {
        return "emotion-base";
    }
}
