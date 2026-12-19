package com.yy.hiyo.channel.component.act;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.s;
import com.yy.base.logger.m;
import com.yy.base.utils.r;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.hiyo.wallet.base.action.RoomActivityAction;
import com.yy.hiyo.wallet.base.action.RoomActivityActionList;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @NotNull
    public static final a a = null;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.act.a$a, reason: collision with other inner class name */
    public /* synthetic */ class C1240a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[ActivityAction.ShowLogic.values().length];
            r0[ActivityAction.ShowLogic.ALWAYS.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L13:
            r0[ActivityAction.ShowLogic.ONLY_ONCE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L19:
            r0[ActivityAction.ShowLogic.ONCE_PER_DAY.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L15:
            r0[ActivityAction.ShowLogic.NONE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L7:
            a = r0;
        }
    }

    static {
        a = new a();
    }

    private a() {
    }

    private final boolean c(RoomActivityAction r7) {
        long r0 = System.currentTimeMillis();
        if (r7 == null) goto L9;
        long r1 = r0 / ((long) 1000);
        if (r7.startTime >= r1) goto L9;
        if (r7.endTime <= r1) goto L9;
        return true;
    L9:
        return false;
    }

    public final void a(@NotNull CopyOnWriteArrayList<RoomActivityAction> r6) {
        Intrinsics.checkNotNullParameter(r6, "list");
        if (r.f(r6) == true) goto L25;
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L7;
        s r1 = (s) r0.U(s.class);
    L8:
        boolean r2 = true;
        if (r1 != null) goto L11;
    L13:
        r2 = false;
    L14:
        if (r2 == false) goto L31;
        Iterator<RoomActivityAction> r7 = r6.iterator();
        Intrinsics.checkNotNullExpressionValue(r7, "list.iterator()");
    L17:
        if (r7.hasNext() == false) goto L32;
        RoomActivityAction r3 = r7.next();
        if (r3 == null) goto L21;
        Long r4 = Long.valueOf(r3.id);
    L23:
        if (r1.Cg(String.valueOf(r4)) == false) goto L17;
        r7.remove();
        goto L17
    L21:
        r4 = null;
        goto L23
    L32:
        return;
    L31:
        return;
    L11:
        if (r1.Wx() != true) goto L13;
    L7:
        r1 = null;
        goto L8
    }

    @Nullable
    public final RoomActivityActionList b(@Nullable RoomActivityActionList r14) {
        if (r14 != null) goto L4;
    L34:
        return r14;
    L4:
        if (r.f(r14.list) == true) goto L34;
        ArrayList r0 = new ArrayList();
        Iterator<RoomActivityAction> r1 = r14.list.iterator();
    L7:
        if (r1.hasNext() == false) goto L33;
        RoomActivityAction r2 = r1.next();
        if (r2 == null) goto L7;
        long r3 = com.yy.hiyo.channel.cbase.utils.preference.a.b().getLong("room_activity_click_at" + r2.id, 0);
        boolean r7 = true;
        m.l("ActHelper", "filterRoomActionData clickAt %d", new Object[]{Long.valueOf(r3)});
        ActivityAction.ShowLogic r8 = r2.showLogic;
        if (r8 != null) goto L13;
        int r9 = -1;
    L14:
        if (r9 != 1) goto L16;
    L29:
        if (r7 == false) goto L7;
        if (c(r2) == false) goto L7;
        r0.add(r2);
        goto L7
    L16:
        if (r9 == 2) goto L26;
        if (r9 == 3) goto L21;
    L28:
        r7 = false;
        goto L29
    L21:
        if (r3 <= 0) goto L29;
        Calendar r5 = Calendar.getInstance();
        int r10 = r5.get(6);
        r5.setTimeInMillis(r3);
        int r4 = r5.get(6);
        m.l("ActHelper", "filterRoomActionData ONCE_PER_DAY, now %d, clickDay %d", new Object[]{Integer.valueOf(r10), Integer.valueOf(r4)});
        if (r10 <= r4) goto L28;
    L26:
        if (r3 > 0) goto L28;
    L13:
        r9 = C1240a.a[r8.ordinal()];
        goto L14
    L33:
        r14.list.clear();
        r14.list.addAll(r0);
        goto L34
    }
}
