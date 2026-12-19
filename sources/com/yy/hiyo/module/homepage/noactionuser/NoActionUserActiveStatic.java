package com.yy.hiyo.module.homepage.noactionuser;

import com.yy.base.utils.r;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.act.api.returnusers.ActionInfo;
import net.ihago.act.api.returnusers.ActionType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class NoActionUserActiveStatic {

    @NotNull
    public static final NoActionUserActiveStatic a = null;

    public static final enum WindowType extends Enum<WindowType> {
        private static final /* synthetic */ WindowType[] $VALUES = null;
        public static final WindowType GAME = null;
        public static final WindowType SOCIAL = null;
        public static final WindowType UNKONWN = null;
        public static final WindowType VOICE_ROOM = null;

        @NotNull
        private final String value;

        private static final /* synthetic */ WindowType[] $values() {
            return new WindowType[]{GAME, VOICE_ROOM, SOCIAL, UNKONWN};
        }

        static {
            GAME = new WindowType("GAME", 0, "1");
            VOICE_ROOM = new WindowType("VOICE_ROOM", 1, "2");
            SOCIAL = new WindowType("SOCIAL", 2, "3");
            UNKONWN = new WindowType("UNKONWN", 3, "0");
            $VALUES = $values();
        }

        private WindowType(String r1, int r2, String r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static WindowType valueOf(String r1) {
            return (WindowType) Enum.valueOf(WindowType.class, r1);
        }

        public static WindowType[] values() {
            return (WindowType[]) $VALUES.clone();
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    static {
        a = new NoActionUserActiveStatic();
    }

    private NoActionUserActiveStatic() {
    }

    public final void a(boolean r6, @NotNull String r7, @NotNull String r8, @NotNull String r9, @NotNull String r10, @NotNull WindowType r11, boolean r12) {
        Intrinsics.checkNotNullParameter(r7, "gid");
        Intrinsics.checkNotNullParameter(r8, "anchorId");
        Intrinsics.checkNotNullParameter(r9, "roomId");
        Intrinsics.checkNotNullParameter(r10, "friendUid");
        Intrinsics.checkNotNullParameter(r11, "windowType");
        com.yy.yylite.commonbase.hiido.a r1 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "get_server_no_action_info");
        String r2 = "1";
        if (r6 == false) goto L5;
        String r13 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r14 = r1.p("is_suit_no_action", r13).p("gid", r7).p("anchor_uid", r8).p("room_id", r9).p("friend_uid", r10).p("no_action_windows_type", r11.getValue());
        if (r12 == true) goto L10;
        r2 = "0";
    L10:
        com.yy.yylite.commonbase.hiido.i.O(r14.p("is_on_homepage", r2));
        return;
    L5:
        r13 = "0";
        goto L6
    }

    public final void b(@NotNull String r5, @NotNull String r6, @NotNull String r7, @NotNull String r8, @NotNull WindowType r9) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        Intrinsics.checkNotNullParameter(r6, "anchorId");
        Intrinsics.checkNotNullParameter(r7, "roomId");
        Intrinsics.checkNotNullParameter(r8, "friendUid");
        Intrinsics.checkNotNullParameter(r9, "windowType");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "no_action_windows_click").p("gid", r5).p("anchor_uid", r6).p("room_id", r7).p("friend_uid", r8).p("no_action_windows_type", r9.getValue()));
    }

    public final void c(@NotNull String r5, @NotNull String r6, @NotNull String r7, @NotNull String r8, @NotNull WindowType r9) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        Intrinsics.checkNotNullParameter(r6, "anchorId");
        Intrinsics.checkNotNullParameter(r7, "roomId");
        Intrinsics.checkNotNullParameter(r8, "friendUid");
        Intrinsics.checkNotNullParameter(r9, "windowType");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "no_action_windows_close").p("gid", r5).p("anchor_uid", r6).p("room_id", r7).p("friend_uid", r8).p("no_action_windows_type", r9.getValue()));
    }

    public final void d(@NotNull String r5, @NotNull String r6, @NotNull String r7, @NotNull String r8, @NotNull WindowType r9) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        Intrinsics.checkNotNullParameter(r6, "anchorUId");
        Intrinsics.checkNotNullParameter(r7, "roomId");
        Intrinsics.checkNotNullParameter(r8, "friendUid");
        Intrinsics.checkNotNullParameter(r9, "windowType");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "no_action_windows_show").p("gid", r5).p("anchor_uid", r6).p("room_id", r7).p("friend_uid", r8).p("no_action_windows_type", r9.getValue()));
    }

    public final void e(boolean r4) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "req_server_no_action_info");
        if (r4 == false) goto L5;
        String r5 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r0.p("is_on_homepage", r5));
        return;
    L5:
        r5 = "0";
        goto L6
    }

    public final void f(boolean r4) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "req_server_return_user_info");
        if (r4 == false) goto L5;
        String r5 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r0.p("is_on_homepage", r5));
        return;
    L5:
        r5 = "0";
        goto L6
    }

    public final void g(@NotNull String r6, @Nullable ActionInfo r7, @Nullable Integer r8, @Nullable String r9) {
        Intrinsics.checkNotNullParameter(r6, "functionId");
        if (r7 == null) goto L52;
        int r0 = ActionType.kActionTypeNone.getValue();
        if (r8 != null) goto L8;
    L10:
        com.yy.yylite.commonbase.hiido.a r1 = com.yy.yylite.commonbase.hiido.a.o().d("20023771");
        r1.p("function_id", r6);
        r1.p("return_days", String.valueOf(r7.return_day));
        if (r9 == null) goto L13;
        r1.p("gid", r9);
    L13:
        Long r10 = r7.room_invite_uid;
        Intrinsics.checkNotNullExpressionValue(r10, "mActionInfo.room_invite_uid");
        if (r10.longValue() <= 0) goto L17;
        r1.p("anchor_uid", String.valueOf(r7.room_invite_uid));
    L17:
        if (r.e(r7.room_id) == true) goto L19;
        r1.p("room_id", r7.room_id);
    L19:
        r1.p("coins_num", String.valueOf(r7.coins));
        r1.p("diamonds_num", String.valueOf(r7.diamonds));
        int r11 = ActionType.kActionTypeMall.getValue();
        if (r8 != null) goto L23;
    L25:
        int r12 = ActionType.kActionTypeGameCoin.getValue();
        if (r8 != null) goto L29;
    L30:
        int r13 = ActionType.kActionTypeGame.getValue();
        if (r8 == null) goto L37;
        if (r8.intValue() != r13) goto L37;
    L46:
        Integer r14 = r7.coins;
        Intrinsics.checkNotNullExpressionValue(r14, "mActionInfo.coins");
        if (r14.intValue() <= 0) goto L49;
        int r15 = 3;
    L50:
        r1.p("return_windows_type", String.valueOf(r15));
        com.yy.yylite.commonbase.hiido.i.O(r1);
        return;
    L49:
        r15 = 4;
    L37:
        if (r.e(r7.room_id) == false) goto L42;
        Integer r16 = r7.diamonds;
        Intrinsics.checkNotNullExpressionValue(r16, "mActionInfo.diamonds");
        if (r16.intValue() <= 0) goto L41;
        r15 = 8;
        goto L50
    L41:
        r15 = 9;
        goto L50
    L42:
        Integer r17 = r7.diamonds;
        Intrinsics.checkNotNullExpressionValue(r17, "mActionInfo.diamonds");
        if (r17.intValue() <= 0) goto L45;
        r15 = 6;
        goto L50
    L45:
        r15 = 7;
        goto L50
    L29:
        if (r8.intValue() == r12) goto L46;
    L23:
        if (r8.intValue() != r11) goto L25;
        r15 = 1;
        goto L50
    L8:
        if (r8.intValue() != r0) goto L10;
        return;
    }
}
