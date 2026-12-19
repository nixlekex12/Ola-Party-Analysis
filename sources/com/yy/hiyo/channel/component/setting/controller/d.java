package com.yy.hiyo.channel.component.setting.controller;

import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.channel.component.setting.window.CategorySettingWindow;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends com.yy.hiyo.mvp.base.r {

    @NotNull
    public static final a b = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final void a(@Nullable GroupChatClassificationData r3) {
            com.yy.framework.core.v.r().e(com.yy.appbase.a.d.o0, r3);
        }

        public final void b(@NotNull b r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
            if (kotlin.text.h.C(r3.a()) == false) goto L5;
            return;
        L5:
            com.yy.framework.core.v.r().e(com.yy.appbase.a.d.m0, r3);
        }
    }

    public static abstract class b {
        private final int a;

        @NotNull
        private final String b;

        public static final class a extends b {

            @Nullable
            private final Function1<GroupChatClassificationData, Unit> c;

            /* JADX WARN: Multi-variable type inference failed */
            public a(int r2, @NotNull String r3, @Nullable Function1<? super GroupChatClassificationData, Unit> r4) {
                Intrinsics.checkNotNullParameter(r3, "groupId");
                super(r2, r3, null);
                this.c = r4;
            }

            @Nullable
            public final Function1<GroupChatClassificationData, Unit> c() {
                return this.c;
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.setting.controller.d$b$b, reason: collision with other inner class name */
        public static final class C1351b extends b {
            private final int c;

            @Nullable
            private final String d;

            @NotNull
            private final List<GroupChatClassificationData> e;

            public C1351b(int r2, @NotNull String r3, int r4, @Nullable String r5, @NotNull List<GroupChatClassificationData> r6) {
                Intrinsics.checkNotNullParameter(r3, "groupId");
                Intrinsics.checkNotNullParameter(r6, "subCategoryList");
                super(r2, r3, null);
                this.c = r4;
                this.d = r5;
                this.e = r6;
            }

            public final int c() {
                return this.c;
            }

            @Nullable
            public final String d() {
                return this.d;
            }

            @NotNull
            public final List<GroupChatClassificationData> e() {
                return this.e;
            }
        }

        private b(int r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        public /* synthetic */ b(int r1, String r2, DefaultConstructorMarker r3) {
            this(r1, r2);
        }

        @NotNull
        public final String a() {
            return this.b;
        }

        public final int b() {
            return this.a;
        }
    }

    static {
        b = new a(null);
    }

    public d(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "e");
        super(r2);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r9) {
        super.handleMessage(r9);
        if (r9 == null) goto L5;
        Integer r1 = Integer.valueOf(r9.what);
    L6:
        int r2 = com.yy.appbase.a.d.m0;
        if (r1 != null) goto L10;
    L21:
        int r3 = com.yy.appbase.a.d.o0;
        if (r1 != null) goto L25;
        return;
    L25:
        if (r1.intValue() != r3) goto L40;
        AbstractWindow r4 = this.mWindowMgr.f();
    L27:
        Intrinsics.checkNotNullExpressionValue(r4, "mWindowMgr.currentWindow");
        if ((r4 instanceof CategorySettingWindow) == false) goto L42;
        Object r6 = r4.getTag(R.id.category_window_callback);
        if (kotlin.jvm.internal.e0.m(r6, 1) == false) goto L32;
        Function1 r7 = (Function1) r6;
    L33:
        if (r7 == null) goto L35;
        r7.invoke((GroupChatClassificationData) r9.obj);
    L35:
        this.mWindowMgr.p(false, r4);
        r4 = this.mWindowMgr.f();
        goto L27
    L32:
        r7 = null;
        goto L33
    L42:
        return;
    L40:
        return;
    L10:
        if (r1.intValue() != r2) goto L21;
        if (r9.getData() != null) goto L14;
    L16:
        Object r10 = r9.obj;
        Intrinsics.f(r10, "null cannot be cast to non-null type com.yy.hiyo.channel.component.setting.controller.CategorySettingController.Param");
        b r5 = (b) r10;
    L17:
        com.yy.hiyo.mvp.base.h r0 = vO();
        Intrinsics.checkNotNullExpressionValue(r0, "mvpContext");
        CategorySettingWindow r11 = new CategorySettingWindow(r0, this, r5);
        if ((r5 instanceof b.a) == false) goto L20;
        r11.setTag(R.id.category_window_callback, ((b.a) r5).c());
    L20:
        this.mWindowMgr.r(r11, true);
        return;
    L14:
        if (r9.getData().isEmpty() == true) goto L16;
        String r8 = r9.getData().getString("cid", "");
        int r12 = r9.getData().getInt("type", 0);
        Intrinsics.checkNotNullExpressionValue(r8, "cid");
        r5 = new b.a(r12, r8, null);
        goto L17
    L5:
        r1 = null;
        goto L6
    }
}
