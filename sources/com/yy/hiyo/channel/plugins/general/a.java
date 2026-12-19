package com.yy.hiyo.channel.plugins.general;

import com.yy.hiyo.dyres.inner.n;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements n {
    public static final com.yy.hiyo.dyres.inner.d a = null;
    public static final com.yy.hiyo.dyres.inner.d b = null;
    public static final com.yy.hiyo.dyres.inner.d c = null;
    private static volatile List<com.yy.hiyo.dyres.inner.d> d;
    private static final Object e = null;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.general.a$a, reason: collision with other inner class name */
    class C1577a implements Comparator<com.yy.hiyo.dyres.inner.d> {
        final /* synthetic */ a a;

        C1577a(a r1) {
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
        a = new com.yy.hiyo.dyres.inner.d("general", "family_official.svga", "402937de9842e55c2e39d83244e65647", "https://o-static.ihago.net/cdyres/402937de9842e55c2e39d83244e65647/family_official.svga", 0, 0);
        b = new com.yy.hiyo.dyres.inner.d("general", "group_user_speaking.svga", "fe6ca6fd5f60998c185e866d65feb13d", "https://o-static.ihago.net/ctest/fe6ca6fd5f60998c185e866d65feb13d/group_user_speaking.svga", 0, 0);
        c = new com.yy.hiyo.dyres.inner.d("general", "party_entrance.svga", "5a2642fb2ac73e6052886e4045c97db4", "https://o-static.ihago.net/ctest/5a2642fb2ac73e6052886e4045c97db4/party_entrance.svga", 0, 0);
        e = new Object();
        com.yy.hiyo.dyres.inner.c.a.b(new a());
    }

    private a() {
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final List<com.yy.hiyo.dyres.inner.d> getAllRes() {
        if (d != null) goto L15;
        Object r0 = e;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (d != null) goto L9;
        List r1 = Arrays.asList(new com.yy.hiyo.dyres.inner.d[]{a, b, c});     // Catch: Throwable -> L11
        Collections.sort(r1, new C1577a(this));     // Catch: Throwable -> L11
        d = Collections.unmodifiableList(r1);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return d;
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final String moduleId() {
        return "general";
    }
}
