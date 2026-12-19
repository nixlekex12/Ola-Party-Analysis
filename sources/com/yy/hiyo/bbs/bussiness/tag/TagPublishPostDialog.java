package com.yy.hiyo.bbs.bussiness.tag;

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.ani.h;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.framework.core.ui.dialog.frame.g;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.y;
import com.yy.hiyo.bbs.h1;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class TagPublishPostDialog implements f {

    @Nullable
    private BasePostInfo a;

    @Nullable
    private YYLinearLayout b;

    @Nullable
    private YYLinearLayout c;

    @Nullable
    private ValueAnimator d;

    @Nullable
    private YYImageView f;

    @Nullable
    private YYImageView g;

    @Nullable
    private YYTextView h;

    @Nullable
    private YYTextView i;
    private int j;
    private int k;
    private int l;

    @NotNull
    private final j m;

    @Nullable
    private YYImageView n;

    public TagPublishPostDialog() {
        this.l = 3;
        this.m = k.b(TagPublishPostDialog$channelList$2.INSTANCE);
    }

    public static /* synthetic */ void a(TagPublishPostDialog r0, View r1) {
        g(r0, r1);
    }

    public static /* synthetic */ void b(Dialog r0, View r1) {
        h(r0, r1);
    }

    public static /* synthetic */ void c(TagPublishPostDialog r0, ValueAnimator r1) {
        i(r0, r1);
    }

    public static /* synthetic */ void d(TagPublishPostDialog r0, View r1) {
        f(r0, r1);
    }

    private static final void f(TagPublishPostDialog r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.l(r0.k);
    }

    private static final void g(TagPublishPostDialog r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.l(r0.j);
    }

    private static final void h(Dialog r0, View r1) {
        r0.dismiss();
    }

    private static final void i(TagPublishPostDialog r3, ValueAnimator r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "it");
        YYImageView r0 = r3.f;
        if (r0 == null) goto L6;
        Object r2 = r4.getAnimatedValue();
        Intrinsics.f(r2, "null cannot be cast to non-null type kotlin.Float");
        r0.setScaleX(((Float) r2).floatValue());
    L6:
        YYImageView r5 = r3.f;
        if (r5 == null) goto L11;
        Object r6 = r4.getAnimatedValue();
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.Float");
        r5.setScaleY(((Float) r6).floatValue());
        return;
    }

    private final void j() {
        if (e() != null) goto L5;
        return;
    L5:
        int r0 = 0;
        int r1 = e().size();
        if (r1 >= 0) goto L8;
        return;
    L8:
        if (r0 > 1) goto L9;
        y.a r3 = y.d;
        com.yy.hiyo.share.base.a r4 = e().get(r0);
        Intrinsics.checkNotNullExpressionValue(r4, "channelList[index]");
        y r5 = r3.a(r4);
        if (r0 == 0) goto L20;
        if (r0 != 1) goto L27;
        this.k = r5.a();
        YYImageView r2 = this.g;
        if (r2 == null) goto L17;
        r2.setImageResource(r5.b());
    L17:
        YYTextView r6 = this.i;
        if (r6 == null) goto L27;
    L26:
        r6.setText(x0.k(r5.c()));
    L27:
        if (r0 == r1) goto L32;
        r0 = r0 + 1;
        goto L8
    L32:
        return;
    L20:
        this.j = r5.a();
        YYImageView r7 = this.f;
        if (r7 == null) goto L23;
        r7.setImageResource(r5.b());
    L23:
        r6 = this.h;
        if (r6 != null) goto L26;
    }

    private final void l(int r10) {
        if (this.a == null) goto L6;
        com.yy.hiyo.bbs.base.service.c r0 = (com.yy.hiyo.bbs.base.service.c) ServiceManagerProxy.c().U(com.yy.hiyo.bbs.base.service.c.class);
        BasePostInfo r1 = this.a;
        Intrinsics.e(r1);
        r0.cB(r1, new com.yy.hiyo.share.base.bean.c(0, "", "", r10), this.l);
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    public final List<com.yy.hiyo.share.base.a> e() {
        return (List) this.m.getValue();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return g.F0;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable final Dialog r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.getWindow() == null) goto L36;
        Window r0 = r4.getWindow();
        Intrinsics.e(r0);
        WindowManager.LayoutParams r1 = r0.getAttributes();
        r1.gravity = 80;
        r0.setAttributes(r1);
        r0.setDimAmount(0.0f);
        r0.setWindowAnimations(R.style.bottom_dialog_anim);
        r4.setCancelable(true);
        r4.setCanceledOnTouchOutside(true);
        r4.setContentView(R.layout.layout_share_post_success_dialog);
        this.c = (YYLinearLayout) r4.findViewById(R.id.tvWhats);
        this.b = (YYLinearLayout) r4.findViewById(R.id.layoutFacebook);
        this.f = (YYImageView) r4.findViewById(R.id.imageW);
        this.g = (YYImageView) r4.findViewById(R.id.imageF);
        this.h = (YYTextView) r4.findViewById(R.id.textW);
        this.i = (YYTextView) r4.findViewById(R.id.textF);
        this.n = (YYImageView) r4.findViewById(R.id.imageClose);
        YYLinearLayout r2 = this.b;
        if (r2 == null) goto L9;
        r2.setOnClickListener(new a(this));
    L9:
        YYLinearLayout r3 = this.c;
        if (r3 == null) goto L12;
        r3.setOnClickListener(new b(this));
    L12:
        YYImageView r5 = this.n;
        if (r5 == null) goto L15;
        r5.setOnClickListener(new c(r4));
    L15:
        ValueAnimator r6 = h.ofFloat(new float[]{0.9f, 1.1f});
        this.d = r6;
        if (r6 == null) goto L19;
        r6.setDuration(500);
    L19:
        ValueAnimator r7 = this.d;
        if (r7 == null) goto L23;
        r7.setRepeatCount(-1);
    L23:
        ValueAnimator r8 = this.d;
        if (r8 == null) goto L27;
        r8.setRepeatMode(2);
    L27:
        ValueAnimator r9 = this.d;
        if (r9 == null) goto L30;
        r9.addUpdateListener(new d(this));
    L30:
        ValueAnimator r10 = this.d;
        if (r10 == null) goto L33;
        r10.start();
    L33:
        com.yy.base.ani.a.c(this.d, this.f, "TagPublishPostDialog");
        j();
        return;
    }

    public final void k(@Nullable Object r1, int r2) {
        this.l = r2;
        if ((r1 instanceof h1) == false) goto L7;
        BasePostInfo r3 = ((h1) r1).b();
    L5:
        this.a = r3;
        return;
    L7:
        if ((r1 instanceof BasePostInfo) == false) goto L10;
        r3 = (BasePostInfo) r1;
        goto L5
    }
}
