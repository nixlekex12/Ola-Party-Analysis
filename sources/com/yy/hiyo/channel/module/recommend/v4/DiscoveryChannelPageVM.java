package com.yy.hiyo.channel.module.recommend.v4;

import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.DiscoveryChannelParams;
import common.Page;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class DiscoveryChannelPageVM extends androidx.lifecycle.d0 {

    @NotNull
    private final kotlin.j a;

    @NotNull
    private final androidx.lifecycle.t<DiscoveryChannelPage.c> b;

    @Nullable
    private String c;
    private final long d;

    @Nullable
    private Page f;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[DiscoveryChannelParams.From.values().length];
            r0[DiscoveryChannelParams.From.IM_SESSION.ordinal()] = 1;     // Catch: NoSuchFieldError -> L12
        L21:
            r0[DiscoveryChannelParams.From.IM_TOP_BAR.ordinal()] = 2;     // Catch: NoSuchFieldError -> L13
        L31:
            r0[DiscoveryChannelParams.From.CONTACT_GROUP_PAGE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L14
        L23:
            r0[DiscoveryChannelParams.From.CHANNEL_LIST_TAB_MODULE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L15
        L25:
            r0[DiscoveryChannelParams.From.CRAWLER_GROUP_TOP_BAR.ordinal()] = 5;     // Catch: NoSuchFieldError -> L16
        L19:
            r0[DiscoveryChannelParams.From.CHANNEL_SEARCH.ordinal()] = 6;     // Catch: NoSuchFieldError -> L17
        L27:
            r0[DiscoveryChannelParams.From.HOME_DISCOVER_PEOPLE.ordinal()] = 7;     // Catch: NoSuchFieldError -> L18
        L10:
            a = r0;
        }
    }

    public static final class b implements com.yy.appbase.callback.b<com.yy.appbase.recommend.bean.j> {
        final /* synthetic */ long a;
        final /* synthetic */ DiscoveryChannelPageVM b;

        b(long r1, DiscoveryChannelPageVM r3) {
            this.a = r1;
            this.b = r3;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.yy.appbase.recommend.bean.j r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r3, @Nullable String r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            com.yy.base.logger.m.l("DiscoveryChannelPageVM", "tabId = " + this.a + " ,  requestGroup error. code:" + r3 + " msg:" + r4, new Object[0]);
            this.b.bf().n(DiscoveryChannelPage.c.b.a);
        }

        public void a(@Nullable com.yy.appbase.recommend.bean.j r6, @NotNull Object... r7) {
            Intrinsics.checkNotNullParameter(r7, "ext");
            StringBuilder r8 = new StringBuilder();
            r8.append("tabId = ");
            r8.append(this.a);
            r8.append(" ,  page = ");
            Page r0 = null;
            if (r6 == null) goto L5;
            Page r1 = r6.f();
        L6:
            r8.append(r1);
            r8.append(",data: ");
            if (r6 == null) goto L9;
            List<com.yy.appbase.recommend.bean.c> r2 = r6.b();
        L10:
            r8.append(r2);
            com.yy.base.logger.m.l("DiscoveryChannelPageVM", r8.toString(), new Object[0]);
            androidx.lifecycle.t<DiscoveryChannelPage.c> r9 = this.b.bf();
            if (r6 == null) goto L14;
            List<com.yy.appbase.recommend.bean.c> r3 = r6.b();
            if (r3 == null) goto L14;
        L15:
            if (r6 == null) goto L17;
            Page r4 = r6.f();
        L18:
            r9.n(new DiscoveryChannelPage.c.a(r3, null, r4, this.b.Ze()));
            DiscoveryChannelPageVM r10 = this.b;
            if (r6 == null) goto L21;
            r0 = r6.f();
        L21:
            r10.ef(r0);
            return;
        L17:
            r4 = null;
        L14:
            r3 = kotlin.collections.r.m();
            goto L15
        L9:
            r2 = null;
            goto L10
        L5:
            r1 = null;
            goto L6
        }
    }

    public DiscoveryChannelPageVM() {
        this.a = kotlin.k.b(DiscoveryChannelPageVM$channelService$2.INSTANCE);
        this.b = new androidx.lifecycle.t();
        this.d = 20;
    }

    private final com.yy.hiyo.channel.base.l Ye() {
        Object r0 = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-channelService>(...)");
        return (com.yy.hiyo.channel.base.l) r0;
    }

    public static /* synthetic */ void df(DiscoveryChannelPageVM r0, long r1, boolean r3, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L5;
        r3 = false;
    L5:
        r0.cf(r1, r3);
    }

    public final void Xe(@NotNull String r8, boolean r9, @NotNull DiscoveryChannelParams.From r10) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.Notification.CHANNEL_ID);
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.FROM);
        this.c = r8;
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.f;
        int r1 = 58;
        switch(a.a[r10.ordinal()]) {
            case 1: goto L11;
            case 2: goto L10;
            case 3: goto L9;
            case 4: goto L8;
            case 5: goto L7;
            case 6: goto L6;
            case 7: goto L5;
            default: goto L4;
        };
    L4:
        String r11 = "0";
    L12:
        EnterParam r12 = EnterParam.obtain(r8, r1);
        r12.joinChannel = r9;
        r12.joinMemberFrom = r11;
        r12.entryInfo = new EntryInfo(FirstEntType.FIND_CHANNEL, null, null, 6, null);
        r0.obj = r12;
        com.yy.framework.core.v.r().v(r0);
        return;
    L5:
        r1 = 119;
        r11 = "75";
        goto L12
    L6:
        r11 = "56";
        goto L12
    L7:
        r11 = "55";
        goto L12
    L8:
        r11 = "54";
        goto L12
    L9:
        r1 = EnterParam.e.c;
        r11 = "52";
        goto L12
    L10:
        r1 = EnterParam.e.b;
        r11 = "51";
        goto L12
    L11:
        r11 = "53";
        goto L12
    }

    @Nullable
    public final Page Ze() {
        return this.f;
    }

    public final long af() {
        return this.d;
    }

    @NotNull
    public final androidx.lifecycle.t<DiscoveryChannelPage.c> bf() {
        return this.b;
    }

    public final void cf(long r8, boolean r10) {
        DiscoveryChannelPage.c r0 = this.b.f();
        DiscoveryChannelPage.c.C1496c r1 = DiscoveryChannelPage.c.C1496c.a;
        if (Intrinsics.c(r0, r1) == false) goto L5;
        return;
    L5:
        if (r10 == false) goto L7;
    L8:
        this.f = new Page(0L, 0L, Long.valueOf(this.d), 0L);
    L9:
        this.b.q(r1);
        Ye().El(r8, this.f, new b(r8, this));
        return;
    L7:
        if (this.f != null) goto L9;
        goto L8
    }

    public final void ef(@Nullable Page r1) {
        this.f = r1;
    }

    public final void ff() {
        String r0 = this.c;
        if (r0 == null) goto L13;
        long r1 = com.yy.appbase.account.b.n();
        boolean r2 = Ye().tm(r0).t3().x4(r1);
        DiscoveryChannelPage.c r3 = this.b.f();
        if ((r3 instanceof DiscoveryChannelPage.c.a) == false) goto L13;
        DiscoveryChannelPage.c.a r4 = (DiscoveryChannelPage.c.a) r3;
        Iterator<com.yy.appbase.recommend.bean.c> r5 = r4.b().iterator();
        int r6 = 0;
    L8:
        if (r5.hasNext() == false) goto L13;
        int r7 = r6 + 1;
        com.yy.appbase.recommend.bean.c r8 = r5.next();
        if (Intrinsics.c(r8.getId(), r0) == true) goto L11;
        r6 = r7;
        goto L8
    L11:
        r8.setJoined(r2);
        this.b.q(new DiscoveryChannelPage.c.a(r4.b(), new DiscoveryChannelPage.b.a(r6), null, null, 12, null));
    L13:
        this.c = null;
    }
}
