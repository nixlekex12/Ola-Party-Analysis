package com.yy.hiyo.module.webbussiness.yy;

import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.webservice.IJsTitleBarAction;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.IJsParam;
import com.yy.webservice.webwindow.webview.WebBusinessHandlerCallback;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class YYSetNavigationBarJsEvent implements JsEvent {
    private IWebBusinessHandler a;
    private IJsEventCallback b;
    private NarBarParam c;
    private WebBusinessHandlerCallback d;

    @Keep
    class NarBarParam {
        BackBtn androidBackBtn;
        Item leftItem;
        Item rightItem;
        final /* synthetic */ YYSetNavigationBarJsEvent this$0;
        Title title;

        @Keep
        class BackBtn {
            int id;
            final /* synthetic */ NarBarParam this$1;

            BackBtn(NarBarParam r1) {
                this.this$1 = r1;
            }
        }

        @Keep
        class Item {
            boolean enabled;
            int id;
            final /* synthetic */ NarBarParam this$1;
            String title;

            Item(NarBarParam r1) {
                this.this$1 = r1;
            }
        }

        @Keep
        class Title {
            final /* synthetic */ NarBarParam this$1;
            String title;

            Title(NarBarParam r1) {
                this.this$1 = r1;
            }
        }

        NarBarParam(YYSetNavigationBarJsEvent r1) {
            this.this$0 = r1;
        }

        String getTitle() {
            Title r0 = this.title;
            if (r0 == null) goto L9;
            String r1 = r0.title;
            if (r1 != null) goto L8;
            return "";
        L8:
            return r1;
        L9:
            return "";
        }

        int interceptBack() {
            Item r0 = this.leftItem;
            int r1 = 0;
            if (r0 == null) goto L5;
            int r2 = (r0.enabled ? 1 : 0) | 0;
        L7:
            if (this.androidBackBtn == null) goto L10;
            r1 = 2;
        L10:
            return r2 | r1;
        L5:
            r2 = 0;
            goto L7
        }
    }

    class a implements Runnable {
        final /* synthetic */ IWebBusinessHandler a;
        final /* synthetic */ String b;
        final /* synthetic */ YYSetNavigationBarJsEvent c;

        a(YYSetNavigationBarJsEvent r1, IWebBusinessHandler r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            YYSetNavigationBarJsEvent.a(this.c, this.a, this.b);
        }
    }

    class b implements Runnable {
        final /* synthetic */ IJsTitleBarAction a;
        final /* synthetic */ NarBarParam b;
        final /* synthetic */ YYSetNavigationBarJsEvent c;

        b(YYSetNavigationBarJsEvent r1, IJsTitleBarAction r2, NarBarParam r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.setNavigationBarTitle(this.b.getTitle());
        }
    }

    class c implements IJsParam {
        final /* synthetic */ String a;
        final /* synthetic */ YYSetNavigationBarJsEvent b;

        c(YYSetNavigationBarJsEvent r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.webservice.event.parqam.IJsParam
        public String toJson() {
            return p1.p("{\"errorMsg\": %s}", new Object[]{this.a});
        }
    }

    class d extends WebBusinessHandlerCallback {
        final /* synthetic */ YYSetNavigationBarJsEvent a;

        class a implements IJsParam {
            final /* synthetic */ JSONObject a;
            final /* synthetic */ d b;

            a(d r1, JSONObject r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.webservice.event.parqam.IJsParam
            public String toJson() {
                return this.a.toString();
            }
        }

        d(YYSetNavigationBarJsEvent r1) {
            this.a = r1;
        }

        @Override // com.yy.webservice.webwindow.webview.WebBusinessHandlerCallback
        public void onInterceptBack(int r3) {
            if (YYSetNavigationBarJsEvent.b(this.a) != null) goto L5;
            return;
        L5:
            if (YYSetNavigationBarJsEvent.d(this.a) != null) goto L7;
            return;
        L7:
            if (YYSetNavigationBarJsEvent.f(this.a) == null) goto L28;
            int r0 = 0;
            if (r3 != 1) goto L14;
            if (YYSetNavigationBarJsEvent.f(this.a).leftItem == null) goto L18;
            r0 = YYSetNavigationBarJsEvent.f(this.a).leftItem.id;
        L18:
            JSONObject r4 = com.yy.base.utils.json.a.e();
            r4.put("id", r0);     // Catch: JSONException -> L21
            YYSetNavigationBarJsEvent.d(this.a).callJs(new a(this, r4));     // Catch: JSONException -> L21
            return;
        L21:
            e = move-exception;
            com.yy.base.logger.m.e("FTCustomerServiceBaseYYSetNavigationBarJsEvent", e);
            return;
        L14:
            if (r3 != 2) goto L18;
            if (YYSetNavigationBarJsEvent.f(this.a).androidBackBtn == null) goto L18;
            r0 = YYSetNavigationBarJsEvent.f(this.a).androidBackBtn.id;
            goto L18
        }

        @Override // com.yy.webservice.webwindow.webview.WebBusinessHandlerCallback
        public void onWebViewDestroy() {
            YYSetNavigationBarJsEvent.c(this.a, null);
            YYSetNavigationBarJsEvent.e(this.a, null);
            YYSetNavigationBarJsEvent.g(this.a, null);
        }
    }

    public YYSetNavigationBarJsEvent() {
        this.d = new d(this);
    }

    static /* synthetic */ void a(YYSetNavigationBarJsEvent r0, IWebBusinessHandler r1, String r2) {
        r0.j(r1, r2);
    }

    static /* synthetic */ IWebBusinessHandler b(YYSetNavigationBarJsEvent r0) {
        return r0.a;
    }

    static /* synthetic */ IWebBusinessHandler c(YYSetNavigationBarJsEvent r0, IWebBusinessHandler r1) {
        r0.a = r1;
        return r1;
    }

    static /* synthetic */ IJsEventCallback d(YYSetNavigationBarJsEvent r0) {
        return r0.b;
    }

    static /* synthetic */ IJsEventCallback e(YYSetNavigationBarJsEvent r0, IJsEventCallback r1) {
        r0.b = r1;
        return r1;
    }

    static /* synthetic */ NarBarParam f(YYSetNavigationBarJsEvent r0) {
        return r0.c;
    }

    static /* synthetic */ NarBarParam g(YYSetNavigationBarJsEvent r0, NarBarParam r1) {
        r0.c = r1;
        return r1;
    }

    private IJsParam h(String r2) {
        return new c(this, r2);
    }

    private void i(@NonNull IWebBusinessHandler r3, @NonNull NarBarParam r4) {
        this.c = r4;
        IJsTitleBarAction r0 = r3.getJsChangeTitleBarAction();
        if (r0 != null) goto L5;
    L7:
        r3.interceptBack(r4.interceptBack());
        return;
    L5:
        if (TextUtils.isEmpty(r4.getTitle()) == true) goto L7;
        u.W(new b(this, r0, r4));
        goto L7
    }

    private void j(@NonNull IWebBusinessHandler r3, @NonNull String r4) {
        NarBarParam r5 = (NarBarParam) com.yy.base.utils.json.a.j(r4, NarBarParam.class);     // Catch: Exception -> L11
        if (r5 != null) goto L9;
        IJsEventCallback r6 = this.b;     // Catch: Exception -> L11
        if (r6 == null) goto L17;
        r6.callJs(h("illegal param! "));     // Catch: Exception -> L11
        return;
    L17:
        return;
    L9:
        i(r3, r5);     // Catch: Exception -> L11
        return;
    L11:
        e = move-exception;
        com.yy.base.logger.m.e("FTCustomerServiceBaseYYSetNavigationBarJsEvent", e);
        IJsEventCallback r7 = this.b;
        if (r7 == null) goto L18;
        r7.callJs(h("illegal param! " + e.getMessage()));
        return;
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r4, @NonNull String r5, @Nullable IJsEventCallback r6) {
        com.yy.base.featurelog.d.b("FTCustomerServiceBase", "Js setNavigationBar and param: %s", new Object[]{r5});
        if (TextUtils.isEmpty(r5) == false) goto L7;
        if (r6 == null) goto L9;
        r6.callJs(h("illegal param"));
        return;
    L9:
        return;
    L7:
        this.a = r4;
        this.b = r6;
        r4.addWebViewListener(this.d);
        u.q(new a(this, r4, r5));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.m.d;
    }
}
