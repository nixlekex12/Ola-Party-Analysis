package com.yy.hiyo.channel.component.base.util;

import android.content.Intent;
import android.net.Uri;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.View;
import android.widget.TextView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.i0;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.base.utils.t1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    @NotNull
    public static final b a = null;

    public static final class a extends ClickableSpan {

        @NotNull
        private final String a;

        @Nullable
        private com.yy.base.callback.a<Boolean> b;

        public a(@NotNull String r2, @Nullable com.yy.base.callback.a<Boolean> r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
            this.a = r2;
            this.b = r3;
        }

        private final boolean a(String r5) {
            if (p1.G(r5) == false) goto L9;
            String r0 = Uri.parse(r5).getHost();
            if (p1.G(r0) == false) goto L9;
            if (t1.h(r0) == false) goto L9;
            boolean r1 = true;
        L10:
            m.l("HyperLinkUtil", "isInnerUrl url:%s, inner:%b", new Object[]{r5, Boolean.valueOf(r1)});
            return r1;
        L9:
            r1 = false;
            goto L10
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NotNull View r3) {
            Intrinsics.checkNotNullParameter(r3, "widget");
            if (a(this.a) == false) goto L7;
            c0 r4 = ServiceManagerProxy.d();
            Intrinsics.e(r4);
            ((i0) r4.U(i0.class)).nO(this.a);
            com.yy.base.callback.a<Boolean> r5 = this.b;
            if (r5 == null) goto L12;
            Boolean r0 = Boolean.TRUE;
        L10:
            r5.onResponse(r0);
            return;
        L12:
            return;
        L7:
            Intent r1 = new Intent("android.intent.action.VIEW", Uri.parse(this.a));
            r1.addFlags(268435456);
            g.b.startActivity(r1);
            r5 = this.b;
            if (r5 == null) goto L13;
            r0 = Boolean.FALSE;
            goto L10
        }
    }

    static {
        a = new b();
    }

    private b() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void b(b r0, TextView r1, com.yy.base.callback.a r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        r0.a(r1, r2);
    }

    public final void a(@NotNull TextView r14, @Nullable com.yy.base.callback.a<Boolean> r15) {
        Intrinsics.checkNotNullParameter(r14, "tv");
        CharSequence r0 = r14.getText();
        if ((r0 instanceof Spannable) == false) goto L37;
        int r1 = r0.length();
        CharSequence r2 = r14.getText();
        Intrinsics.f(r2, "null cannot be cast to non-null type android.text.Spannable");
        Spannable r3 = (Spannable) r2;
        URLSpan[] r4 = (URLSpan[]) r3.getSpans(0, r1, URLSpan.class);
        Intrinsics.checkNotNullExpressionValue(r4, "urlSpans");
        if (r4.length != 0) goto L7;
        boolean r5 = true;
    L8:
        if (r5 == false) goto L10;
        return;
    L10:
        SpannableStringBuilder r6 = new SpannableStringBuilder(r0);
        int r7 = r4.length;
        int r8 = 0;
    L11:
        if (r8 >= r7) goto L27;
        URLSpan r9 = r4[r8];
        String r10 = r9.getURL();
        Intrinsics.checkNotNullExpressionValue(r10, RemoteMessageConst.Notification.URL);
        if (h.P(r10, "http://", false, 2, null) == false) goto L15;
    L16:
        a r11 = new a(r10, r15);
        int r12 = r3.getSpanStart(r9);
        int r13 = r3.getSpanEnd(r9);
        if (r12 < 0) goto L26;
        if (r13 < 0) goto L26;
        if (r12 > r13) goto L26;
        if (r12 > r0.length()) goto L26;
        if (r1 > r0.length()) goto L26;
        r6.setSpan(r11, r12, r13, 17);
    L26:
        r8 = r8 + 1;
        goto L11
    L15:
        if (h.P(r10, "https://", false, 2, null) == false) goto L26;
    L27:
        r14.setText(r6);
        return;
    L7:
        r5 = false;
        goto L8
    }
}
