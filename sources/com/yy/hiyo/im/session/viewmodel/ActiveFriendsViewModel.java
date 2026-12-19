package com.yy.hiyo.im.session.viewmodel;

import android.app.Application;
import android.os.SystemClock;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.data.UserOnlineDBBean;
import com.yy.appbase.kvomodule.module.ImModule;
import com.yy.base.utils.d1;
import com.yy.hiyo.im.session.model.ChatSession;
import com.yy.hiyo.im.session.model.e0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.api.rrec.GetTopImChannelsRequest;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class ActiveFriendsViewModel extends BizViewModel {
    private final ImModule f;

    @NotNull
    private final ActiveFriendsData g;
    private long h;

    @NotNull
    private final kotlin.j i;

    public ActiveFriendsViewModel(@NotNull Application r2) {
        Intrinsics.checkNotNullParameter(r2, "application");
        super(r2);
        this.f = (ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class);
        this.g = new ActiveFriendsData();
        this.i = kotlin.k.b(ActiveFriendsViewModel$rpcService$2.INSTANCE);
    }

    public static final /* synthetic */ void gf(ActiveFriendsViewModel r0, long r1) {
        r0.h = r1;
    }

    private final void hf() {
        GetTopImChannelsRequest r0 = new GetTopImChannelsRequest.Builder().build();
        net.ihago.room.api.rrec.b r1 = jf();
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        r1.k(r0).a().a(new ActiveFriendsViewModel$fetchRecommend$1(this)).a(ActiveFriendsViewModel$fetchRecommend$2.INSTANCE);
    }

    private final net.ihago.room.api.rrec.b jf() {
        return (net.ihago.room.api.rrec.b) this.i.getValue();
    }

    private final boolean kf() {
        return d1.g("KEY_BOOLEAN_HAS_SHOW_ACTIVE_FRIENDS", false);
    }

    @NotNull
    /* JADX INFO: renamed from: if, reason: not valid java name */
    public final ActiveFriendsData m781if() {
        return this.g;
    }

    public final void onPageHide() {
    }

    public final void onPageShow() {
        List<?> r1 = this.f.f0().f();
        if ((r1 instanceof List) == false) goto L5;
        List<?> r2 = r1;
    L6:
        if (r2 != null) goto L8;
        return;
    L8:
        ArrayList r3 = new ArrayList();
        r3.addAll(r2);
        ArrayList r4 = new ArrayList();
        Iterator r5 = r3.iterator();
    L9:
        boolean r6 = true;
        if (r5.hasNext() == false) goto L22;
        Object r7 = r5.next();
        ChatSession r8 = (ChatSession) r7;
        if ((r8 instanceof e0) == false) goto L19;
        UserOnlineDBBean r9 = ((e0) r8).H();
        if (r9 == null) goto L16;
        boolean r10 = r9.isInRoom();
    L17:
        if (r10 == false) goto L19;
    L20:
        if (r6 == false) goto L9;
        r4.add(r7);
        goto L9
    L16:
        r10 = false;
    L19:
        r6 = false;
        goto L20
    L22:
        com.yy.base.logger.m.l("ActiveFriendsViewModel", "inRoomList size = " + r4.size(), new Object[0]);
        if ((!r4.isEmpty()) == false) goto L50;
        this.g.setRecommend(false);
        d1.u("KEY_BOOLEAN_HAS_SHOW_ACTIVE_FRIENDS", true);
        ArrayList r11 = new ArrayList();
        Iterator r12 = r4.iterator();
        int r21 = 0;
    L26:
        if (r12.hasNext() == false) goto L48;
        Object r13 = r12.next();
        int r14 = r21 + 1;
        if (r21 >= 0) goto L30;
        r.v();
    L30:
        ChatSession r15 = (ChatSession) r13;
        StringBuilder r16 = new StringBuilder();
        r16.append("inRoom uid: ");
        UserOnlineDBBean r17 = r15.H();
        if (r17 == null) goto L33;
        Long r18 = Long.valueOf(r17.uid);
    L34:
        r16.append(r18);
        com.yy.base.logger.m.l("ActiveFriendsViewModel", r16.toString(), new Object[0]);
        long r19 = r15.getUid();
        String r20 = r15.getTitle();
        if (r20 != null) goto L37;
        String r110 = "";
    L38:
        List<String> r22 = r15.e();
        Intrinsics.checkNotNullExpressionValue(r22, "it.avatarUrls");
        String r23 = (String) r.j0(r22);
        if (r23 != null) goto L41;
        String r111 = "";
    L42:
        UserOnlineDBBean r24 = r15.H();
        if (r24 == null) goto L46;
        String r25 = r24.getChannelId();
        if (r25 == null) goto L46;
    L47:
        r11.add(new a(r19, r110, r111, r25, "", false, "", -1, 0, null, 1, r21, 768, null));
        r21 = r14;
    L46:
        r25 = "";
        goto L47
    L41:
        r111 = r23;
        goto L42
    L37:
        Intrinsics.checkNotNullExpressionValue(r20, "it.title ?: \"\"");
        r110 = r20;
        goto L38
    L33:
        r18 = null;
        goto L34
    L48:
        this.g.getFriendsList().d(r11);
        return;
    L50:
        if (kf() == false) goto L53;
        this.g.getFriendsList().clear();
        return;
    L53:
        if ((SystemClock.uptimeMillis() - this.h) <= 5000) goto L66;
        hf();
        return;
    L66:
        return;
    L5:
        r2 = null;
        goto L6
    }
}
