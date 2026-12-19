package com.yy.hiyo.module.webbussiness.base;

import android.content.Context;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.utils.ToastUtils;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;

/* JADX INFO: loaded from: classes8.dex */
public class e implements JsEvent {
    public e() {
    }

    public static /* synthetic */ void a(IWebBusinessHandler r0, IJsEventCallback r1, int r2) {
        b(r0, r1, r2);
    }

    private static /* synthetic */ void b(IWebBusinessHandler r5, IJsEventCallback r6, int r7) {
        com.yy.base.logger.m.l("AddWhatsAppStickersEven", "installStickerCallback code: %s", new Object[]{Integer.valueOf(r7)});
        if (r7 != 1) goto L5;
        BaseJsParam r8 = BaseJsParam.codeParam(1, "");
    L10:
        r6.callJs(r8);
        return;
    L5:
        BaseJsParam r0 = BaseJsParam.errorParam(0, "");
        Context r9 = r5.getContext();
        if (r7 != 2) goto L8;
        int r10 = R.string.tips_add_whatsapp_sticker_not_install;
    L9:
        ToastUtils.m(r9, r10, 0);
        r8 = r0;
        goto L10
    L8:
        r10 = R.string.tips_add_whatsapp_sticker_failed;
        goto L9
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull final IWebBusinessHandler r5, @NonNull String r6, @Nullable final IJsEventCallback r7) {
        if (r7 != null) goto L7;
        com.yy.base.logger.m.d("AddWhatsAppStickersEven", "callback is null!!!!!", new Object[0]);
        ToastUtils.m(r5.getContext(), R.string.tips_add_whatsapp_sticker_failed, 0);
        return;
    L7:
        if (com.yy.base.utils.r.e(r6) == false) goto L10;
        com.yy.base.logger.m.d("AddWhatsAppStickersEven", "paramJson is empty", new Object[0]);
        r7.callJs(BaseJsParam.errorParam(0, "paramJson is empty"));
        ToastUtils.m(r5.getContext(), R.string.tips_add_whatsapp_sticker_failed, 0);
        return;
    L10:
        com.yy.hiyo.mixmodule.base.whatsappsticker.bean.c r8 = new com.yy.hiyo.mixmodule.base.whatsappsticker.bean.c(r6, new d(r5, r7));
        Message r9 = Message.obtain();
        r9.what = com.yy.hiyo.mixmodule.base.whatsappsticker.a.a;
        r9.obj = r8;
        com.yy.framework.core.v.r().v(r9);
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.c.y;
    }
}
