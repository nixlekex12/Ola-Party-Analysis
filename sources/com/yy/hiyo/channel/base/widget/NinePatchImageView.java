package com.yy.hiyo.channel.base.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.util.AttributeSet;
import android.util.Log;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.s;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.hiyo.channel.base.d0;
import java.io.File;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class NinePatchImageView extends RecycleImageView {

    @NotNull
    public static final a m = null;
    private static final boolean n = false;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.base.widget.NinePatchImageView$a$a, reason: collision with other inner class name */
        public static final class C1229a implements com.bumptech.glide.request.h<File> {
            final /* synthetic */ WeakReference<NinePatchImageView> a;
            final /* synthetic */ int b;
            final /* synthetic */ String c;
            final /* synthetic */ String d;

            C1229a(WeakReference<NinePatchImageView> r1, int r2, String r3, String r4) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            public static /* synthetic */ void a(NinePatchImageView r0, String r1, String r2, int r3, Drawable r4) {
                d(r0, r1, r2, r3, r4);
            }

            private static final void d(NinePatchImageView r1, String r2, String r3, int r4, Drawable r5) {
                Intrinsics.checkNotNullParameter(r2, "$url");
                Intrinsics.checkNotNullParameter(r3, "$stackTrace");
                if (r5 == null) goto L11;
                r1.setBackground(r5);
                if ((r5 instanceof NinePatchDrawable) == false) goto L7;
                return;
            L7:
                if (com.yy.base.utils.g.e() == true) goto L9;
                return;
            L9:
                if (NinePatchImageView.o() == false) goto L15;
                m.d("NinePatchImageView", "load url not .9 image, url: %s, trace: %s", new Object[]{r2, r3});
                return;
            L15:
                return;
            L11:
                NinePatchImageView.p(r1, r4);
            }

            public boolean b(@NotNull File r4, @NotNull Object r5, @NotNull com.bumptech.glide.request.target.k<File> r6, @NotNull DataSource r7, boolean r8, @Nullable s r9) {
                Intrinsics.checkNotNullParameter(r4, "resource");
                Intrinsics.checkNotNullParameter(r5, "model");
                Intrinsics.checkNotNullParameter(r6, "target");
                Intrinsics.checkNotNullParameter(r7, "dataSource");
                final NinePatchImageView r10 = this.a.get();
                if (r10 != null) goto L9;
            L8:
                return false;
            L9:
                d0 r11 = d0.a;     // Catch: Exception -> L6
                Resources r12 = r10.getResources();     // Catch: Exception -> L6
                final String r13 = this.c;     // Catch: Exception -> L6
                final String r0 = this.d;     // Catch: Exception -> L6
                final int r1 = this.b;     // Catch: Exception -> L6
                r11.c(r4, r12, new d(r10, r13, r0, r1));     // Catch: Exception -> L6
            L6:
                e = move-exception;
                m.c("NinePatchImageView", "load ChatBubble fail", e, new Object[0]);
                e.printStackTrace();
                goto L8
            }

            @Override // com.bumptech.glide.request.h
            public /* bridge */ /* synthetic */ boolean c(File r1, Object r2, com.bumptech.glide.request.target.k<File> r3, DataSource r4, boolean r5, s r6) {
                return b(r1, r2, r3, r4, r5, r6);
            }

            @Override // com.bumptech.glide.request.h
            public boolean f(@Nullable GlideException r1, @NotNull Object r2, @NotNull com.bumptech.glide.request.target.k<File> r3, boolean r4) {
                Intrinsics.checkNotNullParameter(r2, "model");
                Intrinsics.checkNotNullParameter(r3, "target");
                NinePatchImageView r5 = this.a.get();
                if (r5 == null) goto L5;
                NinePatchImageView.p(r5, this.b);
            L5:
                m.d("NinePatchImageView", "onLoadFailed  error: ", new Object[0]);
                return true;
            }

            @Override // com.bumptech.glide.request.h
            public /* synthetic */ boolean j(File r1, Object r2, com.bumptech.glide.request.target.k<File> r3, DataSource r4, boolean r5) {
                return com.bumptech.glide.request.g.a(this, r1, r2, r3, r4, r5);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static /* synthetic */ void b(a r0, Context r1, NinePatchImageView r2, String r3, int r4, int r5, Object r6) {
            if ((r5 & 8) == 0) goto L5;
            r4 = -1;
        L5:
            r0.a(r1, r2, r3, r4);
        }

        @SuppressLint({"CheckResult"})
        public final void a(@NotNull Context r3, @NotNull NinePatchImageView r4, @NotNull String r5, int r6) {
            Intrinsics.checkNotNullParameter(r3, "context");
            Intrinsics.checkNotNullParameter(r4, "imageView");
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.URL);
            WeakReference r0 = new WeakReference(r4);
            com.bumptech.glide.i r7 = com.bumptech.glide.c.x(r3);
            Intrinsics.checkNotNullExpressionValue(r7, "with(context)");
            com.bumptech.glide.h<File> r8 = r7.p();
            Intrinsics.checkNotNullExpressionValue(r8, "requestManager.downloadOnly()");
            r8.J0(r5);
            if (com.yy.base.utils.g.e() == true) goto L5;
        L7:
            String r9 = "";
        L8:
            Intrinsics.checkNotNullExpressionValue(r9, "if (com.yy.base.utils.Bu…ring(Throwable()) else \"\"");
            r8.F0(new C1229a(r0, r6, r5, r9));
            r8.N0();
            return;
        L5:
            if (NinePatchImageView.o() == false) goto L7;
            r9 = Log.getStackTraceString(new Throwable());
            goto L8
        }
    }

    static {
        m = new a(null);
        n = d1.g("env_setting_ninepatch", false);
    }

    public NinePatchImageView(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attributeSet");
        super(r2, r3);
    }

    public static /* synthetic */ void n(int r0, NinePatchImageView r1) {
        s(r0, r1);
    }

    public static final /* synthetic */ boolean o() {
        return n;
    }

    public static final /* synthetic */ void p(NinePatchImageView r0, int r1) {
        r0.setErrorImg(r1);
    }

    public static /* synthetic */ void r(NinePatchImageView r0, String r1, int r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = -1;
    L5:
        r0.q(r1, r2);
    }

    private static final void s(int r1, NinePatchImageView r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r1 > 0) goto L6;
        r1 = R.drawable.icon_default_photo;
    L6:
        r2.setBackgroundResource(r1);
    }

    private final void setErrorImg(final int r2) {
        u.W(new c(r2, this));
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @SuppressLint({"CheckResult"})
    public final void q(@NotNull String r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
        a r0 = m;
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        r0.a(r1, this, r4, r5);
    }
}
