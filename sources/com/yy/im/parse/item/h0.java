package com.yy.im.parse.item;

import android.os.Bundle;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.android.HwBuildEx;
import com.yy.appbase.notify.NotifyPushToastInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class h0 extends com.yy.im.parse.a {
    private com.yy.im.parse.b a;

    class a implements Runnable {
        final /* synthetic */ c a;
        final /* synthetic */ h0 b;

        a(h0 r1, c r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            h0.b(this.b, this.a);
        }
    }

    private static class b {

        @SerializedName("iconUrl")
        String a;

        @SerializedName("title")
        String b;

        @SerializedName("desc")
        String c;

        @SerializedName("righBtnTxt")
        String d;

        @SerializedName("bizID")
        String e;

        @SerializedName("jumpUri")
        String f;

        @SerializedName("androidBlackList")
        List<String> g;
    }

    private static class c {

        @SerializedName("payload")
        String a;

        @SerializedName("floating")
        b b;

        @SerializedName("source")
        int c;

        private c() {
        }
    }

    public h0(com.yy.im.parse.b r1) {
        this.a = r1;
    }

    static /* synthetic */ void b(h0 r0, c r1) {
        r0.d(r1);
    }

    private c c(String r2) {
        return (c) com.yy.base.utils.json.a.j(r2, c.class);
    L4:
        e = move-exception;
        com.yy.base.logger.m.e("MsgInnerFloating", e);
        return null;
    }

    private void d(@NonNull c r5) {
        b r0 = r5.b;
        if (r0 != null) goto L6;
        com.yy.base.logger.m.d("MsgInnerFloating", "showFloatNotify floating is null ", new Object[0]);
        return;
    L6:
        Message r1 = Message.obtain();
        r1.what = com.yy.framework.core.d.MSG_SHOW_NOTIFY_TOAST;
        NotifyPushToastInfo r2 = new NotifyPushToastInfo();
        r2.addShieldWindow(e(r5.b.g));
        r2.setJumpType(HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
        r2.setPushType(HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
        r2.setJumpUri(r0.f);
        r2.setImgUrl(r0.a);
        r2.setPushTittle(r0.b);
        r2.setPushContent(r0.c);
        r2.setButtonText(r0.d);
        r2.setSource(r5.c);
        Bundle r6 = new Bundle();
        r6.putSerializable("base_toast_info_type", r2);
        r1.setData(r6);
        com.yy.framework.core.v.r().v(r1);
    }

    private List<Integer> e(List<String> r3) {
        ArrayList r0 = new ArrayList();
        if (com.yy.base.utils.r.f(r3) == true) goto L10;
        Iterator<String> r4 = r3.iterator();
    L6:
        if (r4.hasNext() == false) goto L10;
        int r1 = com.yy.base.utils.p1.N(r4.next());
        if (r1 <= 0) goto L6;
        r0.add(Integer.valueOf(r1));
    L10:
        return r0;
    }

    @Override // com.yy.im.parse.a
    @Nullable
    public com.yy.hiyo.im.base.data.f a(com.yy.hiyo.im.base.o r2) {
        com.yy.base.logger.m.o();
        c r3 = c(r2.d());
        if (r3 == null) goto L7;
        com.yy.base.taskexecutor.u.W(new a(this, r3));
        return null;
    L7:
        return null;
    }
}
