package com.yy.hiyo.plugintools.budredhead.ui;

import android.app.Dialog;
import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.a1;
import com.yy.hiyo.dyres.api.DyResLoader;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class s implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    public static final a k = null;

    @NotNull
    private final b a;

    @NotNull
    private final com.yy.hiyo.dyres.inner.d b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;

    @Nullable
    private YYTextView f;

    @Nullable
    private YYTextView g;

    @Nullable
    private YYTextView h;

    @Nullable
    private YYTextView i;

    @Nullable
    private RecycleImageView j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
        void a();

        void c();
    }

    static {
        k = new a(null);
    }

    public s(@NotNull b r2, @NotNull com.yy.hiyo.dyres.inner.d r3, @NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        Intrinsics.checkNotNullParameter(r3, "dr");
        Intrinsics.checkNotNullParameter(r4, "title");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.CONTENT);
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    public static /* synthetic */ void a(s r0, View r1) {
        f(r0, r1);
    }

    public static /* synthetic */ void b(s r0, DialogInterface r1) {
        g(r0, r1);
    }

    public static /* synthetic */ void c(s r0, View r1) {
        e(r0, r1);
    }

    private final void d(Dialog r6) {
        WindowManager.LayoutParams r2 = null;
        r6.setContentView(View.inflate(r6.getContext(), h(), null));
        Window r0 = r6.getWindow();
        if (r0 == null) goto L6;
        r2 = r0.getAttributes();
    L6:
        if (r2 == null) goto L9;
        r2.width = (int) (((double) a1.f().m()) * 0.778d);
    L9:
        if (r2 == null) goto L12;
        r2.height = (int) ((((double) a1.f().m()) * 0.778d) * 1.1d);
    L12:
        this.f = (YYTextView) r6.findViewById(R.id.titleTv);
        this.g = (YYTextView) r6.findViewById(R.id.recommendTitleTv);
        this.h = (YYTextView) r6.findViewById(R.id.contentTv);
        this.i = (YYTextView) r6.findViewById(R.id.bottom_tv);
        this.j = (RecycleImageView) r6.findViewById(R.id.bgImg);
        YYTextView r1 = this.f;
        if (r1 == null) goto L16;
        r1.setText(this.c);
    L16:
        YYTextView r3 = this.h;
        if (r3 == null) goto L20;
        r3.setText(this.d);
    L20:
        View r4 = r6.findViewById(R.id.titleTv);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.titleTv)");
        FontUtils.d((YYTextView) r4, FontUtils.b(FontUtils.FontType.HagoTitle));
        DyResLoader.a.f(this.j, this.b);
        Window r5 = r6.getWindow();
        if (r5 == null) goto L23;
        r5.setGravity(17);
    L23:
        Window r7 = r6.getWindow();
        if (r7 == null) goto L27;
        r7.setAttributes(r2);
    L27:
        r6.findViewById(R.id.closeImg).setOnClickListener(new p(this));
        YYTextView r8 = this.i;
        if (r8 == null) goto L30;
        r8.setOnClickListener(new q(this));
    L30:
        r6.setOnDismissListener(new r(this));
    }

    private static final void e(s r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.c();
    }

    private static final void f(s r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.a();
    }

    private static final void g(s r0, DialogInterface r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.i();
    }

    private final int h() {
        return R.layout.layout_play_tools_recommend_dialog;
    }

    private final void i() {
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.Y1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r1) {
        if (r1 == null) goto L5;
        d(r1);
        return;
    }
}
