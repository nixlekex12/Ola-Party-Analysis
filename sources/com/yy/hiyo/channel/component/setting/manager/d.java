package com.yy.hiyo.channel.component.setting.manager;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.framework.core.v;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.CommonPostItemInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.PostImage;
import com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo;
import com.yy.hiyo.bbs.base.callback.o;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.weight.YYPlaceHolderView;
import common.Page;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class d {

    @Nullable
    private final YYPlaceHolderView a;

    @NotNull
    private Context b;

    @NotNull
    private String c;
    private int d;

    @NotNull
    private ChannelDetailInfo e;

    @NotNull
    private final String f;

    @Nullable
    private com.yy.hiyo.channel.component.setting.widget.e g;

    @NotNull
    private a h;

    @NotNull
    private o i;

    @Nullable
    private b j;
    private int k;

    public interface a {
        void a();
    }

    public interface b {
        void a();
    }

    @SourceDebugExtension
    public static final class c implements o {
        final /* synthetic */ d a;
        final /* synthetic */ ChannelDetailInfo b;

        c(d r1, ChannelDetailInfo r2) {
            this.a = r1;
            this.b = r2;
        }

        public static /* synthetic */ void b(long r0, List r2, d r3, ArrayList r4, ArrayList r5, ChannelDetailInfo r6) {
            d(r0, r2, r3, r4, r5, r6);
        }

        private static final void d(long r4, List r6, d r7, ArrayList r8, ArrayList r9, ChannelDetailInfo r10) {
            Intrinsics.checkNotNullParameter(r7, "this$0");
            Intrinsics.checkNotNullParameter(r8, "$allAlbumList");
            Intrinsics.checkNotNullParameter(r9, "$userAlbumList");
            Intrinsics.checkNotNullParameter(r10, "$channelInfo");
            if (r4 <= 0) goto L26;
            if (r6 == null) goto L26;
            if (r6.size() <= 0) goto L26;
            BasePostInfo.b r5 = ((BasePostInfo) r6.get(0)).getExtData();
            boolean r0 = true;
            if (r5 != null) goto L10;
        L12:
            r0 = false;
        L13:
            if (r0 == false) goto L15;
            d.a(r7, r8, (BasePostInfo) r6.get(0));
            r6.remove(0);
        L15:
            Iterator r11 = r6.iterator();
        L17:
            if (r11.hasNext() == false) goto L25;
            BasePostInfo r12 = (BasePostInfo) r11.next();
            Long r13 = r12.getCreatorUid();
            long r1 = r10.baseInfo.ownerUid;
            if (r13 == null) goto L24;
            if (r13.longValue() != r1) goto L24;
            d.a(r7, r8, r12);
        L24:
            d.a(r7, r9, r12);
            goto L17
        L25:
            r8.addAll(r9);
            d.f(r7, r8);
            return;
        L10:
            if (r5.d() != true) goto L12;
        L26:
            d.f(r7, new ArrayList());
        }

        @Override // com.yy.hiyo.bbs.base.callback.o
        public void a(@Nullable String r4, int r5) {
            com.yy.base.logger.m.l(d.d(this.a), "IAlbumInfoCallback reason=%s, code=%s", new Object[]{r4, Integer.valueOf(r5)});
        }

        @Override // com.yy.hiyo.bbs.base.callback.o
        public void c(final long r12, @Nullable final List<BasePostInfo> r14) {
            com.yy.base.logger.m.l(d.d(this.a), "IAlbumInfoCallback total=%s", new Object[]{Long.valueOf(r12)});
            final ArrayList r8 = new ArrayList();
            final ArrayList r9 = new ArrayList();
            final d r7 = this.a;
            final ChannelDetailInfo r10 = this.b;
            u.W(new e(r12, r14, r7, r8, r9, r10));
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.setting.manager.d$d, reason: collision with other inner class name */
    public static final class C1356d implements a {
        final /* synthetic */ ChannelDetailInfo a;
        final /* synthetic */ d b;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.setting.manager.d$d$a */
        public static final class a implements com.yy.appbase.callback.b<MyJoinChannelItem> {
            final /* synthetic */ ChannelDetailInfo a;
            final /* synthetic */ d b;

            a(ChannelDetailInfo r1, d r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.appbase.callback.b
            public /* bridge */ /* synthetic */ void O1(MyJoinChannelItem r1, Object[] r2) {
                a(r1, r2);
            }

            @Override // com.yy.appbase.callback.b
            public void W8(int r3, @Nullable String r4, @NotNull Object... r5) {
                Intrinsics.checkNotNullParameter(r5, "ext");
                com.yy.base.logger.m.d(d.d(this.b), "getMyJoinedFamilyChannel errCode:" + r3 + ", msg:" + r4, new Object[0]);
            }

            public void a(@Nullable MyJoinChannelItem r3, @NotNull Object... r4) {
                Intrinsics.checkNotNullParameter(r4, "ext");
                if (r3 == null) goto L5;
                String r5 = r3.cid;
            L7:
                if (p1.m(r5, this.a.baseInfo.getChannelId()) == false) goto L9;
                d r6 = this.b;
                boolean r7 = false;
                String r0 = "";
            L10:
                C1356d.b(r6, r7, r0);
                return;
            L9:
                r6 = this.b;
                r7 = true;
                r0 = this.a.baseInfo.getChannelId();
                Intrinsics.checkNotNullExpressionValue(r0, "channelInfo.baseInfo.channelId");
                goto L10
            L5:
                r5 = null;
                goto L7
            }
        }

        C1356d(ChannelDetailInfo r1, d r2) {
            this.a = r1;
            this.b = r2;
        }

        public static final /* synthetic */ void b(d r0, boolean r1, String r2) {
            c(r0, r1, r2);
        }

        private static final void c(d r2, boolean r3, String r4) {
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "set_pg_post_model_click"));
            b r5 = r2.i();
            if (r5 == null) goto L5;
            r5.a();
        L5:
            Bundle r6 = new Bundle();
            r6.putBoolean("is_show_join", d.e(r2, d.c(r2)));
            r6.putBoolean("show_family_ban_dialog", r3);
            Message r7 = Message.obtain();
            r7.what = com.yy.appbase.a.C0726a.c;
            r7.arg1 = d.c(r2);
            r7.arg2 = 0;
            r7.obj = d.b(r2);
            r7.setData(r6);
            v.r().v(r7);
        }

        @Override // com.yy.hiyo.channel.component.setting.manager.d.a
        public void a() {
            if (Intrinsics.c("hago.family", this.a.baseInfo.source) == false) goto L5;
            ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).DJ(new a(this.a, this.b));
            return;
        L5:
            c(this.b, false, "");
        }
    }

    public d(@NotNull Context r2, int r3, @NotNull ChannelDetailInfo r4, @Nullable YYPlaceHolderView r5) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r4, "channelInfo");
        this.a = r5;
        this.b = r2;
        String r6 = r4.baseInfo.getChannelId();
        Intrinsics.checkNotNullExpressionValue(r6, "channelInfo.baseInfo.channelId");
        this.c = r6;
        this.d = r3;
        this.e = r4;
        this.f = "BbsSettingPostPresenter";
        this.h = new C1356d(r4, this);
        this.i = new c(this, r4);
        h();
    }

    public static final /* synthetic */ void a(d r0, ArrayList r1, BasePostInfo r2) {
        r0.g(r1, r2);
    }

    public static final /* synthetic */ ChannelDetailInfo b(d r0) {
        return r0.e;
    }

    public static final /* synthetic */ int c(d r0) {
        return r0.d;
    }

    public static final /* synthetic */ String d(d r0) {
        return r0.f;
    }

    public static final /* synthetic */ boolean e(d r0, int r1) {
        return r0.k(r1);
    }

    public static final /* synthetic */ void f(d r0, List r1) {
        r0.n(r1);
    }

    private final void g(ArrayList<com.yy.hiyo.channel.component.setting.data.d> r3, BasePostInfo r4) {
        if ((r4 instanceof CommonPostItemInfo) == false) goto L36;
        CommonPostItemInfo r5 = (CommonPostItemInfo) r4;
        String r1 = null;
        if (r5.getImageSection() == null) goto L23;
        com.yy.hiyo.bbs.base.bean.sectioninfo.m r0 = r5.getImageSection();
        if (r0 == null) goto L9;
        ArrayList<PostImage> r2 = r0.a();
    L10:
        if (r2 == null) goto L23;
        com.yy.hiyo.bbs.base.bean.sectioninfo.m r6 = r5.getImageSection();
        if (r6 == null) goto L16;
        ArrayList<PostImage> r7 = r6.a();
        if (r7 == null) goto L16;
        Integer r8 = Integer.valueOf(r7.size());
    L17:
        Intrinsics.e(r8);
        if (r8.intValue() <= 0) goto L23;
        com.yy.hiyo.bbs.base.bean.sectioninfo.m r9 = r5.getImageSection();
        Intrinsics.e(r9);
        ArrayList<PostImage> r10 = r9.a();
        Intrinsics.e(r10);
        String r11 = r10.get(0).getMUrl();
        if (r.e(r11) == true) goto L37;
        r3.add(new com.yy.hiyo.channel.component.setting.data.d(r11, false));
        return;
    L37:
        return;
    L16:
        r8 = null;
        goto L17
    L9:
        r2 = null;
    L23:
        if (r5.getVideoSection() == null) goto L39;
        VideoSectionInfo r12 = r5.getVideoSection();
        if (r12 == null) goto L27;
        String r13 = r12.getMSnap();
    L28:
        if (r13 == null) goto L40;
        VideoSectionInfo r14 = r5.getVideoSection();
        if (r14 == null) goto L33;
        r1 = r14.getMSnap();
    L33:
        if (r.e(r1) == true) goto L41;
        r3.add(new com.yy.hiyo.channel.component.setting.data.d(r1, true));
        return;
    L41:
        return;
    L40:
        return;
    L27:
        r13 = null;
        goto L28
    L39:
        return;
    }

    private final void h() {
        Page r0 = new Page.Builder().limit(8L).offset(0L).snap(0L).build();
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L8;
        com.yy.hiyo.bbs.base.service.g r2 = (com.yy.hiyo.bbs.base.service.g) r1.U(com.yy.hiyo.bbs.base.service.g.class);
        if (r2 == null) goto L9;
        Intrinsics.checkNotNullExpressionValue(r0, "page");
        r2.OA(r0, this.c, this.i);
        return;
    L9:
        return;
    }

    private final boolean k(int r3) {
        if (r3 != 1) goto L5;
        return true;
    L5:
        if (r3 == (-1)) goto L10;
        return false;
    L10:
        return true;
    }

    private final void n(List<com.yy.hiyo.channel.component.setting.data.d> r4) {
        YYPlaceHolderView r0 = this.a;
        if (r0 == null) goto L12;
        if (com.yy.appbase.util.u.j(r0) == false) goto L7;
        return;
    L7:
        if (r0.getContentView() == null) goto L12;
        if (com.yy.appbase.util.u.j(r0.getContentView()) == false) goto L12;
        return;
    L12:
        if (this.g != null) goto L39;
        com.yy.hiyo.channel.component.setting.widget.e r1 = new com.yy.hiyo.channel.component.setting.widget.e(this.b);
        this.g = r1;
        Intrinsics.e(r1);
        YYPlaceHolderView r2 = this.a;
        int r3 = 0;
        if (r2 != null) goto L16;
        Boolean r5 = null;
    L22:
        if (com.yy.appbase.extension.a.a(r5) == true) goto L25;
        r3 = 8;
    L25:
        r1.setVisibility(r3);
        YYPlaceHolderView r6 = this.a;
        if (r6 == null) goto L28;
        com.yy.hiyo.channel.component.setting.widget.e r7 = this.g;
        Intrinsics.e(r7);
        r6.c(r7);
    L28:
        com.yy.hiyo.channel.component.setting.widget.e r8 = this.g;
        if (r8 == null) goto L31;
        r8.setProfileBbsListener(this.h);
    L31:
        int r9 = this.k;
        if (r9 <= 0) goto L36;
        com.yy.hiyo.channel.component.setting.widget.e r10 = this.g;
        if (r10 == null) goto L39;
        r10.B(r9);
        goto L39
    L36:
        com.yy.hiyo.channel.component.setting.widget.e r11 = this.g;
        if (r11 == null) goto L39;
        r11.z();
        goto L39
    L16:
        if (r2.getVisibility() != 0) goto L18;
        boolean r12 = true;
    L19:
        r5 = Boolean.valueOf(r12);
        goto L22
    L18:
        r12 = false;
    L39:
        com.yy.hiyo.channel.component.setting.widget.e r13 = this.g;
        if (r13 == null) goto L44;
        r13.setData(r4);
        return;
    }

    @Nullable
    public final b i() {
        return this.j;
    }

    public final void j() {
        this.k = 0;
        com.yy.hiyo.channel.component.setting.widget.e r0 = this.g;
        if (r0 == null) goto L6;
        r0.z();
        return;
    }

    public final void l(@Nullable b r1) {
        this.j = r1;
    }

    public final void m(int r2) {
        this.k = r2;
        com.yy.hiyo.channel.component.setting.widget.e r0 = this.g;
        if (r0 == null) goto L6;
        r0.B(r2);
        return;
    }

    public final void o(@NotNull ChannelDetailInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "info");
        this.e = r2;
    }
}
