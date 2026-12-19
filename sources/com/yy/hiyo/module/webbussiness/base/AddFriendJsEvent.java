package com.yy.hiyo.module.webbussiness.base;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.thirdreport.ThirdTrackEvent;
import com.yy.base.utils.DontProguardClass;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import kotlin.Unit;
import net.ihago.room.srv.follow.EPath;

/* JADX INFO: loaded from: classes8.dex */
public class AddFriendJsEvent implements JsEvent {
    private AddFriendParam a;
    private IJsEventCallback b;

    @DontProguardClass
    static class AddFriendParam {
        long uid;

        AddFriendParam() {
        }
    }

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ IJsEventCallback b;
        final /* synthetic */ AddFriendJsEvent c;

        a(AddFriendJsEvent r1, String r2, IJsEventCallback r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            AddFriendJsEvent.c(this.c, this.a, this.b);
        }
    }

    public AddFriendJsEvent() {
    }

    public static /* synthetic */ Unit a(AddFriendJsEvent r0, IJsEventCallback r1, RelationInfo r2) {
        return r0.e(r1, r2);
    }

    public static /* synthetic */ Unit b(IJsEventCallback r0, Long r1, String r2) {
        return f(r0, r1, r2);
    }

    static /* synthetic */ void c(AddFriendJsEvent r0, String r1, IJsEventCallback r2) {
        r0.d(r1, r2);
    }

    private void d(@NonNull String r7, @Nullable final IJsEventCallback r8) {
        this.b = r8;
        AddFriendParam r9 = (AddFriendParam) com.yy.base.utils.json.a.j(r7, AddFriendParam.class);
        this.a = r9;
        if (r9 != null) goto L8;
        BaseJsParam r10 = BaseJsParam.errorParam(0, "paramJson is not right");
        if (r8 == null) goto L10;
        r8.callJs(r10);
        return;
    L10:
        return;
    L8:
        ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.c().U(com.yy.hiyo.relation.base.a.class)).Bd(this.a.uid, EPath.PATH_OLD_FRIENDS.getValue(), new b(this, r8), new c(r8));
        g(this.a.uid);
        h();
    }

    private /* synthetic */ Unit e(IJsEventCallback r3, RelationInfo r4) {
        BaseJsParam.DataBuilder r5 = BaseJsParam.builder();
        AddFriendParam r0 = this.a;
        if (r0 == null) goto L5;
        r5.put("uid", Long.valueOf(r0.uid));
    L5:
        if (r3 == null) goto L8;
        r3.callJs(r5.build());
    L8:
        return Unit.a;
    }

    private static /* synthetic */ Unit f(IJsEventCallback r1, Long r2, String r3) {
        BaseJsParam r4 = BaseJsParam.errorParam(0, "add friend fail,http code" + r2);
        if (r1 == null) goto L6;
        r1.callJs(r4);
    L6:
        return Unit.a;
    }

    private void g(long r4) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "follow_click").p("follow_uid", r4 + "").p("follow_enter_type", "46"));
    }

    private void h() {
        com.yy.appbase.thirdreport.h.a.f(new ThirdTrackEvent().a("add_friend"));
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r3, @NonNull String r4, @Nullable IJsEventCallback r5) {
        if (TextUtils.isEmpty(r4) == false) goto L8;
        com.yy.base.logger.m.d("AddFriendJsEvent", "param is empty", new Object[0]);
        if (r5 == null) goto L10;
        r5.callJs(BaseJsParam.errorParam(0, "paramJson is null"));
        return;
    L10:
        return;
    L8:
        com.yy.base.taskexecutor.u.q(new a(this, r4, r5));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.c.w;
    }
}
