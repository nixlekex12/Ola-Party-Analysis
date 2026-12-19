package com.yy.hiyo.newhome.homgdialog.rate.ratescene;

import com.yy.appbase.unifyconfig.config.r2;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.base.utils.l;
import com.yy.base.utils.s1;
import java.util.Calendar;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends RateAbstractScene {

    @NotNull
    public static final a d = null;

    @NotNull
    private final r2 c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new a(null);
    }

    public c(@NotNull r2 r2) {
        Intrinsics.checkNotNullParameter(r2, "configData");
        this.c = r2;
    }

    public boolean d() {
        int r0 = com.yy.appbase.account.b.g();
        int r1 = this.c.G1;
        if (r1 == 0) goto L7;
        int r2 = r0 % r1;
        m.l("ContinuousLoginScene", "continuousLoginDay = " + r0 + ", 连续登陆时间: " + r2, new Object[0]);
        if (r2 == 0) goto L7;
        return false;
    L7:
        String r3 = d1.o("play_game_day");
        String r4 = d1.o("enter_voice_room_day");
        String r5 = s1.g(com.yy.appbase.account.b.i(), "year-mon-day");
        m.l("ContinuousLoginScene", "lastPlayGameDay = " + r3 + ", lastEnterVoiceRoomDay = " + r4 + ", lastLoginDay = " + r5, new Object[0]);
        if (Intrinsics.c(r5, r3) == false) goto L10;
        return true;
    L10:
        if (Intrinsics.c(r5, r4) == true) goto L15;
        return false;
    L15:
        return true;
    }

    public final void e() {
        d1.y("enter_voice_room_day", l.a(Calendar.getInstance().getTime(), "yyyy-MM-dd"));
    }

    public final void f() {
        d1.y("play_game_day", l.a(Calendar.getInstance().getTime(), "yyyy-MM-dd"));
    }
}
