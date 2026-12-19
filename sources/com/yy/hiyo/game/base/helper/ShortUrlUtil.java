package com.yy.hiyo.game.base.helper;

import android.text.TextUtils;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.HttpUtil;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.t1;
import java.net.URLEncoder;

/* JADX INFO: loaded from: classes8.dex */
public class ShortUrlUtil {

    public interface IGetShortUrl {
        void onError(String r1, int r2, String r3);

        void onSuccess(String r1, String r2);
    }

    public ShortUrlUtil() {
    }

    public static /* synthetic */ void a(String r0, int r1, String r2, IGetShortUrl r3) {
        lambda$onErr$0(r0, r1, r2, r3);
    }

    static /* synthetic */ void access$000(String r0, int r1, String r2, IGetShortUrl r3) {
        onErr(r0, r1, r2, r3);
    }

    public static void getShortUrl(String r4, final IGetShortUrl r5) {
        if (TextUtils.isEmpty(r4) == false) goto L6;
        onErr(r4, 0, "", r5);
        return;
    L6:
        final String r6 = t1.p(r4);
        HttpUtil.httpReq(UriProvider.B0 + URLEncoder.encode(r6, "utf-8"), null, 1, new AnonymousClass1(r6, r5));
        return;
    L10:
        e = move-exception;
        m.e("ShortUrlUtil", e);
        onErr(r6, 2, e.getMessage(), r5);
    }

    private static /* synthetic */ void lambda$onErr$0(String r3, int r4, String r5, IGetShortUrl r6) {
        m.l("ShortUrlUtil", "err:input:%s,code:%d,msg:%s", new Object[]{r3, Integer.valueOf(r4), r5});
        if (r6 == null) goto L6;
        r6.onError(r3, r4, r5);
        return;
    }

    private static void onErr(final String r1, final int r2, final String r3, final IGetShortUrl r4) {
        u.W(new b(r1, r2, r3, r4));
    }
}
