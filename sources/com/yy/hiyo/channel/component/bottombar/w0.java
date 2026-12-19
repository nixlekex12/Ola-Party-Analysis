package com.yy.hiyo.channel.component.bottombar;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class w0 {

    @NotNull
    private final ArrayList<ToolsID> a;

    @NotNull
    private final ArrayList<ToolsID> b;

    @NotNull
    private final ArrayList<ToolsID> c;

    @NotNull
    private final ArrayList<ToolsID> d;

    @NotNull
    private final ArrayList<ToolsID> e;

    @NotNull
    private final ArrayList<ToolsID> f;

    @NotNull
    private final ArrayList<ToolsID> g;

    @NotNull
    private final ArrayList<ToolsID> h;

    @NotNull
    private final ArrayList<ToolsID> i;

    @NotNull
    private final ArrayList<ToolsID> j;

    @NotNull
    private final ArrayList<ToolsID> k;

    public w0() {
        ToolsID r3 = ToolsID.PHOTO;
        ToolsID r5 = ToolsID.CAMERA;
        ToolsID r7 = ToolsID.BGM;
        ToolsID r11 = ToolsID.GAME_CARD;
        ToolsID r16 = ToolsID.CHANNEL_ACTIVITY;
        this.a = kotlin.collections.r.g(new ToolsID[]{r3, r5, ToolsID.LIKE, ToolsID.CALL, r7, ToolsID.ROBOT, ToolsID.FAMILY_CALL, ToolsID.FAMILY_PARTY_NOTIFY, r11, r16, ToolsID.GAME_RANK});
        ToolsID r20 = ToolsID.PluginTools;
        ToolsID r21 = ToolsID.CHANGE_SEAT;
        ToolsID r22 = ToolsID.WAITING_SEAT;
        ToolsID r23 = ToolsID.IM_PANEL;
        ToolsID r24 = ToolsID.ATMOSPHERE;
        ToolsID r25 = ToolsID.INCOME;
        ToolsID r26 = ToolsID.SHARE_FAMILY;
        ToolsID r27 = ToolsID.DIY_PUSH;
        ToolsID r28 = ToolsID.THEME_ROOM;
        this.b = kotlin.collections.r.g(new ToolsID[]{r20, r5, r3, r21, r22, r23, r7, r24, r25, r26, r27, r11, r28, r16});
        this.c = kotlin.collections.r.g(new ToolsID[]{r20, r5, r3, r21, r23, r7, r24, r25, r26, r27, r11, r28, r16});
        this.d = kotlin.collections.r.g(new ToolsID[]{r20, r5, r3, r23, r7, r25, r26, r27, r16});
        this.e = kotlin.collections.r.g(new ToolsID[]{r20, r5, r3, r22, r23, r25, r26, r27, r16});
        ToolsID r2 = ToolsID.SING_VIDEO;
        ToolsID r29 = ToolsID.VIDEO_PK;
        ToolsID r31 = ToolsID.FACE;
        ToolsID r32 = ToolsID.MASK;
        ToolsID r33 = ToolsID.STICKER;
        ToolsID r34 = ToolsID.KTV;
        ToolsID r35 = ToolsID.SOUND;
        ToolsID r36 = ToolsID.MIRROR;
        ToolsID r37 = ToolsID.FLIP;
        ToolsID r38 = ToolsID.RADIO_DEBUG;
        ToolsID r39 = ToolsID.VIDEO_QUALITY;
        ToolsID r42 = ToolsID.SCREEN_RECORD;
        this.f = kotlin.collections.r.g(new ToolsID[]{r20, ToolsID.PAID_LIVE, r2, r29, r31, r32, r33, r34, r35, r36, r37, r25, r38, ToolsID.VIDEO_VIEW_DEBUG, r39, r5, r3, r7, r42, r26, r27});
        this.g = kotlin.collections.r.g(new ToolsID[]{r20, r33, r2, r34, r29, r31, r32, r35, r36, r37, r25, r38, r39, r5, r3, r7, r42, r26, r27});
        this.h = kotlin.collections.r.g(new ToolsID[]{r20, r37, ToolsID.MULTI_VIDEO, ToolsID.MULTI_VOICE, r32, ToolsID.LOCK, r7, ToolsID.LIGHTING, r34, r25, r27});
        this.i = kotlin.collections.r.g(new ToolsID[]{r20, r5, r3, r22, r23, r7, r24, r25, r26, r27, r11, ToolsID.FLOAT_WIN, ToolsID.SCREENSHOT, ToolsID.TEAMUP_CODE, ToolsID.SCREEN_LIVE, r16});
        this.j = kotlin.collections.r.g(new ToolsID[]{r20, r5, r3, r24, r25, r26, r27});
        this.k = kotlin.collections.r.g(new ToolsID[]{r16, r23});
    }

    @NotNull
    public final ArrayList<ToolsID> a(@NotNull ChannelPluginData r8, @NotNull com.yy.hiyo.channel.base.service.e0 r9) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r9, "channel");
        int r0 = r8.mode;
        boolean r10 = r8.isVideoMode();
        if (r9.t3().O(com.yy.appbase.account.b.n()) == false) goto L5;
    L9:
        boolean r11 = false;
    L11:
        if (ChannelDefine.l(r0) == false) goto L15;
        if (r11 == false) goto L15;
        com.yy.base.logger.m.l("ToolsPluginManager", "getToolList mode: " + r0 + ", isVideo: " + r10 + ", voiceRoomMemberSeqList: " + this.k, new Object[0]);
        return this.k;
    L15:
        if (r0 != 1) goto L17;
        ArrayList<ToolsID> r12 = this.a;
    L30:
        com.yy.base.logger.m.l("ToolsPluginManager", "getToolList mode: " + r0 + ", isVideo: " + r10 + ", list: " + r12, new Object[0]);
        return r12;
    L17:
        if (r0 == 400) goto L28;
        switch(r0) {
            case 11: goto L27;
            case 12: goto L27;
            case 13: goto L26;
            case 14: goto L23;
            case 15: goto L22;
            case 16: goto L21;
            case 17: goto L21;
            case 18: goto L20;
            default: goto L19;
        };
    L19:
        r12 = this.b;
        goto L30
    L20:
        r12 = this.j;
        goto L30
    L21:
        r12 = this.d;
        goto L30
    L22:
        r12 = this.h;
        goto L30
    L23:
        if (r10 == false) goto L25;
        r12 = this.f;
        goto L30
    L25:
        r12 = this.g;
        goto L30
    L26:
        r12 = this.c;
        goto L30
    L27:
        r12 = this.e;
        goto L30
    L28:
        r12 = this.i;
        goto L30
    L5:
        if (r9.t3().N() == true) goto L9;
        if (r9.t3().J() == true) goto L9;
        r11 = true;
        goto L11
    }
}
