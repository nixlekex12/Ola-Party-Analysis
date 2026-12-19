package com.yy.hiyo.channel.component.bigface;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.PopupWindow;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.SVGAParser;
import com.opensource.svgaplayer.z;
import com.yy.appbase.data.FaceDbBean;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class m {

    @NotNull
    private final Context a;

    @NotNull
    private final com.yy.hiyo.channel.component.bigface.b b;
    private final View c;

    @NotNull
    private final SVGAImageView d;

    @NotNull
    private final YYTextView e;

    @Nullable
    private PopupWindow f;
    private final int g;
    private final int h;

    public static final class a implements com.yy.hiyo.channel.base.callback.bigface.b {
        final /* synthetic */ String a;
        final /* synthetic */ m b;

        a(String r1, m r2) {
            this.a = r1;
            this.b = r2;
        }

        public static /* synthetic */ void a(m r0, File r1) {
            c(r0, r1);
        }

        private static final void c(m r1, File r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$file");
            m.e(r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.callback.bigface.b
        public void b(@Nullable HashMap<String, String> r4) {
            if (r4 == null) goto L8;
            String r5 = r4.get(this.a);
            if (TextUtils.isEmpty(r5) == true) goto L7;
            final File r0 = new File(r5);
            final m r6 = this.b;
            com.yy.base.taskexecutor.u.q(new l(r6, r0));
            return;
        L7:
            com.yy.base.logger.m.d("FacePreviewWindow", "filePath is empty", new Object[0]);
            return;
        L8:
            com.yy.base.logger.m.d("FacePreviewWindow", "resValue is null", new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.callback.bigface.b
        public void onError(int r3, @Nullable String r4) {
            com.yy.base.logger.m.d("FacePreviewWindow", "showSvga: errorType:%d, errorInfo: %s", new Object[]{Integer.valueOf(r3), r4});
        }
    }

    public static final class b implements SVGAParser.b {
        final /* synthetic */ m a;

        b(m r1) {
            this.a = r1;
        }

        @Override // com.opensource.svgaplayer.SVGAParser.b
        public void a(@Nullable Throwable r1, @NotNull String r2) {
            SVGAParser.b.a.a(this, r1, r2);
        }

        @Override // com.opensource.svgaplayer.SVGAParser.b
        public void b(@NotNull z r2) {
            Intrinsics.checkNotNullParameter(r2, "videoItem");
            if (m.d(this.a).m() == false) goto L5;
            m.d(this.a).I();
        L5:
            com.opensource.svgaplayer.h r0 = new com.opensource.svgaplayer.h(r2);
            m.d(this.a).setImageDrawable(r0);
            m.d(this.a).setLoops(-1);
            m.d(this.a).F();
        }

        @Override // com.opensource.svgaplayer.SVGAParser.b
        public void onError() {
            com.yy.base.logger.m.d("FacePreviewWindow", "大表情 svga parser fail", new Object[0]);
        }
    }

    public m(@NotNull Context r2, @NotNull com.yy.hiyo.channel.component.bigface.b r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "listener");
        this.a = r2;
        this.b = r3;
        View r4 = View.inflate(r2, R.layout.layout_big_face_preview_bubble, null);
        this.c = r4;
        View r5 = r4.findViewById(R.id.bigFacePreView);
        Intrinsics.checkNotNullExpressionValue(r5, "bubble.findViewById(R.id.bigFacePreView)");
        this.d = (SVGAImageView) r5;
        View r6 = r4.findViewById(R.id.buyTv);
        Intrinsics.checkNotNullExpressionValue(r6, "bubble.findViewById(R.id.buyTv)");
        YYTextView r7 = (YYTextView) r6;
        this.e = r7;
        this.g = CommonExtensionsKt.d(-50).intValue();
        this.h = CommonExtensionsKt.d(-100).intValue();
        r7.setOnClickListener(new k(this));
    }

    public static /* synthetic */ void a(m r0) {
        h(r0);
    }

    public static /* synthetic */ void b(m r0, View r1) {
        c(r0, r1);
    }

    private static final void c(m r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.I1();
    }

    public static final /* synthetic */ SVGAImageView d(m r0) {
        return r0.d;
    }

    public static final /* synthetic */ void e(m r0, File r1) {
        r0.j(r1);
    }

    private static final void h(m r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.d.m() == false) goto L6;
        r1.d.I();
        return;
    }

    private final void i(FaceDbBean r4) {
        o.l().s(r4);
        String r0 = r4.getFaceId() + ".svga";
        o.l().n(r4, r0, new a(r0, this));
    }

    private final void j(File r8) {
        SVGAParser r0 = new SVGAParser(this.a);
        r0.M(this.d);
        if (r8.exists() == true) goto L15;
        com.yy.base.logger.m.l("FacePreviewWindow", "大表情 svga 文件不存在", new Object[0]);
    L9:
        FileInputStream r1 = null;
    L10:
        if (r1 != null) goto L13;
        com.yy.base.logger.m.l("FacePreviewWindow", "大表情 svga  的 inputstream is null", new Object[0]);
        return;
    L13:
        String r2 = r8.getName();
        Intrinsics.checkNotNullExpressionValue(r2, "svgaFile.name");
        r0.q(r1, r2, new b(this), true, null, r8.getName());
        return;
    L15:
        r1 = new FileInputStream(r8);     // Catch: FileNotFoundException -> L6
    L6:
        e = move-exception;
        com.yy.base.logger.m.l("FacePreviewWindow", "大表情 svga 解析 inputStream 出错", new Object[0]);
        e.printStackTrace();
        goto L9
    }

    public final void f() {
        if (this.d.m() == false) goto L5;
        this.d.I();
    L5:
        PopupWindow r0 = this.f;
        if (r0 == null) goto L9;
        r0.dismiss();
        return;
    }

    public final void g(@NotNull View r6, @NotNull FaceDbBean r7, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r6, "anchor");
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r8, "buyUrl");
        i(r7);
        if (r8.length() != 0) goto L5;
        boolean r9 = true;
    L6:
        if (r9 == false) goto L8;
        this.e.setVisibility(8);
        float r10 = 180.0f;
    L9:
        int r11 = -w0.d(r10);
        PopupWindow r1 = this.f;
        if (r1 == null) goto L12;
        Boolean r2 = Boolean.valueOf(r1.isShowing());
    L14:
        if (com.yy.appbase.extension.a.a(r2) == false) goto L17;
        return;
    L17:
        if (this.f != null) goto L19;
        PopupWindow r3 = new PopupWindow(this.c, w0.d(110.0f), -2);
        r3.setOutsideTouchable(true);
        r3.setBackgroundDrawable(new ColorDrawable(0));
        r3.setOnDismissListener(new j(this));
        this.f = r3;
    L19:
        PopupWindow r12 = this.f;
        Intrinsics.e(r12);
        androidx.core.widget.n.c(r12, r6, CommonExtensionsKt.d(-25).intValue(), r11, 81);
        return;
    L12:
        r2 = null;
        goto L14
    L8:
        this.e.setVisibility(0);
        r10 = 210.0f;
        goto L9
    L5:
        r9 = false;
        goto L6
    }
}
