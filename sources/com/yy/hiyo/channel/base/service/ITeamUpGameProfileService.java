package com.yy.hiyo.channel.base.service;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface ITeamUpGameProfileService {

    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(ITeamUpGameProfileService r0, Function0 r1, Function0 r2, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 2) == 0) goto L6;
            r2 = ITeamUpGameProfileService$showGameCardFillGuideDialog$1.INSTANCE;
        L6:
            r0.d(r1, r2);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showGameCardFillGuideDialog");
        }

        public static /* synthetic */ void b(ITeamUpGameProfileService r1, String r2, OpenTeamUpSource r3, b r4, c r5, int r6, Object r7) {
            if (r7 != null) goto L15;
            if ((r6 & 2) == 0) goto L7;
            r3 = OpenTeamUpSource.TEAM_UP_NORMAL;
        L7:
            if ((r6 & 4) == 0) goto L10;
            r4 = null;
        L10:
            if ((r6 & 8) == 0) goto L12;
            r5 = null;
        L12:
            r1.b(r2, r3, r4, r5);
            return;
        L15:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showGameCardPanel");
        }
    }

    public static final enum OpenTeamUpSource extends Enum<OpenTeamUpSource> {
        private static final /* synthetic */ OpenTeamUpSource[] $VALUES = null;
        public static final OpenTeamUpSource TEAM_UP_CHANNEL_EDIT_GAME_PROFILE_GUIDE = null;
        public static final OpenTeamUpSource TEAM_UP_IM = null;
        public static final OpenTeamUpSource TEAM_UP_LIST = null;
        public static final OpenTeamUpSource TEAM_UP_MASTER_LIST = null;
        public static final OpenTeamUpSource TEAM_UP_MASTER_LIST_EDIT_PROFILE = null;
        public static final OpenTeamUpSource TEAM_UP_NORMAL = null;

        private static final /* synthetic */ OpenTeamUpSource[] $values() {
            return new OpenTeamUpSource[]{TEAM_UP_NORMAL, TEAM_UP_IM, TEAM_UP_LIST, TEAM_UP_CHANNEL_EDIT_GAME_PROFILE_GUIDE, TEAM_UP_MASTER_LIST_EDIT_PROFILE, TEAM_UP_MASTER_LIST};
        }

        static {
            TEAM_UP_NORMAL = new OpenTeamUpSource("TEAM_UP_NORMAL", 0);
            TEAM_UP_IM = new OpenTeamUpSource("TEAM_UP_IM", 1);
            TEAM_UP_LIST = new OpenTeamUpSource("TEAM_UP_LIST", 2);
            TEAM_UP_CHANNEL_EDIT_GAME_PROFILE_GUIDE = new OpenTeamUpSource("TEAM_UP_CHANNEL_EDIT_GAME_PROFILE_GUIDE", 3);
            TEAM_UP_MASTER_LIST_EDIT_PROFILE = new OpenTeamUpSource("TEAM_UP_MASTER_LIST_EDIT_PROFILE", 4);
            TEAM_UP_MASTER_LIST = new OpenTeamUpSource("TEAM_UP_MASTER_LIST", 5);
            $VALUES = $values();
        }

        private OpenTeamUpSource(String r1, int r2) {
            super(r1, r2);
        }

        public static OpenTeamUpSource valueOf(String r1) {
            return (OpenTeamUpSource) Enum.valueOf(OpenTeamUpSource.class, r1);
        }

        public static OpenTeamUpSource[] values() {
            return (OpenTeamUpSource[]) $VALUES.clone();
        }
    }

    public static class a implements b {
        public a() {
        }

        @Override // com.yy.hiyo.channel.base.service.ITeamUpGameProfileService.b
        public void S1() {
        }

        @Override // com.yy.hiyo.channel.base.service.ITeamUpGameProfileService.b
        public void T1(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "currentGid");
        }

        @Override // com.yy.hiyo.channel.base.service.ITeamUpGameProfileService.b
        public void U1(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "currentGid");
        }

        @Override // com.yy.hiyo.channel.base.service.ITeamUpGameProfileService.b
        public void V1(@Nullable String r1) {
        }

        @Override // com.yy.hiyo.channel.base.service.ITeamUpGameProfileService.b
        public void onHide() {
        }
    }

    public interface b {
        void S1();

        void T1(@NotNull String r1);

        void U1(@NotNull String r1);

        void V1(@Nullable String r1);

        void onHide();
    }

    public interface c {
        void a(@NotNull String r1);

        void onHide();
    }

    public interface d {
        void Fa(@NotNull String r1, @NotNull String r2, @NotNull String r3);

        void Nb(long r1);

        void T6(@NotNull String r1);

        void q7();

        void u3();

        void v3(@NotNull String r1);

        void we(@NotNull String r1);
    }

    public interface e {
        void a(boolean r1, @Nullable String r2, @NotNull String r3);
    }

    void a(@Nullable e r1, boolean r2, @NotNull String r3);

    void b(@Nullable String r1, @NotNull OpenTeamUpSource r2, @Nullable b r3, @Nullable c r4);

    void c(@Nullable String r1, @NotNull String r2, boolean r3, @NotNull OpenTeamUpSource r4, @Nullable c r5);

    void d(@NotNull Function0<Unit> r1, @NotNull Function0<Unit> r2);
}
