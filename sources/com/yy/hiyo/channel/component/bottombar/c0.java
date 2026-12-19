package com.yy.hiyo.channel.component.bottombar;

import androidx.lifecycle.LiveData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.bigface.base.data.bean.BigFaceTabInfoBean;
import com.yy.hiyo.channel.base.bean.fansgroup.FansBadgeBean;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface c0 {

    public static final class a {
        public static boolean a(@NotNull c0 r0) {
            return false;
        }

        public static long b(@NotNull c0 r2) {
            return 0;
        }

        @Nullable
        public static FansBadgeBean c(@NotNull c0 r0) {
            return null;
        }

        public static int d(@NotNull c0 r0) {
            return -1;
        }

        @NotNull
        public static List<FansBadgeBean> e(@NotNull c0 r0) {
            return kotlin.collections.r.m();
        }

        public static boolean f(@NotNull c0 r0) {
            return false;
        }

        @NotNull
        public static LiveData<Pair<Boolean, List<BigFaceTabInfoBean>>> g(@NotNull c0 r0) {
            return new com.yy.appbase.safelivedata.a();
        }

        public static boolean h(@NotNull c0 r0) {
            return false;
        }

        public static boolean i(@NotNull c0 r0, @NotNull BigFaceTabInfoBean r1) {
            Intrinsics.checkNotNullParameter(r1, "bean");
            return false;
        }

        public static boolean j(@NotNull c0 r0) {
            return false;
        }

        public static boolean k(@NotNull c0 r0) {
            return false;
        }

        public static boolean l(@NotNull c0 r0) {
            return true;
        }

        public static void m(@NotNull c0 r0, @NotNull com.yy.hiyo.channel.component.bottombar.v2.bigface.b r1) {
            Intrinsics.checkNotNullParameter(r1, "tab");
        }

        public static void n(@NotNull c0 r0, int r1) {
        }

        public static void o(@NotNull c0 r0, boolean r1) {
        }

        public static void p(@NotNull c0 r0, int r1, @NotNull String r2, @NotNull String r3, long r4) {
            Intrinsics.checkNotNullParameter(r2, "sourceMsg");
            Intrinsics.checkNotNullParameter(r3, "sendMsg");
        }

        public static void q(@NotNull c0 r0, @NotNull String r1) {
            Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.MessageBody.MSG);
        }

        public static boolean r(@NotNull c0 r0) {
            return false;
        }

        public static void s(@NotNull c0 r0, @Nullable FansBadgeBean r1) {
        }
    }

    @Nullable
    FansBadgeBean A8();

    boolean F8();

    boolean I6();

    boolean J7();

    long K();

    int La();

    boolean Le();

    boolean Na();

    boolean Oa();

    long Ob();

    boolean Sd();

    boolean V7();

    boolean Zb();

    boolean ac();

    @NotNull
    List<FansBadgeBean> b5();

    boolean bc(@NotNull BigFaceTabInfoBean r1);

    void ca(@NotNull com.yy.hiyo.channel.component.bottombar.v2.bigface.b r1);

    @NotNull
    String e();

    void f1(boolean r1);

    int ge();

    boolean jb();

    @NotNull
    LiveData<Pair<Boolean, List<BigFaceTabInfoBean>>> l2();

    void o8(int r1);

    void oe(@Nullable String r1, boolean r2, @Nullable String r3, long r4, @Nullable BaseImMsg r6);

    void p7(@NotNull String r1);

    boolean qd();

    int re();

    int s1();

    boolean u6();

    void x2(@Nullable FansBadgeBean r1);

    void y4(int r1, @NotNull String r2, @NotNull String r3, long r4);

    @NotNull
    String z();
}
