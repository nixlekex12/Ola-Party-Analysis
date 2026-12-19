package com.yy.hiyo.channel.creator.widget;

import android.content.Context;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import biz.ChannelEnterMode;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.utils.q1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class e extends com.yy.framework.core.ui.dialog.frame.YYDialog.b {

    @Nullable
    private View a;

    @Nullable
    private a b;
    private int c;

    public interface a {
        void a(int r1);
    }

    public e(@NotNull Context r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        this.c = ChannelEnterMode.CHANNEL_ENTER_MODE_NONE.getValue();
        z(r2, r3);
    }

    private static final void B(e r1, YYImageView r2, YYImageView r3, YYImageView r4, YYImageView r5, View r6) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$ivMemberSelected");
        Intrinsics.checkNotNullParameter(r3, "$ivEveryoneSelected");
        Intrinsics.checkNotNullParameter(r4, "$ivPasswordSelected");
        Intrinsics.checkNotNullParameter(r5, "$ivFansFollowSelected");
        r1.I(r2, new View[]{r3, r4, r5});
        a r7 = r1.b;
        if (r7 == null) goto L5;
        r7.a(ChannelEnterMode.CEM_MEMBER.getValue());
    L5:
        r1.dismiss();
    }

    private static final void C(e r1, YYImageView r2, YYImageView r3, YYImageView r4, YYImageView r5, View r6) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$ivEveryoneSelected");
        Intrinsics.checkNotNullParameter(r3, "$ivMemberSelected");
        Intrinsics.checkNotNullParameter(r4, "$ivPasswordSelected");
        Intrinsics.checkNotNullParameter(r5, "$ivFansFollowSelected");
        r1.I(r2, new View[]{r3, r4, r5});
        a r7 = r1.b;
        if (r7 == null) goto L5;
        r7.a(ChannelEnterMode.CEM_FREE.getValue());
    L5:
        r1.dismiss();
    }

    private static final void D(e r1, YYImageView r2, YYImageView r3, YYImageView r4, YYImageView r5, View r6) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$ivPasswordSelected");
        Intrinsics.checkNotNullParameter(r3, "$ivMemberSelected");
        Intrinsics.checkNotNullParameter(r4, "$ivEveryoneSelected");
        Intrinsics.checkNotNullParameter(r5, "$ivFansFollowSelected");
        r1.I(r2, new View[]{r3, r4, r5});
        a r7 = r1.b;
        if (r7 == null) goto L5;
        r7.a(ChannelEnterMode.CEM_PASSWORD.getValue());
    L5:
        r1.dismiss();
    }

    private static final void E(e r1, YYImageView r2, YYImageView r3, YYImageView r4, YYImageView r5, View r6) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$ivFansFollowSelected");
        Intrinsics.checkNotNullParameter(r3, "$ivPasswordSelected");
        Intrinsics.checkNotNullParameter(r4, "$ivMemberSelected");
        Intrinsics.checkNotNullParameter(r5, "$ivEveryoneSelected");
        r1.I(r2, new View[]{r3, r4, r5});
        a r7 = r1.b;
        if (r7 == null) goto L5;
        r7.a(ChannelEnterMode.CEM_MEMBER_FANS.getValue());
    L5:
        r1.dismiss();
    }

    private final void H(View... r5) {
        int r0 = r5.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        r5[r1].setVisibility(4);
        r1 = r1 + 1;
        goto L3
    }

    private final void I(View r4, View... r5) {
        int r0 = 0;
        r4.setVisibility(0);
        int r6 = r5.length;
    L3:
        if (r0 >= r6) goto L5;
        r5[r0].setVisibility(4);
        r0 = r0 + 1;
        goto L3
    }

    public static /* synthetic */ void p(e r0, YYImageView r1, YYImageView r2, YYImageView r3, YYImageView r4, View r5) {
        B(r0, r1, r2, r3, r4, r5);
    }

    public static /* synthetic */ void r(e r0, YYImageView r1, YYImageView r2, YYImageView r3, YYImageView r4, View r5) {
        D(r0, r1, r2, r3, r4, r5);
    }

    public static /* synthetic */ void s(e r0, YYImageView r1, YYImageView r2, YYImageView r3, YYImageView r4, View r5) {
        E(r0, r1, r2, r3, r4, r5);
    }

    public static /* synthetic */ void v(e r0, YYImageView r1, YYImageView r2, YYImageView r3, YYImageView r4, View r5) {
        C(r0, r1, r2, r3, r4, r5);
    }

    private final void z(Context r17, int r18) {
        this.c = r18;
        YYImageView r2 = null;
        View r1 = View.inflate(r17, R.layout.layout_channel_group_permission_dialog, null);
        this.a = r1;
        if (r1 == null) goto L5;
        LinearLayout r7 = (LinearLayout) r1.findViewById(R.id.llMemberMode);
    L6:
        Intrinsics.f(r7, "null cannot be cast to non-null type android.widget.LinearLayout");
        View r4 = this.a;
        if (r4 == null) goto L9;
        LinearLayout r8 = (LinearLayout) r4.findViewById(R.id.llEveryondMode);
    L10:
        Intrinsics.f(r8, "null cannot be cast to non-null type android.widget.LinearLayout");
        View r5 = this.a;
        if (r5 == null) goto L13;
        LinearLayout r9 = (LinearLayout) r5.findViewById(R.id.llPasswordMode);
    L14:
        Intrinsics.f(r9, "null cannot be cast to non-null type android.widget.LinearLayout");
        View r6 = this.a;
        if (r6 == null) goto L17;
        LinearLayout r10 = (LinearLayout) r6.findViewById(R.id.llFansFollowMode);
    L18:
        Intrinsics.f(r10, "null cannot be cast to non-null type android.widget.LinearLayout");
        View r3 = this.a;
        if (r3 == null) goto L21;
        YYImageView r11 = (YYImageView) r3.findViewById(R.id.ivMemberSelected);
    L22:
        Intrinsics.f(r11, "null cannot be cast to non-null type com.yy.base.memoryrecycle.views.YYImageView");
        View r12 = this.a;
        if (r12 == null) goto L25;
        YYImageView r13 = (YYImageView) r12.findViewById(R.id.ivEveryoneSelected);
    L26:
        Intrinsics.f(r13, "null cannot be cast to non-null type com.yy.base.memoryrecycle.views.YYImageView");
        View r14 = this.a;
        if (r14 == null) goto L29;
        YYImageView r15 = (YYImageView) r14.findViewById(R.id.ivPasswordSelected);
    L30:
        Intrinsics.f(r15, "null cannot be cast to non-null type com.yy.base.memoryrecycle.views.YYImageView");
        View r16 = this.a;
        if (r16 == null) goto L33;
        r2 = (YYImageView) r16.findViewById(R.id.ivFansFollowSelected);
    L33:
        final YYImageView r19 = r2;
        Intrinsics.f(r19, "null cannot be cast to non-null type com.yy.base.memoryrecycle.views.YYImageView");
        View r20 = this.a;
        Intrinsics.e(r20);
        setContentView(r20);
        Window r21 = getWindow();
        Intrinsics.e(r21);
        WindowManager.LayoutParams r22 = r21.getAttributes();
        r22.gravity = 80;
        r22.width = q1.r(r17).getDefaultDisplay().getWidth();
        Window r23 = getWindow();
        Intrinsics.e(r23);
        r23.setAttributes(r22);
        Window r24 = getWindow();
        Intrinsics.e(r24);
        r24.setBackgroundDrawableResource(android.R.color.transparent);
        if (r18 != ChannelEnterMode.CEM_MEMBER.getValue()) goto L37;
        I(r11, new View[]{r13, r15, r19});
    L48:
        final YYImageView r25 = r11;
        final YYImageView r26 = r13;
        final YYImageView r27 = r15;
        r7.setOnClickListener(new com.yy.hiyo.channel.creator.widget.a(this, r25, r26, r27, r19));
        final YYImageView r28 = r13;
        final YYImageView r29 = r11;
        r8.setOnClickListener(new b(this, r28, r29, r27, r19));
        final YYImageView r30 = r15;
        final YYImageView r31 = r13;
        r9.setOnClickListener(new c(this, r30, r29, r31, r19));
        final YYImageView r32 = r15;
        final YYImageView r33 = r11;
        final YYImageView r34 = r13;
        r10.setOnClickListener(new d(this, r19, r32, r33, r34));
        return;
    L37:
        if (r18 != ChannelEnterMode.CEM_FREE.getValue()) goto L40;
        I(r13, new View[]{r11, r15, r19});
        goto L48
    L40:
        if (r18 != ChannelEnterMode.CEM_PASSWORD.getValue()) goto L43;
        I(r15, new View[]{r11, r13, r19});
        goto L48
    L43:
        if (r18 != ChannelEnterMode.CHANNEL_ENTER_MODE_NONE.getValue()) goto L46;
        H(new View[]{r15, r11, r13, r19});
        goto L48
    L46:
        if (r18 != ChannelEnterMode.CEM_MEMBER_FANS.getValue()) goto L48;
        I(r19, new View[]{r15, r11, r13});
        goto L48
    L29:
        r15 = null;
        goto L30
    L25:
        r13 = null;
        goto L26
    L21:
        r11 = null;
        goto L22
    L17:
        r10 = null;
        goto L18
    L13:
        r9 = null;
        goto L14
    L9:
        r8 = null;
        goto L10
    L5:
        r7 = null;
        goto L6
    }

    public final void F(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.b = r2;
    }
}
