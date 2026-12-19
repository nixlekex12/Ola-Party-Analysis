package com.yy.hiyo.channel.base.bean.invite;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a implements e {

    @Nullable
    private String a;

    @NotNull
    private final List<com.yy.appbase.common.e<String>> b;
    private boolean c;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.base.bean.invite.a$a, reason: collision with other inner class name */
    public static final class C1210a implements com.yy.appbase.common.e<String> {
        C1210a() {
        }

        public void a(@Nullable String r1) {
        }

        @Override // com.yy.appbase.common.e
        public /* bridge */ /* synthetic */ void onResult(String r1) {
            a(r1);
        }
    }

    public static final class b implements com.yy.appbase.common.e<String> {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        public void a(@Nullable String r3) {
            a r0 = this.a;
            if (r3 != null) goto L5;
            r3 = "";
        L5:
            a.e(r0, r3);
            Iterator r4 = a.b(this.a).iterator();
        L7:
            if (r4.hasNext() == false) goto L9;
            ((com.yy.appbase.common.e) r4.next()).onResult(a.c(this.a));
            goto L7
        L9:
            a.d(this.a, false);
        }

        @Override // com.yy.appbase.common.e
        public /* bridge */ /* synthetic */ void onResult(String r1) {
            a(r1);
        }
    }

    public a() {
        this.b = new ArrayList();
        a(new C1210a());
    }

    public static final /* synthetic */ List b(a r0) {
        return r0.b;
    }

    public static final /* synthetic */ String c(a r0) {
        return r0.a;
    }

    public static final /* synthetic */ void d(a r0, boolean r1) {
        r0.c = r1;
    }

    public static final /* synthetic */ void e(a r0, String r1) {
        r0.a = r1;
    }

    @Override // com.yy.hiyo.channel.base.bean.invite.e
    public final void a(@NotNull com.yy.appbase.common.e<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "cb");
        String r0 = this.a;
        if (r0 == null) goto L5;
        r2.onResult(r0);
        return;
    L5:
        this.b.add(r2);
        if (this.c == true) goto L10;
        this.c = true;
        f(new b(this));
        return;
    }

    public abstract void f(@NotNull com.yy.appbase.common.e<String> r1);
}
