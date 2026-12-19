package com.yy.hiyo.channel.component.channelswipe;

import android.os.SystemClock;
import com.yy.appbase.unifyconfig.config.k2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class PartySwipeBean {

    @NotNull
    private final From a;

    @NotNull
    private final String b;

    @NotNull
    private final List<com.yy.appbase.recommend.bean.c> c;
    private final long d;
    private long e;

    public static final enum From extends Enum<From> {
        private static final /* synthetic */ From[] $VALUES = null;
        public static final From CHAT_TAB = null;
        public static final From COMMON = null;
        public static final From DATE_TAB = null;
        public static final From FAMILY_TAB = null;
        public static final From FOLLOW = null;
        public static final From GAME_TAB = null;
        public static final From KTV_TAB = null;
        public static final From QUICK_JOIN = null;

        private static final /* synthetic */ From[] $values() {
            return new From[]{COMMON, FOLLOW, CHAT_TAB, KTV_TAB, DATE_TAB, FAMILY_TAB, GAME_TAB, QUICK_JOIN};
        }

        static {
            COMMON = new From("COMMON", 0);
            FOLLOW = new From("FOLLOW", 1);
            CHAT_TAB = new From("CHAT_TAB", 2);
            KTV_TAB = new From("KTV_TAB", 3);
            DATE_TAB = new From("DATE_TAB", 4);
            FAMILY_TAB = new From("FAMILY_TAB", 5);
            GAME_TAB = new From("GAME_TAB", 6);
            QUICK_JOIN = new From("QUICK_JOIN", 7);
            $VALUES = $values();
        }

        private From(String r1, int r2) {
            super(r1, r2);
        }

        public static From valueOf(String r1) {
            return (From) Enum.valueOf(From.class, r1);
        }

        public static From[] values() {
            return (From[]) $VALUES.clone();
        }
    }

    public PartySwipeBean(@NotNull From r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "joinFrom");
        Intrinsics.checkNotNullParameter(r3, "gid");
        this.a = r2;
        this.b = r3;
        this.c = new ArrayList();
        this.d = k2.b.b();
    }

    @NotNull
    public final List<com.yy.appbase.recommend.bean.c> a() {
        return this.c;
    }

    @NotNull
    public final String b() {
        return this.b;
    }

    @NotNull
    public final From c() {
        return this.a;
    }

    public final boolean d() {
        if ((SystemClock.elapsedRealtime() - this.e) >= this.d) goto L5;
        return true;
    L5:
        return false;
    }

    public final void e(@NotNull List<com.yy.appbase.recommend.bean.c> r3) {
        Intrinsics.checkNotNullParameter(r3, "list");
        this.c.clear();
        this.c.addAll(r3);
        this.e = SystemClock.elapsedRealtime();
    }
}
