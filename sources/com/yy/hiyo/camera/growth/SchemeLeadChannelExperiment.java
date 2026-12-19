package com.yy.hiyo.camera.growth;

import android.os.Message;
import android.util.Pair;
import biz.PluginType;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.growth.AbsExperiment;
import com.yy.appbase.growth.f;
import com.yy.appbase.growth.l;
import com.yy.appbase.growth.m;
import com.yy.framework.core.y;
import com.yy.hiyo.annotations.GrowthExperimentCreator;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import com.yy.weight.YYPlaceHolderView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.api.rrec.ChRecom4SchemeReq;
import net.ihago.room.api.rrec.ChRecom4SchemeRes;
import net.ihago.room.api.rrec.ECategory;
import net.ihago.room.api.rrec.RoomTabItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class SchemeLeadChannelExperiment extends AbsExperiment {

    @Nullable
    private Integer l;

    @Nullable
    private String m;

    @Nullable
    private WeakReference<YYPlaceHolderView> n;

    @Nullable
    private m o;

    @GrowthExperimentCreator
    public static final class SchemeLeadChannelExperimentCreator extends com.yy.appbase.growth.d {
        public SchemeLeadChannelExperimentCreator() {
        }

        @Override // com.yy.appbase.growth.d
        @NotNull
        protected AbsExperiment p() {
            return new SchemeLeadChannelExperiment();
        }

        @Override // com.yy.appbase.growth.d
        protected boolean s() {
            return true;
        }

        @Override // com.yy.appbase.growth.d
        public boolean t() {
            return false;
        }

        @Override // com.yy.appbase.growth.d
        protected boolean y() {
            return true;
        }
    }

    public static final class a extends k<ChRecom4SchemeRes> {
        final /* synthetic */ Function1<d, Unit> g;
        final /* synthetic */ int h;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super d, Unit> r1, int r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean d() {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((ChRecom4SchemeRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            com.yy.base.logger.m.d("SchemeLeadChannelExperiment", "requestChannel error reason: " + r3 + ", code: " + r4, new Object[0]);
            this.g.invoke(null);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((ChRecom4SchemeRes) r1, r2, r4);
        }

        public void x(@NotNull ChRecom4SchemeRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, "res");
            super.w(r5, r6, r8);
            if (q(r6) == false) goto L29;
            d r7 = new d();
            if (this.h != ECategory.EKTV.getValue()) goto L7;
            PluginType r9 = PluginType.PT_KTV;
        L8:
            r7.g(r9.getValue());
            r7.i(r5.content);
            ArrayList r10 = new ArrayList();
            List<RoomTabItem> r11 = r5.channel;
            if (r11 == null) goto L28;
            Iterator<RoomTabItem> r12 = r11.iterator();
        L12:
            if (r12.hasNext() == false) goto L28;
            RoomTabItem r13 = r12.next();
            d.a r0 = new d.a();
            r0.d(r13.id);
            Integer r2 = r13.plugin_type;
            int r3 = PluginType.PT_RADIO.getValue();
            if (r2 != null) goto L17;
        L26:
            r0.f(r13.url);
        L27:
            Integer r14 = r13.plugin_type;
            Intrinsics.checkNotNullExpressionValue(r14, "item.plugin_type");
            r0.e(r14.intValue());
            r10.add(r0);
            goto L12
        L17:
            if (r2.intValue() != r3) goto L26;
            r0.f(r13.video_cover);
            String r4 = r0.c();
            if (r4 != null) goto L21;
        L24:
            boolean r15 = true;
        L25:
            if (r15 == false) goto L27;
        L21:
            if (r4.length() == 0) goto L24;
            r15 = false;
        L28:
            r7.f(r10);
            Function1<d, Unit> r16 = this.g;
        L30:
            r16.invoke(r7);
            return;
        L7:
            r9 = PluginType.PT_RADIO;
            goto L8
        L29:
            com.yy.base.logger.m.d("SchemeLeadChannelExperiment", "requestChannel error reason: " + r8 + ", code: " + r6, new Object[0]);
            r16 = this.g;
            r7 = null;
            goto L30
        }
    }

    public SchemeLeadChannelExperiment() {
    }

    private final void S(Message r10) {
        Object r0 = r10.obj;
        if ((r0 instanceof f) == false) goto L5;
        f r1 = (f) r0;
    L7:
        if (r1 != null) goto L10;
        com.yy.base.logger.m.w("SchemeLeadChannelExperiment", "enter fail, param is null", new Object[0]);
        return;
    L10:
        Object r4 = r1.b();
        if ((r4 instanceof Pair) == false) goto L13;
        Pair r5 = (Pair) r4;
        Object r6 = r5.first;
        Object r7 = r5.second;
        r4 = r6;
    L15:
        if ((r4 instanceof YYPlaceHolderView) == false) goto L40;
        Integer r8 = this.l;
        int r9 = r10.what;
        if (r8 == null) goto L29;
        if (r8.intValue() != r9) goto L29;
        WeakReference<YYPlaceHolderView> r11 = this.n;
        if (r11 == null) goto L24;
        YYPlaceHolderView r12 = r11.get();
    L25:
        if (r12 == null) goto L29;
        com.yy.base.logger.m.w("SchemeLeadChannelExperiment", "enter fail, 已经进入过实验，不需要重复请求", new Object[0]);
        return;
    L24:
        r12 = null;
    L29:
        if (r10.what == l.M) goto L31;
    L39:
        this.n = new WeakReference(r4);
        this.l = Integer.valueOf(r10.what);
        m r2 = r1.a();
        this.o = r2;
        T(r10.what, (YYPlaceHolderView) r4, r2);
        return;
    L31:
        if ((r7 instanceof String) == true) goto L33;
        com.yy.base.logger.m.w("SchemeLeadChannelExperiment", "enter fail, 浏览器来源判断失败，链接为空", new Object[0]);
        return;
    L33:
        if (Intrinsics.c(this.m, r7) == true) goto L36;
        com.yy.base.logger.m.w("SchemeLeadChannelExperiment", "enter fail, 浏览器来源判断失败，链接跟之前不一样，last: " + this.m + ", now: " + r7, new Object[0]);
        return;
    L36:
        this.m = null;
        goto L39
    L40:
        com.yy.base.logger.m.w("SchemeLeadChannelExperiment", "enter fail, placeHolder is null", new Object[0]);
        return;
    L13:
        r7 = null;
        goto L15
    L5:
        r1 = null;
        goto L7
    }

    private final void T(final int r3, final YYPlaceHolderView r4, final m r5) {
        if (r3 != l.N) goto L5;
        ECategory r0 = ECategory.EKTV;
    L6:
        U(r0.getValue(), new SchemeLeadChannelExperiment$handleEnter$1(r5, r3, r4));
        return;
    L5:
        r0 = ECategory.ERadioVideo;
        goto L6
    }

    private final void U(int r4, Function1<? super d, Unit> r5) {
        ChRecom4SchemeReq r0 = new ChRecom4SchemeReq.Builder().cat_id(Integer.valueOf(r4)).build();
        r.o().H(r0, new a(r5, r4));
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    public void E(@NotNull Message r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        int r0 = r3.what;
        if (r0 != l.M) goto L7;
        Object r1 = r3.obj;
        if ((r1 instanceof String) == false) goto L12;
        this.m = (String) r1;
        return;
    L12:
        S(r3);
        return;
    L7:
        int r2 = l.R;
        if (r0 != r2) goto L12;
        m r4 = this.o;
        if (r4 == null) goto L15;
        r4.u(Integer.valueOf(r2));
        return;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    @Nullable
    public Object F(@NotNull Message r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        if (r2.what != l.Q) goto L7;
        K();
        return null;
    L7:
        return null;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    public void G(@NotNull y r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.NOTIFICATION);
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    protected void I() {
        this.l = null;
        this.n = null;
        this.o = null;
    }
}
