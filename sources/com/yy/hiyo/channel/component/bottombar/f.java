package com.yy.hiyo.channel.component.bottombar;

import android.graphics.Rect;
import android.view.View;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import biz.UserInfo;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.appconfigcenter.BubbleNotify;
import net.ihago.money.api.appconfigcenter.RoomDynamicBannerShake;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface f extends com.yy.hiyo.mvp.base.g<e>, com.yy.hiyo.channel.cbase.context.pagelifecycle.d {

    public static final class a {
        public static void A(@NotNull f r0, int r1, boolean r2) {
        }

        public static void B(@NotNull f r0, boolean r1) {
        }

        public static void C(@NotNull f r0, boolean r1) {
        }

        public static void D(@NotNull f r0, @NotNull String r1) {
            Intrinsics.checkNotNullParameter(r1, "text");
        }

        public static void E(@NotNull f r0) {
        }

        public static void F(@NotNull f r0, @Nullable List<String> r1, @Nullable List<String> r2, int r3, int r4) {
        }

        public static void G(@NotNull f r0, @NotNull BubbleNotify r1) {
            Intrinsics.checkNotNullParameter(r1, "bubbleInfo");
        }

        public static void H(@NotNull f r0, @NotNull String r1) {
            Intrinsics.checkNotNullParameter(r1, "headUrl");
        }

        public static void I(@NotNull f r0, boolean r1) {
        }

        public static void J(@NotNull f r0, int r1, @Nullable List<? extends ActivityAction> r2) {
        }

        public static void K(@NotNull f r0, boolean r1) {
        }

        public static void L(@NotNull f r0, @NotNull GameInfo r1) {
            Intrinsics.checkNotNullParameter(r1, "gameInfo");
        }

        public static void M(@NotNull f r0, boolean r1) {
        }

        public static void N(@NotNull f r0, @NotNull String r1) {
            Intrinsics.checkNotNullParameter(r1, "text");
        }

        public static void O(@NotNull f r0, boolean r1) {
        }

        public static void P(@NotNull f r0, @NotNull com.yy.appbase.floatnotice.a r1) {
            Intrinsics.checkNotNullParameter(r1, "notice");
        }

        public static void Q(@NotNull f r0, @NotNull BottomMvp$MicType r1) {
            Intrinsics.checkNotNullParameter(r1, "micType");
        }

        public static void R(@NotNull f r0, int r1) {
        }

        public static void S(@NotNull f r0, boolean r1, int r2, @Nullable UserInfo r3) {
        }

        public static void T(@NotNull f r0, @Nullable ActivityAction r1) {
        }

        public static void U(@NotNull f r0, boolean r1) {
        }

        public static void V(@NotNull f r0, boolean r1) {
        }

        public static void a(@NotNull f r0, @FloatRange float r1) {
        }

        @Nullable
        public static View b(@NotNull f r0) {
            return null;
        }

        @Nullable
        public static View c(@NotNull f r0) {
            return null;
        }

        @Nullable
        public static View d(@NotNull f r0) {
            return null;
        }

        @Nullable
        public static View e(@NotNull f r0) {
            return null;
        }

        @Nullable
        public static RecycleImageView f(@NotNull f r0) {
            return null;
        }

        @Nullable
        public static View g(@NotNull f r0) {
            return null;
        }

        public static int h(@NotNull f r0) {
            return 0;
        }

        public static void i(@NotNull f r0) {
        }

        public static boolean j(@NotNull f r0) {
            return false;
        }

        public static boolean k(@NotNull f r0) {
            return false;
        }

        public static void l(@NotNull f r0, boolean r1) {
        }

        public static void m(@NotNull f r0, @Nullable RoomDynamicBannerShake r1) {
        }

        public static void n(@NotNull f r0, boolean r1) {
        }

        public static void o(@NotNull f r0, @DrawableRes int r1) {
        }

        public static void p(@NotNull f r0, int r1) {
        }

        public static void q(@NotNull f r0, @Nullable String r1) {
        }

        public static void r(@NotNull f r0, int r1) {
        }

        public static void s(@NotNull f r0, int r1) {
        }

        public static void t(@NotNull f r0, int r1) {
        }

        public static void u(@NotNull f r0, int r1) {
        }

        public static void v(@NotNull f r0, int r1, int r2) {
        }

        public static void w(@NotNull f r0, boolean r1) {
        }

        public static void x(@NotNull f r0, boolean r1) {
        }

        public static void y(@NotNull f r0, int r1) {
        }

        public static void z(@NotNull f r0, int r1) {
        }
    }

    void B7(boolean r1, int r2, @Nullable UserInfo r3);

    boolean D2();

    void F3(@Nullable RoomDynamicBannerShake r1);

    void F8(@NotNull GameInfo r1, @NotNull com.yy.hiyo.channel.component.textgroup.gameplay.l r2);

    void G3(@FloatRange float r1);

    void I2(@NotNull BottomMvp$MicType r1);

    void I4(boolean r1);

    void Ka(@NotNull GameInfo r1);

    void L9(boolean r1);

    void La(int r1);

    void Lb(@NotNull com.yy.hiyo.dyres.inner.d r1);

    void N7(@NotNull com.yy.appbase.floatnotice.a r1);

    void P4(@NotNull String r1);

    void P9(@NotNull BottomMvp$Type r1);

    void R7(int r1);

    void T1(int r1, int r2);

    boolean U3();

    void U4(@NotNull String r1);

    void Wb();

    void X4(boolean r1);

    void b4(int r1, @Nullable List<? extends ActivityAction> r2);

    void db(boolean r1);

    void e5(boolean r1);

    void f1(boolean r1);

    @Nullable
    com.yy.hiyo.wallet.base.revenue.gift.param.c getDressUpParam();

    @Nullable
    com.yy.hiyo.wallet.base.revenue.gift.param.c getDynamicParam();

    @Nullable
    View getGiftBox();

    @Nullable
    com.yy.hiyo.wallet.base.revenue.gift.param.c getGiftButtonParam();

    @Nullable
    View getInputTv();

    @Nullable
    View getInputView();

    int getMicAbsoluteXPosition();

    @Nullable
    RecycleImageView getPkView();

    @Nullable
    View getPluginContainer();

    @Nullable
    com.yy.hiyo.wallet.base.revenue.gift.param.c getPluginParam();

    @NotNull
    Rect getRecordIconRect();

    @Nullable
    View getShowArrowView();

    @Nullable
    View getView();

    @Nullable
    Integer getViewType();

    int getViewVisible();

    void h3(boolean r1);

    void h4(boolean r1);

    void hb(boolean r1);

    void hideMatchingView();

    void ib(@Nullable ActivityAction r1);

    void j1(boolean r1);

    void l2(@NotNull BubbleNotify r1);

    void l8();

    void m1(@Nullable String r1, long r2, long r4);

    void n8(@Nullable List<String> r1, @Nullable List<String> r2, int r3, int r4);

    void onPause();

    void onResume();

    void pb(@NotNull List<String> r1);

    void q1(int r1, @NotNull String r2);

    void q3(int r1, boolean r2);

    void q5(boolean r1);

    void setAddBtnIconRes(@DrawableRes int r1);

    void setAddRedCount(int r1);

    void setAddView(int r1);

    void setBg(@Nullable String r1);

    void setBgColor(int r1);

    void setCameraShare(int r1);

    void setFaceView(int r1);

    void setGiftRedDot(boolean r1);

    void setImRedDot(int r1);

    void setInputView(int r1);

    void setMicView(int r1);

    void setOnViewClickListener(@NotNull d0 r1);

    void setPaidLiveInviteView(boolean r1);

    void setPluginView(int r1);

    void setSeatWaitingViewVisible(boolean r1);

    void setUpMicView(int r1);

    void setUpWaitMicVIew(int r1);

    void setViewType(int r1);

    void setViewVisible(boolean r1);

    void u1(@NotNull String r1);
}
