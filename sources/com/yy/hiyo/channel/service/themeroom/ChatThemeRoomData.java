package com.yy.hiyo.channel.service.themeroom;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.themeroom.ThemeOpenTask;
import net.ihago.channel.srv.themeroom.ThemeType;
import net.ihago.channel.srv.themeroom.UpgradeData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ChatThemeRoomData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_changeOwnerNotify")
    private int changeOwnerNotify;

    @KvoFieldAnnotation(name = "kvo_chat_theme_act_data")
    @Nullable
    private ThemeOpenTask chatThemeActData;

    @KvoFieldAnnotation(name = "kvo_chat_theme_data")
    @Nullable
    private UpgradeData chatThemeData;

    @KvoFieldAnnotation(name = "kvo_closeActNotify")
    @Nullable
    private c closeActNotify;

    @KvoFieldAnnotation(name = "kvo_closeNotify")
    @Nullable
    private d closeNotify;

    @KvoFieldAnnotation(name = "kvo_interruptThemeNotify")
    @Nullable
    private f interruptThemeNotify;
    private boolean isNearByEnd;

    @KvoFieldAnnotation(name = "kvo_openActNotify")
    @Nullable
    private h openActNotify;

    @KvoFieldAnnotation(name = "kvo_openActPanelNotify")
    @Nullable
    private g openActPanelNotify;

    @KvoFieldAnnotation(name = "kvo_openNotify")
    @Nullable
    private i openNotify;

    @KvoFieldAnnotation(name = "kvo_upgradeNotify")
    @Nullable
    private j upgradeNotify;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public ChatThemeRoomData() {
    }

    public final int getChangeOwnerNotify() {
        return this.changeOwnerNotify;
    }

    @Nullable
    public final ThemeOpenTask getChatThemeActData() {
        return this.chatThemeActData;
    }

    @Nullable
    public final UpgradeData getChatThemeData() {
        return this.chatThemeData;
    }

    @Nullable
    public final c getCloseActNotify() {
        return this.closeActNotify;
    }

    @Nullable
    public final d getCloseNotify() {
        return this.closeNotify;
    }

    @Nullable
    public final f getInterruptThemeNotify() {
        return this.interruptThemeNotify;
    }

    @Nullable
    public final h getOpenActNotify() {
        return this.openActNotify;
    }

    @Nullable
    public final g getOpenActPanelNotify() {
        return this.openActPanelNotify;
    }

    @Nullable
    public final i getOpenNotify() {
        return this.openNotify;
    }

    @Nullable
    public final j getUpgradeNotify() {
        return this.upgradeNotify;
    }

    public final boolean havePlayingAct() {
        ThemeOpenTask r0 = this.chatThemeActData;
        if (r0 == null) goto L5;
        Integer r1 = r0.theme_id;
    L7:
        if (r1 != null) goto L9;
        int r2 = 0;
    L10:
        if (r2 <= 0) goto L13;
        return true;
    L13:
        return false;
    L9:
        r2 = r1.intValue();
        goto L10
    L5:
        r1 = null;
        goto L7
    }

    public final boolean isActPlaying(int r3) {
        if (r3 == 0) goto L14;
        ThemeOpenTask r1 = this.chatThemeActData;
        if (r1 == null) goto L7;
        Integer r2 = r1.theme_id;
    L8:
        if (r2 != null) goto L10;
        int r4 = 0;
    L11:
        if (r4 != r3) goto L15;
        return true;
    L15:
        return false;
    L10:
        r4 = r2.intValue();
        goto L11
    L7:
        r2 = null;
        goto L8
    L14:
        return false;
    }

    public final boolean isNearByEnd() {
        return this.isNearByEnd;
    }

    public final boolean isOpenedActThemeRoom() {
        UpgradeData r0 = this.chatThemeData;
        if (r0 == null) goto L5;
        Integer r1 = r0.theme_id;
    L7:
        if (r1 != null) goto L9;
        int r2 = 0;
    L11:
        if (r2 <= 0) goto L24;
        UpgradeData r3 = this.chatThemeData;
        if (r3 == null) goto L20;
        Integer r4 = r3.theme_type;
        int r5 = ThemeType.ThemeType_CoCreate.getValue();
        if (r4 == null) goto L20;
        if (r4.intValue() != r5) goto L20;
        boolean r6 = true;
    L21:
        if (r6 == false) goto L25;
        return true;
    L25:
        return false;
    L20:
        r6 = false;
        goto L21
    L24:
        return false;
    L9:
        r2 = r1.intValue();
        goto L11
    L5:
        r1 = null;
        goto L7
    }

    public final boolean isOpenedThemeRoom() {
        UpgradeData r0 = this.chatThemeData;
        if (r0 == null) goto L7;
        Intrinsics.e(r0);
        Integer r1 = r0.theme_id;
        Intrinsics.checkNotNullExpressionValue(r1, "chatThemeData!!.theme_id");
        if (r1.intValue() <= 0) goto L7;
        return true;
    L7:
        return false;
    }

    public final void setChangeOwnerNotify(int r1) {
        this.changeOwnerNotify = r1;
    }

    public final void setChatThemeActData(@Nullable ThemeOpenTask r2) {
        setValue("kvo_chat_theme_act_data", r2);
    }

    public final void setChatThemeData(@Nullable UpgradeData r2) {
        setValue("kvo_chat_theme_data", r2);
    }

    public final void setCloseActNotify(@Nullable c r2) {
        setValue("kvo_closeActNotify", r2);
    }

    public final void setCloseNotify(@Nullable d r2) {
        setValue("kvo_closeNotify", r2);
    }

    public final void setInterruptThemeNotify(@Nullable f r2) {
        setValue("kvo_interruptThemeNotify", r2);
    }

    public final void setNearByEnd(boolean r1) {
        this.isNearByEnd = r1;
    }

    public final void setOpenActNotify(@Nullable h r2) {
        setValue("kvo_openActNotify", r2);
    }

    public final void setOpenActPanelNotify(@Nullable g r2) {
        setValue("kvo_openActPanelNotify", r2);
    }

    public final void setOpenNotify(@Nullable i r2) {
        setValue("kvo_openNotify", r2);
    }

    public final void setUpgradeNotify(@Nullable j r2) {
        setValue("kvo_upgradeNotify", r2);
    }
}
