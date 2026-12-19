package com.yy.hiyo.newhome.v5;

import android.content.Context;
import android.view.View;
import com.live.party.R;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface IHomeTabModule {

    public static final class RedDotData extends com.yy.base.event.kvo.e {

        @NotNull
        public static final a Companion = null;
        private final int maxCount;

        @KvoFieldAnnotation(name = "redDotCount")
        private int redDotCount;

        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker r1) {
                this();
            }
        }

        static {
            Companion = new a(null);
        }

        public RedDotData() {
            this(0, 1, null);
        }

        public RedDotData(int r1) {
            this.maxCount = r1;
            this.redDotCount = -1;
        }

        public /* synthetic */ RedDotData(int r1, int r2, DefaultConstructorMarker r3) {
            if ((r2 & 1) == 0) goto L5;
            r1 = 99;
        L5:
            this(r1);
        }

        public final int getMaxCount() {
            return this.maxCount;
        }

        public final int getRedDotCount() {
            return this.redDotCount;
        }

        public final void setRedDotCount(int r2) {
            setValue("redDotCount", Integer.valueOf(r2));
        }
    }

    public static final class TabStatus extends com.yy.base.event.kvo.e {

        @NotNull
        private final HomeNaviType naviType;

        @NotNull
        private final RedDotData redDotData;

        public TabStatus(@NotNull HomeNaviType r2, @NotNull RedDotData r3) {
            Intrinsics.checkNotNullParameter(r2, "naviType");
            Intrinsics.checkNotNullParameter(r3, "redDotData");
            this.naviType = r2;
            this.redDotData = r3;
        }

        public /* synthetic */ TabStatus(HomeNaviType r2, RedDotData r3, int r4, DefaultConstructorMarker r5) {
            if ((r4 & 2) == 0) goto L5;
            r3 = new RedDotData(0, 1, null);
        L5:
            this(r2, r3);
        }

        @NotNull
        public final HomeNaviType getNaviType() {
            return this.naviType;
        }

        @NotNull
        public final RedDotData getRedDotData() {
            return this.redDotData;
        }

        @NotNull
        public String toString() {
            return "TabStatus(naviType=" + this.naviType + ')';
        }
    }

    public static final class a {
        @NotNull
        public static String a(@NotNull IHomeTabModule r0) {
            return "";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static void b(@NotNull IHomeTabModule r1, @Nullable View r2) {
            if (com.yy.appbase.unifyconfig.config.opt.crash.a.h() == false) goto L9;
            if (r2 != 0) goto L6;
            return;
        L6:
            if ((r2 instanceof com.yy.base.memoryrecycle.views.g) == false) goto L11;
            ((com.yy.base.memoryrecycle.views.g) r2).onWindowInvisible();
            r2.setTag(R.id.yy_page_is_unselect_id, Boolean.TRUE);
            return;
        L11:
            return;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static void c(@NotNull IHomeTabModule r1, @Nullable View r2) {
            if (com.yy.appbase.unifyconfig.config.opt.crash.a.h() == false) goto L11;
            if (r2 != 0) goto L6;
            return;
        L6:
            if ((r2 instanceof com.yy.base.memoryrecycle.views.g) == true) goto L8;
            return;
        L8:
            if (r2.getTag(R.id.yy_page_is_unselect_id) == null) goto L14;
            r2.setTag(R.id.yy_page_is_unselect_id, null);
            ((com.yy.base.memoryrecycle.views.g) r2).onWindowRealVisible();
            return;
        L14:
            return;
        }

        public static boolean d(@NotNull IHomeTabModule r0) {
            return false;
        }

        public static void e(@NotNull IHomeTabModule r0, boolean r1) {
        }
    }

    @NotNull
    String currentSubTabId();

    @NotNull
    TabStatus getTabStatus();

    @NotNull
    View getView(@NotNull Context r1);

    boolean onBackPress();

    void onTabClick(boolean r1);

    void onTabHide(boolean r1);

    void onTabShow(boolean r1);

    void onTrimMemory();
}
