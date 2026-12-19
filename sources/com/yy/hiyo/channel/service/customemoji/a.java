package com.yy.hiyo.channel.service.customemoji;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.service.l;
import com.yy.appbase.service.m;
import com.yy.appbase.service.n;
import com.yy.appbase.service.q;
import com.yy.base.g;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import net.ihago.im.srv.emoji.CreateFavorReq;
import net.ihago.im.srv.emoji.CreateFavorRes;
import net.ihago.im.srv.emoji.FavorItem;
import net.ihago.im.srv.emoji.GetFavorsReq;
import net.ihago.im.srv.emoji.GetFavorsRes;
import net.ihago.im.srv.emoji.RemFavorsReq;
import net.ihago.im.srv.emoji.RemFavorsRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class a implements n {

    @NotNull
    private final String a;

    @NotNull
    private final List<FavorItem> b;
    private boolean c;
    private int d;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.service.customemoji.a$a, reason: collision with other inner class name */
    public static final class C1681a implements q {
        final /* synthetic */ a a;
        final /* synthetic */ String b;
        final /* synthetic */ l c;

        C1681a(a r1, String r2, l r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.service.p
        public void S7(@NotNull List<FavorItem> r3) {
            Intrinsics.checkNotNullParameter(r3, "emojiList");
            this.a.Wn(this.b, this.c);
        }

        @Override // com.yy.appbase.service.q
        public void j5(int r1, @NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "errorMsg");
            this.c.a(false);
        }
    }

    public static final class b extends k<CreateFavorRes> {
        final /* synthetic */ a g;
        final /* synthetic */ m h;

        b(a r1, m r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((CreateFavorRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r2, int r3) {
            super.u(r2, r3);
            if (r2 != null) goto L5;
            r2 = "UnKnown";
        L5:
            this.h.onError(r3, r2);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((CreateFavorRes) r1, r2, r4);
        }

        public void x(@NotNull CreateFavorRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, CrashHianalyticsData.MESSAGE);
            super.w(r5, r6, r8);
            com.yy.base.logger.m.l(a.d(this.g), "createCustomEmojis:" + r5.items + " code:" + r6 + " msg:" + r8, new Object[0]);
            if (r6 != 0) goto L5;
            List<FavorItem> r7 = r5.items;
            a r9 = this.g;
            Integer r10 = r5.version;
            Intrinsics.checkNotNullExpressionValue(r10, "message.version");
            a.f(r9, r10.intValue());
            List<FavorItem> r11 = this.g.l();
            Intrinsics.checkNotNullExpressionValue(r7, "createItemList");
            r11.addAll(0, r7);
            this.h.onSuccess(r7);
            z.i().l(y.a(com.yy.appbase.notify.a.g0));
            ToastUtils.l(g.b, R.string.tips_succeed);
            return;
        L5:
            if (r8 != null) goto L7;
            r8 = "UnKnown";
        L7:
            this.h.onError((int) r6, r8);
        }
    }

    public static final class c extends k<RemFavorsRes> {
        final /* synthetic */ a g;
        final /* synthetic */ List<String> h;
        final /* synthetic */ com.yy.appbase.service.g i;

        c(a r1, List<String> r2, com.yy.appbase.service.g r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((RemFavorsRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r2, int r3) {
            super.u(r2, r3);
            if (r2 != null) goto L5;
            r2 = "UnKnown";
        L5:
            this.i.onError(r3, r2);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((RemFavorsRes) r1, r2, r4);
        }

        public void x(@NotNull RemFavorsRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.w(r2, r3, r5);
            a r4 = this.g;
            Integer r6 = r2.version;
            Intrinsics.checkNotNullExpressionValue(r6, "message.version");
            a.f(r4, r6.intValue());
            a.b(this.g, this.h);
            this.i.onSuccess();
        }
    }

    public static final class d extends k<GetFavorsRes> {
        final /* synthetic */ a g;
        final /* synthetic */ q h;

        d(a r1, q r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetFavorsRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r2, int r3) {
            super.u(r2, r3);
            if (r2 != null) goto L5;
            r2 = "UnKnown";
        L5:
            this.h.j5(r3, r2);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetFavorsRes) r1, r2, r4);
        }

        public void x(@NotNull GetFavorsRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            super.w(r3, r4, r6);
            a.e(this.g, true);
            com.yy.base.logger.m.l(a.d(this.g), "msg:" + r6 + " data:" + r3.items + " lastVersion:" + a.c(this.g) + " currentVersion:" + r3.version, new Object[0]);
            a r5 = this.g;
            List<FavorItem> r7 = r3.items;
            Intrinsics.checkNotNullExpressionValue(r7, "items");
            if ((true ^ r7.isEmpty()) == false) goto L5;
            r5.l().clear();
            List<FavorItem> r8 = r5.l();
            List<FavorItem> r9 = r3.items;
            Intrinsics.checkNotNullExpressionValue(r9, "items");
            r8.addAll(r9);
        L5:
            Integer r10 = r3.version;
            Intrinsics.checkNotNullExpressionValue(r10, "message.version");
            a.f(r5, r10.intValue());
            this.h.S7(this.g.l());
        }
    }

    public a(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        this.a = "CustomEmojiService";
        this.b = new ArrayList();
    }

    public static final /* synthetic */ void b(a r0, List r1) {
        r0.h(r1);
    }

    public static final /* synthetic */ int c(a r0) {
        return r0.d;
    }

    public static final /* synthetic */ String d(a r0) {
        return r0.a;
    }

    public static final /* synthetic */ void e(a r0, boolean r1) {
        r0.c = r1;
    }

    public static final /* synthetic */ void f(a r0, int r1) {
        r0.d = r1;
    }

    private final void h(List<String> r6) {
        Iterator<String> r7 = r6.iterator();
    L4:
        if (r7.hasNext() == false) goto L12;
        String r0 = r7.next();
        Iterator<FavorItem> r1 = this.b.iterator();
        boolean r3 = false;
    L7:
        if (r1.hasNext() == false) goto L11;
        if (Intrinsics.c(r1.next().favorID, r0) == false) goto L7;
        r1.remove();
        r3 = true;
        goto L7
    L11:
        com.yy.base.logger.m.l(this.a, "deleteCacheEmoji:" + r3, new Object[0]);
        goto L4
    }

    private final FavorItem i(int r9, String r10, int r11) {
        List r1 = h.I0(r10, new char[]{'/'}, false, 0, 6, null);
        if ((!r1.isEmpty()) == false) goto L9;
        String r0 = (String) r1.get(r1.size() - 1);
        int r2 = h.m0(r0, '.', 0, false, 6, null);
        if (r2 >= 0) goto L8;
        r2 = r0.length();
    L8:
        CharSequence r3 = r0.subSequence(0, r2);
    L14:
        FavorItem r12 = new FavorItem.Builder().url(r10).width(Integer.valueOf(65535 & r11)).height(Integer.valueOf(r11 >> 16)).favorID(r3.toString()).source(Integer.valueOf(r9)).build();
        Intrinsics.checkNotNullExpressionValue(r12, "Builder()\n            .u…rce)\n            .build()");
        return r12;
    L9:
        int r4 = h.m0(r10, '.', 0, false, 6, null);
        if (r4 >= 0) goto L13;
        r4 = r10.length();
    L13:
        r3 = r10.subSequence(0, r4);
        goto L14
    }

    private final boolean n(String r3) {
        Iterator<FavorItem> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        if (Intrinsics.c(r0.next().url, r3) == false) goto L4;
        return true;
    L9:
        return false;
    }

    @Override // com.yy.appbase.service.n
    public void Gs(@NotNull List<String> r4, @NotNull com.yy.appbase.service.g r5) {
        Intrinsics.checkNotNullParameter(r4, "favorIDs");
        Intrinsics.checkNotNullParameter(r5, "callback");
        RemFavorsReq r0 = new RemFavorsReq.Builder().favorIDs(r4).build();
        r.o().M(r0, new c(this, r4, r5));
    }

    @Override // com.yy.appbase.service.n
    public boolean Wn(@NotNull String r4, @NotNull l r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r5, "callback");
        if (this.c == false) goto L13;
        Iterator<FavorItem> r0 = this.b.iterator();
    L6:
        if (r0.hasNext() == false) goto L11;
        if (Intrinsics.c(r0.next().url, r4) == false) goto L6;
        r5.a(true);
        return true;
    L11:
        r5.a(false);
        return false;
    L13:
        o(false, new C1681a(this, r4, r5));
        return false;
    }

    @Override // com.yy.appbase.service.n
    public void cq(@NotNull List<Integer> r7, @NotNull List<String> r8, @NotNull List<Integer> r9, @NotNull m r10) {
        Intrinsics.checkNotNullParameter(r7, "sources");
        Intrinsics.checkNotNullParameter(r8, "urls");
        Intrinsics.checkNotNullParameter(r9, "sizes");
        Intrinsics.checkNotNullParameter(r10, "callback");
        ArrayList r0 = new ArrayList();
        int r1 = r7.size();
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L8;
        if (n(r8.get(r2)) == true) goto L7;
        r0.add(i(r7.get(r2).intValue(), r8.get(r2), r9.get(r2).intValue()));
    L7:
        r2 = r2 + 1;
        goto L3
    L8:
        CreateFavorReq r11 = new CreateFavorReq.Builder().items(r0).build();
        r.o().M(r11, new b(this, r10));
    }

    @NotNull
    public final List<FavorItem> l() {
        return this.b;
    }

    @Override // com.yy.appbase.service.n
    public void o(boolean r3, @NotNull q r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        if (r3 == false) goto L5;
        r4.S7(this.b);
        return;
    L5:
        GetFavorsReq r5 = new GetFavorsReq.Builder().version(Integer.valueOf(this.d)).build();
        r.o().M(r5, new d(this, r4));
    }
}
