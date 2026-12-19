package com.yy.hiyo.im.session.ui.window.chattab.tab;

import android.content.Context;
import android.os.Message;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.logger.m;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.im.session.base.data.BaseTab;
import com.yy.hiyo.im.session.base.data.RedPoint;
import com.yy.hiyo.im.session.base.interfaces.g;
import com.yy.hiyo.im.session.model.ChannelEntranceSession;
import com.yy.hiyo.im.session.ui.window.chattab.page.channel.ImChannelPage;
import com.yy.hiyo.im.session.ui.window.chattab.page.channel.e;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class ChannelTab extends BaseTab {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final j _channelInfoComponent2Service$delegate;

    @NotNull
    private MyJoinChannelItem channelItem;

    @Nullable
    private ChannelEntranceSession channelSession;
    private final int defaultIconRes;
    private boolean enterChannelMark;

    @Nullable
    private String iconUrl;

    @NotNull
    private String text;

    @NotNull
    private final BaseTab.Type type;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        @SourceDebugExtension
        public static final class a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public b(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(com.yy.hiyo.channel.base.service.channelpartyactivity.b.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    static {
        Companion = new a(null);
    }

    public ChannelTab(@NotNull MyJoinChannelItem r3) {
        Intrinsics.checkNotNullParameter(r3, "channelItem");
        this.channelItem = r3;
        com.yy.hiyo.channel.base.service.j r4 = getChannel();
        if (r4 == null) goto L7;
        com.yy.hiyo.channel.base.service.channelzone.a r5 = r4.X2();
        if (r5 == null) goto L7;
        com.yy.hiyo.channel.base.service.channelzone.a.C1213a.a(r5, null, null, 3, null);
    L7:
        ServiceManagerProxy.b(new b(new AnonymousClass2(this)));
        this.iconUrl = "";
        String r6 = this.channelItem.name;
        Intrinsics.checkNotNullExpressionValue(r6, "channelItem.name");
        this.text = r6;
        this.defaultIconRes = R.drawable.ico_default_channel_cover;
        this.type = BaseTab.Type.CHANNEL;
        this._channelInfoComponent2Service$delegate = k.b(new ChannelTab$_channelInfoComponent2Service$2(this));
    }

    public static /* synthetic */ void enterChannel$default(ChannelTab r0, boolean r1, int r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L5;
        r1 = false;
    L5:
        r0.enterChannel(r1, r2);
    }

    private final com.yy.hiyo.channel.base.service.j getChannel() {
        l r0 = (l) ServiceManagerProxy.getService(l.class);
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.tm(this.channelItem.cid);
    }

    private final e get_channelInfoComponent2Service() {
        return (e) this._channelInfoComponent2Service$delegate.getValue();
    }

    @Override // com.yy.hiyo.im.session.base.data.BaseTab
    @NotNull
    public g createPageView(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        return new ImChannelPage(r2, this);
    }

    public final void enterChannel(boolean r6, int r7) {
        m.l(com.yy.appbase.extensions.b.a(this), "enterChannel showHomePage:" + r6 + " sourceType:" + r7, new Object[0]);
        this.enterChannelMark = true;
        FirstEntType r2 = FirstEntType.IM;
        if (r7 != 1) goto L5;
        String r8 = "1";
    L15:
        EnterParam r9 = EnterParam.of(this.channelItem.cid).b0(r6).Z(145).a0(new EntryInfo(r2, "4", r8)).o0("pluginType", 1).V();
        Message r10 = Message.obtain();
        r10.what = com.yy.appbase.a.d.f;
        r10.obj = r9;
        v.r().v(r10);
        return;
    L5:
        if (r7 != 2) goto L7;
        r8 = "2";
        goto L15
    L7:
        if (r7 != 3) goto L9;
        r8 = "4";
        goto L15
    L9:
        if (r7 == 4) goto L11;
        r8 = "-1";
        goto L15
    L11:
        r8 = "6";
        goto L15
    }

    @NotNull
    public final e getChannelInfoComponent2Service() {
        return get_channelInfoComponent2Service();
    }

    @NotNull
    public final MyJoinChannelItem getChannelItem() {
        return this.channelItem;
    }

    @Nullable
    public final ChannelEntranceSession getChannelSession() {
        return this.channelSession;
    }

    @Override // com.yy.hiyo.im.session.base.data.BaseTab
    public int getDefaultIconRes() {
        return this.defaultIconRes;
    }

    public final boolean getEnterChannelMark() {
        return this.enterChannelMark;
    }

    @Override // com.yy.hiyo.im.session.base.data.BaseTab
    @Nullable
    public String getIconUrl() {
        return this.channelItem.channelAvatar;
    }

    @Override // com.yy.hiyo.im.session.base.data.BaseTab
    @NotNull
    public String getText() {
        return this.text;
    }

    @Override // com.yy.hiyo.im.session.base.data.BaseTab
    @NotNull
    public BaseTab.Type getType() {
        return this.type;
    }

    public final void setChannelItem(@NotNull MyJoinChannelItem r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.channelItem = r2;
    }

    public final void setChannelSession(@Nullable ChannelEntranceSession r7) {
        this.channelSession = r7;
        if (r7 != null) goto L5;
        return;
    L5:
        if (com.yy.base.utils.g.e() == true) goto L7;
    L10:
        getRedPoint().setRedCount(r7.E());
        RedPoint r0 = getRedPoint();
        if (r7.F() != 1) goto L13;
        RedPoint.Type r8 = RedPoint.Type.RED_POINT;
    L14:
        r0.setType(r8);
        return;
    L13:
        r8 = RedPoint.Type.COUNT;
        goto L14
    L7:
        if (this.channelItem == null) goto L9;
        m.l("ChannelTab" + this.channelItem.cid, "ChannelEntranceSession redCount:%d", new Object[]{Integer.valueOf(r7.E())});
        goto L10
    L9:
        m.l("ChannelTab", "ChannelEntranceSession redCount:%d", new Object[]{Integer.valueOf(r7.E())});
        goto L10
    }

    public final void setEnterChannelMark(boolean r1) {
        this.enterChannelMark = r1;
    }

    @Override // com.yy.hiyo.im.session.base.data.BaseTab
    public void setIconUrl(@Nullable String r1) {
        this.iconUrl = r1;
    }

    @Override // com.yy.hiyo.im.session.base.data.BaseTab
    public void setText(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.text = r2;
    }
}
