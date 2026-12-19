package com.yy.hiyo.bbs.bussiness.publish.preset;

import android.net.Uri;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.base.utils.w1;
import com.yy.base.utils.x1;
import com.yy.hiyo.bbs.base.bean.PreSetMediaInfo;
import com.yy.hiyo.bbs.base.bean.SingeMediaInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class BbsPresetTask implements Runnable {

    @NotNull
    public static final a f = null;

    @NotNull
    private final String a;

    @Nullable
    private com.yy.appbase.common.e<d> b;

    @Nullable
    private d c;
    private int d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
    }

    public BbsPresetTask(@NotNull String r2, @Nullable com.yy.appbase.common.e<d> r3) {
        Intrinsics.checkNotNullParameter(r2, "preSetSource");
        this.a = r2;
        this.b = r3;
    }

    public static /* synthetic */ void a(BbsPresetTask r0) {
        g(r0);
    }

    private final boolean b(String r5) {
        return h.P(r5, "content://com.live.party.fileprovider", false, 2, null);
    }

    private final void f() {
        if (this.c != null) goto L6;
        this.c = new d();
        return;
    }

    private static final void g(BbsPresetTask r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        m.l("BbsPresetTask", "direct invoke callback", new Object[0]);
        com.yy.appbase.common.e<d> r0 = r3.b;
        if (r0 == null) goto L5;
        r0.onResult(r3.c);
    L5:
        r3.b = null;
    }

    @Nullable
    public final com.yy.appbase.common.e<d> c() {
        return this.b;
    }

    @Nullable
    public final d d() {
        return this.c;
    }

    public final int e() {
        return this.d;
    }

    public final void h(@Nullable com.yy.appbase.common.e<d> r1) {
        this.b = r1;
    }

    public final void i(int r1) {
        this.d = r1;
    }

    @Override // java.lang.Runnable
    public void run() {
        int r0 = 0;
        this.d = 0;
        ArrayList r2 = null;
        if (r.e(this.a) == false) goto L8;
        com.yy.appbase.common.e<d> r1 = this.b;
        if (r1 == null) goto L77;
        r1.onResult(null);
        return;
    L77:
        return;
    L8:
        Object r3 = com.yy.base.utils.json.a.j(this.a, PreSetMediaInfo.class);
        if (r3 != null) goto L14;
        com.yy.appbase.common.e<d> r4 = this.b;
        if (r4 == null) goto L78;
        r4.onResult(null);
        return;
    L78:
        return;
    L14:
        PreSetMediaInfo r5 = (PreSetMediaInfo) r3;
        String r6 = r5.getMediaUri();
        if (r6 == null) goto L33;
        if (b(r6) == false) goto L26;
        c0 r7 = ServiceManagerProxy.d();
        if (r7 == null) goto L23;
        com.yy.hiyo.share.base.c r8 = (com.yy.hiyo.share.base.c) r7.U(com.yy.hiyo.share.base.c.class);
        if (r8 == null) goto L23;
        String r9 = r8.Vc(r6);
    L24:
        if (r9 != null) goto L28;
        r9 = "";
    L28:
        if (w1.l0(r9) == false) goto L33;
        if (x1.A(r9) == false) goto L33;
        r5.setImageInfo(kotlin.collections.r.e(new SingeMediaInfo(r9, true)));
    L23:
        r9 = null;
        goto L24
    L26:
        r9 = w1.Q(g.b, Uri.parse(r6));
        Intrinsics.checkNotNullExpressionValue(r9, "{\n                //目前只支….parse(it))\n            }");
    L33:
        if (r5.getTextInfo() == null) goto L35;
        f();
        d r10 = this.c;
        Intrinsics.e(r10);
        r10.e(r5.getTextInfo());
    L35:
        SingeMediaInfo r11 = r5.getVideoInfo();
        if (r11 == null) goto L43;
        String r12 = r11.getPath();
        if (r12 == null) goto L43;
        if (h.P(r12, "http", false, 2, null) == true) goto L43;
        f();
        e r13 = e.a;
        d r14 = this.c;
        Intrinsics.e(r14);
        r13.a(r12, r14);
    L43:
        List<SingeMediaInfo> r15 = r5.getImageInfo();
        if (r15 == null) goto L54;
        r2 = new ArrayList();
        Iterator<T> r16 = r15.iterator();
    L47:
        if (r16.hasNext() == false) goto L54;
        Object r17 = r16.next();
        if (((SingeMediaInfo) r17).getPath() == null) goto L51;
        boolean r18 = true;
    L52:
        if (r18 == false) goto L47;
        r2.add(r17);
        goto L47
    L51:
        r18 = false;
    L54:
        if (r2 == null) goto L56;
        r0 = r2.size();
    L56:
        this.d = r0;
        if (r0 > 0) goto L59;
        u.W(new com.yy.hiyo.bbs.bussiness.publish.preset.a(this));
        return;
    L59:
        if (r2 == null) goto L79;
        Iterator r19 = r2.iterator();
    L62:
        if (r19.hasNext() == false) goto L80;
        SingeMediaInfo r20 = (SingeMediaInfo) r19.next();
        if (r.e(r20.getPath()) == true) goto L62;
        f();
        c r21 = c.a;
        d r22 = this.c;
        Intrinsics.e(r22);
        r21.b(r20, r22, new BbsPresetTask$run$5$1(this));
        goto L62
    L80:
        return;
    }
}
