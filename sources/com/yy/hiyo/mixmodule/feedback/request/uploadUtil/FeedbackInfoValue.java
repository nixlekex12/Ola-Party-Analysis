package com.yy.hiyo.mixmodule.feedback.request.uploadUtil;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.yy.base.g;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.VersionUtils;
import com.yy.base.utils.r;

/* JADX INFO: loaded from: classes8.dex */
public class FeedbackInfoValue {
    String a;
    String b;
    String c;

    @DontProguardClass
    public class Data {
        String contactInfo;
        String feedback;
        String fileRealUrl;
        String guid;
        String marketChannel;
        String networkState;
        String osVer;
        String phoneType;
        String productVer;
        String reportType;
        String resUrl;
        String serviceProvider;
        final /* synthetic */ FeedbackInfoValue this$0;
        String uid;
        String vendor;
        String yyId;

        public Data(FeedbackInfoValue r3, String r4, String r5, String r6, String r7, String r8) {
            this.this$0 = r3;
            this.reportType = "UFB";
            this.productVer = VersionUtils.f();
            this.uid = String.valueOf(com.yy.appbase.account.b.n());
            this.vendor = Build.MANUFACTURER;
            this.phoneType = Build.MODEL;
            this.osVer = Build.VERSION.RELEASE;
            this.guid = com.yy.base.guid.a.a().a();
            this.networkState = FeedbackInfoValue.a(r3, g.b);
            this.marketChannel = com.yy.base.utils.a.d(g.b);
            this.serviceProvider = com.yy.base.utils.network.g.H(g.b);
            this.yyId = "0";
            this.feedback = "";
            this.contactInfo = "";
            this.resUrl = "";
            if (r4 == null) goto L5;
            this.feedback = r4;
        L5:
            if (r5 == null) goto L7;
            this.contactInfo = r5;
        L7:
            this.resUrl = r7;
            this.fileRealUrl = r6;
            if (TextUtils.isEmpty(r8) == true) goto L11;
            this.uid = r8;
            return;
        }
    }

    public FeedbackInfoValue(String r9, String r10, String r11, String r12, String r13, String r14) {
        this.a = "HagoParty-android";
        this.b = "";
        this.c = "";
        if (r.e(r10) == true) goto L5;
        this.a = r10;
    L5:
        this.c = com.yy.base.utils.json.a.o(new Data(this, r9, r11, r12, r13, r14));
    }

    static /* synthetic */ String a(FeedbackInfoValue r0, Context r1) {
        return r0.b(r1);
    }

    private String b(Context r2) {
        int r3 = com.yy.base.utils.network.g.G(r2);
        if (r3 != 2) goto L6;
        return "2g";
    L6:
        if (r3 != 3) goto L9;
        return "3g";
    L9:
        if (r3 != 1) goto L11;
        return "wifi";
    L11:
        return "unknown";
    }

    public String toString() {
        return "{\"appId\":\"" + this.a + "\",\"sign\":\"" + this.b + "\",\"data\":" + this.c + "}";
    }
}
