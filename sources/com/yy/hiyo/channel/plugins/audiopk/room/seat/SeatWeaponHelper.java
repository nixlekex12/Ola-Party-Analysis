package com.yy.hiyo.channel.plugins.audiopk.room.seat;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.hiyo.channel.base.bean.InnerPkConfigData;
import com.yy.hiyo.channel.base.bean.VoiceRoomPKConfigData;
import com.yy.hiyo.channel.base.bean.f2;
import com.yy.hiyo.channel.base.bean.m0;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.roompk.TeamTheme;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class SeatWeaponHelper {

    @NotNull
    public static final SeatWeaponHelper a = null;

    @NotNull
    private static final kotlin.j b = null;

    @NotNull
    private static final kotlin.j c = null;

    @NotNull
    private static final kotlin.j d = null;

    @NotNull
    private static final kotlin.j e = null;

    @NotNull
    private static final com.yy.hiyo.dyres.inner.d f = null;

    @NotNull
    private static final com.yy.hiyo.dyres.inner.d g = null;

    static {
        a = new SeatWeaponHelper();
        b = kotlin.k.b(SeatWeaponHelper$defaultRedNormal$2.INSTANCE);
        c = kotlin.k.b(SeatWeaponHelper$defaultRedSwing$2.INSTANCE);
        d = kotlin.k.b(SeatWeaponHelper$defaultBlueNormal$2.INSTANCE);
        e = kotlin.k.b(SeatWeaponHelper$defaultBlueSwing$2.INSTANCE);
        com.yy.hiyo.dyres.inner.d r0 = com.yy.hiyo.channel.plugins.audiopk.b.T;
        Intrinsics.checkNotNullExpressionValue(r0, "pk_sword_blue_upgrade");
        f = r0;
        com.yy.hiyo.dyres.inner.d r1 = com.yy.hiyo.channel.plugins.audiopk.b.g0;
        Intrinsics.checkNotNullExpressionValue(r1, "pk_sword_red_upgrade");
        g = r1;
    }

    private SeatWeaponHelper() {
    }

    private final com.yy.hiyo.dyres.inner.d[] a() {
        return (com.yy.hiyo.dyres.inner.d[]) d.getValue();
    }

    private final com.yy.hiyo.dyres.inner.d[] b() {
        return (com.yy.hiyo.dyres.inner.d[]) e.getValue();
    }

    private final com.yy.hiyo.dyres.inner.d[] c() {
        return (com.yy.hiyo.dyres.inner.d[]) b.getValue();
    }

    private final com.yy.hiyo.dyres.inner.d[] d() {
        return (com.yy.hiyo.dyres.inner.d[]) c.getValue();
    }

    @Nullable
    public final String e(int r4) {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.INNER_PK_CONFIG);
        if ((r0 instanceof m0) == false) goto L5;
        m0 r1 = (m0) r0;
    L6:
        if (r1 == null) goto L8;
        InnerPkConfigData r2 = r1.a();
    L9:
        if (r2 == null) goto L13;
        Map<Integer, String> r3 = r2.getWeaponsUpgrade();
        if (r3 == null) goto L13;
        String r5 = r3.get(Integer.valueOf(r4));
    L15:
        if (r4 != TeamTheme.TEAM_THEME_ICE.getValue()) goto L20;
        if (r5 != null) goto L24;
        com.yy.hiyo.dyres.inner.d r6 = f;
    L25:
        return r6.f();
    L24:
        return r5;
    L20:
        if (r4 != TeamTheme.TEAM_THEME_FIRE.getValue()) goto L26;
        if (r5 != null) goto L24;
        r6 = g;
        goto L25
    L26:
        return null;
    L13:
        r5 = null;
        goto L15
    L8:
        r2 = null;
        goto L9
    L5:
        r1 = null;
        goto L6
    }

    @Nullable
    public final String f(int r5, int r6, boolean r7) {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.INNER_PK_CONFIG);
        if ((r0 instanceof m0) == false) goto L5;
        m0 r1 = (m0) r0;
    L6:
        if (r1 == null) goto L8;
        InnerPkConfigData r2 = r1.a();
    L9:
        if (r7 == false) goto L14;
        if (r2 == null) goto L18;
        Map<Integer, String[]> r3 = r2.getWeaponsV2();
        if (r3 == null) goto L18;
    L17:
        String[] r4 = r3.get(Integer.valueOf(r5));
    L19:
        if (r7 == false) goto L21;
        com.yy.hiyo.dyres.inner.d[] r8 = a();
    L22:
        if (r7 == false) goto L24;
        com.yy.hiyo.dyres.inner.d[] r9 = c();
    L26:
        if (r5 != TeamTheme.TEAM_THEME_ICE.getValue()) goto L36;
        if (r4 == null) goto L32;
        String r10 = (String) kotlin.collections.j.L(r4, r6 - 1);
        if (r10 == null) goto L32;
    L43:
        return r10;
    L32:
        com.yy.hiyo.dyres.inner.d r11 = (com.yy.hiyo.dyres.inner.d) kotlin.collections.j.L(r8, r6 - 1);
        if (r11 != null) goto L45;
        return null;
    L45:
        return r11.f();
    L36:
        if (r5 != TeamTheme.TEAM_THEME_FIRE.getValue()) goto L46;
        if (r4 == null) goto L40;
        r10 = (String) kotlin.collections.j.L(r4, r6 - 1);
        if (r10 != null) goto L43;
    L40:
        r11 = (com.yy.hiyo.dyres.inner.d) kotlin.collections.j.L(r9, r6 - 1);
        if (r11 != null) goto L45;
        return null;
    L46:
        return null;
    L24:
        r9 = d();
        goto L26
    L21:
        r8 = b();
    L18:
        r4 = null;
        goto L19
    L14:
        if (r2 == null) goto L18;
        r3 = r2.getWeaponsSwingV2();
        if (r3 == null) goto L18;
    L8:
        r2 = null;
        goto L9
    L5:
        r1 = null;
        goto L6
    }

    @Nullable
    public final String g(int r4) {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.VOICE_ROOM_PK_CONFIG);
        if ((r0 instanceof f2) == false) goto L5;
        f2 r1 = (f2) r0;
    L6:
        if (r1 == null) goto L8;
        VoiceRoomPKConfigData r2 = r1.a();
    L9:
        if (r2 == null) goto L13;
        Map<Integer, String> r3 = r2.getWeaponsUpgrade();
        if (r3 == null) goto L13;
        String r5 = r3.get(Integer.valueOf(r4));
    L15:
        if (r4 != TeamTheme.TEAM_THEME_ICE.getValue()) goto L20;
        if (r5 != null) goto L24;
        com.yy.hiyo.dyres.inner.d r6 = f;
    L25:
        return r6.f();
    L24:
        return r5;
    L20:
        if (r4 != TeamTheme.TEAM_THEME_FIRE.getValue()) goto L26;
        if (r5 != null) goto L24;
        r6 = g;
        goto L25
    L26:
        return null;
    L13:
        r5 = null;
        goto L15
    L8:
        r2 = null;
        goto L9
    L5:
        r1 = null;
        goto L6
    }

    @Nullable
    public final String h(int r5, int r6, boolean r7) {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.VOICE_ROOM_PK_CONFIG);
        if ((r0 instanceof f2) == false) goto L5;
        f2 r1 = (f2) r0;
    L6:
        if (r1 == null) goto L8;
        VoiceRoomPKConfigData r2 = r1.a();
    L9:
        if (r7 == false) goto L14;
        if (r2 == null) goto L18;
        Map<Integer, String[]> r3 = r2.getWeaponsV2();
        if (r3 == null) goto L18;
    L17:
        String[] r4 = r3.get(Integer.valueOf(r5));
    L19:
        if (r7 == false) goto L21;
        com.yy.hiyo.dyres.inner.d[] r8 = a();
    L22:
        if (r7 == false) goto L24;
        com.yy.hiyo.dyres.inner.d[] r9 = c();
    L26:
        if (r5 != TeamTheme.TEAM_THEME_ICE.getValue()) goto L36;
        if (r4 == null) goto L32;
        String r10 = (String) kotlin.collections.j.L(r4, r6 - 1);
        if (r10 == null) goto L32;
    L43:
        return r10;
    L32:
        com.yy.hiyo.dyres.inner.d r11 = (com.yy.hiyo.dyres.inner.d) kotlin.collections.j.L(r8, r6 - 1);
        if (r11 != null) goto L45;
        return null;
    L45:
        return r11.f();
    L36:
        if (r5 != TeamTheme.TEAM_THEME_FIRE.getValue()) goto L46;
        if (r4 == null) goto L40;
        r10 = (String) kotlin.collections.j.L(r4, r6 - 1);
        if (r10 != null) goto L43;
    L40:
        r11 = (com.yy.hiyo.dyres.inner.d) kotlin.collections.j.L(r9, r6 - 1);
        if (r11 != null) goto L45;
        return null;
    L46:
        return null;
    L24:
        r9 = d();
        goto L26
    L21:
        r8 = b();
    L18:
        r4 = null;
        goto L19
    L14:
        if (r2 == null) goto L18;
        r3 = r2.getWeaponsSwingV2();
        if (r3 == null) goto L18;
    L8:
        r2 = null;
        goto L9
    L5:
        r1 = null;
        goto L6
    }
}
