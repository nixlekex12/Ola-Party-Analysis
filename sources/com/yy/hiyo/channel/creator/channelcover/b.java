package com.yy.hiyo.channel.creator.channelcover;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.oos.UploadObjectRequest;
import com.yy.appbase.service.y;
import com.yy.base.g;
import com.yy.base.imageloader.q;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.t1;
import com.yy.base.utils.w1;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.l;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class b {

    @NotNull
    private final int[] a;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ String a;

        public a(String r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            File r0 = new File(this.a);
            if (r0.exists() == false) goto L6;
            w1.C(r0);
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.creator.channelcover.b$b, reason: collision with other inner class name */
    public static final class C1379b implements com.yy.appbase.service.oos.b {
        final /* synthetic */ Function0<Unit> a;
        final /* synthetic */ Function1<String, Unit> b;
        final /* synthetic */ b c;
        final /* synthetic */ String d;

        /* JADX WARN: Multi-variable type inference failed */
        C1379b(Function0<Unit> r1, Function1<? super String, Unit> r2, b r3, String r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.appbase.service.oos.b
        public void b(@Nullable UploadObjectRequest r1, int r2, @Nullable Exception r3) {
            Function0<Unit> r4 = this.a;
            if (r4 == null) goto L6;
            r4.invoke();
            return;
        }

        @Override // com.yy.appbase.service.oos.b
        public /* synthetic */ boolean c() {
            return com.yy.appbase.service.oos.a.a(this);
        }

        @Override // com.yy.appbase.service.oos.b
        public void d(@Nullable UploadObjectRequest r3) {
            if (r3 == null) goto L4;
            String r4 = r3.mUrl;
        L5:
            if (r4 != null) goto L7;
            r4 = "";
        L7:
            String r5 = t1.p(r4);
            if (r5 != null) goto L10;
        L13:
            boolean r0 = true;
        L14:
            if (r0 == false) goto L18;
            Function0<Unit> r6 = this.a;
            if (r6 == null) goto L20;
            r6.invoke();
            return;
        L20:
            return;
        L18:
            Function1<String, Unit> r1 = this.b;
            Intrinsics.checkNotNullExpressionValue(r5, "coverUrl");
            r1.invoke(r5);
            b r7 = this.c;
            String r2 = this.d;
            Intrinsics.checkNotNullExpressionValue(r2, "filePath");
            b.b(r7, r2);
            return;
        L10:
            if (h.C(r5) == true) goto L13;
            r0 = false;
            goto L14
        L4:
            r4 = null;
            goto L5
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ Function0 a;

        public c(Function0 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Function0 r0 = this.a;
            if (r0 == null) goto L6;
            r0.invoke();
            return;
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ Function0 a;

        public d(Function0 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Function0 r0 = this.a;
            if (r0 == null) goto L6;
            r0.invoke();
            return;
        }
    }

    public b() {
        this.a = new int[]{R.drawable.bg_im_tab_random_blue, R.drawable.bg_im_tab_random_green, R.drawable.bg_im_tab_random_org, R.drawable.bg_im_tab_random_pink, R.drawable.bg_im_tab_random_purple, R.drawable.bg_im_tab_random_yellow};
    }

    public static /* synthetic */ void a(b r0, String r1, Function0 r2, Function1 r3) {
        f(r0, r1, r2, r3);
    }

    public static final /* synthetic */ void b(b r0, String r1) {
        r0.c(r1);
    }

    private final void c(String r5) {
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new a(r5), 0, r0.a());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void e(b r0, String r1, Function1 r2, Function0 r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = null;
    L5:
        r0.d(r1, r2, r3);
    }

    private static final void f(b r6, String r7, Function0 r8, Function1 r9) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        Intrinsics.checkNotNullParameter(r7, "$channelName");
        Intrinsics.checkNotNullParameter(r9, "$onSuccess");
        Context r1 = g.b;
        Intrinsics.checkNotNullExpressionValue(r1, "sApplicationContext");
        com.yy.hiyo.channel.creator.channelcover.c r0 = new com.yy.hiyo.channel.creator.channelcover.c(r1);
        boolean r2 = false;
        r0.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        r0.layout(0, 0, r0.getMeasuredWidth(), r0.getMeasuredHeight());
        r0.hc(r6.g(), r7);
        Bitmap r10 = q.b(r0);
        if (r10 != null) goto L7;
        Runnable r11 = new c(r8);
    L5:
        u.X(r11, 0);
        return;
    L7:
        String r12 = q.h(r10, "channel_avatar", com.yy.base.utils.filestorage.b.l().u().getAbsolutePath() + "/channel", Bitmap.CompressFormat.JPEG);
        if (r12 != null) goto L10;
    L11:
        r2 = true;
    L12:
        if (r2 == false) goto L14;
        r11 = new d(r8);
        goto L5
    L14:
        String r3 = System.currentTimeMillis() + "_channel_avatar.jpg";
        y r4 = (y) ServiceManagerProxy.getService(y.class);
        if (r4 == null) goto L18;
        r4.bf(r3, r12, new C1379b(r8, r9, r6, r12));
        return;
    L18:
        return;
    L10:
        if (h.C(r12) == false) goto L12;
        goto L11
    }

    private final int g() {
        return this.a[CommonExtensionsKt.r(l.o(0, 6))];
    }

    public final void d(@NotNull final String r2, @NotNull final Function1<? super String, Unit> r3, @Nullable final Function0<Unit> r4) {
        Intrinsics.checkNotNullParameter(r2, "channelName");
        Intrinsics.checkNotNullParameter(r3, "onSuccess");
        u.s(new com.yy.hiyo.channel.creator.channelcover.a(this, r2, r4, r3), 0, u.a);
    }
}
