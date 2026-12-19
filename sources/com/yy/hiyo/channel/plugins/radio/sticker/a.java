package com.yy.hiyo.channel.plugins.radio.sticker;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.base.logger.m;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.omega.api.stickies.ApplyStickyReq;
import net.ihago.omega.api.stickies.ApplyStickyRes;
import net.ihago.omega.api.stickies.GetAllStickiesReq;
import net.ihago.omega.api.stickies.GetAllStickiesRes;
import net.ihago.omega.api.stickies.GetNowStickiesReq;
import net.ihago.omega.api.stickies.GetNowStickiesRes;
import net.ihago.omega.api.stickies.Notify;
import net.ihago.omega.api.stickies.RemoveStickyReq;
import net.ihago.omega.api.stickies.RemoveStickyRes;
import net.ihago.omega.api.stickies.Sticky;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    public static final C1642a c = null;

    @Nullable
    private com.yy.hiyo.channel.plugins.radio.sticker.callback.e a;

    @NotNull
    private final b b;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.radio.sticker.a$a, reason: collision with other inner class name */
    public static final class C1642a {
        private C1642a() {
        }

        public /* synthetic */ C1642a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.proto.callback.f<Notify> {
        final /* synthetic */ a a;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.radio.sticker.a$b$a, reason: collision with other inner class name */
        public /* synthetic */ class C1643a {
            public static final /* synthetic */ int[] a = null;

            static {
                int[] r0 = new int[Notify.URI.values().length];
                r0[Notify.URI.APPLY_STICKY.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
            L11:
                r0[Notify.URI.REMOVE_STICKY.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
            L15:
                r0[Notify.URI.CLEAR_STICKY.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
            L6:
                a = r0;
            }
        }

        b(a r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull Notify r7) {
            Intrinsics.checkNotNullParameter(r7, "notify");
            if (a.b(this.a) == null) goto L19;
            Notify.URI r0 = r7.uri;
            if (r0 != null) goto L7;
            int r1 = -1;
        L9:
            if (r1 != 1) goto L11;
            Sticky r2 = r7.apply_sticky.sticky;
            a r3 = this.a;
            Intrinsics.checkNotNullExpressionValue(r2, "sticker");
            com.yy.hiyo.channel.plugins.radio.sticker.base.a r4 = a.a(r3, r2);
            com.yy.hiyo.channel.plugins.radio.sticker.callback.e r5 = a.b(this.a);
            Intrinsics.e(r5);
            r5.b(r4);
            m.l("StickerPbInterfaceManager", "onNotify, uri=" + r7.uri + ", info=" + r4, new Object[0]);
            return;
        L11:
            if (r1 != 2) goto L13;
            com.yy.hiyo.channel.plugins.radio.sticker.callback.e r6 = a.b(this.a);
            Intrinsics.e(r6);
            List<Long> r8 = r7.remove_sticky.seq_id;
            Intrinsics.checkNotNullExpressionValue(r8, "notify.remove_sticky.seq_id");
            r6.c(r8);
            m.l("StickerPbInterfaceManager", "onNotify, uri=" + r7.uri + ", seqIdList=" + r7.remove_sticky.seq_id, new Object[0]);
            return;
        L13:
            if (r1 != 3) goto L22;
            com.yy.hiyo.channel.plugins.radio.sticker.callback.e r9 = a.b(this.a);
            Intrinsics.e(r9);
            r9.a();
            m.l("StickerPbInterfaceManager", "onNotify, uri=" + r7.uri, new Object[0]);
            return;
        L22:
            return;
        L7:
            r1 = C1643a.a[r0.ordinal()];
            goto L9
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.omega.api.stickies";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((Notify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    public static final class c extends com.yy.hiyo.proto.callback.d<ApplyStickyRes> {
        final /* synthetic */ String d;
        final /* synthetic */ com.yy.hiyo.channel.plugins.radio.sticker.callback.a f;
        final /* synthetic */ a g;

        c(String r1, com.yy.hiyo.channel.plugins.radio.sticker.callback.a r2, a r3) {
            this.d = r1;
            this.f = r2;
            this.g = r3;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r3, @Nullable String r4, int r5) {
            m.l("StickerPbInterfaceManager", "requestApplySticker, retryWhenError, code=" + r5 + ", msg=" + r4 + ", canRetry=" + r3, new Object[0]);
            com.yy.hiyo.channel.plugins.radio.sticker.callback.a r6 = this.f;
            if (r6 == null) goto L5;
            r6.onError(r5);
        L5:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            m.l("StickerPbInterfaceManager", "requestApplySticker, retryWhenTimeout, canRetry=" + r4, new Object[0]);
            com.yy.hiyo.channel.plugins.radio.sticker.callback.a r5 = this.f;
            if (r5 == null) goto L5;
            r5.onError(-1);
        L5:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(ApplyStickyRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull ApplyStickyRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            m.l("StickerPbInterfaceManager", "requestApplySticker, channelId=" + this.d + ", code=" + r4 + ", msg=" + r6 + ", sticker=" + r3.sticky, new Object[0]);
            if (r.u(r4) == false) goto L7;
            com.yy.hiyo.channel.plugins.radio.sticker.callback.a r5 = this.f;
            if (r5 == null) goto L11;
            a r7 = this.g;
            Sticky r8 = r3.sticky;
            Intrinsics.checkNotNullExpressionValue(r8, "message.sticky");
            r5.a(a.a(r7, r8));
            return;
        L11:
            return;
        L7:
            com.yy.hiyo.channel.plugins.radio.sticker.callback.a r9 = this.f;
            if (r9 == null) goto L13;
            r9.onError((int) r4);
            return;
        }
    }

    public static final class d extends com.yy.hiyo.proto.callback.d<GetNowStickiesRes> {
        final /* synthetic */ String d;
        final /* synthetic */ a f;
        final /* synthetic */ com.yy.hiyo.channel.plugins.radio.sticker.callback.b g;

        d(String r1, a r2, com.yy.hiyo.channel.plugins.radio.sticker.callback.b r3) {
            this.d = r1;
            this.f = r2;
            this.g = r3;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r4, @Nullable String r5, int r6) {
            m.l("StickerPbInterfaceManager", "requestCurrentStickers, retryWhenError, code=" + r6 + ", msg=" + r5 + ", canRetry=" + r4, new Object[0]);
            com.yy.hiyo.channel.plugins.radio.sticker.callback.b r7 = this.g;
            if (r5 != null) goto L5;
            r5 = "retryWhenError";
        L5:
            r7.onError(r6, r5);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            m.l("StickerPbInterfaceManager", "requestCurrentStickers, retryWhenTimeout, canRetry=" + r4, new Object[0]);
            this.g.onError(-1, "retryWhenTimeout");
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetNowStickiesRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetNowStickiesRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            m.l("StickerPbInterfaceManager", "requestCurrentStickers, channelId=" + this.d + ", code=" + r5 + ", msg=" + r7 + ", count=" + r4.stickies.size(), new Object[0]);
            if (r.u(r5) == false) goto L11;
            ArrayList r6 = new ArrayList();
            if (r4.stickies.size() <= 0) goto L10;
            Iterator<Sticky> r8 = r4.stickies.iterator();
        L8:
            if (r8.hasNext() == false) goto L10;
            Sticky r9 = r8.next();
            a r10 = this.f;
            Intrinsics.checkNotNullExpressionValue(r9, "item");
            r6.add(a.a(r10, r9));
        L10:
            this.g.onSuccess(r6);
            return;
        L11:
            com.yy.hiyo.channel.plugins.radio.sticker.callback.b r11 = this.g;
            int r12 = (int) r5;
            if (r7 != null) goto L14;
            r7 = "error";
        L14:
            r11.onError(r12, r7);
        }
    }

    public static final class e extends com.yy.hiyo.proto.callback.d<RemoveStickyRes> {
        final /* synthetic */ String d;

        e(String r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r3, @Nullable String r4, int r5) {
            m.l("StickerPbInterfaceManager", "requestRemoveSticker, retryWhenError, code=" + r5 + ", msg=" + r4 + ", canRetry=" + r3, new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            m.l("StickerPbInterfaceManager", "requestRemoveSticker, retryWhenTimeout, canRetry=" + r4, new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(RemoveStickyRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull RemoveStickyRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            m.l("StickerPbInterfaceManager", "requestRemoveSticker, channelId=" + this.d + ", code=" + r3 + ", msg=" + r5, new Object[0]);
        }
    }

    public static final class f extends com.yy.hiyo.proto.callback.d<GetAllStickiesRes> {
        final /* synthetic */ String d;
        final /* synthetic */ a f;
        final /* synthetic */ com.yy.hiyo.channel.plugins.radio.sticker.callback.b g;

        f(String r1, a r2, com.yy.hiyo.channel.plugins.radio.sticker.callback.b r3) {
            this.d = r1;
            this.f = r2;
            this.g = r3;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r4, @Nullable String r5, int r6) {
            m.l("StickerPbInterfaceManager", "requestStickerList, retryWhenError, code=" + r6 + ", msg=" + r5 + ", canRetry=" + r4, new Object[0]);
            com.yy.hiyo.channel.plugins.radio.sticker.callback.b r7 = this.g;
            if (r5 != null) goto L5;
            r5 = "retryWhenError";
        L5:
            r7.onError(r6, r5);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            m.l("StickerPbInterfaceManager", "requestStickerList, retryWhenTimeout, canRetry=" + r4, new Object[0]);
            this.g.onError(-1, "retryWhenTimeout");
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetAllStickiesRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetAllStickiesRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            m.l("StickerPbInterfaceManager", "requestStickerList, channelId=" + this.d + ", code=" + r5 + ", msg=" + r7 + ", count=" + r4.stickies.size(), new Object[0]);
            if (r.u(r5) == false) goto L11;
            ArrayList r6 = new ArrayList();
            if (r4.stickies.size() <= 0) goto L10;
            Iterator<Sticky> r8 = r4.stickies.iterator();
        L8:
            if (r8.hasNext() == false) goto L10;
            Sticky r9 = r8.next();
            a r10 = this.f;
            Intrinsics.checkNotNullExpressionValue(r9, "item");
            r6.add(a.a(r10, r9));
        L10:
            this.g.onSuccess(r6);
            return;
        L11:
            com.yy.hiyo.channel.plugins.radio.sticker.callback.b r11 = this.g;
            int r12 = (int) r5;
            if (r7 != null) goto L14;
            r7 = "error";
        L14:
            r11.onError(r12, r7);
        }
    }

    static {
        c = new C1642a(null);
    }

    public a() {
        this.b = new b(this);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.radio.sticker.base.a a(a r0, Sticky r1) {
        return r0.c(r1);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.radio.sticker.callback.e b(a r0) {
        return r0.a;
    }

    private final com.yy.hiyo.channel.plugins.radio.sticker.base.a c(Sticky r10) {
        Integer r0 = r10.id;
        Intrinsics.checkNotNullExpressionValue(r0, "sticker.id");
        int r1 = r0.intValue();
        String r2 = r10.url;
        Intrinsics.checkNotNullExpressionValue(r2, "sticker.url");
        String r3 = r10.text;
        Intrinsics.checkNotNullExpressionValue(r3, "sticker.text");
        String r4 = r10.position;
        Intrinsics.checkNotNullExpressionValue(r4, "sticker.position");
        int r5 = r10.align.getValue();
        Long r11 = r10.seq_id;
        Intrinsics.checkNotNullExpressionValue(r11, "sticker.seq_id");
        return new com.yy.hiyo.channel.plugins.radio.sticker.base.a(r1, r2, r3, r4, r5, r11.longValue());
    }

    public final void d(@NotNull com.yy.hiyo.channel.plugins.radio.sticker.callback.e r2) {
        Intrinsics.checkNotNullParameter(r2, "notifyListener");
        this.a = r2;
        r.o().B(this.b);
    }

    public final void e(@Nullable String r4, @NotNull com.yy.hiyo.channel.plugins.radio.sticker.base.a r5, @Nullable com.yy.hiyo.channel.plugins.radio.sticker.callback.a r6) {
        Intrinsics.checkNotNullParameter(r5, "stickerInfo");
        m.l("StickerPbInterfaceManager", "requestApplySticker, channelId=" + r4 + ", stickerInfo=" + r5, new Object[0]);
        r.o().N(r4, new ApplyStickyReq.Builder().sticky_id(Integer.valueOf(r5.c())).sticky_position(r5.d()).sticky_text(r5.b()).seq_id(Long.valueOf(r5.e())).build(), new c(r4, r6, this));
    }

    public final void f(@Nullable String r4, @NotNull com.yy.hiyo.channel.plugins.radio.sticker.callback.b r5) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        m.l("StickerPbInterfaceManager", "requestCurrentStickers, channelId=" + r4, new Object[0]);
        r.o().N(r4, new GetNowStickiesReq.Builder().build(), new d(r4, this, r5));
    }

    public final void g(@Nullable String r4, long r5) {
        m.l("StickerPbInterfaceManager", "requestRemoveSticker, channelId=" + r4 + ", seqId=" + r5, new Object[0]);
        r.o().N(r4, new RemoveStickyReq.Builder().seq_id(Collections.singletonList(Long.valueOf(r5))).build(), new e(r4));
    }

    public final void h(@Nullable String r4, @NotNull com.yy.hiyo.channel.plugins.radio.sticker.callback.b r5) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        m.l("StickerPbInterfaceManager", "requestStickerList, channelId=" + r4, new Object[0]);
        r.o().N(r4, new GetAllStickiesReq.Builder().build(), new f(r4, this, r5));
    }

    public final void i() {
        r.o().S(this.b);
        this.a = null;
    }
}
