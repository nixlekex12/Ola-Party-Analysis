package com.yy.hiyo.channel.common;

import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class a {

    @NotNull
    public static final C1239a e = null;
    private final int a;

    @NotNull
    private final String b;

    @NotNull
    private final List<String> c;
    private boolean d;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.common.a$a, reason: collision with other inner class name */
    public static final class C1239a {
        private C1239a() {
        }

        public /* synthetic */ C1239a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        e = new C1239a(null);
    }

    public a(int r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "keys");
        this.a = r2;
        this.b = r3;
        this.c = new ArrayList();
    }

    public final void a(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "id");
        List<String> r0 = b();
        if (c(r5) == false) goto L5;
        return;
    L5:
        r0.add(r5);
        ArrayList r1 = new ArrayList();
        if (r0.size() <= this.a) goto L8;
        r0 = r0.subList(r0.size() - this.a, r0.size());
    L8:
        r1.addAll(r0);
        StringBuilder r2 = new StringBuilder();
        Iterator r3 = r1.iterator();
    L10:
        if (r3.hasNext() == false) goto L12;
        r2.append(((String) r3.next()) + ',');
        goto L10
    L12:
        m.l("CharStorageFileHelper", "keys " + this.b + "  addNewId " + r5 + " stringBuilder " + r2, new Object[0]);
        d1.y(this.b, r2.toString());
    }

    @NotNull
    public final List<String> b() {
        if (this.d == true) goto L18;
        String r2 = d1.p(this.b, "");
        if (CommonExtensionsKt.k(r2) == false) goto L16;
        Intrinsics.checkNotNullExpressionValue(r2, "ids");
        List r0 = r.X0(h.J0(r2, new String[]{","}, false, 0, 6, null));
        ArrayList r3 = new ArrayList();
        Iterator r1 = r0.iterator();
    L8:
        if (r1.hasNext() == false) goto L15;
        Object r4 = r1.next();
        if (((String) r4).length() <= 0) goto L12;
        boolean r5 = true;
    L13:
        if (r5 == false) goto L8;
        r3.add(r4);
        goto L8
    L12:
        r5 = false;
        goto L13
    L15:
        this.c.addAll(r3);
    L16:
        this.d = true;
    L18:
        return this.c;
    }

    public final boolean c(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "id");
        return b().contains(r2);
    }
}
