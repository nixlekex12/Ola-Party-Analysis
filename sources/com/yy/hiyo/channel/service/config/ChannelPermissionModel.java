package com.yy.hiyo.channel.service.config;

import androidx.annotation.WorkerThread;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ResultException;
import com.yy.base.utils.y0;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ChannelPermissionData;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ChannelPermissionModel implements com.yy.hiyo.channel.service.request.cinfo.b.o {
    private final long a;

    @NotNull
    private final com.yy.hiyo.channel.service.request.a b;

    @NotNull
    private final com.yy.hiyo.channel.service.myjoin.g c;

    @NotNull
    private final com.yy.hiyo.channel.service.config.a d;

    @Nullable
    private ChannelPermissionData e;

    @NotNull
    private List<? extends WeakReference<t<y0<Boolean>>>> f;

    public static final class a implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ t<y0<Boolean>> a;

        a(t<y0<Boolean>> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            this.a.n(new y0(r2, r3));
        }

        public void a(@Nullable Boolean r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            this.a.n(new y0(r2));
        }
    }

    public static final class b implements com.yy.appbase.callback.b<ChannelPermissionData> {
        final /* synthetic */ com.yy.hiyo.channel.service.config.e a;
        final /* synthetic */ Function0<Unit> b;

        b(com.yy.hiyo.channel.service.config.e r1, Function0<Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(ChannelPermissionData r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            this.a.j(new ResultException(r2, r3));
            this.a.f(true);
            this.b.invoke();
        }

        public void a(@Nullable ChannelPermissionData r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            if (r3 != null) goto L5;
            this.a.j(new ResultException(-2, "result is null"));
            this.a.f(true);
        L6:
            this.b.invoke();
            return;
        L5:
            this.a.i(Integer.valueOf(r3.getGroupChatMaxCount()));
            goto L6
        }
    }

    @SourceDebugExtension
    public static final class c implements com.yy.hiyo.channel.base.l.f {
        final /* synthetic */ com.yy.hiyo.channel.service.config.e a;
        final /* synthetic */ Function0<Unit> b;

        c(com.yy.hiyo.channel.service.config.e r1, Function0<Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void a(int r4, @Nullable Exception r5) {
            com.yy.hiyo.channel.service.config.e r0 = this.a;
            if (r5 == null) goto L6;
            String r2 = r5.getMessage();
            if (r2 == null) goto L6;
        L7:
            r0.j(new ResultException(r4, r2, r5));
            this.a.f(true);
            this.b.invoke();
            return;
        L6:
            r2 = "";
            goto L7
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void b(@Nullable ArrayList<MyJoinChannelItem> r10) {
            int r1 = 0;
            if (r10 != null) goto L5;
        L8:
            boolean r2 = true;
        L9:
            if (r2 == false) goto L11;
            this.a.h(0);
        L36:
            this.b.invoke();
            return;
        L11:
            com.yy.hiyo.channel.service.config.e r3 = this.a;
            if ((r10 instanceof Collection) == true) goto L14;
        L16:
            Iterator<T> r11 = r10.iterator();
            int r4 = 0;
        L18:
            if (r11.hasNext() == false) goto L34;
            MyJoinChannelItem r5 = (MyJoinChannelItem) r11.next();
            ChannelPluginData r6 = r5.mPluginData;
            if (r6 != null) goto L22;
        L24:
            boolean r7 = false;
        L25:
            if (r7 == true) goto L27;
        L29:
            boolean r8 = false;
        L30:
            if (r8 == false) goto L18;
            r4 = r4 + 1;
            if (r4 >= 0) goto L18;
            r.u();
            goto L18
        L27:
            if (r5.ownerUid != com.yy.appbase.account.b.n()) goto L29;
            r8 = true;
            goto L30
        L22:
            if (r6.mode != 1) goto L24;
            r7 = true;
            goto L25
        L34:
            r1 = r4;
        L35:
            r3.h(Integer.valueOf(r1));
            goto L36
        L14:
            if (r10.isEmpty() == false) goto L16;
        L5:
            if (r10.isEmpty() == true) goto L8;
            r2 = false;
            goto L9
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ ChannelPermissionModel a;
        final /* synthetic */ boolean b;
        final /* synthetic */ Function2 c;
        final /* synthetic */ com.yy.appbase.callback.b d;
        final /* synthetic */ String f;
        final /* synthetic */ boolean g;

        public d(ChannelPermissionModel r1, boolean r2, Function2 r3, com.yy.appbase.callback.b r4, String r5, boolean r6) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
            this.g = r6;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ChannelPermissionData r0 = ChannelPermissionModel.e(this.a);
            if (r0 == null) goto L7;
            ((ChannelPermissionModel$getPermission$callbackWrapperCreator$1.a) this.c.invoke(Boolean.FALSE, this.d)).a(r0, new Object[0]);
            if (this.g == false) goto L9;
            ChannelPermissionModel.f(this.a).F(this.b, (com.yy.appbase.callback.b) this.c.invoke(Boolean.TRUE, null), this.f);
            return;
        L9:
            return;
        L7:
            ChannelPermissionModel.f(this.a).F(this.b, (com.yy.appbase.callback.b) this.c.invoke(Boolean.TRUE, this.d), this.f);
            Unit r1 = Unit.a;
        }
    }

    @SourceDebugExtension
    public static final class e implements Runnable {
        final /* synthetic */ com.yy.appbase.callback.b a;
        final /* synthetic */ ChannelPermissionModel b;

        public e(com.yy.appbase.callback.b r1, ChannelPermissionModel r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.appbase.callback.b r0 = this.a;
            if (r0 == null) goto L6;
            r0.O1(ChannelPermissionModel.d(this.b), new Object[0]);
            return;
        }
    }

    public static final class f implements com.yy.appbase.callback.b<ChannelPermissionData> {
        final /* synthetic */ com.yy.appbase.safelivedata.a<y0<ChannelPermissionData>> a;

        f(com.yy.appbase.safelivedata.a<y0<ChannelPermissionData>> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(ChannelPermissionData r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            this.a.n(new y0(r2, r3));
        }

        public void a(@Nullable ChannelPermissionData r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            this.a.n(new y0(r2));
        }
    }

    @SourceDebugExtension
    public static final class g implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ ChannelPermissionModel a;

        g(ChannelPermissionModel r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable Boolean r6, @NotNull Object... r7) {
            Intrinsics.checkNotNullParameter(r7, "ext");
            ChannelPermissionModel r8 = this.a;
            List r0 = ChannelPermissionModel.c(r8);
            ArrayList r1 = new ArrayList();
            Iterator r2 = r0.iterator();
        L4:
            if (r2.hasNext() == false) goto L13;
            Object r3 = r2.next();
            t r4 = (t) ((WeakReference) r3).get();
            if (r4 == null) goto L8;
            r4.n(new y0(r6));
        L8:
            if (r4 == null) goto L10;
            boolean r5 = true;
        L11:
            if (r5 == false) goto L4;
            r1.add(r3);
            goto L4
        L10:
            r5 = false;
            goto L11
        L13:
            ChannelPermissionModel.h(r8, r1);
        }
    }

    public ChannelPermissionModel(long r2, @NotNull com.yy.hiyo.channel.service.request.a r4, @NotNull com.yy.hiyo.channel.service.myjoin.g r5) {
        Intrinsics.checkNotNullParameter(r4, "requestManager");
        Intrinsics.checkNotNullParameter(r5, "myJoinedChannelModel");
        this.a = r2;
        this.b = r4;
        this.c = r5;
        com.yy.hiyo.channel.service.request.cinfo.b.A(this);
        this.d = new com.yy.hiyo.channel.service.config.a(r2);
        this.f = new ArrayList();
    }

    public static /* synthetic */ void b(ChannelPermissionModel r0) {
        q(r0);
    }

    public static final /* synthetic */ List c(ChannelPermissionModel r0) {
        return r0.f;
    }

    public static final /* synthetic */ ChannelPermissionData d(ChannelPermissionModel r0) {
        return r0.e;
    }

    public static final /* synthetic */ ChannelPermissionData e(ChannelPermissionModel r0) {
        return r0.o();
    }

    public static final /* synthetic */ com.yy.hiyo.channel.service.request.a f(ChannelPermissionModel r0) {
        return r0.b;
    }

    public static final /* synthetic */ void g(ChannelPermissionModel r0, ChannelPermissionData r1) {
        r0.r(r1);
    }

    public static final /* synthetic */ void h(ChannelPermissionModel r0, List r1) {
        r0.f = r1;
    }

    public static final /* synthetic */ void i(ChannelPermissionModel r0, ChannelPermissionData r1) {
        r0.e = r1;
    }

    private final void k(boolean r11, final com.yy.appbase.callback.b<Boolean> r12) {
        final com.yy.hiyo.channel.service.config.e r0 = new com.yy.hiyo.channel.service.config.e();
        Function0<Unit> r1 = new ChannelPermissionModel$canCreateGroup$checkAndPostAction$1(r0, r12);
        n(this, false, new b(r0, r1), r11, true, null, 16, null);
        this.c.f0(new c(r0, r1), r11);
    }

    public static /* synthetic */ void n(ChannelPermissionModel r7, boolean r8, com.yy.appbase.callback.b r9, boolean r10, boolean r11, String r12, int r13, Object r14) {
        if ((r13 & 1) == 0) goto L5;
        boolean r2 = false;
    L7:
        if ((r13 & 4) == 0) goto L9;
        boolean r4 = false;
    L11:
        if ((r13 & 8) == 0) goto L13;
        boolean r5 = false;
    L15:
        if ((r13 & 16) == 0) goto L17;
        r12 = "";
    L17:
        r7.m(r2, r9, r4, r5, r12);
        return;
    L13:
        r5 = r11;
        goto L15
    L9:
        r4 = r10;
        goto L11
    L5:
        r2 = r8;
        goto L7
    }

    @WorkerThread
    private final ChannelPermissionData o() {
        return this.d.a();
    }

    private static final void q(ChannelPermissionModel r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.s(false);
    }

    @WorkerThread
    private final void r(ChannelPermissionData r2) {
        this.d.c(r2);
    }

    @Override // com.yy.hiyo.channel.service.request.cinfo.b.o
    public void a(@Nullable ChannelInfo r3) {
        u.r(new com.yy.hiyo.channel.service.config.b(this), 2000);
    }

    @NotNull
    public final LiveData<y0<Boolean>> j(boolean r4) {
        t r0 = new t();
        this.f = r.B0(this.f, new WeakReference(r0));
        k(r4, new a(r0));
        return r0;
    }

    @NotNull
    public final LiveData<y0<ChannelPermissionData>> l(boolean r8, boolean r9, boolean r10, @Nullable String r11) {
        if (r9 == true) goto L6;
        ChannelPermissionData r0 = this.e;
        if (r0 == null) goto L6;
        com.yy.appbase.safelivedata.a r1 = com.yy.appbase.safelivedata.a.m.a(new y0(r0));
    L7:
        m(r8, new f(r1), r9, r10, r11);
        return r1;
    L6:
        r1 = new com.yy.appbase.safelivedata.a();
        goto L7
    }

    public final void m(boolean r8, @Nullable com.yy.appbase.callback.b<ChannelPermissionData> r9, boolean r10, boolean r11, @Nullable String r12) {
        if (r10 == false) goto L4;
    L7:
        Function2<Boolean, com.yy.appbase.callback.b<ChannelPermissionData>, ChannelPermissionModel$getPermission$callbackWrapperCreator$1.a> r3 = new ChannelPermissionModel$getPermission$callbackWrapperCreator$1(this);
        if (r10 == false) goto L11;
        this.b.F(r8, r3.invoke(Boolean.TRUE, r9), r12);
        return;
    L11:
        if (u.O() == false) goto L13;
        u.S(new d(this, r8, r3, r9, r12, r11));
        return;
    L13:
        ChannelPermissionData r13 = e(this);
        if (r13 == null) goto L18;
        r3.invoke(Boolean.FALSE, r9).a(r13, new Object[0]);
        if (r11 == false) goto L22;
        f(this).F(r8, r3.invoke(Boolean.TRUE, null), r12);
        return;
    L22:
        return;
    L18:
        f(this).F(r8, r3.invoke(Boolean.TRUE, r9), r12);
        Unit r14 = Unit.a;
        return;
    L4:
        if (this.e == null) goto L7;
        u.X(new e(r9, this), 0);
    }

    public final boolean p() {
        ArrayList<MyJoinChannelItem> r0 = this.c.f0(null, false);
        if (r0 != null) goto L5;
    L8:
        boolean r3 = true;
    L9:
        if (r3 == true) goto L33;
        Intrinsics.checkNotNullExpressionValue(r0, "groupSummary");
        if ((r0 instanceof Collection) == true) goto L13;
    L15:
        Iterator<T> r1 = r0.iterator();
        int r4 = 0;
    L17:
        if (r1.hasNext() == false) goto L34;
        MyJoinChannelItem r5 = (MyJoinChannelItem) r1.next();
        ChannelPluginData r6 = r5.mPluginData;
        if (r6 != null) goto L21;
    L23:
        boolean r7 = false;
    L24:
        if (r7 == true) goto L26;
    L28:
        boolean r8 = false;
    L29:
        if (r8 == false) goto L17;
        r4 = r4 + 1;
        if (r4 >= 0) goto L17;
        r.u();
        goto L17
    L26:
        if (r5.ownerUid != com.yy.appbase.account.b.n()) goto L28;
        r8 = true;
        goto L29
    L21:
        if (r6.mode != 1) goto L23;
        r7 = true;
    L34:
        if (r4 <= 0) goto L44;
        return true;
    L44:
        return false;
    L13:
        if (r0.isEmpty() == false) goto L15;
    L33:
        r4 = 0;
        goto L34
    L5:
        if (r0.isEmpty() == true) goto L8;
        r3 = false;
        goto L9
    }

    public final void s(boolean r2) {
        k(r2, new g(this));
    }
}
