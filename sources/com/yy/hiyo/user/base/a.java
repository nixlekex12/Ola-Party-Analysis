package com.yy.hiyo.user.base;

import com.yy.appbase.unifyconfig.config.data.ProfileLabel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public interface a extends com.hgrouter.service.b {
    void Ig(@NotNull List<? extends ProfileLabel> r1);

    void OB(@NotNull ArrayList<ProfileLabel> r1);

    void P6(@NotNull List<Integer> r1);

    @NotNull
    ArrayList<ProfileLabel> Vt();

    @NotNull
    List<ProfileLabel> f5(int r1);

    void gA(@NotNull List<Integer> r1, @NotNull Function1<? super List<? extends ProfileLabel>, Unit> r2);

    @NotNull
    ArrayList<Integer> getIds();

    boolean iw();

    void lx(@NotNull ArrayList<Integer> r1);
}
