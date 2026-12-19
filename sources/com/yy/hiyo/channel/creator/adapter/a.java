package com.yy.hiyo.channel.creator.adapter;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.channel.creator.bean.f;
import com.yy.hiyo.channel.creator.bean.g;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface a {

    /* JADX INFO: renamed from: com.yy.hiyo.channel.creator.adapter.a$a, reason: collision with other inner class name */
    public static final class C1377a {
        public static void a(@NotNull a r0) {
        }

        public static void b(@NotNull a r0) {
        }

        public static void c(@NotNull a r0, boolean r1) {
        }

        public static void d(@NotNull a r0) {
        }

        public static void e(@NotNull a r0, boolean r1) {
        }

        public static void f(@NotNull a r0, int r1) {
        }

        public static void g(@NotNull a r0) {
        }

        public static void h(@NotNull a r0) {
        }

        public static void i(@NotNull a r0, @NotNull f r1) {
            Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.DATA);
        }

        public static void j(@NotNull a r0, @NotNull ArrayList<g> r1) {
            Intrinsics.checkNotNullParameter(r1, "list");
        }
    }

    void F6();

    void Jb();

    void K4();

    void T5();

    void clear();

    int getType();

    @NotNull
    View getView();

    void hideLoading();

    void o5(@NotNull ArrayList<g> r1);

    void p3(boolean r1);

    void setHasShowPartyToast(boolean r1);

    void va(@NotNull f r1);
}
