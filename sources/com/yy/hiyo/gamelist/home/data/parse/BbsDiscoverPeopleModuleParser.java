package com.yy.hiyo.gamelist.home.data.parse;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.hiyo.bbs.base.bean.discoverpeople.DiscoverPeopleModuleData;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.bbsdiscoverpeople.BbsDiscoverPeopleItemData;
import com.yy.hiyo.gamelist.home.adapter.item.bbsdiscoverpeople.BbsDiscoverPeopleModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.rec.srv.home.Tab;
import net.ihago.rec.srv.home.TabStatic;
import net.ihago.rec.srv.home.TabTypeEnum;
import net.ihago.rec.srv.home.TabUIType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class BbsDiscoverPeopleModuleParser extends com.yy.hiyo.gamelist.home.data.parse.a {

    @NotNull
    private final String b;

    @NotNull
    private final com.yy.base.event.kvo.helper.a c;

    @NotNull
    private final kotlin.j d;

    @NotNull
    private final kotlin.j f;
    private boolean g;

    @SourceDebugExtension
    public static final class a<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.data.parse.BbsDiscoverPeopleModuleParser$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1906a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public C1906a(Function1 r1) {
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

        public a(Function1 r1) {
            this.a = r1;
        }

        public final void a(com.yy.appbase.service.c0 r4) {
            r4.d(com.yy.hiyo.bbs.base.service.f.class, new C1906a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((com.yy.appbase.service.c0) r1);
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

        public final void a(com.yy.appbase.service.c0 r4) {
            r4.d(com.yy.hiyo.relation.base.a.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((com.yy.appbase.service.c0) r1);
        }
    }

    public BbsDiscoverPeopleModuleParser(@NotNull j0 r2) {
        Intrinsics.checkNotNullParameter(r2, "mainParser");
        super(r2);
        this.b = "BbsDiscoverPeopleModuleParser";
        this.c = new com.yy.base.event.kvo.helper.a(this);
        this.d = kotlin.k.b(BbsDiscoverPeopleModuleParser$tabModuleData$2.INSTANCE);
        this.f = kotlin.k.b(BbsDiscoverPeopleModuleParser$frequencyLimitExecutor$2.INSTANCE);
    }

    public static /* synthetic */ void e(BbsDiscoverPeopleModuleParser r0) {
        p(r0);
    }

    public static final /* synthetic */ com.yy.base.event.kvo.helper.a f(BbsDiscoverPeopleModuleParser r0) {
        return r0.c;
    }

    public static final /* synthetic */ boolean g(BbsDiscoverPeopleModuleParser r0) {
        return r0.g;
    }

    public static final /* synthetic */ String h(BbsDiscoverPeopleModuleParser r0) {
        return r0.b;
    }

    public static final /* synthetic */ void i(BbsDiscoverPeopleModuleParser r0, long r1) {
        r0.n(r1);
    }

    public static final /* synthetic */ void j(BbsDiscoverPeopleModuleParser r0, boolean r1) {
        r0.g = r1;
    }

    private final void k(List<? extends com.yy.hiyo.bbs.base.bean.o> r6) {
        ArrayList r0 = new ArrayList();
        Iterator<? extends com.yy.hiyo.bbs.base.bean.o> r7 = r6.iterator();
        int r2 = 0;
    L4:
        if (r7.hasNext() == false) goto L8;
        BbsDiscoverPeopleItemData r4 = new BbsDiscoverPeopleItemData(r7.next());
        r4.moduleRow = 0;
        r4.moduleColumn = r2;
        r4.moduleData = m();
        r4.contentId = "bbs_discover_people_gid";
        r0.add(r4);
        if (r0.size() > 20) goto L8;
        r2 = r2 + 1;
    L8:
        m().itemList.clear();
        m().itemList.addAll(r0);
        BbsDiscoverPeopleModuleData r8 = m();
        List<AItemData> r1 = m().itemList;
        Intrinsics.checkNotNullExpressionValue(r1, "tabModuleData.itemList");
        r8.itemDecoration = new g(r1);
        if (m().isInserted() == false) goto L14;
        m().notifyItemDataChange();
        return;
    }

    private final com.yy.base.taskexecutor.g l() {
        Object r0 = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-frequencyLimitExecutor>(...)");
        return (com.yy.base.taskexecutor.g) r0;
    }

    private final BbsDiscoverPeopleModuleData m() {
        return (BbsDiscoverPeopleModuleData) this.d.getValue();
    }

    private final void n(long r4) {
        com.yy.base.logger.m.l(this.b, "followNum: " + r4, new Object[0]);
        if (r4 >= 5) goto L5;
        ServiceManagerProxy.b(new a(new BbsDiscoverPeopleModuleParser$onGetFollowNum$1(this)));
        return;
    L5:
        this.c.a();
    }

    private final void o() {
        l().execute(new h(this));
    }

    private static final void p(final BbsDiscoverPeopleModuleParser r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        boolean r0 = com.yy.hiyo.gamelist.home.adapter.item.bbsdiscoverpeople.e.a.a();
        com.yy.base.logger.m.l(r4.b, "can show home discover people module: " + r0, new Object[0]);
        if (r0 == true) goto L5;
        return;
    L5:
        ServiceManagerProxy.b(new b(new BbsDiscoverPeopleModuleParser$requestFollowNum$1$1(r4)));
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.a, com.yy.hiyo.gamelist.home.data.parse.k0
    public void a(boolean r1, boolean r2) {
        if (r1 == true) goto L6;
        if (r2 == true) goto L7;
        o();
        return;
    L7:
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    @NotNull
    public AModuleData b(@NotNull Map<Long, com.yy.hiyo.gamelist.home.data.t> r3, @NotNull TabStatic r4, @NotNull Tab r5) {
        Intrinsics.checkNotNullParameter(r3, "gameStaticMap");
        Intrinsics.checkNotNullParameter(r4, "tabStatic");
        Intrinsics.checkNotNullParameter(r5, "tab");
        com.yy.base.logger.m.l(this.b, "parse BbsDiscoverPeopleModuleData", new Object[0]);
        o();
        d().b(m(), r4, r5);
        return m();
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    public boolean c(@NotNull Tab r2, @NotNull TabStatic r3) {
        Intrinsics.checkNotNullParameter(r2, "tab");
        Intrinsics.checkNotNullParameter(r3, "tabStatic");
        if (r3.TabType == TabTypeEnum.TabTypeDiscoverPeopleForBBS) goto L5;
    L7:
        return false;
    L5:
        if (((int) r3.UIType.longValue()) != TabUIType.TabUITypeBBS_DisCoverPeople.getValue()) goto L7;
        return true;
    }

    @KvoMethodAnnotation(name = "homeRecommendPeopleList", sourceClass = DiscoverPeopleModuleData.class)
    public final void onDiscoverPeopleUpdate(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, "eventIntent");
        if (r5.i() == false) goto L5;
        return;
    L5:
        com.yy.base.event.kvo.list.a r6 = (com.yy.base.event.kvo.list.a) r5.o();
        String r0 = this.b;
        StringBuilder r1 = new StringBuilder();
        r1.append("onDiscoverPeopleUpdate data count = ");
        if (r6 == null) goto L8;
        Integer r2 = Integer.valueOf(r6.size());
    L9:
        r1.append(r2);
        boolean r3 = false;
        com.yy.base.logger.m.l(r0, r1.toString(), new Object[0]);
        if (r6 != null) goto L12;
    L13:
        r3 = true;
    L14:
        if (r3 == false) goto L16;
        return;
    L16:
        k(r6);
        return;
    L12:
        if (r6.isEmpty() == false) goto L14;
    L8:
        r2 = null;
        goto L9
    }
}
