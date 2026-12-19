package com.yy.hiyo.channel.module.recommend.multivideo;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.MainThread;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.base.g;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.s1;
import com.yy.framework.core.ui.dialog.frame.e;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.channel.module.recommend.v;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.dyres.inner.d;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class MultiVideoMatchDialog implements f {

    @NotNull
    public static final a f = null;
    private static final long g = 0;
    private static final long h = 0;

    @NotNull
    private b a;

    @NotNull
    private final Handler b;

    @NotNull
    private final j c;

    @Nullable
    private Function1<? super String, Unit> d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final long a() {
            return MultiVideoMatchDialog.e();
        }
    }

    public interface b {
        void a(int r1);

        void onSuccess(@NotNull String r1);
    }

    @SuppressLint({"HandlerLeak"})
    public static final class c extends Handler {
        final /* synthetic */ MultiVideoMatchDialog a;

        c(MultiVideoMatchDialog r1) {
            this.a = r1;
        }

        @Override // android.os.Handler
        public void handleMessage(@NotNull Message r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
            super.handleMessage(r4);
            int r0 = r4.what;
            if (r0 == 0) goto L11;
            if (r0 == 1) goto L9;
            if (r0 != 2) goto L17;
            Message r5 = Message.obtain();
            r5.what = 1;
            r5.arg1 = 1;
        L8:
            sendMessage(r5);
            return;
        L17:
            return;
        L9:
            this.a.f().a(r4.arg1);
            ToastUtils.l(g.b, R.string.multi_video_match_fail);
        L10:
            MultiVideoMatchDialog.c(this.a).a();
            return;
        L11:
            String r6 = (String) r4.obj;
            if (TextUtils.isEmpty(r6) == true) goto L14;
            b r1 = this.a.f();
            Intrinsics.e(r6);
            r1.onSuccess(r6);
            goto L10
        L14:
            r5 = Message.obtain();
            r5.what = 1;
            r5.arg1 = 2;
            goto L8
        }
    }

    static {
        f = new a(null);
        g = s1.f.c(10);
        h = s1.f.c(1);
    }

    public MultiVideoMatchDialog(@NotNull final Context r2, @NotNull b r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "callBack");
        this.a = r3;
        this.b = new c(this);
        this.c = k.b(new MultiVideoMatchDialog$dialogLinkManager$2(r2));
    }

    public static /* synthetic */ void a(MultiVideoMatchDialog r0, View r1) {
        h(r0, r1);
    }

    public static /* synthetic */ void b(MultiVideoMatchDialog r0, DialogInterface r1) {
        i(r0, r1);
    }

    public static final /* synthetic */ h c(MultiVideoMatchDialog r0) {
        return r0.g();
    }

    public static final /* synthetic */ Handler d(MultiVideoMatchDialog r0) {
        return r0.b;
    }

    public static final /* synthetic */ long e() {
        return h;
    }

    private final h g() {
        return (h) this.c.getValue();
    }

    private static final void h(MultiVideoMatchDialog r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Handler r3 = r1.b;
        Message r4 = Message.obtain();
        r4.what = 1;
        r4.arg1 = 0;
        r3.sendMessage(r4);
    }

    private static final void i(MultiVideoMatchDialog r1, DialogInterface r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.b.removeCallbacksAndMessages(null);
        r1.d = null;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        e.a(this, r1);
    }

    @NotNull
    public final b f() {
        return this.a;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.A0;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r5) {
        if (r5 == null) goto L4;
        r5.setContentView(R.layout.multi_video_match_dialog);
    L4:
        Intrinsics.e(r5);
        SVGAImageView r0 = (SVGAImageView) r5.findViewById(R.id.svga_loading);
        DyResLoader r1 = DyResLoader.a;
        d r2 = v.w;
        Intrinsics.checkNotNullExpressionValue(r2, "multi_video_match_loading");
        r1.m(r0, r2, true);
        r5.setCancelable(false);
        r5.findViewById(R.id.icon_close).setOnClickListener(new com.yy.hiyo.channel.module.recommend.multivideo.b(this));
        r5.setOnDismissListener(new com.yy.hiyo.channel.module.recommend.multivideo.c(this));
    }

    @MainThread
    public final void j(int r5) {
        g().x(this);
        this.b.sendEmptyMessageDelayed(2, g);
        final long r0 = SystemClock.elapsedRealtime();
        Function1<String, Unit> r2 = new MultiVideoMatchDialog$showRequesting$1(r0, this);
        this.d = r2;
        com.yy.hiyo.channel.module.recommend.multivideo.a.a.b(r5, r2);
    }
}
