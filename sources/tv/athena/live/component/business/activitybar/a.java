package tv.athena.live.component.business.activitybar;

import android.text.TextUtils;
import androidx.lifecycle.n;
import androidx.lifecycle.t;
import androidx.lifecycle.u;
import com.google.protobuf.nano.h;
import com.huawei.hms.framework.common.ContainerUtils;
import com.yy.liveplatform.proto.nano.LpfActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.api.activitybar.ActivityBarApi;
import tv.athena.live.api.activitybar.bean.ActivityBarConfig;
import tv.athena.live.api.activitybar.bean.BroadcastData;
import tv.athena.live.api.activitybar.bean.EntryData;
import tv.athena.live.base.manager.d;
import tv.athena.live.utils.r;
import tv.athena.service.api.IMessageCallback;
import tv.athena.service.api.MessageResponse;
import tv.athena.service.api.ServiceFailResult;

/* JADX INFO: loaded from: classes12.dex */
class a implements ActivityBarApi {
    private b a;
    private tv.athena.live.component.business.activitybar.repository.b b;
    private String c;
    private d d;
    private t<Boolean> e;
    private t<BroadcastData> f;
    private EntryData g;
    private BroadcastData h;
    private List<u<BroadcastData>> i;

    /* JADX INFO: renamed from: tv.athena.live.component.business.activitybar.a$a, reason: collision with other inner class name */
    class C2848a implements IMessageCallback<LpfActivity.IfActivityWindowPresentResp> {
        final /* synthetic */ ActivityBarConfig a;
        final /* synthetic */ a b;

        C2848a(a r1, ActivityBarConfig r2) {
            this.b = r1;
            this.a = r2;
        }

        @NotNull
        public LpfActivity.IfActivityWindowPresentResp a() {
            return new LpfActivity.IfActivityWindowPresentResp();
        }

        @Override // tv.athena.service.api.IMessageCallback
        @NotNull
        public /* bridge */ /* synthetic */ h get() {
            return a();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageFail(@NotNull ServiceFailResult r1, @Nullable Exception r2) {
            a.d(this.b, null);
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageSuccess(@NotNull MessageResponse<LpfActivity.IfActivityWindowPresentResp> r4) {
            LpfActivity.IfActivityWindowPresentResp r5 = (LpfActivity.IfActivityWindowPresentResp) r4.getMessage();     // Catch: Exception -> L10
            tv.athena.live.utils.a.c("ActivityBarApiImpl", r5.toString());     // Catch: Exception -> L10
            a.b(this.b, r5.showUrl);     // Catch: Exception -> L10
            if (a.c(this.b) != null) goto L5;
            a.d(this.b, new EntryData());     // Catch: Exception -> L10
        L5:
            a.c(this.b).setShowUrl(a.a(this.b));     // Catch: Exception -> L10
            a.c(this.b).setActivityInfos(r5.activityInfos);     // Catch: Exception -> L10
            a.c(this.b).setIfPresent(r5.ifPresent);     // Catch: Exception -> L10
            a.e(this.b).q(Boolean.valueOf(r5.ifPresent));     // Catch: Exception -> L10
            String r0 = this.b.i();     // Catch: Exception -> L10
            if (r5.code != 0) goto L15;
            if (r0 == null) goto L16;
            a.f(this.b).p(this.a, r0, a.c(this.b));     // Catch: Exception -> L10
            return;
        L16:
            return;
        L15:
            return;
        L10:
            e = move-exception;
            e.printStackTrace();
        }
    }

    a() {
        this.b = new tv.athena.live.component.business.activitybar.repository.a();
        this.e = new r();
        this.f = new r();
        this.i = new ArrayList();
    }

    static /* synthetic */ String a(a r0) {
        return r0.c;
    }

    static /* synthetic */ String b(a r0, String r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ EntryData c(a r0) {
        return r0.g;
    }

    static /* synthetic */ EntryData d(a r0, EntryData r1) {
        r0.g = r1;
        return r1;
    }

    static /* synthetic */ t e(a r0) {
        return r0.e;
    }

    static /* synthetic */ b f(a r0) {
        return r0.a;
    }

    private void j(ActivityBarConfig r2) {
        if (r2 == null) goto L7;
        b r0 = this.a;
        if (r0 == null) goto L8;
        r0.o(r2.getId());
        return;
    L8:
        return;
    }

    @Override // tv.athena.live.api.activitybar.ActivityBarApi
    public void closePopView() {
        b r0 = this.a;
        if (r0 == null) goto L6;
        r0.g();
        return;
    }

    public void g(b r1) {
        this.a = r1;
    }

    @Override // tv.athena.live.api.activitybar.ActivityBarApi, tv.athena.live.base.arch.b
    public Class<? extends tv.athena.live.base.arch.b> getApiKey() {
        return ActivityBarApi.class;
    }

    @Override // tv.athena.live.api.activitybar.ActivityBarApi
    public EntryData getEntryData() {
        return this.g;
    }

    public void h() {
        List<u<BroadcastData>> r0 = this.i;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.size() <= 0) goto L14;
        Iterator<u<BroadcastData>> r1 = this.i.iterator();
    L8:
        if (r1.hasNext() == false) goto L10;
        u<BroadcastData> r2 = r1.next();
        this.f.o(r2);
        goto L8
    L10:
        this.i.clear();
        return;
    }

    public String i() {
        String r1 = this.c;     // Catch: Exception -> L12
        tv.athena.live.base.manager.a r2 = this.d.b();     // Catch: Exception -> L12
        if (TextUtils.isEmpty(r1) == true) goto L11;
        String r3 = "sid=" + r2.d() + "&ownerId=" + r2.c() + "&isLivingAnchor=0&userId=" + r2.b();     // Catch: Exception -> L12
        if (r1.contains("?") == false) goto L10;
        return r1 + ContainerUtils.FIELD_DELIMITER + r3;
    L10:
        return r1 + "?" + r3;
    L11:
        return r1;
    L12:
        e = move-exception;
        e.printStackTrace();
        return null;
    }

    public void k(String r2, String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        return;
    L6:
        if (this.h != null) goto L8;
        this.h = new BroadcastData();
    L8:
        this.h.setUrl(r2);
        this.h.setData(r3);
        tv.athena.core.sly.a.a.a(this.h);
        this.f.q(this.h);
    }

    public void l(d r1) {
        this.d = r1;
    }

    @Override // tv.athena.live.api.activitybar.ActivityBarApi
    public void loadJavascript(String r2) {
        b r0 = this.a;
        if (r0 == null) goto L6;
        r0.k(r2);
        return;
    }

    @Override // tv.athena.live.api.activitybar.ActivityBarApi
    public void observeBroadcastData(n r2, u<BroadcastData> r3) {
        this.i.add(r3);
        this.f.j(r2, r3);
    }

    @Override // tv.athena.live.api.activitybar.ActivityBarApi
    public void removeObserver(u<BroadcastData> r2) {
        this.i.remove(r2);
        this.f.o(r2);
    }

    @Override // tv.athena.live.api.activitybar.ActivityBarApi
    public void show(ActivityBarConfig r6) {
        j(r6);
        b r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.j() == false) goto L9;
        this.b.a(this.d.b().d().longValue(), false, new C2848a(this, r6));
        return;
    }

    @Override // tv.athena.live.api.activitybar.ActivityBarApi
    public void showPopView(String r2, String r3) {
        b r0 = this.a;
        if (r0 == null) goto L6;
        r0.q(r2, r3);
        return;
    }
}
