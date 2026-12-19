package com.yy.im.module.room.refactor;

import android.app.Activity;
import android.view.View;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.kvo.HeadFrameType;
import com.yy.appbase.socialmdeia.SocialMediaInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.im.base.data.MtProfileData;
import com.yy.im.module.room.data.OfficialGamePushInfo;
import com.yy.im.module.room.refactor.viewmodel.HiidoReportVM;
import com.yy.im.module.room.utils.NoSocialGuideHandler;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public abstract class a {
    public a() {
    }

    public void A() {
    }

    public void B() {
    }

    public void C(@Nullable String r1, boolean r2, @Nullable com.yy.im.module.room.callback.a<androidx.core.util.d<String, Boolean>> r3, @Nullable com.yy.im.model.a r4) {
    }

    public void D(long r1, int r3) {
    }

    public void E(@Nullable com.yy.im.model.a r1, int r2, @Nullable OfficialGamePushInfo r3) {
    }

    public void F(@Nullable String r1, @Nullable String r2, boolean r3, @Nullable String r4, long r5, @Nullable String r7) {
    }

    public void G(@Nullable View r1, @Nullable com.yy.im.model.a r2) {
    }

    public void H() {
    }

    public void I() {
    }

    public void J(@Nullable com.yy.im.model.a r1) {
    }

    public void K(@Nullable String r1) {
    }

    public abstract void L(@Nullable Activity r1, int r2, @Nullable String r3);

    public void M(@Nullable NoSocialGuideHandler.c r1) {
    }

    public void N(@Nullable com.yy.im.model.a r1) {
    }

    public void O(@Nullable com.yy.im.model.a r1) {
    }

    public void P(@Nullable String r1, @Nullable String r2, @Nullable String r3, long r4, @Nullable String r6, @Nullable String r7, int r8, int r9, int r10, @Nullable String r11, int r12) {
    }

    public final boolean Q(@Nullable com.yy.im.model.a r8) {
        if (r8 == null) goto L4;
        ImMessageDBBean r0 = r8.a();
    L6:
        if (r0 != null) goto L8;
        return false;
    L8:
        List<com.yy.hiyo.im.base.data.c> r1 = b();
        int r2 = r1.indexOf(r8);
        if (r2 != 0) goto L14;
        ImMessageDBBean r9 = r8.a();
        Intrinsics.e(r9);
        if (r9.getMsgType() == 16) goto L28;
        return true;
    L28:
        return false;
    L14:
        if (1 == r2) goto L16;
    L20:
        int r3 = r2 - 1;
        if (r3 < 0) goto L29;
        com.yy.hiyo.im.base.data.c r4 = r1.get(r3);
        if (r4.a() == null) goto L30;
        ImMessageDBBean r5 = r4.a();
        Intrinsics.e(r5);
        if ((r8.a.getSendTime() - r5.getSendTime()) <= 60000) goto L31;
        return true;
    L31:
        return false;
    L30:
        return false;
    L29:
        return false;
    L16:
        if ((!r1.isEmpty()) == false) goto L20;
        ImMessageDBBean r6 = r8.a();
        Intrinsics.e(r6);
        if (r6.getMsgType() == 16) goto L20;
        return true;
    L4:
        r0 = null;
        goto L6
    }

    public void R(@Nullable com.yy.im.model.a r1) {
    }

    public void S(@Nullable com.yy.im.model.a r1) {
    }

    public void a() {
    }

    @NotNull
    public abstract List<com.yy.hiyo.im.base.data.c> b();

    @Nullable
    public HeadFrameType c() {
        return null;
    }

    @Nullable
    public MtProfileData d(@NotNull com.yy.im.model.a r2) {
        Intrinsics.checkNotNullParameter(r2, "messageData");
        return null;
    }

    @Nullable
    public HiidoReportVM e() {
        return null;
    }

    public void f() {
    }

    public void g(int r1, boolean r2, @Nullable GameInfo r3, @Nullable String r4, @Nullable Map<String, ? extends Object> r5) {
    }

    public void h(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "gid");
    }

    public void i(@Nullable String r1) {
    }

    public void j() {
    }

    public void k() {
    }

    public void l() {
    }

    public abstract void m(@Nullable com.yy.im.model.a r1, @Nullable View r2);

    public void n(@Nullable String r1, int r2) {
    }

    public abstract void o(@Nullable View r1, @Nullable com.yy.im.model.a r2);

    public void p(@Nullable String r1) {
    }

    public void q() {
    }

    public abstract void r(@Nullable View r1, @Nullable com.yy.im.model.a r2);

    public void s(@Nullable String r1, @NotNull String r2, @Nullable String r3) {
        Intrinsics.checkNotNullParameter(r2, "invitedId");
    }

    public boolean t(@Nullable com.yy.im.model.a r1) {
        return false;
    }

    public void u(boolean r1, @Nullable com.yy.im.model.a r2) {
    }

    public void v(@NotNull ImMessageDBBean r2) {
        Intrinsics.checkNotNullParameter(r2, "postMessage");
    }

    public void w() {
    }

    public void x(@NotNull com.yy.im.model.a r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "messageData");
    }

    public void y(@Nullable SocialMediaInfo r1, @Nullable com.yy.im.model.a r2) {
    }

    public void z(@Nullable String r1) {
    }
}
