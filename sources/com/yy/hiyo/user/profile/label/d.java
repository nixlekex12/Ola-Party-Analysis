package com.yy.hiyo.user.profile.label;

import android.content.Context;
import android.os.Message;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.unifyconfig.config.data.ProfileLabel;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.a0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.user.profile.k2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.uinfo.api.uinfo.SetLabelRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class d extends com.yy.framework.core.k implements n.b {

    @Nullable
    private ProfileLabelWindow a;

    @Nullable
    private n b;

    @NotNull
    private ArrayList<Integer> c;

    @NotNull
    private ArrayList<ProfileLabel> d;
    private int f;

    public static final class a implements i.a {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.user.profile.label.i.a
        public void a(@NotNull List<? extends ProfileLabel> r2, @Nullable Map<String, Integer> r3) {
            Intrinsics.checkNotNullParameter(r2, "dataList");
            n r0 = d.uO(this.a);
            if (r0 == null) goto L5;
            r0.setCategoryList(r2);
        L5:
            n r4 = d.uO(this.a);
            if (r4 == null) goto L10;
            Intrinsics.f(r3, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.Int>{ kotlin.collections.TypeAliasesKt.HashMap<kotlin.String, kotlin.Int> }");
            r4.setMap((HashMap) r3);
            return;
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.k<SetLabelRes> {
        final /* synthetic */ ArrayList<ProfileLabel> g;
        final /* synthetic */ d h;
        final /* synthetic */ ArrayList<ProfileLabel> i;
        final /* synthetic */ ArrayList<Integer> j;

        b(ArrayList<ProfileLabel> r1, d r2, ArrayList<ProfileLabel> r3, ArrayList<Integer> r4) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
            this.j = r4;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((SetLabelRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
            ToastUtils.l(d.tO(this.h), R.string.login_save_profile_error);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((SetLabelRes) r1, r2, r4);
        }

        public void x(@NotNull SetLabelRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            super.w(r3, r4, r6);
            z.i().l(y.b(a0.C, this.g));
            ((com.yy.hiyo.user.base.a) this.h.getServiceManager().U(com.yy.hiyo.user.base.a.class)).OB(this.i);
            ((com.yy.hiyo.user.base.a) this.h.getServiceManager().U(com.yy.hiyo.user.base.a.class)).lx(this.j);
            d.wO(this.h).p(false, d.vO(this.h));
        }
    }

    public d(@Nullable com.yy.framework.core.m r1) {
        super(r1);
        this.c = new ArrayList();
        this.d = new ArrayList();
    }

    private final void showWindow() {
        if (this.a != null) goto L5;
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        this.a = new ProfileLabelWindow(r1, this, "ProfileLabelWindow");
    L5:
        this.mWindowMgr.q(this.a, false);
        ProfileLabelWindow r0 = this.a;
        if (r0 == null) goto L8;
        n r2 = r0.getProfileLabelView();
    L9:
        this.b = r2;
        if (r2 == null) goto L12;
        r2.setProfileLabelViewListener(this);
    L12:
        yO();
        return;
    L8:
        r2 = null;
        goto L9
    }

    public static final /* synthetic */ Context tO(d r0) {
        return r0.mContext;
    }

    public static final /* synthetic */ n uO(d r0) {
        return r0.b;
    }

    public static final /* synthetic */ ProfileLabelWindow vO(d r0) {
        return r0.a;
    }

    public static final /* synthetic */ com.yy.framework.core.ui.f wO(d r0) {
        return r0.mWindowMgr;
    }

    private final void xO(List<? extends ProfileLabel> r4) {
        i.a.h(r4, this.f, new a(this));
    }

    private final void yO() {
        this.c.clear();
        this.d.clear();
        ArrayList<ProfileLabel> r1 = ((com.yy.hiyo.user.base.a) getServiceManager().U(com.yy.hiyo.user.base.a.class)).Vt();
        boolean r2 = ((com.yy.hiyo.user.base.a) getServiceManager().U(com.yy.hiyo.user.base.a.class)).iw();
        if (r1.isEmpty() == false) goto L6;
        if (r2 == true) goto L6;
        xO(r.m());
        return;
    L6:
        this.c = ((com.yy.hiyo.user.base.a) getServiceManager().U(com.yy.hiyo.user.base.a.class)).getIds();
        this.d = r1;
        n r0 = this.b;
        if (r0 == null) goto L9;
        r0.setSelectedList(r1);
    L9:
        xO(r1);
    }

    @Override // com.yy.hiyo.user.profile.label.n.b
    public void B4(@NotNull ProfileLabel r3) {
        Intrinsics.checkNotNullParameter(r3, "profileLabel");
        this.c.add(Integer.valueOf(r3.getItemId()));
        this.d.add(r3);
        k2.b("lable_select_click");
    }

    @Override // com.yy.hiyo.user.profile.label.n.b
    public void ZG(@NotNull ProfileLabel r3) {
        Intrinsics.checkNotNullParameter(r3, "profileLabel");
        this.c.remove(Integer.valueOf(r3.getItemId()));
        this.d.remove(r3);
        k2.b("lable_delete_click");
    }

    @Override // com.yy.hiyo.user.profile.label.n.b
    public void f() {
        this.mWindowMgr.p(false, this.a);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r4) {
        super.handleMessage(r4);
        boolean r0 = false;
        if (r4 != null) goto L5;
    L7:
        if (r0 == false) goto L13;
        Object r5 = r4.obj;
        if ((r5 instanceof Integer) == false) goto L11;
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.Int");
        this.f = ((Integer) r5).intValue();
    L11:
        showWindow();
        return;
    L13:
        return;
    L5:
        if (r4.what != com.yy.hiyo.user.base.e.C) goto L7;
        r0 = true;
        goto L7
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        super.onWindowDetach(r1);
        ProfileLabelWindow r2 = this.a;
        if (r2 == null) goto L10;
        if (r2 == null) goto L8;
        RelativeLayout r3 = r2.getBarLayer();
        if (r3 == null) goto L8;
        r3.removeAllViews();
    L8:
        this.a = null;
        this.b = null;
        return;
    }

    @Override // com.yy.hiyo.user.profile.label.n.b
    public void wL() {
        ArrayList r0 = new ArrayList(this.c);
        n r2 = this.b;
        if (r2 == null) goto L5;
        ArrayList<ProfileLabel> r3 = r2.getMSelectedDataList();
    L6:
        ArrayList r1 = new ArrayList(r3);
        ArrayList r4 = new ArrayList(this.d);
        ((g0) ServiceManagerProxy.getService(g0.class)).Un(r0, new b(r1, this, r4, r0));
        return;
    L5:
        r3 = null;
        goto L6
    }
}
