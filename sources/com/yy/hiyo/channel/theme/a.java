package com.yy.hiyo.channel.theme;

import com.hgrouter.service.b;
import com.yy.hiyo.channel.base.callback.m;
import com.yy.hiyo.channel.theme.bean.BackgroundGoodsInfo;
import com.yy.hiyo.channel.theme.bean.ThemeModuleData;
import net.ihago.channel.srv.mgr.GetBackgroundListRes;
import net.ihago.money.api.privilegemall.BuyGoodsRes;
import net.ihago.money.api.privilegemall.GetGoodsListRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public interface a extends b {

    /* JADX INFO: renamed from: com.yy.hiyo.channel.theme.a$a, reason: collision with other inner class name */
    public static final class C1776a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(a r0, String r1, m r2, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 2) == 0) goto L6;
            r2 = null;
        L6:
            r0.rG(r1, r2);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getBackgroundList");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void b(a r0, m r1, int r2, Object r3) {
            if (r3 != null) goto L9;
            if ((r2 & 1) == 0) goto L6;
            r1 = null;
        L6:
            r0.HC(r1);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getThemeList");
        }
    }

    void HC(@Nullable m<GetGoodsListRes> r1);

    @NotNull
    ThemeModuleData getData();

    void hl(int r1, @Nullable m<BackgroundGoodsInfo> r2);

    void l8(int r1, int r2, @NotNull String r3, @NotNull String r4, @NotNull String r5, @Nullable m<BuyGoodsRes> r6);

    void rG(@NotNull String r1, @Nullable m<GetBackgroundListRes> r2);
}
