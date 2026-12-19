package com.yy.hiyo.cactivity.base.service;

import android.net.Uri;
import com.yy.hiyo.cactivity.base.param.ActItemSource;
import net.ihago.channel.srv.callact.ActInfo;
import net.ihago.channel.srv.callact.BookCancelRes;
import net.ihago.channel.srv.callact.BookRes;
import net.ihago.channel.srv.callact.CancelRes;
import net.ihago.channel.srv.callact.GetRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface h {

    public static final class a {
        public static /* synthetic */ void a(h r0, String r1, int r2, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 2) == 0) goto L6;
            r2 = ActItemSource.Default.getValue();
        L6:
            r0.b(r1, r2);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: gotoDetail");
        }
    }

    void a(@NotNull String r1, @Nullable com.yy.appbase.callback.b<BookCancelRes> r2);

    void b(@NotNull String r1, int r2);

    void c(@NotNull Uri r1);

    void d(@NotNull String r1, @Nullable com.yy.appbase.callback.b<CancelRes> r2);

    void e(@NotNull Uri r1, int r2);

    void f();

    void g(@NotNull String r1, @Nullable com.yy.appbase.callback.b<BookRes> r2);

    void h(@NotNull String r1);

    void i(@NotNull com.yy.hiyo.cactivity.base.bean.a r1);

    void j(@NotNull ActInfo r1);

    void k(@NotNull String r1, @Nullable com.yy.appbase.callback.b<GetRes> r2);

    void l(@NotNull String r1, @NotNull String r2, @NotNull String r3, @NotNull String r4, long r5);

    void m(@NotNull com.yy.hiyo.cactivity.base.param.e r1);
}
