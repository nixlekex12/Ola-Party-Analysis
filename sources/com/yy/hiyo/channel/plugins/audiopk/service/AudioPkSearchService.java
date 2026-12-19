package com.yy.hiyo.channel.plugins.audiopk.service;

import com.squareup.wire.AndroidMessage;
import com.yy.base.event.kvo.list.KvoPageList;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.plugins.audiopk.invite.data.AudioPkSearchModuleData;
import com.yy.hiyo.proto.callback.d;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import common.Page;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.roompk.ChannelInfo;
import net.ihago.channel.srv.roompk.SearchChannelReq;
import net.ihago.channel.srv.roompk.SearchChannelRes;
import net.ihago.channel.srv.roompk.SearchUserReq;
import net.ihago.channel.srv.roompk.SearchUserRes;
import net.ihago.channel.srv.roompk.UserInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class AudioPkSearchService extends com.yy.hiyo.channel.plugins.audiopk.service.base.a {

    @NotNull
    private final j d;

    @NotNull
    private final r.d f;

    @NotNull
    private final r.d g;

    @SourceDebugExtension
    public static final class a extends k<SearchChannelRes> {
        final /* synthetic */ com.yy.appbase.callback.b<T> g;
        final /* synthetic */ AudioPkSearchService h;

        a(com.yy.appbase.callback.b<T> r1, AudioPkSearchService r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((SearchChannelRes) r1, r2, r4);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            com.yy.appbase.callback.b<T> r0 = this.g;
            if (r0 == 0) goto L5;
            r0.W8(r5, r4, new Object[0]);
        L5:
            m.d("FTAPkAudioPkSearchService", "reqSearchChannel onError code: %d, reason: %s", new Object[]{Integer.valueOf(r5), r4});
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((SearchChannelRes) r1, r2, r4);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public void x(@NotNull SearchChannelRes r20, long r21, @Nullable String r23) {
            Intrinsics.checkNotNullParameter(r20, "res");
            if (r.u(r21) == false) goto L12;
            ArrayList r8 = new ArrayList();
            List<ChannelInfo> r3 = r20.infos;
            Intrinsics.checkNotNullExpressionValue(r3, "res.infos");
            Iterator<T> r4 = r3.iterator();
        L6:
            if (r4.hasNext() == false) goto L8;
            ChannelInfo r7 = (ChannelInfo) r4.next();
            String r10 = r7.cid;
            Intrinsics.checkNotNullExpressionValue(r10, "it.cid");
            String r11 = r7.vcid;
            Intrinsics.checkNotNullExpressionValue(r11, "it.vcid");
            String r12 = r7.name;
            Intrinsics.checkNotNullExpressionValue(r12, "it.name");
            String r13 = r7.avatar;
            Intrinsics.checkNotNullExpressionValue(r13, "it.avatar");
            Long r9 = r7.onlines;
            Intrinsics.checkNotNullExpressionValue(r9, "it.onlines");
            long r15 = r9.longValue();
            Integer r14 = r7.status;
            Intrinsics.checkNotNullExpressionValue(r14, "it.status");
            r8.add(new com.yy.hiyo.channel.plugins.audiopk.invite.data.j(r10, r11, r12, r13, r15, r14.intValue()));
            goto L6
        L8:
            com.yy.appbase.callback.b<T> r5 = this.g;
            if (r5 == 0) goto L11;
            r5.O1(r20, new Object[]{Long.valueOf(r21), r23});
        L11:
            KvoPageList<com.yy.hiyo.channel.plugins.audiopk.invite.data.j> r16 = AudioPkSearchService.ci(this.h).getRoomSearchResultList();
            Long r2 = r20.page.snap;
            Intrinsics.checkNotNullExpressionValue(r2, "res.page.snap");
            long r17 = r2.longValue();
            Long r6 = r20.page.limit;
            Intrinsics.checkNotNullExpressionValue(r6, "res.page.limit");
            long r18 = r6.longValue();
            Long r19 = r20.page.total;
            Intrinsics.checkNotNullExpressionValue(r19, "res.page.total");
            long r110 = r19.longValue();
            long r22 = AudioPkSearchService.Zh(this.h).a;
            Long r24 = r20.page.offset;
            Intrinsics.checkNotNullExpressionValue(r24, "res.page.offset");
            r16.combineList(r8, r17, r18, r110, r22, r24.longValue());
            r.d r25 = AudioPkSearchService.Zh(this.h);
            Long r26 = r20.page.snap;
            Intrinsics.checkNotNullExpressionValue(r26, "res.page.snap");
            r25.a = r26.longValue();
            r.d r27 = AudioPkSearchService.Zh(this.h);
            Long r28 = r20.page.offset;
            Intrinsics.checkNotNullExpressionValue(r28, "res.page.offset");
            r27.b = r28.longValue();
            r.d r29 = AudioPkSearchService.Zh(this.h);
            Long r30 = r20.page.total;
            Intrinsics.checkNotNullExpressionValue(r30, "res.page.total");
            r29.d = r30.longValue();
            r.d r31 = AudioPkSearchService.Zh(this.h);
            Long r1 = r20.page.limit;
            Intrinsics.checkNotNullExpressionValue(r1, "res.page.limit");
            r31.c = r1.longValue();
            return;
        L12:
            com.yy.appbase.callback.b<T> r32 = this.g;
            if (r32 == 0) goto L15;
            r32.W8((int) r21, r23, new Object[0]);
        L15:
            m.d("FTAPkAudioPkSearchService", "reqSearchChannel onError code: %d, reason: %s", new Object[]{Long.valueOf(r21), r23});
        }
    }

    @SourceDebugExtension
    public static final class b extends k<SearchUserRes> {
        final /* synthetic */ com.yy.appbase.callback.b<T> g;
        final /* synthetic */ AudioPkSearchService h;

        b(com.yy.appbase.callback.b<T> r1, AudioPkSearchService r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((SearchUserRes) r1, r2, r4);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            com.yy.appbase.callback.b<T> r0 = this.g;
            if (r0 == 0) goto L5;
            r0.W8(r5, r4, new Object[0]);
        L5:
            m.d("FTAPkAudioPkSearchService", "reqSearchUser onError code: %d, reason: %s", new Object[]{Integer.valueOf(r5), r4});
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((SearchUserRes) r1, r2, r4);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public void x(@NotNull SearchUserRes r20, long r21, @Nullable String r23) {
            Intrinsics.checkNotNullParameter(r20, "res");
            if (r.u(r21) == false) goto L12;
            ArrayList r8 = new ArrayList();
            List<UserInfo> r3 = r20.infos;
            Intrinsics.checkNotNullExpressionValue(r3, "res.infos");
            Iterator<T> r4 = r3.iterator();
        L6:
            if (r4.hasNext() == false) goto L8;
            UserInfo r7 = (UserInfo) r4.next();
            Long r9 = r7.uid;
            Intrinsics.checkNotNullExpressionValue(r9, "it.uid");
            long r10 = r9.longValue();
            String r12 = r7.nick;
            Intrinsics.checkNotNullExpressionValue(r12, "it.nick");
            String r13 = r7.avatar;
            Intrinsics.checkNotNullExpressionValue(r13, "it.avatar");
            Integer r11 = r7.status;
            Intrinsics.checkNotNullExpressionValue(r11, "it.status");
            r8.add(new com.yy.hiyo.channel.plugins.audiopk.invite.data.k(r10, r12, r13, r11.intValue(), r7.vid, r7.sex));
            goto L6
        L8:
            com.yy.appbase.callback.b<T> r5 = this.g;
            if (r5 == 0) goto L11;
            r5.O1(r20, new Object[]{Long.valueOf(r21), r23});
        L11:
            KvoPageList<com.yy.hiyo.channel.plugins.audiopk.invite.data.k> r14 = AudioPkSearchService.ci(this.h).getUserSearchResultList();
            Long r2 = r20.page.snap;
            Intrinsics.checkNotNullExpressionValue(r2, "res.page.snap");
            long r15 = r2.longValue();
            Long r6 = r20.page.limit;
            Intrinsics.checkNotNullExpressionValue(r6, "res.page.limit");
            long r16 = r6.longValue();
            Long r17 = r20.page.total;
            Intrinsics.checkNotNullExpressionValue(r17, "res.page.total");
            long r18 = r17.longValue();
            long r19 = AudioPkSearchService.bi(this.h).a;
            Long r22 = r20.page.offset;
            Intrinsics.checkNotNullExpressionValue(r22, "res.page.offset");
            r14.combineList(r8, r15, r16, r18, r19, r22.longValue());
            r.d r24 = AudioPkSearchService.bi(this.h);
            Long r25 = r20.page.snap;
            Intrinsics.checkNotNullExpressionValue(r25, "res.page.snap");
            r24.a = r25.longValue();
            r.d r26 = AudioPkSearchService.bi(this.h);
            Long r27 = r20.page.offset;
            Intrinsics.checkNotNullExpressionValue(r27, "res.page.offset");
            r26.b = r27.longValue();
            r.d r28 = AudioPkSearchService.bi(this.h);
            Long r29 = r20.page.total;
            Intrinsics.checkNotNullExpressionValue(r29, "res.page.total");
            r28.d = r29.longValue();
            r.d r30 = AudioPkSearchService.bi(this.h);
            Long r1 = r20.page.limit;
            Intrinsics.checkNotNullExpressionValue(r1, "res.page.limit");
            r30.c = r1.longValue();
            return;
        L12:
            com.yy.appbase.callback.b<T> r31 = this.g;
            if (r31 == 0) goto L15;
            r31.W8((int) r21, r23, new Object[0]);
        L15:
            m.d("FTAPkAudioPkSearchService", "reqSearchUser onError code: %d, reason: %s", new Object[]{Long.valueOf(r21), r23});
        }
    }

    public AudioPkSearchService(@NotNull com.yy.hiyo.channel.base.service.j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        super(r2);
        this.d = kotlin.k.b(AudioPkSearchService$mData$2.INSTANCE);
        this.f = new r.d();
        this.g = new r.d();
    }

    public static final /* synthetic */ r.d Zh(AudioPkSearchService r0) {
        return r0.g;
    }

    public static final /* synthetic */ r.d bi(AudioPkSearchService r0) {
        return r0.f;
    }

    public static final /* synthetic */ AudioPkSearchModuleData ci(AudioPkSearchService r0) {
        return r0.fi();
    }

    private final AudioPkSearchModuleData fi() {
        return (AudioPkSearchModuleData) this.d.getValue();
    }

    private final <T> void gi(String r1, boolean r2, Page r3, com.yy.appbase.callback.b<T> r4) {
        si(new SearchChannelReq.Builder().keyword(r1).page(r3).build(), new a(r4, this));
    }

    private final <T> void hi(String r1, boolean r2, Page r3, com.yy.appbase.callback.b<T> r4) {
        si(new SearchUserReq.Builder().keyword(r1).page(r3).build(), new b(r4, this));
    }

    private final void ki() {
        r.d r0 = this.g;
        r0.c = 0;
        r0.a = 0;
        r0.b = 0;
        r0.d = 0;
    }

    private final void oi() {
        r.d r0 = this.f;
        r0.c = 0;
        r0.a = 0;
        r0.b = 0;
        r0.d = 0;
    }

    private final <REQ extends AndroidMessage<REQ, ?>, RES extends AndroidMessage<RES, ?>> void si(REQ r3, d<RES> r4) {
        r.o().N(this.a.e(), r3, r4);
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.service.base.a
    @NotNull
    public AudioPkSearchModuleData Nh() {
        return fi();
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.service.base.a
    public <T> void Th(int r4, @Nullable com.yy.appbase.callback.b<T> r5) {
        if (r4 != 1) goto L5;
        String r6 = fi().getCurSearchContent();
        Page r0 = r.z(this.f);
        Intrinsics.checkNotNullExpressionValue(r0, "obtainPage(curUserPage)");
        hi(r6, false, r0, r5);
        return;
    L5:
        if (r4 != 2) goto L11;
        String r7 = fi().getCurSearchContent();
        Page r1 = r.z(this.g);
        Intrinsics.checkNotNullExpressionValue(r1, "obtainPage(curChannelPage)");
        gi(r7, false, r1, r5);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.service.base.a
    public <T> void Wh(int r3, @NotNull String r4, @Nullable com.yy.appbase.callback.b<T> r5) {
        Intrinsics.checkNotNullParameter(r4, "keyword");
        fi().setValue("curSearchContent", r4);
        if (r3 != 1) goto L5;
        oi();
        Page r6 = r.z(this.f);
        Intrinsics.checkNotNullExpressionValue(r6, "obtainPage(curUserPage)");
        hi(r4, true, r6, r5);
        return;
    L5:
        if (r3 != 2) goto L11;
        ki();
        Page r7 = r.z(this.g);
        Intrinsics.checkNotNullExpressionValue(r7, "obtainPage(curChannelPage)");
        gi(r4, true, r7, r5);
        return;
    }

    public void resetData() {
        AudioPkSearchModuleData r0 = fi();
        r0.setValue("curSearchContent", "");
        r0.getUserSearchResultList().reset();
        r0.getRoomSearchResultList().reset();
    }
}
