package com.yy.appbase.push;

import ikxd.msg.PushPayloadType;
import ikxd.msg.PushSourceType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class o {

    @NotNull
    private static final String a = null;

    @NotNull
    private static final ArrayList<PushSourceType> b = null;

    @NotNull
    private static final ArrayList<PushSourceType> c = null;

    @NotNull
    private static final ArrayList<PushSourceType> d = null;

    @NotNull
    private static final ArrayList<PushSourceType> e = null;

    @JvmField
    @NotNull
    public static final List<Integer> f = null;

    @JvmField
    @NotNull
    public static final List<Integer> g = null;

    @JvmField
    @NotNull
    public static final List<Integer> h = null;

    static {
        a = com.yy.base.g.b.getPackageName() + '.';
        b = kotlin.collections.r.g(new PushSourceType[]{PushSourceType.kPushSourceChannel, PushSourceType.kPushSourceChannelTxt, PushSourceType.kPushSourceChannelImage, PushSourceType.kPushSourceChannelGameInvite, PushSourceType.kPushSourceChannelAt, PushSourceType.kPushSourceChannelEmoji, PushSourceType.kPushSourceChannelInvite});
        ArrayList<PushSourceType> r0 = kotlin.collections.r.g(new PushSourceType[]{PushSourceType.kPushSourceFriend, PushSourceType.kPushSourceGameInvite, PushSourceType.kPushSourceAddrlistQuiz, PushSourceType.kPushSourceOnlinePush, PushSourceType.kPushSourceLowActiveGame, PushSourceType.kPushSourceLowActiveVoiceRoom, PushSourceType.kPushSourceLowActiveSociality, PushSourceType.kPushSourceTurnoverOrder, PushSourceType.kPushSourceTurnoverDiamond, PushSourceType.kPushSourceIMGift, PushSourceType.kPushSourceUserChat});
        c = r0;
        d = kotlin.collections.r.g(new PushSourceType[]{PushSourceType.kPushSourcePushLab, PushSourceType.kPushSourcePushMgr});
        e = kotlin.collections.r.g(new PushSourceType[]{PushSourceType.kPushSourceUnregUserSocial});
        ArrayList r1 = new ArrayList(kotlin.collections.r.w(r0, 10));
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L6;
        r1.add(Integer.valueOf(((PushSourceType) r2.next()).getValue()));
        goto L4
    L6:
        f = r1;
        ArrayList<PushSourceType> r3 = d;
        ArrayList r4 = new ArrayList(kotlin.collections.r.w(r3, 10));
        Iterator<T> r5 = r3.iterator();
    L8:
        if (r5.hasNext() == false) goto L10;
        r4.add(Integer.valueOf(((PushSourceType) r5.next()).getValue()));
        goto L8
    L10:
        g = r4;
        ArrayList<PushSourceType> r6 = b;
        ArrayList r7 = new ArrayList(kotlin.collections.r.w(r6, 10));
        Iterator<T> r8 = r6.iterator();
    L12:
        if (r8.hasNext() == false) goto L14;
        r7.add(Integer.valueOf(((PushSourceType) r8.next()).getValue()));
        goto L12
    L14:
        h = r7;
    }

    public static final /* synthetic */ String a() {
        return a;
    }

    @NotNull
    public static final ChannelType b(@NotNull PushSourceType r3, @NotNull JSONObject r4, @NotNull z r5) {
        Intrinsics.checkNotNullParameter(r3, "pushSource");
        Intrinsics.checkNotNullParameter(r4, "payloadJson");
        Intrinsics.checkNotNullParameter(r5, "pushPriority");
        ChannelType r0 = ChannelType.IM_MESSAGES;
        if (r0.getTypes().contains(r3) == true) goto L24;
        ChannelType r1 = ChannelType.CHANNEL_MESSAGES;
        if (r1.getTypes().contains(r3) == true) goto L21;
        r1 = ChannelType.PUSH_BACKSTAGE;
        if (r1.getTypes().contains(r3) == false) goto L14;
        if ((r5 instanceof b0) == false) goto L21;
        return ChannelType.PUSH_BACKSTAGE_PRIORITY_LOW;
    L14:
        if (h(r3, r4) == false) goto L17;
        return r0;
    L17:
        if ((r5 instanceof b0) == false) goto L20;
        return ChannelType.RECOMMENDATIONS_PRIORITY_LOW;
    L20:
        return ChannelType.RECOMMENDATIONS;
    L21:
        return r1;
    L24:
        return r0;
    }

    @NotNull
    public static final ArrayList<PushSourceType> c() {
        return b;
    }

    @NotNull
    public static final GroupType d(@NotNull PushSourceType r1, @NotNull JSONObject r2) {
        Intrinsics.checkNotNullParameter(r1, "pushSource");
        Intrinsics.checkNotNullParameter(r2, "payloadJson");
        if (ChannelType.IM_MESSAGES.getTypes().contains(r1) == false) goto L6;
    L25:
        return GroupType.IM_MESSAGES;
    L6:
        if (ChannelType.CHANNEL_MESSAGES.getTypes().contains(r1) == false) goto L12;
        if (com.yy.appbase.account.b.u() == true) goto L25;
        return GroupType.CHANNEL_MESSAGES;
    L12:
        if (ChannelType.PUSH_BACKSTAGE.getTypes().contains(r1) == false) goto L15;
    L27:
        return GroupType.PUSH_BACKSTAGE;
    L15:
        if (ChannelType.PUSH_UNREGISTERED.getTypes().contains(r1) == false) goto L18;
        return GroupType.NONE;
    L18:
        if (h(r1, r2) == true) goto L25;
        if (com.yy.appbase.account.b.u() == true) goto L27;
        return GroupType.NOTIFICATIONS;
    }

    @NotNull
    public static final ArrayList<PushSourceType> e() {
        return c;
    }

    @NotNull
    public static final ArrayList<PushSourceType> f() {
        return d;
    }

    @NotNull
    public static final ArrayList<PushSourceType> g() {
        return e;
    }

    public static final boolean h(@NotNull PushSourceType r1, @NotNull JSONObject r2) {
        Intrinsics.checkNotNullParameter(r1, "pushSource");
        Intrinsics.checkNotNullParameter(r2, "payloadJson");
        if (r1 == PushSourceType.kPushSourceUnknown) goto L9;
        if (r1 == PushSourceType.kPushSourceOther) goto L9;
        if (r1 == PushSourceType.kPushSourceUserChat) goto L9;
    L13:
        return false;
    L9:
        if (r2.has("im") == false) goto L13;
        if (r2.optInt("type", -1) != PushPayloadType.kPushPayloadIm.getValue()) goto L13;
        return true;
    }
}
