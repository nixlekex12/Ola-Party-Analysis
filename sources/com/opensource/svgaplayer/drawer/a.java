package com.opensource.svgaplayer.drawer;

import android.graphics.Canvas;
import android.widget.ImageView;
import com.opensource.svgaplayer.entities.e;
import com.opensource.svgaplayer.utils.f;
import com.opensource.svgaplayer.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public class a {

    @NotNull
    private final z a;

    @NotNull
    private final f b;

    @NotNull
    private final com.opensource.svgaplayer.utils.a<C0596a> c;

    /* JADX INFO: renamed from: com.opensource.svgaplayer.drawer.a$a, reason: collision with other inner class name */
    public final class C0596a {

        @Nullable
        private String a;

        @Nullable
        private String b;

        @Nullable
        private com.opensource.svgaplayer.entities.f c;
        final /* synthetic */ a d;

        public C0596a(@Nullable a r1, @Nullable String r2, @Nullable String r3, com.opensource.svgaplayer.entities.f r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        public /* synthetic */ C0596a(a r2, String r3, String r4, com.opensource.svgaplayer.entities.f r5, int r6, DefaultConstructorMarker r7) {
            if ((r6 & 1) == 0) goto L6;
            r3 = null;
        L6:
            if ((r6 & 2) == 0) goto L9;
            r4 = null;
        L9:
            if ((r6 & 4) == 0) goto L11;
            r5 = null;
        L11:
            this(r2, r3, r4, r5);
        }

        @NotNull
        public final com.opensource.svgaplayer.entities.f a() {
            com.opensource.svgaplayer.entities.f r0 = this.c;
            Intrinsics.e(r0);
            return r0;
        }

        @Nullable
        public final String b() {
            return this.b;
        }

        @Nullable
        public final String c() {
            return this.a;
        }

        public final void d(@Nullable com.opensource.svgaplayer.entities.f r1) {
            this.c = r1;
        }

        public final void e(@Nullable String r1) {
            this.b = r1;
        }

        public final void f(@Nullable String r1) {
            this.a = r1;
        }
    }

    public a(@NotNull z r3) {
        Intrinsics.checkNotNullParameter(r3, "videoItem");
        this.a = r3;
        this.b = new f();
        this.c = new com.opensource.svgaplayer.utils.a(Math.max(1, r3.z().size()));
    }

    public void a(@NotNull Canvas r7, int r8, @NotNull ImageView.ScaleType r9) {
        Intrinsics.checkNotNullParameter(r7, "canvas");
        Intrinsics.checkNotNullParameter(r9, "scaleType");
        this.b.f(r7.getWidth(), r7.getHeight(), (float) this.a.B().b(), (float) this.a.B().a(), r9);
    }

    @NotNull
    public final f b() {
        return this.b;
    }

    @NotNull
    public final z c() {
        return this.a;
    }

    public final void d(@NotNull List<C0596a> r3) {
        Intrinsics.checkNotNullParameter(r3, "sprites");
        Iterator<T> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        C0596a r0 = (C0596a) r4.next();
        this.c.c(r0);
        goto L4
    }

    @NotNull
    public final List<C0596a> e(int r12) {
        List<e> r0 = this.a.z();
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L22;
        e r3 = (e) r2.next();
        C0596a r4 = null;
        if (r12 >= 0) goto L8;
    L20:
        if (r4 == null) goto L4;
        r1.add(r4);
        goto L4
    L8:
        if (r12 >= r3.a().size()) goto L20;
        String r5 = r3.b();
        if (r5 == null) goto L20;
        if (h.y(r5, ".matte", false, 2, null) == false) goto L14;
    L16:
        r4 = this.c.a();
        if (r4 != null) goto L19;
        r4 = new C0596a(this, null, null, null, 7, null);
    L19:
        r4.f(r3.c());
        r4.e(r3.b());
        r4.d(r3.a().get(r12));
        goto L20
    L14:
        if (r3.a().get(r12).a() > 0.0d) goto L16;
    L22:
        return r1;
    }
}
