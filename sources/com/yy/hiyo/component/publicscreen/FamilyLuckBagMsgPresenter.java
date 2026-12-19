package com.yy.hiyo.component.publicscreen;

import android.text.TextUtils;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.component.publicscreen.msg.FamilyLuckBagMsg;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.family.CoffersLuckyBagReduce;
import net.ihago.money.api.family.Prize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class FamilyLuckBagMsgPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    public static final a j = null;

    @NotNull
    private String h;

    @Nullable
    private FamilyPluginScreenPresenter i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.callback.b<MyJoinChannelItem> {
        final /* synthetic */ FamilyLuckBagMsgPresenter a;

        b(FamilyLuckBagMsgPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(MyJoinChannelItem r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            com.yy.base.logger.m.l("FamilyLuckBagMsgPresenter", "initHighContributorList", new Object[0]);
        }

        public void a(@Nullable MyJoinChannelItem r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            if (r2 == null) goto L8;
            String r4 = r2.cid;
            if (r4 == null) goto L9;
            FamilyLuckBagMsgPresenter.kf(this.a, r4);
            ((com.yy.hiyo.channel.base.service.f0) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.f0.class)).b9(r4);
            return;
        L9:
            return;
        }
    }

    static {
        j = new a(null);
    }

    public FamilyLuckBagMsgPresenter() {
        this.h = "";
    }

    public static /* synthetic */ void jf(FamilyLuckBagMsgPresenter r0, CoffersLuckyBagReduce r1) {
        mf(r0, r1);
    }

    public static final /* synthetic */ void kf(FamilyLuckBagMsgPresenter r0, String r1) {
        r0.h = r1;
    }

    private final void lf() {
        ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).DJ(new b(this));
    }

    private static final void mf(FamilyLuckBagMsgPresenter r6, CoffersLuckyBagReduce r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        List<Prize> r0 = r7.prizes;
        if (r0 == null) goto L8;
        Iterator<T> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L10;
        Prize r2 = (Prize) r1.next();
        Long r3 = r7.uid;
        Intrinsics.checkNotNullExpressionValue(r3, "it.uid");
        long r4 = r3.longValue();
        String r5 = r7.fid;
        Intrinsics.checkNotNullExpressionValue(r5, "it.fid");
        Intrinsics.checkNotNullExpressionValue(r2, "prize");
        r6.nf(r4, r5, r2);
        goto L6
    L10:
        return;
    }

    private final void nf(long r10, String r12, Prize r13) {
        if (TextUtils.isEmpty(r12) == false) goto L5;
    L20:
        com.yy.base.logger.m.l("FamilyLuckBagMsgPresenter", "sendLocalMsg return familyCid = " + this.h + ", fid=" + r12, new Object[0]);
        return;
    L5:
        if (Intrinsics.c(r12, this.h) == false) goto L20;
        com.yy.hiyo.channel.base.service.e0 r14 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getChannel();
        if (r14 == null) goto L22;
        com.yy.hiyo.channel.base.service.plugin.a r15 = r14.R2();
        if (r15 == null) goto L23;
        ChannelPluginData r16 = r15.yf();
        if (r16 == null) goto L24;
        int r17 = r16.mode;
        if (ChannelDefine.b(r17) == false) goto L16;
        com.yy.hiyo.channel.cbase.publicscreen.callback.j r0 = (PublicScreenPresenter) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getPresenter(PublicScreenPresenter.class);
    L17:
        if (r0 == null) goto L25;
        Long r1 = r13.count;
        Intrinsics.checkNotNullExpressionValue(r1, "prize.count");
        FamilyLuckBagMsg r11 = j.i(r10, r1.longValue(), r13.name, ChannelDefine.b(r17));
        Intrinsics.checkNotNullExpressionValue(r11, "generateFamilyLuckMsg(ui…nelDefine.isBaseMode(it))");
        r0.b8(r11);
        return;
    L25:
        return;
    L16:
        r0 = this.i;
        goto L17
    L24:
        return;
    L23:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L6;
        lf();
        ((com.yy.hiyo.channel.base.service.f0) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.f0.class)).mH().j(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).G2(), new c(this));
        return;
    }

    public final void pf(@Nullable FamilyPluginScreenPresenter r1) {
        this.i = r1;
    }
}
