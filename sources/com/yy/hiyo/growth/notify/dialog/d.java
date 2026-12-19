package com.yy.hiyo.growth.notify.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.dialog.frame.e;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.framework.core.ui.dialog.frame.g;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class d implements f {

    @NotNull
    public static final a g = null;
    private TextView a;
    private TextView b;
    private ImageView c;

    @Nullable
    private RecycleImageView d;

    @Nullable
    private b f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b {
        private final int a;

        @NotNull
        private final String b;

        @NotNull
        private final String c;

        @NotNull
        private final String d;

        @Nullable
        private final Function0<Unit> e;
        private int f;

        public b(int r2, @NotNull String r3, @NotNull String r4, @NotNull String r5, @Nullable Function0<Unit> r6) {
            Intrinsics.checkNotNullParameter(r3, "title");
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CONTENT);
            Intrinsics.checkNotNullParameter(r5, "avatar");
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
            this.f = -1;
        }

        @NotNull
        public final String a() {
            return this.d;
        }

        @NotNull
        public final String b() {
            return this.c;
        }

        public final int c() {
            return this.a;
        }

        public final int d() {
            return this.f;
        }

        @NotNull
        public final String e() {
            return this.b;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof b) == true) goto L8;
            return false;
        L8:
            b r6 = (b) r5;
            if (this.a == r6.a) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.b, r6.b) == true) goto L15;
            return false;
        L15:
            if (Intrinsics.c(this.c, r6.c) == true) goto L18;
            return false;
        L18:
            if (Intrinsics.c(this.d, r6.d) == true) goto L21;
            return false;
        L21:
            if (Intrinsics.c(this.e, r6.e) == true) goto L23;
            return false;
        L23:
            return true;
        }

        @Nullable
        public final Function0<Unit> f() {
            return this.e;
        }

        public final void g(int r1) {
            this.f = r1;
        }

        public int hashCode() {
            int r0 = ((((((this.a * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31;
            Function0<Unit> r1 = this.e;
            if (r1 != null) goto L5;
            int r2 = 0;
        L7:
            return r0 + r2;
        L5:
            r2 = r1.hashCode();
            goto L7
        }

        @NotNull
        public String toString() {
            return "DialogDataBean(dialogType=" + this.a + ", title=" + this.b + ", content=" + this.c + ", avatar=" + this.d + ", toTurnOnNotify=" + this.e + ')';
        }
    }

    static {
        g = new a(null);
    }

    public d() {
    }

    public static /* synthetic */ void a(d r0, DialogInterface r1) {
        g(r0, r1);
    }

    public static /* synthetic */ void b(Dialog r0, View r1) {
        e(r0, r1);
    }

    public static /* synthetic */ void c(d r0, Dialog r1, View r2) {
        f(r0, r1, r2);
    }

    private final void d(Integer r3, String r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.intValue() == (-1)) goto L8;
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20025571").p("function_id", r4).p("location", r3.toString()));
        return;
    }

    private static final void e(Dialog r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$dialog");
        r0.cancel();
    }

    private static final void f(d r1, Dialog r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$dialog");
        b r4 = r1.f;
        if (r4 == null) goto L11;
        Function0<Unit> r5 = r4.f();
        if (r5 == null) goto L11;
        r5.invoke();
        b r6 = r1.f;
        if (r6 == null) goto L9;
        Integer r7 = Integer.valueOf(r6.d());
    L10:
        r1.d(r7, "notification_pr_dialog_click");
        goto L11
    L9:
        r7 = null;
    L11:
        r2.cancel();
    }

    private static final void g(d r1, DialogInterface r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        b r3 = r1.f;
        if (r3 == null) goto L5;
        Integer r4 = Integer.valueOf(r3.d());
    L6:
        r1.d(r4, "notification_pr_dialog_close");
        return;
    L5:
        r4 = null;
        goto L6
    }

    private final int h() {
        int r0 = l.l(new IntRange(0, 6), Random.Default) % 6;
        if (r0 != 0) goto L5;
        return R.drawable.ic_notify_guide_avatar_1;
    L5:
        if (r0 != 1) goto L7;
        return R.drawable.ic_notify_guide_avatar_2;
    L7:
        if (r0 != 2) goto L9;
        return R.drawable.ic_notify_guide_avatar_3;
    L9:
        if (r0 != 3) goto L11;
        return R.drawable.ic_notify_guide_avatar_4;
    L11:
        if (r0 == 4) goto L13;
        return R.drawable.ic_notify_guide_avatar_6;
    L13:
        return R.drawable.ic_notify_guide_avatar_5;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return g.K0;
    }

    public final void i(@NotNull h r2, @NotNull b r3) {
        Intrinsics.checkNotNullParameter(r2, "dialogLinkManager");
        Intrinsics.checkNotNullParameter(r3, "bean");
        this.f = r3;
        r2.x(this);
        b r4 = this.f;
        if (r4 == null) goto L5;
        Integer r5 = Integer.valueOf(r4.d());
    L6:
        d(r5, "notification_pr_dialog_show");
        return;
    L5:
        r5 = null;
        goto L6
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@NotNull final Dialog r8) {
        Intrinsics.checkNotNullParameter(r8, "dialog");
        r8.setContentView(R.layout.dialog_notification_guide);
        View r0 = r8.findViewById(R.id.clRoot);
        GradientDrawable r1 = new GradientDrawable();
        r1.setCornerRadius(w0.d(10));
        r1.setColor(-1);
        r0.setBackground(r1);
        r8.findViewById(R.id.ivClose).setOnClickListener(new com.yy.hiyo.growth.notify.dialog.a(r8));
        View r2 = r8.findViewById(R.id.tvContent);
        Intrinsics.checkNotNullExpressionValue(r2, "dialog.findViewById(R.id.tvContent)");
        this.b = (TextView) r2;
        View r3 = r8.findViewById(R.id.tvTitle);
        Intrinsics.checkNotNullExpressionValue(r3, "dialog.findViewById(R.id.tvTitle)");
        this.a = (TextView) r3;
        View r4 = r8.findViewById(R.id.ivTopImage);
        Intrinsics.checkNotNullExpressionValue(r4, "dialog.findViewById(R.id.ivTopImage)");
        this.c = (ImageView) r4;
        b r5 = this.f;
        if (r5 == null) goto L40;
        TextView r6 = this.b;
        ImageView r7 = null;
        if (r6 != null) goto L7;
        Intrinsics.x("tvContent");
        r6 = null;
    L7:
        r6.setText(r5.b());
        TextView r9 = this.a;
        if (r9 != null) goto L10;
        Intrinsics.x("tvTitle");
        r9 = null;
    L10:
        r9.setText(r5.e());
        int r10 = r5.c();
        if (r10 != 1) goto L13;
        RecycleImageView r11 = (RecycleImageView) r8.findViewById(R.id.ivAvatarMiddle);
        this.d = r11;
        Intrinsics.e(r11);
        com.yy.base.imageloader.g.R(r11, r5.a() + x1.q(64, 64), R.drawable.icon_default_photo);
        ImageView r12 = this.c;
        if (r12 != null) goto L34;
        Intrinsics.x("ivTopImage");
    L35:
        int r13 = R.drawable.ic_notify_guide_user;
    L36:
        r7.setImageResource(r13);
        RecycleImageView r14 = this.d;
        if (r14 == null) goto L40;
        r14.setVisibility(0);
        goto L40
    L34:
        r7 = r12;
        goto L35
    L13:
        if (r10 == 2) goto L26;
        View r15 = r8.findViewById(R.id.tvImageInside);
        if (r15 == null) goto L18;
        Intrinsics.checkNotNullExpressionValue(r15, "findViewById<View>(R.id.tvImageInside)");
        r15.setVisibility(0);
    L18:
        RecycleImageView r16 = (RecycleImageView) r8.findViewById(R.id.ivAvatarLeft);
        this.d = r16;
        if (r16 == null) goto L21;
        r16.setImageResource(h());
    L21:
        ImageView r17 = this.c;
        if (r17 != null) goto L24;
        Intrinsics.x("ivTopImage");
    L25:
        r13 = R.drawable.ic_notify_guide_im;
        goto L36
    L24:
        r7 = r17;
        goto L25
    L26:
        ImageView r18 = this.c;
        if (r18 != null) goto L29;
        Intrinsics.x("ivTopImage");
    L30:
        r13 = R.drawable.ic_notify_guide_recharge;
        goto L36
    L29:
        r7 = r18;
    L40:
        View r19 = r8.findViewById(R.id.tvConfirm);
        StateListDrawable r20 = new StateListDrawable();
        r20.addState(new int[]{android.R.attr.state_pressed}, x0.e(R.drawable.next_btn_press));
        r20.addState(new int[]{-16842910}, x0.e(R.drawable.next_btn_normal));
        r19.setBackground(r20);
        r19.setOnClickListener(new com.yy.hiyo.growth.notify.dialog.b(this, r8));
        r8.setOnDismissListener(new c(this));
    }
}
