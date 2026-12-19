package com.yy.hiyo.user.profile.sevice;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.widget.DatePicker;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.ui.dialog.j0;
import com.yy.appbase.ui.dialog.q;
import com.yy.appbase.util.g;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.m;
import com.yy.base.utils.x0;
import com.yy.framework.core.e;
import com.yy.framework.core.t;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.user.base.moduledata.UserProfileData;
import com.yy.hiyo.user.profile.k2;
import com.yy.hiyo.user.profile.sevice.request.AlbumRequest;
import com.yy.hiyo.user.profile.sevice.request.RequestStatus;
import com.yy.hiyo.user.profile.sevice.request.RequestType;
import com.yy.weight.extensions.k;
import java.util.HashMap;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ProfileService implements com.yy.hiyo.user.base.service.a, t {

    @NotNull
    private final Object a;
    private final long b;

    @NotNull
    private final HashMap<Long, UserProfileData> c;

    @NotNull
    private final HashMap<Long, com.yy.hiyo.user.profile.sevice.request.a> d;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;
        public static final /* synthetic */ int[] b = null;

        static {
            int[] r0 = new int[RequestType.values().length];
            r0[RequestType.ALBUM.ordinal()] = 1;     // Catch: NoSuchFieldError -> L13
        L19:
            r0[RequestType.POST.ordinal()] = 2;     // Catch: NoSuchFieldError -> L14
        L6:
            a = r0;
            int[] r1 = new int[RequestStatus.values().length];
            r1[RequestStatus.NONE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L15
        L29:
            r1[RequestStatus.FAILURE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L16
        L23:
            r1[RequestStatus.RUNNING.ordinal()] = 3;     // Catch: NoSuchFieldError -> L17
        L25:
            r1[RequestStatus.SUCCESS.ordinal()] = 4;     // Catch: NoSuchFieldError -> L18
        L11:
            b = r1;
        }
    }

    public static final class b implements j0.a {
        final /* synthetic */ com.yy.hiyo.user.base.basic.d a;

        b(com.yy.hiyo.user.base.basic.d r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.j0.a
        public void onCancel() {
            this.a.a(null);
        }

        @Override // android.app.DatePickerDialog.OnDateSetListener
        public void onDateSet(@NotNull DatePicker r2, int r3, int r4, int r5) {
            Intrinsics.checkNotNullParameter(r2, "view");
            String r6 = com.yy.appbase.util.a.b(r3, r4, r5);
            Intrinsics.checkNotNullExpressionValue(r6, "getBirthdayString(year, month, dayOfMonth)");
            this.a.b(r6, null);
        }
    }

    public ProfileService() {
        this.a = new Object();
        this.b = 3000;
        this.c = new HashMap();
        this.d = new HashMap();
        z.i().p(e.r, this);
    }

    public static /* synthetic */ void b(com.yy.hiyo.user.base.basic.d r0, DialogInterface r1, int r2) {
        t(r0, r1, r2);
    }

    public static /* synthetic */ void c(q.a r0, Activity r1, com.yy.hiyo.user.base.basic.d r2, DialogInterface r3, int r4) {
        s(r0, r1, r2, r3, r4);
    }

    public static final /* synthetic */ void d(ProfileService r0) {
        r0.resetData();
    }

    private final void e(com.yy.hiyo.user.profile.sevice.request.a r5) {
        this.d.remove(Long.valueOf(l(r5.f(), r5.c())));
        RequestType r0 = r5.c();
        int r1 = a.a[r0.ordinal()];
        if (r1 != 1) goto L5;
        com.yy.hiyo.user.profile.sevice.request.a r2 = new AlbumRequest(r5.f());
    L10:
        this.d.put(Long.valueOf(l(r2.f(), r2.c())), r2);
        r2.h();
        return;
    L5:
        if (r1 != 2) goto L8;
        r2 = new com.yy.hiyo.user.profile.sevice.request.b(r5.f());
        goto L10
    L8:
        throw new NoWhenBranchMatchedException();
    }

    private final com.yy.hiyo.user.profile.sevice.request.a i(long r5, RequestType r7) {
        Object r0 = this.a;
        monitor-enter(r0);
        long r1 = l(r5, r7);     // Catch: Throwable -> L20
        int r8 = a.a[r7.ordinal()];     // Catch: Throwable -> L20
        if (r8 != 1) goto L7;
        HashMap<Long, com.yy.hiyo.user.profile.sevice.request.a> r9 = this.d;     // Catch: Throwable -> L20
        Long r2 = Long.valueOf(r1);     // Catch: Throwable -> L20
        com.yy.hiyo.user.profile.sevice.request.a r3 = r9.get(r2);     // Catch: Throwable -> L20
        if (r3 == null) goto L16;
    L11:
        com.yy.hiyo.user.profile.sevice.request.a r4 = r3;     // Catch: Throwable -> L20
        monitor-exit(r0);
        return r4;
    L16:
        r3 = new AlbumRequest(r5);     // Catch: Throwable -> L20
        r9.put(r2, r3);     // Catch: Throwable -> L20
        goto L11
    L7:
        if (r8 != 2) goto L13;
        HashMap<Long, com.yy.hiyo.user.profile.sevice.request.a> r10 = this.d;     // Catch: Throwable -> L20
        Long r6 = Long.valueOf(r1);     // Catch: Throwable -> L20
        r3 = r10.get(r6);     // Catch: Throwable -> L20
        if (r3 != null) goto L11;
        r3 = new com.yy.hiyo.user.profile.sevice.request.b(r5);     // Catch: Throwable -> L20
        r10.put(r6, r3);     // Catch: Throwable -> L20
        goto L11
    L13:
        throw new NoWhenBranchMatchedException();     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        throw th;
    }

    private final long l(long r3, RequestType r5) {
        return r3 + ((long) r5.ordinal());
    }

    private final void n(com.yy.hiyo.user.profile.sevice.request.a r4) {
        RequestStatus r0 = r4.d();
        int r1 = a.b[r0.ordinal()];
        if (r1 != 1) goto L5;
        r4.h();
        return;
    L5:
        if (r1 != 2) goto L7;
    L17:
        e(r4);
        return;
    L7:
        if (r1 == 3) goto L15;
        if (r1 == 4) goto L12;
        return;
    L12:
        if (p(r4) == true) goto L17;
        return;
    L15:
        if (q(r4) == false) goto L21;
        r4.i(true);
        goto L17
    }

    private final boolean p(com.yy.hiyo.user.profile.sevice.request.a r5) {
        if ((System.currentTimeMillis() - r5.a()) <= this.b) goto L5;
        return true;
    L5:
        return false;
    }

    private final boolean q(com.yy.hiyo.user.profile.sevice.request.a r5) {
        if ((System.currentTimeMillis() - r5.b()) <= r5.e()) goto L5;
        return true;
    L5:
        return false;
    }

    private final void resetData() {
        Object r0 = this.a;
        monitor-enter(r0);
        this.c.clear();     // Catch: Throwable -> L7
        this.d.clear();     // Catch: Throwable -> L7
        Unit r1 = Unit.a;     // Catch: Throwable -> L7
        monitor-exit(r0);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private static final void s(q.a r0, Activity r1, com.yy.hiyo.user.base.basic.d r2, DialogInterface r3, int r4) {
        Intrinsics.checkNotNullParameter(r0, "$builder");
        Intrinsics.checkNotNullParameter(r2, "$callback");
        k2.i(4);
        if (m.a(r0.f()) == false) goto L5;
        ToastUtils.q(r1, x0.k(R.string.toast_after_now), 0);
        r3.dismiss();
        return;
    L5:
        String r5 = r0.f();
        Intrinsics.checkNotNullExpressionValue(r5, "builder.str");
        r2.b(r5, (Dialog) r3);
    }

    private static final void t(com.yy.hiyo.user.base.basic.d r0, DialogInterface r1, int r2) {
        Intrinsics.checkNotNullParameter(r0, "$callback");
        r0.a((Dialog) r1);
    }

    @Override // com.yy.hiyo.user.base.service.a
    public void Aq(@NotNull final com.yy.hiyo.user.base.basic.d r5) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        final Activity r0 = com.yy.base.startup.a.g().h();
        if (g.a().b() == false) goto L5;
        final q.a r1 = new q.a(r0);
        r1.k(new c(r1, r0, r5));
        r1.i(new d(r5));
        r1.h(com.yy.appbase.data.c.a());
        q r6 = r1.d();
        Intrinsics.checkNotNullExpressionValue(r6, "builder.create()");
        r6.show();
        return;
    L5:
        j0 r2 = new j0(r0, 3, new b(r5));
        r2.j(com.yy.appbase.data.c.a());
        r2.e().setMaxDate(System.currentTimeMillis());
        r2.show();
    }

    @Override // com.yy.hiyo.user.base.service.a
    @NotNull
    public UserProfileData YL(long r3) {
        Object r0 = this.a;
        monitor-enter(r0);
        HashMap<Long, UserProfileData> r1 = this.c;     // Catch: Throwable -> L10
        Long r4 = Long.valueOf(r3);     // Catch: Throwable -> L10
        UserProfileData r5 = r1.get(r4);     // Catch: Throwable -> L10
        if (r5 != null) goto L7;
        r5 = new UserProfileData();     // Catch: Throwable -> L10
        r1.put(r4, r5);     // Catch: Throwable -> L10
    L7:
        UserProfileData r6 = r5;     // Catch: Throwable -> L10
        monitor-exit(r0);
        return r6;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.user.base.service.a
    public void Yt(long r4) {
        Object r0 = this.a;
        monitor-enter(r0);
        List<String> r1 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r4).album;     // Catch: Throwable -> L14
        if (r1 != null) goto L8;
        r1 = r.m();     // Catch: Throwable -> L14
    L8:
        if (r1.isEmpty() == true) goto L11;
        r1 = r.P(r1);     // Catch: Throwable -> L14
    L11:
        YL(r4).getAlbumList().d(r1);     // Catch: Throwable -> L14
        Unit r5 = Unit.a;     // Catch: Throwable -> L14
        monitor-exit(r0);
        return;
    L14:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.user.base.service.a
    public void bg(long r4) {
        if (r4 <= 0) goto L6;
        f(r4);
        h(r4);
        return;
    }

    public void f(long r3) {
        Object r0 = this.a;
        monitor-enter(r0);
        n(i(r3, RequestType.ALBUM));     // Catch: Throwable -> L7
        Unit r4 = Unit.a;     // Catch: Throwable -> L7
        monitor-exit(r0);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void h(long r3) {
        Object r0 = this.a;
        monitor-enter(r0);
        n(i(r3, RequestType.POST));     // Catch: Throwable -> L7
        Unit r4 = Unit.a;     // Catch: Throwable -> L7
        monitor-exit(r0);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r2) {
        if (r2 == null) goto L4;
        Integer r3 = Integer.valueOf(r2.a);
    L5:
        int r0 = e.r;
        if (r3 != null) goto L9;
        return;
    L9:
        if (r3.intValue() != r0) goto L12;
        k.w(this, new AnonymousClass1(this));
        return;
    L12:
        return;
    L4:
        r3 = null;
        goto L5
    }

    @Override // com.yy.hiyo.user.base.service.a
    @NotNull
    public f rM(@NotNull com.yy.hiyo.user.base.basic.e r2, @NotNull h r3, @Nullable Integer r4) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        Intrinsics.checkNotNullParameter(r3, "dialogLinkManager");
        return new com.yy.hiyo.user.profile.edit.h(r2, r3, r4);
    }
}
