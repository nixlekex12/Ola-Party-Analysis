package com.yy.hiyo.channel.component.topbar;

import android.graphics.Point;
import android.view.View;
import androidx.annotation.DrawableRes;
import androidx.lifecycle.t;
import biz.UserInfo;
import com.yy.weight.YYPlaceHolderView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.family.FamilyLvConf;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public interface g extends com.yy.hiyo.mvp.base.g<e> {

    public static final class a {
        public static void A(@NotNull g r0, @NotNull String r1) {
            Intrinsics.checkNotNullParameter(r1, "bannerIds");
        }

        public static void B(@NotNull g r0, @NotNull String r1, int r2) {
            Intrinsics.checkNotNullParameter(r1, "svgaUrl");
        }

        public static void C(@NotNull g r0) {
        }

        public static void D(@NotNull g r0, boolean r1) {
        }

        public static void E(@NotNull g r0, boolean r1) {
        }

        public static void F(@NotNull g r0, long r1) {
        }

        public static void G(@NotNull g r0, boolean r1) {
        }

        public static void H(@NotNull g r0, boolean r1) {
        }

        @Nullable
        public static YYPlaceHolderView a(@NotNull g r0) {
            return null;
        }

        @Nullable
        public static View b(@NotNull g r0) {
            return null;
        }

        @Nullable
        public static YYPlaceHolderView c(@NotNull g r0) {
            return null;
        }

        @Nullable
        public static View d(@NotNull g r0) {
            return null;
        }

        @Nullable
        public static YYPlaceHolderView e(@NotNull g r0) {
            return null;
        }

        @Nullable
        public static View f(@NotNull g r0) {
            return null;
        }

        public static void g(@NotNull g r0) {
        }

        public static void h(@NotNull g r0) {
        }

        public static void i(@NotNull g r0) {
        }

        public static void j(@NotNull g r0) {
        }

        public static void k(@NotNull g r0, @DrawableRes int r1) {
        }

        public static void l(@NotNull g r0, long r1) {
        }

        public static void m(@NotNull g r0, boolean r1) {
        }

        public static void n(@NotNull g r0, @Nullable String r1) {
        }

        public static void o(@NotNull g r0, boolean r1) {
        }

        public static void p(@NotNull g r0, long r1) {
        }

        public static void q(@NotNull g r0, boolean r1) {
        }

        public static void r(@NotNull g r0) {
        }

        public static void s(@NotNull g r0, boolean r1, @Nullable String r2) {
        }

        public static void t(@NotNull g r0, @Nullable String r1, int r2, long r3) {
        }

        public static void u(@NotNull g r0, boolean r1) {
        }

        public static void v(@NotNull g r0, boolean r1) {
        }

        public static void w(@NotNull g r0, long r1) {
        }

        public static void x(@NotNull g r0, boolean r1) {
        }

        public static void y(@NotNull g r0, int r1) {
        }

        public static void z(@NotNull g r0, boolean r1) {
        }
    }

    void A1();

    void A6();

    void D4(long r1);

    void E2(@Nullable String r1, int r2, long r3);

    void I5();

    void J4(boolean r1);

    void N1(@DrawableRes int r1);

    void Oa(boolean r1);

    void Qb(@DrawableRes int r1);

    void T7();

    void V4(boolean r1, @Nullable String r2);

    void Y9(boolean r1);

    void b2();

    @Nullable
    YYPlaceHolderView getFamilyOfficialHolder();

    @Nullable
    View getJoinView();

    @Nullable
    YYPlaceHolderView getNoticeHolder();

    @Nullable
    View getNoticeView();

    @Nullable
    YYPlaceHolderView getPartyHolder();

    @NotNull
    Point getRoomNumberPoint();

    @Nullable
    View getTopContentView();

    void hideBackBtn();

    void j1(boolean r1);

    void jb(@NotNull String r1, int r2);

    void k9(boolean r1);

    void n9(boolean r1);

    void r4();

    void setAudienceOnlineText(long r1);

    void setAudienceOnlineVisibly(boolean r1);

    void setBg(@Nullable String r1);

    void setChangeRoomVisibly(boolean r1);

    void setChannelMemberNum(long r1);

    void setContentLayoutStatus(boolean r1);

    void setJoinView(int r1);

    void setLockView(int r1);

    void setOnViewClickListener(@Nullable com.yy.hiyo.channel.component.topbar.a r1);

    void setOnlinePeople(long r1);

    void setOnlinePeopleDisplay(@Nullable List<UserInfo> r1);

    void setPrivateView(int r1);

    void setRoomName(@Nullable String r1);

    void setSettingHighlight(boolean r1);

    void setSettingPageRedPoint(boolean r1);

    void setShowLBSPoint(boolean r1);

    void setShowNewBgPoint(boolean r1);

    void setSingleOnlineText(long r1);

    void setSingleOnlineVisibly(boolean r1);

    void setViewVisible(boolean r1);

    void wb(@NotNull String r1);

    void y7(@NotNull t<FamilyLvConf> r1);

    void y9();
}
