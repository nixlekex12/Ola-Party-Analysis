package com.tradplus.crosspro.manager;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.tradplus.ads.base.common.TPDataManager;
import com.tradplus.ads.base.common.TPTaskManager;
import com.tradplus.ads.base.network.BaseHttpRequest;
import com.tradplus.ads.base.network.TPRequestManager;
import com.tradplus.ads.base.network.response.CPAdResponse;
import com.tradplus.ads.common.serialization.JSON;
import com.tradplus.ads.common.util.LogUtil;
import com.tradplus.ads.pushcenter.event.EventSendMessageUtil;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class CPAdConfigController {
    private static Map<String, CPAdResponse> cpAdResponseMap;
    private CPAdResponse cpAdResponse;
    private OnConfigListener onConfigListener;

    public interface OnConfigListener {
        void onError(int r1, String r2);

        void onSuccess(String r1);
    }

    class a implements Runnable {
        final /* synthetic */ Context a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ String f;
        final /* synthetic */ int g;
        final /* synthetic */ int h;
        final /* synthetic */ CPAdConfigController i;

        a(CPAdConfigController r1, Context r2, String r3, String r4, String r5, String r6, int r7, int r8) {
            this.i = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = r6;
            this.g = r7;
            this.h = r8;
        }

        @Override // java.lang.Runnable
        public void run() {
            CPAdConfigController.access$000(this.i, this.a, this.b, this.c, this.d, this.f, this.g, this.h);
        }
    }

    class b implements BaseHttpRequest.OnHttpLoaderListener<CPAdResponse> {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ Context c;
        final /* synthetic */ String d;
        final /* synthetic */ int e;
        final /* synthetic */ CPAdConfigController f;

        b(CPAdConfigController r1, String r2, String r3, Context r4, String r5, int r6) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
        }

        public void a(CPAdResponse r5) {
            if (r5 == null) goto L28;
            CPAdConfigController.access$100().put(this.a, r5);
            if (r5.getError_code() != 0) goto L25;
            if (CPAdConfigController.access$200(this.f) != null) goto L9;
            return;
        L9:
            if ("1".equals(this.b) == false) goto L11;
        L22:
            EventSendMessageUtil.getInstance().sendOpenAPIStart(this.c, r5.getIp(), this.d, r5.getIso());
        L23:
            CPAdConfigController.access$200(this.f).onSuccess(this.a);
            return;
        L11:
            if ("4".equals(this.b) == true) goto L22;
            if (TextUtils.isEmpty(CPAdConfigController.access$300(this.f, r5, this.e)) == true) goto L16;
        L21:
            EventSendMessageUtil.getInstance().sendOpenAPIStart(this.c, r5.getIp(), this.d, r5.getIso());
            Log.i("CrossPro", "onSuccess: adSourceId :" + this.d);
            goto L23
        L16:
            if (this.e == (-1)) goto L21;
            if (CPAdConfigController.access$200(this.f) == null) goto L33;
            OnConfigListener r6 = CPAdConfigController.access$200(this.f);
            String r1 = "data is null";
        L30:
            r6.onError(10, r1);
            return;
        L33:
            return;
        L25:
            if (CPAdConfigController.access$200(this.f) == null) goto L35;
            r6 = CPAdConfigController.access$200(this.f);
            r1 = "error code is not 0";
            goto L30
        L35:
            return;
        L28:
            if (CPAdConfigController.access$200(this.f) == null) goto L36;
            r6 = CPAdConfigController.access$200(this.f);
            r1 = "response is null";
            goto L30
        }

        @Override // com.tradplus.ads.base.network.BaseHttpRequest.OnHttpLoaderListener
        public void loadCanceled() {
        }

        @Override // com.tradplus.ads.base.network.BaseHttpRequest.OnHttpLoaderListener
        public void loadError(int r2, String r3) {
            if (CPAdConfigController.access$200(this.f) == null) goto L6;
            CPAdConfigController.access$200(this.f).onError(r2, r3);
            return;
        }

        @Override // com.tradplus.ads.base.network.BaseHttpRequest.OnHttpLoaderListener
        public /* bridge */ /* synthetic */ void loadSuccess(CPAdResponse r1) {
            a(r1);
        }
    }

    static {
        cpAdResponseMap = new HashMap();
    }

    public CPAdConfigController() {
    }

    static /* synthetic */ void access$000(CPAdConfigController r0, Context r1, String r2, String r3, String r4, String r5, int r6, int r7) {
        r0.loadCPAdConfig(r1, r2, r3, r4, r5, r6, r7);
    }

    static /* synthetic */ Map access$100() {
        return cpAdResponseMap;
    }

    static /* synthetic */ OnConfigListener access$200(CPAdConfigController r0) {
        return r0.onConfigListener;
    }

    static /* synthetic */ String access$300(CPAdConfigController r0, CPAdResponse r1, int r2) {
        return r0.getEndCardWithDeviceType(r1, r2);
    }

    public static CPAdResponse getCpAdResponse(String r1) {
        return cpAdResponseMap.get(r1);
    }

    private String getEndCardByIndex(CPAdResponse r6, int r7) {
        int r0 = 0;
    L4:
        if (r0 >= r6.getEnd_card().size()) goto L10;
        if (r6.getEnd_card().get(r0).getType().equals((r7 + 1) + "") == true) goto L8;
        r0 = r0 + 1;
        goto L4
    L8:
        return r6.getEnd_card().get(r0).getUrl();
    L10:
        return "";
    }

    private String getEndCardWithDeviceType(CPAdResponse r7, int r8) {
        LogUtil.ownShow("getEnd_cardcpAdResponse = " + JSON.toJSONString(r7));
        boolean r0 = TextUtils.equals(TPDataManager.getInstance().getDeviceType(), "1");
        if (r8 != 0) goto L21;
        if (r0 == false) goto L13;
        if (r8 != 2) goto L9;
        String r9 = getEndCardByIndex(r7, 1);
        if (TextUtils.isEmpty(r9) == true) goto L33;
        return r9;
    L33:
        return getEndCardByIndex(r7, 0);
    L9:
        String r10 = getEndCardByIndex(r7, 0);
        if (TextUtils.isEmpty(r10) == true) goto L12;
        return r10;
    L12:
        return getEndCardByIndex(r7, 1);
    L13:
        if (r8 != 2) goto L17;
        String r11 = getEndCardByIndex(r7, 3);
        if (TextUtils.isEmpty(r11) == true) goto L36;
        return r11;
    L36:
        return getEndCardByIndex(r7, 2);
    L17:
        String r12 = getEndCardByIndex(r7, 2);
        if (TextUtils.isEmpty(r12) == true) goto L20;
        return r12;
    L20:
        return getEndCardByIndex(r7, 3);
    L21:
        if (r0 == false) goto L27;
        if (r8 != 2) goto L26;
        return getEndCardByIndex(r7, 1);
    L26:
        return getEndCardByIndex(r7, 0);
    L27:
        if (r8 != 2) goto L31;
        return getEndCardByIndex(r7, 3);
    L31:
        return getEndCardByIndex(r7, 2);
    }

    private void loadCPAdConfig(Context r10, String r11, String r12, String r13, String r14, int r15, int r16) {
        TPRequestManager.getInstance().requestCrossConfig(r10, r11, r12, r14, r15, new b(this, r11, r14, r10, r13, r16));
    }

    public void loadConfig(Context r9, String r10, String r11, String r12, String r13, int r14) {
        loadConfig(r9, r10, r11, r12, r13, r14, 0);
    }

    public void loadConfig(Context r12, String r13, String r14, String r15, String r16, int r17, int r18) {
        TPTaskManager.getInstance().runNormalTask(new a(this, r12, r13, r14, r15, r16, r17, r18));
    }

    public void setOnConfigListener(OnConfigListener r1) {
        this.onConfigListener = r1;
    }
}
