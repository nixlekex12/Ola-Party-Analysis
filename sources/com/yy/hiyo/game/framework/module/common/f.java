package com.yy.hiyo.game.framework.module.common;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.bumptech.glide.load.DecodeFormat;
import com.google.gson.annotations.SerializedName;
import com.hiyo.grace.g;
import com.hiyo.grace.v1;
import com.hiyo.hgimage.api.ImageData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.INetRespCallback;
import com.yy.base.imageloader.o;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.a1;
import com.yy.base.utils.x1;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class f {
    private static f b;
    private Map<String, String> a;

    class a implements INetRespCallback<d> {
        final /* synthetic */ String a;
        final /* synthetic */ f b;

        a(f r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return com.yy.appbase.http.f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ v1 getRetryStrategy() {
            return com.yy.appbase.http.f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ boolean needToken() {
            return com.yy.appbase.http.f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(g r1, Exception r2, int r3) {
            m.d("LoadGamePageService", "preLoadGamePage e = " + r2.getMessage(), new Object[0]);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r1, BaseResponseBean<d> r2, int r3) {
            f.a(this.b, r1, r2);
            String r4 = (String) f.b(this.b).get(this.a);
            if (TextUtils.isEmpty(r4) == true) goto L6;
            com.yy.base.imageloader.g.d0(r4);
            return;
        }
    }

    class b implements INetRespCallback<d> {
        final /* synthetic */ String a;
        final /* synthetic */ RecycleImageView b;
        final /* synthetic */ int c;
        final /* synthetic */ int d;
        final /* synthetic */ int e;
        final /* synthetic */ f f;

        b(f r1, String r2, RecycleImageView r3, int r4, int r5, int r6) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return com.yy.appbase.http.f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ v1 getRetryStrategy() {
            return com.yy.appbase.http.f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ boolean needToken() {
            return com.yy.appbase.http.f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(g r1, Exception r2, int r3) {
            m.d("LoadGamePageService", "loadGameLoadingPage e = " + r2.getMessage(), new Object[0]);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r2, BaseResponseBean<d> r3, int r4) {
            f.a(this.f, r2, r3);
            String r5 = (String) f.b(this.f).get(this.a);
            if (TextUtils.isEmpty(r5) == true) goto L15;
            ImageData.Builder<Drawable> r6 = com.yy.base.imageloader.g.s0(this.b, f.c(this.f, r5)).p(this.c);
            if (com.yy.base.g.a() != 3) goto L7;
            DecodeFormat r7 = DecodeFormat.PREFER_ARGB_8888;
        L8:
            ImageData.Builder<Drawable> r8 = r6.u(r7);
            if (this.d > 0) goto L11;
        L13:
            r8.m();
            return;
        L11:
            if (this.e <= 0) goto L13;
            r8.w(true).y(this.d, this.e);
            goto L13
        L7:
            r7 = DecodeFormat.PREFER_RGB_565;
            goto L8
        }
    }

    class c implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ INetRespCallback b;
        final /* synthetic */ f c;

        c(f r1, String r2, INetRespCallback r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            JSONObject r0 = com.yy.base.utils.json.a.e();
            r0.put("gid", this.a);     // Catch: JSONException -> L5
        L7:
            HashMap r1 = new HashMap();
            r1.put(RemoteMessageConst.DATA, r0.toString());
            HttpUtil.httpReq(UriProvider.e0(), r1, 1, this.b);
            return;
        L5:
            e = move-exception;
            e.printStackTrace();
            goto L7
        }
    }

    private class d {

        @SerializedName("gid")
        String a;

        @SerializedName("load_page")
        String b;
    }

    public f() {
        this.a = new HashMap();
    }

    static /* synthetic */ void a(f r0, String r1, BaseResponseBean r2) {
        r0.f(r1, r2);
    }

    static /* synthetic */ Map b(f r0) {
        return r0.a;
    }

    static /* synthetic */ String c(f r0, String r1) {
        return r0.j(r1);
    }

    private void d(String r2, INetRespCallback r3) {
        u.q(new c(this, r2, r3));
    }

    public static f e() {
        if (b != null) goto L6;
        b = new f();
    L6:
        return b;
    }

    private void f(String r3, BaseResponseBean<d> r4) {
        if (r4 != null) goto L4;
    L12:
        m.l("LoadGamePageService", r3, new Object[0]);
        return;
    L4:
        if (r4.isSuccess() == false) goto L12;
        d r5 = r4.data;
        if (r5 == null) goto L12;
        String r0 = r5.a;
        String r6 = r5.b;
        if (TextUtils.isEmpty(r0) == true) goto L12;
        if (TextUtils.isEmpty(r6) == true) goto L12;
        this.a.put(r0, r6);
        goto L12
    }

    private String j(String r4) {
        return r4 + x1.v(a1.f().m(), a1.f().e(), false);
    }

    public void g(RecycleImageView r2, String r3) {
        h(r2, r3, R.color.white);
    }

    public void h(RecycleImageView r11, String r12, int r13) {
        ViewGroup.LayoutParams r0 = r11.getLayoutParams();
        int r1 = r11.getMeasuredHeight();
        int r2 = r11.getMeasuredWidth();
        if (r0 == null) goto L7;
        int r3 = r0.width;
        if (r3 <= 0) goto L7;
        r2 = r3;
    L7:
        if (r0 == null) goto L11;
        int r4 = r0.height;
        if (r4 <= 0) goto L11;
        r1 = r4;
    L11:
        if (r1 <= 0) goto L13;
        if (r2 <= 0) goto L13;
    L14:
        int r8 = o.s(r2, false);
        int r9 = o.s(r1, false);
        if (this.a.containsKey(r12) == false) goto L25;
        ImageData.Builder<Drawable> r14 = com.yy.base.imageloader.g.s0(r11, this.a.get(r12)).p(r13);
        if (com.yy.base.g.a() != 3) goto L19;
        DecodeFormat r15 = DecodeFormat.PREFER_ARGB_8888;
    L20:
        ImageData.Builder<Drawable> r16 = r14.u(r15);
        if (r8 <= 0) goto L24;
        if (r9 <= 0) goto L24;
        r16.w(true).y(r8, r9);
    L24:
        r16.m();
    L26:
        m.o();
        return;
    L19:
        r15 = DecodeFormat.PREFER_RGB_565;
        goto L20
    L25:
        d(r12, new b(this, r12, r11, r13, r8, r9));
    L13:
        r2 = a1.f().m();
        r1 = a1.f().m();
        goto L14
    }

    public void i(String r2) {
        d(r2, new a(this, r2));
    }
}
