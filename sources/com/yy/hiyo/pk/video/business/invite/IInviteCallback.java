package com.yy.hiyo.pk.video.business.invite;

import com.yy.hiyo.pk.video.business.VideoPkMvpContext;
import com.yy.hiyo.pk.video.data.entity.PkUserData;
import com.yy.hiyo.pk.video.data.entity.i;
import com.yy.hiyo.pk.video.data.entity.j;
import com.yy.hiyo.pk.video.data.entity.n;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.pksys.Explain;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface IInviteCallback {

    @Retention(RetentionPolicy.RUNTIME)
    @kotlin.annotation.Retention
    public @interface InvitePanelType {
    }

    public static final class a {
        @NotNull
        public static String a(@NotNull IInviteCallback r0) {
            return com.yy.appbase.extensions.a.a();
        }

        public static void b(@NotNull IInviteCallback r0, @NotNull PkUserData r1, @NotNull String r2, long r3) {
            Intrinsics.checkNotNullParameter(r1, "user");
            Intrinsics.checkNotNullParameter(r2, "text");
        }

        public static boolean c(@NotNull IInviteCallback r0) {
            return false;
        }

        public static void d(@NotNull IInviteCallback r0, @NotNull String r1, @NotNull String r2) {
            Intrinsics.checkNotNullParameter(r1, "punishText");
            Intrinsics.checkNotNullParameter(r2, "activityId");
        }

        public static void e(@NotNull IInviteCallback r0, @InvitePanelType int r1) {
        }

        public static void f(@NotNull IInviteCallback r0, long r1) {
        }

        public static void g(@NotNull IInviteCallback r0, boolean r1) {
        }
    }

    @NotNull
    String getRoomId();

    void invite(@NotNull PkUserData r1, @NotNull String r2, long r3);

    boolean isCarousel();

    void jumpToVideoPkRankListPage();

    void matchReq(@NotNull String r1, @NotNull String r2);

    @NotNull
    VideoPkMvpContext mvpContext();

    void reqPkExplain(@NotNull Function1<? super List<Explain>, Unit> r1);

    void reqPkHistoryRecord(@NotNull Function2<? super i, ? super List<j>, Unit> r1);

    void reqPkStageRewards(@NotNull Function1<? super List<n>, Unit> r1);

    void showInvitePanel(@InvitePanelType int r1);

    void showUserCard(long r1);

    void switchMatchInviteReq(boolean r1);
}
