package com.yy.hiyo.component.publicscreen.holder;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.base.bean.LackUserInfoBean;
import com.yy.hiyo.component.publicscreen.msg.LackUserInfoMsg;
import com.yy.hiyo.component.publicscreen.widge.BaseUserTitleView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class l0 extends e<LackUserInfoMsg> {

    @NotNull
    public static final a u = null;
    private static final int v = 0;
    private static final int w = 0;

    @Nullable
    private YYTextView s;

    @Nullable
    private BaseUserTitleView t;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        u = new a(null);
        v = com.yy.base.utils.x0.d(R.dimen.dp_5);
        w = com.yy.base.utils.x0.d(R.dimen.dp_10);
    }

    public l0(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2, true);
        this.s = (YYTextView) r2.findViewById(R.id.tv_c_text);
        this.t = (BaseUserTitleView) r2.findViewById(R.id.butv_c);
        YYTextView r3 = this.s;
        if (r3 == null) goto L6;
        r3.setMovementMethod(com.yy.appbase.ui.utils.c.a());
    L6:
        BaseUserTitleView r4 = this.t;
        if (r4 == null) goto L10;
        r4.setOnMeasuredListener(new j0(this));
        return;
    }

    public static /* synthetic */ void i0(l0 r0) {
        m0(r0);
    }

    public static /* synthetic */ void j0(l0 r0, int r1, int r2) {
        k0(r0, r1, r2);
    }

    private static final void k0(final l0 r0, int r1, int r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.base.taskexecutor.u.W(new k0(r0));
    }

    private final int l0(ViewGroup.MarginLayoutParams r2) {
        YYTextView r0 = this.s;
        Intrinsics.e(r0);
        r0.setLayoutParams(r2);
        BaseUserTitleView r3 = this.t;
        if (r3 == null) goto L6;
        return r3.getWidth();
    L6:
        return w + 0;
    }

    private static final void m0(l0 r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.o0();
    }

    private final void n0(CharSequence r10, int r11) {
        SpannableStringBuilder r0 = new SpannableStringBuilder(r10);
        com.yy.hiyo.channel.component.publicscreen.holder.a r1 = new com.yy.hiyo.channel.component.publicscreen.holder.a(1, r11);
        int r12 = kotlin.text.h.h0(r10.toString(), "\n", 0, false, 6, null);
        if (r12 != (-1)) goto L5;
        r12 = r0.length();
    L5:
        r0.setSpan(r1, 0, r12, 17);
        YYTextView r13 = this.s;
        Intrinsics.e(r13);
        r13.setText(r0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void o0() {
        LackUserInfoBean r0 = ((LackUserInfoMsg) E()).getLackUserInfoBean();
        boolean r1 = false;
        if (r0 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L10;
        String r3 = com.yy.base.utils.x0.k(R.string.lack_user_info_tip_avatar);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.lack_user_info_tip_avatar)");
    L11:
        LackUserInfoBean r4 = ((LackUserInfoMsg) E()).getLackUserInfoBean();
        if (r4 != null) goto L14;
    L16:
        boolean r5 = false;
    L18:
        if (r5 == true) goto L20;
    L23:
        LackUserInfoBean r6 = ((LackUserInfoMsg) E()).getLackUserInfoBean();
        if (r6 != null) goto L26;
    L28:
        boolean r7 = false;
    L29:
        if (r7 == true) goto L31;
    L34:
        com.yy.hiyo.component.publicscreen.theme.h r8 = this.f.d("msg_text");
        if (r8 == null) goto L37;
        int r9 = r8.f();
    L38:
        SpannableStringBuilder r10 = com.yy.base.utils.k1.a(new com.yy.base.utils.k1.b[]{new com.yy.base.utils.k1.c(com.yy.base.utils.x0.l(R.string.lack_user_info_tip_content, new Object[]{r3}) + "  ", com.yy.base.utils.i.e("#ffffff")), new com.yy.base.utils.k1.c(com.yy.base.utils.x0.k(R.string.lack_user_info_tip_edit), new k4(r9))});
        com.yy.hiyo.component.publicscreen.theme.c r11 = this.f;
        if (r11 != null) goto L41;
    L43:
        if (r1 == false) goto L45;
        YYTextView r12 = this.s;
        Intrinsics.e(r12);
        r12.setText(r10);
        return;
    L45:
        YYTextView r13 = this.s;
        Intrinsics.e(r13);
        ViewGroup.LayoutParams r14 = r13.getLayoutParams();
        Intrinsics.f(r14, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        int r15 = l0((ViewGroup.MarginLayoutParams) r14);
        Intrinsics.checkNotNullExpressionValue(r10, "msgText");
        n0(r10, r15);
        return;
    L41:
        if (r11.C2() != 1) goto L43;
        r1 = true;
        goto L43
    L37:
        r9 = com.yy.base.utils.x0.b(R.color.color_335aff);
        goto L38
    L31:
        if (TextUtils.isEmpty(r3) == true) goto L33;
        r3 = r3 + '/';
    L33:
        r3 = r3 + com.yy.base.utils.x0.k(R.string.lack_user_info_tip_age);
        goto L34
    L26:
        if (r6.getAge() != true) goto L28;
        r7 = true;
        goto L29
    L20:
        if (TextUtils.isEmpty(r3) == true) goto L22;
        r3 = r3 + '/';
    L22:
        r3 = r3 + com.yy.base.utils.x0.k(R.string.edit_Gender);
        goto L23
    L14:
        if (r4.getSex() != true) goto L16;
        r5 = true;
        goto L18
    L10:
        r3 = "";
        goto L11
    L5:
        if (r0.getAvatar() != true) goto L7;
        r2 = true;
        goto L8
    }
}
