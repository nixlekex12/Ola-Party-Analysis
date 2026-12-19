package com.yy.hiyo.channel.creator.service;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.creator.bean.ChannelCoverData;
import com.yy.hiyo.channel.creator.bean.ChannelTemplateData;
import com.yy.hiyo.channel.creator.bean.RoomCreateData;
import com.yy.hiyo.channel.creator.bean.RoomPermissionData;
import com.yy.hiyo.channel.creator.bean.e;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import net.ihago.channel.srv.mgr.FamilyTheme;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public interface c extends com.hgrouter.service.b {

    public static final class a {
        public static /* synthetic */ void a(c r0, String r1, EnterParam.d r2, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 2) == 0) goto L6;
            r2 = null;
        L6:
            r0.wv(r1, r2);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: gotoMyCreateRoom");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void b(c r1, Function1 r2, Function2 r3, int r4, Object r5) {
            if (r5 != null) goto L12;
            if ((r4 & 1) == 0) goto L7;
            r2 = null;
        L7:
            if ((r4 & 2) == 0) goto L9;
            r3 = null;
        L9:
            r1.NJ(r2, r3);
            return;
        L12:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestFamilyThemes");
        }
    }

    void B3(@NotNull List<e> r1);

    void Hx(boolean r1);

    boolean Ky();

    int L();

    void NJ(@Nullable Function1<? super List<FamilyTheme>, Unit> r1, @Nullable Function2<? super Long, ? super String, Unit> r2);

    @Nullable
    com.yy.hiyo.channel.base.bean.create.a O2();

    void Rn();

    void VK(@NotNull com.yy.appbase.callback.b<List<ChannelTemplateData>> r1);

    void W5(@NotNull FragmentActivity r1, boolean r2);

    void Wa(@NotNull com.yy.hiyo.channel.base.bean.create.a r1);

    @NotNull
    RoomCreateData a();

    void ca(int r1);

    int fI();

    @NotNull
    ChannelCoverData h2();

    boolean hC();

    boolean hJ();

    @NotNull
    RoomPermissionData hj();

    void na(int r1);

    void q6();

    void rD(@NotNull List<e> r1);

    void sn(boolean r1);

    void vc(@NotNull Context r1, @NotNull Runnable r2);

    boolean w8();

    void wv(@NotNull String r1, @Nullable EnterParam.d r2);

    void zq();
}
