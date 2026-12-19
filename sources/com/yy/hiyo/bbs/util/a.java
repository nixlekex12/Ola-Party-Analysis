package com.yy.hiyo.bbs.util;

import android.content.Context;
import android.content.SharedPreferences;
import com.yy.base.g;
import com.yy.base.utils.g1;
import com.yy.base.utils.m;
import java.util.Calendar;
import java.util.Random;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @NotNull
    public static final a a = null;

    @Nullable
    private static SharedPreferences b;

    static {
        a = new a();
    }

    private a() {
    }

    private final SharedPreferences c() {
        long r0 = com.yy.appbase.account.b.n();
        if (b != null) goto L6;
        g1 r2 = g1.a;
        Context r3 = g.b;
        Intrinsics.checkNotNullExpressionValue(r3, "sApplicationContext");
        b = r2.e(r3, "bbs_sp" + r0, 0);
    L6:
        return b;
    }

    public final void a() {
        SharedPreferences r0 = c();
        Intrinsics.e(r0);
        r0.edit().putInt("share_today_display_count", 0).apply();
    }

    public final void b() {
        SharedPreferences r0 = c();
        Intrinsics.e(r0);
        long r2 = r0.getLong("share_last_latest_display_time", 0);
        int r3 = 0;
        if (m.s(Calendar.getInstance(), r2) == false) goto L5;
        SharedPreferences r1 = c();
        Intrinsics.e(r1);
        r3 = r1.getInt("share_today_display_count", 0);
    L5:
        SharedPreferences r4 = c();
        Intrinsics.e(r4);
        r4.edit().putLong("share_last_latest_display_time", System.currentTimeMillis()).putInt("share_today_display_count", r3 + 1).apply();
    }

    public final int d() {
        SharedPreferences r0 = c();
        Intrinsics.e(r0);
        long r2 = r0.getLong("bbs_last_calc_selfie_tag_posts_time", 0);
        long r4 = System.currentTimeMillis();
        if ((r4 - r2) < 60000) goto L5;
    L7:
        boolean r1 = false;
    L8:
        int r3 = new Random().nextInt(100) + 100;
        if (r1 == false) goto L11;
        SharedPreferences r5 = c();
        Intrinsics.e(r5);
        return r5.getInt("bbs_selfie_tag_posts_count", r3);
    L11:
        SharedPreferences r6 = c();
        Intrinsics.e(r6);
        r6.edit().putLong("bbs_last_calc_selfie_tag_posts_time", r4).putInt("bbs_selfie_tag_posts_count", r3).apply();
        return r3;
    L5:
        if (r4 <= r2) goto L7;
        r1 = true;
        goto L8
    }

    public final int e() {
        SharedPreferences r0 = c();
        Intrinsics.e(r0);
        int r1 = r0.getInt("share_cur_share_count", 0);
        com.yy.base.logger.m.l("BbsSharePreferences", "loadCurShareCount " + r1, new Object[0]);
        return r1;
    }

    public final long f() {
        SharedPreferences r0 = c();
        Intrinsics.e(r0);
        long r1 = r0.getLong("share_latest_chat_user_id", 0);
        com.yy.base.logger.m.l("BbsSharePreferences", "loadLatestChatUserId " + r1, new Object[0]);
        return r1;
    }

    public final int g() {
        SharedPreferences r0 = c();
        Intrinsics.e(r0);
        int r1 = r0.getInt("person_position", 0);
        com.yy.base.logger.m.l("BbsSharePreferences", "loadSharePersonPosition " + r1, new Object[0]);
        return r1;
    }

    public final int h() {
        SharedPreferences r0 = c();
        Intrinsics.e(r0);
        int r1 = r0.getInt("person_type", 0);
        com.yy.base.logger.m.l("BbsSharePreferences", "loadSharePersonType " + r1, new Object[0]);
        return r1;
    }

    public final void i(int r3) {
        SharedPreferences r0 = c();
        Intrinsics.e(r0);
        r0.edit().putInt("share_cur_share_count", r3).apply();
        com.yy.base.logger.m.l("BbsSharePreferences", "setCurShareCount " + r3, new Object[0]);
    }

    public final void j(long r3) {
        SharedPreferences r0 = c();
        Intrinsics.e(r0);
        r0.edit().putLong("share_latest_chat_user_id", r3).apply();
        com.yy.base.logger.m.l("BbsSharePreferences", "setCurShareCount " + r3, new Object[0]);
    }

    public final void k(int r3) {
        SharedPreferences r0 = c();
        Intrinsics.e(r0);
        r0.edit().putInt("person_position", r3).apply();
        com.yy.base.logger.m.l("BbsSharePreferences", "setSharePersonPosition " + r3, new Object[0]);
    }

    public final void l(int r3) {
        SharedPreferences r0 = c();
        Intrinsics.e(r0);
        r0.edit().putInt("person_type", r3).apply();
        com.yy.base.logger.m.l("BbsSharePreferences", "setSharePersonType " + r3, new Object[0]);
    }

    public final int m() {
        SharedPreferences r0 = c();
        Intrinsics.e(r0);
        long r1 = r0.getLong("share_last_latest_display_time", 0);
        if (m.s(Calendar.getInstance(), r1) == false) goto L6;
        SharedPreferences r2 = c();
        Intrinsics.e(r2);
        return r2.getInt("share_today_display_count", 0);
    L6:
        return 0;
    }
}
