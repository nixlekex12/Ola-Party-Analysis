package com.yy.hiyo.channel.plugins.family.base;

import android.content.Context;
import android.view.View;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.base.service.e0;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import net.ihago.money.api.appconfigcenter.ActivityBannerInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public interface n extends com.hgrouter.service.b {

    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(n r0, boolean r1, com.yy.appbase.callback.b r2, int r3, Object r4) {
            if (r4 != null) goto L12;
            if ((r3 & 1) == 0) goto L7;
            r1 = false;
        L7:
            if ((r3 & 2) == 0) goto L9;
            r2 = null;
        L9:
            r0.YD(r1, r2);
            return;
        L12:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMyFamilyInfo");
        }
    }

    void A6(@NotNull String r1);

    @Nullable
    q Cc(long r1);

    void Et(@NotNull com.yy.appbase.callback.b<f> r1);

    void Gp(@NotNull s r1);

    void H0(@NotNull String r1, @NotNull com.yy.appbase.callback.b<c> r2);

    void Jv(@NotNull Function2<? super Boolean, ? super String, Unit> r1);

    void Kj(long r1, @NotNull com.yy.appbase.callback.b<q> r3);

    void Lq(@NotNull e0 r1, @NotNull c r2, @NotNull DefaultWindow r3);

    void Px(@NotNull Function1<? super List<ActivityBannerInfo>, Unit> r1);

    @NotNull
    l Q();

    void XF();

    void YD(boolean r1, @Nullable com.yy.appbase.callback.b<q> r2);

    @NotNull
    View d8(@NotNull Context r1, long r2, @Nullable Function2<? super Boolean, ? super String, Unit> r4);

    @NotNull
    o eq();

    void i6(int r1, int r2, @NotNull com.yy.appbase.callback.b<String> r3);

    @NotNull
    com.yy.hiyo.channel.plugins.family.base.component.b iN(@NotNull Context r1, @NotNull s r2, @NotNull com.yy.hiyo.channel.plugins.family.base.component.c r3, @NotNull DefaultWindow r4);

    @Nullable
    q p8();

    void pH(@NotNull String r1, @NotNull com.yy.appbase.callback.b<h> r2);

    void qd(@NotNull Function1<? super Boolean, Unit> r1);

    void uw();
}
