package com.yy.hiyo.module.webbussiness.ui;

import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.appbase.ui.country.CountryHelper;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;

/* JADX INFO: loaded from: classes8.dex */
public class f0 implements JsEvent {
    private final com.yy.appbase.web.b a;

    class a implements com.yy.appbase.ui.country.d {
        final /* synthetic */ IJsEventCallback a;
        final /* synthetic */ f0 b;

        a(f0 r1, IJsEventCallback r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.ui.country.d
        public void c1(CountryHelper.CountryInfo r5) {
            f0.a(this.b, this.a, 1, "success", r5);
        }

        @Override // com.yy.appbase.ui.country.d
        public void m1() {
            f0.a(this.b, this.a, 2, "cancel", null);
        }
    }

    public f0(com.yy.appbase.web.b r1) {
        this.a = r1;
    }

    static /* synthetic */ void a(f0 r0, IJsEventCallback r1, int r2, String r3, CountryHelper.CountryInfo r4) {
        r0.b(r1, r2, r3, r4);
    }

    private void b(IJsEventCallback r4, int r5, String r6, CountryHelper.CountryInfo r7) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r7 == null) goto L6;
        String r8 = BaseJsParam.builder().put("countryName", r7.englishName).put("countryCode", r7.code).put("phoneCode", r7.numberCode).jsonData();
    L8:
        if (TextUtils.isEmpty(r8) == false) goto L10;
        BaseJsParam r9 = BaseJsParam.errorParam(r5, r6);
    L11:
        r4.callJs(r9);
        return;
    L10:
        r9 = BaseJsParam.codeParam(r5, r8);
        goto L11
    L6:
        r8 = "";
        goto L8
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r2, @NonNull String r3, @Nullable IJsEventCallback r4) {
        if (r4 != null) goto L4;
        com.yy.base.logger.m.d("SelectCountryJsEvent", "callback is null", new Object[0]);
    L4:
        Message r5 = Message.obtain();
        r5.what = com.yy.appbase.a.k;
        r5.obj = new a(this, r4);
        this.a.yl(r5);
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.j.f;
    }
}
