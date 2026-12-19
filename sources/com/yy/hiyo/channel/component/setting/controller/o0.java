package com.yy.hiyo.channel.component.setting.controller;

import android.content.Context;
import android.os.Message;
import com.live.party.R;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.channel.component.setting.page.u3;
import com.yy.hiyo.channel.component.setting.window.SummaryListWindow;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class o0 extends com.yy.framework.core.k implements com.yy.hiyo.channel.component.setting.callback.w {

    @Nullable
    private SummaryListWindow a;

    @NotNull
    private String b;

    @NotNull
    private final List<com.yy.hiyo.channel.component.setting.data.n> c;

    @NotNull
    private final List<com.yy.hiyo.channel.component.setting.data.n> d;

    @NotNull
    private final List<com.yy.hiyo.channel.component.setting.data.n> f;

    @NotNull
    private final List<com.yy.hiyo.channel.component.setting.data.n> g;

    @NotNull
    private final List<com.yy.hiyo.channel.component.setting.data.n> h;

    public o0(@NotNull com.yy.framework.core.m r18) {
        Intrinsics.checkNotNullParameter(r18, "env");
        super(r18);
        this.b = "";
        String r5 = x0.k(R.string.room_notice_permission_tip);
        Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.room_notice_permission_tip)");
        String r8 = x0.k(R.string.bgm_permission_tip);
        Intrinsics.checkNotNullExpressionValue(r8, "getString(R.string.bgm_permission_tip)");
        String r11 = x0.k(R.string.room_password_permission_tip);
        Intrinsics.checkNotNullExpressionValue(r11, "getString(R.string.room_password_permission_tip)");
        String r14 = x0.k(R.string.hint_master_permission_change_speak_mode);
        Intrinsics.checkNotNullExpressionValue(r14, "getString(R.string.hint_…ission_change_speak_mode)");
        String r1 = x0.k(R.string.mic_permission_tip);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.mic_permission_tip)");
        this.c = kotlin.collections.r.r(new com.yy.hiyo.channel.component.setting.data.n[]{new com.yy.hiyo.channel.component.setting.data.n(r5), new com.yy.hiyo.channel.component.setting.data.n(r8), new com.yy.hiyo.channel.component.setting.data.n(r11), new com.yy.hiyo.channel.component.setting.data.n(r14), new com.yy.hiyo.channel.component.setting.data.n(r1)});
        String r4 = x0.k(R.string.room_notice_permission_tip);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.room_notice_permission_tip)");
        String r6 = x0.k(R.string.bgm_permission_tip);
        Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.bgm_permission_tip)");
        String r7 = x0.k(R.string.room_password_permission_tip);
        Intrinsics.checkNotNullExpressionValue(r7, "getString(R.string.room_password_permission_tip)");
        String r9 = x0.k(R.string.hint_master_permission_change_speak_mode);
        Intrinsics.checkNotNullExpressionValue(r9, "getString(R.string.hint_…ission_change_speak_mode)");
        this.d = kotlin.collections.r.r(new com.yy.hiyo.channel.component.setting.data.n[]{new com.yy.hiyo.channel.component.setting.data.n(r4), new com.yy.hiyo.channel.component.setting.data.n(r6), new com.yy.hiyo.channel.component.setting.data.n(r7), new com.yy.hiyo.channel.component.setting.data.n(r9)});
        String r10 = x0.k(R.string.room_name_permission_tip);
        Intrinsics.checkNotNullExpressionValue(r10, "getString(R.string.room_name_permission_tip)");
        String r12 = x0.k(R.string.bgm_permission_tip);
        Intrinsics.checkNotNullExpressionValue(r12, "getString(R.string.bgm_permission_tip)");
        String r13 = x0.k(R.string.hint_master_permission_change_speak_mode);
        Intrinsics.checkNotNullExpressionValue(r13, "getString(R.string.hint_…ission_change_speak_mode)");
        String r15 = x0.k(R.string.public_screen_permission_tip);
        Intrinsics.checkNotNullExpressionValue(r15, "getString(R.string.public_screen_permission_tip)");
        String r16 = x0.k(R.string.up_mic_permission_tip);
        Intrinsics.checkNotNullExpressionValue(r16, "getString(R.string.up_mic_permission_tip)");
        String r17 = x0.k(R.string.up_seat_permission_tip);
        Intrinsics.checkNotNullExpressionValue(r17, "getString(R.string.up_seat_permission_tip)");
        String r19 = x0.k(R.string.kick_out_permission_tip);
        Intrinsics.checkNotNullExpressionValue(r19, "getString(R.string.kick_out_permission_tip)");
        this.f = kotlin.collections.r.r(new com.yy.hiyo.channel.component.setting.data.n[]{new com.yy.hiyo.channel.component.setting.data.n(r10), new com.yy.hiyo.channel.component.setting.data.n(r12), new com.yy.hiyo.channel.component.setting.data.n(r13), new com.yy.hiyo.channel.component.setting.data.n(r15), new com.yy.hiyo.channel.component.setting.data.n(r16), new com.yy.hiyo.channel.component.setting.data.n(r17), new com.yy.hiyo.channel.component.setting.data.n(r19)});
        String r20 = x0.k(R.string.group_notice_permission_tip);
        Intrinsics.checkNotNullExpressionValue(r20, "getString(R.string.group_notice_permission_tip)");
        String r21 = x0.k(R.string.bgm_permission_tip);
        Intrinsics.checkNotNullExpressionValue(r21, "getString(R.string.bgm_permission_tip)");
        String r22 = x0.k(R.string.hint_master_permission_approve_apply);
        Intrinsics.checkNotNullExpressionValue(r22, "getString(R.string.hint_…permission_approve_apply)");
        String r23 = x0.k(R.string.hint_master_permission_delete_role);
        Intrinsics.checkNotNullExpressionValue(r23, "getString(R.string.hint_…r_permission_delete_role)");
        String r24 = x0.k(R.string.hint_master_permission_ban_member);
        Intrinsics.checkNotNullExpressionValue(r24, "getString(R.string.hint_…er_permission_ban_member)");
        this.g = kotlin.collections.r.r(new com.yy.hiyo.channel.component.setting.data.n[]{new com.yy.hiyo.channel.component.setting.data.n(r20), new com.yy.hiyo.channel.component.setting.data.n(r21), new com.yy.hiyo.channel.component.setting.data.n(r22), new com.yy.hiyo.channel.component.setting.data.n(r23), new com.yy.hiyo.channel.component.setting.data.n(r24)});
        String r3 = x0.k(R.string.tips_anchor_permission);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.tips_anchor_permission)");
        this.h = kotlin.collections.r.r(new com.yy.hiyo.channel.component.setting.data.n[]{new com.yy.hiyo.channel.component.setting.data.n(r3)});
    }

    private final List<com.yy.hiyo.channel.component.setting.data.n> tO(int r2) {
        if (r2 == 1) goto L15;
        if (r2 == 2) goto L19;
        if (r2 == 3) goto L18;
        if (r2 == 4) goto L17;
        return this.c;
    L17:
        return this.f;
    L18:
        return this.d;
    L19:
        return this.g;
    L15:
        return this.h;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r5) {
        super.handleMessage(r5);
        if (r5 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L17;
        int r3 = r5.arg1;
        Object r4 = r5.obj;
        Intrinsics.f(r4, "null cannot be cast to non-null type kotlin.String");
        this.b = (String) r4;
        SummaryListWindow r6 = this.a;
        if (r6 == null) goto L12;
        this.mWindowMgr.p(false, r6);
    L12:
        Context r7 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r7, "mContext");
        SummaryListWindow r1 = new SummaryListWindow(r7, this);
        this.a = r1;
        u3 r8 = r1.getPage();
        if (r8 == null) goto L15;
        String r9 = x0.k(R.string.title_member_permission);
        Intrinsics.checkNotNullExpressionValue(r9, "getString(R.string.title_member_permission)");
        r8.setTitle(r9);
        r8.setData(tO(r5.arg2));
    L15:
        this.mWindowMgr.r(this.a, true);
        return;
    L17:
        return;
    L5:
        if (r5.what != com.yy.appbase.a.d.z) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(@Nullable com.yy.framework.core.y r4) {
        super.notify(r4);
        String r0 = null;
        if (r4 == null) goto L5;
        Integer r1 = Integer.valueOf(r4.a);
    L6:
        int r2 = com.yy.appbase.notify.a.I;
        if (r1 != null) goto L10;
        return;
    L10:
        if (r1.intValue() == r2) goto L12;
        return;
    L12:
        if (this.b.length() <= 0) goto L14;
        boolean r3 = true;
    L15:
        if (r3 == false) goto L26;
        Object r5 = r4.b;
        if ((r5 instanceof String) == false) goto L20;
        r0 = (String) r5;
    L20:
        if (Intrinsics.c(r0, this.b) == false) goto L27;
        SummaryListWindow r6 = this.a;
        if (r6 == null) goto L28;
        this.mWindowMgr.p(false, r6);
        return;
    L28:
        return;
    L27:
        return;
    L26:
        return;
    L14:
        r3 = false;
        goto L15
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.w
    public void onBack() {
        this.mWindowMgr.o(true);
        this.a = null;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        super.onWindowDetach(r1);
        this.a = null;
    }
}
