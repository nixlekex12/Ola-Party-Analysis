package com.yy.hiyo.channel.plugins.chat.theme.services;

import android.text.TextUtils;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.hiyo.proto.callback.e;
import com.yy.hiyo.proto.callback.f;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.themeroom.ThemeNotify;
import net.ihago.channel.srv.themeroom.ThemeOpenTask;
import net.ihago.channel.srv.themeroom.UpgradeData;
import net.ihago.channel.srv.themeroom.Uri;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class a implements f<ThemeNotify> {

    @NotNull
    private final d a;

    public a(@NotNull d r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.a = r2;
    }

    private final boolean a(ThemeNotify r5) {
        String r0 = com.yy.appbase.extensions.a.a();
        if (CommonExtensionsKt.k(r0) == true) goto L5;
    L10:
        return true;
    L5:
        if (CommonExtensionsKt.k(r5.header.roomid) == false) goto L10;
        if (p1.k(r0, r5.header.roomid) == true) goto L10;
        m.d("ChatThemeRoomNotify", "onNotify %s", new Object[]{"主题房广播非当前房间 cur: " + r0 + ", notify: " + r5.header.roomid + ", uris: " + r5.uris});
        return false;
    }

    private final void c(int r5, ThemeNotify r6) {
        m.l("ChatThemeRoomNotify", "parseNotify uri=" + r5, new Object[0]);
        if (TextUtils.isEmpty(r6.cid) == false) goto L7;
        m.d("ChatThemeRoomNotify", "parseNotify cid is empty!", new Object[0]);
        return;
    L7:
        if (r5 != Uri.URI_OPEN_THEME.getValue()) goto L10;
        d r7 = this.a;
        String r0 = r6.cid;
        Intrinsics.checkNotNullExpressionValue(r0, "notify.cid");
        UpgradeData r8 = r6.enable_theme.upgrade_data;
        Intrinsics.checkNotNullExpressionValue(r8, "notify.enable_theme.upgrade_data");
        r7.i(r0, r8);
        return;
    L10:
        if (r5 != Uri.URI_UPGRADE_PROGRESS.getValue()) goto L13;
        d r9 = this.a;
        String r1 = r6.cid;
        Intrinsics.checkNotNullExpressionValue(r1, "notify.cid");
        UpgradeData r10 = r6.upgrade_progress.upgrade_data;
        Intrinsics.checkNotNullExpressionValue(r10, "notify.upgrade_progress.upgrade_data");
        r9.d(r1, r10);
        return;
    L13:
        if (r5 != Uri.URI_UPGRADE_SUCCESS.getValue()) goto L16;
        d r11 = this.a;
        String r2 = r6.cid;
        Intrinsics.checkNotNullExpressionValue(r2, "notify.cid");
        UpgradeData r3 = r6.upgrade_success.upgrade_data;
        Intrinsics.checkNotNullExpressionValue(r3, "notify.upgrade_success.upgrade_data");
        Long r12 = r6.upgrade_success.adder_time;
        Intrinsics.checkNotNullExpressionValue(r12, "notify.upgrade_success.adder_time");
        r11.g(r2, r3, r12.longValue());
        return;
    L16:
        if (r5 != Uri.URI_CLOSE_THEME.getValue()) goto L19;
        d r13 = this.a;
        String r14 = r6.cid;
        Intrinsics.checkNotNullExpressionValue(r14, "notify.cid");
        r13.h(r14);
        return;
    L19:
        if (r5 != Uri.URI_NEARLY_CLOSED.getValue()) goto L22;
        d r15 = this.a;
        String r4 = r6.cid;
        Intrinsics.checkNotNullExpressionValue(r4, "notify.cid");
        UpgradeData r16 = r6.nearly_closed.upgrade_data;
        Intrinsics.checkNotNullExpressionValue(r16, "notify.nearly_closed.upgrade_data");
        r15.j(r4, r16);
        return;
    L22:
        if (r5 != Uri.URI_CHANGE_OWNER.getValue()) goto L25;
        d r17 = this.a;
        String r18 = r6.cid;
        Intrinsics.checkNotNullExpressionValue(r18, "notify.cid");
        r17.e(r18);
        return;
    L25:
        if (r5 != Uri.URI_ACTIVE_CO_TASK.getValue()) goto L28;
        d r19 = this.a;
        String r20 = r6.cid;
        Intrinsics.checkNotNullExpressionValue(r20, "notify.cid");
        ThemeOpenTask r21 = r6.active_co_theme_task.theme_open_task;
        Intrinsics.checkNotNullExpressionValue(r21, "notify.active_co_theme_task.theme_open_task");
        r19.b(r20, r21);
        return;
    L28:
        if (r5 != Uri.URI_UPGRADE_CO_TASK.getValue()) goto L31;
        d r22 = this.a;
        String r23 = r6.cid;
        Intrinsics.checkNotNullExpressionValue(r23, "notify.cid");
        ThemeOpenTask r24 = r6.up_grade_co_theme_task.theme_open_task;
        Intrinsics.checkNotNullExpressionValue(r24, "notify.up_grade_co_theme_task.theme_open_task");
        r22.a(r23, r24);
        return;
    L31:
        if (r5 != Uri.URI_CO_TASK_FAILED.getValue()) goto L34;
        d r25 = this.a;
        String r26 = r6.cid;
        Intrinsics.checkNotNullExpressionValue(r26, "notify.cid");
        Integer r27 = r6.active_co_theme_task_failed.theme_id;
        Intrinsics.checkNotNullExpressionValue(r27, "notify.active_co_theme_task_failed.theme_id");
        int r28 = r27.intValue();
        Integer r29 = r6.active_co_theme_task_failed.theme_task_id;
        Intrinsics.checkNotNullExpressionValue(r29, "notify.active_co_theme_task_failed.theme_task_id");
        r25.c(r26, r28, r29.intValue());
        return;
    L34:
        if (r5 != Uri.URI_APPLY_OPEN_NEW_THEME.getValue()) goto L46;
        d r30 = this.a;
        String r31 = r6.cid;
        Intrinsics.checkNotNullExpressionValue(r31, "notify.cid");
        Integer r32 = r6.apply_open_new_theme.theme_id;
        Intrinsics.checkNotNullExpressionValue(r32, "notify.apply_open_new_theme.theme_id");
        int r33 = r32.intValue();
        Integer r34 = r6.apply_open_new_theme.theme_type;
        Intrinsics.checkNotNullExpressionValue(r34, "notify.apply_open_new_theme.theme_type");
        r30.f(r31, r33, r34.intValue());
        return;
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ long Yz() {
        return com.yy.hiyo.proto.notify.a.c(this);
    }

    public void b(@NotNull ThemeNotify r4) {
        Intrinsics.checkNotNullParameter(r4, "notify");
        if (a(r4) == true) goto L5;
        return;
    L5:
        List<Integer> r0 = r4.uris;
        Intrinsics.checkNotNullExpressionValue(r0, "notify.uris");
        Iterator<T> r1 = r0.iterator();
    L7:
        if (r1.hasNext() == false) goto L9;
        Integer r2 = (Integer) r1.next();
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        c(r2.intValue(), r4);
        goto L7
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ boolean g0() {
        return e.a(this);
    }

    @Override // com.yy.hiyo.proto.notify.b
    @NotNull
    public String h1() {
        return "net.ihago.channel.srv.themeroom";
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ boolean od() {
        return com.yy.hiyo.proto.notify.a.a(this);
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* bridge */ /* synthetic */ void u(Object r1) {
        b((ThemeNotify) r1);
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ Class zJ() {
        return com.yy.hiyo.proto.notify.a.b(this);
    }
}
