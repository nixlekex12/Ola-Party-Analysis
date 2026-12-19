package com.yy.hiyo.channel.component.setting.manager;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.component.setting.callback.y;
import com.yy.hiyo.channel.component.setting.page.z3;
import com.yy.hiyo.channel.component.setting.window.AddChannelMasterListWindow;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ChannelRoleListManager {

    @NotNull
    private final String a;

    @NotNull
    private final kotlin.j b;
    private int c;

    public static final class a implements com.yy.hiyo.channel.component.setting.viewmodel.j.a<List<? extends com.yy.hiyo.channel.component.setting.data.i>> {
        final /* synthetic */ ChannelRoleListManager a;
        final /* synthetic */ z3 b;
        final /* synthetic */ int c;

        a(ChannelRoleListManager r1, z3 r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.channel.component.setting.viewmodel.j.a
        public /* bridge */ /* synthetic */ void a(List<? extends com.yy.hiyo.channel.component.setting.data.i> r1, long r2) {
            c(r1, r2);
        }

        @Override // com.yy.hiyo.channel.component.setting.viewmodel.j.a
        public void b(@NotNull HashMap<Long, Boolean> r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            z3 r0 = this.b;
            if (r0 == null) goto L6;
            r0.Uc(r2);
            return;
        }

        public void c(@NotNull List<com.yy.hiyo.channel.component.setting.data.i> r5, long r6) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
            if (ChannelRoleListManager.b(this.a) == 0) goto L5;
            ChannelRoleListManager r0 = this.a;
            ChannelRoleListManager.c(r0, ChannelRoleListManager.b(r0) + r5.size());
            z3 r1 = this.b;
            if (r1 == null) goto L16;
            r1.Bc(r5, this.c);
        L16:
            if (ChannelRoleListManager.b(this.a) < r6) goto L21;
            z3 r7 = this.b;
            if (r7 == null) goto L22;
            r7.xc();
            return;
        L22:
            return;
        L21:
            return;
        L5:
            if (r5.isEmpty() == false) goto L9;
            z3 r8 = this.b;
            if (r8 == null) goto L16;
            z3.Sc(r8, x0.k(R.string.title_no_channel_member), 0, 2, null);
            goto L16
        L9:
            ChannelRoleListManager r2 = this.a;
            ChannelRoleListManager.c(r2, ChannelRoleListManager.b(r2) + r5.size());
            z3 r3 = this.b;
            if (r3 == null) goto L16;
            r3.Ic(r5, this.c);
            goto L16
        }
    }

    public static final class b implements com.yy.hiyo.channel.component.setting.viewmodel.j.a<List<? extends com.yy.hiyo.channel.component.setting.data.i>> {
        final /* synthetic */ y a;
        final /* synthetic */ ChannelRoleListManager b;
        final /* synthetic */ String c;
        final /* synthetic */ z3 d;
        final /* synthetic */ int e;

        b(y r1, ChannelRoleListManager r2, String r3, z3 r4, int r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
        }

        @Override // com.yy.hiyo.channel.component.setting.viewmodel.j.a
        public /* bridge */ /* synthetic */ void a(List<? extends com.yy.hiyo.channel.component.setting.data.i> r1, long r2) {
            c(r1, r2);
        }

        @Override // com.yy.hiyo.channel.component.setting.viewmodel.j.a
        public void b(@NotNull HashMap<Long, Boolean> r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            z3 r0 = this.d;
            if (r0 == null) goto L6;
            r0.Uc(r2);
            return;
        }

        public void c(@NotNull List<com.yy.hiyo.channel.component.setting.data.i> r1, long r2) {
            Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.DATA);
            y r3 = this.a;
            if (r3 == null) goto L7;
            z3 r4 = r3.getPage();
            if (r4 == null) goto L7;
            r4.hideNoData();
        L7:
            List<com.yy.hiyo.channel.component.setting.data.i> r5 = this.b.h(r1, this.c);
            if (r5.isEmpty() == false) goto L19;
            y r6 = this.a;
            if (r6 == null) goto L14;
            z3 r7 = r6.getPage();
            if (r7 == null) goto L14;
            r7.uc();
        L14:
            y r8 = this.a;
            if (r8 == null) goto L26;
            z3 r9 = r8.getPage();
            if (r9 == null) goto L27;
            r9.Oc(x0.k(R.string.no_search_result), 0);
            return;
        L27:
            return;
        L26:
            return;
        L19:
            z3 r10 = this.d;
            if (r10 == null) goto L22;
            r10.Ic(r5, this.e);
        L22:
            z3 r11 = this.d;
            if (r11 == null) goto L29;
            r11.xc();
            return;
        }
    }

    public ChannelRoleListManager(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
        this.a = r2;
        this.b = kotlin.k.b(new ChannelRoleListManager$memberViewModel$2(this));
    }

    public static final /* synthetic */ String a(ChannelRoleListManager r0) {
        return r0.a;
    }

    public static final /* synthetic */ int b(ChannelRoleListManager r0) {
        return r0.c;
    }

    public static final /* synthetic */ void c(ChannelRoleListManager r0, int r1) {
        r0.c = r1;
    }

    private final com.yy.hiyo.channel.component.setting.viewmodel.j f() {
        return (com.yy.hiyo.channel.component.setting.viewmodel.j) this.b.getValue();
    }

    public final void d(int r8, int r9, @Nullable y r10) {
        if (r10 == null) goto L4;
        z3 r11 = r10.getPage();
    L5:
        int r0 = 1;
        if (r9 != 1) goto L8;
        r0 = 9;
    L8:
        f().l(r8, 20, this.c, true, new a(this, r11, r0));
        return;
    L4:
        r11 = null;
        goto L5
    }

    public final void e(int r13, @Nullable y r14, @NotNull String r15) {
        Intrinsics.checkNotNullParameter(r15, "searchKey");
        if (r14 == null) goto L5;
        z3 r0 = r14.getPage();
    L6:
        z3 r4 = r0;
        if ((r14 instanceof AddChannelMasterListWindow) == false) goto L9;
        int r5 = 9;
    L10:
        f().l(r13, Integer.MAX_VALUE, 0, false, new b(r14, this, r15, r4, r5));
        return;
    L9:
        r5 = 1;
        goto L10
    L5:
        r0 = null;
        goto L6
    }

    public final void g() {
        this.c = 0;
    }

    @NotNull
    public final List<com.yy.hiyo.channel.component.setting.data.i> h(@NotNull List<com.yy.hiyo.channel.component.setting.data.i> r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r7, "searchKey");
        ArrayList r0 = new ArrayList();
        Iterator<T> r8 = r6.iterator();
    L4:
        if (r8.hasNext() == false) goto L16;
        com.yy.hiyo.channel.component.setting.data.i r1 = (com.yy.hiyo.channel.component.setting.data.i) r8.next();
        UserInfoKS r2 = r1.c().c();
        if (r2 == null) goto L8;
        String r3 = r2.nick;
    L9:
        boolean r4 = false;
        if (r3 != null) goto L12;
    L14:
        if (r4 == false) goto L4;
        r0.add(r1);
        goto L4
    L12:
        if (kotlin.text.h.S(r3, r7, true) != true) goto L14;
        r4 = true;
        goto L14
    L8:
        r3 = null;
        goto L9
    L16:
        return r0;
    }
}
