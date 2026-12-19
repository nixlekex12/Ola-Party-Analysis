package com.yy.hiyo.channel.module.recommend.v2.base;

import android.view.View;
import com.yy.appbase.common.c;
import com.yy.appbase.recommend.bean.p;
import com.yy.hiyo.mvp.base.h;
import kotlin.Unit;
import kotlin.jvm.functions.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public interface a {

    /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v2.base.a$a, reason: collision with other inner class name */
    public static final class C1447a {
        public static void a(@NotNull a r0) {
        }

        public static void b(@NotNull a r0, boolean r1, @Nullable c r2) {
        }

        public static void c(@NotNull a r0) {
        }
    }

    void Ba(@NotNull p r1, @NotNull h r2);

    void a9(boolean r1, @Nullable c r2);

    void clear();

    void destroy();

    @Nullable
    com.yy.appbase.recommend.bean.c getFirstChannel();

    @Nullable
    p getTab();

    @NotNull
    View getView();

    void hide();

    void loadMore();

    void s0(@NotNull String r1);

    void scrollTopRefresh(@Nullable n<? super Boolean, ? super Boolean, ? super Boolean, Unit> r1, boolean r2);

    void show();

    void shown();

    void wa(boolean r1);
}
