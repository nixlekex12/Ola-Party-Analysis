package com.yy.hiyo.channel.base.service;

import androidx.lifecycle.LiveData;
import com.yy.hiyo.channel.base.bean.d2;
import com.yy.hiyo.channel.base.bean.e2;
import java.util.List;
import net.ihago.money.api.usercard.VipBrand;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface l extends com.hgrouter.service.b {

    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(l r0, long r1, int r3, com.yy.appbase.callback.b r4, int r5, Object r6) {
            if (r6 != null) goto L9;
            if ((r5 & 4) == 0) goto L6;
            r4 = null;
        L6:
            r0.Zy(r1, r3, r4);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reqUserTags");
        }
    }

    void Be();

    void Gm(long r1, @Nullable b1 r3);

    @NotNull
    List<e2> OE(@Nullable List<com.yy.hiyo.channel.base.bean.u1> r1);

    @Nullable
    com.yy.hiyo.channel.base.bean.h0 Si(int r1);

    @NotNull
    androidx.lifecycle.t<d2> Ww();

    @NotNull
    LiveData<VipBrand> ZC();

    void Zy(long r1, int r3, @Nullable com.yy.appbase.callback.b<List<e2>> r4);

    @NotNull
    List<Integer> fp();

    @NotNull
    androidx.lifecycle.t<List<com.yy.hiyo.channel.base.bean.u1>> gt();

    @Nullable
    List<com.yy.hiyo.channel.base.bean.h0> sD(@NotNull List<Integer> r1);

    void sJ(long r1);

    boolean u6(int r1, long r2);

    void uH(@NotNull List<Integer> r1);

    void xy(@Nullable List<com.yy.hiyo.channel.base.bean.u1> r1);
}
