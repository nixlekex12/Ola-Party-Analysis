package com.yy.hiyo.channel.component.base.util;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.NinePatch;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import androidx.lifecycle.t;
import com.yy.base.logger.m;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.wallet.base.p;
import com.yy.hiyo.wallet.base.privilege.service.f;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class PrivilegeHelper {

    @NotNull
    public static final PrivilegeHelper a = null;

    @NotNull
    private static final j b = null;

    @NotNull
    private static final j c = null;

    @NotNull
    private static final j d = null;

    @NotNull
    private static final com.yy.hiyo.channel.component.base.util.a e = null;

    public static final class a extends com.yy.hiyo.wallet.base.revenue.privilege.d<List<? extends com.yy.hiyo.wallet.base.privilege.bean.a>> {
        a() {
        }

        public void a(@Nullable List<com.yy.hiyo.wallet.base.privilege.bean.a> r8) {
            com.yy.hiyo.wallet.base.privilege.service.a r0 = PrivilegeHelper.a.d();
            if (r0 == null) goto L6;
            p.b.a.c(r0, com.yy.appbase.account.b.n(), false, null, 6, null);
            return;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.privilege.c
        public /* bridge */ /* synthetic */ void b(Object r1) {
            a((List) r1);
        }
    }

    @SourceDebugExtension
    public static final class b extends com.yy.hiyo.wallet.base.revenue.privilege.d<Map<Long, ? extends com.yy.hiyo.wallet.base.privilege.bean.b>> {
        final /* synthetic */ List<Long> a;
        final /* synthetic */ Map<Long, t<com.yy.hiyo.wallet.base.privilege.bean.b>> b;

        /* JADX WARN: Multi-variable type inference failed */
        b(List<Long> r1, Map<Long, ? extends t<com.yy.hiyo.wallet.base.privilege.bean.b>> r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(@Nullable Map<Long, com.yy.hiyo.wallet.base.privilege.bean.b> r7) {
            if (r7 == null) goto L11;
            List<Long> r0 = this.a;
            Map<Long, t<com.yy.hiyo.wallet.base.privilege.bean.b>> r1 = this.b;
            Iterator<Map.Entry<Long, com.yy.hiyo.wallet.base.privilege.bean.b>> r8 = r7.entrySet().iterator();
        L5:
            if (r8.hasNext() == false) goto L19;
            Map.Entry<Long, com.yy.hiyo.wallet.base.privilege.bean.b> r2 = r8.next();
            m.l("Privilege", "uid: " + r2.getKey().longValue() + " value: " + r2.getValue(), new Object[0]);
            if (r0.contains(r2.getKey()) == false) goto L5;
            com.yy.hiyo.wallet.base.privilege.bean.b r3 = r2.getValue();
            t<com.yy.hiyo.wallet.base.privilege.bean.b> r4 = r1.get(r2.getKey());
            if (r4 == null) goto L5;
            r4.n(r3);
            goto L5
        L19:
            return;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.privilege.c
        public /* bridge */ /* synthetic */ void b(Object r1) {
            a((Map) r1);
        }
    }

    static {
        a = new PrivilegeHelper();
        b = k.b(PrivilegeHelper$chatBubbleService$2.INSTANCE);
        c = k.b(PrivilegeHelper$checkHadService$2.INSTANCE);
        d = k.b(PrivilegeHelper$nobleColorService$2.INSTANCE);
        com.yy.hiyo.channel.component.base.util.a r0 = new com.yy.hiyo.channel.component.base.util.a();
        e = r0;
        r0.c();
    }

    private PrivilegeHelper() {
    }

    public final void a() {
        com.yy.hiyo.wallet.base.privilege.service.a r0 = d();
        if (r0 == null) goto L5;
        r0.c(new a());
    L5:
        f r1 = g();
        if (r1 == null) goto L9;
        p.c.a.a(r1, null, 1, null);
        return;
    }

    public final void b(@NotNull List<? extends SeatItem> r8) {
        Intrinsics.checkNotNullParameter(r8, "models");
        ArrayList r0 = new ArrayList();
        Iterator<T> r9 = r8.iterator();
    L4:
        if (r9.hasNext() == false) goto L11;
        Object r1 = r9.next();
        if (((SeatItem) r1).uid == 0) goto L8;
        boolean r2 = true;
    L9:
        if (r2 == false) goto L4;
        r0.add(r1);
        goto L4
    L8:
        r2 = false;
        goto L9
    L11:
        ArrayList r10 = new ArrayList(r.w(r0, 10));
        Iterator r3 = r0.iterator();
    L13:
        if (r3.hasNext() == false) goto L15;
        SeatItem r4 = (SeatItem) r3.next();
        r10.add(o.a(Long.valueOf(r4.uid), r4.nobleColor));
        goto L13
    L15:
        Map r11 = j0.t(r10);
        ArrayList r5 = new ArrayList(r11.size());
        Iterator r6 = r11.entrySet().iterator();
    L17:
        if (r6.hasNext() == false) goto L19;
        r5.add(Long.valueOf(((Number) ((Map.Entry) r6.next()).getKey()).longValue()));
        goto L17
    L19:
        f r7 = g();
        if (r7 == null) goto L30;
        p.b.a.b(r7, r5, false, new b(r5, r11), 2, null);
        return;
    }

    @Nullable
    public final com.yy.hiyo.wallet.base.privilege.bean.a c(long r3) {
        com.yy.hiyo.wallet.base.privilege.service.a r0 = d();
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.j(r3, false);
    }

    @Nullable
    public final com.yy.hiyo.wallet.base.privilege.service.a d() {
        return (com.yy.hiyo.wallet.base.privilege.service.a) b.getValue();
    }

    @NotNull
    public final String e(long r7) {
        com.yy.hiyo.wallet.base.privilege.service.a r0 = d();
        if (r0 == null) goto L5;
        com.yy.hiyo.wallet.base.privilege.bean.a r8 = (com.yy.hiyo.wallet.base.privilege.bean.a) p.b.a.d(r0, r7, false, 2, null);
    L6:
        if (r8 != null) goto L8;
        return "";
    L8:
        return "{\"chatBubbleId\":" + Integer.valueOf(r8.a()) + '}';
    L5:
        r8 = null;
        goto L6
    }

    @Nullable
    public final Drawable f(@NotNull File r11, @NotNull Resources r12) {
        Intrinsics.checkNotNullParameter(r11, "file");
        Intrinsics.checkNotNullParameter(r12, "res");
        byte[] r1 = null;
        if (r11.exists() == false) goto L15;
        com.yy.hiyo.channel.component.base.util.a r0 = e;
        String r2 = r11.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r2, "file.absolutePath");
        Bitmap r3 = r0.b(r2);
        if (r3 != null) goto L7;
        r3 = x1.d(r11.getAbsolutePath());
        String r13 = r11.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r13, "file.absolutePath");
        r0.a(r13, r3);
    L7:
        Bitmap r6 = r3;
        if (r6 == null) goto L10;
        r1 = r6.getNinePatchChunk();
    L10:
        byte[] r7 = r1;
        if (NinePatch.isNinePatchChunk(r7) == false) goto L14;
        return new NinePatchDrawable(r12, r6, r7, c.b(r7).a, null);
    L14:
        return new BitmapDrawable(r12, r6);
    L15:
        return null;
    }

    @Nullable
    public final f g() {
        return (f) d.getValue();
    }

    public final void h(long r1, int r3, int r4) {
        com.yy.hiyo.wallet.base.privilege.service.a r5 = d();
        if (r5 == null) goto L5;
        com.yy.hiyo.wallet.base.privilege.bean.a r6 = r5.f(r3);
    L6:
        com.yy.hiyo.wallet.base.privilege.service.a r7 = d();
        if (r7 == null) goto L10;
        r7.l(r1, r6);
        return;
    L10:
        return;
    L5:
        r6 = null;
        goto L6
    }
}
